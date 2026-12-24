package io.dcloud.sdk.base.entry;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.core.app.JobIntentService;
import com.dcloud.android.widget.dialog.DCloudAlertDialog;
import com.nostra13.dcloudimageloader.core.download.BaseImageDownloader;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.p038p.AbstractC1790c;
import io.dcloud.p038p.AbstractC1819g0;
import io.dcloud.p038p.AbstractC1860m3;
import io.dcloud.p038p.AbstractC1864n1;
import io.dcloud.p038p.AbstractC1873o4;
import io.dcloud.p038p.C1861m4;
import io.dcloud.p038p.C1933y4;
import io.dcloud.sdk.activity.WebViewActivity;
import io.dcloud.sdk.base.service.DownloadService;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class AdData implements Parcelable {
    public static final Parcelable.Creator<AdData> CREATOR = new C1965d();

    /* renamed from: a */
    private int f2727a;
    private String action;

    /* renamed from: b */
    private String f2728b;
    private String bundle;

    /* renamed from: c */
    private byte[] f2729c;

    /* renamed from: d */
    private String f2730d;
    private String downloadAppName;
    private String dplk;

    /* renamed from: e */
    private String f2731e;
    private String expires;

    /* renamed from: f */
    private String f2732f;

    /* renamed from: g */
    private String f2733g;

    /* renamed from: h */
    private String f2734h;

    /* renamed from: i */
    private List f2735i;

    /* renamed from: j */
    private List f2736j;

    /* renamed from: k */
    private List f2737k;

    /* renamed from: l */
    private MotionEvent f2738l;

    /* renamed from: m */
    private MotionEvent f2739m;

    /* renamed from: n */
    private boolean f2740n;

    /* renamed from: o */
    private RectF f2741o;

    /* renamed from: p */
    protected Context f2742p;
    private String price;
    private String provider;
    private String src;
    private String tid;

    /* renamed from: ua */
    private String f2743ua;
    private String url;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class ExtBean implements Parcelable {
        public static final Parcelable.Creator<ExtBean> CREATOR = new C1960a();

        /* renamed from: a */
        private String f2744a;

        /* renamed from: b */
        private int f2745b;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.base.entry.AdData$ExtBean$a */
        class C1960a implements Parcelable.Creator {
            C1960a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ExtBean createFromParcel(Parcel parcel) {
                return new ExtBean(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ExtBean[] newArray(int i) {
                return new ExtBean[i];
            }
        }

        protected ExtBean(Parcel parcel) {
            this.f2744a = parcel.readString();
            this.f2745b = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2744a);
            parcel.writeInt(this.f2745b);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.entry.AdData$a */
    class RunnableC1962a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f2747a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC1966e f2748b;

        RunnableC1962a(String str, InterfaceC1966e interfaceC1966e) {
            this.f2747a = str;
            this.f2748b = interfaceC1966e;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            byte[] bArrM2464a = AbstractC1860m3.m2464a(AdData.this.src, (HashMap) null, true, new String[1]);
            if (bArrM2464a == null) {
                InterfaceC1966e interfaceC1966e = this.f2748b;
                if (interfaceC1966e != null) {
                    interfaceC1966e.mo2918a(60009, "图片下载失败");
                    return;
                }
                return;
            }
            AdData.this.f2729c = bArrM2464a;
            AbstractC1864n1.m2507a(AdData.this.f2729c, 0, this.f2747a);
            AdData.this.f2728b = this.f2747a;
            InterfaceC1966e interfaceC1966e2 = this.f2748b;
            if (interfaceC1966e2 != null) {
                interfaceC1966e2.mo2917a();
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.entry.AdData$b */
    class RunnableC1963b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f2750a;

        RunnableC1963b(Context context) {
            this.f2750a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f2750a;
            if (context != null) {
                AbstractC1819g0.m2022a(context, AdData.this.f2732f, AdData.this.tid, "", 50, AdData.this.f2731e, AdData.this.f2734h, AdData.this.f2733g, null);
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.entry.AdData$c */
    class RunnableC1964c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ TrackerBean f2752a;

        RunnableC1964c(TrackerBean trackerBean) {
            this.f2752a = trackerBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strM3142a = AdData.this.m3142a(this.f2752a.f2746a);
                HashMap map = new HashMap();
                map.put(IWebview.USER_AGENT, AbstractC1873o4.m2550e(AdData.this.f2742p));
                AbstractC1860m3.m2463a(strM3142a, map, true);
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.entry.AdData$d */
    class C1965d implements Parcelable.Creator {
        C1965d() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdData createFromParcel(Parcel parcel) {
            return new AdData(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AdData[] newArray(int i) {
            return new AdData[i];
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.entry.AdData$e */
    public interface InterfaceC1966e {
        /* renamed from: a */
        void mo2917a();

        /* renamed from: a */
        void mo2918a(int i, String str);
    }

    public AdData() {
        this.f2727a = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        this.f2731e = "";
        this.f2735i = new ArrayList();
        this.f2736j = new ArrayList();
        this.f2737k = new ArrayList();
        this.f2740n = false;
        this.f2741o = new RectF();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: h */
    public String m3157h() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("expires", this.expires);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: i */
    public int m3158i() {
        return this.f2727a;
    }

    /* renamed from: j */
    public String m3159j() {
        return this.tid;
    }

    /* renamed from: k */
    public String m3160k() {
        return this.f2730d;
    }

    /* renamed from: l */
    public String m3161l() {
        return this.url;
    }

    /* renamed from: m */
    public boolean m3162m() {
        if (this.f2742p == null) {
            return false;
        }
        return new File(this.f2742p.getCacheDir().getAbsolutePath() + "/dcloud_ad/" + this.src.hashCode()).exists();
    }

    /* renamed from: n */
    public boolean m3163n() {
        return (TextUtils.isEmpty(this.src) || TextUtils.isEmpty(this.action) || TextUtils.isEmpty(this.url)) ? false : true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.provider);
        parcel.writeString(this.f2743ua);
        parcel.writeString(this.src);
        parcel.writeString(this.action);
        parcel.writeString(this.url);
        parcel.writeString(this.bundle);
        parcel.writeString(this.downloadAppName);
        parcel.writeString(this.dplk);
        parcel.writeString(this.price);
        parcel.writeString(this.tid);
        parcel.writeString(this.expires);
        parcel.writeString(this.f2728b);
        parcel.writeByteArray(this.f2729c);
        parcel.writeString(this.f2730d);
        parcel.writeString(this.f2731e);
        parcel.writeString(this.f2732f);
        parcel.writeString(this.f2733g);
        parcel.writeString(this.f2734h);
        parcel.writeTypedList(this.f2735i);
        parcel.writeTypedList(this.f2736j);
        parcel.writeTypedList(this.f2737k);
        parcel.writeParcelable(this.f2738l, i);
        parcel.writeParcelable(this.f2739m, i);
        parcel.writeByte(this.f2740n ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f2741o, i);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    public static class TrackerBean implements Parcelable {
        public static final Parcelable.Creator<TrackerBean> CREATOR = new C1961a();

        /* renamed from: a */
        private String f2746a;

        /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
        /* renamed from: io.dcloud.sdk.base.entry.AdData$TrackerBean$a */
        class C1961a implements Parcelable.Creator {
            C1961a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TrackerBean createFromParcel(Parcel parcel) {
                return new TrackerBean(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public TrackerBean[] newArray(int i) {
                return new TrackerBean[i];
            }
        }

        public TrackerBean(String str) {
            this.f2746a = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2746a);
        }

        protected TrackerBean(Parcel parcel) {
            this.f2746a = parcel.readString();
        }
    }

    /* renamed from: b */
    void m3150b(JSONObject jSONObject) throws IOException {
        C1861m4.m2465a().m2470a(this.f2742p, this, jSONObject.toString());
    }

    /* renamed from: c */
    public void m3152c(Context context) {
        this.f2742p = context;
    }

    /* renamed from: d */
    public String m3153d() {
        return this.f2733g;
    }

    /* renamed from: e */
    public String m3154e() {
        return this.f2732f;
    }

    /* renamed from: f */
    public String m3155f() {
        return this.f2728b;
    }

    /* renamed from: g */
    public byte[] m3156g() {
        return this.f2729c;
    }

    /* renamed from: b */
    public void m3149b(MotionEvent motionEvent) {
        this.f2739m = motionEvent;
    }

    /* renamed from: c */
    public String m3151c() {
        return this.f2731e;
    }

    /* renamed from: a */
    private void m3133a(JSONObject jSONObject, InterfaceC1966e interfaceC1966e) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject == null) {
            if (interfaceC1966e != null) {
                interfaceC1966e.mo2918a(60007, "无广告填充");
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(getClass().getDeclaredFields()));
        if (getClass().getSuperclass() != null) {
            Field[] declaredFields = getClass().getSuperclass().getDeclaredFields();
            if (declaredFields.length > 0) {
                arrayList.addAll(Arrays.asList(declaredFields));
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Field field = (Field) obj;
            try {
                if (field.getType() == String.class && jSONObjectOptJSONObject.has(field.getName())) {
                    String strOptString = jSONObjectOptJSONObject.optString(field.getName());
                    field.setAccessible(true);
                    field.set(this, strOptString);
                }
            } catch (IllegalAccessException | Exception unused) {
            }
        }
        if (TextUtils.isEmpty(this.src)) {
            if (interfaceC1966e != null) {
                interfaceC1966e.mo2918a(60008, "图片资源路径异常");
                return;
            }
            return;
        }
        String str = this.f2742p.getCacheDir().getAbsolutePath() + "/dcloud_ad/img/" + this.src.hashCode();
        if (new File(str).exists()) {
            this.f2728b = str;
            if (interfaceC1966e != null) {
                interfaceC1966e.mo2917a();
                return;
            }
            return;
        }
        C1933y4.m2993a().m2994a(new RunnableC1962a(str, interfaceC1966e));
    }

    /* renamed from: b */
    private void m3135b(Context context) {
        m3130a(this.f2736j);
        if (!TextUtils.isEmpty(this.dplk) && AbstractC1790c.m1777d(context, this.dplk)) {
            m3130a(this.f2737k);
            C1933y4.m2993a().m2994a(new RunnableC1963b(context));
        }
        String str = this.action;
        str.getClass();
        str.hashCode();
        switch (str) {
            case "url":
                try {
                    Intent intent = new Intent();
                    int i = WebViewActivity.f2595o;
                    intent.setClass(context, WebViewActivity.class);
                    intent.putExtra("url", this.url);
                    intent.setData(Uri.parse(this.url));
                    intent.setAction("android.intent.action.VIEW");
                    intent.setFlags(268435456);
                    context.startActivity(intent);
                    break;
                } catch (Exception unused) {
                    return;
                }
            case "browser":
                AbstractC1790c.m1776c(context, this.url);
                break;
            case "download":
                Intent intent2 = new Intent();
                intent2.putExtra("url", this.url);
                intent2.putExtra("data", this);
                JobIntentService.enqueueWork(context, (Class<?>) DownloadService.class, 10010, intent2);
                break;
        }
    }

    protected AdData(Parcel parcel) {
        this.f2727a = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        this.f2731e = "";
        this.f2735i = new ArrayList();
        this.f2736j = new ArrayList();
        this.f2737k = new ArrayList();
        this.f2740n = false;
        this.f2741o = new RectF();
        this.provider = parcel.readString();
        this.f2743ua = parcel.readString();
        this.src = parcel.readString();
        this.action = parcel.readString();
        this.url = parcel.readString();
        this.bundle = parcel.readString();
        this.downloadAppName = parcel.readString();
        this.dplk = parcel.readString();
        this.price = parcel.readString();
        this.tid = parcel.readString();
        this.expires = parcel.readString();
        this.f2728b = parcel.readString();
        this.f2729c = parcel.createByteArray();
        this.f2730d = parcel.readString();
        this.f2731e = parcel.readString();
        this.f2732f = parcel.readString();
        this.f2733g = parcel.readString();
        this.f2734h = parcel.readString();
        Parcelable.Creator<TrackerBean> creator = TrackerBean.CREATOR;
        this.f2735i = parcel.createTypedArrayList(creator);
        this.f2736j = parcel.createTypedArrayList(creator);
        this.f2737k = parcel.createTypedArrayList(creator);
        this.f2738l = (MotionEvent) parcel.readParcelable(MotionEvent.class.getClassLoader());
        this.f2739m = (MotionEvent) parcel.readParcelable(MotionEvent.class.getClassLoader());
        this.f2740n = parcel.readByte() != 0;
        this.f2741o = (RectF) parcel.readParcelable(RectF.class.getClassLoader());
    }

    /* renamed from: b */
    public String m3148b() {
        return this.f2734h;
    }

    /* renamed from: a */
    private void m3132a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("report");
        if (jSONObjectOptJSONObject != null) {
            m3131a(jSONObjectOptJSONObject.optJSONArray("imptracker"), this.f2735i);
            m3131a(jSONObjectOptJSONObject.optJSONArray("clktracker"), this.f2736j);
            m3131a(jSONObjectOptJSONObject.optJSONArray("dptracker"), this.f2737k);
        }
    }

    /* renamed from: a */
    private void m3131a(JSONArray jSONArray, List list) {
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    list.add(new TrackerBean(jSONObjectOptJSONObject.optString("url")));
                }
            }
        }
    }

    /* renamed from: a */
    public void m3147a(JSONObject jSONObject, InterfaceC1966e interfaceC1966e, boolean z) throws IllegalAccessException, SecurityException, IOException, IllegalArgumentException {
        this.f2730d = String.valueOf(jSONObject.hashCode());
        m3132a(jSONObject);
        m3133a(jSONObject, interfaceC1966e);
        int iOptInt = jSONObject.optInt("skip", BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT);
        this.f2727a = iOptInt;
        if (iOptInt <= 0) {
            this.f2727a = BaseImageDownloader.DEFAULT_HTTP_CONNECT_TIMEOUT;
        }
        this.f2731e = jSONObject.optString("appid", "");
        this.f2734h = jSONObject.optString("adpid", "");
        this.tid = jSONObject.optString("tid", "");
        this.f2733g = jSONObject.optString("adid", "");
        this.f2732f = jSONObject.optString("did", "");
        if (m3163n() && z && !TextUtils.isEmpty(this.expires)) {
            m3150b(jSONObject);
        }
    }

    /* renamed from: a */
    public void m3146a(MotionEvent motionEvent) {
        this.f2738l = motionEvent;
    }

    /* renamed from: a */
    public void m3144a(Context context) {
        m3135b(context);
    }

    /* renamed from: a */
    String m3142a(String str) {
        try {
            String strReplace = str.replace("${User-Agent}", URLEncoder.encode(AbstractC1873o4.m2550e(this.f2742p), "utf-8")).replace("${click_id}", "");
            MotionEvent motionEvent = this.f2738l;
            int iRound = DCloudAlertDialog.DARK_THEME;
            String strReplace2 = strReplace.replace("${down_x}", String.valueOf(motionEvent != null ? Math.round(motionEvent.getX()) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent2 = this.f2738l;
            String strReplace3 = strReplace2.replace("${down_y}", String.valueOf(motionEvent2 != null ? Math.round(motionEvent2.getY()) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent3 = this.f2739m;
            String strReplace4 = strReplace3.replace("${up_x}", String.valueOf(motionEvent3 != null ? Math.round(motionEvent3.getX()) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent4 = this.f2739m;
            String strReplace5 = strReplace4.replace("${up_y}", String.valueOf(motionEvent4 != null ? Math.round(motionEvent4.getY()) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent5 = this.f2738l;
            String strReplace6 = strReplace5.replace("${relative_down_x}", String.valueOf(motionEvent5 != null ? Math.round(motionEvent5.getX() - this.f2741o.left) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent6 = this.f2738l;
            String strReplace7 = strReplace6.replace("${relative_down_y}", String.valueOf(motionEvent6 != null ? Math.round(motionEvent6.getY() - this.f2741o.top) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent7 = this.f2739m;
            String strReplace8 = strReplace7.replace("${relative_up_x}", String.valueOf(motionEvent7 != null ? Math.round(motionEvent7.getX() - this.f2741o.left) : DCloudAlertDialog.DARK_THEME));
            MotionEvent motionEvent8 = this.f2739m;
            if (motionEvent8 != null) {
                iRound = Math.round(motionEvent8.getY() - this.f2741o.top);
            }
            return strReplace8.replace("${relative_up_y}", String.valueOf(iRound)).replace("${ts}", String.valueOf(System.currentTimeMillis()));
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    /* renamed from: a */
    private void m3130a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1933y4.m2993a().m2994a(new RunnableC1964c((TrackerBean) it.next()));
        }
    }

    /* renamed from: a */
    public void mo3143a() {
        m3130a(this.f2735i);
    }

    /* renamed from: a */
    public void m3145a(RectF rectF) {
        this.f2741o = rectF;
    }
}
