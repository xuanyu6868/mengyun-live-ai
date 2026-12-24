package io.dcloud.p038p;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import io.dcloud.base.C1271R;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.g4 */
/* loaded from: classes2.dex */
public class DialogC1823g4 extends Dialog {

    /* renamed from: a */
    private final Context f1948a;

    /* renamed from: b */
    private TextView f1949b;

    /* renamed from: c */
    private TextView f1950c;

    /* renamed from: d */
    private Button f1951d;

    /* renamed from: e */
    private Button f1952e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g4$a */
    class a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f1953a;

        a(View.OnClickListener onClickListener) {
            this.f1953a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f1953a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                DialogC1823g4.this.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g4$b */
    class b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View.OnClickListener f1955a;

        b(View.OnClickListener onClickListener) {
            this.f1955a = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            View.OnClickListener onClickListener = this.f1955a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                DialogC1823g4.this.cancel();
            }
        }
    }

    public DialogC1823g4(Context context) {
        super(context);
        this.f1948a = context;
        m2029a();
    }

    /* renamed from: a */
    private void m2029a() {
        requestWindowFeature(1);
        setContentView(C1271R.layout.dcloud_sample_dialog);
        m2030b();
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        m2031c();
        setCanceledOnTouchOutside(false);
        setCancelable(false);
    }

    /* renamed from: b */
    private void m2030b() {
        this.f1949b = (TextView) findViewById(C1271R.id.tv_sample_dialog_title);
        this.f1950c = (TextView) findViewById(C1271R.id.tv_sample_dialog_content);
        this.f1951d = (Button) findViewById(C1271R.id.btn_sample_dialog_sure);
        this.f1952e = (Button) findViewById(C1271R.id.btn_sample_dialog_cancel);
    }

    /* renamed from: c */
    private void m2031c() {
        Display defaultDisplay = ((Activity) this.f1948a).getWindowManager().getDefaultDisplay();
        if (this.f1948a.getResources().getConfiguration().orientation == 1) {
            this.f1950c.setMaxHeight((int) (defaultDisplay.getHeight() * 0.6d));
        } else {
            this.f1950c.setMaxHeight((int) (defaultDisplay.getHeight() * 0.5d));
        }
    }

    /* renamed from: b */
    public void m2035b(int i) {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = 0;
        attributes.y = 0;
        window.setLayout(i, attributes.height);
    }

    /* renamed from: a */
    public void m2032a(int i) {
        this.f1950c.setGravity(i);
    }

    /* renamed from: a */
    public void m2033a(String str) {
        this.f1950c.setText(str);
    }

    /* renamed from: a */
    public void m2034a(String str, View.OnClickListener onClickListener) {
        this.f1952e.setVisibility(0);
        this.f1952e.setText(str);
        this.f1952e.setOnClickListener(new b(onClickListener));
    }

    /* renamed from: b */
    public void m2036b(String str) {
        this.f1949b.setText(str);
    }

    /* renamed from: b */
    public void m2037b(String str, View.OnClickListener onClickListener) {
        this.f1951d.setVisibility(0);
        this.f1951d.setText(str);
        this.f1951d.setOnClickListener(new a(onClickListener));
    }
}
