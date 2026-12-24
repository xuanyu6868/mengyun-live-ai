package io.dcloud.feature.sensor;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.adapter.util.Logger;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.feature.sensor.a */
/* loaded from: classes.dex */
public class C1598a implements SensorEventListener {

    /* renamed from: a */
    String f1120a;

    /* renamed from: b */
    IWebview f1121b;

    /* renamed from: c */
    C1599b f1122c;

    C1598a(C1599b c1599b, IWebview iWebview, String str) {
        this.f1122c = c1599b;
        this.f1120a = str;
        this.f1121b = iWebview;
    }

    /* renamed from: a */
    void m1376a(float f, float f2, float f3) {
        Deprecated_JSUtil.excCallbackSuccess(this.f1121b, this.f1120a, String.format(Locale.ENGLISH, "{x:%f,y:%f,z:%f}", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)), true, true);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            if (fArr != null) {
                m1376a(fArr[0], fArr[1], fArr[2]);
            } else {
                m1377a(0, "NO Accelerometer Message");
            }
            Logger.m894d("accelerometer", "accelerometer-   x= " + fArr[0] + ";y=" + fArr[1] + ";z=" + fArr[2] + " at " + this.f1121b);
        }
    }

    /* renamed from: a */
    void m1377a(int i, String str) {
        this.f1122c.m1380a(this.f1121b);
        Deprecated_JSUtil.excCallbackError(this.f1121b, this.f1120a, DOMException.toJSON(i, str), true);
    }
}
