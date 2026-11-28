package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* renamed from: iz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4956iz extends AbstractC3195bx {
    public final CameraCaptureSession.CaptureCallback a;

    public C4956iz(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.a = captureCallback;
    }
}
