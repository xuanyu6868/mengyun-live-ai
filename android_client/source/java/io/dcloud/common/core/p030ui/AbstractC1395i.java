package io.dcloud.common.core.p030ui;

import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.ITypeofAble;
import io.dcloud.common.adapter.p028ui.DHImageView;
import io.dcloud.common.adapter.util.AnimOptions;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.nineoldandroids.view.ViewHelper;
import java.util.Iterator;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.i */
/* loaded from: classes.dex */
public abstract class AbstractC1395i {

    /* renamed from: a */
    public static View f732a = null;

    /* renamed from: b */
    public static DHImageView f733b = null;

    /* renamed from: c */
    private static boolean f734c = false;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.i$a */
    class a implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ C1388b f735a;

        a(C1388b c1388b) {
            this.f735a = c1388b;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            BaseInfo.sDoingAnimation = false;
            DHImageView dHImageView = AbstractC1395i.f733b;
            if (dHImageView == null || dHImageView.isNativeView()) {
                DHImageView dHImageView2 = AbstractC1395i.f733b;
                if (dHImageView2 == null || !dHImageView2.isNativeView()) {
                    return;
                }
                this.f735a.handleNativeViewByAction(AbstractC1395i.f733b, 0);
                AbstractC1395i.f733b = null;
                return;
            }
            DHImageView dHImageView3 = AbstractC1395i.f733b;
            if (dHImageView3 != null) {
                dHImageView3.setIntercept(false);
                AbstractC1395i.f733b.clearAnimation();
                AbstractC1395i.f733b.setVisibility(4);
                AbstractC1395i.f733b.setImageBitmap(null);
                AbstractC1395i.f733b = null;
            }
            View view = AbstractC1395i.f732a;
            if (view != null) {
                view.clearAnimation();
                AbstractC1395i.f732a = null;
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            DHImageView dHImageView = AbstractC1395i.f733b;
            if (dHImageView != null) {
                dHImageView.setIntercept(true);
            }
            BaseInfo.sDoingAnimation = true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.i$b */
    class b implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ C1388b f736a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.core.ui.i$b$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DHImageView dHImageView = AbstractC1395i.f733b;
                if (dHImageView != null) {
                    dHImageView.clearAnimation();
                    AbstractC1395i.f733b.setVisibility(4);
                    if (AbstractC1395i.f733b.isNativeView()) {
                        b.this.f736a.handleNativeViewByAction(AbstractC1395i.f733b, 1);
                    }
                    AbstractC1395i.f733b.removeNativeView();
                    AbstractC1395i.f733b.setImageBitmap(null);
                    AbstractC1395i.f733b.setTag(0);
                    AbstractC1395i.f733b = null;
                }
                View view = AbstractC1395i.f732a;
                if (view != null) {
                    view.clearAnimation();
                    AbstractC1395i.f732a = null;
                }
            }
        }

        b(C1388b c1388b) {
            this.f736a = c1388b;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            DHImageView dHImageView = AbstractC1395i.f733b;
            if (dHImageView != null) {
                dHImageView.setIntercept(false);
                AbstractC1395i.f733b.setNativeAnimationRuning(false);
            }
            BaseInfo.sDoingAnimation = false;
            DHImageView dHImageView2 = AbstractC1395i.f733b;
            int i = (dHImageView2 == null || !dHImageView2.isNativeView()) ? 320 : 0;
            View viewObtainMainView = AbstractC1395i.f732a;
            if (viewObtainMainView == null) {
                viewObtainMainView = this.f736a.obtainMainView();
            }
            viewObtainMainView.postDelayed(new a(), i);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            DHImageView dHImageView = AbstractC1395i.f733b;
            if (dHImageView != null) {
                dHImageView.setIntercept(true);
                AbstractC1395i.f733b.setNativeAnimationRuning(true);
            }
            BaseInfo.sDoingAnimation = true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.i$c */
    class c implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ C1388b f738a;

        c(C1388b c1388b) {
            this.f738a = c1388b;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC1395i.m1080c(this.f738a);
            View view = AbstractC1395i.f732a;
            if (view != null) {
                ViewHelper.setX(view, this.f738a.obtainFrameOptions().left);
                ViewHelper.setY(AbstractC1395i.f732a, this.f738a.obtainFrameOptions().top);
                AbstractC1395i.f732a.clearAnimation();
                AbstractC1395i.f732a = null;
            }
            BaseInfo.sDoingAnimation = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            BaseInfo.sDoingAnimation = true;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.i$d */
    class d implements Animation.AnimationListener {

        /* renamed from: a */
        final /* synthetic */ C1388b f739a;

        d(C1388b c1388b) {
            this.f739a = c1388b;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC1395i.m1080c(this.f739a);
            View view = AbstractC1395i.f732a;
            if (view != null) {
                ViewHelper.setX(view, this.f739a.obtainFrameOptions().left);
                ViewHelper.setY(AbstractC1395i.f732a, this.f739a.obtainFrameOptions().top);
                AbstractC1395i.f732a.clearAnimation();
                AbstractC1395i.f732a = null;
            }
            BaseInfo.sDoingAnimation = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            BaseInfo.sDoingAnimation = true;
        }
    }

    /* renamed from: b */
    public static boolean m1079b(C1388b c1388b) {
        ViewGroup viewGroup = (ViewGroup) c1388b.obtainMainView();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (viewGroup.getChildAt(i) instanceof ITypeofAble) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m1080c(C1388b c1388b) {
        if (c1388b == null || c1388b.f635k == null) {
            return;
        }
        c1388b.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 70, null);
        c1388b.f635k.obtainMainView().setBackgroundColor(-1);
        Iterator it = c1388b.f635k.m940d().iterator();
        while (it.hasNext()) {
            C1388b c1388b2 = (C1388b) it.next();
            if (c1388b2.m980f()) {
                c1388b2.m977d(false);
                c1388b2.obtainMainView().setVisibility(0);
            }
        }
    }

    /* renamed from: a */
    public static void m1076a(C1388b c1388b, int i) {
        String str = c1388b.getAnimOptions().mAnimType;
        String str2 = c1388b.getAnimOptions().mAnimType_close;
        C1388b c1388b2 = (C1388b) c1388b.f635k.findFrameViewB(c1388b);
        if (c1388b2 == null) {
            return;
        }
        if (i == 1) {
            String closeAnimType = AnimOptions.getCloseAnimType(str2);
            if (c1388b.mAccelerationType.equals("auto") && PdrUtil.isContains(closeAnimType, "slide")) {
                return;
            }
            if (c1388b.mAccelerationType.equals("auto") && !PdrUtil.isEquals(closeAnimType, AnimOptions.ANIM_POP_OUT) && !BaseInfo.isDefaultAim && c1388b2.mSnapshot == null) {
                return;
            }
            if (c1388b.mAccelerationType.equals("none") && !PdrUtil.isEquals(closeAnimType, AnimOptions.ANIM_POP_OUT) && c1388b2.mSnapshot == null) {
                return;
            }
            if (!c1388b.mAccelerationType.equals("none") && c1388b2.mSnapshot == null) {
                BaseInfo.sOpenedCount--;
            }
        } else {
            if (c1388b.mAccelerationType.equals("auto") && PdrUtil.isContains(str2, "slide")) {
                return;
            }
            if (c1388b.mAccelerationType.equals("auto") && !PdrUtil.isEquals(str, AnimOptions.ANIM_POP_IN) && !BaseInfo.isDefaultAim && c1388b2.mSnapshot == null) {
                return;
            }
            if (c1388b.mAccelerationType.equals("none") && !PdrUtil.isEquals(str2, AnimOptions.ANIM_POP_IN) && c1388b2.mSnapshot == null) {
                return;
            }
            if (!c1388b.mAccelerationType.equals("none") && c1388b2.mSnapshot == null) {
                int i2 = BaseInfo.sOpenedCount + 1;
                BaseInfo.sOpenedCount = i2;
                f734c = i2 > 1;
            }
        }
        f732a = c1388b2.obtainMainView();
        c1388b2.f635k.m930a(c1388b2, c1388b);
        c1388b2.chkUseCaptureAnimation(true, c1388b2.hashCode(), c1388b2.mSnapshot != null);
        if (c1388b2.mAnimationCapture && BaseInfo.sAnimationCaptureB && !m1079b(c1388b2)) {
            Logger.m897e("mabo", "B页面是否启用截图动画方案:true | " + c1388b2.getAnimOptions().mAnimType);
            m1074a(i, c1388b2, c1388b);
        } else {
            Logger.m897e("mabo", "B页面是否启用截图动画方案:false | " + c1388b2.getAnimOptions().mAnimType);
            m1078b(i, c1388b2, c1388b);
        }
        if (BaseInfo.sOpenedCount == 0) {
            f734c = false;
        }
    }

    /* renamed from: b */
    private static void m1078b(int i, C1388b c1388b, C1388b c1388b2) throws Resources.NotFoundException {
        Animation translateAnimation;
        int i2 = c1388b2.obtainApp().getInt(0);
        if (i == 0) {
            if (PdrUtil.isEquals(c1388b2.getAnimOptions().mAnimType, AnimOptions.ANIM_POP_IN)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    translateAnimation = AnimationUtils.loadAnimation(c1388b.getContext(), C1271R.anim.dcloud_page_open_exit);
                    m1077a(c1388b, c1388b2);
                } else {
                    translateAnimation = new TranslateAnimation(c1388b.obtainFrameOptions().left, (-i2) / 4, 0.0f, 0.0f);
                    translateAnimation.setDuration(c1388b2.getAnimOptions().duration_show);
                    translateAnimation.setInterpolator(new DecelerateInterpolator());
                }
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(c1388b2.getAnimOptions().duration_show);
            }
            translateAnimation.setAnimationListener(new c(c1388b));
        } else {
            if (PdrUtil.isEquals(AnimOptions.getCloseAnimType(c1388b2.getAnimOptions().mAnimType_close), AnimOptions.ANIM_POP_OUT)) {
                if (Build.VERSION.SDK_INT >= 23) {
                    translateAnimation = AnimationUtils.loadAnimation(c1388b.getContext(), C1271R.anim.dcloud_page_close_enter);
                    m1077a(c1388b, c1388b2);
                } else {
                    translateAnimation = new TranslateAnimation((-i2) / 4, c1388b2.obtainFrameOptions().left, 0.0f, 0.0f);
                    translateAnimation.setDuration(c1388b2.getAnimOptions().duration_close);
                    translateAnimation.setInterpolator(new DecelerateInterpolator());
                }
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(c1388b2.getAnimOptions().duration_close);
            }
            translateAnimation.setAnimationListener(new d(c1388b));
        }
        View view = f733b;
        if (view == null) {
            view = f732a;
        }
        view.startAnimation(translateAnimation);
        c1388b.f635k.m945f(c1388b);
    }

    /* renamed from: a */
    private static void m1074a(int i, C1388b c1388b, C1388b c1388b2) throws Resources.NotFoundException {
        TranslateAnimation translateAnimation;
        int i2 = c1388b2.obtainApp().getInt(0);
        DHImageView dHImageViewM921a = c1388b2.f635k.m921a(c1388b, i, f734c);
        f733b = dHImageViewM921a;
        if (dHImageViewM921a == null) {
            m1078b(i, c1388b, c1388b2);
            return;
        }
        if (i == 0) {
            dHImageViewM921a.setTag(Integer.valueOf(c1388b.hashCode()));
            if (PdrUtil.isEquals(c1388b2.getAnimOptions().mAnimType, AnimOptions.ANIM_POP_IN)) {
                translateAnimation = new TranslateAnimation(c1388b.obtainFrameOptions().left, (-i2) / 4, 0.0f, 0.0f);
                translateAnimation.setFillAfter(true);
                translateAnimation.setDuration(300L);
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(c1388b2.getAnimOptions().duration_show);
            }
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setAnimationListener(new a(c1388b));
        } else {
            if (PdrUtil.isEquals(AnimOptions.getCloseAnimType(c1388b2.getAnimOptions().mAnimType_close), AnimOptions.ANIM_POP_OUT)) {
                translateAnimation = new TranslateAnimation((-i2) / 4, c1388b.obtainFrameOptions().left, 0.0f, 0.0f);
                translateAnimation.setFillAfter(true);
                translateAnimation.setDuration(360L);
            } else {
                translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, 0.0f);
                translateAnimation.setDuration(c1388b2.getAnimOptions().duration_close);
            }
            translateAnimation.setInterpolator(new DecelerateInterpolator());
            translateAnimation.setAnimationListener(new b(c1388b));
        }
        View view = f733b;
        if (view == null) {
            view = f732a;
        }
        view.startAnimation(translateAnimation);
        c1388b.f635k.m945f(c1388b);
    }

    /* renamed from: a */
    private static void m1077a(C1388b c1388b, C1388b c1388b2) {
        ViewOptions viewOptionsObtainFrameOptions;
        if (c1388b == null || c1388b.f635k == null) {
            return;
        }
        if (c1388b instanceof C1389c) {
            C1389c c1389c = (C1389c) c1388b;
            if (c1389c.m999u() != null && (viewOptionsObtainFrameOptions = c1389c.m999u().obtainFrameOptions()) != null && !PdrUtil.isEmpty(viewOptionsObtainFrameOptions.animationAlphaBackground)) {
                c1388b.f635k.obtainMainView().setBackgroundColor(PdrUtil.stringToColor(viewOptionsObtainFrameOptions.animationAlphaBackground));
            }
        } else if (c1388b.obtainFrameOptions() != null && !PdrUtil.isEmpty(c1388b.obtainFrameOptions().animationAlphaBackground)) {
            c1388b.f635k.obtainMainView().setBackgroundColor(PdrUtil.stringToColor(c1388b.obtainFrameOptions().animationAlphaBackground));
        }
        Iterator it = c1388b.f635k.m940d().iterator();
        while (it.hasNext()) {
            C1388b c1388b3 = (C1388b) it.next();
            if (c1388b3 != c1388b && c1388b2 != c1388b3 && c1388b3.obtainMainView().getVisibility() == 0) {
                c1388b3.m977d(true);
                c1388b3.obtainMainView().setVisibility(4);
            }
        }
    }
}
