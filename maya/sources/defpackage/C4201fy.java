package defpackage;

import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* renamed from: fy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4201fy extends CameraManager.AvailabilityCallback {
    public final Executor a;
    public final CameraManager.AvailabilityCallback b;
    public final Object c = new Object();
    public boolean d = false;

    public C4201fy(ExecutorC3081bU1 executorC3081bU1, C7945uw c7945uw) {
        this.a = executorC3081bU1;
        this.b = c7945uw;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAccessPrioritiesChanged() {
        synchronized (this.c) {
            try {
                if (!this.d) {
                    this.a.execute(new Q9(this, 9));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        synchronized (this.c) {
            try {
                if (!this.d) {
                    this.a.execute(new RunnableC3950ey(this, str, 0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        synchronized (this.c) {
            try {
                if (!this.d) {
                    this.a.execute(new RunnableC3950ey(this, str, 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
