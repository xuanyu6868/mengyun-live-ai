package io.dcloud.common.p032ui;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import io.dcloud.PdrR;
import io.dcloud.common.DHInterface.IReflectAble;
import io.dcloud.common.adapter.util.MobilePhoneModel;
import io.dcloud.common.p032ui.GifImageView;
import io.dcloud.common.util.DensityUtils;
import io.dcloud.common.util.PdrUtil;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class PermissionGuideWindow implements IReflectAble {

    /* renamed from: f */
    private static WeakReference f873f;

    /* renamed from: a */
    private Context f874a;

    /* renamed from: b */
    private final Handler f875b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    private WindowManager f876c;

    /* renamed from: d */
    private WindowManager.LayoutParams f877d;

    /* renamed from: e */
    private ViewGroup f878e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PermissionGuideWindow$a */
    class RunnableC1401a implements Runnable {
        RunnableC1401a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PermissionGuideWindow.this.dismissWindow();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PermissionGuideWindow$b */
    class ViewOnClickListenerC1402b implements View.OnClickListener {
        ViewOnClickListenerC1402b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PermissionGuideWindow.this.dismissWindow();
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PermissionGuideWindow$c */
    class C1403c implements GifImageView.InterfaceC1400a {

        /* renamed from: a */
        final /* synthetic */ ImageView f881a;

        C1403c(ImageView imageView) {
            this.f881a = imageView;
        }

        @Override // io.dcloud.common.p032ui.GifImageView.InterfaceC1400a
        /* renamed from: a */
        public void mo1196a() {
        }

        @Override // io.dcloud.common.p032ui.GifImageView.InterfaceC1400a
        /* renamed from: a */
        public void mo1197a(float f) {
        }

        @Override // io.dcloud.common.p032ui.GifImageView.InterfaceC1400a
        /* renamed from: a */
        public void mo1198a(boolean z) {
        }

        @Override // io.dcloud.common.p032ui.GifImageView.InterfaceC1400a
        public void onPlayEnd() {
            ImageView imageView = this.f881a;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }

        @Override // io.dcloud.common.p032ui.GifImageView.InterfaceC1400a
        public void onPlayStart() {
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PermissionGuideWindow$d */
    class ViewOnClickListenerC1404d implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ GifImageView f883a;

        /* renamed from: b */
        final /* synthetic */ ImageView f884b;

        ViewOnClickListenerC1404d(GifImageView gifImageView, ImageView imageView) {
            this.f883a = gifImageView;
            this.f884b = imageView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GifImageView gifImageView = this.f883a;
            if (gifImageView != null) {
                gifImageView.pause();
            }
            ImageView imageView = this.f884b;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PermissionGuideWindow$e */
    class ViewOnClickListenerC1405e implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ GifImageView f886a;

        /* renamed from: b */
        final /* synthetic */ ImageView f887b;

        ViewOnClickListenerC1405e(GifImageView gifImageView, ImageView imageView) {
            this.f886a = gifImageView;
            this.f887b = imageView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GifImageView gifImageView = this.f886a;
            if (gifImageView != null) {
                gifImageView.play();
            }
            ImageView imageView = this.f887b;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        }
    }

    public PermissionGuideWindow(Context context) {
        this.f874a = context.getApplicationContext();
    }

    public static PermissionGuideWindow getInstance(Context context) {
        WeakReference weakReference = f873f;
        if (weakReference == null || weakReference.get() == null) {
            f873f = new WeakReference(new PermissionGuideWindow(context));
        }
        return (PermissionGuideWindow) f873f.get();
    }

    public void dismissWindow() {
        try {
            WindowManager windowManager = this.f876c;
            if (windowManager != null) {
                windowManager.removeView(this.f878e);
                this.f878e.removeAllViews();
                this.f878e = null;
                this.f876c = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissWindowDelayed(long j) {
        this.f875b.postDelayed(new RunnableC1401a(), j);
    }

    public void showWindow(String str, int i) {
        if (i == 0) {
            return;
        }
        try {
            if (this.f876c == null) {
                this.f876c = (WindowManager) this.f874a.getSystemService("window");
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                this.f877d = layoutParams;
                layoutParams.gravity = 21;
                layoutParams.type = 2005;
                if (Build.BRAND.equalsIgnoreCase(MobilePhoneModel.XIAOMI) && Build.VERSION.SDK_INT >= 25) {
                    this.f877d.type = 2002;
                }
                WindowManager.LayoutParams layoutParams2 = this.f877d;
                layoutParams2.format = -3;
                layoutParams2.flags = 40;
                layoutParams2.width = DensityUtils.dip2px(this.f874a, 220.0f);
                this.f877d.height = -2;
            }
            if (this.f878e == null) {
                this.f878e = (ViewGroup) LayoutInflater.from(this.f874a).inflate(PdrR.DCLOUD_SHORTCUT_PERMISSION_GUIDE_LAYOUT, (ViewGroup) null);
            }
            if (this.f878e.getParent() != null) {
                this.f876c.removeViewImmediate(this.f878e);
            }
            this.f876c.addView(this.f878e, this.f877d);
            this.f878e.findViewById(PdrR.DCLOUD_GUIDE_CLOSE).setOnClickListener(new ViewOnClickListenerC1402b());
            ImageView imageView = (ImageView) this.f878e.findViewById(PdrR.DCLOUD_GUIDE_PLAY);
            GifImageView gifImageView = (GifImageView) this.f878e.findViewById(PdrR.DCLOUD_GUIDE_GIFVIEW);
            RelativeLayout relativeLayout = (RelativeLayout) this.f878e.findViewById(PdrR.DCLOUD_GUIDE_PLAY_LAYOUT);
            TextView textView = (TextView) this.f878e.findViewById(PdrR.DCLOUD_GUIDE_TIP);
            if (!PdrUtil.isEmpty(str)) {
                textView.setText(str);
            }
            if (1 == i) {
                relativeLayout.setVisibility(8);
                gifImageView.setVisibility(8);
            } else {
                gifImageView.setGifResource(i);
            }
            gifImageView.setOnPlayListener(new C1403c(imageView));
            gifImageView.setOnClickListener(new ViewOnClickListenerC1404d(gifImageView, imageView));
            imageView.setOnClickListener(new ViewOnClickListenerC1405e(gifImageView, imageView));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
