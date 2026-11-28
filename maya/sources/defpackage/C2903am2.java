package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* renamed from: am2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2903am2 implements SensorEventListener {
    public final C1823Rn1 a;
    public final SensorManager b;
    public final Sensor c;
    public final float[] d;
    public final float[] e;
    public float f;
    public float g;
    public boolean h;

    public C2903am2(Context context, C1823Rn1 c1823Rn1) {
        Object rk1;
        this.a = c1823Rn1;
        Sensor sensor = null;
        try {
            Object systemService = context.getSystemService("sensor");
            rk1 = systemService instanceof SensorManager ? (SensorManager) systemService : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        SensorManager sensorManager = (SensorManager) (rk1 instanceof RK1 ? null : rk1);
        this.b = sensorManager;
        if (sensorManager != null && (sensor = sensorManager.getDefaultSensor(15)) == null) {
            sensor = sensorManager.getDefaultSensor(11);
        }
        this.c = sensor;
        this.d = new float[9];
        this.e = new float[3];
        this.f = Float.NaN;
    }

    public final void a() {
        Sensor sensor;
        Object rk1;
        SensorManager sensorManager = this.b;
        if (sensorManager == null || (sensor = this.c) == null || this.h) {
            return;
        }
        try {
            rk1 = Boolean.valueOf(sensorManager.registerListener(this, sensor, 100000));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        this.h = ((Boolean) rk1).booleanValue();
    }

    public final void b() {
        if (this.h) {
            this.h = false;
            try {
                SensorManager sensorManager = this.b;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                }
            } catch (Throwable unused) {
            }
            this.f = Float.NaN;
            C1823Rn1 c1823Rn1 = this.a;
            c1823Rn1.a = 0.0f;
            c1823Rn1.b = 0.0f;
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Object rk1;
        float[] fArr = sensorEvent.values;
        if (fArr != null && fArr.length >= 3) {
            try {
                SensorManager.getRotationMatrixFromVector(this.d, fArr);
                rk1 = SensorManager.getOrientation(this.d, this.e);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (SK1.a(rk1) == null) {
                float[] fArr2 = this.e;
                float f = fArr2[1];
                float f2 = fArr2[2];
                if (Float.isNaN(this.f)) {
                    this.f = f;
                    this.g = f2;
                } else {
                    float f3 = this.f;
                    this.f = AbstractC4244g8.c(f, f3, 0.02f, f3);
                    float f4 = this.g;
                    this.g = AbstractC4244g8.c(f2, f4, 0.02f, f4);
                }
                float k = BU2.k((f2 - this.g) / 0.5f, -1.0f, 1.0f);
                float k2 = BU2.k((f - this.f) / 0.5f, -1.0f, 1.0f);
                C1823Rn1 c1823Rn1 = this.a;
                c1823Rn1.a = AbstractC4244g8.c(k, this.a.a, 0.35f, c1823Rn1.a);
                C1823Rn1 c1823Rn12 = this.a;
                c1823Rn12.b = AbstractC4244g8.c(k2, this.a.b, 0.35f, c1823Rn12.b);
            }
        }
    }
}
