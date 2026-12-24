package io.dcloud.sdk.base.entry;

import android.content.Context;
import io.dcloud.p038p.C1861m4;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.sdk.base.entry.a */
/* loaded from: classes2.dex */
public class C1967a {

    /* renamed from: a */
    private long f2756a;

    /* renamed from: b */
    private String f2757b;

    /* renamed from: c */
    private AdData f2758c;

    public C1967a(String str) {
        this.f2757b = str;
    }

    /* renamed from: a */
    public void m3174a(String str) {
        try {
            Date date = new SimpleDateFormat("yy-MM-dd HH:mm:ss", Locale.ENGLISH).parse(new JSONObject(str).optString("expires"));
            if (date != null) {
                this.f2756a = date.getTime();
            }
        } catch (ParseException | JSONException unused) {
        }
    }

    /* renamed from: b */
    public boolean m3175b() {
        return System.currentTimeMillis() > this.f2756a;
    }

    /* renamed from: a */
    public void m3172a(Context context, AdData adData) throws IllegalAccessException, SecurityException, IOException, IllegalArgumentException {
        if (adData != null) {
            adData.m3152c(context);
            String strM2469a = C1861m4.m2465a().m2469a(context, this.f2757b);
            if (strM2469a != null) {
                try {
                    adData.m3147a(new JSONObject(strM2469a), null, false);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* renamed from: a */
    public void m3173a(AdData adData) {
        this.f2758c = adData;
    }

    /* renamed from: a */
    public String m3171a() {
        return this.f2757b;
    }
}
