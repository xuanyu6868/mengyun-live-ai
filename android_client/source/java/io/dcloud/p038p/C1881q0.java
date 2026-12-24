package io.dcloud.p038p;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.q0 */
/* loaded from: classes2.dex */
public class C1881q0 extends JSONObject {
    public C1881q0() {
    }

    /* renamed from: a */
    public JSONObject m2602a(String str) {
        Object objOpt = super.opt(str);
        if (objOpt instanceof JSONObject) {
            return (JSONObject) objOpt;
        }
        return null;
    }

    /* renamed from: b */
    public JSONObject m2603b(String str) {
        return m2602a(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public Object get(String str) {
        return super.get(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public boolean getBoolean(String str) {
        return super.getBoolean(str);
    }

    @Override // org.json.JSONObject
    public double getDouble(String str) {
        return super.getDouble(str);
    }

    @Override // org.json.JSONObject
    public int getInt(String str) {
        return super.getInt(str);
    }

    @Override // org.json.JSONObject
    public JSONArray getJSONArray(String str) {
        return super.getJSONArray(str);
    }

    @Override // org.json.JSONObject
    public JSONObject getJSONObject(String str) throws JSONException {
        Object obj = get(str);
        if (obj instanceof JSONObject) {
            return (JSONObject) obj;
        }
        throw m2601a(str, obj, "JSONObject");
    }

    @Override // org.json.JSONObject
    public long getLong(String str) {
        return super.getLong(str);
    }

    @Override // org.json.JSONObject
    public String getString(String str) {
        return super.getString(str);
    }

    @Override // org.json.JSONObject
    public boolean has(String str) {
        return super.has(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public boolean isNull(String str) {
        return super.isNull(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public Object opt(String str) {
        return super.opt(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public boolean optBoolean(String str) {
        return super.optBoolean(str);
    }

    @Override // org.json.JSONObject
    public double optDouble(String str) {
        return super.optDouble(str);
    }

    @Override // org.json.JSONObject
    public int optInt(String str) {
        return super.optInt(str);
    }

    @Override // org.json.JSONObject
    public JSONArray optJSONArray(String str) {
        return super.optJSONArray(str);
    }

    @Override // org.json.JSONObject
    public long optLong(String str) {
        return super.optLong(str);
    }

    @Override // org.json.JSONObject
    public String optString(String str) {
        return super.optString(str);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, boolean z) {
        return super.put(AbstractC1903t4.m2720b(str), z);
    }

    @Override // org.json.JSONObject
    public Object remove(String str) {
        return super.remove(AbstractC1903t4.m2720b(str));
    }

    @Override // org.json.JSONObject
    public JSONArray toJSONArray(JSONArray jSONArray) {
        return super.toJSONArray(jSONArray);
    }

    public C1881q0(Map map) {
        super(map);
    }

    @Override // org.json.JSONObject
    public boolean optBoolean(String str, boolean z) {
        return super.optBoolean(str, z);
    }

    @Override // org.json.JSONObject
    public double optDouble(String str, double d) {
        return super.optDouble(str, d);
    }

    @Override // org.json.JSONObject
    public int optInt(String str, int i) {
        return super.optInt(str, i);
    }

    @Override // org.json.JSONObject
    public C1881q0 optJSONObject(String str) {
        Object objOpt = opt(str);
        if (objOpt == null) {
            return null;
        }
        try {
            return new C1881q0(objOpt.toString());
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // org.json.JSONObject
    public long optLong(String str, long j) {
        return super.optLong(str, j);
    }

    @Override // org.json.JSONObject
    public String optString(String str, String str2) {
        return super.optString(str, str2);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, double d) {
        return super.put(AbstractC1903t4.m2720b(str), d);
    }

    public C1881q0(String str) {
        super(str);
    }

    /* renamed from: a */
    public static JSONException m2601a(Object obj, Object obj2, String str) throws JSONException {
        if (obj2 == null) {
            throw new JSONException("Value at " + obj + " is null.");
        }
        throw new JSONException("Value " + obj2 + " at " + obj + " of type " + obj2.getClass().getName() + " cannot be converted to " + str);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, int i) {
        return super.put(AbstractC1903t4.m2720b(str), i);
    }

    public C1881q0(JSONObject jSONObject, String[] strArr) {
        super(jSONObject, strArr);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, long j) {
        return super.put(AbstractC1903t4.m2720b(str), j);
    }

    @Override // org.json.JSONObject
    public JSONObject put(String str, Object obj) {
        return super.put(AbstractC1903t4.m2720b(str), obj);
    }
}
