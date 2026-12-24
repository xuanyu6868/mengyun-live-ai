package io.dcloud.p038p;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import io.dcloud.base.C1271R;
import io.dcloud.p038p.AbstractC1919w2;
import io.dcloud.sdk.base.entry.AdData;
import java.io.IOException;
import java.util.Locale;
import pl.droidsonroids.gif.GifDrawable;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.p4 */
/* loaded from: classes2.dex */
public class ViewOnClickListenerC1879p4 extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    Drawable f2273a;

    /* renamed from: b */
    private ViewGroup f2274b;

    /* renamed from: c */
    private View f2275c;

    /* renamed from: d */
    private ImageView f2276d;

    /* renamed from: e */
    private TextView f2277e;

    /* renamed from: f */
    private AbstractC1919w2.c f2278f;

    /* renamed from: g */
    private AdData f2279g;

    /* renamed from: h */
    private int f2280h;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.p4$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViewOnClickListenerC1879p4.this.f2278f != null) {
                ViewOnClickListenerC1879p4.this.f2278f.mo2781j();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.p4$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ViewGroup f2282a;

        b(ViewGroup viewGroup) {
            this.f2282a = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!AbstractC1776a.m1664a(this.f2282a)) {
                if (ViewOnClickListenerC1879p4.this.f2278f != null) {
                    ViewOnClickListenerC1879p4.this.f2278f.mo2779a(60010, "广告容器不可见");
                    return;
                }
                return;
            }
            ViewOnClickListenerC1879p4 viewOnClickListenerC1879p4 = ViewOnClickListenerC1879p4.this;
            if (viewOnClickListenerC1879p4.f2273a == null) {
                if (viewOnClickListenerC1879p4.f2278f != null) {
                    ViewOnClickListenerC1879p4.this.f2278f.mo2779a(60004, "图片资源加载失败");
                    return;
                }
                return;
            }
            this.f2282a.removeAllViews();
            this.f2282a.getGlobalVisibleRect(new Rect());
            this.f2282a.getRootView().getGlobalVisibleRect(new Rect());
            this.f2282a.addView(ViewOnClickListenerC1879p4.this, new ViewGroup.LayoutParams(-1, -1));
            ViewOnClickListenerC1879p4.this.f2279g.m3145a(new RectF(this.f2282a.getX(), this.f2282a.getY(), 0.0f, 0.0f));
            ViewOnClickListenerC1879p4.this.f2276d.setImageDrawable(ViewOnClickListenerC1879p4.this.f2273a);
            if (ViewOnClickListenerC1879p4.this.f2278f != null) {
                ViewOnClickListenerC1879p4.this.f2278f.onAdShow();
            }
            ViewOnClickListenerC1879p4.this.f2279g.mo3143a();
            C1861m4.m2465a().m2472b(ViewOnClickListenerC1879p4.this.getContext(), ViewOnClickListenerC1879p4.this.f2279g.m3160k());
        }
    }

    public ViewOnClickListenerC1879p4(Context context, AbstractC1919w2.c cVar, AdData adData) {
        super(context);
        this.f2280h = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        this.f2278f = cVar;
        this.f2279g = adData;
        this.f2280h = adData.m3158i();
        ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(C1271R.layout.dcloud_ad_splash_container, (ViewGroup) null);
        this.f2274b = viewGroup;
        this.f2275c = viewGroup.findViewById(C1271R.id.ad_dcloud_main_skip);
        this.f2276d = (ImageView) this.f2274b.findViewById(C1271R.id.ad_dcloud_main_img);
        this.f2277e = (TextView) this.f2274b.findViewById(C1271R.id.ad_dcloud_main_click);
        this.f2276d.setOnClickListener(this);
        this.f2275c.setOnClickListener(this);
        addView(this.f2274b, -1);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        if (adData.m3156g() == null) {
            BitmapFactory.decodeFile(adData.m3155f(), options);
            String str = options.outMimeType;
            if (TextUtils.isEmpty(str) || !str.toLowerCase(Locale.ENGLISH).contains("gif")) {
                this.f2273a = new C1867n4(BitmapFactory.decodeFile(adData.m3155f()), getContext());
                return;
            }
            try {
                this.f2273a = new GifDrawable(adData.m3155f());
                return;
            } catch (IOException unused) {
                this.f2273a = new C1867n4(BitmapFactory.decodeFile(adData.m3155f()), getContext());
                return;
            }
        }
        BitmapFactory.decodeByteArray(adData.m3156g(), 0, adData.m3156g().length, options);
        String str2 = options.outMimeType;
        if (TextUtils.isEmpty(str2) || !str2.toLowerCase(Locale.ENGLISH).contains("gif")) {
            this.f2273a = new C1867n4(BitmapFactory.decodeByteArray(adData.m3156g(), 0, adData.m3156g().length), getContext());
            return;
        }
        try {
            this.f2273a = new GifDrawable(adData.m3156g());
        } catch (IOException unused2) {
            this.f2273a = new C1867n4(BitmapFactory.decodeByteArray(adData.m3156g(), 0, adData.m3156g().length), getContext());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2279g.m3146a(motionEvent);
        } else if (motionEvent.getAction() == 1) {
            this.f2279g.m3149b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C1271R.id.ad_dcloud_main_skip) {
            AbstractC1919w2.c cVar = this.f2278f;
            if (cVar != null) {
                cVar.mo2782k();
                return;
            }
            return;
        }
        if (view.getId() == C1271R.id.ad_dcloud_main_img) {
            AbstractC1919w2.c cVar2 = this.f2278f;
            if (cVar2 != null) {
                cVar2.onAdClicked();
            }
            this.f2279g.m3144a(getContext());
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    /* renamed from: a */
    public void m2596a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        viewGroup.postDelayed(new a(), this.f2280h);
        viewGroup.postDelayed(new b(viewGroup), 50L);
    }
}
