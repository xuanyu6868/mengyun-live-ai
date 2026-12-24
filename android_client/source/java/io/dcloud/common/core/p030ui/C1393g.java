package io.dcloud.common.core.p030ui;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.FrameLayout;
import com.alibaba.android.bindingx.core.internal.BindingXConstants;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p023ui.view.gesture.WXGesture;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.common.DHInterface.IFrameView;
import io.dcloud.common.DHInterface.IMgr;
import io.dcloud.common.DHInterface.INativeView;
import io.dcloud.common.adapter.util.DragBean;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import io.dcloud.nineoldandroids.animation.Animator;
import io.dcloud.nineoldandroids.animation.ValueAnimator;
import io.dcloud.nineoldandroids.view.ViewHelper;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.core.ui.g */
/* loaded from: classes.dex */
public class C1393g {

    /* renamed from: j0 */
    private static boolean f652j0 = false;

    /* renamed from: A */
    private String f653A;

    /* renamed from: C */
    private String f655C;

    /* renamed from: D */
    private String f656D;

    /* renamed from: J */
    private IFrameView f662J;

    /* renamed from: K */
    private String f663K;

    /* renamed from: L */
    private String f664L;

    /* renamed from: M */
    private String f665M;

    /* renamed from: N */
    private int f666N;

    /* renamed from: O */
    private boolean f667O;

    /* renamed from: P */
    private float f668P;

    /* renamed from: Q */
    private int f669Q;

    /* renamed from: R */
    private int f670R;

    /* renamed from: W */
    private int f675W;

    /* renamed from: X */
    private DisplayMetrics f676X;

    /* renamed from: Z */
    private float f678Z;

    /* renamed from: a0 */
    private float f680a0;

    /* renamed from: b0 */
    private float f682b0;

    /* renamed from: c0 */
    private float f684c0;

    /* renamed from: d0 */
    private float f686d0;

    /* renamed from: e0 */
    private float f688e0;

    /* renamed from: f */
    private VelocityTracker f689f;

    /* renamed from: g0 */
    boolean f692g0;

    /* renamed from: h */
    private int f693h;

    /* renamed from: i */
    private float f695i;

    /* renamed from: i0 */
    private Pattern f696i0;

    /* renamed from: j */
    private float f697j;

    /* renamed from: k */
    private float f698k;

    /* renamed from: l */
    private int f699l;

    /* renamed from: q */
    private C1388b f704q;

    /* renamed from: r */
    private C1388b f705r;

    /* renamed from: t */
    private View f707t;

    /* renamed from: w */
    private String f710w;

    /* renamed from: y */
    private String f712y;

    /* renamed from: a */
    private boolean f679a = false;

    /* renamed from: b */
    private boolean f681b = false;

    /* renamed from: c */
    private boolean f683c = false;

    /* renamed from: d */
    private boolean f685d = false;

    /* renamed from: e */
    private boolean f687e = false;

    /* renamed from: g */
    private boolean f691g = true;

    /* renamed from: m */
    private int f700m = 0;

    /* renamed from: n */
    private int f701n = 0;

    /* renamed from: o */
    private int f702o = 0;

    /* renamed from: p */
    private int f703p = 0;

    /* renamed from: s */
    private View f706s = null;

    /* renamed from: u */
    private boolean f708u = false;

    /* renamed from: v */
    private int f709v = Integer.MAX_VALUE;

    /* renamed from: x */
    private int f711x = Integer.MAX_VALUE;

    /* renamed from: z */
    private int f713z = Integer.MAX_VALUE;

    /* renamed from: B */
    private int f654B = Integer.MAX_VALUE;

    /* renamed from: E */
    private boolean f657E = false;

    /* renamed from: F */
    private boolean f658F = true;

    /* renamed from: G */
    private boolean f659G = true;

    /* renamed from: H */
    private boolean f660H = true;

    /* renamed from: I */
    private int f661I = -1;

    /* renamed from: S */
    private boolean f671S = false;

    /* renamed from: T */
    private boolean f672T = false;

    /* renamed from: U */
    private boolean f673U = false;

    /* renamed from: V */
    private int f674V = Integer.MAX_VALUE;

    /* renamed from: Y */
    private float f677Y = 20.0f;

    /* renamed from: f0 */
    boolean f690f0 = true;

    /* renamed from: h0 */
    private String f694h0 = "^([1-9]|[1-9]\\d|100)$";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$a */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            C1393g.this.f707t.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C1393g c1393g = C1393g.this;
            boolean z = true;
            if (c1393g.m1041d(c1393g.f664L)) {
                i = C1393g.this.f703p;
            } else {
                C1393g c1393g2 = C1393g.this;
                int iM1024b = c1393g2.m1024b(c1393g2.f707t) / 2;
                Rect rect = new Rect();
                C1393g.this.f707t.getGlobalVisibleRect(rect);
                if (rect.right - rect.left >= iM1024b) {
                    i = C1393g.this.f703p;
                } else {
                    i = C1393g.this.f702o;
                    z = false;
                }
            }
            C1393g c1393g3 = C1393g.this;
            int iM1002a = c1393g3.m1002a(c1393g3.f707t);
            C1393g c1393g4 = C1393g.this;
            ValueAnimator valueAnimatorM1006a = c1393g4.m1006a(c1393g4.f707t, iM1002a, i, z);
            if (valueAnimatorM1006a != null) {
                valueAnimatorM1006a.start();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$b */
    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x019c  */
        /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x01ba  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGlobalLayout() {
            int i;
            boolean z;
            boolean z2;
            boolean z3;
            ValueAnimator valueAnimatorM1007a;
            C1393g.this.f706s.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C1393g c1393g = C1393g.this;
            boolean z4 = true;
            if (!c1393g.m1041d(c1393g.f664L)) {
                if (C1393g.this.f707t != null) {
                    C1393g c1393g2 = C1393g.this;
                    int iM1024b = c1393g2.m1024b(c1393g2.f707t) / 2;
                    Rect rect = new Rect();
                    C1393g.this.f707t.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    C1393g.this.f706s.getGlobalVisibleRect(rect2);
                    int i2 = rect.left;
                    if (i2 == 0) {
                        int i3 = rect2.left - i2;
                        if (!"right".equals(C1393g.this.f664L)) {
                            if (!"left".equals(C1393g.this.f664L)) {
                                i = 0;
                            } else if (i3 <= iM1024b) {
                                i = C1393g.this.f701n;
                            } else {
                                i = C1393g.this.f700m;
                            }
                            z = false;
                        } else if (i3 >= iM1024b) {
                            i = C1393g.this.f701n;
                        } else {
                            i = C1393g.this.f700m;
                            z = false;
                        }
                    } else if (rect.right == C1393g.this.f669Q) {
                        int i4 = rect.right - rect2.right;
                        if (!"right".equals(C1393g.this.f664L)) {
                            if ("left".equals(C1393g.this.f664L)) {
                                if (i4 >= iM1024b) {
                                    i = C1393g.this.f701n;
                                } else {
                                    i = C1393g.this.f700m;
                                }
                            }
                            z = false;
                        } else if (i4 <= iM1024b) {
                            i = C1393g.this.f701n;
                        } else {
                            i = C1393g.this.f700m;
                            z = false;
                        }
                    }
                } else {
                    Rect rect3 = new Rect();
                    C1393g.this.f706s.getGlobalVisibleRect(rect3);
                    int i5 = rect3.right - rect3.left;
                    int width = C1393g.this.f706s.getWidth() / 2;
                    if (!"right".equals(C1393g.this.f664L) || C1393g.this.f700m >= 0) {
                        if (!"left".equals(C1393g.this.f664L) || C1393g.this.f701n < 0) {
                            if (i5 <= width) {
                                i = C1393g.this.f701n;
                            } else {
                                i = C1393g.this.f700m;
                                z = false;
                            }
                        } else if (i5 >= width) {
                            i = C1393g.this.f701n;
                        } else {
                            i = C1393g.this.f700m;
                            z = false;
                        }
                    } else if (i5 >= width) {
                        i = C1393g.this.f701n;
                    } else {
                        i = C1393g.this.f700m;
                        z = false;
                    }
                }
                if (C1393g.this.f707t == null) {
                    Rect rect4 = new Rect();
                    C1393g.this.f707t.getGlobalVisibleRect(rect4);
                    if (rect4.left != 0 ? rect4.right != C1393g.this.f669Q || !"right".equals(C1393g.this.f664L) : !"left".equals(C1393g.this.f664L)) {
                        z4 = false;
                    }
                }
                if ("bounce".equalsIgnoreCase(C1393g.this.f656D)) {
                    z2 = z4;
                    z3 = z;
                } else {
                    i = C1393g.this.f700m;
                    C1393g.this.f656D = null;
                    z3 = false;
                    z2 = false;
                }
                int i6 = i;
                C1393g c1393g3 = C1393g.this;
                int iM1002a = c1393g3.m1002a(c1393g3.f706s);
                C1393g c1393g4 = C1393g.this;
                valueAnimatorM1007a = c1393g4.m1007a(c1393g4.f706s, iM1002a, i6, z3, z2);
                if (valueAnimatorM1007a == null) {
                    valueAnimatorM1007a.start();
                    return;
                }
                return;
            }
            i = C1393g.this.f701n;
            z = true;
            if (C1393g.this.f707t == null) {
            }
            if ("bounce".equalsIgnoreCase(C1393g.this.f656D)) {
            }
            int i62 = i;
            C1393g c1393g32 = C1393g.this;
            int iM1002a2 = c1393g32.m1002a(c1393g32.f706s);
            C1393g c1393g42 = C1393g.this;
            valueAnimatorM1007a = c1393g42.m1007a(c1393g42.f706s, iM1002a2, i62, z3, z2);
            if (valueAnimatorM1007a == null) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$c */
    class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:54:0x0201  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0216  */
        /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onGlobalLayout() throws JSONException {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            ValueAnimator valueAnimatorM1006a;
            C1393g.this.f706s.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C1393g c1393g = C1393g.this;
            boolean z = true;
            int i6 = 0;
            if (c1393g.m1041d(c1393g.f664L)) {
                int i7 = C1393g.this.f701n;
                int i8 = C1393g.this.f703p;
                if (!"bounce".equalsIgnoreCase(C1393g.this.f656D)) {
                    i6 = i7;
                    i3 = i8;
                    C1393g c1393g2 = C1393g.this;
                    int iM1002a = c1393g2.m1002a(c1393g2.f706s);
                    C1393g c1393g3 = C1393g.this;
                    valueAnimatorM1006a = c1393g3.m1006a(c1393g3.f706s, iM1002a, i6, z);
                    if (valueAnimatorM1006a != null) {
                        valueAnimatorM1006a.start();
                    }
                    C1393g c1393g4 = C1393g.this;
                    int iM1002a2 = c1393g4.m1002a(c1393g4.f707t);
                    if (C1393g.this.f707t == null) {
                        C1393g c1393g5 = C1393g.this;
                        ValueAnimator valueAnimatorM1006a2 = c1393g5.m1006a(c1393g5.f707t, iM1002a2, i3, z);
                        if (valueAnimatorM1006a2 != null) {
                            valueAnimatorM1006a2.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                i4 = C1393g.this.f700m;
                i5 = C1393g.this.f702o;
                C1393g.this.f656D = null;
                i6 = i4;
                i3 = i5;
            } else if ("bounce".equalsIgnoreCase(C1393g.this.f656D)) {
                i4 = C1393g.this.f700m;
                i5 = C1393g.this.f702o;
                C1393g.this.f656D = null;
                i6 = i4;
                i3 = i5;
            } else {
                int i9 = C1393g.this.f669Q;
                C1393g c1393g6 = C1393g.this;
                int iM1002a3 = c1393g6.m1002a(c1393g6.f707t);
                C1393g c1393g7 = C1393g.this;
                int iM1024b = c1393g7.m1024b(c1393g7.f707t) + iM1002a3;
                C1393g c1393g8 = C1393g.this;
                c1393g8.m1002a(c1393g8.f706s);
                C1393g.this.f706s.getWidth();
                if (C1393g.this.f706s.getWidth() >= C1393g.this.f669Q) {
                    if (iM1002a3 <= 0 && iM1024b > 0) {
                        if (iM1024b > 0) {
                            C1393g c1393g9 = C1393g.this;
                            if (iM1024b < c1393g9.m1024b(c1393g9.f707t)) {
                                C1393g c1393g10 = C1393g.this;
                                if (iM1024b >= c1393g10.m1024b(c1393g10.f707t) / 2) {
                                    i6 = C1393g.this.f701n;
                                    i3 = C1393g.this.f703p;
                                    C1393g c1393g22 = C1393g.this;
                                    int iM1002a4 = c1393g22.m1002a(c1393g22.f706s);
                                    C1393g c1393g32 = C1393g.this;
                                    valueAnimatorM1006a = c1393g32.m1006a(c1393g32.f706s, iM1002a4, i6, z);
                                    if (valueAnimatorM1006a != null) {
                                    }
                                    C1393g c1393g42 = C1393g.this;
                                    int iM1002a22 = c1393g42.m1002a(c1393g42.f707t);
                                    if (C1393g.this.f707t == null) {
                                    }
                                } else {
                                    i = C1393g.this.f700m;
                                    i2 = C1393g.this.f702o;
                                    i6 = i;
                                    i3 = i2;
                                }
                            }
                        }
                        C1393g c1393g11 = C1393g.this;
                        if (iM1024b == c1393g11.m1024b(c1393g11.f707t)) {
                            C1393g.this.m1031b(true);
                            C1393g c1393g12 = C1393g.this;
                            c1393g12.m1012a(c1393g12.f706s, C1393g.this.f701n);
                            C1393g c1393g13 = C1393g.this;
                            c1393g13.m1012a(c1393g13.f707t, C1393g.this.f703p);
                            boolean unused = C1393g.f652j0 = false;
                            return;
                        }
                        C1393g.this.m1031b(false);
                        C1393g c1393g14 = C1393g.this;
                        c1393g14.m1012a(c1393g14.f706s, C1393g.this.f700m);
                        C1393g c1393g15 = C1393g.this;
                        c1393g15.m1012a(c1393g15.f707t, C1393g.this.f702o);
                        boolean unused2 = C1393g.f652j0 = false;
                        return;
                    }
                    if (iM1002a3 >= i9 || i9 > iM1024b) {
                        C1393g.this.m1031b(false);
                        C1393g c1393g16 = C1393g.this;
                        c1393g16.m1012a(c1393g16.f706s, C1393g.this.f700m);
                        C1393g c1393g17 = C1393g.this;
                        c1393g17.m1012a(c1393g17.f707t, C1393g.this.f702o);
                        boolean unused3 = C1393g.f652j0 = false;
                        return;
                    }
                    int i10 = i9 - iM1002a3;
                    if (i10 > 0) {
                        C1393g c1393g18 = C1393g.this;
                        if (i10 < c1393g18.m1024b(c1393g18.f707t)) {
                            C1393g c1393g19 = C1393g.this;
                            if (i10 >= c1393g19.m1024b(c1393g19.f707t) / 2) {
                                i6 = C1393g.this.f701n;
                                i3 = C1393g.this.f703p;
                                C1393g c1393g222 = C1393g.this;
                                int iM1002a42 = c1393g222.m1002a(c1393g222.f706s);
                                C1393g c1393g322 = C1393g.this;
                                valueAnimatorM1006a = c1393g322.m1006a(c1393g322.f706s, iM1002a42, i6, z);
                                if (valueAnimatorM1006a != null) {
                                }
                                C1393g c1393g422 = C1393g.this;
                                int iM1002a222 = c1393g422.m1002a(c1393g422.f707t);
                                if (C1393g.this.f707t == null) {
                                }
                            } else {
                                i = C1393g.this.f700m;
                                i2 = C1393g.this.f702o;
                                i6 = i;
                                i3 = i2;
                            }
                        }
                    }
                    C1393g c1393g20 = C1393g.this;
                    if (i10 == c1393g20.m1024b(c1393g20.f707t)) {
                        C1393g.this.m1031b(true);
                        C1393g c1393g21 = C1393g.this;
                        c1393g21.m1012a(c1393g21.f706s, C1393g.this.f701n);
                        C1393g c1393g23 = C1393g.this;
                        c1393g23.m1012a(c1393g23.f707t, C1393g.this.f703p);
                        boolean unused4 = C1393g.f652j0 = false;
                        return;
                    }
                    C1393g.this.m1031b(false);
                    C1393g c1393g24 = C1393g.this;
                    c1393g24.m1012a(c1393g24.f706s, C1393g.this.f700m);
                    C1393g c1393g25 = C1393g.this;
                    c1393g25.m1012a(c1393g25.f707t, C1393g.this.f702o);
                    boolean unused5 = C1393g.f652j0 = false;
                    return;
                }
                Rect rect = new Rect();
                C1393g.this.f706s.getGlobalVisibleRect(rect);
                int i11 = rect.right - rect.left;
                int width = C1393g.this.f706s.getWidth() / 2;
                if (rect.left == 0) {
                    if (i11 <= width) {
                        i6 = C1393g.this.f701n;
                        i3 = C1393g.this.f703p;
                        C1393g c1393g2222 = C1393g.this;
                        int iM1002a422 = c1393g2222.m1002a(c1393g2222.f706s);
                        C1393g c1393g3222 = C1393g.this;
                        valueAnimatorM1006a = c1393g3222.m1006a(c1393g3222.f706s, iM1002a422, i6, z);
                        if (valueAnimatorM1006a != null) {
                        }
                        C1393g c1393g4222 = C1393g.this;
                        int iM1002a2222 = c1393g4222.m1002a(c1393g4222.f707t);
                        if (C1393g.this.f707t == null) {
                        }
                    } else {
                        i = C1393g.this.f700m;
                        i2 = C1393g.this.f702o;
                        i6 = i;
                        i3 = i2;
                    }
                } else if (C1393g.this.f669Q != rect.right) {
                    i3 = 0;
                } else if (i11 <= width) {
                    i6 = C1393g.this.f701n;
                    i3 = C1393g.this.f703p;
                    C1393g c1393g22222 = C1393g.this;
                    int iM1002a4222 = c1393g22222.m1002a(c1393g22222.f706s);
                    C1393g c1393g32222 = C1393g.this;
                    valueAnimatorM1006a = c1393g32222.m1006a(c1393g32222.f706s, iM1002a4222, i6, z);
                    if (valueAnimatorM1006a != null) {
                    }
                    C1393g c1393g42222 = C1393g.this;
                    int iM1002a22222 = c1393g42222.m1002a(c1393g42222.f707t);
                    if (C1393g.this.f707t == null) {
                    }
                } else {
                    i = C1393g.this.f700m;
                    i2 = C1393g.this.f702o;
                    i6 = i;
                    i3 = i2;
                }
            }
            z = false;
            C1393g c1393g222222 = C1393g.this;
            int iM1002a42222 = c1393g222222.m1002a(c1393g222222.f706s);
            C1393g c1393g322222 = C1393g.this;
            valueAnimatorM1006a = c1393g322222.m1006a(c1393g322222.f706s, iM1002a42222, i6, z);
            if (valueAnimatorM1006a != null) {
            }
            C1393g c1393g422222 = C1393g.this;
            int iM1002a222222 = c1393g422222.m1002a(c1393g422222.f707t);
            if (C1393g.this.f707t == null) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$d */
    class d implements Animator.AnimatorListener {

        /* renamed from: a */
        final /* synthetic */ boolean f717a;

        /* renamed from: b */
        final /* synthetic */ boolean f718b;

        /* renamed from: c */
        final /* synthetic */ View f719c;

        /* renamed from: d */
        final /* synthetic */ int f720d;

        d(boolean z, boolean z2, View view, int i) {
            this.f717a = z;
            this.f718b = z2;
            this.f719c = view;
            this.f720d = i;
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x01ae  */
        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onAnimationEnd(Animator animator) throws JSONException {
            C1388b c1388b;
            String str;
            KeyEvent.Callback callback;
            if (C1393g.this.f671S) {
                C1393g.this.f671S = false;
                C1393g c1393g = C1393g.this;
                boolean z = this.f717a;
                c1393g.m1018a("end", z, this.f718b, z ? "100" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
            }
            if (this.f717a) {
                if (this.f719c == C1393g.this.f706s && C1393g.this.f704q != null) {
                    C1393g c1393g2 = C1393g.this;
                    int iM1002a = c1393g2.m1002a(c1393g2.f706s);
                    if (iM1002a <= (-C1393g.this.f706s.getWidth()) || iM1002a >= C1393g.this.f669Q) {
                        C1393g.this.f704q.popFromViewStack();
                    }
                }
            } else if (this.f719c == C1393g.this.f707t) {
                C1393g c1393g3 = C1393g.this;
                int iM1002a2 = c1393g3.m1002a(c1393g3.f707t);
                if (iM1002a2 <= (-C1393g.this.f669Q) || iM1002a2 >= C1393g.this.f669Q) {
                    if (Integer.MAX_VALUE != C1393g.this.f674V && C1393g.this.f674V != iM1002a2) {
                        C1393g c1393g4 = C1393g.this;
                        c1393g4.m1029b(c1393g4.f707t, C1393g.this.f674V);
                    }
                    C1393g.this.f674V = Integer.MAX_VALUE;
                }
                if (!(this.f719c instanceof INativeView) && C1393g.this.f705r != null) {
                    C1393g c1393g5 = C1393g.this;
                    int iM1002a3 = c1393g5.m1002a(c1393g5.f707t);
                    C1393g c1393g6 = C1393g.this;
                    if (iM1002a3 <= (-c1393g6.m1024b(c1393g6.f707t)) || iM1002a3 >= C1393g.this.f669Q) {
                        C1393g.this.f705r.popFromViewStack();
                    }
                }
            }
            C1393g.this.m1012a(this.f719c, this.f720d);
            View view = this.f719c;
            if (view != null) {
                if (this.f718b) {
                    c1388b = null;
                    str = null;
                    if (!"hide".equalsIgnoreCase(str) || AbsoluteConst.EVENTS_CLOSE.equalsIgnoreCase(str)) {
                        callback = this.f719c;
                        if (!(callback instanceof INativeView)) {
                            String viewId = ((INativeView) callback).getViewId();
                            String viewUUId = ((INativeView) this.f719c).getViewUUId();
                            if (str.equalsIgnoreCase(AbsoluteConst.EVENTS_CLOSE)) {
                                str = "view_close";
                            }
                            C1393g.this.f704q.obtainWindowMgr().processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{C1393g.this.f704q.obtainWebView(), "nativeobj", str, JSONUtil.createJSONArray("['" + viewId + "','" + viewUUId + "']")});
                        } else if (c1388b != null) {
                            c1388b.obtainWindowMgr().processEvent(IMgr.MgrType.FeatureMgr, 1, new Object[]{c1388b.obtainWebView(), AbsoluteConst.F_UI, "execMethod", JSONUtil.createJSONArray("[\"NWindow\",\"" + str + "\",[\"" + c1388b.obtainWebView().getWebviewUUID() + "\",[null,null,null]]]")});
                        }
                    }
                } else {
                    if (view == C1393g.this.f706s) {
                        c1388b = C1393g.this.f704q;
                        str = this.f717a ? C1393g.this.f710w : C1393g.this.f712y;
                    } else if (this.f719c == C1393g.this.f707t) {
                        c1388b = C1393g.this.f705r;
                        str = this.f717a ? C1393g.this.f653A : C1393g.this.f655C;
                    }
                    if (!"hide".equalsIgnoreCase(str)) {
                        callback = this.f719c;
                        if (!(callback instanceof INativeView)) {
                        }
                    }
                }
            }
            if (C1393g.this.f675W <= 1) {
                boolean unused = C1393g.f652j0 = false;
                C1393g.this.f707t = null;
            }
            if (C1393g.this.f675W >= 1) {
                C1393g.m1051h(C1393g.this);
            }
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // io.dcloud.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C1393g.m1048g(C1393g.this);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$e */
    class e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        final /* synthetic */ View f722a;

        e(View view) {
            this.f722a = view;
        }

        @Override // io.dcloud.nineoldandroids.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.f722a.getLayoutParams();
            View view = this.f722a;
            if (view instanceof INativeView) {
                C1393g.this.m1029b(view, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                this.f722a.requestLayout();
                this.f722a.invalidate();
            } else {
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ViewHelper.setX(view, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    return;
                }
                if (layoutParams instanceof AbsoluteLayout.LayoutParams) {
                    try {
                        ViewHelper.setX(this.f722a, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                    } catch (Exception unused) {
                        ViewHelper.setX(this.f722a, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                    this.f722a.requestLayout();
                }
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.core.ui.g$f */
    class f implements ViewTreeObserver.OnGlobalLayoutListener {
        f() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws JSONException {
            int iM1024b;
            int i;
            boolean z;
            int iM1024b2;
            C1393g.this.f706s.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            C1393g c1393g = C1393g.this;
            int iM1024b3 = 0;
            if (!c1393g.m1041d(c1393g.f664L)) {
                View view = (View) C1393g.this.f706s.getParent();
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr);
                C1393g.this.f706s.getLocationOnScreen(new int[2]);
                C1393g.this.f707t.getLocationOnScreen(iArr2);
                int width = iArr[0] + view.getWidth();
                C1393g.this.f706s.getWidth();
                int i2 = iArr2[0];
                C1393g c1393g2 = C1393g.this;
                int iM1024b4 = i2 + c1393g2.m1024b(c1393g2.f707t);
                int i3 = iArr2[0];
                int i4 = iArr[0];
                if (i3 <= i4 && i4 < iM1024b4) {
                    int i5 = iM1024b4 - i4;
                    if (i5 > 0) {
                        C1393g c1393g3 = C1393g.this;
                        if (i5 < c1393g3.m1024b(c1393g3.f707t)) {
                            C1393g c1393g4 = C1393g.this;
                            if (i5 <= c1393g4.m1024b(c1393g4.f707t) / 2) {
                                C1393g c1393g5 = C1393g.this;
                                iM1024b2 = c1393g5.m1024b(c1393g5.f707t);
                                i = -iM1024b2;
                                iM1024b3 = i;
                                iM1024b = 0;
                                z = true;
                            } else {
                                C1393g c1393g6 = C1393g.this;
                                iM1024b = c1393g6.m1024b(c1393g6.f707t);
                            }
                        }
                    }
                    C1393g c1393g7 = C1393g.this;
                    if (i5 == c1393g7.m1024b(c1393g7.f707t)) {
                        C1393g.this.m1020a(false, true);
                        C1393g c1393g8 = C1393g.this;
                        View view2 = c1393g8.f706s;
                        C1393g c1393g9 = C1393g.this;
                        c1393g8.m1012a(view2, c1393g9.m1024b(c1393g9.f707t));
                        C1393g c1393g10 = C1393g.this;
                        c1393g10.m1012a(c1393g10.f707t, 0);
                        boolean unused = C1393g.f652j0 = false;
                        return;
                    }
                    C1393g.this.m1020a(true, true);
                    C1393g c1393g11 = C1393g.this;
                    c1393g11.m1012a(c1393g11.f706s, 0);
                    C1393g c1393g12 = C1393g.this;
                    View view3 = c1393g12.f707t;
                    C1393g c1393g13 = C1393g.this;
                    c1393g12.m1012a(view3, -c1393g13.m1024b(c1393g13.f707t));
                    boolean unused2 = C1393g.f652j0 = false;
                    return;
                }
                if (i3 >= width || width > iM1024b4) {
                    C1393g.this.m1020a(true, true);
                    C1393g c1393g14 = C1393g.this;
                    c1393g14.m1012a(c1393g14.f706s, 0);
                    C1393g c1393g15 = C1393g.this;
                    c1393g15.m1012a(c1393g15.f707t, C1393g.this.f669Q);
                    boolean unused3 = C1393g.f652j0 = false;
                    return;
                }
                int i6 = width - i3;
                if (i6 > 0) {
                    C1393g c1393g16 = C1393g.this;
                    if (i6 < c1393g16.m1024b(c1393g16.f707t)) {
                        C1393g c1393g17 = C1393g.this;
                        if (i6 <= c1393g17.m1024b(c1393g17.f707t) / 2) {
                            i = C1393g.this.f669Q;
                            iM1024b3 = i;
                            iM1024b = 0;
                            z = true;
                        } else {
                            C1393g c1393g18 = C1393g.this;
                            int i7 = -c1393g18.m1024b(c1393g18.f707t);
                            int i8 = C1393g.this.f669Q;
                            C1393g c1393g19 = C1393g.this;
                            iM1024b = i7;
                            iM1024b3 = i8 - c1393g19.m1024b(c1393g19.f707t);
                        }
                    }
                }
                C1393g c1393g20 = C1393g.this;
                if (i6 != c1393g20.m1024b(c1393g20.f707t)) {
                    C1393g.this.m1020a(true, true);
                    C1393g c1393g21 = C1393g.this;
                    c1393g21.m1012a(c1393g21.f706s, 0);
                    C1393g c1393g22 = C1393g.this;
                    c1393g22.m1012a(c1393g22.f707t, C1393g.this.f669Q);
                    boolean unused4 = C1393g.f652j0 = false;
                    return;
                }
                C1393g.this.m1020a(false, true);
                C1393g c1393g23 = C1393g.this;
                View view4 = c1393g23.f706s;
                C1393g c1393g24 = C1393g.this;
                c1393g23.m1012a(view4, -c1393g24.m1024b(c1393g24.f707t));
                C1393g c1393g25 = C1393g.this;
                View view5 = c1393g25.f707t;
                int i9 = C1393g.this.f669Q;
                C1393g c1393g26 = C1393g.this;
                c1393g25.m1012a(view5, i9 - c1393g26.m1024b(c1393g26.f707t));
                boolean unused5 = C1393g.f652j0 = false;
                return;
                z = false;
            } else if ("right".equals(C1393g.this.f664L)) {
                i = C1393g.this.f669Q;
                iM1024b3 = i;
                iM1024b = 0;
                z = true;
            } else {
                if ("left".equals(C1393g.this.f664L)) {
                    C1393g c1393g27 = C1393g.this;
                    iM1024b2 = c1393g27.m1024b(c1393g27.f707t);
                    i = -iM1024b2;
                    iM1024b3 = i;
                }
                iM1024b = 0;
                z = true;
            }
            C1393g c1393g28 = C1393g.this;
            int iM1002a = c1393g28.m1002a(c1393g28.f706s);
            if (iM1002a != 0) {
                C1393g c1393g29 = C1393g.this;
                ValueAnimator valueAnimatorM1007a = c1393g29.m1007a(c1393g29.f706s, iM1002a, iM1024b, z, true);
                if (valueAnimatorM1007a != null) {
                    valueAnimatorM1007a.start();
                }
            }
            C1393g c1393g30 = C1393g.this;
            int iM1002a2 = c1393g30.m1002a(c1393g30.f707t);
            C1393g c1393g31 = C1393g.this;
            ValueAnimator valueAnimatorM1007a2 = c1393g31.m1007a(c1393g31.f707t, iM1002a2, iM1024b3, z, true);
            if (valueAnimatorM1007a2 != null) {
                valueAnimatorM1007a2.start();
            }
        }
    }

    public C1393g(IFrameView iFrameView, Context context) {
        f652j0 = false;
        this.f675W = 0;
        if (iFrameView instanceof C1388b) {
            this.f704q = (C1388b) iFrameView;
            if (this.f676X == null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                this.f676X = displayMetrics;
                int i = displayMetrics.widthPixels;
                this.f669Q = i;
                this.f670R = i;
            }
        }
        this.f693h = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f696i0 = Pattern.compile(this.f694h0);
    }

    /* renamed from: g */
    static /* synthetic */ int m1048g(C1393g c1393g) {
        int i = c1393g.f675W;
        c1393g.f675W = i + 1;
        return i;
    }

    /* renamed from: h */
    static /* synthetic */ int m1051h(C1393g c1393g) {
        int i = c1393g.f675W;
        c1393g.f675W = i - 1;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r5 != 3) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048 A[PHI: r2
  0x0048: PHI (r2v16 int) = (r2v15 int), (r2v19 int) binds: [B:12:0x003e, B:15:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0072 A[PHI: r2
  0x0072: PHI (r2v9 int) = (r2v8 int), (r2v12 int) binds: [B:26:0x0068, B:29:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0082 A[PHI: r0 r2
  0x0082: PHI (r0v8 float) = (r0v7 float), (r0v7 float), (r0v13 float), (r0v13 float) binds: [B:32:0x0078, B:35:0x0080, B:18:0x004e, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r2v13 int) = (r2v10 int), (r2v11 int), (r2v17 int), (r2v18 int) binds: [B:32:0x0078, B:35:0x0080, B:18:0x004e, B:21:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1040d(MotionEvent motionEvent) {
        int i;
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float f2 = (int) (rawX - this.f695i);
                this.f695i = rawX;
                float fM1001a = m1001a(f2);
                float fM1002a = m1002a(this.f706s) + fM1001a;
                float fM1002a2 = fM1001a + m1002a(this.f707t);
                if ("right".equals(this.f664L)) {
                    int i2 = this.f701n;
                    if (fM1002a >= i2) {
                        fM1002a = i2;
                        i = this.f703p;
                        if (fM1002a2 < i) {
                            fM1002a2 = i;
                            m1029b(this.f706s, (int) fM1002a);
                            m1029b(this.f707t, (int) fM1002a2);
                        } else {
                            i = this.f702o;
                            if (fM1002a2 <= i) {
                            }
                            m1029b(this.f706s, (int) fM1002a);
                            m1029b(this.f707t, (int) fM1002a2);
                        }
                    } else {
                        i2 = this.f700m;
                        if (fM1002a <= i2) {
                        }
                        i = this.f703p;
                        if (fM1002a2 < i) {
                        }
                    }
                } else {
                    if ("left".equals(this.f664L)) {
                        int i3 = this.f700m;
                        if (fM1002a >= i3) {
                            fM1002a = i3;
                            i = this.f702o;
                            if (fM1002a2 >= i) {
                                i = this.f703p;
                                if (fM1002a2 <= i) {
                                }
                            }
                        } else {
                            i3 = this.f701n;
                            if (fM1002a <= i3) {
                            }
                            i = this.f702o;
                            if (fM1002a2 >= i) {
                            }
                        }
                    }
                    m1029b(this.f706s, (int) fM1002a);
                    m1029b(this.f707t, (int) fM1002a2);
                }
            }
            return true;
        }
        this.f691g = false;
        if (this.f660H) {
            m1011a();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r4 != 3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053 A[PHI: r4
  0x0053: PHI (r4v11 int) = (r4v9 int), (r4v10 int), (r4v13 int), (r4v14 int) binds: [B:20:0x0049, B:23:0x0051, B:12:0x002f, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1047f(MotionEvent motionEvent) {
        int i;
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.f695i;
                this.f695i = rawX;
                float fM1002a = m1002a(this.f707t) + f2;
                if ("right".equals(this.f664L)) {
                    i = this.f703p;
                    if (fM1002a > i) {
                        fM1002a = i;
                        m1029b(this.f707t, (int) fM1002a);
                    } else {
                        i = this.f702o;
                        if (fM1002a < i) {
                        }
                        m1029b(this.f707t, (int) fM1002a);
                    }
                } else {
                    if ("left".equals(this.f664L)) {
                        i = this.f702o;
                        if (fM1002a <= i) {
                            i = this.f703p;
                            if (fM1002a < i) {
                            }
                        }
                    }
                    m1029b(this.f707t, (int) fM1002a);
                }
            }
            return true;
        }
        this.f691g = false;
        if (this.f660H) {
            m1037c();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r4 != 3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0057 A[PHI: r4
  0x0057: PHI (r4v12 int) = (r4v10 int), (r4v11 int), (r4v14 int), (r4v15 int) binds: [B:20:0x004d, B:23:0x0055, B:12:0x0033, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1050g(MotionEvent motionEvent) {
        int i;
        float rawX = motionEvent.getRawX();
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                float f2 = rawX - this.f695i;
                this.f695i = rawX;
                float fM1002a = m1002a(this.f706s) + m1001a(f2);
                if ("right".equals(this.f664L)) {
                    i = this.f701n;
                    if (fM1002a > i) {
                        fM1002a = i;
                        m1029b(this.f706s, (int) fM1002a);
                    } else {
                        i = this.f700m;
                        if (fM1002a < i) {
                        }
                        m1029b(this.f706s, (int) fM1002a);
                    }
                } else {
                    if ("left".equals(this.f664L)) {
                        i = this.f700m;
                        if (fM1002a <= i) {
                            i = this.f701n;
                            if (fM1002a < i) {
                            }
                        }
                    }
                    m1029b(this.f706s, (int) fM1002a);
                }
            }
            return true;
        }
        this.f691g = false;
        if (this.f660H) {
            m1039d();
        }
        return false;
    }

    /* renamed from: h */
    private boolean m1052h() {
        this.f700m = m1002a(this.f706s);
        if ("right".equals(this.f664L)) {
            int i = this.f709v;
            if (Integer.MAX_VALUE != i) {
                this.f701n = i;
                return this.f700m != i;
            }
            this.f701n = this.f669Q;
            View view = this.f707t;
            if (view == null) {
                if (view != null || this.f700m >= 0) {
                    return true;
                }
                this.f701n = 0;
                return true;
            }
            if ("bounce".equalsIgnoreCase(this.f656D)) {
                this.f701n = this.f700m + (m1024b(this.f706s) / 2);
                return true;
            }
            if (m1024b(this.f707t) >= this.f669Q) {
                return true;
            }
            int iM1002a = m1002a(this.f706s);
            int iM1002a2 = m1002a(this.f707t);
            int iM1002a3 = m1002a(this.f707t) + m1024b(this.f707t);
            if (iM1002a2 == 0 && iM1002a3 == iM1002a) {
                return false;
            }
            boolean z = this.f659G;
            if (!z && iM1002a2 == 0) {
                this.f701n = m1024b(this.f707t);
                return true;
            }
            if (z && iM1002a3 == 0) {
                this.f701n = m1024b(this.f707t);
                return true;
            }
            if (this.f669Q != iM1002a3) {
                return true;
            }
            this.f701n = 0;
            return true;
        }
        if (!"left".equals(this.f664L)) {
            return true;
        }
        int i2 = this.f709v;
        if (Integer.MAX_VALUE != i2) {
            this.f701n = i2;
            return this.f700m != i2;
        }
        this.f701n = -m1024b(this.f706s);
        View view2 = this.f707t;
        if (view2 == null) {
            if (view2 != null || this.f700m <= 0) {
                return true;
            }
            this.f701n = 0;
            return true;
        }
        if ("bounce".equalsIgnoreCase(this.f656D)) {
            this.f701n = this.f700m - (m1024b(this.f706s) / 2);
            return true;
        }
        if (m1024b(this.f707t) >= this.f669Q) {
            return true;
        }
        int iM1002a4 = m1002a(this.f706s) + m1024b(this.f706s);
        int iM1002a5 = m1002a(this.f707t);
        int iM1002a6 = m1002a(this.f707t) + m1024b(this.f707t);
        int i3 = this.f669Q;
        if (i3 == iM1002a6 && iM1002a5 == iM1002a4) {
            return false;
        }
        boolean z2 = this.f659G;
        if (!z2 && i3 == iM1002a6) {
            this.f701n = -m1024b(this.f707t);
            return true;
        }
        if (z2 && i3 == iM1002a5) {
            this.f701n = -m1024b(this.f707t);
            return true;
        }
        if (iM1002a5 != 0) {
            return true;
        }
        this.f701n = 0;
        return true;
    }

    /* renamed from: i */
    private void m1053i() {
        float f2 = this.f700m;
        this.f678Z = f2;
        float f3 = this.f701n;
        this.f680a0 = f3;
        this.f684c0 = f2;
        this.f682b0 = f2;
        float fAbs = Math.abs(f3 - f2);
        this.f686d0 = fAbs;
        this.f688e0 = (fAbs * this.f677Y) / 100.0f;
        this.f690f0 = true;
        this.f692g0 = false;
    }

    /* renamed from: j */
    private boolean m1056j() {
        return "right".equals(this.f664L) ? m1002a(this.f707t) != 0 : ("left".equals(this.f664L) && m1002a(this.f707t) + m1024b(this.f707t) == this.f669Q) ? false : true;
    }

    /* renamed from: k */
    private void m1058k() {
        float fM1002a = m1002a(this.f706s);
        this.f684c0 = fM1002a;
        if (this.f690f0) {
            float f2 = this.f678Z;
            if (fM1002a == f2) {
                this.f692g0 = true;
                this.f690f0 = false;
                this.f682b0 = f2;
                m1017a(WXGesture.MOVE, false, WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
                return;
            }
        }
        if (Math.abs(fM1002a - this.f682b0) >= this.f688e0) {
            this.f690f0 = true;
            this.f692g0 = true;
            m1017a(WXGesture.MOVE, false, "" + ((int) ((Math.abs(this.f684c0 - this.f678Z) / this.f686d0) * 100.0f)));
            this.f682b0 = this.f684c0;
            return;
        }
        if (this.f692g0) {
            float f3 = this.f684c0;
            float f4 = this.f680a0;
            if (f3 == f4) {
                this.f692g0 = false;
                this.f690f0 = true;
                this.f682b0 = f4;
                m1017a(WXGesture.MOVE, false, "100");
            }
        }
    }

    /* renamed from: e */
    public HashMap m1073e() {
        C1388b c1388b = this.f704q;
        if (c1388b == null || c1388b.obtainFrameOptions() == null) {
            return null;
        }
        return this.f704q.obtainFrameOptions().dragData;
    }

    /* renamed from: c */
    public void m1071c(boolean z) {
        this.f679a = z;
    }

    /* renamed from: c */
    public boolean m1072c(MotionEvent motionEvent) {
        View view;
        View view2;
        if (!this.f691g) {
            return false;
        }
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        if (BaseInfo.sDoingAnimation) {
            if (this.f673U) {
                return false;
            }
            this.f673U = true;
            motionEvent.setAction(3);
        }
        if (this.f679a && !this.f691g) {
            return true;
        }
        if (this.f689f == null) {
            this.f689f = VelocityTracker.obtain();
        }
        if (this.f661I == -1 || f652j0) {
            return false;
        }
        if (2 == motionEvent.getAction()) {
            m1058k();
            if ("left".equals(this.f664L)) {
                if (motionEvent.getRawX() < this.f695i) {
                    this.f689f.addMovement(motionEvent);
                }
            } else if ("right".equals(this.f664L) && motionEvent.getRawX() > this.f695i) {
                this.f689f.addMovement(motionEvent);
            }
        }
        if (1 == motionEvent.getAction() || 3 == motionEvent.getAction()) {
            this.f689f.addMovement(motionEvent);
        }
        if (this.f672T) {
            return m1043e(motionEvent);
        }
        boolean z = this.f657E;
        if (z && this.f658F && this.f659G) {
            if ((!m1022a(this.f704q) && !m1022a(this.f705r)) || ((view2 = this.f707t) != null && (view2 instanceof INativeView))) {
                return m1040d(motionEvent);
            }
        } else if (z && !this.f658F && this.f659G) {
            if ((!m1022a(this.f704q) && !m1022a(this.f705r)) || ((view = this.f707t) != null && (view instanceof INativeView))) {
                return m1047f(motionEvent);
            }
        } else if (z && !this.f659G && this.f658F) {
            if (!m1022a(this.f704q) && !m1022a(this.f705r)) {
                return m1050g(motionEvent);
            }
        } else if (!z && this.f658F && !m1022a(this.f704q)) {
            return m1050g(motionEvent);
        }
        return true;
    }

    /* renamed from: e */
    private boolean m1044e(String str) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        this.f706s = this.f704q.obtainMainView();
        this.f709v = Integer.MAX_VALUE;
        this.f711x = Integer.MAX_VALUE;
        this.f710w = null;
        this.f712y = null;
        HashMap mapM1073e = m1073e();
        if (mapM1073e == null || !mapM1073e.containsKey(str)) {
            return false;
        }
        DragBean dragBean = (DragBean) mapM1073e.get(str);
        if (dragBean != null) {
            this.f663K = dragBean.dragCbId;
            this.f662J = dragBean.dragCallBackWebView;
            JSONObject jSONObject3 = dragBean.dragCurrentViewOp;
            try {
                this.f665M = JSONUtil.getString(jSONObject3, "direction");
                if (jSONObject3.has("moveMode")) {
                    String string = JSONUtil.getString(jSONObject3, "moveMode");
                    this.f656D = string;
                    this.f658F = "followFinger".equalsIgnoreCase(string) || "follow".equalsIgnoreCase(this.f656D) || "bounce".equalsIgnoreCase(this.f656D);
                }
                this.f677Y = 20.0f;
                if (jSONObject3.has("callbackStep")) {
                    try {
                        if (this.f696i0.matcher(jSONObject3.getString("callbackStep")).find()) {
                            this.f677Y = Integer.valueOf(r2).intValue();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (jSONObject3.has("over") && (jSONObject2 = JSONUtil.getJSONObject(jSONObject3, "over")) != null) {
                    if (jSONObject2.has("left")) {
                        this.f709v = PdrUtil.parseInt(JSONUtil.getString(jSONObject2, "left"), this.f669Q, Integer.MAX_VALUE);
                    }
                    if (jSONObject2.has("action")) {
                        this.f710w = JSONUtil.getString(jSONObject2, "action");
                    }
                }
                if (jSONObject3.has(BindingXConstants.STATE_CANCEL) && (jSONObject = JSONUtil.getJSONObject(jSONObject3, BindingXConstants.STATE_CANCEL)) != null) {
                    if (jSONObject.has("left")) {
                        this.f711x = PdrUtil.parseInt(JSONUtil.getString(jSONObject, "left"), this.f669Q, Integer.MAX_VALUE);
                    }
                    if (jSONObject.has("action")) {
                        this.f712y = JSONUtil.getString(jSONObject, "action");
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public void m1070b(MotionEvent motionEvent) {
        DisplayMetrics displayMetrics = this.f676X;
        if (displayMetrics != null) {
            this.f669Q = displayMetrics.widthPixels;
        }
        this.f668P = motionEvent.getRawX();
        float rawX = motionEvent.getRawX();
        this.f695i = rawX;
        this.f698k = rawX;
        this.f697j = motionEvent.getRawY();
        this.f691g = false;
        this.f657E = false;
        this.f708u = false;
        this.f673U = false;
        this.f661I = -1;
        this.f704q.obtainWebView().loadUrl("javascript:window.__needNotifyNative__=true;");
        this.f704q.obtainWebView().setWebviewProperty("needTouchEvent", AbsoluteConst.FALSE);
        this.f667O = false;
        this.f666N = this.f704q.obtainWebView().obtainWindowView().getScrollY();
        if (this.f689f == null) {
            this.f689f = VelocityTracker.obtain();
        }
        this.f689f.addMovement(motionEvent);
    }

    /* renamed from: a */
    public boolean m1069a(MotionEvent motionEvent) {
        View view;
        View view2;
        String str;
        if (this.f679a) {
            return true;
        }
        if (m1073e() != null && !BaseInfo.sDoingAnimation && !f652j0) {
            int actionMasked = motionEvent.getActionMasked();
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            if (actionMasked == 0 && motionEvent.getEdgeFlags() != 0) {
                return false;
            }
            if (actionMasked == 0) {
                m1070b(motionEvent);
            } else if (actionMasked == 1) {
                this.f708u = false;
                this.f661I = -1;
            } else if (actionMasked == 2) {
                if (this.f666N != this.f704q.obtainWebView().obtainWindowView().getScrollY()) {
                    this.f667O = true;
                }
                if (this.f667O) {
                    return false;
                }
                float f2 = rawX - this.f695i;
                if (Math.abs(f2) >= Math.abs(rawY - this.f697j)) {
                    if (this.f693h * 3 <= Math.abs(motionEvent.getRawX() - this.f668P) && AbsoluteConst.FALSE.equals(this.f704q.obtainWebView().getWebviewProperty("needTouchEvent"))) {
                        if (f2 >= 0.0f) {
                            str = "right";
                            if (!this.f708u && m1044e("right")) {
                                this.f664L = "right";
                                this.f691g = true;
                                this.f708u = true;
                            }
                        } else {
                            str = "left";
                            if (!this.f708u && m1044e("left")) {
                                this.f664L = "left";
                                this.f691g = true;
                                this.f708u = true;
                            }
                        }
                        if (-1 == this.f661I) {
                            this.f695i = rawX;
                            View viewM1068a = m1068a(str);
                            if (viewM1068a != null) {
                                HashMap mapM1073e = m1073e();
                                String strM1036c = m1036c(str);
                                if (mapM1073e != null && mapM1073e.containsKey(strM1036c)) {
                                    m1019a(((DragBean) mapM1073e.get(strM1036c)).dragBindViewOp);
                                }
                                this.f664L = str;
                                this.f691g = true;
                                this.f707t = viewM1068a;
                                this.f672T = true;
                                this.f661I = 1;
                            } else {
                                m1026b(this.f664L);
                            }
                        }
                    }
                }
            }
            if (this.f691g) {
                if (this.f672T) {
                    this.f691g = m1056j();
                } else {
                    boolean z = this.f657E;
                    if (z && this.f658F && this.f659G) {
                        if ((!m1022a(this.f704q) && !m1022a(this.f705r)) || ((view2 = this.f707t) != null && (view2 instanceof INativeView))) {
                            this.f691g = m1049g();
                        }
                    } else if (z && !this.f658F && this.f659G) {
                        if ((!m1022a(this.f704q) && !m1022a(this.f705r)) || ((view = this.f707t) != null && (view instanceof INativeView))) {
                            this.f691g = m1046f();
                        }
                    } else if (!z && this.f658F) {
                        if (!m1022a(this.f704q)) {
                            m1052h();
                        }
                    } else if (z && !this.f659G && this.f658F) {
                        if (!m1022a(this.f704q) && !m1022a(this.f705r)) {
                            this.f691g = m1052h();
                        }
                    } else {
                        this.f691g = false;
                    }
                }
            }
            if (this.f691g) {
                if (!m1022a(this.f704q)) {
                    this.f681b = this.f704q.obtainWebView().obtainWindowView().isVerticalScrollBarEnabled();
                    this.f683c = this.f704q.obtainWebView().obtainWindowView().isHorizontalScrollBarEnabled();
                    this.f704q.obtainWebView().obtainWindowView().setVerticalScrollBarEnabled(false);
                    this.f704q.obtainWebView().obtainWindowView().setHorizontalScrollBarEnabled(false);
                }
                View view3 = this.f707t;
                if (view3 != null && (view3 instanceof com.dcloud.android.widget.AbsoluteLayout)) {
                    ((com.dcloud.android.widget.AbsoluteLayout) view3).getDrag().m1071c(true);
                    if (!m1022a(this.f705r)) {
                        this.f685d = this.f705r.obtainWebView().obtainWindowView().isVerticalScrollBarEnabled();
                        this.f687e = this.f705r.obtainWebView().obtainWindowView().isHorizontalScrollBarEnabled();
                        this.f705r.obtainWebView().obtainWindowView().setVerticalScrollBarEnabled(false);
                        this.f705r.obtainWebView().obtainWindowView().setHorizontalScrollBarEnabled(false);
                    }
                }
                m1017a("start", false, WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
                m1053i();
            }
            return this.f691g;
        }
        this.f691g = false;
        return false;
    }

    /* renamed from: b */
    private int m1026b(String str) {
        View view;
        DragBean dragBean;
        int i = this.f661I;
        if (i != -1) {
            return i;
        }
        this.f705r = null;
        this.f707t = null;
        HashMap mapM1073e = m1073e();
        if (mapM1073e != null && mapM1073e.containsKey(str) && (dragBean = (DragBean) mapM1073e.get(str)) != null) {
            m1019a(dragBean.dragBindViewOp);
            IFrameView iFrameView = dragBean.dragBindWebView;
            if (iFrameView != null && (iFrameView instanceof C1388b)) {
                this.f657E = true;
                C1388b c1388b = (C1388b) iFrameView;
                this.f705r = c1388b;
                this.f707t = c1388b.obtainMainView();
            } else {
                View view2 = dragBean.nativeView;
                this.f707t = view2;
                if (view2 != null) {
                    this.f657E = true;
                }
            }
        }
        if (m1022a(this.f705r) && ((view = this.f707t) == null || !(view instanceof INativeView))) {
            this.f661I = 0;
        } else {
            if (this.f707t.getVisibility() != 0) {
                this.f705r = null;
                this.f707t = null;
                return 0;
            }
            if (this.f707t.getParent() == null && (this.f706s.getParent() instanceof FrameLayout) && !(this.f707t instanceof INativeView)) {
                this.f705r.pushToViewStack();
            }
            if (!m1021a(this.f706s, this.f707t) && !(this.f707t instanceof INativeView)) {
                this.f705r = null;
                this.f707t = null;
                return 0;
            }
            if (!(this.f707t instanceof INativeView) && this.f659G && this.f706s.getParent() != this.f707t.getParent()) {
                this.f661I = 0;
                return 0;
            }
            View view3 = this.f707t;
            if (view3 instanceof INativeView) {
                view3.bringToFront();
            }
            int iM1002a = m1002a(this.f707t);
            int iM1002a2 = m1002a(this.f706s);
            if (iM1002a2 == 0) {
                int width = this.f706s.getWidth();
                int i2 = this.f669Q;
                if (width == i2 && (iM1002a >= i2 || iM1002a <= (-m1024b(this.f707t)))) {
                    this.f674V = iM1002a;
                    boolean z = this.f658F;
                    if (z && this.f659G) {
                        if ("right".equals(str)) {
                            this.f699l = iM1002a2 - m1024b(this.f707t);
                        } else if ("left".equals(str)) {
                            this.f699l = iM1002a2 + this.f706s.getWidth();
                        }
                        m1029b(this.f707t, this.f699l);
                    } else if (!z && this.f659G) {
                        if ("right".equals(str)) {
                            this.f699l = -m1024b(this.f707t);
                        } else if ("left".equals(str)) {
                            this.f699l = this.f706s.getWidth();
                        }
                        m1029b(this.f707t, this.f699l);
                    }
                }
            }
            this.f661I = 1;
        }
        return this.f661I;
    }

    /* renamed from: f */
    private boolean m1046f() {
        this.f702o = m1002a(this.f707t);
        if ("right".equals(this.f664L)) {
            int i = this.f713z;
            if (Integer.MAX_VALUE != i) {
                this.f703p = i;
                return this.f702o != i;
            }
            this.f703p = m1024b(this.f707t);
            int i2 = this.f702o;
            if (i2 == 0 || i2 == this.f669Q) {
                return false;
            }
            if ("bounce".equalsIgnoreCase(this.f656D)) {
                this.f703p = this.f702o + (m1024b(this.f706s) / 2);
                return true;
            }
            if (this.f702o >= 0) {
                return true;
            }
            this.f703p = 0;
            return true;
        }
        if (!"left".equals(this.f664L)) {
            return true;
        }
        int i3 = this.f713z;
        if (Integer.MAX_VALUE != i3) {
            this.f703p = i3;
            return this.f702o != i3;
        }
        int iM1024b = m1024b(this.f707t);
        this.f703p = -iM1024b;
        if ("bounce".equalsIgnoreCase(this.f656D)) {
            this.f703p = this.f702o - (m1024b(this.f706s) / 2);
            return true;
        }
        int i4 = this.f669Q;
        if (iM1024b < i4) {
            int iM1002a = m1002a(this.f707t) + m1024b(this.f707t);
            if (iM1002a == this.f669Q || iM1002a == 0) {
                return false;
            }
            Rect rect = new Rect();
            this.f707t.getGlobalVisibleRect(rect);
            int i5 = this.f669Q;
            if (i5 == rect.left) {
                this.f703p = i5 - iM1024b;
                return true;
            }
            if (rect.right != 0) {
                return true;
            }
            this.f703p = 0;
            return true;
        }
        if (iM1024b != i4 || this.f702o <= 0) {
            return true;
        }
        this.f703p = 0;
        return true;
    }

    /* renamed from: g */
    private boolean m1049g() {
        return m1052h() && m1046f();
    }

    /* renamed from: d */
    private void m1039d() {
        this.f671S = true;
        f652j0 = true;
        this.f706s.requestLayout();
        this.f706s.getViewTreeObserver().addOnGlobalLayoutListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m1041d(String str) {
        VelocityTracker velocityTracker = this.f689f;
        if (velocityTracker == null) {
            return false;
        }
        velocityTracker.computeCurrentVelocity(1000, 1000.0f);
        float xVelocity = velocityTracker.getXVelocity();
        this.f689f.clear();
        this.f689f.recycle();
        this.f689f = null;
        return Math.abs(xVelocity) >= 200.0f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r0 != 3) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1 A[PHI: r10 r12
  0x00b1: PHI (r10v12 int) = (r10v11 int), (r10v19 int) binds: [B:46:0x00af, B:38:0x008c] A[DONT_GENERATE, DONT_INLINE]
  0x00b1: PHI (r12v1 int) = (r12v0 int), (r12v3 int) binds: [B:46:0x00af, B:38:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0133  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m1043e(MotionEvent motionEvent) {
        float x;
        float x2;
        int iM1002a;
        View view;
        int width;
        int i;
        int action = motionEvent.getAction();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float f2 = rawX - this.f695i;
                    this.f695i = rawX;
                    ViewGroup.LayoutParams layoutParams = this.f706s.getLayoutParams();
                    boolean z = layoutParams instanceof FrameLayout.LayoutParams;
                    if (z) {
                        x = ViewHelper.getX(this.f706s);
                    } else {
                        x = layoutParams instanceof AbsoluteLayout.LayoutParams ? ((AbsoluteLayout.LayoutParams) layoutParams).x : 0.0f;
                    }
                    View view2 = this.f707t;
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        View view3 = this.f707t;
                        if (view3 instanceof INativeView) {
                            iM1002a = m1002a(view3);
                        } else {
                            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                                x2 = ViewHelper.getX(view3);
                            } else if (layoutParams2 instanceof AbsoluteLayout.LayoutParams) {
                                iM1002a = ((AbsoluteLayout.LayoutParams) layoutParams2).x;
                            } else {
                                x2 = 0.0f;
                            }
                            if (0.0f != x) {
                                if ("right".equals(this.f664L)) {
                                    if (x + f2 >= 0.0f) {
                                        f2 = -x;
                                    } else {
                                        width = (int) (this.f706s.getWidth() + x);
                                        float f3 = width + f2;
                                        i = this.f669Q;
                                        if (f3 >= i) {
                                            f2 = i - width;
                                        }
                                    }
                                } else if ("left".equals(this.f664L)) {
                                    if (x + f2 > 0.0f) {
                                        width = (int) (this.f706s.getWidth() + x);
                                        float f4 = width + f2;
                                        i = this.f669Q;
                                        if (f4 <= i) {
                                        }
                                    }
                                }
                            }
                            if (!"right".equals(this.f664L)) {
                                float f5 = x2 + f2;
                                float f6 = this.f669Q;
                                if (f5 >= f6) {
                                    f2 = f6 - x2;
                                } else {
                                    int iM1024b = (int) (x2 + m1024b(this.f707t));
                                    float f7 = iM1024b + f2;
                                    int i2 = this.f669Q;
                                    if (f7 <= i2) {
                                        f2 = i2 - iM1024b;
                                    }
                                }
                            } else if ("left".equals(this.f664L)) {
                                int iM1024b2 = (int) (m1024b(this.f707t) + x2);
                                if (iM1024b2 + f2 <= 0.0f) {
                                    f2 = -iM1024b2;
                                } else if (x2 + f2 >= 0.0f) {
                                    f2 = -x2;
                                }
                            }
                            if (0.0f != x) {
                                if (z) {
                                    View view4 = this.f706s;
                                    ViewHelper.setX(view4, ViewHelper.getX(view4) + f2);
                                } else if (layoutParams instanceof AbsoluteLayout.LayoutParams) {
                                    ((AbsoluteLayout.LayoutParams) layoutParams).x += (int) f2;
                                    this.f706s.requestLayout();
                                }
                            }
                            view = this.f707t;
                            if (!(view instanceof INativeView)) {
                                m1029b(view, (int) (x + f2));
                                this.f707t.requestLayout();
                                this.f707t.invalidate();
                            } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                                ViewHelper.setX(view, ViewHelper.getX(view) + f2);
                            } else if (layoutParams2 instanceof AbsoluteLayout.LayoutParams) {
                                ((AbsoluteLayout.LayoutParams) layoutParams2).x += (int) f2;
                                view.requestLayout();
                            }
                        }
                        x2 = iM1002a;
                        if (0.0f != x) {
                        }
                        if (!"right".equals(this.f664L)) {
                        }
                        if (0.0f != x) {
                        }
                        view = this.f707t;
                        if (!(view instanceof INativeView)) {
                        }
                    }
                }
            }
            this.f672T = false;
            this.f691g = false;
            if (this.f660H) {
                m1028b();
            }
            return false;
        }
        this.f695i = rawX;
        this.f697j = rawY;
        return true;
    }

    /* renamed from: c */
    private void m1037c() {
        this.f671S = true;
        f652j0 = true;
        View view = this.f707t;
        if (view != null) {
            view.requestLayout();
            this.f707t.getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
    }

    /* renamed from: c */
    private String m1036c(String str) {
        if ("left".equals(str)) {
            return "right";
        }
        if ("right".equals(str)) {
            return "left";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m1031b(boolean z) {
        if (this.f671S) {
            this.f671S = false;
            m1017a("end", z, z ? "100" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* renamed from: b */
    private void m1028b() {
        this.f671S = true;
        f652j0 = true;
        if (this.f707t != null) {
            this.f706s.requestLayout();
            this.f706s.getViewTreeObserver().addOnGlobalLayoutListener(new f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public int m1024b(View view) {
        if (view == 0) {
            return 0;
        }
        if (view instanceof INativeView) {
            return ((INativeView) view).getStyleWidth();
        }
        return view.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public void m1029b(View view, int i) {
        if (view != 0) {
            if (view instanceof INativeView) {
                ((INativeView) view).setStyleLeft(i);
                return;
            }
            if (view.getLayoutParams() instanceof AbsoluteLayout.LayoutParams) {
                AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) view.getLayoutParams();
                layoutParams.height = view.getHeight();
                layoutParams.width = view.getWidth();
                ViewHelper.setX(view, i);
                view.requestLayout();
                return;
            }
            if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                ViewHelper.setX(view, i);
            }
        }
    }

    /* renamed from: a */
    private void m1019a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (jSONObject != null) {
            this.f713z = Integer.MAX_VALUE;
            this.f654B = Integer.MAX_VALUE;
            this.f653A = null;
            this.f655C = null;
            this.f659G = "follow".equalsIgnoreCase(JSONUtil.getString(jSONObject, "moveMode"));
            if (jSONObject.has("over") && (jSONObject3 = JSONUtil.getJSONObject(jSONObject, "over")) != null) {
                if (jSONObject3.has("left")) {
                    this.f713z = PdrUtil.parseInt(JSONUtil.getString(jSONObject3, "left"), this.f669Q, Integer.MAX_VALUE);
                }
                if (jSONObject3.has("action")) {
                    this.f653A = JSONUtil.getString(jSONObject3, "action");
                }
            }
            if (!jSONObject.has(BindingXConstants.STATE_CANCEL) || (jSONObject2 = JSONUtil.getJSONObject(jSONObject, BindingXConstants.STATE_CANCEL)) == null) {
                return;
            }
            if (jSONObject2.has("left")) {
                this.f654B = PdrUtil.parseInt(JSONUtil.getString(jSONObject2, "left"), this.f669Q, Integer.MAX_VALUE);
            }
            if (jSONObject2.has("action")) {
                this.f655C = JSONUtil.getString(jSONObject2, "action");
            }
        }
    }

    /* renamed from: a */
    private boolean m1021a(View view, View view2) {
        if (view != null && view2 != null) {
            ViewParent parent = view2.getParent();
            for (ViewParent parent2 = view.getParent(); parent2 != null && parent2 != view2; parent2 = parent2.getParent()) {
                while (parent != null) {
                    if (parent == view) {
                        return false;
                    }
                    if (parent2 == parent) {
                        return true;
                    }
                    parent = parent.getParent();
                }
                parent = view2.getParent();
            }
            return false;
        }
        return false;
    }

    /* renamed from: a */
    private void m1011a() {
        this.f671S = true;
        f652j0 = true;
        this.f706s.requestLayout();
        this.f706s.getViewTreeObserver().addOnGlobalLayoutListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1020a(boolean z, boolean z2) {
        if (this.f671S) {
            this.f671S = false;
            m1018a("end", z, z2, z ? "100" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m1012a(View view, int i) throws JSONException {
        C1388b c1388b;
        C1388b c1388b2;
        if (view != null) {
            if (view == this.f706s && (c1388b2 = this.f704q) != null) {
                c1388b2.obtainFrameOptions().left = i;
                this.f704q.obtainFrameOptions().checkValueIsPercentage("left", i, this.f669Q, true, true);
            } else {
                if (view != this.f707t || (c1388b = this.f705r) == null) {
                    return;
                }
                c1388b.obtainFrameOptions().left = i;
                this.f705r.obtainFrameOptions().checkValueIsPercentage("left", i, this.f669Q, true, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ValueAnimator m1006a(View view, int i, int i2, boolean z) {
        return m1007a(view, i, i2, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public ValueAnimator m1007a(View view, int i, int i2, boolean z, boolean z2) {
        ValueAnimator valueAnimatorOfFloat = null;
        if (view == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((view instanceof INativeView) || (layoutParams instanceof AbsoluteLayout.LayoutParams)) {
            valueAnimatorOfFloat = ValueAnimator.ofInt(i, i2);
        } else if (layoutParams instanceof FrameLayout.LayoutParams) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(i, i2);
        }
        valueAnimatorOfFloat.setDuration(Math.min(Math.max(new BigDecimal(450).multiply(new BigDecimal(Math.abs(i2 - i)).divide(new BigDecimal(this.f669Q), 4, 4)).longValue(), 200L), 250L));
        valueAnimatorOfFloat.addListener(new d(z, z2, view, i2));
        valueAnimatorOfFloat.addUpdateListener(new e(view));
        return valueAnimatorOfFloat;
    }

    /* renamed from: a */
    private void m1017a(String str, boolean z, String str2) {
        m1018a(str, z, false, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m1018a(String str, boolean z, boolean z2, String str2) {
        String strObtainFrameId;
        String str3;
        if ("end".equals(str)) {
            if (!m1022a(this.f704q)) {
                this.f704q.obtainWebView().obtainWindowView().setVerticalScrollBarEnabled(this.f681b);
                this.f704q.obtainWebView().obtainWindowView().setHorizontalScrollBarEnabled(this.f683c);
            }
            View view = this.f707t;
            if (view != null && (view instanceof com.dcloud.android.widget.AbsoluteLayout)) {
                ((com.dcloud.android.widget.AbsoluteLayout) view).getDrag().m1071c(false);
                if (!m1022a(this.f705r)) {
                    this.f705r.obtainWebView().obtainWindowView().setVerticalScrollBarEnabled(this.f685d);
                    WebView webViewObtainWebview = this.f705r.obtainWebView().obtainWebview();
                    if (webViewObtainWebview != null) {
                        webViewObtainWebview.setHorizontalScrollbarOverlay(this.f687e);
                    }
                }
            }
        }
        if (this.f662J == null || TextUtils.isEmpty(this.f663K) || TextUtils.isEmpty(str)) {
            return;
        }
        KeyEvent.Callback callback = this.f707t;
        String strObtainFrameId2 = null;
        if (callback == null) {
            strObtainFrameId = null;
        } else if (callback instanceof INativeView) {
            strObtainFrameId = ((INativeView) callback).getViewId();
        } else {
            C1388b c1388b = this.f705r;
            if (c1388b != null && c1388b.obtainWebView() != null) {
                strObtainFrameId = this.f705r.obtainWebView().obtainFrameId();
            }
        }
        C1388b c1388b2 = this.f704q;
        if (c1388b2 != null && c1388b2.obtainWebView() != null) {
            strObtainFrameId2 = this.f704q.obtainWebView().obtainFrameId();
        }
        String str4 = (!z ? z2 : !z2) ? strObtainFrameId2 : strObtainFrameId;
        if (!m1022a(this.f705r) && this.f705r.isWebviewCovered()) {
            if (!m1022a(this.f704q) && !this.f704q.isWebviewCovered()) {
                str4 = strObtainFrameId2;
            }
        } else if (!m1022a(this.f704q) && this.f704q.isWebviewCovered() && !m1022a(this.f705r) && !this.f705r.isWebviewCovered()) {
            str4 = strObtainFrameId;
        }
        if (TextUtils.isEmpty(str4)) {
            str4 = Constants.Name.UNDEFINED;
        }
        String str5 = "";
        if (TextUtils.isEmpty(strObtainFrameId2)) {
            strObtainFrameId2 = "";
        }
        if (TextUtils.isEmpty(strObtainFrameId)) {
            strObtainFrameId = "";
        }
        if ("left".equals(this.f664L)) {
            str5 = Constants.Name.RTL;
        } else if ("right".equals(this.f664L)) {
            str5 = "ltr";
        }
        if (this.f662J.obtainWebView() != null) {
            if ("end".equals(str)) {
                str3 = StringUtil.format("{\"type\":\"%s\",\"result\":%b,\"id\":\"%s\",\"targetId\":\"%s\",\"otherId\":\"%s\",\"direction\":\"%s\",\"progress\":\"%s\"}", str, Boolean.valueOf(z), str4, strObtainFrameId2, strObtainFrameId, str5, str2);
            } else {
                str3 = StringUtil.format("{\"type\":\"%s\",\"id\":\"%s\",\"targetId\":\"%s\",\"otherId\":\"%s\",\"direction\":\"%s\",\"progress\":\"%s\"}", str, str4, strObtainFrameId2, strObtainFrameId, str5, str2);
            }
            Deprecated_JSUtil.execCallback(this.f662J.obtainWebView(), this.f663K, str3, JSUtil.f931OK, true, true);
        }
    }

    /* renamed from: a */
    public View m1068a(String str) {
        DragBean dragBean;
        IFrameView iFrameView;
        View viewObtainMainView;
        String strM1036c = m1036c(str);
        HashMap<String, DragBean> map = this.f704q.obtainFrameOptions().dragData;
        if (map == null || !map.containsKey(strM1036c) || (dragBean = map.get(strM1036c)) == null || (iFrameView = dragBean.dragBindWebView) == null || !"follow".equalsIgnoreCase(JSONUtil.getString(dragBean.dragBindViewOp, "moveMode")) || (viewObtainMainView = iFrameView.obtainMainView()) == null || viewObtainMainView.getVisibility() != 0 || viewObtainMainView.getWidth() >= this.f669Q) {
            return null;
        }
        int iM1002a = m1002a(viewObtainMainView);
        int width = viewObtainMainView.getWidth() + iM1002a;
        if ((iM1002a < 0 || iM1002a >= this.f669Q) && (width <= 0 || width > this.f669Q)) {
            return null;
        }
        return viewObtainMainView;
    }

    /* renamed from: a */
    private float m1001a(float f2) {
        if (!"bounce".equalsIgnoreCase(this.f656D) || 0.0f == f2) {
            return f2;
        }
        boolean z = f2 < 0.0f;
        float fFloatValue = new BigDecimal(f2).multiply(new BigDecimal(Math.abs(this.f701n - m1002a(this.f706s))).divide(new BigDecimal(this.f701n - this.f700m), 4, 4)).floatValue();
        if (z) {
            fFloatValue = -fFloatValue;
        }
        if (z) {
            return Math.min(fFloatValue, -2.0f);
        }
        return Math.max(fFloatValue, 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public int m1002a(View view) {
        if (view == 0) {
            return 0;
        }
        if (view instanceof INativeView) {
            return ((INativeView) view).getStyleLeft();
        }
        if (view.getLayoutParams() instanceof AbsoluteLayout.LayoutParams) {
            return (int) ViewHelper.getX(view);
        }
        if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            return (int) ViewHelper.getX(view);
        }
        return 0;
    }

    /* renamed from: a */
    private boolean m1022a(C1388b c1388b) {
        if (c1388b == null) {
            return true;
        }
        if (c1388b != null && c1388b.obtainWebView() == null) {
            return true;
        }
        if (c1388b == null || c1388b.obtainMainView() != null) {
            return c1388b != null && c1388b.obtainWebView() == null && c1388b.obtainMainView() == null;
        }
        return true;
    }
}
