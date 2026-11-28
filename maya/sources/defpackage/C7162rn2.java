package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* renamed from: rn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7162rn2 implements SensorEventListener {
    public final /* synthetic */ C8162vn2 a;

    public C7162rn2(C8162vn2 c8162vn2) {
        this.a = c8162vn2;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr.length < 3) {
            return;
        }
        Float valueOf = Float.valueOf(fArr[0]);
        Float valueOf2 = Float.valueOf(sensorEvent.values[1]);
        Float valueOf3 = Float.valueOf(sensorEvent.values[2]);
        float floatValue = valueOf.floatValue();
        float floatValue2 = valueOf2.floatValue();
        float floatValue3 = valueOf3.floatValue();
        float f = floatValue3 * floatValue3;
        float sqrt = (float) Math.sqrt(f + (floatValue2 * floatValue2) + (floatValue * floatValue));
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        if (Math.abs(sqrt - 9.81f) < this.a.e().d().O) {
            this.a.f = 0;
            return;
        }
        this.a.f++;
        if (this.a.f >= 2) {
            this.a.f = 0;
            this.a.d(EnumC0057An2.Q);
        }
    }
}
