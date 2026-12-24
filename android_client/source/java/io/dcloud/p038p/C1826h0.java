package io.dcloud.p038p;

import android.app.Activity;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;
import io.dcloud.common.DHInterface.ICallBack;
import java.util.ArrayList;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.h0 */
/* loaded from: classes2.dex */
public class C1826h0 extends Toast implements ICallBack {

    /* renamed from: f */
    private static ArrayList f1963f = new ArrayList();

    /* renamed from: a */
    View f1964a;

    /* renamed from: b */
    TextView f1965b;

    /* renamed from: c */
    WindowManager.LayoutParams f1966c;

    /* renamed from: d */
    WindowManager f1967d;

    /* renamed from: e */
    String f1968e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.h0$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1826h0.this.m2039a();
        }
    }

    public C1826h0(Activity activity, String str) {
        super(activity);
        this.f1964a = null;
        this.f1965b = null;
        this.f1966c = null;
        this.f1967d = null;
        this.f1968e = str;
        this.f1967d = activity.getWindowManager();
        TextView textView = new TextView(activity);
        this.f1965b = textView;
        this.f1964a = textView;
        textView.setPadding(20, 20, 20, 20);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2, 8, -2);
        this.f1966c = layoutParams;
        layoutParams.gravity = 17;
    }

    @Override // io.dcloud.common.DHInterface.ICallBack
    public Object onCallBack(int i, Object obj) {
        return null;
    }

    @Override // android.widget.Toast
    public void setDuration(int i) {
        if (i == 1) {
            i = 3500;
        } else if (i == 0) {
            i = 2000;
        }
        super.setDuration(i);
    }

    @Override // android.widget.Toast
    public void setGravity(int i, int i2, int i3) {
        WindowManager.LayoutParams layoutParams = this.f1966c;
        layoutParams.gravity = i;
        layoutParams.x = i2;
        layoutParams.y = i3;
        super.setGravity(i, i2, i3);
    }

    @Override // android.widget.Toast
    public void setText(CharSequence charSequence) {
        this.f1965b.setText(charSequence);
        super.setText(charSequence);
    }

    @Override // android.widget.Toast
    public synchronized void show() {
        f1963f.add(this);
        this.f1967d.addView(this.f1964a, this.f1966c);
        this.f1964a.postDelayed(new a(), getDuration());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m2039a() {
        View view = this.f1964a;
        if (view != null) {
            try {
                this.f1967d.removeViewImmediate(view);
            } catch (Exception unused) {
            }
            f1963f.remove(this);
            this.f1964a = null;
        }
    }

    /* renamed from: a */
    public void m2042a(View view, TextView textView) {
        this.f1964a = view;
        this.f1965b = textView;
    }

    /* renamed from: a */
    public static synchronized void m2041a(String str) {
        if (f1963f.isEmpty()) {
            return;
        }
        for (int size = f1963f.size() - 1; size >= 0; size--) {
            ((C1826h0) f1963f.get(size)).m2039a();
        }
        f1963f.clear();
    }
}
