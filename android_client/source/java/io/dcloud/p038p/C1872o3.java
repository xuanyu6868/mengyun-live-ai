package io.dcloud.p038p;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import io.dcloud.common.DHInterface.IWebview;
import io.dcloud.common.constant.DOMException;
import io.dcloud.common.util.Deprecated_JSUtil;
import java.util.Locale;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* renamed from: io.dcloud.p.o3 */
/* loaded from: classes2.dex */
public class C1872o3 implements SensorEventListener {

    /* renamed from: a */
    String f2237a;

    /* renamed from: b */
    IWebview f2238b;

    /* renamed from: c */
    private SensorManager f2239c;

    /* renamed from: d */
    private Sensor f2240d;

    /* renamed from: e */
    private Sensor f2241e;

    /* renamed from: f */
    private Sensor f2242f;

    /* renamed from: k */
    private boolean f2247k = false;

    /* renamed from: g */
    private float[] f2243g = new float[3];

    /* renamed from: h */
    private float[] f2244h = new float[3];

    /* renamed from: i */
    private float[] f2245i = new float[3];

    /* renamed from: j */
    private float[] f2246j = new float[9];

    C1872o3(IWebview iWebview, String str) {
        this.f2237a = str;
        this.f2238b = iWebview;
        SensorManager sensorManager = (SensorManager) iWebview.getContext().getSystemService("sensor");
        this.f2239c = sensorManager;
        this.f2240d = sensorManager.getDefaultSensor(2);
        this.f2241e = this.f2239c.getDefaultSensor(1);
        this.f2242f = this.f2239c.getDefaultSensor(3);
    }

    /* renamed from: a */
    public void m2542a() {
        this.f2239c.registerListener(this, this.f2240d, 1);
        this.f2239c.registerListener(this, this.f2241e, 1);
        this.f2239c.registerListener(this, this.f2242f, 1);
    }

    /* renamed from: b */
    public void m2545b() {
        this.f2239c.unregisterListener(this);
        this.f2240d = null;
        this.f2241e = null;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type != 1) {
            if (type == 2) {
                if (this.f2247k) {
                    return;
                }
                this.f2243g = (float[]) sensorEvent.values.clone();
                return;
            } else {
                if (type != 3) {
                    return;
                }
                if (sensorEvent.values == null) {
                    m2544a(0, "NO Accelerometer Message");
                    return;
                }
                this.f2247k = true;
                m2543a(Math.round(r0[0] * 100.0f) / 100.0f, Math.round(sensorEvent.values[1] * 100.0f) / 100.0f, Math.round(sensorEvent.values[2] * 100.0f) / 100.0f);
                return;
            }
        }
        if (this.f2247k) {
            return;
        }
        float[] fArr = (float[]) sensorEvent.values.clone();
        this.f2244h = fArr;
        float[] fArr2 = this.f2243g;
        if (fArr2 == null) {
            return;
        }
        SensorManager.getRotationMatrix(this.f2246j, null, fArr, fArr2);
        SensorManager.getOrientation(this.f2246j, this.f2245i);
        if (this.f2245i == null) {
            m2544a(0, "NO Accelerometer Message");
            return;
        }
        float degrees = (float) Math.toDegrees(r8[0]);
        if (degrees < 0.0f) {
            degrees += 360.0f;
        }
        float degrees2 = (float) Math.toDegrees(this.f2245i[1]);
        float f = -((float) Math.toDegrees(this.f2245i[2]));
        if (degrees == 0.0f || degrees2 == 0.0f) {
            return;
        }
        m2543a(degrees, degrees2, f);
    }

    /* renamed from: a */
    void m2543a(float f, float f2, float f3) {
        Deprecated_JSUtil.excCallbackSuccess(this.f2238b, this.f2237a, String.format(Locale.ENGLISH, "{alpha:%f,beta:%f,gamma:%f,magneticHeading:%f,trueHeading:%f,headingAccuracy:%f}", Float.valueOf(f), Float.valueOf(-f2), Float.valueOf(-f3), Float.valueOf(f), Float.valueOf(f), Float.valueOf(0.0f)), true, true);
    }

    /* renamed from: a */
    void m2544a(int i, String str) {
        m2545b();
        Deprecated_JSUtil.excCallbackError(this.f2238b, this.f2237a, DOMException.toJSON(i, str), true);
    }
}
