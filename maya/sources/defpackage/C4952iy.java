package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* renamed from: iy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4952iy extends C4703hy {
    @Override // defpackage.C4703hy, defpackage.WW
    public final CameraCharacteristics k(String str) {
        try {
            return ((CameraManager) this.O).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw C2944ax.a(e);
        }
    }

    @Override // defpackage.C4703hy, defpackage.WW
    public final void t(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.O).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw C2944ax.a(e);
        }
    }
}
