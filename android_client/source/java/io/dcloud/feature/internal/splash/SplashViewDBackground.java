package io.dcloud.feature.internal.splash;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import io.dcloud.base.C1271R;
import io.dcloud.common.util.AppRuntime;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class SplashViewDBackground extends RelativeLayout implements ISplash {

    /* renamed from: a */
    String f1021a;

    /* renamed from: b */
    C1530a f1022b;

    /* renamed from: c */
    TextView f1023c;

    /* renamed from: d */
    boolean f1024d;

    /* renamed from: e */
    private boolean f1025e;

    public SplashViewDBackground(Context context, Bitmap bitmap, String str, boolean z) {
        super(context);
        this.f1022b = null;
        this.f1023c = null;
        this.f1025e = false;
        this.f1021a = str;
        this.f1024d = z;
        if (AppRuntime.getAppDarkMode(context)) {
            setBackgroundColor(context.getResources().getColor(C1271R.color.nightBG));
        } else {
            setBackgroundColor(-1);
        }
        m1339a(bitmap);
    }

    /* renamed from: a */
    private void m1339a(Bitmap bitmap) {
        float fM1343a;
        if (this.f1025e) {
            return;
        }
        this.f1022b = new C1530a(getContext(), this.f1024d);
        int i = getResources().getDisplayMetrics().heightPixels;
        int iM1343a = (int) this.f1022b.m1343a(6.0f);
        int iM1343a2 = (int) this.f1022b.m1343a(65.0f);
        int iM1343a3 = (int) this.f1022b.m1343a(8.0f);
        if (getResources().getDisplayMetrics().widthPixels >= 1080) {
            fM1343a = this.f1022b.m1343a(6.0f);
        } else {
            if (getResources().getDisplayMetrics().widthPixels < 720) {
                if (getResources().getDisplayMetrics().widthPixels >= 540) {
                    fM1343a = this.f1022b.m1343a(10.0f);
                }
                C1530a c1530a = this.f1022b;
                c1530a.m1344a(bitmap, iM1343a2, iM1343a2, (int) c1530a.m1343a(1.0f), 12962246, -5592406);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM1343a2, iM1343a2);
                layoutParams.addRule(14);
                layoutParams.topMargin = ((i / 2) - ((iM1343a2 + iM1343a) + iM1343a3)) / 2;
                this.f1022b.setId(R.id.button1);
                addView(this.f1022b, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(3, this.f1022b.getId());
                layoutParams2.addRule(13);
                layoutParams2.topMargin = iM1343a;
                TextView textView = new TextView(getContext());
                this.f1023c = textView;
                textView.setSingleLine();
                this.f1023c.setTextSize(iM1343a3);
                this.f1023c.setTextColor(-10855846);
                this.f1023c.setId(R.id.button2);
                setNameText(this.f1021a);
                this.f1023c.setTypeface(Typeface.create("宋体", 0));
                addView(this.f1023c, layoutParams2);
            }
            fM1343a = this.f1022b.m1343a(8.0f);
        }
        iM1343a3 = (int) fM1343a;
        C1530a c1530a2 = this.f1022b;
        c1530a2.m1344a(bitmap, iM1343a2, iM1343a2, (int) c1530a2.m1343a(1.0f), 12962246, -5592406);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM1343a2, iM1343a2);
        layoutParams3.addRule(14);
        layoutParams3.topMargin = ((i / 2) - ((iM1343a2 + iM1343a) + iM1343a3)) / 2;
        this.f1022b.setId(R.id.button1);
        addView(this.f1022b, layoutParams3);
        RelativeLayout.LayoutParams layoutParams22 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams22.addRule(3, this.f1022b.getId());
        layoutParams22.addRule(13);
        layoutParams22.topMargin = iM1343a;
        TextView textView2 = new TextView(getContext());
        this.f1023c = textView2;
        textView2.setSingleLine();
        this.f1023c.setTextSize(iM1343a3);
        this.f1023c.setTextColor(-10855846);
        this.f1023c.setId(R.id.button2);
        setNameText(this.f1021a);
        this.f1023c.setTypeface(Typeface.create("宋体", 0));
        addView(this.f1023c, layoutParams22);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof ISplash) {
            this.f1025e = true;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f1025e) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // io.dcloud.feature.internal.splash.ISplash
    public void setImageBitmap(Bitmap bitmap) {
        this.f1022b.setBitmap(bitmap);
    }

    @Override // io.dcloud.feature.internal.splash.ISplash
    public void setNameText(String str) {
        TextView textView = this.f1023c;
        if (textView == null || !TextUtils.isEmpty(textView.getText())) {
            return;
        }
        this.f1023c.setText(str);
    }
}
