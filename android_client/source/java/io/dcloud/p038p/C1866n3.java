package io.dcloud.p038p;

import android.content.Context;
import android.text.TextUtils;
import com.bun.miitmdid.core.ErrorCode;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.n3 */
/* loaded from: classes2.dex */
public class C1866n3 {

    /* renamed from: b */
    private static C1866n3 f2203b;

    /* renamed from: a */
    private String f2204a = "";

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.n3$a */
    private class a implements InvocationHandler {

        /* renamed from: a */
        Context f2205a;

        public a(Context context) {
            this.f2205a = context;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getName().equalsIgnoreCase("OnSupport") && objArr != null && objArr.length > 0) {
                ((Boolean) objArr[0]).getClass();
                Object obj2 = objArr.length > 1 ? objArr[1] : null;
                if (obj2 != null) {
                    Object objM2510a = C1866n3.m2510a(obj2, "getOAID", null, new Object[0]);
                    Object objM2510a2 = C1866n3.m2510a(obj2, "getVAID", null, new Object[0]);
                    Object objM2510a3 = C1866n3.m2510a(obj2, "getAAID", null, new Object[0]);
                    (objM2510a == null ? "" : objM2510a).toString();
                    if (objM2510a2 == null) {
                        objM2510a2 = "";
                    }
                    objM2510a2.toString();
                    if (objM2510a3 == null) {
                        objM2510a3 = "";
                    }
                    objM2510a3.toString();
                    C1866n3.this.f2204a = String.valueOf(objM2510a);
                    Context context = this.f2205a;
                    if (context != null) {
                        AbstractC1816f4.m2001a(context, "dcloud-ads", "oaid", String.valueOf(objM2510a));
                    }
                }
            }
            return null;
        }
    }

    private C1866n3() {
    }

    /* renamed from: b */
    private boolean m2512b(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iM2508a = m2508a(context);
        return (iM2508a == 1008612 || iM2508a == 1008613 || iM2508a == 1008611 || iM2508a != 1008614) ? false : true;
    }

    /* renamed from: c */
    public String m2513c(Context context) {
        if (TextUtils.isEmpty(this.f2204a)) {
            if (!m2512b(context)) {
                return "";
            }
            if (context != null) {
                this.f2204a = AbstractC1816f4.m2000a(context, "dcloud-ads", "oaid");
            }
        }
        return this.f2204a;
    }

    /* renamed from: a */
    public static C1866n3 m2509a() {
        if (f2203b == null) {
            synchronized (C1866n3.class) {
                if (f2203b == null) {
                    f2203b = new C1866n3();
                }
            }
        }
        return f2203b;
    }

    /* renamed from: a */
    private int m2508a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        try {
            Class<?> cls2 = Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
            try {
                cls = Class.forName("com.bun.supplier.IIdentifierListener");
            } catch (Exception unused) {
                cls = Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
            }
            Object objNewProxyInstance = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{cls}, new a(context));
            Method declaredMethod = cls2.getDeclaredMethod("InitSdk", Context.class, Boolean.TYPE, cls);
            Object objInvoke = null;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                objInvoke = declaredMethod.invoke(null, context, Boolean.TRUE, objNewProxyInstance);
            }
            if (objInvoke instanceof Integer) {
                return ((Integer) objInvoke).intValue();
            }
        } catch (Exception unused2) {
        }
        return ErrorCode.INIT_HELPER_CALL_ERROR;
    }

    /* renamed from: a */
    public static Object m2510a(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            Method method = obj.getClass().getMethod(str, clsArr);
            method.setAccessible(true);
            if (objArr.length == 0) {
                objArr = null;
            }
            return method.invoke(obj, objArr);
        } catch (Throwable unused) {
            return null;
        }
    }
}
