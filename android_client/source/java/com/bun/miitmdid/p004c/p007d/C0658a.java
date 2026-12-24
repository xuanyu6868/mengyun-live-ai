package com.bun.miitmdid.p004c.p007d;

import android.content.Context;
import com.bun.supplier.InnerIdSupplier;
import com.bun.supplier.SupplierListener;

/* renamed from: com.bun.miitmdid.c.d.a */
/* loaded from: classes.dex */
public class C0658a implements InnerIdSupplier {

    /* renamed from: a */
    private Context f180a;

    /* renamed from: f */
    private SupplierListener f185f;

    /* renamed from: e */
    private boolean f184e = false;

    /* renamed from: b */
    private String f181b = "";

    /* renamed from: c */
    private String f182c = "";

    /* renamed from: d */
    private String f183d = "";

    /* renamed from: com.bun.miitmdid.c.d.a$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    public C0658a(Context context) {
        this.f180a = context;
    }

    /* renamed from: a */
    static native /* synthetic */ Context m479a(C0658a c0658a);

    /* renamed from: a */
    static native /* synthetic */ String m480a(C0658a c0658a, String str);

    /* renamed from: b */
    private native void m481b();

    /* renamed from: b */
    static native /* synthetic */ void m482b(C0658a c0658a);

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
