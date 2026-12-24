package com.bun.miitmdid.p004c.p011h;

import android.content.Context;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.c.h.b */
/* loaded from: classes.dex */
public class C0664b implements InnerIdSupplier {

    /* renamed from: a */
    private Context f198a;

    /* renamed from: com.bun.miitmdid.c.h.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SupplierListener f199a;

        a(SupplierListener supplierListener) {
            this.f199a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public C0664b(Context context) {
        this.f198a = context;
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
