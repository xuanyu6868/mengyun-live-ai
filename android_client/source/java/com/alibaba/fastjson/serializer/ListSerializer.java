package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.weex.p022el.parse.Operators;
import java.lang.reflect.Type;
import java.util.List;

/* loaded from: classes.dex */
public final class ListSerializer implements ObjectSerializer {
    public static final ListSerializer instance = new ListSerializer();

    /* JADX WARN: Removed duplicated region for block: B:98:0x0188 A[Catch: all -> 0x019b, TRY_LEAVE, TryCatch #5 {all -> 0x019b, blocks: (B:95:0x017f, B:98:0x0188), top: B:127:0x017f }] */
    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        SerialContext serialContext;
        SerialContext serialContext2;
        Type type2;
        JSONSerializer jSONSerializer2;
        Type type3;
        Type type4;
        SerialContext serialContext3;
        Object obj3;
        JSONSerializer jSONSerializer3 = jSONSerializer;
        int i2 = i;
        boolean z = jSONSerializer3.out.isEnabled(SerializerFeature.WriteClassName) || SerializerFeature.isEnabled(i2, SerializerFeature.WriteClassName);
        SerializeWriter serializeWriter = jSONSerializer3.out;
        Type collectionItemType = z ? TypeUtils.getCollectionItemType(type) : null;
        if (obj == null) {
            serializeWriter.writeNull(SerializerFeature.WriteNullListAsEmpty);
            return;
        }
        List list = (List) obj;
        if (list.size() == 0) {
            serializeWriter.append((CharSequence) "[]");
            return;
        }
        SerialContext serialContext4 = jSONSerializer3.context;
        Object obj4 = obj2;
        jSONSerializer3.setContext(serialContext4, obj, obj4, 0);
        try {
            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                try {
                    serializeWriter.append(Operators.ARRAY_START);
                    jSONSerializer3.incrementIndent();
                    int i3 = 0;
                    for (Object obj5 : list) {
                        if (i3 != 0) {
                            serializeWriter.append(Operators.ARRAY_SEPRATOR);
                        }
                        jSONSerializer3.println();
                        if (obj5 != null) {
                            if (jSONSerializer3.containsReference(obj5)) {
                                jSONSerializer3.writeReference(obj5);
                                serialContext2 = serialContext4;
                                type2 = collectionItemType;
                            } else {
                                ObjectSerializer objectWriter = jSONSerializer3.getObjectWriter(obj5.getClass());
                                serialContext2 = serialContext4;
                                try {
                                    jSONSerializer3.context = new SerialContext(serialContext4, obj, obj4, 0, 0);
                                    Type type5 = collectionItemType;
                                    objectWriter.write(jSONSerializer3, obj5, Integer.valueOf(i3), type5, i2);
                                    type2 = type5;
                                } catch (Throwable th) {
                                    th = th;
                                    serialContext = serialContext2;
                                    jSONSerializer3.context = serialContext;
                                    throw th;
                                }
                            }
                        } else {
                            serialContext2 = serialContext4;
                            type2 = collectionItemType;
                            jSONSerializer3.out.writeNull();
                        }
                        i3++;
                        obj4 = obj2;
                        i2 = i;
                        collectionItemType = type2;
                        serialContext4 = serialContext2;
                    }
                    serialContext2 = serialContext4;
                    jSONSerializer3.decrementIdent();
                    jSONSerializer3.println();
                    serializeWriter.append(Operators.ARRAY_END);
                    jSONSerializer3.context = serialContext2;
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    serialContext2 = serialContext4;
                }
            } else {
                serialContext = serialContext4;
                Type type6 = collectionItemType;
                try {
                    serializeWriter.append(Operators.ARRAY_START);
                    int size = list.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj6 = list.get(i4);
                        if (i4 != 0) {
                            serializeWriter.append(Operators.ARRAY_SEPRATOR);
                        }
                        if (obj6 == null) {
                            serializeWriter.append((CharSequence) "null");
                        } else {
                            Class<?> cls = obj6.getClass();
                            if (cls == Integer.class) {
                                serializeWriter.writeInt(((Integer) obj6).intValue());
                            } else if (cls == Long.class) {
                                long jLongValue = ((Long) obj6).longValue();
                                if (z) {
                                    serializeWriter.writeLong(jLongValue);
                                    serializeWriter.write(76);
                                } else {
                                    serializeWriter.writeLong(jLongValue);
                                }
                            } else {
                                if ((SerializerFeature.DisableCircularReferenceDetect.mask & i) != 0) {
                                    try {
                                        Type type7 = type6;
                                        jSONSerializer3.getObjectWriter(obj6.getClass()).write(jSONSerializer3, obj6, Integer.valueOf(i4), type7, i);
                                        jSONSerializer2 = jSONSerializer3;
                                        type3 = type7;
                                        jSONSerializer3 = jSONSerializer2;
                                        type4 = type3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } else {
                                    jSONSerializer2 = jSONSerializer3;
                                    type3 = type6;
                                    try {
                                        if (serializeWriter.disableCircularReferenceDetect) {
                                            serialContext3 = serialContext;
                                            obj3 = obj6;
                                        } else {
                                            try {
                                                serialContext3 = serialContext;
                                                obj3 = obj6;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                jSONSerializer3 = jSONSerializer2;
                                                jSONSerializer3.context = serialContext;
                                                throw th;
                                            }
                                            try {
                                                jSONSerializer2.context = new SerialContext(serialContext3, obj, obj2, 0, 0);
                                            } catch (Throwable th5) {
                                                th = th5;
                                                serialContext = serialContext3;
                                                jSONSerializer3 = jSONSerializer2;
                                                jSONSerializer3.context = serialContext;
                                                throw th;
                                            }
                                        }
                                        if (jSONSerializer2.containsReference(obj3)) {
                                            jSONSerializer2.writeReference(obj3);
                                            serialContext = serialContext3;
                                            jSONSerializer3 = jSONSerializer2;
                                            type4 = type3;
                                        } else {
                                            ObjectSerializer objectWriter2 = jSONSerializer2.getObjectWriter(obj3.getClass());
                                            if ((SerializerFeature.WriteClassName.mask & i) != 0) {
                                                try {
                                                    if (objectWriter2 instanceof JavaBeanSerializer) {
                                                        Object obj7 = obj3;
                                                        type4 = type3;
                                                        serialContext = serialContext3;
                                                        try {
                                                            ((JavaBeanSerializer) objectWriter2).writeNoneASM(jSONSerializer2, obj7, Integer.valueOf(i4), type4, i);
                                                            jSONSerializer3 = jSONSerializer;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            jSONSerializer3 = jSONSerializer;
                                                            jSONSerializer3.context = serialContext;
                                                            throw th;
                                                        }
                                                    } else {
                                                        Object obj8 = obj3;
                                                        type4 = type3;
                                                        serialContext = serialContext3;
                                                        jSONSerializer3 = jSONSerializer;
                                                        objectWriter2.write(jSONSerializer3, obj8, Integer.valueOf(i4), type4, i);
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    serialContext = serialContext3;
                                                }
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                    }
                                }
                                i4++;
                                type6 = type4;
                            }
                        }
                        type4 = type6;
                        i4++;
                        type6 = type4;
                    }
                    serializeWriter.append(Operators.ARRAY_END);
                    jSONSerializer3.context = serialContext;
                    return;
                } catch (Throwable th9) {
                    th = th9;
                }
            }
        } catch (Throwable th10) {
            th = th10;
            serialContext = serialContext4;
        }
        jSONSerializer3.context = serialContext;
        throw th;
    }
}
