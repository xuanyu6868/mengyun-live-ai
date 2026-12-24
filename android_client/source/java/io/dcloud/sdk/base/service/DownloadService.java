package io.dcloud.sdk.base.service;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.core.app.JobIntentService;
import io.dcloud.p038p.AbstractC1811f;
import io.dcloud.p038p.AbstractC1819g0;
import io.dcloud.p038p.AbstractC1864n1;
import io.dcloud.p038p.C1933y4;
import io.dcloud.sdk.base.entry.AdData;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import p024dc.squareup.okhttp3.Call;
import p024dc.squareup.okhttp3.Callback;
import p024dc.squareup.okhttp3.OkHttpClient;
import p024dc.squareup.okhttp3.Request;
import p024dc.squareup.okhttp3.Response;
import p024dc.squareup.okhttp3.ResponseBody;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes2.dex */
public class DownloadService extends JobIntentService {

    /* renamed from: a */
    private OkHttpClient f2759a = new OkHttpClient.Builder().build();

    /* renamed from: b */
    private List f2760b = new ArrayList();

    /* renamed from: c */
    private final Object f2761c = new Object();

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.service.DownloadService$a */
    class RunnableC1968a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f2762a;

        /* renamed from: b */
        final /* synthetic */ AdData f2763b;

        /* renamed from: c */
        final /* synthetic */ int f2764c;

        RunnableC1968a(Context context, AdData adData, int i) {
            this.f2762a = context;
            this.f2763b = adData;
            this.f2764c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1819g0.m2022a(this.f2762a, this.f2763b.m3154e(), this.f2763b.m3159j(), "", this.f2764c, this.f2763b.m3151c(), this.f2763b.m3148b(), this.f2763b.m3153d(), null);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.service.DownloadService$b */
    private class C1969b implements Callback {

        /* renamed from: a */
        private AdData f2765a;

        /* renamed from: b */
        private boolean f2766b = false;

        public C1969b(AdData adData) {
            this.f2765a = adData;
        }

        /* renamed from: a */
        public String m3180a() {
            AdData adData = this.f2765a;
            return adData != null ? adData.m3160k() : "";
        }

        /* renamed from: b */
        public Request m3181b() {
            return new Request.Builder().url(this.f2765a.m3161l()).build();
        }

        /* renamed from: c */
        public boolean m3182c() {
            return this.f2766b;
        }

        @Override // p024dc.squareup.okhttp3.Callback
        public void onFailure(Call call, IOException iOException) {
            this.f2766b = true;
            DownloadService.m3177a(DownloadService.this.getApplicationContext(), this.f2765a, 32);
        }

        @Override // p024dc.squareup.okhttp3.Callback
        public void onResponse(Call call, Response response) throws IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f2766b = true;
            String str = DownloadService.this.getApplication().getExternalCacheDir() + AbstractC1811f.f1896b + System.currentTimeMillis() + AbstractC1811f.f1895a;
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null) {
                AbstractC1864n1.m2507a(responseBodyBody.bytes(), 0, str);
                DownloadService.this.m3179a(str, this.f2765a);
            }
            DownloadService.m3177a(DownloadService.this.getApplicationContext(), this.f2765a, 30);
        }
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.sdk.base.service.DownloadService$c */
    private class C1970c extends BroadcastReceiver {

        /* renamed from: a */
        private AdData f2768a;

        /* renamed from: b */
        private Application f2769b;

        /* renamed from: c */
        private long f2770c = System.currentTimeMillis();

        public C1970c(AdData adData, Application application) {
            this.f2768a = adData;
            this.f2769b = application;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (TextUtils.equals(intent.getAction(), "android.intent.action.PACKAGE_ADDED")) {
                if (System.currentTimeMillis() - this.f2770c < 60000) {
                    DownloadService.m3177a(DownloadService.this.getApplicationContext(), this.f2768a, 31);
                }
                this.f2769b.unregisterReceiver(this);
            }
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(Intent intent) {
        synchronized (this.f2761c) {
            AdData adData = (AdData) intent.getParcelableExtra("data");
            for (C1969b c1969b : this.f2760b) {
                if (c1969b.m3180a().equals(adData.m3160k()) && !c1969b.m3182c()) {
                    return;
                }
            }
            C1969b c1969b2 = new C1969b(adData);
            this.f2760b.add(c1969b2);
            m3177a(getApplicationContext(), adData, 29);
            this.f2759a.newCall(c1969b2.m3181b()).enqueue(c1969b2);
            m3176a();
        }
    }

    /* renamed from: a */
    private void m3176a() {
        File[] fileArrListFiles;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
            File file = new File(getApplication().getExternalCacheDir() + AbstractC1811f.f1896b);
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.lastModified() < jCurrentTimeMillis) {
                    file2.delete();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3179a(String str, AdData adData) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        getApplication().registerReceiver(new C1970c(adData, getApplication()), intentFilter);
        try {
            Class.forName("io.dcloud.feature.pack.FileUtils").getDeclaredMethod("addFileToSystem", Context.class, String.class, String.class).invoke(null, getApplication(), getApplication().getPackageName() + ".dc.fileprovider", str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static void m3177a(Context context, AdData adData, int i) {
        C1933y4.m2993a().m2994a(new RunnableC1968a(context, adData, i));
    }
}
