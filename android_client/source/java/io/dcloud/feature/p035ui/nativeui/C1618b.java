package io.dcloud.feature.p035ui.nativeui;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import io.dcloud.PandoraEntryActivity;
import io.dcloud.PdrR;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.DHInterface.ISysEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.p028ui.AdaFrameItem;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.EventDispatchManager;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.PdrUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.nativeui.b */
/* loaded from: classes2.dex */
class C1618b implements PopupWindow.OnDismissListener, ISysEventListener, EventDispatchManager.ActivityEventDispatchListener {

    /* renamed from: A */
    private int f1361A;

    /* renamed from: C */
    private long f1363C;

    /* renamed from: D */
    private String f1364D;

    /* renamed from: F */
    private String f1366F;

    /* renamed from: G */
    private AnimationDrawable f1367G;

    /* renamed from: H */
    private Bitmap f1368H;

    /* renamed from: I */
    private int f1369I;

    /* renamed from: L */
    LinearLayout f1372L;

    /* renamed from: a */
    private Activity f1373a;

    /* renamed from: b */
    private NativeUIFeatureImpl f1374b;

    /* renamed from: c */
    private IWebview f1375c;

    /* renamed from: d */
    private IApp f1376d;

    /* renamed from: e */
    private String f1377e;

    /* renamed from: f */
    public String f1378f;

    /* renamed from: h */
    private PopupWindow f1380h;

    /* renamed from: i */
    private TextView f1381i;

    /* renamed from: j */
    private View f1382j;

    /* renamed from: k */
    private ProgressBar f1383k;

    /* renamed from: l */
    private ImageView f1384l;

    /* renamed from: m */
    private String f1385m;

    /* renamed from: n */
    private String f1386n;

    /* renamed from: o */
    private LinearLayout f1387o;

    /* renamed from: p */
    private String f1388p;

    /* renamed from: q */
    private String f1389q;

    /* renamed from: s */
    private String f1391s;

    /* renamed from: t */
    private String f1392t;

    /* renamed from: u */
    private int f1393u;

    /* renamed from: v */
    private int f1394v;

    /* renamed from: x */
    private View f1396x;

    /* renamed from: y */
    private int f1397y;

    /* renamed from: z */
    private int f1398z;

    /* renamed from: g */
    private String f1379g = AbsoluteConst.EVENTS_CLOSE;

    /* renamed from: r */
    private boolean f1390r = true;

    /* renamed from: w */
    private int f1395w = -1308622848;

    /* renamed from: B */
    private boolean f1362B = false;

    /* renamed from: E */
    private int f1365E = -1;

    /* renamed from: J */
    private int f1370J = -2;

    /* renamed from: K */
    private int f1371K = -2;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.b$a */
    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C1618b.this.f1390r;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.b$b */
    class b implements View.OnKeyListener {
        b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0 && i == 4) {
                if (AbsoluteConst.EVENTS_CLOSE.equalsIgnoreCase(C1618b.this.f1379g)) {
                    C1618b.this.m1557a();
                    C1618b.this.m1559c();
                    return true;
                }
                if ("transmit".equalsIgnoreCase(C1618b.this.f1379g)) {
                    if (!(C1618b.this.f1373a instanceof PandoraEntryActivity)) {
                        C1618b.this.f1373a.onBackPressed();
                    } else if (C1618b.this.f1375c.canGoBack()) {
                        C1618b.this.f1375c.goBackOrForward(-1);
                    } else {
                        C1618b.this.f1375c.getActivity().onBackPressed();
                    }
                    return false;
                }
                if ("none".equalsIgnoreCase(C1618b.this.f1379g)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.b$c */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C1618b.this.m1557a();
            C1618b.this.m1559c();
        }
    }

    C1618b(NativeUIFeatureImpl nativeUIFeatureImpl, IWebview iWebview, String str, JSONObject jSONObject, String str2, Activity activity) {
        this.f1374b = nativeUIFeatureImpl;
        this.f1375c = iWebview;
        this.f1376d = iWebview.obtainApp();
        this.f1377e = str2;
        this.f1373a = activity;
        if (activity instanceof PandoraEntryActivity) {
            this.f1396x = ((AdaFrameItem) iWebview.obtainFrameView()).obtainMainView();
        } else {
            this.f1396x = ((ViewGroup) activity.findViewById(R.id.content)).getChildAt(0);
        }
        this.f1397y = this.f1376d.getInt(0);
        this.f1398z = this.f1376d.getInt(1);
        m1542a(iWebview, jSONObject);
        m1547b();
        m1541a(this.f1387o);
        m1543a(str);
        m1550d();
    }

    /* renamed from: e */
    private void m1551e() {
        this.f1387o.setFocusable(true);
        this.f1387o.setFocusableInTouchMode(true);
        this.f1387o.setOnKeyListener(new b());
    }

    /* renamed from: f */
    private void m1552f() {
        if (AbsoluteConst.JSON_VALUE_BLOCK.equalsIgnoreCase(this.f1389q)) {
            this.f1387o.setOrientation(1);
            return;
        }
        if (AbsoluteConst.JSON_VALUE_INLINE.equalsIgnoreCase(this.f1389q)) {
            this.f1387o.setOrientation(0);
        } else if ("none".equalsIgnoreCase(this.f1389q)) {
            this.f1382j.setVisibility(8);
            this.f1383k.setVisibility(8);
        }
    }

    /* renamed from: g */
    private void m1553g() {
        if (TextUtils.isEmpty(this.f1366F)) {
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        byte[] bArrM1545a = new byte[0];
        try {
            bArrM1545a = m1545a(this.f1376d.obtainResInStream(this.f1375c.obtainFullUrl(), this.f1366F));
        } catch (IOException e) {
            e.printStackTrace();
        }
        BitmapFactory.decodeByteArray(bArrM1545a, 0, bArrM1545a.length, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i == 0 || i2 == 0) {
            return;
        }
        options.inSampleSize = m1540a(i2);
        options.inJustDecodeBounds = false;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM1545a, 0, bArrM1545a.length, options);
        this.f1368H = bitmapDecodeByteArray;
        if (i % i2 != 0) {
            if (bitmapDecodeByteArray != null) {
                this.f1383k.setVisibility(8);
                this.f1384l.setVisibility(0);
                this.f1384l.setImageBitmap(this.f1368H);
                return;
            }
            return;
        }
        if (bitmapDecodeByteArray != null) {
            int width = bitmapDecodeByteArray.getWidth();
            int height = this.f1368H.getHeight();
            int i3 = width / height;
            if (this.f1363C <= 0) {
                this.f1363C = 100L;
            }
            AnimationDrawable animationDrawable = new AnimationDrawable();
            for (int i4 = 0; i4 < i3; i4++) {
                animationDrawable.addFrame(new BitmapDrawable(Bitmap.createBitmap(this.f1368H, i4 * height, 0, height, height)), (int) this.f1363C);
            }
            animationDrawable.setOneShot(false);
            ViewGroup.LayoutParams layoutParams = this.f1384l.getLayoutParams();
            if (layoutParams != null) {
                int i5 = this.f1365E;
                if (i5 > 0) {
                    height = i5;
                }
                layoutParams.width = height;
                layoutParams.height = height;
                this.f1384l.setLayoutParams(layoutParams);
            }
            this.f1383k.setVisibility(8);
            this.f1384l.setVisibility(0);
            this.f1384l.setBackground(animationDrawable);
            this.f1367G = (AnimationDrawable) this.f1384l.getBackground();
        }
    }

    /* renamed from: h */
    private void m1554h() {
        Drawable drawable = PdrUtil.isEquals(this.f1392t, "snow") ? PdrUtil.isEquals(this.f1391s, "black") ? this.f1373a.getResources().getDrawable(PdrR.DRAWBLE_PROGRESSBAR_BLACK_SNOW) : this.f1373a.getResources().getDrawable(PdrR.DRAWBLE_PROGRESSBAR_WHITE_SNOW) : PdrUtil.isEquals(this.f1391s, "black") ? this.f1373a.getResources().getDrawable(PdrR.DRAWBLE_PROGRESSBAR_BLACK_CIRCLE) : this.f1373a.getResources().getDrawable(PdrR.DRAWBLE_PROGRESSBAR_WHITE_CIRCLE);
        if (this.f1365E > 0) {
            ProgressBar progressBar = this.f1383k;
            int i = this.f1365E;
            progressBar.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        } else {
            int intrinsicHeight = (int) (drawable.getIntrinsicHeight() * 0.3d);
            this.f1383k.setLayoutParams(new LinearLayout.LayoutParams(intrinsicHeight, intrinsicHeight));
        }
        this.f1383k.setIndeterminateDrawable(drawable);
    }

    /* renamed from: i */
    private void m1555i() {
        LinearLayout linearLayout = this.f1387o;
        int i = this.f1393u;
        int i2 = this.f1394v;
        linearLayout.setPadding(i, i2, i, i2);
        GradientDrawable gradientDrawable = (GradientDrawable) this.f1387o.getBackground();
        int i3 = this.f1361A;
        if (i3 > 0) {
            gradientDrawable.setCornerRadius(i3);
        }
        gradientDrawable.setColor(this.f1395w);
        if (this.f1362B) {
            this.f1387o.setOnClickListener(new c());
        }
    }

    /* renamed from: j */
    private void m1556j() {
        this.f1381i.setTextColor(!PdrUtil.isEmpty(this.f1385m) ? PdrUtil.stringToColor(this.f1385m) : -1);
        if (PdrUtil.isEmpty(this.f1386n)) {
            this.f1381i.setGravity(17);
        } else if ("left".equals(this.f1386n)) {
            this.f1381i.setGravity(3);
        } else if ("right".equals(this.f1386n)) {
            this.f1381i.setGravity(5);
        } else {
            this.f1381i.setGravity(17);
        }
        int i = this.f1369I;
        if (i > 0) {
            this.f1381i.setTextSize(0, i);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        Deprecated_JSUtil.execCallback(this.f1375c, this.f1377e, null, JSUtil.f931OK, false, false);
        this.f1380h = null;
        if (!this.f1390r || (!TextUtils.isEmpty(this.f1379g) && !AbsoluteConst.EVENTS_CLOSE.equalsIgnoreCase(this.f1379g))) {
            this.f1376d.unregisterSysEventListener(this, ISysEventListener.SysEventType.onKeyUp);
            EventDispatchManager.getInstance().removeListener(this);
        }
        Bitmap bitmap = this.f1368H;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f1368H.recycle();
        System.gc();
    }

    @Override // io.dcloud.common.DHInterface.ISysEventListener
    public boolean onExecute(ISysEventListener.SysEventType sysEventType, Object obj) {
        if (sysEventType != ISysEventListener.SysEventType.onKeyUp || ((Integer) ((Object[]) obj)[0]).intValue() != 4) {
            return false;
        }
        if ("none".equalsIgnoreCase(this.f1379g)) {
            return true;
        }
        if ("transmit".equalsIgnoreCase(this.f1379g)) {
            return false;
        }
        m1557a();
        m1559c();
        return true;
    }

    /* renamed from: a */
    private void m1542a(IWebview iWebview, JSONObject jSONObject) {
        if (!JSONUtil.isNull(jSONObject, "background")) {
            this.f1395w = PdrUtil.stringToColor(JSONUtil.getString(jSONObject, "background"));
        }
        if (!PdrUtil.isEmpty(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_MODAL))) {
            this.f1390r = !PdrUtil.isEquals(AbsoluteConst.FALSE, r0);
        }
        float scale = iWebview.getScale();
        this.f1361A = (int) (PdrUtil.parseInt(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_ROUND), 10) * scale);
        String string = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_PADLOCK);
        if (!PdrUtil.isEmpty(string)) {
            this.f1362B = Boolean.valueOf(string).booleanValue() | this.f1362B;
        }
        this.f1370J = PdrUtil.convertToScreenInt(JSONUtil.getString(jSONObject, "width"), this.f1397y, this.f1370J, scale);
        this.f1371K = PdrUtil.convertToScreenInt(JSONUtil.getString(jSONObject, "height"), this.f1398z, this.f1371K, scale);
        String string2 = JSONUtil.getString(jSONObject, "back");
        if (!TextUtils.isEmpty(string2)) {
            this.f1379g = string2;
        }
        this.f1391s = JSONUtil.getString(jSONObject, "style");
        if (!JSONUtil.isNull(jSONObject, "color")) {
            this.f1385m = JSONUtil.getString(jSONObject, "color");
        }
        this.f1388p = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_PADDIN);
        if (JSONUtil.isNull(jSONObject, "padding")) {
            int i = PdrUtil.parseInt(this.f1388p, this.f1397y, PdrUtil.parseInt("3%", this.f1397y, 0));
            this.f1394v = i;
            this.f1393u = i;
        } else {
            String string3 = JSONUtil.getString(jSONObject, "padding");
            if (string3.indexOf(37) >= 0) {
                this.f1393u = PdrUtil.convertToScreenInt(string3, this.f1397y, this.f1393u, scale);
                this.f1394v = PdrUtil.convertToScreenInt(string3, this.f1398z, this.f1394v, scale);
            } else {
                int iConvertToScreenInt = PdrUtil.convertToScreenInt(string3, this.f1397y, this.f1394v, scale);
                this.f1394v = iConvertToScreenInt;
                this.f1393u = iConvertToScreenInt;
            }
        }
        if (!JSONUtil.isNull(jSONObject, AbsoluteConst.JSON_KEY_TEXTALIGN)) {
            this.f1386n = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_TEXTALIGN);
        }
        JSONObject jSONObject2 = JSONUtil.getJSONObject(jSONObject, "loading");
        if (jSONObject2 != null) {
            this.f1389q = JSONUtil.getString(jSONObject2, "display");
            this.f1363C = JSONUtil.getLong(jSONObject2, "interval");
            this.f1364D = JSONUtil.getString(jSONObject2, AbsoluteConst.JSON_KEY_ICON);
            this.f1365E = PdrUtil.convertToScreenInt(JSONUtil.getString(jSONObject2, "height"), this.f1397y, -1, scale);
            this.f1392t = JSONUtil.getString(jSONObject2, "type");
        }
        if (!TextUtils.isEmpty(this.f1364D)) {
            this.f1366F = this.f1364D;
        }
        this.f1369I = PdrUtil.convertToScreenInt(JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_SIZE), this.f1397y, 0, scale);
    }

    /* renamed from: b */
    private void m1547b() {
        LinearLayout linearLayout = (LinearLayout) ((LayoutInflater) this.f1373a.getSystemService("layout_inflater")).inflate(NativeUIR.LAYOUT_DIALOG_LAYOUT_LOADING_DCLOUD, (ViewGroup) null, false);
        this.f1372L = linearLayout;
        LinearLayout linearLayout2 = (LinearLayout) linearLayout.findViewById(NativeUIR.DCLOUD_LOADING_LAYOUT_ROOT);
        this.f1387o = linearLayout2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout2.getLayoutParams();
        layoutParams.width = this.f1370J;
        layoutParams.height = this.f1371K;
        this.f1387o.setLayoutParams(layoutParams);
    }

    /* renamed from: d */
    private void m1550d() {
        int i;
        int i2;
        if (Build.VERSION.SDK_INT < 23 || !this.f1390r) {
            i = -2;
            i2 = -2;
        } else {
            this.f1390r = false;
            i = -1;
            i2 = -1;
        }
        if (!this.f1390r || (!TextUtils.isEmpty(this.f1379g) && !AbsoluteConst.EVENTS_CLOSE.equalsIgnoreCase(this.f1379g))) {
            if (this.f1373a instanceof PandoraEntryActivity) {
                this.f1376d.registerSysEventListener(this, ISysEventListener.SysEventType.onKeyUp);
            } else {
                EventDispatchManager.getInstance().addListener(this);
            }
        }
        PopupWindow popupWindow = new PopupWindow(this.f1372L, i, i2, this.f1390r);
        this.f1380h = popupWindow;
        popupWindow.showAtLocation(this.f1396x, 17, 0, 0);
        this.f1380h.setOnDismissListener(this);
        this.f1380h.setBackgroundDrawable(new BitmapDrawable());
        this.f1380h.setOutsideTouchable(true);
        this.f1380h.setTouchInterceptor(new a());
        AnimationDrawable animationDrawable = this.f1367G;
        if (animationDrawable == null || animationDrawable.isRunning()) {
            return;
        }
        this.f1367G.start();
    }

    /* renamed from: c */
    public void m1559c() {
        this.f1374b.m1514a(this.f1378f);
        this.f1376d.unregisterSysEventListener(this, ISysEventListener.SysEventType.onKeyUp);
        EventDispatchManager.getInstance().removeListener(this);
    }

    /* renamed from: b */
    void m1558b(String str) {
        String strTrim = this.f1381i.getText().toString().trim();
        if (!TextUtils.isEmpty(strTrim)) {
            if (strTrim.length() == str.length()) {
                if (this.f1381i.getLayoutParams() != null) {
                    this.f1381i.setLayoutParams(new LinearLayout.LayoutParams(this.f1381i.getWidth(), this.f1381i.getHeight()));
                }
            } else {
                this.f1381i.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            }
        }
        if (TextUtils.isEmpty(str)) {
            this.f1382j.setVisibility(8);
            this.f1381i.setVisibility(8);
        } else {
            this.f1381i.setText(str);
        }
    }

    /* renamed from: a */
    private void m1541a(View view) {
        this.f1381i = (TextView) view.findViewById(NativeUIR.ID_TEXT_LOADING_DCLOUD);
        this.f1383k = (ProgressBar) view.findViewById(NativeUIR.ID_PROGRESSBAR_LOADING_DCLOUD);
        this.f1384l = (ImageView) view.findViewById(NativeUIR.ID_IMAGE_LOADING_DCLOUD);
        this.f1382j = view.findViewById(NativeUIR.ID_WAITING_SEPARATOR_DCLOUD);
    }

    /* renamed from: a */
    private void m1543a(String str) {
        m1552f();
        m1556j();
        m1554h();
        m1553g();
        m1558b(str);
        m1551e();
        m1555i();
    }

    /* renamed from: a */
    private int m1540a(int i) {
        int iMin = Math.min(this.f1397y, this.f1398z);
        int i2 = this.f1393u;
        int i3 = (iMin - i2) - i2;
        if (i3 <= 0 || i <= i3) {
            return 1;
        }
        return i / i3;
    }

    /* renamed from: a */
    private byte[] m1545a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* renamed from: a */
    void m1557a() {
        PopupWindow popupWindow = this.f1380h;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        try {
            this.f1380h.dismiss();
        } catch (Exception unused) {
            onDismiss();
        }
    }
}
