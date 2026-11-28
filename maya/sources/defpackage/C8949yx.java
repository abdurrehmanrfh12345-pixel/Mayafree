package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* renamed from: yx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8949yx extends CameraDevice.StateCallback {
    public final CameraDevice.StateCallback a;
    public final Executor b;

    public C8949yx(Executor executor, CameraDevice.StateCallback stateCallback) {
        this.b = executor;
        this.a = stateCallback;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.b.execute(new RunnableC8699xx(this, cameraDevice, 0));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.b.execute(new RunnableC8699xx(this, cameraDevice, 1));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        this.b.execute(new RunnableC0594Fs(this, cameraDevice, i, 2));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.b.execute(new RunnableC8699xx(this, cameraDevice, 2));
    }
}
