package io.dcloud.p038p;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.g */
/* loaded from: classes2.dex */
public class AlertDialogC1818g extends AlertDialog implements View.OnClickListener {

    /* renamed from: a */
    private Context f1923a;

    /* renamed from: b */
    public b f1924b;

    /* renamed from: c */
    private View f1925c;

    /* renamed from: d */
    private ViewGroup f1926d;

    /* renamed from: e */
    private View f1927e;

    /* renamed from: f */
    private List f1928f;

    /* renamed from: g */
    private String f1929g;

    /* renamed from: h */
    private String f1930h;

    /* renamed from: i */
    private int f1931i;

    /* renamed from: j */
    private boolean f1932j;

    /* renamed from: k */
    private boolean f1933k;

    /* renamed from: l */
    private boolean f1934l;

    /* renamed from: m */
    private float f1935m;

    /* renamed from: n */
    private int f1936n;

    /* renamed from: o */
    private boolean f1937o;

    /* renamed from: p */
    private boolean f1938p;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g$a */
    class a implements DialogInterface.OnCancelListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            AlertDialogC1818g.this.m2018a(-1);
            b bVar = AlertDialogC1818g.this.f1924b;
            if (bVar != null) {
                bVar.onItemClick(-1);
            }
            AlertDialogC1818g.this.f1934l = false;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g$b */
    public interface b {
        void initCancelText(TextView textView);

        void initTextItem(int i, TextView textView, String str);

        boolean onDismiss(int i);

        void onItemClick(int i);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g$c */
    public class c {

        /* renamed from: a */
        public String f1940a;

        /* renamed from: b */
        public String f1941b;

        /* renamed from: c */
        public String f1942c;

        public c(String str, String str2, String str3) {
            if (str2 == null) {
                this.f1941b = "normal";
            } else {
                this.f1941b = str2;
            }
            this.f1940a = str;
            this.f1942c = str3;
        }
    }

    public AlertDialogC1818g(Context context) {
        super(context);
        this.f1929g = "";
        this.f1930h = "";
        this.f1931i = -16777216;
        this.f1933k = true;
        this.f1934l = true;
        this.f1935m = 16.0f;
        this.f1936n = 0;
        this.f1937o = true;
        this.f1938p = false;
        m2019a(context);
    }

    /* renamed from: b */
    private Animation m2007b() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(300L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    /* renamed from: c */
    private void m2008c() {
        int intrinsicHeight = m2013g().getIntrinsicHeight();
        boolean zIsEmpty = TextUtils.isEmpty(this.f1929g);
        boolean z = !zIsEmpty;
        boolean z2 = !TextUtils.isEmpty(this.f1930h);
        String str = this.f1930h;
        if (str != null && TextUtils.isEmpty(str)) {
            this.f1930h = getContext().getResources().getString(R.string.cancel);
            z2 = true;
        }
        if (z2) {
            TextView textView = new TextView(this.f1923a);
            textView.setGravity(17);
            textView.getPaint().setFakeBoldText(true);
            textView.setTextSize(2, this.f1935m);
            textView.setId(100);
            textView.setBackground(this.f1923a.getResources().getDrawable(C1271R.drawable.dcloud_ad_slt_as_ios7_other_bt_middle));
            textView.setText(this.f1930h);
            textView.setTextColor(this.f1931i);
            textView.setOnClickListener(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, m2006b(50));
            layoutParams.addRule(12);
            layoutParams.topMargin = m2006b(this.f1936n);
            this.f1926d.addView(textView, layoutParams);
            b bVar = this.f1924b;
            if (bVar != null) {
                bVar.initCancelText(textView);
            }
        }
        LinearLayout linearLayout = new LinearLayout(this.f1923a);
        ScrollView scrollView = new ScrollView(this.f1923a);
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
        this.f1926d.addView(scrollView, layoutParams3);
        if (!zIsEmpty) {
            TextView textView2 = new TextView(this.f1923a);
            textView2.setGravity(17);
            textView2.setId(200);
            textView2.setOnClickListener(this);
            textView2.setBackgroundDrawable(m2013g());
            textView2.setText(this.f1929g);
            textView2.setTextColor(Color.parseColor("#8C8C8C"));
            textView2.setTextSize(2, this.f1935m);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams4.topMargin = 0;
            layoutParams4.addRule(6, 300);
            this.f1926d.addView(textView2, layoutParams4);
        }
        List list = this.f1928f;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.f1928f.size(); i++) {
                TextView textView3 = new TextView(this.f1923a);
                textView3.setGravity(17);
                textView3.setId(i + PickerConfig.PICKER_IMAGE_VIDEO);
                textView3.setOnClickListener(this);
                textView3.setBackgroundDrawable(m2003a(this.f1928f.size(), i, z));
                textView3.setText(((c) this.f1928f.get(i)).f1940a);
                textView3.setTextColor(Color.parseColor("#000000"));
                textView3.setTextSize(2, this.f1935m);
                if (i > 0) {
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, m2006b(50));
                    layoutParams5.topMargin = 0;
                    linearLayout.addView(textView3, layoutParams5);
                } else {
                    linearLayout.addView(textView3, new LinearLayout.LayoutParams(-1, m2006b(50)));
                }
                b bVar2 = this.f1924b;
                if (bVar2 != null) {
                    bVar2.initTextItem(i, textView3, ((c) this.f1928f.get(i)).f1940a);
                }
            }
        }
        int iM2006b = m2006b(this.f1936n);
        this.f1926d.setBackgroundDrawable(new ColorDrawable(0));
        if (this.f1938p) {
            this.f1926d.setPadding(iM2006b, iM2006b, iM2006b, iM2006b);
        } else {
            this.f1926d.setPadding(0, iM2006b, 0, iM2006b);
        }
    }

    /* renamed from: d */
    private Animation m2010d() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        return translateAnimation;
    }

    /* renamed from: e */
    private Animation m2011e() {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        return translateAnimation;
    }

    /* renamed from: f */
    private View m2012f() {
        FrameLayout frameLayout = new FrameLayout(this.f1923a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 80;
        frameLayout.setLayoutParams(layoutParams);
        View view = new View(this.f1923a);
        this.f1927e = view;
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (this.f1938p) {
            this.f1927e.setBackgroundColor(Color.argb(136, 0, 0, 0));
        }
        this.f1927e.setId(10);
        this.f1927e.setOnClickListener(this);
        this.f1926d = new RelativeLayout(this.f1923a);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 80;
        this.f1926d.setLayoutParams(layoutParams2);
        frameLayout.addView(this.f1927e);
        frameLayout.addView(this.f1926d);
        return frameLayout;
    }

    /* renamed from: g */
    private Drawable m2013g() {
        return this.f1923a.getResources().getDrawable(C1271R.drawable.dcloud_ad_slt_as_ios7_other_bt_middle);
    }

    /* renamed from: h */
    public void m2020h() {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) this.f1923a.getSystemService("input_method");
        if (inputMethodManager.isActive() && (currentFocus = ((Activity) this.f1923a).getCurrentFocus()) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
        this.f1925c = m2012f();
        this.f1927e.startAnimation(m2004a());
        this.f1926d.startAnimation(m2010d());
    }

    /* renamed from: i */
    public void m2021i() {
        if (this.f1933k) {
            m2008c();
            show();
            getWindow().setContentView(this.f1925c);
            this.f1933k = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if ((view.getId() != 10 || this.f1932j) && view.getId() != 200) {
            if (view.getId() == 10) {
                m2018a(-1);
                b bVar = this.f1924b;
                if (bVar != null) {
                    bVar.onItemClick(-1);
                }
                this.f1934l = false;
                return;
            }
            int id = view.getId() - 100;
            m2018a(id);
            b bVar2 = this.f1924b;
            if (bVar2 != null) {
                bVar2.onItemClick(id);
            }
            this.f1934l = false;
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
        int i = this.f1936n;
        decorView.setPadding(i, 0, i, 0);
        getWindow().setAttributes(attributes);
    }

    /* renamed from: a */
    public void m2019a(Context context) {
        this.f1923a = context;
        this.f1936n = 10;
        m2020h();
        getWindow().setGravity(80);
        ColorDrawable colorDrawable = new ColorDrawable(0);
        colorDrawable.setAlpha(0);
        getWindow().setBackgroundDrawable(colorDrawable);
        setOnCancelListener(new a());
    }

    /* renamed from: b */
    private int m2006b(int i) {
        return (int) TypedValue.applyDimension(1, i, this.f1923a.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    private Animation m2004a() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        return alphaAnimation;
    }

    /* renamed from: a */
    private Drawable m2003a(int i, int i2, boolean z) {
        return this.f1923a.getResources().getDrawable(C1271R.drawable.dcloud_ad_slt_as_ios7_other_bt_middle);
    }

    /* renamed from: a */
    public void m2018a(int i) {
        if (this.f1933k || m2009c(i)) {
            return;
        }
        dismiss();
        this.f1933k = true;
        List list = this.f1928f;
        if (list != null) {
            list.clear();
        }
    }

    public AlertDialogC1818g(Context context, int i) {
        super(context, i);
        this.f1929g = "";
        this.f1930h = "";
        this.f1931i = -16777216;
        this.f1933k = true;
        this.f1934l = true;
        this.f1935m = 16.0f;
        this.f1936n = 0;
        this.f1937o = true;
        this.f1938p = true;
        m2019a(context);
    }

    /* renamed from: a */
    public AlertDialogC1818g m2015a(String str) {
        this.f1930h = str;
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1818g m2017a(boolean z) {
        this.f1932j = z;
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1818g m2016a(JSONArray jSONArray) throws JSONException {
        this.f1928f = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    this.f1928f.add(new c(jSONObject.optString(AbsoluteConst.JSON_KEY_TITLE), jSONObject.optString("style"), jSONObject.optString("color")));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    /* renamed from: a */
    public AlertDialogC1818g m2014a(b bVar) {
        this.f1924b = bVar;
        return this;
    }

    /* renamed from: c */
    private boolean m2009c(int i) {
        b bVar = this.f1924b;
        if (bVar == null) {
            return false;
        }
        boolean zOnDismiss = bVar.onDismiss(i);
        if (!zOnDismiss) {
            this.f1926d.startAnimation(m2011e());
            this.f1927e.startAnimation(m2007b());
        }
        return zOnDismiss;
    }
}
