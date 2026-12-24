package com.bun.miitmdid.p004c.p012i;

import android.content.Context;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;
import com.heytap.openid.sdk.OpenIDSDK;

/* renamed from: com.bun.miitmdid.c.i.a */
/* loaded from: classes.dex */
public class C0665a implements InnerIdSupplier {

    /* renamed from: a */
    private Context f201a;

    /* renamed from: com.bun.miitmdid.c.i.a$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SupplierListener f202a;

        a(SupplierListener supplierListener) {
            this.f202a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public C0665a(Context context) {
        OpenIDSDK.m667d(context);
        this.f201a = context;
    }

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native void mo474a(SupplierListener supplierListener);

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native boolean mo475a();

    @Override // com.bun.supplier.IdSupplier
    public native String getAAID();

    @Override // com.bun.supplier.IdSupplier
    public native String getOAID();

    @Override // com.bun.supplier.InnerIdSupplier
    public native String getUDID();

    @Override // com.bun.supplier.IdSupplier
    public native String getVAID();

    @Override // com.bun.supplier.IdSupplier
    public native boolean isSupported();

    @Override // com.bun.supplier.InnerIdSupplier
    public native void shutDown();
}
