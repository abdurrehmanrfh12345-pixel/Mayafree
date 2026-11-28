package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* renamed from: hy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4703hy extends WW {
    public static boolean y(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            return (!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName());
        }
        return false;
    }

    @Override // defpackage.WW
    public CameraCharacteristics k(String str) {
        try {
            return super.k(str);
        } catch (RuntimeException e) {
            if (y(e)) {
                throw new C2944ax(e);
            }
            throw e;
        }
    }

    @Override // defpackage.WW
    public void t(String str, Executor executor, CameraDevice.StateCallback stateCallback) {
        try {
            ((CameraManager) this.O).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw new C2944ax(e);
        } catch (IllegalArgumentException e2) {
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (!y(e4)) {
                throw e4;
            }
            throw new C2944ax(e4);
        }
    }

    @Override // defpackage.WW
    public final void v(ExecutorC3081bU1 executorC3081bU1, C7945uw c7945uw) {
        ((CameraManager) this.O).registerAvailabilityCallback(executorC3081bU1, c7945uw);
    }

    @Override // defpackage.WW
    public final void x(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.O).unregisterAvailabilityCallback(availabilityCallback);
    }
}
