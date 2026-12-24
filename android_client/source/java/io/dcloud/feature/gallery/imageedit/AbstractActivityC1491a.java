package io.dcloud.feature.gallery.imageedit;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RadioGroup;
import android.widget.ViewSwitcher;
import io.dcloud.base.C1271R;
import io.dcloud.feature.gallery.imageedit.DialogC1492b;
import io.dcloud.feature.gallery.imageedit.view.IMGColorGroup;
import io.dcloud.feature.gallery.imageedit.view.IMGView;
import io.dcloud.p038p.C1847k2;
import io.dcloud.p038p.EnumC1853l2;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.gallery.imageedit.a */
/* loaded from: classes.dex */
abstract class AbstractActivityC1491a extends Activity implements View.OnClickListener, DialogC1492b.a, RadioGroup.OnCheckedChangeListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, C1847k2.b {

    /* renamed from: a */
    protected IMGView f966a;

    /* renamed from: b */
    private RadioGroup f967b;

    /* renamed from: c */
    private IMGColorGroup f968c;

    /* renamed from: d */
    private DialogC1492b f969d;

    /* renamed from: e */
    private View f970e;

    /* renamed from: f */
    private View f971f;

    /* renamed from: g */
    private View f972g;

    /* renamed from: h */
    private ViewSwitcher f973h;

    /* renamed from: i */
    private ViewSwitcher f974i;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.feature.gallery.imageedit.a$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f975a;

        static {
            int[] iArr = new int[EnumC1853l2.values().length];
            f975a = iArr;
            try {
                iArr[EnumC1853l2.DOODLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f975a[EnumC1853l2.MOSAIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f975a[EnumC1853l2.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    AbstractActivityC1491a() {
    }

    /* renamed from: d */
    private void m1271d() {
        this.f966a = (IMGView) findViewById(C1271R.id.image_canvas);
        this.f967b = (RadioGroup) findViewById(C1271R.id.rg_modes);
        this.f966a.setDoodleTouchListener(this);
        this.f973h = (ViewSwitcher) findViewById(C1271R.id.vs_op);
        this.f974i = (ViewSwitcher) findViewById(C1271R.id.vs_op_sub);
        IMGColorGroup iMGColorGroup = (IMGColorGroup) findViewById(C1271R.id.cg_colors);
        this.f968c = iMGColorGroup;
        iMGColorGroup.setOnCheckedChangeListener(this);
        this.f970e = findViewById(C1271R.id.layout_op_sub);
        this.f971f = findViewById(C1271R.id.dcloud_image_edit_head);
        this.f972g = findViewById(C1271R.id.dcloud_image_edit_foot);
    }

    /* renamed from: a */
    public void mo1253a() {
        this.f971f.setVisibility(0);
        this.f972g.setVisibility(0);
    }

    /* renamed from: a */
    public abstract void mo1254a(int i);

    /* renamed from: a */
    public abstract void mo1255a(EnumC1853l2 enumC1853l2);

    /* renamed from: b */
    public void mo1258b(int i) {
        if (i >= 0) {
            this.f973h.setDisplayedChild(i);
        }
    }

    /* renamed from: c */
    public abstract Bitmap mo1259c();

    /* renamed from: c */
    public void mo1260c(int i) {
        if (i < 0) {
            this.f970e.setVisibility(8);
        } else {
            this.f974i.setDisplayedChild(i);
            this.f970e.setVisibility(0);
        }
    }

    /* renamed from: e */
    public abstract void mo1261e();

    /* renamed from: f */
    public abstract void mo1262f();

    /* renamed from: g */
    public abstract void mo1263g();

    /* renamed from: h */
    public abstract void mo1264h();

    /* renamed from: i */
    public abstract void mo1265i();

    /* renamed from: j */
    public abstract void mo1266j();

    /* renamed from: k */
    public abstract void mo1267k();

    /* renamed from: l */
    public void mo1268l() {
        if (this.f969d == null) {
            DialogC1492b dialogC1492b = new DialogC1492b(this, this);
            this.f969d = dialogC1492b;
            dialogC1492b.setOnShowListener(this);
            this.f969d.setOnDismissListener(this);
        }
        this.f969d.show();
    }

    /* renamed from: m */
    public abstract void mo1269m();

    /* renamed from: n */
    public void mo1270n() {
        int i = a.f975a[this.f966a.getMode().ordinal()];
        if (i == 1) {
            this.f967b.check(C1271R.id.rb_doodle);
            mo1260c(0);
        } else if (i == 2) {
            this.f967b.check(C1271R.id.rb_mosaic);
            mo1260c(1);
        } else {
            if (i != 3) {
                return;
            }
            this.f967b.clearCheck();
            mo1260c(-1);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.f966a.getMode() == EnumC1853l2.CLIP) {
            mo1262f();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        mo1254a(this.f968c.getCheckColor());
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id == C1271R.id.rb_doodle) {
            mo1255a(EnumC1853l2.DOODLE);
            return;
        }
        if (id == C1271R.id.btn_text) {
            mo1268l();
            return;
        }
        if (id == C1271R.id.rb_mosaic) {
            mo1255a(EnumC1853l2.MOSAIC);
            return;
        }
        if (id == C1271R.id.btn_clip) {
            mo1255a(EnumC1853l2.CLIP);
            return;
        }
        if (id == C1271R.id.btn_undo) {
            mo1269m();
            return;
        }
        if (id == C1271R.id.tv_done) {
            mo1264h();
            return;
        }
        if (id == C1271R.id.tv_cancel) {
            mo1261e();
            return;
        }
        if (id == C1271R.id.ib_clip_cancel) {
            mo1262f();
            return;
        }
        if (id == C1271R.id.ib_clip_done) {
            mo1265i();
        } else if (id == C1271R.id.tv_clip_reset) {
            mo1266j();
        } else if (id == C1271R.id.ib_clip_rotate) {
            mo1267k();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bitmap bitmapMo1259c = mo1259c();
        if (bitmapMo1259c != null) {
            setContentView(C1271R.layout.image_edit_activity);
            m1271d();
            this.f966a.setImageBitmap(bitmapMo1259c);
            mo1263g();
        } else {
            finish();
        }
        int i = Build.VERSION.SDK_INT;
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(512);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
    }

    public void onDismiss(DialogInterface dialogInterface) {
        this.f973h.setVisibility(0);
    }

    public void onShow(DialogInterface dialogInterface) {
        this.f973h.setVisibility(8);
    }

    /* renamed from: b */
    public void mo1257b() {
        this.f971f.setVisibility(4);
        this.f972g.setVisibility(4);
    }
}
