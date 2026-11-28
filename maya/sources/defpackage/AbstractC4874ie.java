package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;

/* renamed from: ie, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4874ie {
    public static void a(CameraCaptureSession.StateCallback stateCallback, CameraCaptureSession cameraCaptureSession, Surface surface) {
        stateCallback.onSurfacePrepared(cameraCaptureSession, surface);
    }
}
