package io.dcloud.p038p;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import io.dcloud.p038p.C1791c0;
import io.dcloud.sdk.core.adapter.IAdAdapter;
import io.dcloud.sdk.core.entry.DCloudAOLSlot;
import io.dcloud.sdk.core.entry.SplashAOLConfig;
import io.dcloud.sdk.core.interfaces.AOLLoader;
import io.dcloud.sdk.core.module.DCBaseAOL;
import io.dcloud.sdk.core.module.DCBaseAOLLoader;
import io.dcloud.sdk.core.util.AdSizeUtil;
import io.dcloud.sdk.core.util.MainHandlerUtil;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.l4 */
/* loaded from: classes2.dex */
public class C1855l4 extends C1939z4 {

    /* renamed from: C */
    private SplashAOLConfig f2175C;

    /* renamed from: D */
    private final Queue f2176D;

    public C1855l4(Activity activity, int i) {
        super(activity, i);
        this.f2176D = new ConcurrentLinkedQueue();
        m2234a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public DCBaseAOLLoader m2427s() {
        IAdAdapter iAdAdapterM1876b = C1804e.m1872b().m1876b("dcloud");
        if (iAdAdapterM1876b == null) {
            return null;
        }
        DCBaseAOLLoader ad = iAdAdapterM1876b.getAd(mo2260a(), this.f2089b);
        this.f2176D.add(ad);
        return ad;
    }

    @Override // io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: c */
    protected int mo2239c() {
        return 1;
    }

    /* renamed from: t */
    public SplashAOLConfig m2432t() {
        return this.f2175C;
    }

    /* renamed from: b */
    protected void m2431b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("src");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        Glide.with(mo2260a()).asBitmap().load(strOptString).into((RequestBuilder<Bitmap>) new a(jSONObject));
    }

    @Override // io.dcloud.p038p.AbstractC1922x, io.dcloud.p038p.InterfaceC1844k
    /* renamed from: i */
    public DCBaseAOLLoader mo2055i() {
        return this.f2176D.isEmpty() ? m2427s() : (DCBaseAOLLoader) this.f2176D.remove();
    }

    /* renamed from: a */
    public void mo2428a(ViewGroup viewGroup) {
        DCBaseAOL dCBaseAOL = this.f1693t;
        if (dCBaseAOL instanceof DCBaseAOLLoader) {
            ((DCBaseAOLLoader) dCBaseAOL).showIn(viewGroup);
        }
    }

    /* renamed from: b */
    protected void mo2430b(final RelativeLayout relativeLayout, final FrameLayout.LayoutParams layoutParams) {
        MainHandlerUtil.getMainHandler().post(new Runnable() { // from class: io.dcloud.p.l4$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2410a(relativeLayout, layoutParams);
            }
        });
    }

    /* renamed from: a */
    public void m2429a(SplashAOLConfig splashAOLConfig, InterfaceC1925x2 interfaceC1925x2) {
        this.f2175C = splashAOLConfig;
        super.mo1760a(new DCloudAOLSlot.Builder().height(splashAOLConfig.getHeight()).width(splashAOLConfig.getWidth()).build(), interfaceC1925x2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m2410a(RelativeLayout relativeLayout, FrameLayout.LayoutParams layoutParams) {
        InterfaceC1925x2 interfaceC1925x2 = this.f1692s;
        if (interfaceC1925x2 instanceof AOLLoader.SplashAOLLoadListener) {
            ((AOLLoader.SplashAOLLoadListener) interfaceC1925x2).redBag(relativeLayout, layoutParams);
        }
    }

    @Override // io.dcloud.p038p.C1939z4, io.dcloud.p038p.AbstractC1922x, io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: a */
    protected void mo2235a(C1905u0 c1905u0) {
        super.mo2235a(c1905u0);
    }

    @Override // io.dcloud.p038p.AbstractC1922x, io.dcloud.p038p.AbstractRunnableC1843j4
    /* renamed from: a */
    protected void mo2233a(int i, String str) {
        super.mo2233a(i, str);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.l4$b */
    protected class b extends C1791c0.d {
        public b() {
            super("");
        }

        @Override // io.dcloud.p038p.C1791c0.d
        /* renamed from: a */
        public void mo1799a(JSONArray jSONArray) {
        }

        @Override // io.dcloud.p038p.C1791c0.d
        /* renamed from: a */
        public void mo1800a(JSONArray jSONArray, boolean z) {
            if (jSONArray == null || jSONArray.length() == 0) {
                Iterator it = C1855l4.this.f2176D.iterator();
                while (it.hasNext()) {
                    ((C1911v0) ((DCBaseAOL) it.next())).m2780a((JSONArray) null, true);
                }
                return;
            }
            int i = 0;
            if (C1855l4.this.f2176D.size() <= 0) {
                while (i < jSONArray.length()) {
                    C1911v0 c1911v0 = (C1911v0) C1855l4.this.m2427s();
                    if (c1911v0 != null) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(jSONArray.opt(i));
                        c1911v0.m2780a(jSONArray2, true);
                        C1855l4.this.f2176D.add(c1911v0);
                    }
                    i++;
                }
                return;
            }
            for (DCBaseAOL dCBaseAOL : C1855l4.this.f2176D) {
                if (jSONArray.length() > i) {
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(jSONArray.opt(i));
                    ((C1911v0) dCBaseAOL).m2780a(jSONArray3, true);
                } else {
                    ((C1911v0) dCBaseAOL).m2780a((JSONArray) null, true);
                }
                i++;
            }
            if (jSONArray.length() > i) {
                for (int i2 = i; i2 < jSONArray.length(); i2++) {
                    C1911v0 c1911v02 = (C1911v0) C1855l4.this.m2427s();
                    if (c1911v02 != null) {
                        JSONArray jSONArray4 = new JSONArray();
                        jSONArray4.put(jSONArray.opt(i));
                        c1911v02.m2780a(jSONArray4, true);
                        C1855l4.this.f2176D.add(c1911v02);
                    }
                }
            }
        }

        @Override // io.dcloud.p038p.C1791c0.d, io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1797a(JSONObject jSONObject) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.mo1797a(jSONObject);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                jSONObject2.remove("cfgs");
                C1855l4.this.f1692s.getClass().getDeclaredMethod("getConfig", JSONObject.class).invoke(C1855l4.this.f1692s, jSONObject2);
            } catch (Exception unused) {
            }
            C1855l4.this.m2237a(jSONObject);
        }

        @Override // io.dcloud.p038p.C1791c0.d, io.dcloud.p038p.C1791c0.c
        /* renamed from: a */
        public void mo1796a(int i, String str) {
            super.mo1796a(i, str);
            C1855l4.this.m2238b(i, str);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.l4$a */
    class a extends CustomTarget {

        /* renamed from: a */
        final /* synthetic */ JSONObject f2177a;

        a(JSONObject jSONObject) {
            this.f2177a = jSONObject;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(Bitmap bitmap, Transition transition) {
            if (this.f2177a.optJSONObject("pos") == null) {
                return;
            }
            final RelativeLayout relativeLayout = new RelativeLayout(C1855l4.this.mo2260a());
            ImageView imageView = new ImageView(C1855l4.this.mo2260a());
            int iPxFromDp = AdSizeUtil.pxFromDp(r12.optInt("width", -2), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            int iPxFromDp2 = AdSizeUtil.pxFromDp(r12.optInt("height", -2), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            int iPxFromDp3 = AdSizeUtil.pxFromDp(r12.optInt("left", -1), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            int iPxFromDp4 = AdSizeUtil.pxFromDp(r12.optInt("right", -1), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            int iPxFromDp5 = AdSizeUtil.pxFromDp(r12.optInt("top", -1), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            int iPxFromDp6 = AdSizeUtil.pxFromDp(r12.optInt("bottom", -1), C1855l4.this.mo2260a().getResources().getDisplayMetrics());
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            relativeLayout.addView(imageView, new ViewGroup.LayoutParams(iPxFromDp, iPxFromDp2));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            if (iPxFromDp4 >= 0) {
                layoutParams.rightMargin = iPxFromDp4;
            } else if (iPxFromDp3 >= 0) {
                layoutParams.leftMargin = iPxFromDp3;
            }
            if (iPxFromDp6 >= 0) {
                layoutParams.bottomMargin = iPxFromDp6;
            } else if (iPxFromDp5 >= 0) {
                layoutParams.topMargin = iPxFromDp5;
            }
            if (iPxFromDp3 >= 0) {
                if (iPxFromDp5 >= 0) {
                    layoutParams.gravity = 8388659;
                }
                if (iPxFromDp6 >= 0) {
                    layoutParams.gravity = 8388691;
                }
            }
            if (iPxFromDp4 >= 0) {
                if (iPxFromDp5 >= 0) {
                    layoutParams.gravity = 8388661;
                }
                if (iPxFromDp6 >= 0) {
                    layoutParams.gravity = 8388693;
                }
            }
            final JSONObject jSONObject = this.f2177a;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: io.dcloud.p.l4$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m2433a(relativeLayout, jSONObject, view);
                }
            });
            C1855l4.this.mo2430b(relativeLayout, layoutParams);
        }

        @Override // com.bumptech.glide.request.target.Target
        public void onLoadCleared(Drawable drawable) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m2433a(RelativeLayout relativeLayout, final JSONObject jSONObject, View view) {
            if (relativeLayout.getParent() != null) {
                ((ViewGroup) relativeLayout.getParent()).removeView(relativeLayout);
            }
            String strOptString = jSONObject.optString("click_action", "");
            if (strOptString.equals("browser")) {
                AbstractC1790c.m1776c(C1855l4.this.mo2260a(), jSONObject.optString("url"));
            } else if (strOptString.equals("url")) {
                AbstractC1790c.m1778e(C1855l4.this.mo2260a(), jSONObject.optString("url"));
            }
            final String appId = C1893s0.m2671d().m2676b().getAppId();
            final String adId = C1893s0.m2671d().m2676b().getAdId();
            C1933y4.m2993a().m2994a(new Runnable() { // from class: io.dcloud.p.l4$a$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m2434a(appId, jSONObject, adId);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m2434a(String str, JSONObject jSONObject, String str2) {
            AbstractC1798d0.m1845a(C1855l4.this.mo2260a(), str, jSONObject.optString("tid"), str2, 10, "");
        }
    }
}
