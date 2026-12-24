package io.dcloud.common.p032ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.alibaba.fastjson.JSONObject;
import com.taobao.weex.performance.WXInstanceApm;
import io.dcloud.PdrR;
import io.dcloud.base.C1271R;
import io.dcloud.common.adapter.util.AndroidResources;
import io.dcloud.common.adapter.util.C1370SP;
import io.dcloud.common.p032ui.C1408a;
import io.dcloud.common.p032ui.Info.AndroidPrivacyResponse;
import io.dcloud.common.util.AppRuntime;
import io.dcloud.common.util.BaseInfo;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.TitleNViewUtil;
import io.dcloud.common.util.language.LanguageUtil;
import io.dcloud.feature.internal.sdk.SDK;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public class PrivacyManager {

    /* renamed from: f */
    private static PrivacyManager f889f;

    /* renamed from: a */
    private List f890a = new ArrayList();

    /* renamed from: b */
    private AndroidPrivacyResponse f891b = new AndroidPrivacyResponse();

    /* renamed from: c */
    private boolean f892c = false;

    /* renamed from: d */
    public boolean f893d = false;

    /* renamed from: e */
    private C1408a f894e;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    @FunctionalInterface
    public interface PrivacyAgreeCallback {
        void call(Boolean bool);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PrivacyManager$b */
    public interface InterfaceC1407b {
        /* renamed from: a */
        void mo878a();

        /* renamed from: a */
        void mo879a(AndroidPrivacyResponse androidPrivacyResponse);

        /* renamed from: a */
        void mo880a(String str);

        /* renamed from: b */
        void mo881b(AndroidPrivacyResponse androidPrivacyResponse);
    }

    private PrivacyManager() {
    }

    public static PrivacyManager getInstance() {
        if (f889f == null) {
            f889f = new PrivacyManager();
        }
        return f889f;
    }

    public static boolean isDebugMode() throws ClassNotFoundException {
        Class<?> cls;
        try {
            cls = Class.forName("io.dcloud.common.util.net.http.LocalServer2");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        return cls != null;
    }

    public boolean getIsAppAsset() {
        return this.f893d;
    }

    public void init(Context context) {
        init(context, null);
    }

    public boolean isAgreePrivacy(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("privacy_config_uni_sp_file", 0);
        return "1".equals(C1370SP.getBundleData(context, "pdr", "scok")) && sharedPreferences.getString("privacy_config_version_uni_current_key", "emptyPrivacyVersion").equals(this.f891b.version) && sharedPreferences.getInt("privacy_config_choose_disagree_uni_current_key", 0) == 0;
    }

    public boolean isNotPrivacyAllRight(Context context) {
        if (!this.f892c) {
            init(context);
        }
        String str = this.f891b.prompt;
        String bundleData = C1370SP.getBundleData(context, "pdr", "scok");
        return (PdrUtil.isEmpty(bundleData) || !bundleData.equals("1")) && !PdrUtil.isEmpty(str) && str.equalsIgnoreCase("template");
    }

    public boolean isPrivacyVersionChange(Context context) {
        this.f892c = false;
        init(context);
        return (SDK.isUniMPSDK() || !"template".equals(this.f891b.prompt) || context.getSharedPreferences("privacy_config_uni_sp_file", 0).getString("privacy_config_version_uni_current_key", "").equals(this.f891b.version)) ? false : true;
    }

    public void reInit(Context context, JSONObject jSONObject) throws Throwable {
        if (jSONObject != null) {
            this.f892c = false;
            init(context, jSONObject);
        } else {
            this.f892c = false;
            init(context, null);
        }
    }

    public void registerPrivacyAgreeListener(String str, PrivacyAgreeCallback privacyAgreeCallback) {
        this.f890a.add(new Pair(str, privacyAgreeCallback));
    }

    public void resetPrivacyLocalConfig(Context context) {
        context.getSharedPreferences("privacy_config_uni_sp_file", 0).edit().putString("privacy_config_version_uni_current_key", "").putInt("privacy_config_choose_disagree_uni_current_key", 0).apply();
        C1370SP.setBundleData(context, "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        this.f890a.forEach(new Consumer() { // from class: io.dcloud.common.ui.PrivacyManager$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PrivacyManager.m1202a((Pair) obj);
            }
        });
    }

    public void restartPrivacyDialogIfNeed(Activity activity) {
        C1408a c1408a = this.f894e;
        if (c1408a == null || !c1408a.m1224d()) {
            return;
        }
        InterfaceC1407b interfaceC1407bM1222b = this.f894e.m1222b();
        boolean zM1223c = this.f894e.m1223c();
        this.f894e.m1217a();
        this.f894e = null;
        showPrivacyDialog(activity, interfaceC1407bM1222b, zM1223c, true);
    }

    public void setAgreePrivacy(Context context, final boolean z) {
        C1370SP.setBundleData(context, "pdr", "scok", z ? "1" : WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
        context.getSharedPreferences("privacy_config_uni_sp_file", 0).edit().putInt("privacy_config_choose_disagree_uni_current_key", !z ? 1 : 0).putString("privacy_config_version_uni_current_key", this.f891b.version).apply();
        this.f890a.forEach(new Consumer() { // from class: io.dcloud.common.ui.PrivacyManager$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PrivacyManager.m1203a(z, (Pair) obj);
            }
        });
    }

    public void showPrivacyDialog(Activity activity, InterfaceC1407b interfaceC1407b, boolean z, boolean z2) {
        if (!m1204a(activity)) {
            interfaceC1407b.mo880a(this.f891b.prompt);
            return;
        }
        C1406a c1406a = new C1406a(activity, interfaceC1407b);
        C1408a c1408a = this.f894e;
        if (c1408a != null) {
            c1408a.m1217a();
            this.f894e = null;
        }
        if (z) {
            C1408a c1408a2 = new C1408a(activity);
            this.f894e = c1408a2;
            c1408a2.m1220a(interfaceC1407b);
            this.f894e.m1221a(true);
            this.f894e.m1219a(this.f891b, true, (C1408a.d) c1406a);
            this.f894e.m1218a(C1271R.layout.dcloud_custom_privacy_second_dialog_layout);
            this.f894e.m1225e();
            return;
        }
        C1408a c1408a3 = new C1408a(activity);
        this.f894e = c1408a3;
        c1408a3.m1220a(interfaceC1407b);
        this.f894e.m1221a(false);
        this.f894e.m1218a(C1271R.layout.dcloud_custom_privacy_dialog_layout);
        this.f894e.m1219a(this.f891b, false, (C1408a.d) c1406a);
        this.f894e.m1225e();
    }

    public void unRegisterPrivacyAgreeAllListener() {
        this.f890a.clear();
    }

    public void unRegisterPrivacyAgreeListener(String str) {
        Iterator it = this.f890a.iterator();
        while (it.hasNext()) {
            if (((Pair) it.next()).first.equals(str)) {
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m1202a(Pair pair) {
        ((PrivacyAgreeCallback) pair.second).call(Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void init(Context context, JSONObject jSONObject) throws Throwable {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (this.f892c) {
            return;
        }
        this.f893d = AppRuntime.isAppResourcesInAssetsPath(context, "");
        String str = BaseInfo.sCacheFsAppsPath;
        String str2 = BaseInfo.sDefaultBootApp + "/www/androidPrivacy.json";
        if (jSONObject == null) {
            Object obj = null;
            if (this.f893d) {
                String strM1200a = m1200a(context, "apps/" + str2);
                if (!TextUtils.isEmpty(strM1200a)) {
                    try {
                        Object object = JSONObject.parseObject(strM1200a, (Class<Object>) AndroidPrivacyResponse.class);
                        jSONObject = JSONObject.parseObject(strM1200a);
                        obj = object;
                    } catch (Exception unused) {
                        Log.e("uniapp", "privacy json format error");
                        jSONObject = null;
                    }
                    if (obj instanceof AndroidPrivacyResponse) {
                        this.f891b = (AndroidPrivacyResponse) obj;
                    } else {
                        this.f891b = new AndroidPrivacyResponse();
                    }
                }
            } else {
                File file = new File(str + str2);
                if (file.exists()) {
                    String strM1201a = m1201a(file.getPath());
                    try {
                        Object object2 = JSONObject.parseObject(strM1201a, (Class<Object>) AndroidPrivacyResponse.class);
                        jSONObject = JSONObject.parseObject(strM1201a);
                        obj = object2;
                    } catch (Exception unused2) {
                        Log.e("uniapp", "privacy json format error");
                        jSONObject = null;
                    }
                    if (obj instanceof AndroidPrivacyResponse) {
                        this.f891b = (AndroidPrivacyResponse) obj;
                    } else {
                        this.f891b = new AndroidPrivacyResponse();
                    }
                } else {
                    if (!new File(str + BaseInfo.sDefaultBootApp).exists()) {
                        String strM1200a2 = m1200a(context, "apps/" + str2);
                        if (TextUtils.isEmpty(strM1200a2)) {
                            jSONObject = null;
                        } else {
                            try {
                                Object object3 = JSONObject.parseObject(strM1200a2, (Class<Object>) AndroidPrivacyResponse.class);
                                jSONObject = JSONObject.parseObject(strM1200a2);
                                obj = object3;
                            } catch (Exception unused3) {
                                jSONObject = null;
                            }
                            if (obj instanceof AndroidPrivacyResponse) {
                                this.f891b = (AndroidPrivacyResponse) obj;
                            } else {
                                this.f891b = new AndroidPrivacyResponse();
                            }
                        }
                    }
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (this.f891b == null) {
            this.f891b = new AndroidPrivacyResponse();
        }
        AndroidPrivacyResponse androidPrivacyResponse = this.f891b;
        if (androidPrivacyResponse.second == null) {
            androidPrivacyResponse.second = new AndroidPrivacyResponse.SecondDTO();
        }
        AndroidPrivacyResponse androidPrivacyResponse2 = this.f891b;
        if (androidPrivacyResponse2.styles == null) {
            androidPrivacyResponse2.styles = new AndroidPrivacyResponse.StylesDTO();
        }
        AndroidPrivacyResponse.StylesDTO stylesDTO = this.f891b.styles;
        if (stylesDTO.title == null) {
            stylesDTO.title = new AndroidPrivacyResponse.StylesDTO.TitleDTO();
        }
        AndroidPrivacyResponse.StylesDTO stylesDTO2 = this.f891b.styles;
        if (stylesDTO2.buttonRefuse == null) {
            stylesDTO2.buttonRefuse = new AndroidPrivacyResponse.StylesDTO.ButtonRefuseDTO();
        }
        AndroidPrivacyResponse.StylesDTO stylesDTO3 = this.f891b.styles;
        if (stylesDTO3.buttonAccept == null) {
            stylesDTO3.buttonAccept = new AndroidPrivacyResponse.StylesDTO.ButtonAcceptDTO();
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("titleLocales");
        if (jSONObject2 != null) {
            AndroidPrivacyResponse androidPrivacyResponse3 = this.f891b;
            androidPrivacyResponse3.title = LanguageUtil.getString(jSONObject2, androidPrivacyResponse3.title);
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("messageLocales");
        if (jSONObject3 != null) {
            AndroidPrivacyResponse androidPrivacyResponse4 = this.f891b;
            androidPrivacyResponse4.message = LanguageUtil.getString(jSONObject3, androidPrivacyResponse4.message);
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("buttonAcceptLocales");
        if (jSONObject4 != null) {
            AndroidPrivacyResponse androidPrivacyResponse5 = this.f891b;
            androidPrivacyResponse5.buttonAccept = LanguageUtil.getString(jSONObject4, androidPrivacyResponse5.buttonAccept);
        }
        JSONObject jSONObject5 = jSONObject.getJSONObject("buttonRefuseLocales");
        if (jSONObject5 != null) {
            AndroidPrivacyResponse androidPrivacyResponse6 = this.f891b;
            androidPrivacyResponse6.buttonRefuse = LanguageUtil.getString(jSONObject5, androidPrivacyResponse6.buttonRefuse);
        }
        JSONObject jSONObject6 = jSONObject.getJSONObject("second");
        if (jSONObject6 != null) {
            JSONObject jSONObject7 = jSONObject6.getJSONObject("titleLocales");
            if (jSONObject7 != null) {
                AndroidPrivacyResponse.SecondDTO secondDTO = this.f891b.second;
                secondDTO.title = LanguageUtil.getString(jSONObject7, secondDTO.title);
            }
            JSONObject jSONObject8 = jSONObject6.getJSONObject("messageLocales");
            if (jSONObject8 != null) {
                AndroidPrivacyResponse.SecondDTO secondDTO2 = this.f891b.second;
                secondDTO2.message = LanguageUtil.getString(jSONObject8, secondDTO2.message);
            }
            JSONObject jSONObject9 = jSONObject6.getJSONObject("buttonAcceptLocales");
            if (jSONObject9 != null) {
                AndroidPrivacyResponse.SecondDTO secondDTO3 = this.f891b.second;
                secondDTO3.buttonAccept = LanguageUtil.getString(jSONObject9, secondDTO3.buttonAccept);
            }
            JSONObject jSONObject10 = jSONObject6.getJSONObject("buttonRefuseLocales");
            if (jSONObject10 != null) {
                AndroidPrivacyResponse.SecondDTO secondDTO4 = this.f891b.second;
                secondDTO4.buttonRefuse = LanguageUtil.getString(jSONObject10, secondDTO4.buttonRefuse);
            }
        }
        if (TextUtils.isEmpty(this.f891b.version)) {
            this.f891b.version = "emptyPrivacyVersion";
        }
        if (TextUtils.isEmpty(this.f891b.prompt)) {
            String metaValue = AndroidResources.getMetaValue("DCLOUD_PRIVACY_PROMPT");
            if (metaValue == null) {
                metaValue = "";
            }
            this.f891b.prompt = metaValue;
        }
        if (TextUtils.isEmpty(this.f891b.title) && (i8 = PdrR.getInt(context, "string", "dcloud_privacy_prompt_title")) != 0) {
            String string = context.getString(i8);
            if (string == null) {
                string = "";
            }
            this.f891b.title = string;
        }
        if (TextUtils.isEmpty(this.f891b.message) && (i7 = PdrR.getInt(context, "string", "dcloud_privacy_prompt_message")) != 0) {
            String string2 = context.getString(i7);
            if (string2 == null) {
                string2 = "";
            }
            this.f891b.message = string2;
        }
        if (TextUtils.isEmpty(this.f891b.buttonAccept) && (i6 = PdrR.getInt(context, "string", "dcloud_privacy_prompt_accept_button_text")) != 0) {
            String string3 = context.getString(i6);
            if (string3 == null) {
                string3 = "";
            }
            this.f891b.buttonAccept = string3;
        }
        if (TextUtils.isEmpty(this.f891b.buttonRefuse) && (i5 = PdrR.getInt(context, "string", "dcloud_privacy_prompt_refuse_button_text")) != 0) {
            String string4 = context.getString(i5);
            if (string4 == null) {
                string4 = "";
            }
            this.f891b.buttonRefuse = string4;
        }
        if (TextUtils.isEmpty(this.f891b.second.message) && (i4 = PdrR.getInt(context, "string", "dcloud_second_privacy_prompt_message")) != 0) {
            String string5 = context.getString(i4);
            if (string5 == null) {
                string5 = "";
            }
            this.f891b.second.message = string5;
        }
        if (TextUtils.isEmpty(this.f891b.second.title) && (i3 = PdrR.getInt(context, "string", "dcloud_second_privacy_prompt_title")) != 0) {
            String string6 = context.getString(i3);
            if (string6 == null) {
                string6 = "";
            }
            this.f891b.second.title = string6;
        }
        if (TextUtils.isEmpty(this.f891b.second.buttonAccept) && (i2 = PdrR.getInt(context, "string", "dcloud_second_privacy_prompt_accept_button_text")) != 0) {
            String string7 = context.getString(i2);
            if (string7 == null) {
                string7 = "";
            }
            this.f891b.second.buttonAccept = string7;
        }
        if (TextUtils.isEmpty(this.f891b.second.buttonRefuse) && (i = PdrR.getInt(context, "string", "dcloud_second_privacy_prompt_refuse_button_text")) != 0) {
            String string8 = context.getString(i);
            this.f891b.second.buttonRefuse = string8 != null ? string8 : "";
        }
        if (TextUtils.isEmpty(this.f891b.styles.backgroundColor)) {
            this.f891b.styles.backgroundColor = TitleNViewUtil.TRANSPARENT_BUTTON_TEXT_COLOR;
        }
        if (TextUtils.isEmpty(this.f891b.styles.borderRadius)) {
            this.f891b.styles.borderRadius = "10px";
        }
        if (TextUtils.isEmpty(this.f891b.styles.title.color)) {
            this.f891b.styles.title.color = "#000000";
        }
        if (TextUtils.isEmpty(this.f891b.styles.buttonAccept.color)) {
            this.f891b.styles.buttonAccept.color = "#000000";
        }
        if (TextUtils.isEmpty(this.f891b.styles.buttonRefuse.color)) {
            this.f891b.styles.buttonRefuse.color = "#000000";
        }
        if (TextUtils.isEmpty(this.f891b.buttonAccept)) {
            this.f891b.styles.buttonAccept.color = "#000000";
        }
        if (TextUtils.isEmpty(this.f891b.styles.buttonRefuse.color)) {
            this.f891b.styles.buttonRefuse.color = "#000000";
        }
        this.f892c = true;
    }

    /* renamed from: a */
    private static String m1201a(String str) throws Throwable {
        BufferedReader bufferedReader;
        File file = new File(str);
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            stringBuffer.append(line);
                        } else {
                            bufferedReader.close();
                            String string = stringBuffer.toString();
                            try {
                                bufferedReader.close();
                                return string;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return string;
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader2 = bufferedReader;
                        e.printStackTrace();
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e3) {
                                e3.printStackTrace();
                            }
                        }
                        return stringBuffer.toString();
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = bufferedReader2;
            }
        } catch (IOException e5) {
            e = e5;
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.common.ui.PrivacyManager$a */
    class C1406a implements C1408a.d {

        /* renamed from: a */
        final /* synthetic */ Activity f895a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC1407b f896b;

        C1406a(Activity activity, InterfaceC1407b interfaceC1407b) {
            this.f895a = activity;
            this.f896b = interfaceC1407b;
        }

        @Override // io.dcloud.common.p032ui.C1408a.d
        /* renamed from: a */
        public void mo1206a(String str) {
            this.f895a.getSharedPreferences("privacy_config_uni_sp_file", 0).edit().putString("privacy_config_version_uni_current_key", str).apply();
            C1370SP.setBundleData(this.f895a, "pdr", "scok", "1");
            this.f896b.mo878a();
        }

        @Override // io.dcloud.common.p032ui.C1408a.d
        public void onCancel() {
            C1370SP.setBundleData(this.f895a, "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
            this.f896b.mo879a(PrivacyManager.this.f891b);
            this.f895a.getSharedPreferences("privacy_config_uni_sp_file", 0).edit().putInt("privacy_config_choose_disagree_uni_current_key", 1).apply();
        }

        @Override // io.dcloud.common.p032ui.C1408a.d
        /* renamed from: a */
        public void mo1205a() {
            C1370SP.setBundleData(this.f895a, "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
            this.f896b.mo881b(PrivacyManager.this.f891b);
        }
    }

    /* renamed from: a */
    private static String m1200a(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            return new String(bArr);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    private boolean m1204a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("privacy_config_uni_sp_file", 0);
        String string = sharedPreferences.getString("privacy_config_version_uni_current_key", "emptyPrivacyVersion");
        int i = sharedPreferences.getInt("privacy_config_choose_disagree_uni_current_key", 0);
        if (!string.equals(this.f891b.version) && !"emptyPrivacyVersion".equals(string)) {
            sharedPreferences.edit().putInt("privacy_config_choose_disagree_uni_current_key", 0).apply();
            C1370SP.setBundleData(context, "pdr", "scok", "");
            if (!this.f891b.prompt.equals("template")) {
                return false;
            }
            C1370SP.setBundleData(context, "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
            return true;
        }
        if (this.f891b.prompt.equals("template")) {
            AndroidPrivacyResponse.disagreeModeDTO disagreemodedto = this.f891b.disagreeMode;
            if (((!disagreemodedto.support && !disagreemodedto.visitorEntry) || disagreemodedto.showAlways || i != 1) && !"1".equals(C1370SP.getBundleData(context, "pdr", "scok"))) {
                C1370SP.setBundleData(context, "pdr", "scok", WXInstanceApm.VALUE_ERROR_CODE_DEFAULT);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m1203a(boolean z, Pair pair) {
        ((PrivacyAgreeCallback) pair.second).call(Boolean.valueOf(z));
    }
}
