package io.dcloud.feature.p035ui.nativeui;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.dmcbig.mediapicker.PickerConfig;
import io.dcloud.base.C1271R;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.PdrUtil;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.ui.nativeui.a */
/* loaded from: classes2.dex */
public class AlertDialogC1617a extends AlertDialog implements View.OnClickListener {

    /* renamed from: a */
    private Context f1340a;

    /* renamed from: b */
    public b f1341b;

    /* renamed from: c */
    private View f1342c;

    /* renamed from: d */
    private ViewGroup f1343d;

    /* renamed from: e */
    private View f1344e;

    /* renamed from: f */
    private List f1345f;

    /* renamed from: g */
    private String f1346g;

    /* renamed from: h */
    private String f1347h;

    /* renamed from: i */
    private int f1348i;

    /* renamed from: j */
    private boolean f1349j;

    /* renamed from: k */
    private boolean f1350k;

    /* renamed from: l */
    private boolean f1351l;

    /* renamed from: m */
    private float f1352m;

    /* renamed from: n */
    private int f1353n;

    /* renamed from: o */
    private boolean f1354o;

    /* renamed from: p */
    private boolean f1355p;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.a$a */
    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AlertDialogC1617a.this.m1531a(-1);
            b bVar = AlertDialogC1617a.this.f1341b;
            if (bVar != null) {
                bVar.onItemClick(-1);
            }
            AlertDialogC1617a.this.f1351l = false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.a$b */
    public interface b {
        void initCancelText(TextView textView);

        void initTextItem(int i, TextView textView, String str);

        boolean onDismiss(int i);

        void onItemClick(int i);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.ui.nativeui.a$c */
    public class c {

        /* renamed from: a */
        public String f1357a;

        /* renamed from: b */
        public String f1358b;

        /* renamed from: c */
        public String f1359c;

        public c(String str, String str2, String str3) {
            if (str2 == null) {
                this.f1358b = "normal";
            } else {
                this.f1358b = str2;
            }
            this.f1357a = str;
            this.f1359c = str3;
        }
    }

    public AlertDialogC1617a(Context context) {
        super(context);
        this.f1346g = "";
        this.f1347h = "";
        this.f1348i = -16777216;
        this.f1350k = true;
        this.f1351l = true;
        this.f1352m = 16.0f;
        this.f1353n = 0;
        this.f1354o = true;
        this.f1355p = false;
        m1532a(context);
    }

    /* renamed from: b */
    private Animation m1519b() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    /* renamed from: d */
    private void m1521d() throws NumberFormatException {
        int intrinsicHeight = m1525h().getIntrinsicHeight();
        boolean zIsEmpty = TextUtils.isEmpty(this.f1346g);
        boolean z = !zIsEmpty;
        boolean z2 = !TextUtils.isEmpty(this.f1347h);
        String str = this.f1347h;
        if (str != null && TextUtils.isEmpty(str)) {
            this.f1347h = getContext().getResources().getString(C1271R.string.dcloud_common_cancel);
            z2 = true;
        }
        if (z2) {
            TextView textView = new TextView(this.f1340a);
            textView.setGravity(17);
            textView.getPaint().setFakeBoldText(true);
            textView.setTextSize(2, this.f1352m);
            textView.setId(100);
            Drawable drawable = this.f1354o ? this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_CANCEL_BT) : this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE);
            if (AppRuntime.getAppDarkMode(this.f1340a)) {
                drawable.setColorFilter(this.f1340a.getResources().getColor(C1271R.color.nightBG), PorterDuff.Mode.SRC_IN);
            }
            textView.setBackgroundDrawable(drawable);
            textView.setText(this.f1347h);
            if (AppRuntime.getAppDarkMode(this.f1340a)) {
                textView.setTextColor(this.f1340a.getResources().getColor(C1271R.color.nightBlueBtnTitle));
            } else {
                textView.setTextColor(this.f1348i);
            }
            textView.setOnClickListener(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            layoutParams.topMargin = m1518b(this.f1353n);
            this.f1343d.addView(textView, layoutParams);
            b bVar = this.f1341b;
            if (bVar != null) {
                bVar.initCancelText(textView);
            }
        }
        LinearLayout linearLayout = new LinearLayout(this.f1340a);
        ScrollView scrollView = new ScrollView(this.f1340a);
        linearLayout.setOrientation(1);
        scrollView.setId(300);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        if (zIsEmpty) {
            intrinsicHeight = 0;
        }
        linearLayout.setPadding(0, intrinsicHeight, 0, 0);
        scrollView.addView(linearLayout, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        if (z2) {
            layoutParams3.addRule(2, 100);
        } else {
            layoutParams3.addRule(12);
        }
        this.f1343d.addView(scrollView, layoutParams3);
        if (!zIsEmpty) {
            TextView textView2 = new TextView(this.f1340a);
            textView2.setGravity(17);
            textView2.setId(200);
            textView2.setOnClickListener(this);
            textView2.setBackgroundDrawable(m1525h());
            textView2.setText(this.f1346g);
            if (AppRuntime.getAppDarkMode(this.f1340a)) {
                textView2.setTextColor(this.f1340a.getResources().getColor(C1271R.color.nightLightBtnTitle));
            } else {
                textView2.setTextColor(Color.parseColor("#8C8C8C"));
            }
            textView2.setTextSize(2, this.f1352m);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = 0;
            layoutParams4.addRule(6, 300);
            this.f1343d.addView(textView2, layoutParams4);
        }
        List list = this.f1345f;
        if (list != null && list.size() > 0) {
            int i = 0;
            while (i < this.f1345f.size()) {
                TextView textView3 = new TextView(this.f1340a);
                textView3.setGravity(17);
                textView3.setId(i + PickerConfig.PICKER_IMAGE_VIDEO);
                textView3.setOnClickListener(this);
                textView3.setBackgroundDrawable(m1515a(this.f1345f.size(), i, z));
                textView3.setText(((c) this.f1345f.get(i)).f1357a);
                if (((c) this.f1345f.get(i)).f1358b.equals("destructive")) {
                    textView3.setTextColor(Color.parseColor("#E8484A"));
                } else {
                    int iStringToColor = PdrUtil.stringToColor(((c) this.f1345f.get(i)).f1359c);
                    if (-1 != iStringToColor) {
                        textView3.setTextColor(iStringToColor);
                    } else if (AppRuntime.getAppDarkMode(this.f1340a)) {
                        textView3.setTextColor(this.f1340a.getResources().getColor(C1271R.color.nightText));
                    } else {
                        textView3.setTextColor(Color.parseColor("#000000"));
                    }
                }
                textView3.setTextSize(2, this.f1352m);
                FrameLayout frameLayout = new FrameLayout(this.f1340a);
                frameLayout.addView(textView3, m1535c());
                boolean z3 = (zIsEmpty && i == 0) ? false : true;
                if (AppRuntime.getAppDarkMode(this.f1340a) && z3) {
                    View view = new View(this.f1340a);
                    view.setBackgroundColor(this.f1340a.getResources().getColor(C1271R.color.nightLine));
                    frameLayout.addView(view, new FrameLayout.LayoutParams(-1, m1518b(1)));
                }
                if (i > 0) {
                    LinearLayout.LayoutParams layoutParamsM1535c = m1535c();
                    layoutParamsM1535c.topMargin = 0;
                    linearLayout.addView(frameLayout, layoutParamsM1535c);
                } else {
                    linearLayout.addView(frameLayout);
                }
                b bVar2 = this.f1341b;
                if (bVar2 != null) {
                    bVar2.initTextItem(i, textView3, ((c) this.f1345f.get(i)).f1357a);
                }
                i++;
            }
        }
        int iM1518b = m1518b(this.f1353n);
        this.f1343d.setBackgroundDrawable(new ColorDrawable(0));
        if (this.f1355p) {
            this.f1343d.setPadding(iM1518b, iM1518b, iM1518b, iM1518b);
        } else {
            this.f1343d.setPadding(0, iM1518b, 0, iM1518b);
        }
    }

    /* renamed from: e */
    private Animation m1522e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        return translateAnimation;
    }

    /* renamed from: f */
    private Animation m1523f() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    /* renamed from: g */
    private View m1524g() {
        FrameLayout frameLayout = new FrameLayout(this.f1340a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        frameLayout.setLayoutParams(layoutParams);
        View view = new View(this.f1340a);
        this.f1344e = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.f1355p) {
            this.f1344e.setBackgroundColor(Color.argb(136, 0, 0, 0));
        }
        this.f1344e.setId(10);
        this.f1344e.setOnClickListener(this);
        this.f1343d = new RelativeLayout(this.f1340a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        this.f1343d.setLayoutParams(layoutParams2);
        frameLayout.addView(this.f1344e);
        frameLayout.addView(this.f1343d);
        return frameLayout;
    }

    /* renamed from: h */
    private Drawable m1525h() throws Resources.NotFoundException {
        int i = NativeUIR.SLT_AS_IOS7_TITLE;
        if (!this.f1354o) {
            i = NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE;
        }
        Drawable drawable = this.f1340a.getResources().getDrawable(i);
        if (AppRuntime.getAppDarkMode(this.f1340a)) {
            drawable.setColorFilter(this.f1340a.getResources().getColor(C1271R.color.nightBG), PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }

    /* renamed from: c */
    public LinearLayout.LayoutParams m1535c() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    /* renamed from: i */
    public void m1538i() {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) this.f1340a.getSystemService("input_method");
        if (inputMethodManager.isActive() && (currentFocus = ((Activity) this.f1340a).getCurrentFocus()) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        this.f1342c = m1524g();
        this.f1344e.startAnimation(m1516a());
        this.f1343d.startAnimation(m1522e());
    }

    /* renamed from: j */
    public void m1539j() throws NumberFormatException {
        if (this.f1350k) {
            m1521d();
            show();
            getWindow().setContentView(this.f1342c);
            this.f1350k = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if ((view.getId() != 10 || this.f1349j) && view.getId() != 200) {
            if (view.getId() == 10) {
                m1531a(-1);
                b bVar = this.f1341b;
                if (bVar != null) {
                    bVar.onItemClick(-1);
                }
                this.f1351l = false;
                return;
            }
            int id = view.getId() - 100;
            m1531a(id);
            b bVar2 = this.f1341b;
            if (bVar2 != null) {
                bVar2.onItemClick(id);
            }
            this.f1351l = false;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.gravity = 80;
        attributes.width = -1;
        attributes.height = -2;
        View decorView = getWindow().getDecorView();
        int i = this.f1353n;
        decorView.setPadding(i, 0, i, 0);
        getWindow().setAttributes(attributes);
    }

    /* renamed from: c */
    private boolean m1520c(int i) {
        b bVar = this.f1341b;
        if (bVar == null) {
            return false;
        }
        boolean zOnDismiss = bVar.onDismiss(i);
        if (!zOnDismiss) {
            this.f1343d.startAnimation(m1523f());
            this.f1344e.startAnimation(m1519b());
        }
        return zOnDismiss;
    }

    /* renamed from: a */
    public void m1532a(Context context) {
        this.f1340a = context;
        this.f1353n = 10;
        m1538i();
        getWindow().setGravity(80);
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setAlpha(0);
        getWindow().setBackgroundDrawable(colorDrawable);
        setOnCancelListener(new a());
    }

    /* renamed from: e */
    public AlertDialogC1617a m1537e(int i) {
        this.f1353n = m1518b(i);
        return this;
    }

    /* renamed from: b */
    private int m1518b(int i) {
        return (int) TypedValue.applyDimension(1, i, this.f1340a.getResources().getDisplayMetrics());
    }

    /* renamed from: b */
    public AlertDialogC1617a m1533b(String str) {
        this.f1347h = str;
        return this;
    }

    /* renamed from: b */
    public AlertDialogC1617a m1534b(boolean z) {
        this.f1354o = z;
        return this;
    }

    /* renamed from: a */
    private Animation m1516a() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        return alphaAnimation;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Drawable m1515a(int i, int i2, boolean z) throws Resources.NotFoundException {
        Drawable drawable;
        if (!this.f1354o) {
            drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE);
        } else if (i == 1) {
            if (z) {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_BOTTOM);
            } else {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_SINGLE);
            }
        } else if (i == 2) {
            if (i2 != 0) {
                drawable = i2 != 1 ? null : this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_BOTTOM);
            } else if (z) {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE);
            } else {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_TOP);
            }
        } else if (i > 2) {
            if (i2 == 0) {
                if (z) {
                    drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE);
                } else {
                    drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_TOP);
                }
            } else if (i2 == i - 1) {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_BOTTOM);
            } else {
                drawable = this.f1340a.getResources().getDrawable(NativeUIR.SLT_AS_IOS7_OTHER_BT_MIDDLE);
            }
        }
        if (AppRuntime.getAppDarkMode(this.f1340a) && drawable != null) {
            drawable.setColorFilter(this.f1340a.getResources().getColor(C1271R.color.nightBG), PorterDuff.Mode.SRC_IN);
        }
        return drawable;
    }

    public AlertDialogC1617a(Context context, int i) {
        super(context, i);
        this.f1346g = "";
        this.f1347h = "";
        this.f1348i = -16777216;
        this.f1350k = true;
        this.f1351l = true;
        this.f1352m = 16.0f;
        this.f1353n = 0;
        this.f1354o = true;
        this.f1355p = true;
        m1532a(context);
    }

    /* renamed from: a */
    public void m1531a(int i) {
        if (this.f1350k || m1520c(i)) {
            return;
        }
        dismiss();
        this.f1350k = true;
        List list = this.f1345f;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: a */
    public AlertDialogC1617a m1526a(float f) {
        this.f1352m = f;
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1617a m1528a(String str) {
        this.f1346g = str;
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1617a m1530a(boolean z) {
        this.f1349j = z;
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1617a m1529a(JSONArray jSONArray) throws JSONException {
        this.f1345f = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    this.f1345f.add(new c(jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), jSONObject.optString("style"), jSONObject.optString("color")));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1617a m1527a(b bVar) {
        this.f1341b = bVar;
        return this;
    }

    /* renamed from: d */
    public AlertDialogC1617a m1536d(int i) {
        this.f1348i = i;
        return this;
    }
}
