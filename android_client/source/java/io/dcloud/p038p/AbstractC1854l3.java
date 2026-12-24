package io.dcloud.p038p;

import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;
import io.dcloud.common.util.StringUtil;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.l3 */
/* loaded from: classes2.dex */
public abstract class AbstractC1854l3 {

    /* renamed from: a */
    static HashMap f2171a = new HashMap(2);

    /* renamed from: b */
    static HashMap f2172b = new HashMap(2);

    /* renamed from: c */
    private static String f2173c = "cache/invCache/";

    /* renamed from: d */
    private static String f2174d = "cache/invCache_temp/";

    /* renamed from: a */
    public static Class m2396a(String str) {
        Class<?> cls = (Class) f2171a.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            cls = Class.forName(str);
            f2171a.put(str, cls);
            return cls;
        } catch (ClassNotFoundException unused) {
            return cls;
        }
    }

    /* renamed from: b */
    public static String m2407b(String str) {
        return m2408c(m2396a(str));
    }

    /* renamed from: c */
    public static String m2408c(Class cls) {
        String str = (String) f2172b.get(cls);
        if (str != null) {
            return str.toString();
        }
        StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        stringBuffer.append(JSUtil.QUOTE).append(cls.getName()).append("\",");
        for (Class superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            stringBuffer.append(JSUtil.QUOTE).append(superclass.getName()).append("\",");
            if (superclass == Object.class) {
                break;
            }
        }
        m2403a(stringBuffer);
        stringBuffer.append(Operators.ARRAY_END_STR);
        String string = stringBuffer.toString();
        f2172b.put(cls, string);
        return Deprecated_JSUtil.wrapJsVar(string, false);
    }

    /* renamed from: b */
    public static String m2406b(Class cls) {
        return cls.getName();
    }

    /* renamed from: a */
    public static void m2404a(StringBuffer stringBuffer, ArrayList arrayList, StringBuffer stringBuffer2, ArrayList arrayList2, Class cls) throws SecurityException {
        for (Method method : cls.getMethods()) {
            String name = method.getName();
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers)) {
                if (Modifier.isStatic(modifiers) && !arrayList2.contains(name) && !name.contains(Operators.SUB) && !"toString".equals(name) && !"valueOf".equals(name) && !"propertyIsEnumerable".equals(name) && !"hasOwnProperty".equals(name) && !"isPrototypeOf".equals(name) && !"constructor".equals(name) && !"toLocaleString".equals(name)) {
                    arrayList2.add(name);
                    stringBuffer2.append(JSUtil.QUOTE + name + JSUtil.QUOTE);
                    stringBuffer2.append(",");
                }
                if (!arrayList.contains(name) && !name.contains(Operators.SUB)) {
                    arrayList.add(name);
                    stringBuffer.append(JSUtil.QUOTE + name + JSUtil.QUOTE);
                    stringBuffer.append(",");
                }
            }
        }
    }

    /* renamed from: a */
    public static void m2401a(IWebview iWebview, C1931y2 c1931y2, Object obj, Field field, boolean z, StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        String name = field.getName();
        int modifiers = field.getModifiers();
        if (!(z && Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) && (z || Modifier.isStatic(modifiers) || !Modifier.isPublic(modifiers))) {
            return;
        }
        try {
            m2399a(iWebview, c1931y2, field.getType(), field.get(obj), name, z, stringBuffer, stringBuffer2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    static void m2399a(IWebview iWebview, C1931y2 c1931y2, Class cls, Object obj, String str, boolean z, StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        if (z) {
            stringBuffer.append(JSUtil.QUOTE + str + JSUtil.QUOTE);
            m2400a(iWebview, c1931y2, obj, cls, stringBuffer2);
            stringBuffer.append(",");
            stringBuffer2.append(",");
            return;
        }
        stringBuffer.append("self.").append(str).append("=");
        m2400a(iWebview, c1931y2, obj, cls, stringBuffer2);
        stringBuffer.append(stringBuffer2.toString()).append(";");
        stringBuffer2.delete(0, stringBuffer2.length());
    }

    /* renamed from: a */
    public static void m2400a(IWebview iWebview, C1931y2 c1931y2, Object obj, Class cls, StringBuffer stringBuffer) {
        if (obj == null) {
            stringBuffer.append("null");
            return;
        }
        if (m2405a(cls)) {
            stringBuffer.append(String.valueOf(obj));
            return;
        }
        if (!cls.equals(String.class) && !cls.equals(Character.class)) {
            int iM2395a = m2395a(obj);
            if (iM2395a > -1) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(Operators.ARRAY_START_STR);
                for (int i = 0; i < iM2395a; i++) {
                    Object objM2397a = m2397a(Array.get(obj, i), obj.getClass());
                    m2400a(iWebview, c1931y2, objM2397a, objM2397a.getClass(), stringBuffer2);
                    stringBuffer2.append(",");
                }
                m2403a(stringBuffer2);
                stringBuffer2.append(Operators.ARRAY_END_STR);
                stringBuffer.append(stringBuffer2);
                return;
            }
            stringBuffer.append(JSUtil.QUOTE + JSUtil.toJsResponseText(C1931y2.m2982b(iWebview, obj)) + JSUtil.QUOTE);
            return;
        }
        stringBuffer.append(JSUtil.QUOTE + JSUtil.toJsResponseText(JSUtil.QUOTE + String.valueOf(obj) + JSUtil.QUOTE) + JSUtil.QUOTE);
    }

    /* renamed from: a */
    public static int m2395a(Object obj) {
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj instanceof boolean[]) {
            return ((boolean[]) obj).length;
        }
        if (obj instanceof byte[]) {
            return ((byte[]) obj).length;
        }
        if (obj instanceof char[]) {
            return ((char[]) obj).length;
        }
        if (obj instanceof short[]) {
            return ((short[]) obj).length;
        }
        if (obj instanceof int[]) {
            return ((int[]) obj).length;
        }
        if (obj instanceof long[]) {
            return ((long[]) obj).length;
        }
        if (obj instanceof float[]) {
            return ((float[]) obj).length;
        }
        if (obj instanceof double[]) {
            return ((double[]) obj).length;
        }
        return -1;
    }

    /* renamed from: a */
    public static String m2398a(IWebview iWebview, C1931y2 c1931y2, String str) throws SecurityException {
        StringBuffer stringBuffer;
        Class clsM2396a = m2396a(str);
        System.currentTimeMillis();
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        StringBuffer stringBuffer4 = new StringBuffer();
        StringBuffer stringBuffer5 = new StringBuffer();
        if (clsM2396a != null) {
            try {
                m2404a(stringBuffer2, new ArrayList(), stringBuffer3, new ArrayList(), clsM2396a);
                m2403a(stringBuffer2);
                m2403a(stringBuffer3);
                for (Field field : clsM2396a.getFields()) {
                    m2401a(iWebview, c1931y2, null, field, true, stringBuffer4, stringBuffer5);
                }
                stringBuffer = stringBuffer5;
                try {
                    m2399a(iWebview, c1931y2, Class.class, clsM2396a, "class", true, stringBuffer4, stringBuffer);
                } catch (Exception e) {
                    e = e;
                    stringBuffer4 = stringBuffer4;
                }
            } catch (Exception e2) {
                e = e2;
                stringBuffer = stringBuffer5;
            }
            try {
                m2402a(clsM2396a, str, stringBuffer4, stringBuffer);
                m2403a(stringBuffer4);
                m2403a(stringBuffer);
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
                return StringUtil.format("{InstanceMethod:[%s],ClassMethod:[%s],ClassConstKeys:[%s],ClassConstValues:[%s]}", stringBuffer2.toString(), stringBuffer3.toString(), stringBuffer4.toString(), stringBuffer.toString());
            }
        } else {
            stringBuffer = stringBuffer5;
        }
        return StringUtil.format("{InstanceMethod:[%s],ClassMethod:[%s],ClassConstKeys:[%s],ClassConstValues:[%s]}", stringBuffer2.toString(), stringBuffer3.toString(), stringBuffer4.toString(), stringBuffer.toString());
    }

    /* renamed from: a */
    private static void m2402a(Class cls, String str, StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        Class<?>[] classes = cls.getClasses();
        if (classes != null) {
            for (Class<?> cls2 : classes) {
                String simpleName = cls2.getSimpleName();
                String name = cls2.getName();
                stringBuffer.append(JSUtil.QUOTE + simpleName + JSUtil.QUOTE);
                stringBuffer2.append(JSUtil.QUOTE + JSUtil.toJsResponseText(StringUtil.format("plus.android.importClass('%s')", name)) + JSUtil.QUOTE);
                stringBuffer.append(",");
                stringBuffer2.append(",");
            }
        }
    }

    /* renamed from: a */
    public static void m2403a(StringBuffer stringBuffer) {
        if (stringBuffer.length() <= 0 || stringBuffer.charAt(stringBuffer.length() - 1) != ',') {
            return;
        }
        stringBuffer.delete(stringBuffer.length() - 1, stringBuffer.length());
    }

    /* renamed from: a */
    public static boolean m2405a(Class cls) {
        return cls == Boolean.class || cls == Boolean.TYPE || cls == Double.class || cls == Double.TYPE || cls == Integer.class || cls == Integer.TYPE || cls == Float.class || cls == Float.TYPE || cls == Long.class || cls == Long.TYPE || cls == Byte.class || cls == Byte.TYPE;
    }

    /* renamed from: a */
    public static Object m2397a(Object obj, Class cls) {
        if (obj != null) {
            return obj;
        }
        String string = cls.toString();
        if (!string.contains("java.lang.Byte") && !string.contains("java.lang.Long") && !string.contains("java.lang.Float") && !string.contains("java.lang.Integer") && !string.contains("java.lang.Double")) {
            if (string.contains("java.lang.Boolean")) {
                return Boolean.FALSE;
            }
            return null;
        }
        return 0;
    }
}
