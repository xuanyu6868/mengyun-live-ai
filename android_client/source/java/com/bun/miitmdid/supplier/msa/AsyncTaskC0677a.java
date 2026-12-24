package com.bun.miitmdid.supplier.msa;

import android.os.AsyncTask;
import com.bun.lib.InterfaceC0645c;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;

/* renamed from: com.bun.miitmdid.supplier.msa.a */
/* loaded from: classes.dex */
public class AsyncTaskC0677a extends AsyncTask<Void, Void, Boolean> {

    /* renamed from: a */
    public InterfaceC0645c f236a;

    /* renamed from: b */
    public InterfaceC0659a f237b;

    public AsyncTaskC0677a(InterfaceC0645c interfaceC0645c, InterfaceC0659a interfaceC0659a) {
        this.f236a = interfaceC0645c;
        this.f237b = interfaceC0659a;
    }

    /* renamed from: a */
    protected native Boolean m530a(Void... voidArr);

    /* renamed from: a */
    protected native void m531a(Boolean bool);

    @Override // android.os.AsyncTask
    protected native /* bridge */ /* synthetic */ Boolean doInBackground(Void[] voidArr);

    @Override // android.os.AsyncTask
    protected native /* bridge */ /* synthetic */ void onPostExecute(Boolean bool);
}
