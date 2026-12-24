package io.dcloud.sdk.base.dcloud;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import io.dcloud.WebAppActivity;
import io.dcloud.base.C1271R;
import io.dcloud.p038p.AbstractC1856m;
import io.dcloud.p038p.InterfaceC1868o;
import io.dcloud.p038p.InterfaceC1900t1;
import io.dcloud.sdk.base.dcloud.ADHandler;
import io.dcloud.sdk.core.util.ReflectUtil;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.dcloud.g */
/* loaded from: classes2.dex */
public class C1959g {

    /* renamed from: a */
    InterfaceC1868o f2710a;

    /* renamed from: b */
    ADHandler.C1949e f2711b;

    /* renamed from: c */
    View f2712c;

    /* renamed from: d */
    View f2713d;

    /* renamed from: h */
    Context f2717h;

    /* renamed from: e */
    boolean f2714e = false;

    /* renamed from: f */
    boolean f2715f = false;

    /* renamed from: g */
    boolean f2716g = false;

    /* renamed from: i */
    BroadcastReceiver f2718i = new b();

    /* renamed from: j */
    private final Runnable f2719j = new Runnable() { // from class: io.dcloud.sdk.base.dcloud.g$$ExternalSyntheticLambda0
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.m3120a();
        }
    };

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.g$a */
    class a implements InterfaceC1900t1 {

        /* renamed from: a */
        final /* synthetic */ Context f2720a;

        a(Context context) {
            this.f2720a = context;
        }

        @Override // io.dcloud.p038p.InterfaceC1900t1
        public void onReceiver(JSONObject jSONObject) throws InterruptedException, IOException {
            ADHandler.m3064a("adh", "listenADReceive----------------onReceiver-");
            C1959g c1959g = C1959g.this;
            if (c1959g.f2715f) {
                return;
            }
            Context context = c1959g.f2717h;
            ADHandler.C1949e c1949e = c1959g.f2711b;
            ADHandler.m3050a(context, c1949e.f2647h, c1949e);
            if (C1959g.this.f2711b.m3076a()) {
                C1959g.this.m3125c();
            } else {
                C1959g.this.m3126a(this.f2720a);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.g$b */
    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws InterruptedException, IOException {
            if (C1959g.this.f2715f) {
                return;
            }
            String stringExtra = intent.getStringExtra("src");
            if (TextUtils.isEmpty(stringExtra) || C1959g.this.f2711b.m3078c() == null || !C1959g.this.f2711b.m3077b().optString("src").equalsIgnoreCase(stringExtra)) {
                return;
            }
            if (!intent.getBooleanExtra("downloadImage", false)) {
                C1959g.this.m3120a();
                return;
            }
            ADHandler.C1949e c1949e = C1959g.this.f2711b;
            ADHandler.m3050a(context, c1949e.f2647h, c1949e);
            if (C1959g.this.f2711b.m3076a()) {
                C1959g.this.m3125c();
            } else {
                C1959g.this.m3120a();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.g$c */
    class c implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Context f2723a;

        c(Context context) {
            this.f2723a = context;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws JSONException {
            try {
                C1959g.this.f2711b.m3078c().put("down_x", Math.round(C1959g.this.f2711b.f2640a.getX()));
                C1959g.this.f2711b.m3078c().put("down_y", Math.round(C1959g.this.f2711b.f2640a.getY()));
                C1959g.this.f2711b.m3078c().put("up_x", Math.round(C1959g.this.f2711b.f2641b.getX()));
                C1959g.this.f2711b.m3078c().put("up_y", C1959g.this.f2711b.f2641b.getY());
                C1959g.this.f2711b.m3078c().put("relative_down_x", Math.round(C1959g.this.f2711b.f2640a.getX() - view.getX()));
                C1959g.this.f2711b.m3078c().put("relative_down_y", Math.round(C1959g.this.f2711b.f2640a.getY() - view.getY()));
                C1959g.this.f2711b.m3078c().put("relative_up_x", Math.round(C1959g.this.f2711b.f2641b.getX() - view.getX()));
                C1959g.this.f2711b.m3078c().put("relative_up_y", Math.round(C1959g.this.f2711b.f2641b.getY() - view.getY()));
                C1959g.this.f2711b.m3078c().put("dw", AbstractC1856m.m2438b(this.f2723a));
                C1959g.this.f2711b.m3078c().put("dh", AbstractC1856m.m2436a(this.f2723a));
            } catch (Exception e) {
                e.printStackTrace();
            }
            Context context = this.f2723a;
            ADHandler.m3057a(context, C1959g.this.f2711b, ADHandler.m3052a(context, "adid"));
            view.setOnClickListener(null);
            C1959g c1959g = C1959g.this;
            ADHandler.C1949e c1949e = c1959g.f2711b;
            c1949e.f2640a = null;
            c1949e.f2641b = null;
            c1959g.f2710a.onClicked();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.g$d */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                C1959g.this.f2711b.f2640a = motionEvent;
                return false;
            }
            if (motionEvent.getAction() != 1) {
                return false;
            }
            C1959g.this.f2711b.f2641b = motionEvent;
            return false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.dcloud.g$e */
    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1959g c1959g = C1959g.this;
            c1959g.f2713d.removeCallbacks(c1959g.f2719j);
            C1959g.this.m3120a();
        }
    }

    public C1959g(Context context, ADHandler.C1949e c1949e, ViewGroup viewGroup, InterfaceC1868o interfaceC1868o) {
        this.f2710a = null;
        this.f2712c = null;
        this.f2713d = null;
        this.f2710a = interfaceC1868o;
        this.f2711b = c1949e;
        this.f2717h = context;
        View viewInflate = LayoutInflater.from(context).inflate(C1271R.layout.dcloud_ad_main_container, (ViewGroup) null);
        this.f2713d = viewInflate;
        viewGroup.addView(viewInflate);
        this.f2712c = (TextView) this.f2713d.findViewById(C1271R.id.ad_dcloud_main_skip);
        if (this.f2711b.m3076a()) {
            ADHandler.m3064a("SplashADViewWrapper", "use cache AdData");
            m3121a(context, this.f2713d);
        } else {
            ADHandler.m3064a("adh", "listenADReceive-----------------");
            this.f2711b.m3073a(context, new a(context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m3125c() {
        if (this.f2714e) {
            this.f2713d.removeCallbacks(this.f2719j);
            this.f2713d.postDelayed(this.f2719j, 2000L);
        }
        m3121a(this.f2717h, this.f2713d);
    }

    /* renamed from: a */
    public void m3126a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ad_img_downlaod_receive");
        LocalBroadcastManager.getInstance(context).registerReceiver(this.f2718i, intentFilter);
        this.f2716g = true;
    }

    /* renamed from: b */
    public void m3127b() {
        ADHandler.m3064a("ADReceive", "onWillCloseSplash ");
        this.f2714e = true;
        if (this.f2712c != null && this.f2711b.m3076a()) {
            this.f2712c.setVisibility(0);
        }
        this.f2713d.postDelayed(this.f2719j, WebAppActivity.SPLASH_SECOND);
    }

    /* renamed from: a */
    private void m3121a(Context context, View view) {
        ADHandler.m3064a("ADReceive", "initAdMainView ");
        FrameLayout frameLayout = (FrameLayout) view.findViewById(C1271R.id.ad_dcloud_main_img);
        frameLayout.setOnClickListener(new c(context));
        frameLayout.setOnTouchListener(new d());
        Object obj = this.f2711b.f2644e;
        if (obj instanceof Bitmap) {
            ADHandler.C1949e c1949e = this.f2711b;
            frameLayout.addView(new C1958f(context, (Bitmap) c1949e.f2644e, c1949e), -1, -1);
        } else if (obj instanceof Drawable) {
            ImageView imageView = (ImageView) ReflectUtil.newInstance("pl.droidsonroids.gif.GifImageView", new Class[]{Context.class}, new Object[]{context});
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageDrawable((Drawable) this.f2711b.f2644e);
            frameLayout.addView(imageView, -1, -1);
        }
        if (this.f2714e) {
            this.f2712c.setVisibility(0);
        }
        this.f2712c.setOnClickListener(new e());
        ADHandler.m3071c(context, this.f2711b, ADHandler.m3052a(context, "adid"));
        this.f2710a.onShow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3120a() {
        this.f2710a.onFinishShow();
        View view = this.f2713d;
        if (view != null && view.getParent() != null) {
            ((ViewGroup) this.f2713d.getParent()).removeView(this.f2713d);
        }
        this.f2715f = true;
        Object obj = this.f2711b.f2644e;
        if (obj instanceof Bitmap) {
            Bitmap bitmap = (Bitmap) obj;
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        this.f2714e = false;
        if (this.f2716g) {
            LocalBroadcastManager.getInstance(this.f2717h).unregisterReceiver(this.f2718i);
        }
    }
}
