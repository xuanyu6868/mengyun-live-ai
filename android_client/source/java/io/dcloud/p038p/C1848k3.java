package io.dcloud.p038p;

import android.util.Log;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.AbsoluteConst;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.k3 */
/* loaded from: classes2.dex */
class C1848k3 {

    /* renamed from: a */
    C1931y2 f2134a;

    /* renamed from: b */
    Class f2135b;

    /* renamed from: c */
    Object f2136c;

    /* renamed from: d */
    String f2137d;

    public C1848k3(IWebview iWebview, C1931y2 c1931y2, Class cls, String str, JSONArray jSONArray) {
        this.f2136c = null;
        this.f2134a = c1931y2;
        this.f2135b = cls;
        this.f2137d = str;
        this.f2136c = m2335a(iWebview, c1931y2, cls, jSONArray);
    }

    /* renamed from: a */
    public static Object m2335a(IWebview iWebview, C1931y2 c1931y2, Class cls, JSONArray jSONArray) throws NoSuchMethodException, SecurityException, ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Constructor<?> constructor;
        if (jSONArray == null) {
            return cls.newInstance();
        }
        Object[] objArrM2346a = m2346a(iWebview, c1931y2, jSONArray);
        int i = 0;
        Class<?>[] clsArr = (Class[]) objArrM2346a[0];
        Object[] objArr = (Object[]) objArrM2346a[1];
        try {
            constructor = cls.getConstructor(clsArr);
        } catch (NoSuchMethodException unused) {
            Constructor<?>[] constructors = cls.getConstructors();
            while (true) {
                if (i >= constructors.length) {
                    constructor = null;
                    break;
                }
                Class<?>[] parameterTypes = constructors[i].getParameterTypes();
                if (parameterTypes.length == clsArr.length && m2344a(parameterTypes, clsArr, objArr)) {
                    constructor = constructors[i];
                    break;
                }
                i++;
            }
        }
        if (constructor != null) {
            return constructor.newInstance(objArr);
        }
        return null;
    }

    /* renamed from: b */
    public static void m2348b(IWebview iWebview, C1931y2 c1931y2, Class cls, Object obj, String str, JSONArray jSONArray) {
        Object[] objArrM2346a = m2346a(iWebview, c1931y2, jSONArray);
        try {
            Field field = cls.getField(str);
            if (field != null) {
                field.setAccessible(true);
                field.set(obj, ((Object[]) objArrM2346a[1])[0]);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    static boolean m2354c(Class cls, Class[] clsArr, int i) {
        boolean zM2353c = m2353c(cls, clsArr[i]);
        if (zM2353c) {
            clsArr[i] = cls;
        }
        return zM2353c;
    }

    /* renamed from: d */
    static boolean m2355d(Class cls) {
        return Character.TYPE.equals(cls) || Character.class.equals(cls);
    }

    /* renamed from: e */
    static boolean m2356e(Class cls) {
        return cls.equals(Byte.TYPE) || cls.equals(Byte.class) || cls.equals(Integer.TYPE) || cls.equals(Integer.class) || cls.equals(Short.TYPE) || cls.equals(Short.class) || cls.equals(Float.TYPE) || cls.equals(Float.class) || cls.equals(Long.TYPE) || cls.equals(Long.class) || cls.equals(Double.TYPE) || cls.equals(Double.class);
    }

    public boolean equals(Object obj) {
        return super.equals(obj) || this.f2136c.equals(obj);
    }

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.p.k3$a */
    static class a {

        /* renamed from: a */
        private int[] f2138a;

        a(int i) {
            this.f2138a = null;
            this.f2138a = new int[i];
        }

        /* renamed from: a */
        int[] m2361a(int i) {
            int[] iArr = this.f2138a;
            if (i > iArr.length) {
                return null;
            }
            return Arrays.copyOfRange(iArr, iArr.length - i, iArr.length);
        }

        /* renamed from: a */
        void m2360a(int i, int i2) {
            int[] iArr = this.f2138a;
            if (i > iArr.length) {
                return;
            }
            iArr[iArr.length - i] = i2;
        }
    }

    /* renamed from: c */
    static boolean m2353c(Class cls, Class cls2) {
        if (Number.class.isAssignableFrom(cls) && Number.class.isAssignableFrom(cls2)) {
            return true;
        }
        return m2356e(cls) && m2356e(cls2);
    }

    /* renamed from: c */
    static boolean m2352c(Class cls) {
        return Boolean.TYPE.equals(cls) || Boolean.class.equals(cls);
    }

    /* renamed from: b */
    private static Method m2347b(Class cls, String str, Class[] clsArr, Object[] objArr) throws SecurityException {
        int i;
        int length;
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            while (i < declaredMethods.length) {
                Method method = declaredMethods[i];
                i = (method.getName().equals(str) && (length = method.getParameterTypes().length) == clsArr.length && (length == 0 || m2344a(method.getParameterTypes(), clsArr, objArr))) ? 0 : i + 1;
                return method;
            }
            if (cls != Object.class) {
                return m2347b(cls.getSuperclass(), str, clsArr, objArr);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public C1848k3(C1931y2 c1931y2, Class cls, String str, Object obj) {
        this.f2134a = c1931y2;
        this.f2135b = cls;
        this.f2137d = str;
        this.f2136c = obj;
    }

    /* renamed from: a */
    public static Object m2336a(Class cls, Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field field = cls.getField(str);
            if (field == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    static Object[] m2351b(Class cls) throws ClassNotFoundException {
        Class<?> cls2;
        String name = cls.getName();
        Class<?> cls3 = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= name.length()) {
                break;
            }
            char cCharAt = name.charAt(i);
            if (cCharAt == '[') {
                i2++;
            } else if (cCharAt == 'B') {
                cls3 = Byte.TYPE;
            } else if (cCharAt == 'I') {
                cls3 = Integer.TYPE;
            } else if (cCharAt == 'F') {
                cls3 = Float.TYPE;
            } else if (cCharAt == 'D') {
                cls3 = Double.TYPE;
            } else if (cCharAt == 'Z') {
                cls3 = Boolean.TYPE;
            } else if (cCharAt == 'J') {
                cls3 = Long.TYPE;
            } else if (cCharAt == 'S') {
                cls3 = Short.TYPE;
            } else if (cCharAt == 'L') {
                try {
                    cls2 = Class.forName(name.substring(i + 1));
                    cls3 = cls2;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    cls2 = Class.forName(name);
                    cls3 = cls2;
                } catch (ClassNotFoundException e2) {
                    e2.printStackTrace();
                }
            }
            i++;
        }
        return new Object[]{Integer.valueOf(i2), cls3};
    }

    /* renamed from: a */
    String m2358a(IWebview iWebview, C1931y2 c1931y2) throws SecurityException {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (Field field : this.f2135b.getFields()) {
            AbstractC1854l3.m2401a(iWebview, c1931y2, this.f2136c, field, false, stringBuffer, stringBuffer2);
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    Object m2357a(IWebview iWebview, String str, JSONArray jSONArray) {
        return m2334a(iWebview, this.f2134a, this.f2135b, this.f2136c, str, jSONArray);
    }

    /* renamed from: a */
    public static final Object m2334a(IWebview iWebview, C1931y2 c1931y2, Class cls, Object obj, String str, JSONArray jSONArray) {
        Object[] objArrM2346a = m2346a(iWebview, c1931y2, jSONArray);
        Class[] clsArr = (Class[]) objArrM2346a[0];
        Object[] objArr = (Object[]) objArrM2346a[1];
        return m2339a(obj, m2340a(cls, str, clsArr, objArr), objArr, true);
    }

    /* renamed from: a */
    private static final Object m2339a(Object obj, Method method, Object[] objArr, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (method.getReturnType().equals(Void.class)) {
                method.invoke(obj, objArr);
                return null;
            }
            return method.invoke(obj, objArr);
        } catch (IllegalArgumentException e) {
            if (z) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes == null || objArr == null || parameterTypes.length != objArr.length) {
                    return null;
                }
                for (int i = 0; i < parameterTypes.length; i++) {
                    Object obj2 = objArr[i];
                    if (obj2 != null) {
                        Class<?> cls = obj2.getClass();
                        Class<?> cls2 = parameterTypes[i];
                        if (cls.isAssignableFrom(cls2)) {
                            continue;
                        } else if (m2356e(cls) && m2356e(cls2)) {
                            objArr[i] = m2337a(objArr[i], cls2);
                        } else {
                            throw e;
                        }
                    }
                }
                return m2339a(obj, method, objArr, false);
            }
            throw e;
        }
    }

    /* renamed from: a */
    static Method m2340a(Class cls, String str, Class[] clsArr, Object[] objArr) throws NoSuchMethodException, SecurityException {
        Method method;
        boolean zEquals = "getClass".equals(str);
        Class superclass = cls;
        while (true) {
            if (!zEquals && superclass == Object.class) {
                return m2347b(cls, str, clsArr, objArr);
            }
            try {
                method = cls.getMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (method != null) {
                method.setAccessible(true);
                return method;
            }
            continue;
            superclass = superclass.getSuperclass();
        }
    }

    /* renamed from: b */
    static boolean m2349b(Class cls, Class cls2) {
        return m2355d(cls) && m2355d(cls2);
    }

    /* renamed from: b */
    static boolean m2350b(Class cls, Class[] clsArr, int i) {
        boolean zM2349b = m2349b(cls, clsArr[i]);
        if (zM2349b) {
            clsArr[i] = cls;
        }
        return zM2349b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static boolean m2344a(Class[] clsArr, Class[] clsArr2, Object[] objArr) {
        boolean z = false;
        for (int i = 0; i < clsArr.length; i++) {
            Class cls = clsArr2[i];
            Class cls2 = clsArr[i];
            z = cls == null ? !(m2356e(cls2) || Boolean.TYPE.equals(cls2) || Boolean.class.equals(cls2) || Character.TYPE.equals(cls2) || Character.class.equals(cls2)) : cls2.isAssignableFrom(cls) || m2354c(cls2, clsArr2, i) || m2342a(cls2, clsArr2, i) || m2350b(cls2, clsArr2, i) || (cls2.isArray() && cls2.isArray() && m2343a(cls2, clsArr2, objArr, i));
            if (!z) {
                return z;
            }
        }
        return z;
    }

    /* renamed from: a */
    static boolean m2343a(Class cls, Class[] clsArr, Object[] objArr, int i) throws ClassNotFoundException, NumberFormatException {
        if (cls == clsArr[i]) {
            return true;
        }
        Object[] objArrM2351b = m2351b(cls);
        Object[] objArrM2351b2 = m2351b(clsArr[i]);
        int i2 = Integer.parseInt(String.valueOf(objArrM2351b[0]));
        Class<?> cls2 = (Class) objArrM2351b[1];
        int i3 = Integer.parseInt(String.valueOf(objArrM2351b2[0]));
        Class cls3 = (Class) objArrM2351b2[1];
        if (i2 == i3 && (m2341a((Class) cls2, cls3) || m2349b(cls2, cls3) || m2353c(cls2, cls3) || cls3.isAssignableFrom(cls2))) {
            try {
                Object objM2338a = m2338a(objArr[i], cls2, i2, new a(i2));
                if (objM2338a != null) {
                    clsArr[i] = cls;
                    objArr[i] = objM2338a;
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    static Object m2338a(Object obj, Class cls, int i, a aVar) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            Object objNewInstance = null;
            for (int i2 = 0; i2 < length; i2++) {
                try {
                    Object objM2338a = m2338a(Array.get(obj, i2), cls, i - 1, aVar);
                    if (objNewInstance == null) {
                        aVar.m2360a(i, length);
                        if (i == 1) {
                            objNewInstance = Array.newInstance((Class<?>) cls, length);
                        } else {
                            objNewInstance = Array.newInstance((Class<?>) cls, aVar.m2361a(i));
                        }
                    }
                    Array.set(objNewInstance, i2, objM2338a);
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.w("test", "i=" + i2 + ";mAw=" + i);
                }
            }
            return objNewInstance;
        }
        return m2337a(obj, cls);
    }

    /* renamed from: a */
    static boolean m2341a(Class cls, Class cls2) {
        return m2352c(cls) && m2352c(cls2);
    }

    /* renamed from: a */
    static boolean m2342a(Class cls, Class[] clsArr, int i) {
        boolean zM2341a = m2341a(cls, clsArr[i]);
        if (zM2341a) {
            clsArr[i] = cls;
        }
        return zM2341a;
    }

    /* renamed from: a */
    static Object m2337a(Object obj, Class cls) {
        if (cls == obj.getClass()) {
            return obj;
        }
        if (cls != Byte.TYPE && cls != Byte.class) {
            if (cls != Integer.TYPE && cls != Integer.class) {
                if (cls != Boolean.TYPE && cls != Boolean.class) {
                    if (cls != Short.TYPE && cls != Short.class) {
                        if (cls != Long.TYPE && cls != Long.class) {
                            if (cls != Double.TYPE && cls != Double.class) {
                                if (cls != Float.TYPE && cls != Float.class) {
                                    if (cls != Character.TYPE && cls != Character.class) {
                                        return cls.cast(obj);
                                    }
                                    return String.valueOf(obj);
                                }
                                return Float.valueOf(Float.parseFloat(String.valueOf(obj)));
                            }
                            return Double.valueOf(Double.parseDouble(String.valueOf(obj)));
                        }
                        return Long.valueOf(Long.parseLong(String.valueOf(obj)));
                    }
                    return Short.valueOf(Short.parseShort(String.valueOf(obj)));
                }
                return Boolean.valueOf(Boolean.parseBoolean(String.valueOf(obj)));
            }
            return Integer.valueOf(Integer.parseInt(String.valueOf(obj)));
        }
        return Byte.valueOf(Byte.parseByte(String.valueOf(obj)));
    }

    /* renamed from: a */
    static Class m2333a(Class cls) {
        if (cls == Integer.class) {
            return Integer.TYPE;
        }
        return cls == Boolean.class ? Boolean.TYPE : cls;
    }

    /* renamed from: a */
    static Object[] m2345a(IWebview iWebview, C1931y2 c1931y2, Object obj) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        Object[] objArr = new Object[2];
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            Object objNewInstance = null;
            for (int i = 0; i < length; i++) {
                Object[] objArrM2345a = m2345a(iWebview, c1931y2, jSONArray.opt(i));
                Class<?> cls = objArrM2345a[1].getClass();
                if (i == 0) {
                    objNewInstance = Array.newInstance((Class<?>) m2333a(objArrM2345a[1].getClass()), length);
                }
                if (cls == Boolean.class) {
                    Array.setBoolean(objNewInstance, i, ((Boolean) objArrM2345a[1]).booleanValue());
                } else if (cls == Byte.class) {
                    Array.setByte(objNewInstance, i, ((Byte) objArrM2345a[1]).byteValue());
                } else if (cls == Double.class) {
                    Array.setDouble(objNewInstance, i, ((Double) objArrM2345a[1]).doubleValue());
                } else if (cls == Float.class) {
                    Array.setFloat(objNewInstance, i, ((Float) objArrM2345a[1]).floatValue());
                } else if (cls == Integer.class) {
                    Array.setInt(objNewInstance, i, ((Integer) objArrM2345a[1]).intValue());
                } else if (cls == Long.class) {
                    Array.setLong(objNewInstance, i, ((Long) objArrM2345a[1]).longValue());
                } else {
                    Array.set(objNewInstance, i, objArrM2345a[1]);
                }
            }
            if (objNewInstance != null) {
                objArr[0] = objNewInstance.getClass();
                objArr[1] = objNewInstance;
                return objArr;
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            String strOptString = jSONObject.optString("type");
            Object objOpt = jSONObject.opt("value");
            if (strOptString.equals("object")) {
                C1848k3 c1848k3M2984a = c1931y2.m2984a(iWebview, String.valueOf(objOpt));
                objArr[0] = c1848k3M2984a.f2135b;
                objArr[1] = c1848k3M2984a.f2136c;
                return objArr;
            }
            if (strOptString.equals("string")) {
                objArr[0] = String.class;
                objArr[1] = objOpt;
                return objArr;
            }
            if (strOptString.equals("number")) {
                if (objOpt instanceof Integer) {
                    objArr[0] = Integer.TYPE;
                    objArr[1] = (Integer) objOpt;
                    return objArr;
                }
                if (objOpt instanceof Double) {
                    objArr[0] = Double.class;
                    objArr[1] = (Double) objOpt;
                    return objArr;
                }
                if (objOpt instanceof Float) {
                    objArr[0] = Float.class;
                    objArr[1] = (Float) objOpt;
                    return objArr;
                }
                if (objOpt instanceof Long) {
                    objArr[0] = Long.class;
                    objArr[1] = (Long) objOpt;
                    return objArr;
                }
            } else {
                if (strOptString.equals("boolean")) {
                    objArr[0] = Boolean.class;
                    objArr[1] = (Boolean) objOpt;
                    return objArr;
                }
                if ("JSBObject".equals(jSONObject.optString("__TYPE__"))) {
                    C1848k3 c1848k3M2984a2 = c1931y2.m2984a(iWebview, jSONObject.optString(AbsoluteConst.JSON_KEY_UUID));
                    objArr[0] = c1848k3M2984a2.f2135b;
                    objArr[1] = c1848k3M2984a2.f2136c;
                }
            }
        } else {
            objArr[0] = obj.getClass();
            objArr[1] = obj;
            return objArr;
        }
        return objArr;
    }

    /* renamed from: a */
    protected static Object[] m2346a(IWebview iWebview, C1931y2 c1931y2, JSONArray jSONArray) throws ArrayIndexOutOfBoundsException, IllegalArgumentException, NegativeArraySizeException {
        int length;
        Object[] objArr = new Object[2];
        if (jSONArray != null) {
            try {
                length = jSONArray.length();
            } catch (JSONException e) {
                e.printStackTrace();
                return objArr;
            }
        } else {
            length = 0;
        }
        Class[] clsArr = new Class[length];
        Object[] objArr2 = new Object[length];
        for (int i = 0; i < length; i++) {
            Object[] objArrM2345a = m2345a(iWebview, c1931y2, jSONArray.get(i));
            clsArr[i] = (Class) objArrM2345a[0];
            objArr2[i] = objArrM2345a[1];
        }
        objArr[0] = clsArr;
        objArr[1] = objArr2;
        return objArr;
    }

    /* renamed from: a */
    public void m2359a() {
        this.f2134a = null;
        this.f2135b = null;
        this.f2136c = null;
        this.f2137d = null;
    }
}
