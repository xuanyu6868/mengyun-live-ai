package com.bun.supplier;

/* renamed from: com.bun.supplier.a */
/* loaded from: classes.dex */
public class C0681a implements InnerIdSupplier {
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
