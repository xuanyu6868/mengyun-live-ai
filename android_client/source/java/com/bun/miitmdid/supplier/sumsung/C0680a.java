package com.bun.miitmdid.supplier.sumsung;

import android.content.Context;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.supplier.sumsung.a */
/* loaded from: classes.dex */
public class C0680a implements InnerIdSupplier, InterfaceC0659a {

    /* renamed from: a */
    public SupplierListener f241a;

    /* renamed from: b */
    private SumsungCore f242b;

    public C0680a(Context context, SupplierListener supplierListener) {
        this.f241a = supplierListener;
        this.f242b = new SumsungCore(context, this);
    }

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native void mo474a(SupplierListener supplierListener);

    @Override // com.bun.miitmdid.p004c.p008e.InterfaceC0659a
    /* renamed from: a */
    public native void mo483a(boolean z);

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native boolean mo475a();

    @Override // com.bun.miitmdid.p004c.p008e.InterfaceC0659a
    /* renamed from: b */
    public native void mo484b();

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
