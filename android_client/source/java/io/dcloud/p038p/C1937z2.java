package io.dcloud.p038p;

import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.StringUtil;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import org.json.JSONArray;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.z2 */
/* loaded from: classes2.dex */
public class C1937z2 implements InvocationHandler {

    /* renamed from: a */
    String f2582a = null;

    /* renamed from: b */
    Object f2583b = null;

    /* renamed from: c */
    Class f2584c;

    /* renamed from: d */
    IWebview f2585d;

    /* renamed from: e */
    String f2586e;

    /* renamed from: f */
    ArrayList f2587f;

    public C1937z2(IWebview iWebview, String str, JSONArray jSONArray, String str2) {
        this.f2584c = null;
        this.f2587f = null;
        try {
            this.f2585d = iWebview;
            this.f2586e = str2;
            this.f2587f = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f2587f.add(JSONUtil.getString(jSONArray, i));
            }
            this.f2584c = Class.forName(str);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public Object m3011a(JSONArray jSONArray) throws IllegalArgumentException {
        Object objNewProxyInstance = Proxy.newProxyInstance(this.f2584c.getClassLoader(), new Class[]{this.f2584c}, this);
        this.f2583b = objNewProxyInstance;
        return objNewProxyInstance;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        String name = method.getName();
        if (this.f2587f.contains(name)) {
            if (objArr != null) {
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        stringBuffer.append(Constants.Name.UNDEFINED);
                    } else {
                        stringBuffer.append(C1931y2.m2982b(this.f2585d, obj2));
                    }
                    if (i != length - 1) {
                        stringBuffer.append(",");
                    }
                }
            }
            stringBuffer.append(Operators.ARRAY_END_STR);
            Deprecated_JSUtil.execCallback(this.f2585d, this.f2586e, StringUtil.format("{method:'%s',arguments:%s}", method.getName(), stringBuffer.toString()), JSUtil.f931OK, true, true);
            return null;
        }
        if ("hashCode".equals(name)) {
            return Integer.valueOf(hashCode());
        }
        if ("equals".equals(name)) {
            return Boolean.valueOf(equals(objArr));
        }
        if ("getClass".equals(name)) {
            return this.f2584c;
        }
        if ("finalize".equals(name)) {
            finalize();
        } else if ("notify".equals(name)) {
            notify();
        } else if ("notifyAll".equals(name)) {
            notifyAll();
        } else {
            if ("toString".equals(name)) {
                return this.f2582a + this.f2584c.toString();
            }
            if (!"wait".equals(name)) {
                try {
                    return method.invoke(this.f2583b, objArr);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else if (objArr.length == 0) {
                wait();
            } else if (objArr.length == 1) {
                wait(Long.parseLong(String.valueOf(objArr[0])));
            } else if (objArr.length == 2) {
                wait(Long.parseLong(String.valueOf(objArr[0])), Integer.parseInt(String.valueOf(objArr[0])));
            }
        }
        return null;
    }
}
