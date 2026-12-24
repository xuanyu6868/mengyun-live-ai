package io.dcloud.feature.gallery.imageedit;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import io.dcloud.base.C1271R;
import io.dcloud.feature.gallery.imageedit.view.IMGColorGroup;
import io.dcloud.p038p.C1895s2;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.gallery.imageedit.b */
/* loaded from: classes.dex */
public class DialogC1492b extends Dialog implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    private EditText f976a;

    /* renamed from: b */
    private a f977b;

    /* renamed from: c */
    private C1895s2 f978c;

    /* renamed from: d */
    private IMGColorGroup f979d;

    /* renamed from: e */
    private int f980e;

    /* renamed from: f */
    private TextView f981f;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.gallery.imageedit.b$a */
    public interface a {
        /* renamed from: a */
        void mo1256a(C1895s2 c1895s2);
    }

    public DialogC1492b(Context context, a aVar) {
        super(context, C1271R.style.ImageTextDialog);
        this.f980e = -1;
        setContentView(C1271R.layout.image_text_dialog);
        this.f977b = aVar;
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    /* renamed from: b */
    private void m1273b() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            declaredField.set(this.f976a, Integer.valueOf(C1271R.drawable.image_edit_cursor));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m1274a(C1895s2 c1895s2) {
        this.f978c = c1895s2;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        this.f980e = this.f979d.getCheckColor();
        if (!this.f981f.isSelected()) {
            this.f976a.setTextColor(this.f980e);
            this.f976a.setBackgroundColor(0);
        } else {
            if (this.f980e == -1) {
                this.f976a.setTextColor(-16777216);
            } else {
                this.f976a.setTextColor(-1);
            }
            this.f976a.setBackgroundColor(this.f980e);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C1271R.id.tv_done) {
            m1272a();
            this.f980e = -1;
            this.f976a.setBackgroundColor(0);
            return;
        }
        if (id == C1271R.id.tv_cancel) {
            dismiss();
            this.f980e = -1;
            this.f976a.setBackgroundColor(0);
        } else if (id == C1271R.id.textview_1) {
            view.setSelected(!view.isSelected());
            if (!view.isSelected()) {
                this.f976a.setTextColor(this.f980e);
                this.f976a.setBackgroundColor(0);
            } else {
                if (this.f980e == -1) {
                    this.f976a.setTextColor(-16777216);
                } else {
                    this.f976a.setTextColor(-1);
                }
                this.f976a.setBackgroundColor(this.f980e);
            }
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IMGColorGroup iMGColorGroup = (IMGColorGroup) findViewById(C1271R.id.cg_colors);
        this.f979d = iMGColorGroup;
        iMGColorGroup.setOnCheckedChangeListener(this);
        this.f976a = (EditText) findViewById(C1271R.id.et_text);
        findViewById(C1271R.id.tv_cancel).setOnClickListener(this);
        findViewById(C1271R.id.tv_done).setOnClickListener(this);
        TextView textView = (TextView) findViewById(C1271R.id.textview_1);
        this.f981f = textView;
        textView.setOnClickListener(this);
        this.f981f.setSelected(false);
    }

    @Override // android.app.Dialog
    protected void onStart() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onStart();
        this.f976a.setPadding(30, 30, 30, 30);
        C1895s2 c1895s2 = this.f978c;
        if (c1895s2 != null) {
            this.f976a.setText(c1895s2.m2687c());
            int iM2686b = this.f978c.m2686b();
            this.f980e = iM2686b;
            this.f976a.setTextColor(iM2686b);
            m1273b();
            int iM2685a = this.f978c.m2685a();
            if (iM2685a == 0) {
                this.f981f.setSelected(false);
                this.f976a.setBackgroundColor(0);
            } else {
                this.f980e = iM2685a;
                this.f976a.setBackgroundColor(iM2685a);
                this.f981f.setSelected(true);
            }
            if (!this.f978c.m2688d()) {
                EditText editText = this.f976a;
                editText.setSelection(editText.length());
            }
            this.f978c = null;
        } else {
            this.f976a.setText("");
            this.f981f.setSelected(false);
        }
        getCurrentFocus();
        this.f979d.setCheckColor(this.f980e);
        this.f976a.requestFocus();
    }

    /* renamed from: a */
    private void m1272a() {
        int i;
        int i2;
        String string = this.f976a.getText().toString();
        if (!TextUtils.isEmpty(string) && this.f977b != null) {
            if (this.f981f.isSelected()) {
                i2 = this.f980e;
                i = -1;
                if (i2 == -1) {
                    i = -16777216;
                }
            } else {
                i = this.f980e;
                i2 = 0;
            }
            this.f977b.mo1256a(new C1895s2(string, i, i2));
        }
        dismiss();
    }
}
