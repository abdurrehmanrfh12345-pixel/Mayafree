package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: mx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5950mx extends C6527pF2 {
    @Override // defpackage.C6527pF2
    public final int a(ArrayList arrayList, Executor executor, C5946mw c5946mw) {
        return ((CameraCaptureSession) this.O).captureBurstRequests(arrayList, executor, c5946mw);
    }

    @Override // defpackage.C6527pF2
    public final int j(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.O).setSingleRepeatingRequest(captureRequest, executor, captureCallback);
    }
}
