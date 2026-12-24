package io.dcloud.p038p;

import android.content.Context;
import com.bun.miitmdid.core.ErrorCode;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.adapter.util.PlatformUtil;
import io.dcloud.common.util.PdrUtil;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.g3 */
/* loaded from: classes2.dex */
public class C1822g3 {

    /* renamed from: a */
    private b f1946a;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g3$b */
    public interface b {
        /* renamed from: a */
        void mo882a(String str, boolean z);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.g3$c */
    private class c implements InvocationHandler {
        private c() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (method.getName().equalsIgnoreCase("OnSupport") && objArr != null && objArr.length > 0) {
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                Object obj2 = objArr.length > 1 ? objArr[1] : null;
                StringBuilder sb = new StringBuilder();
                if (obj2 == null) {
                    sb.append(Operators.f340OR);
                } else {
                    Object objInvokeMethod = PlatformUtil.invokeMethod(obj2, "getOAID", null, new Object[0]);
                    Object objInvokeMethod2 = PlatformUtil.invokeMethod(obj2, "getVAID", null, new Object[0]);
                    Object objInvokeMethod3 = PlatformUtil.invokeMethod(obj2, "getAAID", null, new Object[0]);
                    if (objInvokeMethod == null) {
                        objInvokeMethod = "";
                    }
                    sb.append(objInvokeMethod);
                    sb.append("|");
                    if (objInvokeMethod2 == null) {
                        objInvokeMethod2 = "";
                    }
                    sb.append(objInvokeMethod2);
                    sb.append("|");
                    if (objInvokeMethod3 == null) {
                        objInvokeMethod3 = "";
                    }
                    sb.append(objInvokeMethod3);
                }
                if (C1822g3.this.f1946a != null) {
                    C1822g3.this.f1946a.mo882a(sb.toString(), zBooleanValue);
                }
            }
            return null;
        }
    }

    public C1822g3(b bVar) {
        this.f1946a = bVar;
    }

    /* renamed from: b */
    public boolean m2028b(Context context) {
        int iM2026a;
        return (PdrUtil.checkIntl() || (iM2026a = m2026a(context)) == 1008612 || iM2026a == 1008613 || iM2026a == 1008611 || iM2026a != 1008614) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private int m2026a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        try {
            try {
                Class<?> cls2 = Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
                try {
                    cls = Class.forName("com.bun.supplier.IIdentifierListener");
                } catch (Exception unused) {
                    cls = Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
                }
                Object objInvoke = null;
                Object objNewProxyInstance = Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{cls}, new c());
                Method declaredMethod = cls2.getDeclaredMethod("InitSdk", Context.class, Boolean.TYPE, cls);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    objInvoke = declaredMethod.invoke(null, context, Boolean.TRUE, objNewProxyInstance);
                }
                return objInvoke instanceof Integer ? ((Integer) objInvoke).intValue() : ErrorCode.INIT_HELPER_CALL_ERROR;
            } catch (Throwable unused2) {
                return ErrorCode.INIT_ERROR_DEVICE_NOSUPPORT;
            }
        } catch (Exception unused3) {
            return ErrorCode.INIT_HELPER_CALL_ERROR;
        }
    }
}
