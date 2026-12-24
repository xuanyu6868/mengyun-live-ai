package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONPOJOBuilder;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.taobao.weex.common.Constants;
import io.dcloud.common.DHInterface.IApp;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public class JavaBeanInfo {
    public final Method buildMethod;
    public final Class<?> builderClass;
    public final Class<?> clazz;
    public final Constructor<?> creatorConstructor;
    public Type[] creatorConstructorParameterTypes;
    public String[] creatorConstructorParameters;
    public final Constructor<?> defaultConstructor;
    public final int defaultConstructorParameterSize;
    public final Method factoryMethod;
    public final FieldInfo[] fields;
    public final JSONType jsonType;

    /* renamed from: kotlin, reason: collision with root package name */
    public boolean f3025kotlin;
    public Constructor<?> kotlinDefaultConstructor;
    public String[] orders;
    public final int parserFeatures;
    public final FieldInfo[] sortedFields;
    public final String typeKey;
    public final String typeName;

    public JavaBeanInfo(Class<?> cls, Class<?> cls2, Constructor<?> constructor, Constructor<?> constructor2, Method method, Method method2, JSONType jSONType, List<FieldInfo> list) {
        JSONField jSONField;
        this.clazz = cls;
        this.builderClass = cls2;
        this.defaultConstructor = constructor;
        this.creatorConstructor = constructor2;
        this.factoryMethod = method;
        this.parserFeatures = TypeUtils.getParserFeatures(cls);
        this.buildMethod = method2;
        this.jsonType = jSONType;
        if (jSONType != null) {
            String strTypeName = jSONType.typeName();
            String strTypeKey = jSONType.typeKey();
            this.typeKey = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.typeName = strTypeName;
            } else {
                this.typeName = cls.getName();
            }
            String[] strArrOrders = jSONType.orders();
            this.orders = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.typeName = cls.getName();
            this.typeKey = null;
            this.orders = null;
        }
        FieldInfo[] fieldInfoArr = new FieldInfo[list.size()];
        this.fields = fieldInfoArr;
        list.toArray(fieldInfoArr);
        FieldInfo[] fieldInfoArr2 = new FieldInfo[fieldInfoArr.length];
        int i = 0;
        if (this.orders != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (FieldInfo fieldInfo : fieldInfoArr) {
                linkedHashMap.put(fieldInfo.name, fieldInfo);
            }
            int i2 = 0;
            for (String str : this.orders) {
                FieldInfo fieldInfo2 = (FieldInfo) linkedHashMap.get(str);
                if (fieldInfo2 != null) {
                    fieldInfoArr2[i2] = fieldInfo2;
                    linkedHashMap.remove(str);
                    i2++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                fieldInfoArr2[i2] = (FieldInfo) it.next();
                i2++;
            }
        } else {
            System.arraycopy(fieldInfoArr, 0, fieldInfoArr2, 0, fieldInfoArr.length);
            Arrays.sort(fieldInfoArr2);
        }
        this.sortedFields = Arrays.equals(this.fields, fieldInfoArr2) ? this.fields : fieldInfoArr2;
        if (constructor != null) {
            this.defaultConstructorParameterSize = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.defaultConstructorParameterSize = method.getParameterTypes().length;
        } else {
            this.defaultConstructorParameterSize = 0;
        }
        if (constructor2 != null) {
            this.creatorConstructorParameterTypes = constructor2.getParameterTypes();
            boolean zIsKotlin = TypeUtils.isKotlin(cls);
            this.f3025kotlin = zIsKotlin;
            if (zIsKotlin) {
                this.creatorConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls);
                try {
                    this.kotlinDefaultConstructor = cls.getConstructor(null);
                } catch (Throwable unused) {
                }
                Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor2);
                for (int i3 = 0; i3 < this.creatorConstructorParameters.length && i3 < parameterAnnotations.length; i3++) {
                    Annotation[] annotationArr = parameterAnnotations[i3];
                    int length = annotationArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            jSONField = null;
                            break;
                        }
                        Annotation annotation = annotationArr[i4];
                        if (annotation instanceof JSONField) {
                            jSONField = (JSONField) annotation;
                            break;
                        }
                        i4++;
                    }
                    if (jSONField != null) {
                        String strName = jSONField.name();
                        if (strName.length() > 0) {
                            this.creatorConstructorParameters[i3] = strName;
                        }
                    }
                }
                return;
            }
            if (this.creatorConstructorParameterTypes.length == this.fields.length) {
                while (true) {
                    Type[] typeArr = this.creatorConstructorParameterTypes;
                    if (i >= typeArr.length) {
                        return;
                    }
                    if (typeArr[i] != this.fields[i].fieldClass) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            this.creatorConstructorParameters = ASMUtils.lookupParameterNames(constructor2);
        }
    }

    private static FieldInfo getField(List<FieldInfo> list, String str) {
        Field field;
        for (FieldInfo fieldInfo : list) {
            if (fieldInfo.name.equals(str) || ((field = fieldInfo.field) != null && fieldInfo.getAnnotation() != null && field.getName().equals(str))) {
                return fieldInfo;
            }
        }
        return null;
    }

    static boolean add(List<FieldInfo> list, FieldInfo fieldInfo) {
        for (int size = list.size() - 1; size >= 0; size--) {
            FieldInfo fieldInfo2 = list.get(size);
            if (fieldInfo2.name.equals(fieldInfo.name) && (!fieldInfo2.getOnly || fieldInfo.getOnly)) {
                if (fieldInfo2.fieldClass.isAssignableFrom(fieldInfo.fieldClass)) {
                    list.set(size, fieldInfo);
                    return true;
                }
                if (fieldInfo2.compareTo(fieldInfo) >= 0) {
                    return false;
                }
                list.set(size, fieldInfo);
                return true;
            }
        }
        list.add(fieldInfo);
        return true;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy) {
        return build(cls, type, propertyNamingStrategy, false, TypeUtils.compatibleWithJavaBean, false);
    }

    private static Map<TypeVariable, Type> buildGenericInfo(Class<?> cls) {
        Class<? super Object> superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class<? super Object> cls2 = superclass;
            Class<?> cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable<Class<?>>[] typeParameters = cls.getTypeParameters();
                for (int i = 0; i < actualTypeArguments.length; i++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i])) {
                        map.put(typeParameters[i], map.get(actualTypeArguments[i]));
                    } else {
                        map.put(typeParameters[i], actualTypeArguments[i]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2) {
        return build(cls, type, propertyNamingStrategy, z, z2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06ed A[PHI: r6 r7 r8
  0x06ed: PHI (r6v16 int) = (r6v15 int), (r6v21 int) binds: [B:338:0x06b3, B:343:0x06d8] A[DONT_GENERATE, DONT_INLINE]
  0x06ed: PHI (r7v7 int) = (r7v6 int), (r7v12 int) binds: [B:338:0x06b3, B:343:0x06d8] A[DONT_GENERATE, DONT_INLINE]
  0x06ed: PHI (r8v20 int) = (r8v19 int), (r8v25 int) binds: [B:338:0x06b3, B:343:0x06d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x09cf  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a0a  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x08e3 A[EDGE_INSN: B:509:0x08e3->B:423:0x08e3 BREAK  A[LOOP:4: B:302:0x05d8->B:422:0x08cd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JavaBeanInfo build(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, boolean z, boolean z2, boolean z3) {
        Constructor<?> defaultConstructor;
        Class<?> cls2;
        PropertyNamingStrategy propertyNamingStrategy2;
        Class<?> cls3;
        Constructor<?> constructor;
        Class<?> cls4;
        Field[] fieldArr;
        Method[] methodArr;
        char c;
        String str;
        ArrayList arrayList;
        Field field;
        Method[] methodArr2;
        int length;
        int i;
        String str2;
        int length2;
        int i2;
        JSONField jSONField;
        String propertyNameByMethodName;
        Field field2;
        int i3;
        Method[] methodArr3;
        String str3;
        Type type2;
        int i4;
        int i5;
        Method[] methodArr4;
        Field field3;
        Class<?> cls5;
        Class<?>[] clsArr;
        Method[] methodArr5;
        ArrayList arrayList2;
        Field[] fieldArr2;
        String propertyNameByMethodName2;
        Field field4;
        Method[] methodArr6;
        Field[] fieldArr3;
        JSONField jSONField2;
        String str4;
        PropertyNamingStrategy propertyNamingStrategy3;
        Field[] fieldArr4;
        String strSubstring;
        String strDecapitalize;
        String strSubstring2;
        Method method;
        String str5;
        JSONField jSONField3;
        Field[] fieldArr5;
        ArrayList arrayList3;
        int iOrdinal;
        int i6;
        int i7;
        Method[] methodArr7;
        int i8;
        int i9;
        Class<?> cls6;
        Method[] methodArr8;
        int i10;
        String str6;
        String str7;
        StringBuilder sb;
        StringBuilder sb2;
        String str8;
        char cCharAt;
        Constructor<?> creatorConstructor;
        Method factoryMethod;
        Method method2;
        String[] strArr;
        String[] strArrLookupParameterNames;
        String[] strArrLookupParameterNames2;
        Class<?>[] clsArr2;
        JSONField jSONField4;
        int iOrdinal2;
        int iM414of;
        int iM413of;
        Type type3;
        JSONField jSONField5;
        String strName;
        int i11;
        int iM414of2;
        int iM413of2;
        JSONField jSONField6;
        String strName2;
        Field field5;
        int iOrdinal3;
        int iM414of3;
        int iM413of3;
        Annotation[][] annotationArr;
        Constructor<?> creatorConstructor2;
        PropertyNamingStrategy propertyNamingStrategyNaming;
        Class<?> cls7 = cls;
        JSONType jSONType = (JSONType) TypeUtils.getAnnotation(cls7, JSONType.class);
        PropertyNamingStrategy propertyNamingStrategy4 = (jSONType == null || (propertyNamingStrategyNaming = jSONType.naming()) == null || propertyNamingStrategyNaming == PropertyNamingStrategy.CamelCase) ? propertyNamingStrategy : propertyNamingStrategyNaming;
        Class<?> builderClass = getBuilderClass(cls7, jSONType);
        Field[] declaredFields = cls7.getDeclaredFields();
        Method[] methods = cls7.getMethods();
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls7);
        boolean zIsKotlin = TypeUtils.isKotlin(cls7);
        Constructor<?>[] declaredConstructors = cls7.getDeclaredConstructors();
        if (zIsKotlin && declaredConstructors.length != 1) {
            defaultConstructor = null;
        } else if (builderClass == null) {
            defaultConstructor = getDefaultConstructor(cls7, declaredConstructors);
        } else {
            defaultConstructor = getDefaultConstructor(builderClass, builderClass.getDeclaredConstructors());
        }
        ArrayList arrayList4 = new ArrayList();
        if (z) {
            for (Class<?> superclass = cls7; superclass != null; superclass = superclass.getSuperclass()) {
                computeFields(cls7, type, propertyNamingStrategy4, arrayList4, superclass.getDeclaredFields());
            }
            if (defaultConstructor != null) {
                TypeUtils.setAccessible(defaultConstructor);
            }
            return new JavaBeanInfo(cls, builderClass, defaultConstructor, null, null, null, jSONType, arrayList4);
        }
        Constructor<?> constructor2 = defaultConstructor;
        Method method3 = null;
        Method method4 = null;
        boolean z4 = cls7.isInterface() || Modifier.isAbstract(cls7.getModifiers());
        if ((constructor2 == null && builderClass == null) || z4) {
            Type mixInAnnotations = JSON.getMixInAnnotations(cls7);
            if (!(mixInAnnotations instanceof Class) || (creatorConstructor2 = getCreatorConstructor(((Class) mixInAnnotations).getConstructors())) == null) {
                creatorConstructor = null;
                if (creatorConstructor == null) {
                    creatorConstructor = getCreatorConstructor(declaredConstructors);
                }
                constructor = creatorConstructor;
                if (constructor == null && !z4) {
                    TypeUtils.setAccessible(constructor);
                    Class<?>[] parameterTypes = constructor.getParameterTypes();
                    if (parameterTypes.length > 0) {
                        Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor);
                        int i12 = 0;
                        String[] strArrLookupParameterNames3 = null;
                        while (i12 < parameterTypes.length && i12 < parameterAnnotations.length) {
                            Annotation[] annotationArr2 = parameterAnnotations[i12];
                            int length3 = annotationArr2.length;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= length3) {
                                    jSONField6 = null;
                                    break;
                                }
                                Annotation annotation = annotationArr2[i13];
                                if (annotation instanceof JSONField) {
                                    jSONField6 = (JSONField) annotation;
                                    break;
                                }
                                i13++;
                            }
                            Class<?> cls8 = parameterTypes[i12];
                            Type type4 = constructor.getGenericParameterTypes()[i12];
                            if (jSONField6 != null) {
                                field5 = TypeUtils.getField(cls7, jSONField6.name(), declaredFields);
                                iOrdinal3 = jSONField6.ordinal();
                                iM414of3 = SerializerFeature.m414of(jSONField6.serialzeFeatures());
                                iM413of3 = Feature.m413of(jSONField6.parseFeatures());
                                strName2 = jSONField6.name();
                            } else {
                                strName2 = null;
                                field5 = null;
                                iOrdinal3 = 0;
                                iM414of3 = 0;
                                iM413of3 = 0;
                            }
                            if (strName2 == null || strName2.length() == 0) {
                                if (strArrLookupParameterNames3 == null) {
                                    strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                                }
                                strName2 = strArrLookupParameterNames3[i12];
                            }
                            if (field5 == null) {
                                if (strArrLookupParameterNames3 == null) {
                                    if (zIsKotlin) {
                                        strArrLookupParameterNames3 = TypeUtils.getKoltinConstructorParameters(cls7);
                                    } else {
                                        strArrLookupParameterNames3 = ASMUtils.lookupParameterNames(constructor);
                                    }
                                }
                                annotationArr = parameterAnnotations;
                                if (strArrLookupParameterNames3.length > i12) {
                                    field5 = TypeUtils.getField(cls7, strArrLookupParameterNames3[i12], declaredFields);
                                }
                            } else {
                                annotationArr = parameterAnnotations;
                            }
                            String[] strArr2 = strArrLookupParameterNames3;
                            Class<?> cls9 = cls7;
                            ArrayList arrayList5 = arrayList4;
                            cls7 = cls9;
                            add(arrayList5, new FieldInfo(strName2, cls9, cls8, type4, field5, iOrdinal3, iM414of3, iM413of3));
                            i12++;
                            arrayList4 = arrayList5;
                            parameterAnnotations = annotationArr;
                            propertyNamingStrategy4 = propertyNamingStrategy4;
                            strArrLookupParameterNames3 = strArr2;
                        }
                    }
                    propertyNamingStrategy2 = propertyNamingStrategy4;
                    cls2 = cls7;
                    arrayList4 = arrayList4;
                    cls3 = builderClass;
                } else {
                    propertyNamingStrategy2 = propertyNamingStrategy4;
                    char c2 = 1;
                    int i14 = 2;
                    factoryMethod = getFactoryMethod(cls7, methods, z3);
                    if (factoryMethod == null) {
                        TypeUtils.setAccessible(factoryMethod);
                        Class<?>[] parameterTypes2 = factoryMethod.getParameterTypes();
                        if (parameterTypes2.length > 0) {
                            Annotation[][] parameterAnnotations2 = TypeUtils.getParameterAnnotations(factoryMethod);
                            String[] strArrLookupParameterNames4 = null;
                            int i15 = 0;
                            while (i15 < parameterTypes2.length) {
                                Annotation[] annotationArr3 = parameterAnnotations2[i15];
                                int length4 = annotationArr3.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length4) {
                                        jSONField5 = null;
                                        break;
                                    }
                                    Annotation annotation2 = annotationArr3[i16];
                                    if (annotation2 instanceof JSONField) {
                                        jSONField5 = (JSONField) annotation2;
                                        break;
                                    }
                                    i16++;
                                }
                                if (jSONField5 == null && (!z3 || !TypeUtils.isJacksonCreator(factoryMethod))) {
                                    throw new JSONException("illegal json creator");
                                }
                                if (jSONField5 != null) {
                                    strName = jSONField5.name();
                                    int iOrdinal4 = jSONField5.ordinal();
                                    iM414of2 = SerializerFeature.m414of(jSONField5.serialzeFeatures());
                                    iM413of2 = Feature.m413of(jSONField5.parseFeatures());
                                    i11 = iOrdinal4;
                                } else {
                                    strName = null;
                                    i11 = 0;
                                    iM414of2 = 0;
                                    iM413of2 = 0;
                                }
                                if (strName == null || strName.length() == 0) {
                                    if (strArrLookupParameterNames4 == null) {
                                        strArrLookupParameterNames4 = ASMUtils.lookupParameterNames(factoryMethod);
                                    }
                                    strName = strArrLookupParameterNames4[i15];
                                }
                                String[] strArr3 = strArrLookupParameterNames4;
                                String str9 = strName;
                                add(arrayList4, new FieldInfo(str9, cls7, parameterTypes2[i15], factoryMethod.getGenericParameterTypes()[i15], TypeUtils.getField(cls7, str9, declaredFields), i11, iM414of2, iM413of2));
                                i15++;
                                cls7 = cls;
                                strArrLookupParameterNames4 = strArr3;
                                parameterTypes2 = parameterTypes2;
                            }
                            return new JavaBeanInfo(cls, builderClass, null, null, factoryMethod, null, jSONType, arrayList4);
                        }
                        method2 = factoryMethod;
                    } else {
                        method2 = factoryMethod;
                        if (!z4) {
                            String name = cls7.getName();
                            if (zIsKotlin && declaredConstructors.length > 0) {
                                String[] koltinConstructorParameters = TypeUtils.getKoltinConstructorParameters(cls7);
                                Constructor<?> kotlinConstructor = TypeUtils.getKotlinConstructor(declaredConstructors, koltinConstructorParameters);
                                TypeUtils.setAccessible(kotlinConstructor);
                                constructor = kotlinConstructor;
                                strArr = koltinConstructorParameters;
                            } else {
                                int length5 = declaredConstructors.length;
                                String[] strArr4 = null;
                                int i17 = 0;
                                while (i17 < length5) {
                                    Constructor<?> constructor3 = declaredConstructors[i17];
                                    Class<?>[] parameterTypes3 = constructor3.getParameterTypes();
                                    if (name.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                        if (parameterTypes3.length == i14 && parameterTypes3[0] == String.class && parameterTypes3[c2] == String.class) {
                                            constructor3.setAccessible(true);
                                            strArrLookupParameterNames2 = ASMUtils.lookupParameterNames(constructor3);
                                            strArr = strArrLookupParameterNames2;
                                            constructor = constructor3;
                                            break;
                                        }
                                        i17++;
                                        c2 = 1;
                                        i14 = 2;
                                    } else if (name.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                        if (parameterTypes3.length == 3 && parameterTypes3[0] == Object.class && parameterTypes3[1] == Object.class && parameterTypes3[2] == Collection.class) {
                                            constructor3.setAccessible(true);
                                            strArrLookupParameterNames2 = new String[]{"principal", "credentials", "authorities"};
                                            strArr = strArrLookupParameterNames2;
                                            constructor = constructor3;
                                            break;
                                        }
                                        i17++;
                                        c2 = 1;
                                        i14 = 2;
                                    } else {
                                        if (name.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                            if (parameterTypes3.length == 1 && parameterTypes3[0] == String.class) {
                                                strArrLookupParameterNames2 = new String[]{IApp.ConfigProperty.CONFIG_AUTHORITY};
                                                strArr = strArrLookupParameterNames2;
                                                constructor = constructor3;
                                                break;
                                            }
                                        } else if (((constructor3.getModifiers() & 1) != 0) && (strArrLookupParameterNames = ASMUtils.lookupParameterNames(constructor3)) != null && strArrLookupParameterNames.length != 0 && (constructor == null || strArr4 == null || strArrLookupParameterNames.length > strArr4.length)) {
                                            constructor = constructor3;
                                            strArr4 = strArrLookupParameterNames;
                                        }
                                        i17++;
                                        c2 = 1;
                                        i14 = 2;
                                    }
                                }
                                strArr = strArr4;
                            }
                            Class<?>[] parameterTypes4 = strArr != null ? constructor.getParameterTypes() : null;
                            if (strArr != null && parameterTypes4.length == strArr.length) {
                                Annotation[][] parameterAnnotations3 = TypeUtils.getParameterAnnotations(constructor);
                                int i18 = 0;
                                while (i18 < parameterTypes4.length) {
                                    Annotation[] annotationArr4 = parameterAnnotations3[i18];
                                    String str10 = strArr[i18];
                                    int length6 = annotationArr4.length;
                                    int i19 = 0;
                                    while (true) {
                                        if (i19 >= length6) {
                                            clsArr2 = parameterTypes4;
                                            jSONField4 = null;
                                            break;
                                        }
                                        Annotation annotation3 = annotationArr4[i19];
                                        clsArr2 = parameterTypes4;
                                        if (annotation3 instanceof JSONField) {
                                            jSONField4 = (JSONField) annotation3;
                                            break;
                                        }
                                        i19++;
                                        parameterTypes4 = clsArr2;
                                    }
                                    Class<?> cls10 = clsArr2[i18];
                                    Type type5 = constructor.getGenericParameterTypes()[i18];
                                    Field field6 = TypeUtils.getField(cls7, str10, declaredFields);
                                    if (field6 != null && jSONField4 == null) {
                                        jSONField4 = (JSONField) TypeUtils.getAnnotation(field6, JSONField.class);
                                    }
                                    if (jSONField4 == null) {
                                        if ("org.springframework.security.core.userdetails.User".equals(name) && Constants.Value.PASSWORD.equals(str10)) {
                                            type3 = type5;
                                            iM413of = Feature.InitStringFieldAsEmpty.mask;
                                            iOrdinal2 = 0;
                                        } else {
                                            type3 = type5;
                                            iOrdinal2 = 0;
                                            iM413of = 0;
                                        }
                                        iM414of = 0;
                                    } else {
                                        String strName3 = jSONField4.name();
                                        if (strName3.length() != 0) {
                                            str10 = strName3;
                                        }
                                        iOrdinal2 = jSONField4.ordinal();
                                        iM414of = SerializerFeature.m414of(jSONField4.serialzeFeatures());
                                        iM413of = Feature.m413of(jSONField4.parseFeatures());
                                        type3 = type5;
                                    }
                                    add(arrayList4, new FieldInfo(str10, cls, cls10, type3, field6, iOrdinal2, iM414of, iM413of));
                                    i18++;
                                    cls7 = cls;
                                    name = name;
                                    parameterTypes4 = clsArr2;
                                }
                                if (!zIsKotlin && !cls.getName().equals("javax.servlet.http.Cookie")) {
                                    return new JavaBeanInfo(cls, builderClass, null, constructor, null, null, jSONType, arrayList4);
                                }
                                cls2 = cls;
                                arrayList4 = arrayList4;
                                cls3 = builderClass;
                                constructor = constructor;
                            } else {
                                throw new JSONException("default constructor not found. " + cls7);
                            }
                        }
                        method3 = method2;
                    }
                    cls2 = cls7;
                    arrayList4 = arrayList4;
                    cls3 = builderClass;
                    method3 = method2;
                }
            } else {
                try {
                    creatorConstructor = cls7.getConstructor(creatorConstructor2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                }
                if (creatorConstructor == null) {
                }
                constructor = creatorConstructor;
                if (constructor == null) {
                    propertyNamingStrategy2 = propertyNamingStrategy4;
                    char c22 = 1;
                    int i142 = 2;
                    factoryMethod = getFactoryMethod(cls7, methods, z3);
                    if (factoryMethod == null) {
                    }
                    cls2 = cls7;
                    arrayList4 = arrayList4;
                    cls3 = builderClass;
                    method3 = method2;
                }
            }
        } else {
            cls2 = cls7;
            propertyNamingStrategy2 = propertyNamingStrategy4;
            cls3 = builderClass;
            constructor = null;
        }
        if (constructor2 != null) {
            TypeUtils.setAccessible(constructor2);
        }
        String str11 = "set";
        if (cls3 == null) {
            cls4 = cls3;
            fieldArr = declaredFields;
            methodArr = methods;
            c = 0;
            str = "set";
            arrayList = arrayList4;
        } else {
            JSONPOJOBuilder jSONPOJOBuilder = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls3, JSONPOJOBuilder.class);
            String strWithPrefix = jSONPOJOBuilder != null ? jSONPOJOBuilder.withPrefix() : null;
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            Method[] methods2 = cls3.getMethods();
            int length7 = methods2.length;
            int i20 = 0;
            while (i20 < length7) {
                String str12 = strWithPrefix;
                Method method5 = methods2[i20];
                if (!Modifier.isStatic(method5.getModifiers()) && method5.getReturnType().equals(cls3)) {
                    JSONField superMethodAnnotation = (JSONField) TypeUtils.getAnnotation(method5, JSONField.class);
                    if (superMethodAnnotation == null) {
                        superMethodAnnotation = TypeUtils.getSuperMethodAnnotation(cls2, method5);
                    }
                    if (superMethodAnnotation == null) {
                        str5 = str12;
                        jSONField3 = superMethodAnnotation;
                        fieldArr5 = declaredFields;
                        arrayList3 = arrayList4;
                        iOrdinal = 0;
                        i6 = 0;
                        i7 = 0;
                        methodArr7 = methods2;
                        i8 = length7;
                        i9 = i20;
                        cls6 = cls3;
                        methodArr8 = methods;
                        i10 = 0;
                        str6 = str11;
                    } else if (superMethodAnnotation.deserialize()) {
                        iOrdinal = superMethodAnnotation.ordinal();
                        int iM414of4 = SerializerFeature.m414of(superMethodAnnotation.serialzeFeatures());
                        int iM413of4 = Feature.m413of(superMethodAnnotation.parseFeatures());
                        if (superMethodAnnotation.name().length() != 0) {
                            str8 = str12;
                            methodArr7 = methods2;
                            cls6 = cls3;
                            fieldArr5 = declaredFields;
                            methodArr8 = methods;
                            str6 = str11;
                            i9 = i20;
                            arrayList3 = arrayList4;
                            i8 = length7;
                            add(arrayList3, new FieldInfo(superMethodAnnotation.name(), method5, null, cls, type, iOrdinal, iM414of4, iM413of4, superMethodAnnotation, null, null, mapBuildGenericInfo));
                        } else {
                            jSONField3 = superMethodAnnotation;
                            str5 = str12;
                            i6 = iM414of4;
                            fieldArr5 = declaredFields;
                            arrayList3 = arrayList4;
                            i7 = iM413of4;
                            methodArr7 = methods2;
                            i9 = i20;
                            cls6 = cls3;
                            methodArr8 = methods;
                            i10 = 0;
                            str6 = str11;
                            i8 = length7;
                        }
                    } else {
                        methodArr7 = methods2;
                        i8 = length7;
                        i9 = i20;
                        str8 = str12;
                        cls6 = cls3;
                        fieldArr5 = declaredFields;
                        methodArr8 = methods;
                        str6 = str11;
                        arrayList3 = arrayList4;
                    }
                    String name2 = method5.getName();
                    if (name2.startsWith(str6) && name2.length() > 3) {
                        sb2 = new StringBuilder(name2.substring(3));
                    } else if (str5.length() == 0) {
                        sb2 = new StringBuilder(name2);
                    } else {
                        str7 = str5;
                        if (name2.startsWith(str7) && name2.length() > str7.length()) {
                            sb = new StringBuilder(name2.substring(str7.length()));
                            cCharAt = sb.charAt(i10);
                            if (str7.length() != 0 || Character.isUpperCase(cCharAt)) {
                                sb.setCharAt(i10, Character.toLowerCase(cCharAt));
                                str8 = str7;
                                add(arrayList3, new FieldInfo(sb.toString(), method5, null, cls, type, iOrdinal, i6, i7, jSONField3, null, null, mapBuildGenericInfo));
                            }
                        }
                        str8 = str7;
                    }
                    sb = sb2;
                    str7 = str5;
                    cCharAt = sb.charAt(i10);
                    if (str7.length() != 0) {
                    }
                    sb.setCharAt(i10, Character.toLowerCase(cCharAt));
                    str8 = str7;
                    add(arrayList3, new FieldInfo(sb.toString(), method5, null, cls, type, iOrdinal, i6, i7, jSONField3, null, null, mapBuildGenericInfo));
                }
                i20 = i9 + 1;
                cls2 = cls;
                cls3 = cls6;
                arrayList4 = arrayList3;
                str11 = str6;
                length7 = i8;
                strWithPrefix = str8;
                methods2 = methodArr7;
                declaredFields = fieldArr5;
                methods = methodArr8;
            }
            Class<?> cls11 = cls3;
            fieldArr = declaredFields;
            methodArr = methods;
            c = 0;
            str = str11;
            arrayList = arrayList4;
            if (cls11 != null) {
                cls4 = cls11;
                JSONPOJOBuilder jSONPOJOBuilder2 = (JSONPOJOBuilder) TypeUtils.getAnnotation(cls4, JSONPOJOBuilder.class);
                String strBuildMethod = jSONPOJOBuilder2 != null ? jSONPOJOBuilder2.buildMethod() : null;
                if (strBuildMethod == null || strBuildMethod.length() == 0) {
                    strBuildMethod = "build";
                }
                field = null;
                try {
                    method = cls4.getMethod(strBuildMethod, null);
                } catch (NoSuchMethodException | SecurityException unused2) {
                    method = null;
                }
                if (method == null) {
                    try {
                        method = cls4.getMethod("create", null);
                    } catch (NoSuchMethodException | SecurityException unused3) {
                    }
                }
                if (method == null) {
                    throw new JSONException("buildMethod not found.");
                }
                TypeUtils.setAccessible(method);
                method4 = method;
                methodArr2 = methodArr;
                length = methodArr2.length;
                i = 0;
                while (true) {
                    str2 = "get";
                    if (i < length) {
                        break;
                    }
                    Method[] methodArr9 = methodArr2;
                    Method method6 = methodArr9[i];
                    String name3 = method6.getName();
                    if (Modifier.isStatic(method6.getModifiers())) {
                        field3 = field;
                        cls5 = cls4;
                        i4 = length;
                        i5 = i;
                        methodArr6 = methodArr9;
                        str4 = str;
                        propertyNamingStrategy3 = propertyNamingStrategy2;
                        fieldArr3 = fieldArr;
                    } else {
                        Class<?> returnType = method6.getReturnType();
                        if ((returnType.equals(Void.TYPE) || returnType.equals(method6.getDeclaringClass())) && method6.getDeclaringClass() != Object.class) {
                            Class<?>[] parameterTypes5 = method6.getParameterTypes();
                            if (parameterTypes5.length != 0 && parameterTypes5.length <= 2) {
                                JSONField superMethodAnnotation2 = (JSONField) TypeUtils.getAnnotation(method6, JSONField.class);
                                int iM413of5 = 0;
                                if (superMethodAnnotation2 != null && parameterTypes5.length == 2 && parameterTypes5[c] == String.class && parameterTypes5[1] == Object.class) {
                                    i5 = i;
                                    i4 = length;
                                    methodArr4 = methodArr9;
                                    field3 = null;
                                    cls5 = cls4;
                                    add(arrayList, new FieldInfo("", method6, null, cls, type, 0, 0, 0, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                } else {
                                    i4 = length;
                                    i5 = i;
                                    methodArr4 = methodArr9;
                                    int iOrdinal5 = 0;
                                    int iM414of5 = 0;
                                    field3 = null;
                                    cls5 = cls4;
                                    if (parameterTypes5.length == 1) {
                                        if (superMethodAnnotation2 == null) {
                                            superMethodAnnotation2 = TypeUtils.getSuperMethodAnnotation(cls, method6);
                                        }
                                        if (superMethodAnnotation2 != null || name3.length() >= 4) {
                                            if (superMethodAnnotation2 != null) {
                                                if (superMethodAnnotation2.deserialize()) {
                                                    iOrdinal5 = superMethodAnnotation2.ordinal();
                                                    iM414of5 = SerializerFeature.m414of(superMethodAnnotation2.serialzeFeatures());
                                                    iM413of5 = Feature.m413of(superMethodAnnotation2.parseFeatures());
                                                    if (superMethodAnnotation2.name().length() != 0) {
                                                        add(arrayList, new FieldInfo(superMethodAnnotation2.name(), method6, null, cls, type, iOrdinal5, iM414of5, iM413of5, superMethodAnnotation2, null, null, mapBuildGenericInfo));
                                                    }
                                                }
                                            } else {
                                                JSONField jSONField7 = superMethodAnnotation2;
                                                if ((jSONField7 != null || name3.startsWith(str)) && cls5 == null) {
                                                    char cCharAt2 = name3.charAt(3);
                                                    if (zIsKotlin) {
                                                        arrayList2 = new ArrayList();
                                                        clsArr = parameterTypes5;
                                                        methodArr5 = methodArr4;
                                                        for (int i21 = 0; i21 < methodArr5.length; i21++) {
                                                            if (methodArr5[i21].getName().startsWith("get")) {
                                                                arrayList2.add(methodArr5[i21].getName());
                                                            }
                                                        }
                                                    } else {
                                                        clsArr = parameterTypes5;
                                                        methodArr5 = methodArr4;
                                                        arrayList2 = null;
                                                    }
                                                    if (Character.isUpperCase(cCharAt2) || cCharAt2 > 512) {
                                                        fieldArr2 = fieldArr;
                                                        if (zIsKotlin) {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName("g" + name3.substring(1));
                                                        } else if (TypeUtils.compatibleWithJavaBean) {
                                                            propertyNameByMethodName2 = TypeUtils.decapitalize(name3.substring(3));
                                                        } else {
                                                            propertyNameByMethodName2 = TypeUtils.getPropertyNameByMethodName(name3);
                                                        }
                                                    } else {
                                                        if (cCharAt2 != '_') {
                                                            fieldArr4 = fieldArr;
                                                            if (cCharAt2 == 'f') {
                                                                strDecapitalize = name3.substring(3);
                                                            } else if (name3.length() >= 5 && Character.isUpperCase(name3.charAt(4))) {
                                                                strDecapitalize = TypeUtils.decapitalize(name3.substring(3));
                                                            } else {
                                                                strSubstring = name3.substring(3);
                                                                field4 = TypeUtils.getField(cls, strSubstring, fieldArr4);
                                                                if (field4 == null) {
                                                                    methodArr6 = methodArr5;
                                                                    str4 = str;
                                                                    propertyNamingStrategy3 = propertyNamingStrategy2;
                                                                    fieldArr3 = fieldArr4;
                                                                }
                                                            }
                                                            propertyNameByMethodName2 = strDecapitalize;
                                                            fieldArr2 = fieldArr4;
                                                        } else if (zIsKotlin) {
                                                            strSubstring = arrayList2.contains("g" + name3.substring(1)) ? name3.substring(3) : "is" + name3.substring(3);
                                                            fieldArr4 = fieldArr;
                                                            field4 = TypeUtils.getField(cls, strSubstring, fieldArr4);
                                                        } else {
                                                            fieldArr4 = fieldArr;
                                                            strSubstring = name3.substring(4);
                                                            field4 = TypeUtils.getField(cls, strSubstring, fieldArr4);
                                                            if (field4 == null && (field4 = TypeUtils.getField(cls, (strSubstring2 = name3.substring(3)), fieldArr4)) != null) {
                                                                strSubstring = strSubstring2;
                                                            }
                                                        }
                                                        propertyNameByMethodName2 = strSubstring;
                                                        fieldArr2 = fieldArr4;
                                                        if (field4 == null) {
                                                            field4 = TypeUtils.getField(cls, propertyNameByMethodName2, fieldArr2);
                                                        }
                                                        if (field4 != null && clsArr[0] == Boolean.TYPE) {
                                                            field4 = TypeUtils.getField(cls, "is" + Character.toUpperCase(propertyNameByMethodName2.charAt(0)) + propertyNameByMethodName2.substring(1), fieldArr2);
                                                        }
                                                        if (field4 == null) {
                                                            JSONField jSONField8 = (JSONField) TypeUtils.getAnnotation(field4, JSONField.class);
                                                            if (jSONField8 != null) {
                                                                if (jSONField8.deserialize()) {
                                                                    iOrdinal5 = jSONField8.ordinal();
                                                                    iM414of5 = SerializerFeature.m414of(jSONField8.serialzeFeatures());
                                                                    iM413of5 = Feature.m413of(jSONField8.parseFeatures());
                                                                    if (jSONField8.name().length() != 0) {
                                                                        methodArr6 = methodArr5;
                                                                        fieldArr3 = fieldArr2;
                                                                        add(arrayList, new FieldInfo(jSONField8.name(), method6, field4, cls, type, iOrdinal5, iM414of5, iM413of5, jSONField7, jSONField8, null, mapBuildGenericInfo));
                                                                        str4 = str;
                                                                        propertyNamingStrategy3 = propertyNamingStrategy2;
                                                                    }
                                                                } else {
                                                                    methodArr6 = methodArr5;
                                                                    str4 = str;
                                                                    propertyNamingStrategy3 = propertyNamingStrategy2;
                                                                    fieldArr3 = fieldArr2;
                                                                }
                                                            }
                                                            jSONField2 = jSONField8;
                                                            methodArr6 = methodArr5;
                                                            fieldArr3 = fieldArr2;
                                                        } else {
                                                            methodArr6 = methodArr5;
                                                            fieldArr3 = fieldArr2;
                                                            jSONField2 = null;
                                                        }
                                                        if (propertyNamingStrategy2 != null) {
                                                            propertyNameByMethodName2 = propertyNamingStrategy2.translate(propertyNameByMethodName2);
                                                        }
                                                        str4 = str;
                                                        propertyNamingStrategy3 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iM414of5, iM413of5, jSONField7, jSONField2, null, mapBuildGenericInfo));
                                                    }
                                                    field4 = null;
                                                    if (field4 == null) {
                                                    }
                                                    if (field4 != null) {
                                                        if (field4 == null) {
                                                        }
                                                        if (propertyNamingStrategy2 != null) {
                                                        }
                                                        str4 = str;
                                                        propertyNamingStrategy3 = propertyNamingStrategy2;
                                                        add(arrayList, new FieldInfo(propertyNameByMethodName2, method6, field4, cls, type, iOrdinal5, iM414of5, iM413of5, jSONField7, jSONField2, null, mapBuildGenericInfo));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                str4 = str;
                                propertyNamingStrategy3 = propertyNamingStrategy2;
                                methodArr6 = methodArr4;
                                fieldArr3 = fieldArr;
                            }
                        }
                    }
                    methodArr2 = methodArr6;
                    i = i5 + 1;
                    fieldArr = fieldArr3;
                    propertyNamingStrategy2 = propertyNamingStrategy3;
                    cls4 = cls5;
                    length = i4;
                    field = field3;
                    c = 0;
                    str = str4;
                }
                Type type6 = type;
                Field field7 = field;
                Class<?> cls12 = cls4;
                PropertyNamingStrategy propertyNamingStrategy5 = propertyNamingStrategy2;
                Field[] fieldArr6 = fieldArr;
                computeFields(cls, type6, propertyNamingStrategy5, arrayList, cls.getFields());
                Method[] methods3 = cls.getMethods();
                length2 = methods3.length;
                i2 = 0;
                while (i2 < length2) {
                    int i22 = i2;
                    Method method7 = methods3[i22];
                    String name4 = method7.getName();
                    if (name4.length() >= 4 && !Modifier.isStatic(method7.getModifiers()) && cls12 == null && name4.startsWith(str2) && Character.isUpperCase(name4.charAt(3)) && method7.getParameterTypes().length == 0 && ((Collection.class.isAssignableFrom(method7.getReturnType()) || Map.class.isAssignableFrom(method7.getReturnType()) || AtomicBoolean.class == method7.getReturnType() || AtomicInteger.class == method7.getReturnType() || AtomicLong.class == method7.getReturnType()) && ((jSONField = (JSONField) TypeUtils.getAnnotation(method7, JSONField.class)) == null || !jSONField.deserialize()))) {
                        if (jSONField != null && jSONField.name().length() > 0) {
                            propertyNameByMethodName = jSONField.name();
                        } else {
                            propertyNameByMethodName = TypeUtils.getPropertyNameByMethodName(name4);
                            field2 = TypeUtils.getField(cls, propertyNameByMethodName, fieldArr6);
                            if (field2 != null) {
                                JSONField jSONField9 = (JSONField) TypeUtils.getAnnotation(field2, JSONField.class);
                                if (jSONField9 == null || jSONField9.deserialize()) {
                                    if (!Collection.class.isAssignableFrom(method7.getReturnType()) && !Map.class.isAssignableFrom(method7.getReturnType())) {
                                    }
                                    if (propertyNamingStrategy5 != null) {
                                        propertyNameByMethodName = propertyNamingStrategy5.translate(propertyNameByMethodName);
                                    }
                                    if (getField(arrayList, propertyNameByMethodName) == null) {
                                        i3 = length2;
                                        methodArr3 = methods3;
                                        str3 = str2;
                                        type2 = type;
                                        add(arrayList, new FieldInfo(propertyNameByMethodName, method7, field2, cls, type2, 0, 0, 0, jSONField, null, null, mapBuildGenericInfo));
                                    }
                                }
                                methodArr3 = methods3;
                                i3 = length2;
                                str3 = str2;
                                type2 = type6;
                            }
                        }
                        field2 = field7;
                        if (propertyNamingStrategy5 != null) {
                        }
                        if (getField(arrayList, propertyNameByMethodName) == null) {
                            methodArr3 = methods3;
                            i3 = length2;
                            str3 = str2;
                            type2 = type6;
                        }
                    }
                    i2 = i22 + 1;
                    type6 = type2;
                    length2 = i3;
                    methods3 = methodArr3;
                    str2 = str3;
                }
                Type type7 = type6;
                if (arrayList.size() == 0) {
                    if (TypeUtils.isXmlField(cls) ? true : z) {
                        for (Class<?> superclass2 = cls; superclass2 != null; superclass2 = superclass2.getSuperclass()) {
                            computeFields(cls, type7, propertyNamingStrategy5, arrayList, fieldArr6);
                        }
                    }
                }
                return new JavaBeanInfo(cls, cls12, constructor2, constructor, method3, method4, jSONType, arrayList);
            }
            cls4 = cls11;
        }
        field = null;
        methodArr2 = methodArr;
        length = methodArr2.length;
        i = 0;
        while (true) {
            str2 = "get";
            if (i < length) {
            }
            methodArr2 = methodArr6;
            i = i5 + 1;
            fieldArr = fieldArr3;
            propertyNamingStrategy2 = propertyNamingStrategy3;
            cls4 = cls5;
            length = i4;
            field = field3;
            c = 0;
            str = str4;
        }
        Type type62 = type;
        Field field72 = field;
        Class<?> cls122 = cls4;
        PropertyNamingStrategy propertyNamingStrategy52 = propertyNamingStrategy2;
        Field[] fieldArr62 = fieldArr;
        computeFields(cls, type62, propertyNamingStrategy52, arrayList, cls.getFields());
        Method[] methods32 = cls.getMethods();
        length2 = methods32.length;
        i2 = 0;
        while (i2 < length2) {
        }
        Type type72 = type62;
        if (arrayList.size() == 0) {
        }
        return new JavaBeanInfo(cls, cls122, constructor2, constructor, method3, method4, jSONType, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018 A[EDGE_INSN: B:44:0x0018->B:6:0x0018 BREAK  A[LOOP:1: B:20:0x0052->B:45:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void computeFields(Class<?> cls, Type type, PropertyNamingStrategy propertyNamingStrategy, List<FieldInfo> list, Field[] fieldArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Map<TypeVariable, Type> mapBuildGenericInfo = buildGenericInfo(cls);
        int length = fieldArr.length;
        int i5 = 0;
        while (i5 < length) {
            Field field = fieldArr[i5];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) == 0) {
                if ((modifiers & 16) != 0) {
                    Class<?> type2 = field.getType();
                    if (Map.class.isAssignableFrom(type2) || Collection.class.isAssignableFrom(type2) || AtomicLong.class.equals(type2) || AtomicInteger.class.equals(type2) || AtomicBoolean.class.equals(type2)) {
                        Iterator<FieldInfo> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().name.equals(field.getName())) {
                                    break;
                                }
                            } else {
                                String name = field.getName();
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField == null) {
                                    i = 0;
                                    i2 = 0;
                                    i3 = 0;
                                } else if (jSONField.deserialize()) {
                                    int iOrdinal = jSONField.ordinal();
                                    int iM414of = SerializerFeature.m414of(jSONField.serialzeFeatures());
                                    int iM413of = Feature.m413of(jSONField.parseFeatures());
                                    if (jSONField.name().length() != 0) {
                                        name = jSONField.name();
                                    }
                                    i = iOrdinal;
                                    i2 = iM414of;
                                    i3 = iM413of;
                                }
                                if (propertyNamingStrategy != null) {
                                    name = propertyNamingStrategy.translate(name);
                                }
                                i4 = i5;
                                add(list, new FieldInfo(name, null, field, cls, type, i, i2, i3, null, jSONField, null, mapBuildGenericInfo));
                            }
                        }
                        i4 = i5;
                    } else {
                        i4 = i5;
                    }
                }
            }
            i5 = i4 + 1;
        }
    }

    static Constructor<?> getDefaultConstructor(Class<?> cls, Constructor<?>[] constructorArr) {
        Constructor<?> constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        int length = constructorArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor<?> constructor2 = constructorArr[i];
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor == null && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            for (Constructor<?> constructor3 : constructorArr) {
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    return constructor3;
                }
            }
        }
        return constructor;
    }

    public static Constructor<?> getCreatorConstructor(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((JSONCreator) constructor2.getAnnotation(JSONCreator.class)) != null) {
                if (constructor != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] parameterAnnotations = TypeUtils.getParameterAnnotations(constructor3);
            if (parameterAnnotations.length != 0) {
                int length = parameterAnnotations.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        for (Annotation annotation : parameterAnnotations[i]) {
                            if (annotation instanceof JSONField) {
                                break;
                            }
                        }
                    } else {
                        if (constructor != null) {
                            throw new JSONException("multi-JSONCreator");
                        }
                        constructor = constructor3;
                    }
                    i++;
                }
            }
        }
        return constructor;
    }

    private static Method getFactoryMethod(Class<?> cls, Method[] methodArr, boolean z) {
        Method method = null;
        for (Method method2 : methodArr) {
            if (Modifier.isStatic(method2.getModifiers()) && cls.isAssignableFrom(method2.getReturnType()) && ((JSONCreator) TypeUtils.getAnnotation(method2, JSONCreator.class)) != null) {
                if (method != null) {
                    throw new JSONException("multi-JSONCreator");
                }
                method = method2;
            }
        }
        if (method == null && z) {
            for (Method method3 : methodArr) {
                if (TypeUtils.isJacksonCreator(method3)) {
                    return method3;
                }
            }
        }
        return method;
    }

    public static Class<?> getBuilderClass(JSONType jSONType) {
        return getBuilderClass(null, jSONType);
    }

    public static Class<?> getBuilderClass(Class<?> cls, JSONType jSONType) {
        Class<?> clsBuilder;
        if (cls != null && cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return TypeUtils.loadClass("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (jSONType == null || (clsBuilder = jSONType.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }
}
