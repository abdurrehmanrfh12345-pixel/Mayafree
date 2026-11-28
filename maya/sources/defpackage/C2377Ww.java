package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* renamed from: Ww, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2377Ww extends C4804iM1 {
    public static final C2641Zk V = new C2641Zk(null, "camera2.captureRequest.templateType", Integer.TYPE);
    public static final C2641Zk W = new C2641Zk(null, "camera2.cameraCaptureSession.streamUseCase", Long.TYPE);
    public static final C2641Zk X = new C2641Zk(null, "camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);
    public static final C2641Zk Y = new C2641Zk(null, "camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);
    public static final C2641Zk Z = new C2641Zk(null, "camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final C2641Zk a0 = new C2641Zk(null, "camera2.cameraEvent.callback", C0510Ex.class);
    public static final C2641Zk b0 = new C2641Zk(null, "camera2.captureRequest.tag", Object.class);
    public static final C2641Zk c0 = new C2641Zk(null, "camera2.cameraCaptureSession.physicalCameraId", String.class);

    public static C2641Zk D(CaptureRequest.Key key) {
        return new C2641Zk(key, "camera2.captureRequest.option." + key.getName(), Object.class);
    }
}
