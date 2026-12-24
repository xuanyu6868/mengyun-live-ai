package com.bun.miitmdid.p004c.p005b;

import android.content.Context;
import android.os.IBinder;
import com.asus.msa.SupplementaryDID.IDidAidlInterface;
import com.asus.msa.sdid.IDIDBinderStatusListener;
import com.asus.msa.sdid.SupplementaryDIDManager;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.c.b.a */
/* loaded from: classes.dex */
public class C0656a implements InnerIdSupplier, IDIDBinderStatusListener {

    /* renamed from: a */
    private SupplierListener f172a;

    /* renamed from: f */
    private SupplementaryDIDManager f177f;

    /* renamed from: b */
    private String f173b = "";

    /* renamed from: c */
    private String f174c = "";

    /* renamed from: d */
    private String f175d = "";

    /* renamed from: e */
    private String f176e = "";

    /* renamed from: g */
    private boolean f178g = false;

    /* renamed from: h */
    private boolean f179h = false;

    public C0656a(Context context, SupplierListener supplierListener) {
        this.f172a = supplierListener;
        this.f177f = new SupplementaryDIDManager(context);
    }

    @Override // com.asus.msa.sdid.IDIDBinderStatusListener
    /* renamed from: a */
    public native void mo417a(IDidAidlInterface iDidAidlInterface);

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native void mo474a(SupplierListener supplierListener);

    @Override // com.bun.supplier.InnerIdSupplier
    /* renamed from: a */
    public native boolean mo475a();

    @Override // android.os.IInterface
    public native IBinder asBinder();

    @Override // com.asus.msa.sdid.IDIDBinderStatusListener
    /* renamed from: b */
    public native void mo418b();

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
