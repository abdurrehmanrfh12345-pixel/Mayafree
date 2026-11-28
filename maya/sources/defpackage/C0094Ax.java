package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* renamed from: Ax, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0094Ax extends C9199zx {
    @Override // defpackage.C9199zx
    public final void d(C5836mU1 c5836mU1) {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) c5836mU1.a.a();
        sessionConfiguration.getClass();
        try {
            ((CameraDevice) this.a).createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw new C2944ax(e);
        }
    }
}
