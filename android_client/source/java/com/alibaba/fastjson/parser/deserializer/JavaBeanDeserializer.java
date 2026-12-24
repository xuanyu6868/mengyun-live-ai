package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.JSONValidator;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONLexerBase;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.fastjson.parser.ParseContext;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.JavaBeanInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.util.PdrUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes.dex */
public class JavaBeanDeserializer implements ObjectDeserializer {
    private final Map<String, FieldDeserializer> alterNameFieldDeserializers;
    private final ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler;
    public final JavaBeanInfo beanInfo;
    protected final Class<?> clazz;
    private ConcurrentMap<String, Object> extraFieldDeserializers;
    private Map<String, FieldDeserializer> fieldDeserializerMap;
    private final FieldDeserializer[] fieldDeserializers;
    private transient long[] hashArray;
    private transient short[] hashArrayMapping;
    private transient long[] smartMatchHashArray;
    private transient short[] smartMatchHashArrayMapping;
    protected final FieldDeserializer[] sortedFieldDeserializers;

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls) {
        this(parserConfig, cls, cls);
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, Class<?> cls, Type type) {
        this(parserConfig, JavaBeanInfo.build(cls, type, parserConfig.propertyNamingStrategy, parserConfig.fieldBased, parserConfig.compatibleWithJavaBean, parserConfig.isJacksonCompatible()));
    }

    public JavaBeanDeserializer(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo) throws IllegalAccessException, InstantiationException {
        ParserConfig.AutoTypeCheckHandler autoTypeCheckHandlerNewInstance;
        this.clazz = javaBeanInfo.clazz;
        this.beanInfo = javaBeanInfo;
        HashMap map = null;
        if (javaBeanInfo.jsonType == null || javaBeanInfo.jsonType.autoTypeCheckHandler() == ParserConfig.AutoTypeCheckHandler.class) {
            autoTypeCheckHandlerNewInstance = null;
        } else {
            try {
                autoTypeCheckHandlerNewInstance = javaBeanInfo.jsonType.autoTypeCheckHandler().newInstance();
            } catch (Exception unused) {
            }
        }
        this.autoTypeCheckHandler = autoTypeCheckHandlerNewInstance;
        this.sortedFieldDeserializers = new FieldDeserializer[javaBeanInfo.sortedFields.length];
        int length = javaBeanInfo.sortedFields.length;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo = javaBeanInfo.sortedFields[i];
            FieldDeserializer fieldDeserializerCreateFieldDeserializer = parserConfig.createFieldDeserializer(parserConfig, javaBeanInfo, fieldInfo);
            this.sortedFieldDeserializers[i] = fieldDeserializerCreateFieldDeserializer;
            if (length > 128) {
                if (this.fieldDeserializerMap == null) {
                    this.fieldDeserializerMap = new HashMap();
                }
                this.fieldDeserializerMap.put(fieldInfo.name, fieldDeserializerCreateFieldDeserializer);
            }
            for (String str : fieldInfo.alternateNames) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fieldDeserializerCreateFieldDeserializer);
            }
        }
        this.alterNameFieldDeserializers = map;
        this.fieldDeserializers = new FieldDeserializer[javaBeanInfo.fields.length];
        int length2 = javaBeanInfo.fields.length;
        for (int i2 = 0; i2 < length2; i2++) {
            this.fieldDeserializers[i2] = getFieldDeserializer(javaBeanInfo.fields[i2].name);
        }
    }

    public FieldDeserializer getFieldDeserializer(String str) {
        return getFieldDeserializer(str, null);
    }

    public FieldDeserializer getFieldDeserializer(String str, int[] iArr) {
        FieldDeserializer fieldDeserializer;
        if (str == null) {
            return null;
        }
        Map<String, FieldDeserializer> map = this.fieldDeserializerMap;
        if (map != null && (fieldDeserializer = map.get(str)) != null) {
            return fieldDeserializer;
        }
        int length = this.sortedFieldDeserializers.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedFieldDeserializers[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (isSetFlag(i2, iArr)) {
                        return null;
                    }
                    return this.sortedFieldDeserializers[i2];
                }
                length = i2 - 1;
            }
        }
        Map<String, FieldDeserializer> map2 = this.alterNameFieldDeserializers;
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    public FieldDeserializer getFieldDeserializer(long j) {
        int i = 0;
        if (this.hashArray == null) {
            long[] jArr = new long[this.sortedFieldDeserializers.length];
            int i2 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                if (i2 >= fieldDeserializerArr.length) {
                    break;
                }
                jArr[i2] = TypeUtils.fnv1a_64(fieldDeserializerArr[i2].fieldInfo.name);
                i2++;
            }
            Arrays.sort(jArr);
            this.hashArray = jArr;
        }
        int iBinarySearch = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i >= fieldDeserializerArr2.length) {
                    break;
                }
                int iBinarySearch2 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(fieldDeserializerArr2[i].fieldInfo.name));
                if (iBinarySearch2 >= 0) {
                    sArr[iBinarySearch2] = (short) i;
                }
                i++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch];
        if (s != -1) {
            return this.sortedFieldDeserializers[s];
        }
        return null;
    }

    static boolean isSetFlag(int i, int[] iArr) {
        int i2;
        if (iArr != null && (i2 = i / 32) < iArr.length) {
            if (((1 << (i % 32)) & iArr[i2]) != 0) {
                return true;
            }
        }
        return false;
    }

    public Object createInstance(DefaultJSONParser defaultJSONParser, Type type) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        if ((type instanceof Class) && this.clazz.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new JSONObject());
        }
        Object obj = null;
        if (this.beanInfo.defaultConstructor == null && this.beanInfo.factoryMethod == null) {
            return null;
        }
        if (this.beanInfo.factoryMethod != null && this.beanInfo.defaultConstructorParameterSize > 0) {
            return null;
        }
        try {
            Constructor<?> constructor = this.beanInfo.defaultConstructor;
            if (this.beanInfo.defaultConstructorParameterSize != 0) {
                ParseContext context = defaultJSONParser.getContext();
                if (context == null || context.object == null) {
                    throw new JSONException("can't create non-static inner class instance.");
                }
                if (type instanceof Class) {
                    String name = ((Class) type).getName();
                    String strSubstring = name.substring(0, name.lastIndexOf(36));
                    Object obj2 = context.object;
                    String name2 = obj2.getClass().getName();
                    if (!name2.equals(strSubstring)) {
                        ParseContext parseContext = context.parent;
                        if (parseContext == null || parseContext.object == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                            obj = obj2;
                        } else if (parseContext.object.getClass().getName().equals(strSubstring)) {
                            obj = parseContext.object;
                        }
                        obj2 = obj;
                    }
                    if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                        throw new JSONException("can't create non-static inner class instance.");
                    }
                    objNewInstance = constructor.newInstance(obj2);
                } else {
                    throw new JSONException("can't create non-static inner class instance.");
                }
            } else if (constructor != null) {
                objNewInstance = constructor.newInstance(null);
            } else {
                objNewInstance = this.beanInfo.factoryMethod.invoke(null, null);
            }
            if (defaultJSONParser != null && defaultJSONParser.lexer.isEnabled(Feature.InitStringFieldAsEmpty)) {
                for (FieldInfo fieldInfo : this.beanInfo.fields) {
                    if (fieldInfo.fieldClass == String.class) {
                        try {
                            fieldInfo.set(objNewInstance, "");
                        } catch (Exception e) {
                            throw new JSONException("create instance error, class " + this.clazz.getName(), e);
                        }
                    }
                }
            }
            return objNewInstance;
        } catch (JSONException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new JSONException("create instance error, class " + this.clazz.getName(), e3);
        }
    }

    @Override // com.alibaba.fastjson.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        return (T) deserialze(defaultJSONParser, type, obj, 0);
    }

    public <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, int i) {
        return (T) deserialze(defaultJSONParser, type, obj, null, i, null);
    }

    public <T> T deserialzeArrayMapping(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2) {
        Enum<?> enumScanEnum;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        if (jSONLexer.token() != 14) {
            throw new JSONException("error");
        }
        String strScanTypeName = jSONLexer.scanTypeName(defaultJSONParser.symbolTable);
        if (strScanTypeName != null) {
            ObjectDeserializer seeAlso = getSeeAlso(defaultJSONParser.getConfig(), this.beanInfo, strScanTypeName);
            if (seeAlso == null) {
                seeAlso = defaultJSONParser.getConfig().getDeserializer(defaultJSONParser.getConfig().checkAutoType(strScanTypeName, TypeUtils.getClass(type), jSONLexer.getFeatures()));
            }
            if (seeAlso instanceof JavaBeanDeserializer) {
                return (T) ((JavaBeanDeserializer) seeAlso).deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
            }
        }
        T t = (T) createInstance(defaultJSONParser, type);
        int length = this.sortedFieldDeserializers.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            char c = i == length + (-1) ? Operators.ARRAY_END : Operators.ARRAY_SEPRATOR;
            FieldDeserializer fieldDeserializer = this.sortedFieldDeserializers[i];
            Class<?> cls = fieldDeserializer.fieldInfo.fieldClass;
            if (cls == Integer.TYPE) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanInt(c));
            } else if (cls == String.class) {
                fieldDeserializer.setValue((Object) t, jSONLexer.scanString(c));
            } else if (cls == Long.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanLong(c));
            } else if (cls.isEnum()) {
                char current = jSONLexer.getCurrent();
                if (current == '\"' || current == 'n') {
                    enumScanEnum = jSONLexer.scanEnum(cls, defaultJSONParser.getSymbolTable(), c);
                } else if (current >= '0' && current <= '9') {
                    enumScanEnum = ((EnumDeserializer) ((DefaultFieldDeserializer) fieldDeserializer).getFieldValueDeserilizer(defaultJSONParser.getConfig())).valueOf(jSONLexer.scanInt(c));
                } else {
                    enumScanEnum = scanEnum(jSONLexer, c);
                }
                fieldDeserializer.setValue(t, enumScanEnum);
            } else if (cls == Boolean.TYPE) {
                fieldDeserializer.setValue(t, jSONLexer.scanBoolean(c));
            } else if (cls == Float.TYPE) {
                fieldDeserializer.setValue(t, Float.valueOf(jSONLexer.scanFloat(c)));
            } else if (cls == Double.TYPE) {
                fieldDeserializer.setValue(t, Double.valueOf(jSONLexer.scanDouble(c)));
            } else if (cls == Date.class && jSONLexer.getCurrent() == '1') {
                fieldDeserializer.setValue(t, new Date(jSONLexer.scanLong(c)));
            } else if (cls == BigDecimal.class) {
                fieldDeserializer.setValue(t, jSONLexer.scanDecimal(c));
            } else {
                jSONLexer.nextToken(14);
                fieldDeserializer.setValue(t, defaultJSONParser.parseObject(fieldDeserializer.fieldInfo.fieldType, fieldDeserializer.fieldInfo.name));
                if (jSONLexer.token() == 15) {
                    break;
                }
                check(jSONLexer, c == ']' ? 15 : 16);
            }
            i++;
        }
        jSONLexer.nextToken(16);
        return t;
    }

    protected void check(JSONLexer jSONLexer, int i) {
        if (jSONLexer.token() != i) {
            throw new JSONException("syntax error");
        }
    }

    protected Enum<?> scanEnum(JSONLexer jSONLexer, char c) {
        throw new JSONException("illegal enum. " + jSONLexer.info());
    }

    /* JADX WARN: Code restructure failed: missing block: B:277:0x036d, code lost:
    
        if (r8.matchStat == (-2)) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x04fe, code lost:
    
        if (r10 != null) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0500, code lost:
    
        r11 = r9.checkAutoType(r4, r6, r8.getFeatures());
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x050a, code lost:
    
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x050b, code lost:
    
        r6 = r2.getConfig().getDeserializer(r11);
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0516, code lost:
    
        r0 = (T) r6.deserialze(r2, r11, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x051c, code lost:
    
        if ((r6 instanceof com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) == false) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x051e, code lost:
    
        r6 = (com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0520, code lost:
    
        if (r14 == null) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0522, code lost:
    
        r5 = r6.getFieldDeserializer(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0526, code lost:
    
        if (r5 == null) goto L385;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0528, code lost:
    
        r5.setValue((java.lang.Object) r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x052b, code lost:
    
        if (r7 == null) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x052d, code lost:
    
        r7.object = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x052f, code lost:
    
        r2.setContext(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0532, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x053e, code lost:
    
        r15 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:638:0x08ff, code lost:
    
        throw new com.alibaba.fastjson.JSONException("syntax error, unexpect token " + com.alibaba.fastjson.parser.JSONToken.name(r8.token()));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b9 A[Catch: all -> 0x0377, TryCatch #13 {all -> 0x0377, blocks: (B:104:0x018d, B:106:0x0199, B:108:0x019f, B:114:0x01b9, B:116:0x01bf, B:286:0x0384, B:288:0x038e, B:290:0x039a, B:475:0x0669, B:477:0x066f, B:482:0x067b, B:485:0x0683, B:486:0x0687, B:488:0x068a, B:490:0x0692, B:492:0x06a2, B:531:0x072d, B:493:0x06aa, B:495:0x06b0, B:496:0x06b6, B:498:0x06ba, B:499:0x06c0, B:501:0x06c4, B:502:0x06c9, B:504:0x06cd, B:505:0x06d2, B:507:0x06d6, B:508:0x06db, B:510:0x06df, B:513:0x06e6, B:516:0x06f1, B:518:0x06f7, B:520:0x06fe, B:522:0x0708, B:524:0x0710, B:526:0x0714, B:528:0x071e, B:530:0x0729, B:565:0x07a1, B:567:0x07a9, B:570:0x07b0, B:572:0x07b3, B:574:0x07b7, B:576:0x07bd, B:578:0x07c4, B:580:0x07d0, B:582:0x07d6, B:583:0x07e1, B:585:0x07e4, B:587:0x07e8, B:589:0x07ee, B:591:0x07f5, B:592:0x07fe, B:597:0x0811, B:598:0x0819, B:600:0x081f, B:602:0x0831, B:614:0x0894, B:604:0x083a, B:605:0x0860, B:593:0x0801, B:594:0x0806, B:606:0x0861, B:608:0x0867, B:611:0x0873, B:612:0x0891, B:532:0x0733, B:534:0x073d, B:536:0x0747, B:538:0x074d, B:563:0x079b, B:539:0x0754, B:541:0x075a, B:542:0x075f, B:544:0x0763, B:545:0x0768, B:547:0x076c, B:548:0x0771, B:550:0x0775, B:551:0x077a, B:553:0x077e, B:554:0x0783, B:556:0x0787, B:559:0x078e, B:615:0x0896, B:622:0x08a5, B:628:0x08b2, B:629:0x08b9, B:293:0x03a5, B:300:0x03b9, B:302:0x03c3, B:304:0x03cf, B:336:0x0456, B:338:0x045f, B:343:0x046f, B:344:0x0476, B:306:0x03d5, B:308:0x03dd, B:310:0x03e3, B:311:0x03e6, B:312:0x03f2, B:315:0x03fb, B:317:0x03ff, B:318:0x0402, B:320:0x0406, B:321:0x0409, B:322:0x0415, B:324:0x041d, B:325:0x0423, B:327:0x0429, B:329:0x042f, B:330:0x0435, B:331:0x043d, B:332:0x0441, B:335:0x0449, B:345:0x0477, B:346:0x0491, B:348:0x0494, B:352:0x049e, B:354:0x04a8, B:356:0x04bb, B:359:0x04c5, B:361:0x04cd, B:363:0x04d5, B:366:0x04e2, B:368:0x04ea, B:370:0x04f2, B:372:0x04fa, B:374:0x0500, B:376:0x050b, B:378:0x0516, B:380:0x051e, B:382:0x0522, B:384:0x0528, B:389:0x0533, B:391:0x053b, B:395:0x054e, B:396:0x0556, B:350:0x049a, B:120:0x01ce, B:125:0x01dd, B:132:0x01eb, B:135:0x01f7, B:278:0x036f, B:140:0x0201, B:142:0x0205, B:145:0x020e, B:150:0x0218, B:153:0x0221, B:158:0x022b, B:161:0x0234, B:164:0x023a, B:169:0x0244, B:174:0x024e, B:179:0x0258, B:181:0x025e, B:184:0x026c, B:186:0x0274, B:188:0x0278, B:191:0x0287, B:196:0x0292, B:199:0x029c, B:204:0x02a7, B:207:0x02b1, B:212:0x02bc, B:215:0x02c6, B:218:0x02cd, B:221:0x02d5, B:223:0x02dd, B:227:0x02e9, B:230:0x02ef, B:226:0x02e5, B:233:0x02f6, B:235:0x02fe, B:239:0x030a, B:242:0x0310, B:238:0x0306, B:245:0x0316, B:249:0x0326, B:252:0x032c, B:248:0x0322, B:255:0x0332, B:257:0x033a, B:261:0x0346, B:264:0x034c, B:260:0x0342, B:267:0x0352, B:269:0x0358, B:273:0x0364, B:276:0x036a, B:272:0x0360), top: B:676:0x018d, inners: #6, #7, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0384 A[Catch: all -> 0x0377, TryCatch #13 {all -> 0x0377, blocks: (B:104:0x018d, B:106:0x0199, B:108:0x019f, B:114:0x01b9, B:116:0x01bf, B:286:0x0384, B:288:0x038e, B:290:0x039a, B:475:0x0669, B:477:0x066f, B:482:0x067b, B:485:0x0683, B:486:0x0687, B:488:0x068a, B:490:0x0692, B:492:0x06a2, B:531:0x072d, B:493:0x06aa, B:495:0x06b0, B:496:0x06b6, B:498:0x06ba, B:499:0x06c0, B:501:0x06c4, B:502:0x06c9, B:504:0x06cd, B:505:0x06d2, B:507:0x06d6, B:508:0x06db, B:510:0x06df, B:513:0x06e6, B:516:0x06f1, B:518:0x06f7, B:520:0x06fe, B:522:0x0708, B:524:0x0710, B:526:0x0714, B:528:0x071e, B:530:0x0729, B:565:0x07a1, B:567:0x07a9, B:570:0x07b0, B:572:0x07b3, B:574:0x07b7, B:576:0x07bd, B:578:0x07c4, B:580:0x07d0, B:582:0x07d6, B:583:0x07e1, B:585:0x07e4, B:587:0x07e8, B:589:0x07ee, B:591:0x07f5, B:592:0x07fe, B:597:0x0811, B:598:0x0819, B:600:0x081f, B:602:0x0831, B:614:0x0894, B:604:0x083a, B:605:0x0860, B:593:0x0801, B:594:0x0806, B:606:0x0861, B:608:0x0867, B:611:0x0873, B:612:0x0891, B:532:0x0733, B:534:0x073d, B:536:0x0747, B:538:0x074d, B:563:0x079b, B:539:0x0754, B:541:0x075a, B:542:0x075f, B:544:0x0763, B:545:0x0768, B:547:0x076c, B:548:0x0771, B:550:0x0775, B:551:0x077a, B:553:0x077e, B:554:0x0783, B:556:0x0787, B:559:0x078e, B:615:0x0896, B:622:0x08a5, B:628:0x08b2, B:629:0x08b9, B:293:0x03a5, B:300:0x03b9, B:302:0x03c3, B:304:0x03cf, B:336:0x0456, B:338:0x045f, B:343:0x046f, B:344:0x0476, B:306:0x03d5, B:308:0x03dd, B:310:0x03e3, B:311:0x03e6, B:312:0x03f2, B:315:0x03fb, B:317:0x03ff, B:318:0x0402, B:320:0x0406, B:321:0x0409, B:322:0x0415, B:324:0x041d, B:325:0x0423, B:327:0x0429, B:329:0x042f, B:330:0x0435, B:331:0x043d, B:332:0x0441, B:335:0x0449, B:345:0x0477, B:346:0x0491, B:348:0x0494, B:352:0x049e, B:354:0x04a8, B:356:0x04bb, B:359:0x04c5, B:361:0x04cd, B:363:0x04d5, B:366:0x04e2, B:368:0x04ea, B:370:0x04f2, B:372:0x04fa, B:374:0x0500, B:376:0x050b, B:378:0x0516, B:380:0x051e, B:382:0x0522, B:384:0x0528, B:389:0x0533, B:391:0x053b, B:395:0x054e, B:396:0x0556, B:350:0x049a, B:120:0x01ce, B:125:0x01dd, B:132:0x01eb, B:135:0x01f7, B:278:0x036f, B:140:0x0201, B:142:0x0205, B:145:0x020e, B:150:0x0218, B:153:0x0221, B:158:0x022b, B:161:0x0234, B:164:0x023a, B:169:0x0244, B:174:0x024e, B:179:0x0258, B:181:0x025e, B:184:0x026c, B:186:0x0274, B:188:0x0278, B:191:0x0287, B:196:0x0292, B:199:0x029c, B:204:0x02a7, B:207:0x02b1, B:212:0x02bc, B:215:0x02c6, B:218:0x02cd, B:221:0x02d5, B:223:0x02dd, B:227:0x02e9, B:230:0x02ef, B:226:0x02e5, B:233:0x02f6, B:235:0x02fe, B:239:0x030a, B:242:0x0310, B:238:0x0306, B:245:0x0316, B:249:0x0326, B:252:0x032c, B:248:0x0322, B:255:0x0332, B:257:0x033a, B:261:0x0346, B:264:0x034c, B:260:0x0342, B:267:0x0352, B:269:0x0358, B:273:0x0364, B:276:0x036a, B:272:0x0360), top: B:676:0x018d, inners: #6, #7, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0568 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0595 A[PHI: r6 r7 r18
  0x0595: PHI (r6v10 java.lang.Object) = (r6v9 java.lang.Object), (r6v9 java.lang.Object), (r6v18 java.lang.Object) binds: [B:399:0x0566, B:400:0x0568, B:405:0x057e] A[DONT_GENERATE, DONT_INLINE]
  0x0595: PHI (r7v6 com.alibaba.fastjson.parser.ParseContext) = 
  (r7v2 com.alibaba.fastjson.parser.ParseContext)
  (r7v2 com.alibaba.fastjson.parser.ParseContext)
  (r7v11 com.alibaba.fastjson.parser.ParseContext)
 binds: [B:399:0x0566, B:400:0x0568, B:405:0x057e] A[DONT_GENERATE, DONT_INLINE]
  0x0595: PHI (r18v3 java.util.HashMap) = (r18v1 java.util.HashMap), (r18v1 java.util.HashMap), (r18v5 java.util.HashMap) binds: [B:399:0x0566, B:400:0x0568, B:405:0x057e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:412:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0658 A[Catch: all -> 0x0909, TryCatch #3 {all -> 0x0909, blocks: (B:636:0x08d2, B:466:0x064f, B:469:0x0658, B:471:0x0660, B:631:0x08be, B:633:0x08c6, B:637:0x08e0, B:638:0x08ff, B:458:0x062c, B:460:0x0632, B:462:0x063a, B:464:0x0647, B:639:0x0900, B:640:0x0908), top: B:660:0x08d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0811 A[Catch: all -> 0x0377, TRY_ENTER, TryCatch #13 {all -> 0x0377, blocks: (B:104:0x018d, B:106:0x0199, B:108:0x019f, B:114:0x01b9, B:116:0x01bf, B:286:0x0384, B:288:0x038e, B:290:0x039a, B:475:0x0669, B:477:0x066f, B:482:0x067b, B:485:0x0683, B:486:0x0687, B:488:0x068a, B:490:0x0692, B:492:0x06a2, B:531:0x072d, B:493:0x06aa, B:495:0x06b0, B:496:0x06b6, B:498:0x06ba, B:499:0x06c0, B:501:0x06c4, B:502:0x06c9, B:504:0x06cd, B:505:0x06d2, B:507:0x06d6, B:508:0x06db, B:510:0x06df, B:513:0x06e6, B:516:0x06f1, B:518:0x06f7, B:520:0x06fe, B:522:0x0708, B:524:0x0710, B:526:0x0714, B:528:0x071e, B:530:0x0729, B:565:0x07a1, B:567:0x07a9, B:570:0x07b0, B:572:0x07b3, B:574:0x07b7, B:576:0x07bd, B:578:0x07c4, B:580:0x07d0, B:582:0x07d6, B:583:0x07e1, B:585:0x07e4, B:587:0x07e8, B:589:0x07ee, B:591:0x07f5, B:592:0x07fe, B:597:0x0811, B:598:0x0819, B:600:0x081f, B:602:0x0831, B:614:0x0894, B:604:0x083a, B:605:0x0860, B:593:0x0801, B:594:0x0806, B:606:0x0861, B:608:0x0867, B:611:0x0873, B:612:0x0891, B:532:0x0733, B:534:0x073d, B:536:0x0747, B:538:0x074d, B:563:0x079b, B:539:0x0754, B:541:0x075a, B:542:0x075f, B:544:0x0763, B:545:0x0768, B:547:0x076c, B:548:0x0771, B:550:0x0775, B:551:0x077a, B:553:0x077e, B:554:0x0783, B:556:0x0787, B:559:0x078e, B:615:0x0896, B:622:0x08a5, B:628:0x08b2, B:629:0x08b9, B:293:0x03a5, B:300:0x03b9, B:302:0x03c3, B:304:0x03cf, B:336:0x0456, B:338:0x045f, B:343:0x046f, B:344:0x0476, B:306:0x03d5, B:308:0x03dd, B:310:0x03e3, B:311:0x03e6, B:312:0x03f2, B:315:0x03fb, B:317:0x03ff, B:318:0x0402, B:320:0x0406, B:321:0x0409, B:322:0x0415, B:324:0x041d, B:325:0x0423, B:327:0x0429, B:329:0x042f, B:330:0x0435, B:331:0x043d, B:332:0x0441, B:335:0x0449, B:345:0x0477, B:346:0x0491, B:348:0x0494, B:352:0x049e, B:354:0x04a8, B:356:0x04bb, B:359:0x04c5, B:361:0x04cd, B:363:0x04d5, B:366:0x04e2, B:368:0x04ea, B:370:0x04f2, B:372:0x04fa, B:374:0x0500, B:376:0x050b, B:378:0x0516, B:380:0x051e, B:382:0x0522, B:384:0x0528, B:389:0x0533, B:391:0x053b, B:395:0x054e, B:396:0x0556, B:350:0x049a, B:120:0x01ce, B:125:0x01dd, B:132:0x01eb, B:135:0x01f7, B:278:0x036f, B:140:0x0201, B:142:0x0205, B:145:0x020e, B:150:0x0218, B:153:0x0221, B:158:0x022b, B:161:0x0234, B:164:0x023a, B:169:0x0244, B:174:0x024e, B:179:0x0258, B:181:0x025e, B:184:0x026c, B:186:0x0274, B:188:0x0278, B:191:0x0287, B:196:0x0292, B:199:0x029c, B:204:0x02a7, B:207:0x02b1, B:212:0x02bc, B:215:0x02c6, B:218:0x02cd, B:221:0x02d5, B:223:0x02dd, B:227:0x02e9, B:230:0x02ef, B:226:0x02e5, B:233:0x02f6, B:235:0x02fe, B:239:0x030a, B:242:0x0310, B:238:0x0306, B:245:0x0316, B:249:0x0326, B:252:0x032c, B:248:0x0322, B:255:0x0332, B:257:0x033a, B:261:0x0346, B:264:0x034c, B:260:0x0342, B:267:0x0352, B:269:0x0358, B:273:0x0364, B:276:0x036a, B:272:0x0360), top: B:676:0x018d, inners: #6, #7, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0919  */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Class, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v46, types: [com.alibaba.fastjson.parser.deserializer.FieldDeserializer] */
    /* JADX WARN: Type inference failed for: r11v47 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.alibaba.fastjson.parser.deserializer.FieldDeserializer[]] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.alibaba.fastjson.parser.deserializer.FieldDeserializer] */
    /* JADX WARN: Type inference failed for: r13v19, types: [com.alibaba.fastjson.util.FieldInfo] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.alibaba.fastjson.util.FieldInfo] */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.alibaba.fastjson.parser.deserializer.JavaBeanDeserializer] */
    /* JADX WARN: Type inference failed for: r6v106, types: [com.alibaba.fastjson.parser.ParserConfig] */
    /* JADX WARN: Type inference failed for: r6v136 */
    /* JADX WARN: Type inference failed for: r6v137 */
    /* JADX WARN: Type inference failed for: r6v36, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v52, types: [com.alibaba.fastjson.parser.deserializer.ObjectDeserializer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected <T> T deserialze(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) throws Throwable {
        Object objNewInstance;
        String str;
        int[] iArr2;
        ParseContext context;
        HashMap map;
        int i2;
        int i3;
        ?? r11;
        int[] iArr3;
        ?? r13;
        JSONField annotation;
        Object obj3;
        Object obj4;
        boolean z;
        DefaultFieldDeserializer defaultFieldDeserializer;
        ?? r10;
        int i4;
        int i5;
        Object objTrim;
        boolean z2;
        ParseContext parseContext;
        String str2;
        ParseContext parseContext2;
        ParseContext parseContext3;
        ?? r102;
        boolean z3;
        boolean z4;
        Class cls;
        boolean z5;
        Object objCreateInstance;
        String str3;
        ParseContext parseContext4;
        HashMap map2;
        int[] iArr4;
        Object obj5;
        HashMap map3;
        Object[] objArr;
        boolean zIsEnabled;
        ?? r112;
        Object obj6;
        DefaultJSONParser defaultJSONParser2 = defaultJSONParser;
        Type type2 = type;
        Object obj7 = obj;
        if (type2 == JSON.class || type2 == JSONObject.class) {
            return (T) defaultJSONParser2.parse();
        }
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser2.lexer;
        ParserConfig config = defaultJSONParser2.getConfig();
        int i6 = jSONLexerBase.token();
        int i7 = 16;
        ParseContext parseContext5 = null;
        if (i6 == 8) {
            jSONLexerBase.nextToken(16);
            return null;
        }
        ParseContext context2 = defaultJSONParser2.getContext();
        if (obj2 != null && context2 != null) {
            context2 = context2.parent;
        }
        ParseContext parseContext6 = context2;
        try {
        } catch (Throwable th) {
            th = th;
            objNewInstance = obj2;
        }
        if (i6 == 13) {
            jSONLexerBase.nextToken(16);
            T t = obj2 == null ? (T) createInstance(defaultJSONParser, type) : (T) obj2;
            defaultJSONParser2.setContext(parseContext6);
            return t;
        }
        if (i6 == 14) {
            int i8 = Feature.SupportArrayToBean.mask;
            if ((this.beanInfo.parserFeatures & i8) != 0 || jSONLexerBase.isEnabled(Feature.SupportArrayToBean) || (i & i8) != 0) {
                T t2 = (T) deserialzeArrayMapping(defaultJSONParser, type, obj, obj2);
                defaultJSONParser2.setContext(parseContext6);
                return t2;
            }
        }
        String str4 = null;
        try {
        } catch (Throwable th2) {
            th = th2;
            objNewInstance = obj2;
            parseContext5 = null;
        }
        if (i6 != 12 && i6 != 16) {
            if (jSONLexerBase.isBlankInput()) {
                defaultJSONParser2.setContext(parseContext6);
                return null;
            }
            if (i6 == 4) {
                String strStringVal = jSONLexerBase.stringVal();
                if (strStringVal.length() == 0) {
                    jSONLexerBase.nextToken();
                    defaultJSONParser2.setContext(parseContext6);
                    return null;
                }
                if (this.beanInfo.jsonType != null) {
                    for (Class<?> cls2 : this.beanInfo.jsonType.seeAlso()) {
                        if (Enum.class.isAssignableFrom(cls2)) {
                            try {
                                T t3 = (T) Enum.valueOf(cls2, strStringVal);
                                defaultJSONParser2.setContext(parseContext6);
                                return t3;
                            } catch (IllegalArgumentException unused) {
                                continue;
                            }
                        }
                    }
                }
            }
            if (i6 == 14 && jSONLexerBase.getCurrent() == ']') {
                jSONLexerBase.next();
                jSONLexerBase.nextToken();
                defaultJSONParser2.setContext(parseContext6);
                return null;
            }
            if (this.beanInfo.factoryMethod != null && this.beanInfo.fields.length == 1) {
                try {
                    FieldInfo fieldInfo = this.beanInfo.fields[0];
                    if (fieldInfo.fieldClass == Integer.class) {
                        if (i6 == 2) {
                            int iIntValue = jSONLexerBase.intValue();
                            jSONLexerBase.nextToken();
                            T t4 = (T) createFactoryInstance(config, Integer.valueOf(iIntValue));
                            defaultJSONParser2.setContext(parseContext6);
                            return t4;
                        }
                    } else if (fieldInfo.fieldClass == String.class && i6 == 4) {
                        String strStringVal2 = jSONLexerBase.stringVal();
                        jSONLexerBase.nextToken();
                        T t5 = (T) createFactoryInstance(config, strStringVal2);
                        defaultJSONParser2.setContext(parseContext6);
                        return t5;
                    }
                } catch (Exception e) {
                    throw new JSONException(e.getMessage(), e);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("syntax error, expect {, actual ");
            sb.append(jSONLexerBase.tokenName());
            sb.append(", pos ");
            sb.append(jSONLexerBase.pos());
            if (obj7 instanceof String) {
                sb.append(", fieldName ");
                sb.append(obj7);
            }
            sb.append(", fastjson-version ");
            sb.append(JSON.VERSION);
            throw new JSONException(sb.toString());
        }
        try {
            if (defaultJSONParser2.resolveStatus == 2) {
                defaultJSONParser2.resolveStatus = 0;
            }
            str = this.beanInfo.typeKey;
            objNewInstance = obj2;
            iArr2 = iArr;
            context = null;
            map = null;
            i2 = 0;
            i3 = 0;
        } catch (Throwable th3) {
            th = th3;
            objNewInstance = obj2;
            parseContext5 = null;
        }
        while (true) {
            try {
                r11 = this.sortedFieldDeserializers;
            } catch (Throwable th4) {
                th = th4;
                Object obj8 = objNewInstance;
            }
            if (i3 >= r11.length || i2 >= i7) {
                iArr3 = iArr2;
                Object obj9 = str4;
                Object obj10 = obj9;
                r13 = obj10;
                annotation = r13;
                obj4 = obj9;
                obj3 = obj10;
            } else {
                try {
                    r112 = r11[i3];
                    r13 = r112.fieldInfo;
                    obj6 = r13.fieldClass;
                    annotation = r13.getAnnotation();
                } catch (Throwable th5) {
                    th = th5;
                    parseContext5 = context;
                    if (parseContext5 != null) {
                    }
                    defaultJSONParser2.setContext(parseContext6);
                    throw th;
                }
                if (annotation != null) {
                    iArr3 = iArr2;
                    boolean z6 = r112 instanceof DefaultFieldDeserializer;
                    obj4 = obj6;
                    obj3 = r112;
                    if (z6) {
                        z = ((DefaultFieldDeserializer) r112).customDeserilizer;
                        r10 = obj6;
                        defaultFieldDeserializer = r112;
                    }
                    if (defaultFieldDeserializer == 0) {
                        boolean z7 = z;
                        char[] cArr = r13.name_chars;
                        if (!z7 || !jSONLexerBase.matchField(cArr)) {
                            i4 = i2;
                            i5 = i3;
                            if (r10 == Integer.TYPE || r10 == Integer.class) {
                                int iScanFieldInt = jSONLexerBase.scanFieldInt(cArr);
                                objTrim = (iScanFieldInt == 0 && jSONLexerBase.matchStat == 5) ? str4 : Integer.valueOf(iScanFieldInt);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                        z4 = z2;
                                        String strScanSymbol = jSONLexerBase.scanSymbol(defaultJSONParser2.symbolTable);
                                        if (strScanSymbol == null) {
                                            z5 = z3;
                                            int i9 = jSONLexerBase.token();
                                            cls = r10;
                                            if (i9 == 13) {
                                                jSONLexerBase.nextToken(16);
                                                break;
                                            }
                                            if (i9 == 16 && (zIsEnabled = jSONLexerBase.isEnabled(Feature.AllowArbitraryCommas))) {
                                                r102 = zIsEnabled;
                                            }
                                            iArr2 = iArr3;
                                            parseContext3 = r102;
                                            str2 = str4;
                                            parseContext2 = parseContext3;
                                            try {
                                                i3 = i5 + 1;
                                                type2 = type;
                                                str4 = str2;
                                                i2 = i4;
                                                i7 = 16;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                objNewInstance = iArr2;
                                                parseContext = parseContext2;
                                                parseContext5 = parseContext;
                                                if (parseContext5 != null) {
                                                }
                                                defaultJSONParser2.setContext(parseContext6);
                                                throw th;
                                            }
                                        } else {
                                            cls = r10;
                                            z5 = z3;
                                        }
                                        if ("$ref" == strScanSymbol && parseContext6 != null) {
                                            jSONLexerBase.nextTokenWithColon(4);
                                            int i10 = jSONLexerBase.token();
                                            if (i10 != 4) {
                                                throw new JSONException("illegal ref, " + JSONToken.name(i10));
                                            }
                                            String strStringVal3 = jSONLexerBase.stringVal();
                                            if ("@".equals(strStringVal3)) {
                                                objNewInstance = (T) parseContext6.object;
                                            } else if (PdrUtil.FILE_PATH_ENTRY_BACK.equals(strStringVal3)) {
                                                ParseContext parseContext7 = parseContext6.parent;
                                                if (parseContext7.object != null) {
                                                    objNewInstance = (T) parseContext7.object;
                                                } else {
                                                    defaultJSONParser2.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext7, strStringVal3));
                                                    defaultJSONParser2.resolveStatus = 1;
                                                }
                                            } else if (Operators.DOLLAR_STR.equals(strStringVal3)) {
                                                ParseContext parseContext8 = parseContext6;
                                                while (parseContext8.parent != null) {
                                                    parseContext8 = parseContext8.parent;
                                                }
                                                if (parseContext8.object != null) {
                                                    objNewInstance = (T) parseContext8.object;
                                                } else {
                                                    defaultJSONParser2.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext8, strStringVal3));
                                                    defaultJSONParser2.resolveStatus = 1;
                                                }
                                            } else {
                                                if (strStringVal3.indexOf(92) > 0) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    int i11 = 0;
                                                    while (i11 < strStringVal3.length()) {
                                                        char cCharAt = strStringVal3.charAt(i11);
                                                        if (cCharAt == '\\') {
                                                            i11++;
                                                            cCharAt = strStringVal3.charAt(i11);
                                                        }
                                                        sb2.append(cCharAt);
                                                        i11++;
                                                    }
                                                    strStringVal3 = sb2.toString();
                                                }
                                                Object objResolveReference = defaultJSONParser2.resolveReference(strStringVal3);
                                                if (objResolveReference != null) {
                                                    objNewInstance = (T) objResolveReference;
                                                } else {
                                                    defaultJSONParser2.addResolveTask(new DefaultJSONParser.ResolveTask(parseContext6, strStringVal3));
                                                    defaultJSONParser2.resolveStatus = 1;
                                                }
                                            }
                                            jSONLexerBase.nextToken(13);
                                            if (jSONLexerBase.token() != 13) {
                                                throw new JSONException("illegal ref");
                                            }
                                            jSONLexerBase.nextToken(16);
                                            defaultJSONParser2.setContext(parseContext6, objNewInstance, obj7);
                                            if (context != null) {
                                                context.object = objNewInstance;
                                            }
                                            defaultJSONParser2.setContext(parseContext6);
                                            return (T) objNewInstance;
                                        }
                                        if ((str == null || !str.equals(strScanSymbol)) && JSON.DEFAULT_TYPE_KEY != strScanSymbol) {
                                            objCreateInstance = objNewInstance;
                                            str3 = strScanSymbol;
                                        } else {
                                            jSONLexerBase.nextTokenWithColon(4);
                                            if (jSONLexerBase.token() != 4) {
                                                throw new JSONException("syntax error");
                                            }
                                            String strStringVal4 = jSONLexerBase.stringVal();
                                            jSONLexerBase.nextToken(16);
                                            if (strStringVal4.equals(this.beanInfo.typeName) || defaultJSONParser2.isEnabled(Feature.IgnoreAutoType)) {
                                                r102 = 13;
                                                if (jSONLexerBase.token() == 13) {
                                                    jSONLexerBase.nextToken();
                                                    break;
                                                }
                                                iArr2 = iArr3;
                                                parseContext3 = r102;
                                                str2 = str4;
                                                parseContext2 = parseContext3;
                                            } else {
                                                JavaBeanDeserializer seeAlso = getSeeAlso(config, this.beanInfo, strStringVal4);
                                                if (seeAlso != null) {
                                                    ?? r113 = str4;
                                                    ?? deserializer = seeAlso;
                                                    break;
                                                }
                                                Class<?> cls3 = TypeUtils.getClass(type2);
                                                ParserConfig.AutoTypeCheckHandler autoTypeCheckHandler = this.autoTypeCheckHandler;
                                                ?? Handler = autoTypeCheckHandler != null ? autoTypeCheckHandler.handler(strStringVal4, cls3, jSONLexerBase.getFeatures()) : str4;
                                                if (Handler != null || (!strStringVal4.equals("java.util.HashMap") && !strStringVal4.equals("java.util.LinkedHashMap"))) {
                                                    break;
                                                }
                                                r102 = 13;
                                                if (jSONLexerBase.token() == 13) {
                                                    jSONLexerBase.nextToken();
                                                    break;
                                                }
                                                iArr2 = iArr3;
                                                parseContext3 = r102;
                                                str2 = str4;
                                                parseContext2 = parseContext3;
                                            }
                                            i3 = i5 + 1;
                                            type2 = type;
                                            str4 = str2;
                                            i2 = i4;
                                            i7 = 16;
                                        }
                                    } else {
                                        z4 = z2;
                                        cls = r10;
                                        z5 = z3;
                                        objCreateInstance = objNewInstance;
                                        str3 = str4;
                                    }
                                    if (objCreateInstance == null || map != null) {
                                        parseContext4 = context;
                                        map2 = map;
                                        iArr4 = iArr3;
                                        if (!z4) {
                                            if (map2 == null) {
                                                obj5 = objCreateInstance;
                                                map3 = new HashMap(this.fieldDeserializers.length);
                                            } else {
                                                obj5 = objCreateInstance;
                                                map3 = map2;
                                            }
                                            defaultJSONParser2 = defaultJSONParser;
                                            if (parseField(defaultJSONParser2, str3, obj5, type2, map3, iArr4)) {
                                                if (jSONLexerBase.token() == 17) {
                                                    throw new JSONException("syntax error, unexpect token ':'");
                                                }
                                                if (jSONLexerBase.token() == 16) {
                                                }
                                            } else {
                                                if (jSONLexerBase.token() == 13) {
                                                    jSONLexerBase.nextToken();
                                                    break;
                                                }
                                                str2 = str4;
                                                objNewInstance = (T) obj5;
                                                iArr2 = iArr4;
                                                context = parseContext4;
                                                map = map2;
                                                parseContext2 = parseContext4;
                                                i3 = i5 + 1;
                                                type2 = type;
                                                str4 = str2;
                                                i2 = i4;
                                                i7 = 16;
                                            }
                                        } else if (z5) {
                                            if (objCreateInstance == null) {
                                                map2.put(r13.name, objTrim);
                                            } else if (objTrim == null) {
                                                Class cls4 = cls;
                                                if (cls4 != Integer.TYPE && cls4 != Long.TYPE && cls4 != Float.TYPE && cls4 != Double.TYPE && cls4 != Boolean.TYPE) {
                                                    defaultFieldDeserializer.setValue(objCreateInstance, objTrim);
                                                }
                                            } else {
                                                if (cls == String.class && ((i & Feature.TrimStringFieldValue.mask) != 0 || (this.beanInfo.parserFeatures & Feature.TrimStringFieldValue.mask) != 0 || (r13.parserFeatures & Feature.TrimStringFieldValue.mask) != 0)) {
                                                    objTrim = ((String) objTrim).trim();
                                                }
                                                defaultFieldDeserializer.setValue(objCreateInstance, objTrim);
                                            }
                                            if (iArr4 != null) {
                                                try {
                                                    int i12 = i5 / 32;
                                                    iArr4[i12] = (1 << (i5 % 32)) | iArr4[i12];
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    defaultJSONParser2 = defaultJSONParser;
                                                    objNewInstance = objCreateInstance;
                                                    parseContext = parseContext4;
                                                    parseContext5 = parseContext;
                                                    if (parseContext5 != null) {
                                                    }
                                                    defaultJSONParser2.setContext(parseContext6);
                                                    throw th;
                                                }
                                            }
                                            if (jSONLexerBase.matchStat == 4) {
                                                defaultJSONParser2 = defaultJSONParser;
                                                obj5 = objCreateInstance;
                                                break;
                                            }
                                            defaultJSONParser2 = defaultJSONParser;
                                            obj5 = objCreateInstance;
                                            if (jSONLexerBase.token() == 16) {
                                            }
                                        } else {
                                            try {
                                                defaultFieldDeserializer.parseField(defaultJSONParser2, objCreateInstance, type2, map2);
                                                obj5 = objCreateInstance;
                                                if (jSONLexerBase.token() == 16) {
                                                    str2 = str4;
                                                    objNewInstance = (T) obj5;
                                                    iArr2 = iArr4;
                                                    context = parseContext4;
                                                    map = map2;
                                                    parseContext2 = parseContext4;
                                                    i3 = i5 + 1;
                                                    type2 = type;
                                                    str4 = str2;
                                                    i2 = i4;
                                                    i7 = 16;
                                                } else {
                                                    if (jSONLexerBase.token() == 13) {
                                                        jSONLexerBase.nextToken(16);
                                                        break;
                                                    }
                                                    str2 = str4;
                                                    if (jSONLexerBase.token() == 18 || jSONLexerBase.token() == 1) {
                                                        break;
                                                    }
                                                    objNewInstance = (T) obj5;
                                                    iArr2 = iArr4;
                                                    context = parseContext4;
                                                    map = map2;
                                                    parseContext2 = parseContext4;
                                                    i3 = i5 + 1;
                                                    type2 = type;
                                                    str4 = str2;
                                                    i2 = i4;
                                                    i7 = 16;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                objNewInstance = objCreateInstance;
                                                parseContext = parseContext4;
                                                parseContext5 = parseContext;
                                                if (parseContext5 != null) {
                                                }
                                                defaultJSONParser2.setContext(parseContext6);
                                                throw th;
                                            }
                                        }
                                    } else {
                                        try {
                                            objCreateInstance = createInstance(defaultJSONParser, type);
                                            if (objCreateInstance == null) {
                                                map = new HashMap(this.fieldDeserializers.length);
                                            }
                                            context = defaultJSONParser2.setContext(parseContext6, objCreateInstance, obj7);
                                            if (iArr3 == null) {
                                                parseContext4 = context;
                                                iArr4 = new int[(this.fieldDeserializers.length / 32) + 1];
                                                map2 = map;
                                            }
                                            if (!z4) {
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            objNewInstance = (T) objCreateInstance;
                                            parseContext5 = context;
                                            if (parseContext5 != null) {
                                            }
                                            defaultJSONParser2.setContext(parseContext6);
                                            throw th;
                                        }
                                    }
                                }
                            } else if (r10 == Long.TYPE || r10 == Long.class) {
                                long jScanFieldLong = jSONLexerBase.scanFieldLong(cArr);
                                objTrim = (jScanFieldLong == 0 && jSONLexerBase.matchStat == 5) ? str4 : Long.valueOf(jScanFieldLong);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                        parseContext4 = context;
                                        map2 = map;
                                        iArr4 = iArr3;
                                        if (!z4) {
                                        }
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == String.class) {
                                objTrim = jSONLexerBase.scanFieldString(cArr);
                                if (jSONLexerBase.matchStat <= 0) {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                                z2 = true;
                                z3 = true;
                                if (z2) {
                                }
                                if (objCreateInstance == null) {
                                }
                            } else if (r10 == Date.class && r13.format == null) {
                                objTrim = jSONLexerBase.scanFieldDate(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == BigDecimal.class) {
                                objTrim = jSONLexerBase.scanFieldDecimal(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == BigInteger.class) {
                                objTrim = jSONLexerBase.scanFieldBigInteger(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == Boolean.TYPE || r10 == Boolean.class) {
                                objTrim = jSONLexerBase.matchStat == 5 ? str4 : Boolean.valueOf(jSONLexerBase.scanFieldBoolean(cArr));
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == Float.TYPE || r10 == Float.class) {
                                float fScanFieldFloat = jSONLexerBase.scanFieldFloat(cArr);
                                objTrim = (fScanFieldFloat == 0.0f && jSONLexerBase.matchStat == 5) ? str4 : Float.valueOf(fScanFieldFloat);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == Double.TYPE || r10 == Double.class) {
                                double dScanFieldDouble = jSONLexerBase.scanFieldDouble(cArr);
                                objTrim = (dScanFieldDouble == 0.0d && jSONLexerBase.matchStat == 5) ? str4 : Double.valueOf(dScanFieldDouble);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10.isEnum() && (defaultJSONParser2.getConfig().getDeserializer(r10) instanceof EnumDeserializer) && (annotation == null || annotation.deserializeUsing() == Void.class)) {
                                if (defaultFieldDeserializer instanceof DefaultFieldDeserializer) {
                                    objTrim = scanEnum(jSONLexerBase, cArr, defaultFieldDeserializer.fieldValueDeserilizer);
                                    if (jSONLexerBase.matchStat > 0) {
                                        z2 = true;
                                        z3 = true;
                                        if (z2) {
                                        }
                                        if (objCreateInstance == null) {
                                        }
                                    } else if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                }
                                z2 = false;
                                z3 = false;
                                if (z2) {
                                }
                                if (objCreateInstance == null) {
                                }
                            } else if (r10 == int[].class) {
                                objTrim = jSONLexerBase.scanFieldIntArray(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == float[].class) {
                                objTrim = jSONLexerBase.scanFieldFloatArray(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else if (r10 == float[][].class) {
                                objTrim = jSONLexerBase.scanFieldFloatArray2(cArr);
                                if (jSONLexerBase.matchStat > 0) {
                                    z2 = true;
                                    z3 = true;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                } else {
                                    if (jSONLexerBase.matchStat == -2) {
                                        iArr2 = iArr3;
                                        i4++;
                                        parseContext3 = r10;
                                        str2 = str4;
                                        parseContext2 = parseContext3;
                                        i3 = i5 + 1;
                                        type2 = type;
                                        str4 = str2;
                                        i2 = i4;
                                        i7 = 16;
                                    }
                                    z2 = false;
                                    z3 = false;
                                    if (z2) {
                                    }
                                    if (objCreateInstance == null) {
                                    }
                                }
                            } else {
                                r102 = r10;
                                if (jSONLexerBase.matchField(cArr)) {
                                }
                                iArr2 = iArr3;
                                parseContext3 = r102;
                                str2 = str4;
                                parseContext2 = parseContext3;
                                i3 = i5 + 1;
                                type2 = type;
                                str4 = str2;
                                i2 = i4;
                                i7 = 16;
                            }
                            if (parseContext5 != null) {
                                parseContext5.object = objNewInstance;
                            }
                            defaultJSONParser2.setContext(parseContext6);
                            throw th;
                        }
                        i4 = i2;
                        i5 = i3;
                        objTrim = str4;
                        z2 = true;
                        z3 = false;
                        if (z2) {
                        }
                        if (objCreateInstance == null) {
                        }
                        if (parseContext5 != null) {
                        }
                        defaultJSONParser2.setContext(parseContext6);
                        throw th;
                    }
                    i4 = i2;
                    i5 = i3;
                    objTrim = str4;
                    z2 = false;
                    z3 = false;
                    if (z2) {
                    }
                    if (objCreateInstance == null) {
                    }
                    if (parseContext5 != null) {
                    }
                    defaultJSONParser2.setContext(parseContext6);
                    throw th;
                }
                iArr3 = iArr2;
                obj4 = obj6;
                obj3 = r112;
            }
            z = false;
            r10 = obj4;
            defaultFieldDeserializer = obj3;
            if (defaultFieldDeserializer == 0) {
            }
            objTrim = str4;
            z2 = false;
            z3 = false;
            if (z2) {
            }
            if (objCreateInstance == null) {
            }
            if (parseContext5 != null) {
            }
            defaultJSONParser2.setContext(parseContext6);
            throw th;
        }
        objNewInstance = (T) obj5;
        context = parseContext4;
        if (objNewInstance == null) {
            if (map2 == null) {
                T t6 = (T) createInstance(defaultJSONParser, type);
                if (context == null) {
                    context = defaultJSONParser2.setContext(parseContext6, t6, obj7);
                }
                if (context != null) {
                    context.object = t6;
                }
                defaultJSONParser2.setContext(parseContext6);
                return t6;
            }
            String[] strArr = this.beanInfo.creatorConstructorParameters;
            if (strArr != null) {
                objArr = new Object[strArr.length];
                for (int i13 = 0; i13 < strArr.length; i13++) {
                    Object objRemove = map2.remove(strArr[i13]);
                    if (objRemove == null) {
                        Type type3 = this.beanInfo.creatorConstructorParameterTypes[i13];
                        FieldInfo fieldInfo2 = this.beanInfo.fields[i13];
                        if (type3 == Byte.TYPE) {
                            objRemove = (byte) 0;
                        } else if (type3 == Short.TYPE) {
                            objRemove = (short) 0;
                        } else if (type3 == Integer.TYPE) {
                            objRemove = 0;
                        } else if (type3 == Long.TYPE) {
                            objRemove = 0L;
                        } else if (type3 == Float.TYPE) {
                            objRemove = Float.valueOf(0.0f);
                        } else if (type3 == Double.TYPE) {
                            objRemove = Double.valueOf(0.0d);
                        } else if (type3 == Boolean.TYPE) {
                            objRemove = Boolean.FALSE;
                        } else if (type3 == String.class && (fieldInfo2.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                            objRemove = "";
                        }
                    } else if (this.beanInfo.creatorConstructorParameterTypes != null && i13 < this.beanInfo.creatorConstructorParameterTypes.length) {
                        Type type4 = this.beanInfo.creatorConstructorParameterTypes[i13];
                        if (type4 instanceof Class) {
                            Class cls5 = (Class) type4;
                            if (!cls5.isInstance(objRemove) && (objRemove instanceof List)) {
                                List list = (List) objRemove;
                                if (list.size() == 1 && cls5.isInstance(list.get(0))) {
                                    objRemove = list.get(0);
                                }
                            }
                        }
                    }
                    objArr[i13] = objRemove;
                }
            } else {
                FieldInfo[] fieldInfoArr = this.beanInfo.fields;
                int length = fieldInfoArr.length;
                Object[] objArr2 = new Object[length];
                for (int i14 = 0; i14 < length; i14++) {
                    FieldInfo fieldInfo3 = fieldInfoArr[i14];
                    Object objValueOf = map2.get(fieldInfo3.name);
                    if (objValueOf == null) {
                        Type type5 = fieldInfo3.fieldType;
                        if (type5 == Byte.TYPE) {
                            objValueOf = (byte) 0;
                        } else if (type5 == Short.TYPE) {
                            objValueOf = (short) 0;
                        } else if (type5 == Integer.TYPE) {
                            objValueOf = 0;
                        } else if (type5 == Long.TYPE) {
                            objValueOf = 0L;
                        } else if (type5 == Float.TYPE) {
                            objValueOf = Float.valueOf(0.0f);
                        } else if (type5 == Double.TYPE) {
                            objValueOf = Double.valueOf(0.0d);
                        } else if (type5 == Boolean.TYPE) {
                            objValueOf = Boolean.FALSE;
                        } else if (type5 == String.class && (fieldInfo3.parserFeatures & Feature.InitStringFieldAsEmpty.mask) != 0) {
                            objValueOf = "";
                        }
                    }
                    objArr2[i14] = objValueOf;
                }
                objArr = objArr2;
            }
            if (this.beanInfo.creatorConstructor != null) {
                if (this.beanInfo.f3025kotlin) {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= objArr.length) {
                            break;
                        }
                        if (objArr[i15] != null || this.beanInfo.fields == null || i15 >= this.beanInfo.fields.length) {
                            try {
                                i15++;
                                str4 = null;
                            } catch (Exception e2) {
                                throw new JSONException("create instance error, " + strArr + ", " + this.beanInfo.creatorConstructor.toGenericString(), e2);
                            }
                        } else {
                            if (this.beanInfo.fields[i15].fieldClass != String.class || this.beanInfo.kotlinDefaultConstructor == null) {
                                break;
                            }
                            objNewInstance = (T) this.beanInfo.kotlinDefaultConstructor.newInstance(str4);
                            for (int i16 = 0; i16 < objArr.length; i16++) {
                                Object obj11 = objArr[i16];
                                if (obj11 != null && this.beanInfo.fields != null && i16 < this.beanInfo.fields.length) {
                                    this.beanInfo.fields[i16].set(objNewInstance, obj11);
                                }
                            }
                        }
                    }
                    objNewInstance = this.beanInfo.creatorConstructor.newInstance(objArr);
                    if (strArr != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            FieldDeserializer fieldDeserializer = getFieldDeserializer((String) entry.getKey());
                            if (fieldDeserializer != null) {
                                fieldDeserializer.setValue(objNewInstance, entry.getValue());
                            }
                        }
                    }
                } else {
                    objNewInstance = this.beanInfo.creatorConstructor.newInstance(objArr);
                    if (strArr != null) {
                    }
                }
            } else if (this.beanInfo.factoryMethod != null) {
                try {
                    objNewInstance = (T) this.beanInfo.factoryMethod.invoke(null, objArr);
                } catch (Exception e3) {
                    throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e3);
                }
            }
            if (context != null) {
                context.object = objNewInstance;
            }
        }
        Method method = this.beanInfo.buildMethod;
        if (method == null) {
            if (context != null) {
                context.object = objNewInstance;
            }
            defaultJSONParser2.setContext(parseContext6);
            return (T) objNewInstance;
        }
        try {
            T t7 = (T) method.invoke(objNewInstance, null);
            if (context != null) {
                context.object = objNewInstance;
            }
            defaultJSONParser2.setContext(parseContext6);
            return t7;
        } catch (Exception e4) {
            throw new JSONException("build object error", e4);
        }
    }

    protected Enum scanEnum(JSONLexerBase jSONLexerBase, char[] cArr, ObjectDeserializer objectDeserializer) {
        EnumDeserializer enumDeserializer = objectDeserializer instanceof EnumDeserializer ? (EnumDeserializer) objectDeserializer : null;
        if (enumDeserializer == null) {
            jSONLexerBase.matchStat = -1;
            return null;
        }
        long jScanEnumSymbol = jSONLexerBase.scanEnumSymbol(cArr);
        if (jSONLexerBase.matchStat <= 0) {
            return null;
        }
        Enum enumByHashCode = enumDeserializer.getEnumByHashCode(jScanEnumSymbol);
        if (enumByHashCode == null) {
            if (jScanEnumSymbol == TypeUtils.fnv1a_64_magic_hashcode) {
                return null;
            }
            if (jSONLexerBase.isEnabled(Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException("not match enum value, " + enumDeserializer.enumClass);
            }
        }
        return enumByHashCode;
    }

    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map) {
        return parseField(defaultJSONParser, str, obj, type, map, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0110  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean parseField(DefaultJSONParser defaultJSONParser, String str, Object obj, Type type, Map<String, Object> map, int[] iArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        FieldDeserializer fieldDeserializer;
        FieldDeserializer fieldDeserializer2;
        ?? r17;
        FieldDeserializer fieldDeserializer3;
        FieldDeserializer fieldDeserializer4;
        String str2;
        String str3;
        JSONLexer jSONLexer = defaultJSONParser.lexer;
        int i = Feature.DisableFieldSmartMatch.mask;
        int i2 = Feature.InitStringFieldAsEmpty.mask;
        if (jSONLexer.isEnabled(i) || (i & this.beanInfo.parserFeatures) != 0) {
            fieldDeserializer = getFieldDeserializer(str);
        } else if (jSONLexer.isEnabled(i2) || (this.beanInfo.parserFeatures & i2) != 0) {
            fieldDeserializer = smartMatch(str);
        } else {
            fieldDeserializer = smartMatch(str, iArr);
        }
        int i3 = Feature.SupportNonPublicField.mask;
        if (fieldDeserializer == null && (jSONLexer.isEnabled(i3) || (i3 & this.beanInfo.parserFeatures) != 0)) {
            if (this.extraFieldDeserializers == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                for (Class<?> superclass = this.clazz; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i4 = 0;
                    while (i4 < length) {
                        Field field = declaredFields[i4];
                        String name = field.getName();
                        if (getFieldDeserializer(name) != null) {
                            fieldDeserializer4 = fieldDeserializer;
                        } else {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                fieldDeserializer4 = fieldDeserializer;
                                JSONField jSONField = (JSONField) TypeUtils.getAnnotation(field, JSONField.class);
                                if (jSONField != null) {
                                    String strName = jSONField.name();
                                    str2 = name;
                                    if (!"".equals(strName)) {
                                        str3 = strName;
                                    }
                                    concurrentHashMap.put(str3, field);
                                } else {
                                    str2 = name;
                                }
                                str3 = str2;
                                concurrentHashMap.put(str3, field);
                            }
                        }
                        i4++;
                        fieldDeserializer = fieldDeserializer4;
                    }
                }
                fieldDeserializer2 = fieldDeserializer;
                this.extraFieldDeserializers = concurrentHashMap;
            } else {
                fieldDeserializer2 = fieldDeserializer;
            }
            Object obj2 = this.extraFieldDeserializers.get(str);
            if (obj2 != null) {
                if (obj2 instanceof FieldDeserializer) {
                    fieldDeserializer3 = (FieldDeserializer) obj2;
                    r17 = 1;
                } else {
                    Field field2 = (Field) obj2;
                    field2.setAccessible(true);
                    r17 = 1;
                    DefaultFieldDeserializer defaultFieldDeserializer = new DefaultFieldDeserializer(defaultJSONParser.getConfig(), this.clazz, new FieldInfo(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                    this.extraFieldDeserializers.put(str, defaultFieldDeserializer);
                    fieldDeserializer3 = defaultFieldDeserializer;
                }
            }
            if (fieldDeserializer3 != null) {
                if (!jSONLexer.isEnabled(Feature.IgnoreNotMatch)) {
                    throw new JSONException("setter not found, class " + this.clazz.getName() + ", property " + str);
                }
                int i5 = 0;
                int i6 = -1;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i5 >= fieldDeserializerArr.length) {
                        break;
                    }
                    FieldDeserializer fieldDeserializer5 = fieldDeserializerArr[i5];
                    FieldInfo fieldInfo = fieldDeserializer5.fieldInfo;
                    if (fieldInfo.unwrapped && (fieldDeserializer5 instanceof DefaultFieldDeserializer)) {
                        if (fieldInfo.field != null) {
                            DefaultFieldDeserializer defaultFieldDeserializer2 = (DefaultFieldDeserializer) fieldDeserializer5;
                            ObjectDeserializer fieldValueDeserilizer = defaultFieldDeserializer2.getFieldValueDeserilizer(defaultJSONParser.getConfig());
                            if (fieldValueDeserilizer instanceof JavaBeanDeserializer) {
                                FieldDeserializer fieldDeserializer6 = ((JavaBeanDeserializer) fieldValueDeserilizer).getFieldDeserializer(str);
                                if (fieldDeserializer6 != null) {
                                    try {
                                        Object objCreateInstance = fieldInfo.field.get(obj);
                                        if (objCreateInstance == null) {
                                            objCreateInstance = ((JavaBeanDeserializer) fieldValueDeserilizer).createInstance(defaultJSONParser, fieldInfo.fieldType);
                                            fieldDeserializer5.setValue(obj, objCreateInstance);
                                        }
                                        jSONLexer.nextTokenWithColon(defaultFieldDeserializer2.getFastMatchToken());
                                        fieldDeserializer6.parseField(defaultJSONParser, objCreateInstance, type, map);
                                        i6 = i5;
                                    } catch (Exception e) {
                                        throw new JSONException("parse unwrapped field error.", e);
                                    }
                                } else {
                                    continue;
                                }
                            } else if (fieldValueDeserilizer instanceof MapDeserializer) {
                                MapDeserializer mapDeserializer = (MapDeserializer) fieldValueDeserilizer;
                                try {
                                    Map<Object, Object> mapCreateMap = (Map) fieldInfo.field.get(obj);
                                    if (mapCreateMap == null) {
                                        mapCreateMap = mapDeserializer.createMap(fieldInfo.fieldType);
                                        fieldDeserializer5.setValue(obj, mapCreateMap);
                                    }
                                    jSONLexer.nextTokenWithColon();
                                    mapCreateMap.put(str, defaultJSONParser.parse(str));
                                    i6 = i5;
                                } catch (Exception e2) {
                                    throw new JSONException("parse unwrapped field error.", e2);
                                }
                            } else {
                                continue;
                            }
                        } else if (fieldInfo.method.getParameterTypes().length == 2) {
                            jSONLexer.nextTokenWithColon();
                            Object obj3 = defaultJSONParser.parse(str);
                            try {
                                Method method = fieldInfo.method;
                                Object[] objArr = new Object[2];
                                objArr[0] = str;
                                objArr[r17] = obj3;
                                method.invoke(obj, objArr);
                                i6 = i5;
                            } catch (Exception e3) {
                                throw new JSONException("parse unwrapped field error.", e3);
                            }
                        } else {
                            continue;
                        }
                    }
                    i5++;
                }
                if (i6 == -1) {
                    defaultJSONParser.parseExtra(obj, str);
                    return false;
                }
                if (iArr != null) {
                    int i7 = i6 / 32;
                    iArr[i7] = iArr[i7] | (r17 << (i6 % 32));
                }
                return r17;
            }
            int i8 = 0;
            while (true) {
                FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                if (i8 >= fieldDeserializerArr2.length) {
                    i8 = -1;
                    break;
                }
                if (fieldDeserializerArr2[i8] == fieldDeserializer3) {
                    break;
                }
                i8++;
            }
            if (i8 != -1 && iArr != null && str.startsWith("_") && isSetFlag(i8, iArr)) {
                defaultJSONParser.parseExtra(obj, str);
                return false;
            }
            jSONLexer.nextTokenWithColon(fieldDeserializer3.getFastMatchToken());
            fieldDeserializer3.parseField(defaultJSONParser, obj, type, map);
            if (iArr != null) {
                int i9 = i8 / 32;
                iArr[i9] = iArr[i9] | (r17 << (i8 % 32));
            }
            return r17;
        }
        fieldDeserializer2 = fieldDeserializer;
        r17 = 1;
        fieldDeserializer3 = fieldDeserializer2;
        if (fieldDeserializer3 != null) {
        }
    }

    public FieldDeserializer smartMatch(String str) {
        return smartMatch(str, null);
    }

    public FieldDeserializer smartMatch(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        FieldDeserializer fieldDeserializer = getFieldDeserializer(str, iArr);
        if (fieldDeserializer == null) {
            int i = 0;
            if (this.smartMatchHashArray == null) {
                long[] jArr = new long[this.sortedFieldDeserializers.length];
                int i2 = 0;
                while (true) {
                    FieldDeserializer[] fieldDeserializerArr = this.sortedFieldDeserializers;
                    if (i2 >= fieldDeserializerArr.length) {
                        break;
                    }
                    jArr[i2] = fieldDeserializerArr[i2].fieldInfo.nameHashCode;
                    i2++;
                }
                Arrays.sort(jArr);
                this.smartMatchHashArray = jArr;
            }
            int iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_lower(str));
            if (iBinarySearch < 0) {
                iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str));
            }
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.smartMatchHashArray, TypeUtils.fnv1a_64_extract(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.smartMatchHashArrayMapping == null) {
                    short[] sArr = new short[this.smartMatchHashArray.length];
                    Arrays.fill(sArr, (short) -1);
                    while (true) {
                        FieldDeserializer[] fieldDeserializerArr2 = this.sortedFieldDeserializers;
                        if (i >= fieldDeserializerArr2.length) {
                            break;
                        }
                        int iBinarySearch2 = Arrays.binarySearch(this.smartMatchHashArray, fieldDeserializerArr2[i].fieldInfo.nameHashCode);
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i;
                        }
                        i++;
                    }
                    this.smartMatchHashArrayMapping = sArr;
                }
                short s = this.smartMatchHashArrayMapping[iBinarySearch];
                if (s != -1 && !isSetFlag(s, iArr)) {
                    fieldDeserializer = this.sortedFieldDeserializers[s];
                }
            }
            if (fieldDeserializer != null) {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                if ((fieldInfo.parserFeatures & Feature.DisableFieldSmartMatch.mask) != 0) {
                    return null;
                }
                Class<?> cls = fieldInfo.fieldClass;
                if (zStartsWith && cls != Boolean.TYPE && cls != Boolean.class) {
                    return null;
                }
            }
        }
        return fieldDeserializer;
    }

    private Object createFactoryInstance(ParserConfig parserConfig, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        return this.beanInfo.factoryMethod.invoke(null, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object createInstance(Map<String, Object> map, ParserConfig parserConfig) throws IllegalAccessException, InstantiationException, ArrayIndexOutOfBoundsException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        Integer num;
        Object objCast;
        float f;
        double d;
        if (this.beanInfo.creatorConstructor == null && this.beanInfo.factoryMethod == null) {
            Object objCreateInstance = createInstance((DefaultJSONParser) null, this.clazz);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                FieldDeserializer fieldDeserializerSmartMatch = smartMatch(key);
                if (fieldDeserializerSmartMatch != null) {
                    FieldInfo fieldInfo = fieldDeserializerSmartMatch.fieldInfo;
                    Field field = fieldDeserializerSmartMatch.fieldInfo.field;
                    Type type = fieldInfo.fieldType;
                    Class<?> cls = fieldInfo.fieldClass;
                    JSONField annotation = fieldInfo.getAnnotation();
                    if (fieldInfo.declaringClass != null && (!cls.isInstance(value) || (annotation != null && annotation.deserializeUsing() != Void.class))) {
                        if (value instanceof String) {
                            String jSONString = (String) value;
                            if (!JSONValidator.from(jSONString).validate()) {
                                jSONString = JSON.toJSONString(value);
                            }
                            fieldDeserializerSmartMatch.parseField(new DefaultJSONParser(jSONString), objCreateInstance, type, null);
                        }
                    } else {
                        if (field != null && fieldInfo.method == null) {
                            Class<?> type2 = field.getType();
                            if (type2 == Boolean.TYPE) {
                                if (value == Boolean.FALSE) {
                                    field.setBoolean(objCreateInstance, false);
                                } else if (value == Boolean.TRUE) {
                                    field.setBoolean(objCreateInstance, true);
                                }
                            } else if (type2 == Integer.TYPE) {
                                if (value instanceof Number) {
                                    field.setInt(objCreateInstance, ((Number) value).intValue());
                                }
                            } else if (type2 == Long.TYPE) {
                                if (value instanceof Number) {
                                    field.setLong(objCreateInstance, ((Number) value).longValue());
                                }
                            } else if (type2 == Float.TYPE) {
                                if (value instanceof Number) {
                                    field.setFloat(objCreateInstance, ((Number) value).floatValue());
                                } else if (value instanceof String) {
                                    String str = (String) value;
                                    if (str.length() <= 10) {
                                        f = TypeUtils.parseFloat(str);
                                    } else {
                                        f = Float.parseFloat(str);
                                    }
                                    field.setFloat(objCreateInstance, f);
                                }
                            } else if (type2 == Double.TYPE) {
                                if (value instanceof Number) {
                                    field.setDouble(objCreateInstance, ((Number) value).doubleValue());
                                } else if (value instanceof String) {
                                    String str2 = (String) value;
                                    if (str2.length() <= 10) {
                                        d = TypeUtils.parseDouble(str2);
                                    } else {
                                        d = Double.parseDouble(str2);
                                    }
                                    field.setDouble(objCreateInstance, d);
                                }
                            } else if (value != null && type == value.getClass()) {
                                field.set(objCreateInstance, value);
                            }
                        }
                        String str3 = fieldInfo.format;
                        if (str3 != null && type == Date.class) {
                            objCast = TypeUtils.castToDate(value, str3);
                        } else if (str3 != null && (type instanceof Class) && ((Class) type).getName().equals("java.time.LocalDateTime")) {
                            objCast = Jdk8DateCodec.castToLocalDateTime(value, str3);
                        } else if (type instanceof ParameterizedType) {
                            objCast = TypeUtils.cast(value, (ParameterizedType) type, parserConfig);
                        } else {
                            objCast = TypeUtils.cast(value, type, parserConfig);
                        }
                        fieldDeserializerSmartMatch.setValue(objCreateInstance, objCast);
                    }
                }
            }
            if (this.beanInfo.buildMethod == null) {
                return objCreateInstance;
            }
            try {
                return this.beanInfo.buildMethod.invoke(objCreateInstance, null);
            } catch (Exception e) {
                throw new JSONException("build object error", e);
            }
        }
        FieldInfo[] fieldInfoArr = this.beanInfo.fields;
        int length = fieldInfoArr.length;
        Object[] objArr = new Object[length];
        HashMap map2 = null;
        for (int i = 0; i < length; i++) {
            FieldInfo fieldInfo2 = fieldInfoArr[i];
            Object objValueOf = map.get(fieldInfo2.name);
            if (objValueOf == null) {
                Class<?> cls2 = fieldInfo2.fieldClass;
                if (cls2 == Integer.TYPE) {
                    objValueOf = 0;
                } else if (cls2 == Long.TYPE) {
                    objValueOf = 0L;
                } else if (cls2 == Short.TYPE) {
                    objValueOf = (short) 0;
                } else if (cls2 == Byte.TYPE) {
                    objValueOf = (byte) 0;
                } else if (cls2 == Float.TYPE) {
                    objValueOf = Float.valueOf(0.0f);
                } else if (cls2 == Double.TYPE) {
                    objValueOf = Double.valueOf(0.0d);
                } else if (cls2 == Character.TYPE) {
                    objValueOf = '0';
                } else if (cls2 == Boolean.TYPE) {
                    objValueOf = false;
                }
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.put(fieldInfo2.name, Integer.valueOf(i));
            }
            objArr[i] = objValueOf;
        }
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                String key2 = entry2.getKey();
                Object value2 = entry2.getValue();
                FieldDeserializer fieldDeserializerSmartMatch2 = smartMatch(key2);
                if (fieldDeserializerSmartMatch2 != null && (num = (Integer) map2.get(fieldDeserializerSmartMatch2.fieldInfo.name)) != null) {
                    objArr[num.intValue()] = value2;
                }
            }
        }
        if (this.beanInfo.creatorConstructor != null) {
            if (this.beanInfo.f3025kotlin) {
                z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    if (obj == null) {
                        if (this.beanInfo.fields != null && i2 < this.beanInfo.fields.length && this.beanInfo.fields[i2].fieldClass == String.class) {
                            z = true;
                        }
                    } else if (obj.getClass() != this.beanInfo.fields[i2].fieldClass) {
                        objArr[i2] = TypeUtils.cast(obj, (Class) this.beanInfo.fields[i2].fieldClass, parserConfig);
                    }
                }
            } else {
                z = false;
            }
            if (z && this.beanInfo.kotlinDefaultConstructor != null) {
                try {
                    Object objNewInstance = this.beanInfo.kotlinDefaultConstructor.newInstance(null);
                    for (int i3 = 0; i3 < length; i3++) {
                        Object obj2 = objArr[i3];
                        if (obj2 != null && this.beanInfo.fields != null && i3 < this.beanInfo.fields.length) {
                            this.beanInfo.fields[i3].set(objNewInstance, obj2);
                        }
                    }
                    return objNewInstance;
                } catch (Exception e2) {
                    throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e2);
                }
            }
            try {
                return this.beanInfo.creatorConstructor.newInstance(objArr);
            } catch (Exception e3) {
                throw new JSONException("create instance error, " + this.beanInfo.creatorConstructor.toGenericString(), e3);
            }
        }
        if (this.beanInfo.factoryMethod == null) {
            return null;
        }
        try {
            return this.beanInfo.factoryMethod.invoke(null, objArr);
        } catch (Exception e4) {
            throw new JSONException("create factory method error, " + this.beanInfo.factoryMethod.toString(), e4);
        }
    }

    public Type getFieldType(int i) {
        return this.sortedFieldDeserializers[i].fieldInfo.fieldType;
    }

    protected Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i) {
        return parseRest(defaultJSONParser, type, obj, obj2, i, new int[0]);
    }

    protected Object parseRest(DefaultJSONParser defaultJSONParser, Type type, Object obj, Object obj2, int i, int[] iArr) {
        return deserialze(defaultJSONParser, type, obj, obj2, i, iArr);
    }

    protected static JavaBeanDeserializer getSeeAlso(ParserConfig parserConfig, JavaBeanInfo javaBeanInfo, String str) {
        if (javaBeanInfo.jsonType == null) {
            return null;
        }
        for (Class<?> cls : javaBeanInfo.jsonType.seeAlso()) {
            ObjectDeserializer deserializer = parserConfig.getDeserializer(cls);
            if (deserializer instanceof JavaBeanDeserializer) {
                JavaBeanDeserializer javaBeanDeserializer = (JavaBeanDeserializer) deserializer;
                JavaBeanInfo javaBeanInfo2 = javaBeanDeserializer.beanInfo;
                if (javaBeanInfo2.typeName.equals(str)) {
                    return javaBeanDeserializer;
                }
                JavaBeanDeserializer seeAlso = getSeeAlso(parserConfig, javaBeanInfo2, str);
                if (seeAlso != null) {
                    return seeAlso;
                }
            }
        }
        return null;
    }

    protected static void parseArray(Collection collection, ObjectDeserializer objectDeserializer, DefaultJSONParser defaultJSONParser, Type type, Object obj) {
        JSONLexerBase jSONLexerBase = (JSONLexerBase) defaultJSONParser.lexer;
        int i = jSONLexerBase.token();
        if (i == 8) {
            jSONLexerBase.nextToken(16);
            jSONLexerBase.token();
            return;
        }
        if (i != 14) {
            defaultJSONParser.throwException(i);
        }
        if (jSONLexerBase.getCurrent() == '[') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(14);
        } else {
            jSONLexerBase.nextToken(14);
        }
        if (jSONLexerBase.token() == 15) {
            jSONLexerBase.nextToken();
            return;
        }
        int i2 = 0;
        while (true) {
            collection.add(objectDeserializer.deserialze(defaultJSONParser, type, Integer.valueOf(i2)));
            i2++;
            if (jSONLexerBase.token() != 16) {
                break;
            }
            if (jSONLexerBase.getCurrent() == '[') {
                jSONLexerBase.next();
                jSONLexerBase.setToken(14);
            } else {
                jSONLexerBase.nextToken(14);
            }
        }
        int i3 = jSONLexerBase.token();
        if (i3 != 15) {
            defaultJSONParser.throwException(i3);
        }
        if (jSONLexerBase.getCurrent() == ',') {
            jSONLexerBase.next();
            jSONLexerBase.setToken(16);
        } else {
            jSONLexerBase.nextToken(16);
        }
    }
}
