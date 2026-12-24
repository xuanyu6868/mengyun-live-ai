package io.dcloud.common.p032ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Process;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.dcloud.PdrR;
import io.dcloud.WebviewActivity;
import io.dcloud.base.C1271R;
import io.dcloud.common.DHInterface.IApp;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.p032ui.Info.AndroidPrivacyResponse;
import io.dcloud.common.p032ui.PrivacyManager;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import java.io.File;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.common.ui.a */
/* loaded from: classes.dex */
public class C1408a {

    /* renamed from: a */
    Context f898a;

    /* renamed from: b */
    c f899b;

    /* renamed from: d */
    private PrivacyManager.InterfaceC1407b f901d;

    /* renamed from: e */
    private boolean f902e;

    /* renamed from: h */
    private d f905h;

    /* renamed from: c */
    private AndroidPrivacyResponse f900c = null;

    /* renamed from: f */
    private int f903f = PdrR.UNI_CUSTOM_PRIVACY_DIALOG_LAYOUT;

    /* renamed from: g */
    private boolean f904g = true;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$a */
    class a extends b {

        /* renamed from: c */
        final /* synthetic */ URLSpan f906c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e eVar, URLSpan uRLSpan) {
            super(eVar);
            this.f906c = uRLSpan;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            String string;
            try {
                if ("system".equalsIgnoreCase(C1408a.this.f900c.hrefLoader)) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(this.f906c.getURL()));
                    C1408a.this.f898a.startActivity(intent);
                    return;
                }
                Intent intent2 = new Intent();
                intent2.setClass(C1408a.this.f898a, WebviewActivity.class);
                String url = this.f906c.getURL();
                if (!TextUtils.isEmpty(url) && !url.startsWith(DeviceInfo.HTTP_PROTOCOL) && !url.startsWith(DeviceInfo.HTTPS_PROTOCOL) && !url.startsWith("HTTP://") && !url.startsWith("HTTPS://")) {
                    if (url.startsWith("./")) {
                        url = url.substring(2);
                    }
                    String str = BaseInfo.sDefaultBootApp + "/www/" + url;
                    if (PrivacyManager.getInstance().getIsAppAsset()) {
                        string = "file:///android_asset/apps/" + str;
                    } else {
                        File file = new File(BaseInfo.sCacheFsAppsPath + str);
                        StringBuilder sb = new StringBuilder(DeviceInfo.FILE_PROTOCOL);
                        sb.append(file.getPath());
                        string = sb.toString();
                    }
                    url = string;
                    intent2.putExtra(WebviewActivity.isLocalHtmlParam, true);
                    intent2.putExtra(WebviewActivity.noPermissionAllowParam, true);
                }
                intent2.putExtra("url", url);
                intent2.setData(Uri.parse(url));
                intent2.setAction("android.intent.action.VIEW");
                intent2.setFlags(268435456);
                intent2.putExtra("ANIM", "POP");
                C1408a.this.f898a.startActivity(intent2, ActivityOptionsCompat.makeCustomAnimation(C1408a.this.f898a, C1271R.anim.dcloud_pop_in, C1271R.anim.dcloud_pop_in_out).toBundle());
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$b */
    public abstract class b extends ClickableSpan {

        /* renamed from: a */
        e f908a;

        b(e eVar) {
            this.f908a = eVar;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            e eVar = this.f908a;
            if (eVar != null) {
                textPaint.setUnderlineText(eVar.f927b);
                textPaint.setColor(this.f908a.f926a);
            } else {
                textPaint.setUnderlineText(false);
                textPaint.setColor(-16776961);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$c */
    class c extends Dialog {

        /* renamed from: a */
        Context f910a;

        /* renamed from: b */
        private TextView f911b;

        /* renamed from: c */
        private TextView f912c;

        /* renamed from: d */
        private Button f913d;

        /* renamed from: e */
        private Button f914e;

        /* renamed from: f */
        private Button f915f;

        /* renamed from: g */
        private LinearLayout f916g;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$a */
        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
                C1408a.this.f905h.mo1206a(C1408a.this.f900c.version);
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$b */
        class b implements View.OnClickListener {
            b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
                C1408a.this.f905h.mo1205a();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$c, reason: collision with other inner class name */
        class ViewOnClickListenerC2701c implements View.OnClickListener {
            ViewOnClickListenerC2701c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
                C1408a.this.f905h.onCancel();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$d */
        class d implements View.OnClickListener {
            d() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.dismiss();
                C1408a.this.f905h.onCancel();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$e */
        class e implements DialogInterface.OnKeyListener {
            e() {
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() != 4) {
                    return false;
                }
                c.this.dismiss();
                Context context = c.this.f910a;
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
                Process.killProcess(Process.myPid());
                return true;
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$f */
        class f implements View.OnClickListener {
            f() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.cancel();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$g */
        class g implements View.OnClickListener {
            g() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.cancel();
            }
        }

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.common.ui.a$c$h */
        class h implements View.OnClickListener {
            h() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c.this.cancel();
            }
        }

        public c(Context context) {
            super(context);
            requestWindowFeature(1);
            this.f910a = context;
            m1229c();
            m1226a();
            if (f.m1232a(this.f916g.getTag() != null ? this.f916g.getTag().toString() : "").f928a) {
                getWindow().setLayout(-1, -1);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m1228b() {
            int color;
            int color2;
            int color3;
            int color4;
            int color5;
            this.f913d.setOnClickListener(new a());
            Button button = this.f915f;
            if (button != null) {
                button.setOnClickListener(new b());
            }
            if (C1408a.this.f904g) {
                if (!TextUtils.isEmpty(C1408a.this.f900c.second.title)) {
                    this.f911b.setText(C1408a.this.f900c.second.title);
                }
                if (!TextUtils.isEmpty(C1408a.this.f900c.second.message)) {
                    e eVarM1231a = e.m1231a(this.f912c.getTag() != null ? this.f912c.getTag().toString() : "");
                    this.f912c.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f912c.setAutoLinkMask(1);
                    TextView textView = this.f912c;
                    C1408a c1408a = C1408a.this;
                    textView.setText(c1408a.m1216a(c1408a.f900c.second.message, eVarM1231a));
                    this.f912c.setGravity(C1408a.this.m1210a("left"));
                }
                if (!TextUtils.isEmpty(C1408a.this.f900c.second.buttonAccept)) {
                    this.f913d.setVisibility(0);
                    this.f913d.setText(C1408a.this.f900c.second.buttonAccept);
                }
                if (TextUtils.isEmpty(C1408a.this.f900c.second.buttonRefuse)) {
                    this.f914e.setVisibility(8);
                } else {
                    this.f914e.setText(C1408a.this.f900c.second.buttonRefuse);
                    this.f914e.setVisibility(0);
                    this.f914e.setOnClickListener(new ViewOnClickListenerC2701c());
                }
            } else {
                if (!TextUtils.isEmpty(C1408a.this.f900c.title)) {
                    this.f911b.setText(C1408a.this.f900c.title);
                }
                if (!TextUtils.isEmpty(C1408a.this.f900c.message)) {
                    e eVarM1231a2 = e.m1231a(this.f912c.getTag() != null ? this.f912c.getTag().toString() : "");
                    this.f912c.setMovementMethod(LinkMovementMethod.getInstance());
                    this.f912c.setAutoLinkMask(1);
                    TextView textView2 = this.f912c;
                    C1408a c1408a2 = C1408a.this;
                    textView2.setText(c1408a2.m1216a(c1408a2.f900c.message, eVarM1231a2));
                    this.f912c.setGravity(C1408a.this.m1210a("left"));
                }
                if (!TextUtils.isEmpty(C1408a.this.f900c.buttonAccept)) {
                    this.f913d.setVisibility(0);
                    this.f913d.setText(C1408a.this.f900c.buttonAccept);
                }
                if (TextUtils.isEmpty(C1408a.this.f900c.buttonRefuse)) {
                    this.f914e.setVisibility(8);
                } else {
                    this.f914e.setText(C1408a.this.f900c.buttonRefuse);
                    this.f914e.setVisibility(0);
                    this.f914e.setOnClickListener(new d());
                }
            }
            if (C1408a.this.f900c.styles != null) {
                if (!TextUtils.isEmpty(C1408a.this.f900c.styles.backgroundColor)) {
                    String str = !TextUtils.isEmpty(C1408a.this.f900c.styles.borderRadius) ? C1408a.this.f900c.styles.borderRadius : "10px";
                    try {
                        color5 = Color.parseColor(C1408a.this.f900c.styles.backgroundColor);
                    } catch (Exception unused) {
                        color5 = -1;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(color5);
                    gradientDrawable.setCornerRadius(C1408a.this.m1207a(this.f910a, PdrUtil.parseInt(str, 1, 10)));
                    this.f916g.setBackground(gradientDrawable);
                }
                int color6 = -16777216;
                if (C1408a.this.f900c.styles.title != null) {
                    try {
                        color = Color.parseColor(C1408a.this.f900c.styles.title.color);
                    } catch (Exception unused2) {
                        color = -16777216;
                    }
                    this.f911b.setTextColor(color);
                }
                if (C1408a.this.f900c.styles.content != null) {
                    try {
                        color2 = Color.parseColor(C1408a.this.f900c.styles.content.color);
                    } catch (Exception unused3) {
                        color2 = -16777216;
                    }
                    this.f912c.setTextColor(color2);
                }
                if (C1408a.this.f900c.styles.buttonAccept != null && !TextUtils.isEmpty(C1408a.this.f900c.styles.buttonAccept.color)) {
                    try {
                        color4 = Color.parseColor(C1408a.this.f900c.styles.buttonAccept.color);
                    } catch (Exception unused4) {
                        color4 = -16777216;
                    }
                    this.f913d.setTextColor(color4);
                }
                if (C1408a.this.f900c.styles.buttonRefuse != null && !TextUtils.isEmpty(C1408a.this.f900c.styles.buttonRefuse.color)) {
                    try {
                        color3 = Color.parseColor(C1408a.this.f900c.styles.buttonRefuse.color);
                    } catch (Exception unused5) {
                        color3 = -16777216;
                    }
                    this.f914e.setTextColor(color3);
                }
                if (C1408a.this.f900c.styles.buttonVisitor != null && !TextUtils.isEmpty(C1408a.this.f900c.styles.buttonVisitor.color)) {
                    try {
                        color6 = Color.parseColor(C1408a.this.f900c.styles.buttonVisitor.color);
                    } catch (Exception unused6) {
                    }
                    this.f915f.setTextColor(color6);
                }
            }
            if (C1408a.this.f900c.backToExit) {
                setOnKeyListener(new e());
            }
        }

        /* renamed from: c */
        private void m1229c() {
            View viewInflate = LayoutInflater.from(this.f910a).inflate(C1408a.this.f903f, (ViewGroup) null);
            setContentView(viewInflate);
            this.f914e = (Button) viewInflate.findViewById(C1271R.id.btn_custom_privacy_cancel);
            this.f913d = (Button) viewInflate.findViewById(C1271R.id.btn_custom_privacy_sure);
            this.f915f = (Button) viewInflate.findViewById(C1271R.id.btn_custom_privacy_visitor);
            this.f912c = (TextView) viewInflate.findViewById(C1271R.id.tv_privacy_content);
            this.f911b = (TextView) viewInflate.findViewById(C1271R.id.tv_custom_privacy_title);
            this.f916g = (LinearLayout) viewInflate.findViewById(C1271R.id.ll_content_layout);
            getWindow().setBackgroundDrawable(new ColorDrawable(0));
            m1230d();
            if (this.f915f != null) {
                if (C1408a.this.f900c.disagreeMode.visitorEntry) {
                    this.f915f.setVisibility(0);
                } else {
                    this.f915f.setVisibility(8);
                }
            }
        }

        /* renamed from: d */
        public void m1230d() {
            Display defaultDisplay = ((Activity) this.f910a).getWindowManager().getDefaultDisplay();
            if (this.f910a.getResources().getConfiguration().orientation == 1) {
                this.f912c.setMaxHeight((int) (defaultDisplay.getHeight() * 0.6d));
            } else {
                this.f912c.setMaxHeight((int) (defaultDisplay.getHeight() * 0.2d));
            }
        }

        /* renamed from: a */
        private void m1226a() {
            this.f914e.setOnClickListener(new f());
            this.f913d.setOnClickListener(new g());
            Button button = this.f915f;
            if (button != null) {
                button.setOnClickListener(new h());
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$d */
    public interface d {
        /* renamed from: a */
        void mo1205a();

        /* renamed from: a */
        void mo1206a(String str);

        void onCancel();
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$e */
    public static class e {

        /* renamed from: a */
        public int f926a;

        /* renamed from: b */
        public boolean f927b;

        /* renamed from: a */
        public static e m1231a(String str) {
            e eVar = new e();
            if (TextUtils.isEmpty(str)) {
                return eVar;
            }
            JSONObject object = JSON.parseObject(str);
            eVar.f927b = object.getBoolean("linkLine").booleanValue();
            eVar.f926a = Color.parseColor(object.getString("linkColor"));
            return eVar;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.a$f */
    public static class f {

        /* renamed from: a */
        public boolean f928a = false;

        /* renamed from: a */
        public static f m1232a(String str) {
            f fVar = new f();
            if (!TextUtils.isEmpty(str)) {
                JSONObject object = JSON.parseObject(str);
                if (object.containsKey(IApp.ConfigProperty.CONFIG_FULLSCREEN)) {
                    fVar.f928a = object.getBoolean(IApp.ConfigProperty.CONFIG_FULLSCREEN).booleanValue();
                }
            }
            return fVar;
        }
    }

    public C1408a(Context context) {
        this.f898a = context;
    }

    /* renamed from: e */
    public void m1225e() {
        c cVar = new c(this.f898a);
        this.f899b = cVar;
        cVar.setCanceledOnTouchOutside(false);
        this.f899b.setCancelable(false);
        this.f899b.m1228b();
        this.f899b.show();
    }

    /* renamed from: b */
    public PrivacyManager.InterfaceC1407b m1222b() {
        return this.f901d;
    }

    /* renamed from: c */
    public boolean m1223c() {
        return this.f902e;
    }

    /* renamed from: d */
    public boolean m1224d() {
        c cVar = this.f899b;
        return cVar != null && cVar.isShowing();
    }

    /* renamed from: a */
    public void m1220a(PrivacyManager.InterfaceC1407b interfaceC1407b) {
        this.f901d = interfaceC1407b;
    }

    /* renamed from: a */
    public void m1221a(boolean z) {
        this.f902e = z;
    }

    /* renamed from: a */
    public void m1218a(int i) {
        if (i != 0) {
            this.f903f = i;
        }
    }

    /* renamed from: a */
    public void m1219a(AndroidPrivacyResponse androidPrivacyResponse, boolean z, d dVar) {
        this.f900c = androidPrivacyResponse;
        this.f904g = z;
        this.f905h = dVar;
    }

    /* renamed from: a */
    public CharSequence m1216a(String str, e eVar) {
        Spanned spannedFromHtml = Html.fromHtml(str);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
        for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannedFromHtml.length(), URLSpan.class)) {
            m1212a(spannableStringBuilder, uRLSpan, eVar);
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    private void m1212a(SpannableStringBuilder spannableStringBuilder, URLSpan uRLSpan, e eVar) {
        spannableStringBuilder.setSpan(new a(eVar, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
    }

    /* renamed from: a */
    public void m1217a() {
        c cVar = this.f899b;
        if (cVar != null) {
            cVar.dismiss();
            this.f899b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m1207a(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m1210a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 17;
        }
        str.getClass();
        str.hashCode();
        switch (str) {
            case "bottom":
                return 80;
            case "left":
                return 3;
            case "right":
                return 5;
            default:
                return 17;
        }
    }
}
