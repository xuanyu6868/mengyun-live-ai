package com.bun.miitmdid.supplier.msa;

import android.content.Context;
import android.text.TextUtils;
import com.bun.lib.sysParamters;
import com.bun.miitmdid.p004c.p008e.InterfaceC0659a;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.supplier.msa.b */
/* loaded from: classes.dex */
public class C0678b implements InnerIdSupplier, InterfaceC0659a {

    /* renamed from: a */
    public SupplierListener f238a;

    /* renamed from: b */
    private MsaClient f239b;

    public C0678b(Context context) {
        if (MsaClient.CheckService(context)) {
            String strM437g = sysParamters.m437g();
            if (!TextUtils.isEmpty(strM437g)) {
                MsaClient.StartMsaKlService(context, strM437g);
            }
            this.f239b = new MsaClient(context, this);
        }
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
