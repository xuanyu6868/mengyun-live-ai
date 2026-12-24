package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.dcloud.android.p018v4.view.ViewCompat;
import com.taobao.weex.common.Constants;
import io.dcloud.PdrR;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.adapter.p028ui.AdaFrameView;
import io.dcloud.common.adapter.p028ui.DHImageView;
import io.dcloud.common.adapter.p028ui.FrameSwitchView;
import io.dcloud.common.adapter.util.ViewOptions;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.core.p030ui.C1396j;
import io.dcloud.common.util.BaseInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.k */
/* loaded from: classes.dex */
public abstract class AbstractC1397k extends FrameLayout {

    /* renamed from: a */
    private int f768a;

    /* renamed from: b */
    private float f769b;

    /* renamed from: c */
    private boolean f770c;

    /* renamed from: d */
    private View f771d;

    /* renamed from: e */
    private C1396j f772e;

    /* renamed from: f */
    private float f773f;

    /* renamed from: g */
    private Drawable f774g;

    /* renamed from: h */
    private float f775h;

    /* renamed from: i */
    private Rect f776i;

    /* renamed from: j */
    DHImageView f777j;

    /* renamed from: k */
    DHImageView f778k;

    /* renamed from: l */
    C1387a f779l;

    /* renamed from: m */
    private C1388b f780m;

    /* renamed from: n */
    private C1388b f781n;

    /* renamed from: o */
    private final int f782o;

    /* renamed from: p */
    private final int f783p;

    /* renamed from: q */
    private int f784q;

    /* renamed from: r */
    private int f785r;

    /* renamed from: s */
    private boolean f786s;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.k$b */
    public interface b {
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.k$c */
    private class c extends C1396j.c {

        /* renamed from: a */
        private boolean f787a;

        private c() {
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: a */
        public int mo1117a(View view) {
            return 1;
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: b */
        public int mo1124b(View view) {
            return 1;
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: c */
        public void mo1128c(int i) {
            super.mo1128c(i);
            AbstractC1397k.m1149j(AbstractC1397k.this);
            if (i == 0) {
                AbstractC1397k abstractC1397k = AbstractC1397k.this;
                abstractC1397k.m1156a(abstractC1397k.f780m, "end", Boolean.valueOf(AbstractC1397k.this.f773f >= 1.0f));
                AbstractC1397k.this.requestLayout();
                AbstractC1397k.this.m1139b();
                if (AbstractC1397k.this.f773f >= 1.0f) {
                    if (AbstractC1397k.this.f781n != null) {
                        AbstractC1397k.this.f781n.setSlipping(false);
                    }
                    if (AbstractC1397k.this.f780m != null) {
                        AbstractC1397k.this.f780m.setSlipping(false);
                    }
                    AbstractC1397k.this.m1134a();
                } else if (AbstractC1397k.this.f784q == 1 && AbstractC1397k.this.f773f == 0.0f && AbstractC1397k.this.f780m != null && AbstractC1397k.this.f780m.obtainWebView().canGoBack()) {
                    AbstractC1397k.this.f780m.obtainWebView().goBackOrForward(-1);
                }
                AbstractC1397k.this.f780m = null;
                AbstractC1397k.this.f781n = null;
            }
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: a */
        public void mo1122a(View view, int i, int i2, int i3, int i4) {
            super.mo1122a(view, i, i2, i3, i4);
            if (AbstractC1397k.this.f784q == 1) {
                return;
            }
            if ((AbstractC1397k.this.f785r & 1) != 0) {
                AbstractC1397k.this.f773f = Math.abs(i / (r4.f771d.getWidth() + AbstractC1397k.this.f774g.getIntrinsicWidth()));
            }
            AbstractC1397k.this.invalidate();
            if (AbstractC1397k.this.f773f < AbstractC1397k.this.f769b && !this.f787a) {
                this.f787a = true;
            }
            AbstractC1397k.m1149j(AbstractC1397k.this);
            AbstractC1397k abstractC1397k = AbstractC1397k.this;
            abstractC1397k.m1136a(abstractC1397k.f781n);
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: b */
        public boolean mo1127b(View view, int i) {
            AbstractC1397k.this.f771d = view;
            if (AbstractC1397k.this.f772e.m1112d(AbstractC1397k.this.f768a, i)) {
                if (AbstractC1397k.this.f772e.m1112d(1, i)) {
                    AbstractC1397k.this.f785r = 1;
                }
                AbstractC1397k.m1149j(AbstractC1397k.this);
                this.f787a = true;
            }
            return true;
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: a */
        public void mo1120a(View view, float f, float f2) {
            if (AbstractC1397k.this.f784q == 1) {
                return;
            }
            AbstractC1397k.this.f772e.m1114e(((AbstractC1397k.this.f785r & 1) == 0 || (f <= 0.0f && (f != 0.0f || AbstractC1397k.this.f773f <= AbstractC1397k.this.f769b))) ? 0 : view.getWidth() + AbstractC1397k.this.f774g.getIntrinsicWidth() + 10, 0);
            AbstractC1397k.this.invalidate();
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: a */
        public int mo1118a(View view, int i, int i2) {
            if (AbstractC1397k.this.f784q == 1) {
                return 0;
            }
            return Math.min(view.getWidth(), Math.max(i, 0));
        }

        @Override // io.dcloud.common.core.p030ui.C1396j.c
        /* renamed from: a */
        public boolean mo1123a(C1388b c1388b) {
            int i;
            int i2;
            if (c1388b == null || 2 == c1388b.getFrameType() || BaseInfo.sDoingAnimation || !AbstractC1397k.this.f786s) {
                return false;
            }
            Rect rect = new Rect();
            c1388b.obtainWebView().obtainWindowView().getGlobalVisibleRect(rect);
            ViewOptions viewOptionsObtainFrameOptions = c1388b.obtainFrameOptions();
            AbstractC1397k.this.f780m = c1388b;
            int height = AbstractC1397k.this.getHeight();
            if (c1388b.obtainApp() != null && c1388b.obtainApp().obtainStatusBarMgr() != null && c1388b.obtainApp().obtainStatusBarMgr().isHandledWhiteScreen) {
                height--;
            }
            if (rect.left != 0 || (((i = viewOptionsObtainFrameOptions.width) != -1 && i < AbstractC1397k.this.getWidth()) || (((i2 = viewOptionsObtainFrameOptions.height) != -1 && i2 < height) || c1388b.obtainFrameOptions().popGesture.equals("none")))) {
                return false;
            }
            if ((c1388b.obtainFrameOptions().historyBack.equals("all") || c1388b.obtainFrameOptions().historyBack.equals("popGesture")) && c1388b.obtainWebView() != null && c1388b.obtainWebView().canGoBack()) {
                AbstractC1397k.this.f784q = 1;
                return true;
            }
            AbstractC1397k.this.m1157c();
            ArrayList arrayList = new ArrayList();
            AbstractC1397k.this.f779l.m926a(c1388b, arrayList);
            c1388b.mWindowMgr.processEvent(IMgr.MgrType.WindowMgr, 28, arrayList);
            AbstractC1397k.this.f781n = null;
            if (arrayList.size() == 1) {
                AbstractC1397k.this.f781n = (C1388b) arrayList.get(0);
            }
            if (arrayList.size() > 0) {
                if (AbstractC1397k.this.f781n != null) {
                    AbstractC1397k.this.f781n.setSlipping(true);
                    AbstractC1397k.this.f781n.obtainMainView().setVisibility(0);
                    AbstractC1397k.this.f781n.obtainMainView().bringToFront();
                }
                c1388b.setSlipping(true);
                c1388b.obtainMainView().setVisibility(0);
                c1388b.obtainMainView().bringToFront();
                AbstractC1397k.this.f784q = 2;
                FrameSwitchView frameSwitchView = FrameSwitchView.getInstance();
                if (frameSwitchView != null) {
                    frameSwitchView.endRefreshView();
                }
                AbstractC1397k.this.m1156a(c1388b, "start", Constants.Name.UNDEFINED);
                return true;
            }
            return false;
        }
    }

    public AbstractC1397k(Context context, C1387a c1387a) {
        super(context);
        this.f769b = 0.3f;
        this.f770c = true;
        this.f776i = new Rect();
        this.f779l = null;
        this.f782o = 1;
        this.f783p = 2;
        this.f784q = 1;
        this.f786s = false;
        float f = getResources().getDisplayMetrics().density * 400.0f;
        this.f779l = c1387a;
        C1396j c1396j = new C1396j(this, new c(), c1387a);
        this.f772e = c1396j;
        c1396j.m1105b(f);
        setEdgeTrackingEnabled(1);
        this.f777j = new DHImageView(context);
        this.f778k = new DHImageView(context);
        addView(this.f777j, new FrameLayout.LayoutParams(-1, -1));
        addView(this.f778k, new FrameLayout.LayoutParams(-1, -1));
        m1154a(PdrR.DRAWEBL_SHADOW_LEFT, 1);
        this.f778k.setVisibility(8);
        this.f777j.setVisibility(8);
    }

    /* renamed from: j */
    static /* synthetic */ b m1149j(AbstractC1397k abstractC1397k) {
        abstractC1397k.getClass();
        return null;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f775h = 1.0f - this.f773f;
        if (this.f772e.m1104a(true)) {
            ViewCompat.postInvalidateOnAnimation(this);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = view == this.f771d;
        boolean zDrawChild = super.drawChild(canvas, view, j);
        if (this.f775h > 0.0f && z && this.f772e.m1107c() != 0) {
            m1135a(canvas, view);
        }
        return zDrawChild;
    }

    public DHImageView getLeftImageView() {
        return this.f777j;
    }

    public DHImageView getRightImageView() {
        return this.f778k;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f770c) {
            return false;
        }
        try {
            return this.f772e.m1110c(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f770c) {
            return false;
        }
        C1388b c1388b = this.f780m;
        if (c1388b == null || c1388b.obtainMainView() == null) {
            return true;
        }
        try {
            this.f772e.m1101a(motionEvent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        C1396j c1396j = this.f772e;
        if (c1396j == null) {
            super.requestLayout();
        } else if (c1396j.m1107c() == 0) {
            super.requestLayout();
        }
    }

    public void setEdgeSize(int i) {
        this.f772e.m1113e(i);
    }

    public void setEdgeTrackingEnabled(int i) {
        this.f768a = i;
        this.f772e.m1115f(i);
    }

    public void setEnableGesture(boolean z) {
        this.f770c = z;
    }

    public void setScrollThresHold(float f) {
        if (f >= 1.0f || f <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f769b = f;
    }

    public void setSwipeListener(b bVar) {
    }

    /* renamed from: c */
    public void m1157c() {
        DHImageView dHImageView = this.f777j;
        if (dHImageView != null && dHImageView.getParent() == null) {
            addView(this.f777j, new FrameLayout.LayoutParams(-1, -1));
        }
        DHImageView dHImageView2 = this.f778k;
        if (dHImageView2 == null || dHImageView2.getParent() != null) {
            return;
        }
        addView(this.f778k, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m1139b() {
        C1388b c1388b = this.f781n;
        if (c1388b != null) {
            c1388b.obtainMainView().setTranslationX(0.0f);
        }
        C1388b c1388b2 = this.f780m;
        if (c1388b2 != null) {
            c1388b2.obtainMainView().setLeft(0);
            this.f780m.obtainMainView().setTranslationX(0.0f);
        }
    }

    /* renamed from: a */
    public void m1155a(Drawable drawable, int i) {
        if ((i & 1) != 0) {
            this.f774g = drawable;
        }
        invalidate();
    }

    /* renamed from: a */
    public void m1154a(int i, int i2) {
        m1155a(getResources().getDrawable(i), i2);
    }

    /* renamed from: a */
    private void m1135a(Canvas canvas, View view) {
        Rect rect = this.f776i;
        view.getHitRect(rect);
        if ((this.f768a & 1) != 0) {
            this.f774g.setBounds((int) (rect.left - (r9.getIntrinsicWidth() * 0.6d)), rect.top, rect.left, rect.bottom);
            this.f774g.setAlpha((int) (this.f775h * 190.0f));
            this.f774g.draw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1136a(C1388b c1388b) {
        if (c1388b != null) {
            View viewObtainMainView = c1388b.obtainMainView();
            float width = (float) ((this.f773f - 0.95d) * 0.4210526315789474d * viewObtainMainView.getWidth());
            if (width > 0.0f) {
                width = 0.0f;
            }
            viewObtainMainView.setTranslationX(width);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1134a() {
        C1388b c1388b = this.f780m;
        if (c1388b != null) {
            String str = c1388b.obtainFrameOptions().popGesture;
            if (str.equals("hide")) {
                this.f780m.dispatchFrameViewEvents(AbsoluteConst.EVENTS_WEBAPP_SLIDE_HIDE, null);
                C1388b c1388b2 = this.f780m;
                c1388b2.mWindowMgr.m1190c(c1388b2);
            } else if (str.equals(AbsoluteConst.EVENTS_CLOSE)) {
                this.f780m.dispatchFrameViewEvents(AbsoluteConst.EVENTS_WEBAPP_SLIDE_CLOSE, null);
                C1388b c1388b3 = this.f780m;
                c1388b3.mWindowMgr.m1184a(c1388b3);
            }
        }
    }

    /* renamed from: a */
    public void m1156a(AdaFrameView adaFrameView, String str, Object obj) {
        adaFrameView.dispatchFrameViewEvents("popGesture", new Object[]{str, obj, this.f780m});
    }
}
