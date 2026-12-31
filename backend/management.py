"""Desktop management UI, live snapshots and product catalog."""

from __future__ import annotations

import io
import mimetypes

import qrcode
from fastapi import (
    Depends,
    Request,
)
from fastapi.responses import FileResponse, Response
from fastapi.staticfiles import StaticFiles

from . import live_ops
from .protocol import fail, ok, request_data
from .settings import BASE


def register_management(app, settings, live, authorized):
    # Windows registry file associations sometimes mark ES modules as text/plain.
    mimetypes.add_type("text/javascript", ".js")
    mimetypes.add_type("text/css", ".css")
    app.mount("/console-assets", StaticFiles(directory=BASE / "console/assets"), name="console-assets")

    @app.get("/manage", include_in_schema=False)
    def manage():
        return FileResponse(
            BASE / "console/index.html",
            headers={
                "Cache-Control": "no-store",
                "X-Frame-Options": "DENY",
                "Content-Security-Policy": "default-src 'self'; script-src 'self'; "
                "style-src 'self' 'unsafe-inline'; media-src 'self' blob:; base-uri 'none'; form-action 'self'",
            },
        )

    @app.get("/pair.png", include_in_schema=False)
    def pair():
        buf = io.BytesIO()
        qrcode.make(settings.public_base_url).save(buf, format="PNG")
        return Response(buf.getvalue(), media_type="image/png", headers={"Cache-Control": "no-store"})

    @app.get("/api/local/monitor", dependencies=[Depends(authorized)])
    def monitor(compact: bool = False):
        with live.lock:
            # Polls need queue state, not up to 100 reports and product scripts.
            result = dict(
                status=live.status(compact=compact),
                address=settings.public_base_url,
                session_id=live.session_id,
                collector=live.collector.status,
                activity=list(live.activity),
                queue=[
                    dict(
                        request_id=a.get("request_id"),
                        text=a.get("segment_text", ""),
                        kind=a.get("kind", "main"),
                    )
                    for a in (*live.ready_replies, *live.main_queue)
                ],
                current=live.ops.summary() if live.session_id else None,
            )
            if not compact:
                result.update(history=live.ops.history, prices=live.ops.prices, products=live.ops.products)
            return ok(result)

    @app.post("/api/local/products", dependencies=[Depends(authorized)])
    async def save_product(request: Request):
        try:
            data = await request_data(request)
            with live.lock:
                live.ops.save(data)
                return ok(live.ops.products)
        except ValueError as exc:
            return fail(str(exc), 422)
        except OSError:
            return fail("商品库写入失败", 500)

    @app.post("/api/local/prices", dependencies=[Depends(authorized)])
    async def set_prices(request: Request):
        data = await request_data(request)
        try:
            prices = {k: float(data[k]) for k in ("model", "voice")}
            if not all(0 <= v <= 100000 for v in prices.values()):
                raise ValueError()
            with live.lock:
                live_ops.write_json(live.ops.price_file, prices)
                live.ops.prices = prices
                return ok(prices)
        except (ValueError, TypeError, KeyError, OverflowError):
            return fail("请填写非负单价", 422)
        except OSError:
            return fail("单价保存失败", 500)
