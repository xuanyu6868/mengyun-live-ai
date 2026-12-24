package io.dcloud.p038p;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import io.dcloud.common.util.JSUtil;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.w3 */
/* loaded from: classes2.dex */
public class C1920w3 implements SensorEventListener {

    /* renamed from: a */
    SensorManager f2440a;

    /* renamed from: b */
    IWebview f2441b;

    /* renamed from: c */
    private Sensor f2442c;

    /* renamed from: d */
    String f2443d = null;

    /* renamed from: e */
    String f2444e = null;

    C1920w3(IWebview iWebview) {
        this.f2441b = iWebview;
        SensorManager sensorManager = (SensorManager) iWebview.getContext().getSystemService("sensor");
        this.f2440a = sensorManager;
        this.f2442c = sensorManager.getDefaultSensor(8);
    }

    /* renamed from: a */
    void m2818a(float f) {
        String str = this.f2443d;
        if (str != null) {
            Deprecated_JSUtil.execCallback(this.f2441b, str, String.valueOf(f), JSUtil.f931OK, true, true);
            if (this.f2444e == null) {
                m2820b();
            }
            this.f2443d = null;
        }
        String str2 = this.f2444e;
        if (str2 != null) {
            Deprecated_JSUtil.execCallback(this.f2441b, str2, String.valueOf(f), JSUtil.f931OK, true, true);
        }
    }

    /* renamed from: b */
    public void m2820b() {
        this.f2440a.unregisterListener(this);
        this.f2443d = null;
        this.f2444e = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 8) {
            float[] fArr = sensorEvent.values;
            if (fArr != null) {
                m2818a(fArr[0]);
            } else {
                m2819a(0, "NO Proximity Message");
            }
        }
    }

    /* renamed from: a */
    void m2819a(int i, String str) {
        m2820b();
        String str2 = this.f2443d;
        if (str2 != null) {
            Deprecated_JSUtil.execCallback(this.f2441b, str2, DOMException.toJSON(i, str), JSUtil.ERROR, true, true);
            if (this.f2444e == null) {
                m2820b();
            }
            this.f2443d = null;
        }
        String str3 = this.f2444e;
        if (str3 != null) {
            Deprecated_JSUtil.execCallback(this.f2441b, str3, DOMException.toJSON(i, str), JSUtil.ERROR, true, true);
        }
    }

    /* renamed from: a */
    public void m2817a() {
        this.f2440a.registerListener(this, this.f2442c, 500000);
    }
}
