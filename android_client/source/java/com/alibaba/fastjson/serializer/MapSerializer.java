package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.m414of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014e A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[PHI: r0
  0x0021: PHI (r0v51 java.util.Map<java.lang.String, java.lang.Object>) = 
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r0v1 java.util.Map<java.lang.String, java.lang.Object>)
 binds: [B:16:0x002f, B:18:0x0033, B:21:0x003c, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x021e A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0236 A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0278 A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0282 A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a0 A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e6 A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a A[Catch: all -> 0x02f4, TryCatch #2 {all -> 0x02f4, blocks: (B:29:0x0054, B:30:0x0057, B:32:0x0063, B:41:0x007e, B:43:0x008f, B:44:0x009a, B:46:0x00a0, B:48:0x00b2, B:51:0x00ba, B:54:0x00bf, B:56:0x00c9, B:58:0x00cd, B:61:0x00d8, B:64:0x00e6, B:66:0x00ea, B:69:0x00f2, B:72:0x00f7, B:74:0x0101, B:76:0x0105, B:79:0x0110, B:82:0x011a, B:84:0x011e, B:87:0x0126, B:90:0x012b, B:92:0x0135, B:94:0x0139, B:97:0x0144, B:100:0x014e, B:102:0x0152, B:105:0x015a, B:108:0x015f, B:110:0x0169, B:112:0x016d, B:115:0x0179, B:118:0x0184, B:120:0x0188, B:123:0x0190, B:126:0x0195, B:128:0x019f, B:130:0x01a3, B:131:0x01ac, B:132:0x01b2, B:134:0x01b6, B:137:0x01be, B:140:0x01c3, B:142:0x01cd, B:144:0x01d1, B:145:0x01da, B:162:0x021e, B:166:0x0230, B:168:0x0236, B:170:0x023b, B:171:0x023e, B:173:0x0246, B:174:0x0249, B:187:0x0278, B:189:0x0282, B:191:0x0288, B:192:0x028d, B:198:0x029f, B:200:0x02aa, B:176:0x024f, B:177:0x0252, B:179:0x025a, B:184:0x026e, B:185:0x0271, B:181:0x0262, B:183:0x0266, B:160:0x0217, B:38:0x0077), top: B:228:0x0054 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        Map<String, Object> treeMap;
        boolean z2;
        Class<?> cls;
        String str;
        int i2;
        ObjectSerializer objectSerializer;
        MapSerializer mapSerializer = this;
        JSONSerializer jSONSerializer2 = jSONSerializer;
        Object obj3 = obj;
        SerializeWriter serializeWriter = jSONSerializer2.out;
        if (obj3 == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj3;
        int i3 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i3) != 0 || (i & i3) != 0) {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer2.context;
        jSONSerializer2.setContext(serialContext, obj3, obj2, 0);
        if (!z) {
            try {
                serializeWriter.write(123);
            } catch (Throwable th) {
                th = th;
            }
        }
        jSONSerializer2.incrementIndent();
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str2 = jSONSerializer2.config.typeKey;
            Class<?> cls2 = treeMap.getClass();
            if ((cls2 != JSONObject.class && cls2 != HashMap.class && cls2 != LinkedHashMap.class) || !treeMap.containsKey(str2)) {
                serializeWriter.writeFieldName(str2);
                serializeWriter.writeString(obj3.getClass().getName());
                z2 = false;
                Class<?> cls3 = null;
                ObjectSerializer objectWriter = null;
                while (r14.hasNext()) {
                }
                jSONSerializer2.context = serialContext;
                jSONSerializer2.decrementIdent();
                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer2.println();
                }
                if (z) {
                }
            } else {
                z2 = true;
                Class<?> cls32 = null;
                ObjectSerializer objectWriter2 = null;
                for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    List<PropertyPreFilter> list = jSONSerializer2.propertyPreFilters;
                    if (list != null && list.size() > 0) {
                        if (key == null || (key instanceof String)) {
                            if (!mapSerializer.applyName(jSONSerializer2, obj3, key)) {
                                cls = cls32;
                                mapSerializer = this;
                                obj3 = obj;
                                cls32 = cls;
                            }
                        } else {
                            if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.applyName(jSONSerializer2, obj3, JSON.toJSONString(key))) {
                            }
                            cls = cls32;
                            mapSerializer = this;
                            obj3 = obj;
                            cls32 = cls;
                        }
                    } else {
                        List<PropertyPreFilter> list2 = mapSerializer.propertyPreFilters;
                        if (list2 != null && list2.size() > 0) {
                            if (key == null || (key instanceof String)) {
                                if (!mapSerializer.applyName(jSONSerializer2, obj3, key)) {
                                }
                                cls = cls32;
                                mapSerializer = this;
                                obj3 = obj;
                                cls32 = cls;
                            } else {
                                if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.applyName(jSONSerializer2, obj3, JSON.toJSONString(key))) {
                                }
                                cls = cls32;
                                mapSerializer = this;
                                obj3 = obj;
                                cls32 = cls;
                            }
                        } else {
                            List<PropertyFilter> list3 = jSONSerializer2.propertyFilters;
                            if (list3 != null && list3.size() > 0) {
                                if (key == null || (key instanceof String)) {
                                    if (!mapSerializer.apply(jSONSerializer2, obj3, key, value)) {
                                    }
                                    cls = cls32;
                                    mapSerializer = this;
                                    obj3 = obj;
                                    cls32 = cls;
                                } else {
                                    if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.apply(jSONSerializer2, obj3, JSON.toJSONString(key), value)) {
                                    }
                                    cls = cls32;
                                    mapSerializer = this;
                                    obj3 = obj;
                                    cls32 = cls;
                                }
                            } else {
                                List<PropertyFilter> list4 = mapSerializer.propertyFilters;
                                if (list4 != null && list4.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        if (!mapSerializer.apply(jSONSerializer2, obj3, key, value)) {
                                            cls = cls32;
                                            mapSerializer = this;
                                            obj3 = obj;
                                            cls32 = cls;
                                        }
                                    } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.apply(jSONSerializer2, obj3, JSON.toJSONString(key), value)) {
                                        cls = cls32;
                                        mapSerializer = this;
                                        obj3 = obj;
                                        cls32 = cls;
                                    }
                                }
                                List<NameFilter> list5 = jSONSerializer2.nameFilters;
                                if (list5 != null && list5.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, key, value);
                                    } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, JSON.toJSONString(key), value);
                                    }
                                }
                                List<NameFilter> list6 = mapSerializer.nameFilters;
                                if (list6 != null && list6.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, key, value);
                                    } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, JSON.toJSONString(key), value);
                                    }
                                }
                                if (key != null) {
                                    try {
                                        if (key instanceof String) {
                                            cls = cls32;
                                            str = key;
                                            jSONSerializer2 = jSONSerializer;
                                            value = processValue(jSONSerializer2, null, obj, str, value, i);
                                            i2 = i;
                                            if (value == null || SerializerFeature.isEnabled(serializeWriter.features, i2, SerializerFeature.WriteMapNullValue)) {
                                                if (str instanceof String) {
                                                    String str3 = str;
                                                    if (!z2) {
                                                        serializeWriter.write(44);
                                                    }
                                                    if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                        jSONSerializer2.println();
                                                    }
                                                    serializeWriter.writeFieldName(str3, true);
                                                } else {
                                                    if (!z2) {
                                                        serializeWriter.write(44);
                                                    }
                                                    if ((serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i2, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                                        jSONSerializer2.write(JSON.toJSONString(str));
                                                    } else {
                                                        jSONSerializer2.write((Object) str);
                                                    }
                                                    serializeWriter.write(58);
                                                }
                                                if (value == null) {
                                                    serializeWriter.writeNull();
                                                    mapSerializer = this;
                                                    obj3 = obj;
                                                } else {
                                                    Class<?> cls4 = value.getClass();
                                                    if (cls4 != cls) {
                                                        objectWriter2 = jSONSerializer2.getObjectWriter(cls4);
                                                        cls = cls4;
                                                    }
                                                    ObjectSerializer objectSerializer2 = objectWriter2;
                                                    if (SerializerFeature.isEnabled(i2, SerializerFeature.WriteClassName) && (objectSerializer2 instanceof JavaBeanSerializer)) {
                                                        if (type instanceof ParameterizedType) {
                                                            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                                            Type type2 = actualTypeArguments.length == 2 ? actualTypeArguments[1] : null;
                                                            ((JavaBeanSerializer) objectSerializer2).writeNoneASM(jSONSerializer2, value, str, type2, i2);
                                                            jSONSerializer2 = jSONSerializer;
                                                            objectSerializer = objectSerializer2;
                                                        }
                                                    } else {
                                                        objectSerializer = objectSerializer2;
                                                        try {
                                                            objectSerializer.write(jSONSerializer, value, str, null, i);
                                                            jSONSerializer2 = jSONSerializer;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            jSONSerializer2 = jSONSerializer;
                                                        }
                                                    }
                                                    mapSerializer = this;
                                                    obj3 = obj;
                                                    objectWriter2 = objectSerializer;
                                                }
                                                cls32 = cls;
                                                z2 = false;
                                            } else {
                                                mapSerializer = this;
                                                obj3 = obj;
                                                cls32 = cls;
                                            }
                                        } else {
                                            if ((key instanceof Map) || (key instanceof Collection)) {
                                                cls = cls32;
                                                str = key;
                                            } else {
                                                String str4 = key;
                                                str = str4;
                                                cls = cls32;
                                                value = mapSerializer.processValue(jSONSerializer2, null, obj3, JSON.toJSONString(str4), value, i);
                                            }
                                            jSONSerializer2 = jSONSerializer;
                                            i2 = i;
                                            if (value == null) {
                                            }
                                            if (str instanceof String) {
                                            }
                                            if (value == null) {
                                            }
                                            cls32 = cls;
                                            z2 = false;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                } else {
                                    cls = cls32;
                                    str = key;
                                    jSONSerializer2 = jSONSerializer;
                                    value = processValue(jSONSerializer2, null, obj, str, value, i);
                                    i2 = i;
                                    if (value == null) {
                                    }
                                    if (str instanceof String) {
                                    }
                                    if (value == null) {
                                    }
                                    cls32 = cls;
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
                jSONSerializer2.context = serialContext;
                jSONSerializer2.decrementIdent();
                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
                    jSONSerializer2.println();
                }
                if (z) {
                    return;
                }
                serializeWriter.write(125);
                return;
            }
        } else {
            z2 = true;
            Class<?> cls322 = null;
            ObjectSerializer objectWriter22 = null;
            while (r14.hasNext()) {
            }
            jSONSerializer2.context = serialContext;
            jSONSerializer2.decrementIdent();
            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            }
            if (z) {
            }
        }
        jSONSerializer2.context = serialContext;
        throw th;
    }
}
