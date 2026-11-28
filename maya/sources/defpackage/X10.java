package defpackage;

import android.hardware.camera2.CameraCharacteristics;

/* loaded from: classes.dex */
public abstract class X10 {
    public static V10 a(C7199rx c7199rx) {
        Long l = (Long) c7199rx.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l != null) {
            return W10.b(l.longValue());
        }
        return null;
    }
}
