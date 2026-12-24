package io.dcloud.p037js.camera;

import android.hardware.Camera;
import com.taobao.weex.common.Constants;
import com.taobao.weex.p022el.parse.Operators;
import io.dcloud.common.adapter.util.DeviceInfo;
import io.dcloud.common.constant.AbsoluteConst;
import io.dcloud.common.util.JSONUtil;
import io.dcloud.common.util.PdrUtil;
import io.dcloud.common.util.StringUtil;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.js.camera.a */
/* loaded from: classes2.dex */
class C1730a {

    /* renamed from: e */
    protected static int f1462e = 501;

    /* renamed from: f */
    protected static int f1463f = 502;

    /* renamed from: g */
    protected static int f1464g = 5011;

    /* renamed from: a */
    List f1465a = null;

    /* renamed from: b */
    List f1466b = null;

    /* renamed from: c */
    List f1467c = null;

    /* renamed from: d */
    int f1468d;

    /* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
    /* renamed from: io.dcloud.js.camera.a$a */
    static class a {

        /* renamed from: a */
        String f1469a;

        /* renamed from: b */
        String f1470b;

        /* renamed from: c */
        String f1471c;

        /* renamed from: d */
        int f1472d;

        /* renamed from: e */
        boolean f1473e = true;

        /* renamed from: f */
        int f1474f = 0;

        /* renamed from: g */
        JSONObject f1475g = null;

        /* renamed from: h */
        boolean f1476h = false;

        a() {
        }

        /* renamed from: a */
        public String m1591a() {
            return this.f1469a;
        }

        /* renamed from: b */
        public int m1592b() {
            return this.f1474f;
        }
    }

    C1730a(int i) {
        this.f1468d = i;
    }

    /* renamed from: d */
    private String[] m1587d() {
        List list = this.f1466b;
        String[] strArrM1584a = list != null ? m1584a(list) : null;
        return strArrM1584a == null ? new String[]{"['jpg']", "['mp4']"} : strArrM1584a;
    }

    /* renamed from: a */
    protected String m1589a() {
        String[] strArrM1587d = m1587d();
        return StringUtil.format("(function(){return{supportedImageResolutions : %s,supportedVideoResolutions : %s,supportedImageFormats : %s,supportedVideoFormats : %s};})();", m1586c(), m1588e(), strArrM1587d[0], strArrM1587d[1]);
    }

    /* renamed from: b */
    public void m1590b() {
        Camera cameraOpen;
        try {
            if (this.f1468d != 2 || DeviceInfo.sDeviceSdkVer < 9) {
                cameraOpen = null;
            } else {
                for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    Camera.getCameraInfo(i, cameraInfo);
                    if (cameraInfo.facing == 1) {
                        cameraOpen = Camera.open(i);
                        break;
                    }
                }
                cameraOpen = null;
            }
            if (cameraOpen == null) {
                cameraOpen = Camera.open();
            }
            if (DeviceInfo.sDeviceSdkVer >= 11) {
                this.f1465a = cameraOpen.getParameters().getSupportedVideoSizes();
            }
            this.f1467c = cameraOpen.getParameters().getSupportedPictureSizes();
            if (DeviceInfo.sDeviceSdkVer >= 8) {
                this.f1466b = cameraOpen.getParameters().getSupportedPictureFormats();
            }
            cameraOpen.release();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private String m1586c() {
        List list = this.f1467c;
        return list != null ? m1585b(list) : "[]";
    }

    /* renamed from: e */
    private String m1588e() {
        List list = this.f1465a;
        return (list == null || DeviceInfo.sDeviceSdkVer < 11) ? "[]" : m1585b(list);
    }

    /* renamed from: a */
    private String[] m1584a(List list) {
        return new String[]{"['jpg']", "['mp4']"};
    }

    /* renamed from: a */
    static a m1583a(String str, boolean z) {
        JSONObject jSONObject;
        a aVar = new a();
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            aVar.f1470b = JSONUtil.getString(jSONObject, "resolution");
            String string = JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_FILENAME);
            JSONUtil.getString(jSONObject, AbsoluteConst.JSON_KEY_FORMAT);
            String str2 = z ? "jpg" : "mp4";
            aVar.f1471c = str2;
            aVar.f1469a = PdrUtil.getDefaultPrivateDocPath(string, str2);
            aVar.f1472d = JSONUtil.getInt(jSONObject, "index");
            if (jSONObject != null && jSONObject.has("optimize")) {
                aVar.f1473e = JSONUtil.getBoolean(jSONObject, "optimize");
            }
            if (jSONObject != null && jSONObject.has("videoMaximumDuration")) {
                aVar.f1474f = JSONUtil.getInt(jSONObject, "videoMaximumDuration");
            }
            if (jSONObject != null && jSONObject.has("crop")) {
                aVar.f1475g = jSONObject.optJSONObject("crop");
            }
            if (!z) {
                if (jSONObject != null && jSONObject.has("videoCompress")) {
                    aVar.f1476h = jSONObject.optBoolean("videoCompress", false);
                }
            } else if (jSONObject != null && jSONObject.has("sizeType")) {
                String strOptString = jSONObject.optString("sizeType");
                if (strOptString.contains(Constants.Value.ORIGINAL) && strOptString.contains("compressed")) {
                    aVar.f1476h = true;
                } else {
                    aVar.f1476h = !strOptString.contains(Constants.Value.ORIGINAL);
                }
            }
        }
        return aVar;
    }

    /* renamed from: b */
    private String m1585b(List list) {
        int size = list.size();
        if (size <= 1) {
            return "[]";
        }
        StringBuffer stringBuffer = new StringBuffer(Operators.ARRAY_START_STR);
        for (int i = 0; i < size; i++) {
            stringBuffer.append("'" + ((Camera.Size) list.get(i)).width + "*" + ((Camera.Size) list.get(i)).height + "'");
            if (i != size - 1) {
                stringBuffer.append(",");
            }
        }
        stringBuffer.append(Operators.ARRAY_END_STR);
        return stringBuffer.toString();
    }
}
