package com.bun.miitmdid.p004c.p013j;

import android.content.Context;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.c.j.a */
/* loaded from: classes.dex */
public class C0666a implements InnerIdSupplier {

    /* renamed from: a */
    private String f204a = "";

    /* renamed from: b */
    private Context f205b;

    /* renamed from: com.bun.miitmdid.c.j.a$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ SupplierListener f206a;

        a(SupplierListener supplierListener) {
            this.f206a = supplierListener;
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public C0666a(Context context) {
        this.f205b = context;
    }

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native void mo474a(SupplierListener supplierListener);

    /* renamed from: a */
    public native void m500a(String str);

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
