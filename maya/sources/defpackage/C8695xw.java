package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: xw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8695xw extends CameraDevice.StateCallback {
    public final Executor a;
    public final ScheduledExecutorService b;
    public RunnableC8445ww c;
    public ScheduledFuture d;
    public final T72 e = new T72(this);
    public final /* synthetic */ C8945yw f;

    public C8695xw(C8945yw c8945yw, ExecutorC3081bU1 executorC3081bU1, ScheduledExecutorServiceC3653dm0 scheduledExecutorServiceC3653dm0) {
        this.f = c8945yw;
        this.a = executorC3081bU1;
        this.b = scheduledExecutorServiceC3653dm0;
    }

    public final boolean a() {
        if (this.d == null) {
            return false;
        }
        Objects.toString(this.c);
        this.f.toString();
        this.c.O = true;
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b() {
        AbstractC9082zT2.h(null, this.c == null);
        AbstractC9082zT2.h(null, this.d == null);
        T72 t72 = this.e;
        t72.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        if (t72.N == -1) {
            t72.N = uptimeMillis;
        }
        long j = uptimeMillis - t72.N;
        C8695xw c8695xw = (C8695xw) t72.O;
        long j2 = !c8695xw.c() ? ModuleDescriptor.MODULE_VERSION : 1800000;
        C8945yw c8945yw = this.f;
        if (j >= j2) {
            t72.N = -1L;
            c8695xw.c();
            c8945yw.D(2, null, false);
        } else {
            this.c = new RunnableC8445ww(this, this.a);
            t72.b();
            Objects.toString(this.c);
            boolean z = c8945yw.j0;
            c8945yw.toString();
            this.d = this.b.schedule(this.c, t72.b(), TimeUnit.MILLISECONDS);
        }
    }

    public final boolean c() {
        int i;
        C8945yw c8945yw = this.f;
        return c8945yw.j0 && ((i = c8945yw.W) == 1 || i == 2);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f.toString();
        AbstractC9082zT2.h("Unexpected onClose callback on camera device: " + cameraDevice, this.f.V == null);
        int C = AbstractC8195vw.C(this.f.m0);
        if (C != 5) {
            if (C == 6) {
                C8945yw c8945yw = this.f;
                int i = c8945yw.W;
                if (i == 0) {
                    c8945yw.H(false);
                    return;
                }
                "Camera closed due to error: ".concat(C8945yw.s(i));
                c8945yw.toString();
                b();
                return;
            }
            if (C != 7) {
                throw new IllegalStateException("Camera closed while in state: ".concat(AbstractC5894mj.x(this.f.m0)));
            }
        }
        AbstractC9082zT2.h(null, this.f.v());
        this.f.r();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f.toString();
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        C8945yw c8945yw = this.f;
        c8945yw.V = cameraDevice;
        c8945yw.W = i;
        switch (AbstractC8195vw.C(c8945yw.m0)) {
            case 2:
            case 3:
            case 4:
            case 6:
                cameraDevice.getId();
                AbstractC5894mj.u(this.f.m0);
                int i2 = 3;
                AbstractC9082zT2.h("Attempt to handle open error from non open state: ".concat(AbstractC5894mj.x(this.f.m0)), this.f.m0 == 3 || this.f.m0 == 4 || this.f.m0 == 5 || this.f.m0 == 7);
                if (i != 1 && i != 2 && i != 4) {
                    cameraDevice.getId();
                    this.f.D(6, new C2121Uk(i != 3 ? 6 : 5, null), true);
                    this.f.p();
                    return;
                }
                cameraDevice.getId();
                C8945yw c8945yw2 = this.f;
                AbstractC9082zT2.h("Can only reopen camera device after error if the camera device is actually in an error state.", c8945yw2.W != 0);
                if (i == 1) {
                    i2 = 2;
                } else if (i == 2) {
                    i2 = 1;
                }
                c8945yw2.D(7, new C2121Uk(i2, null), true);
                c8945yw2.p();
                return;
            case 5:
            case 7:
                cameraDevice.getId();
                AbstractC5894mj.u(this.f.m0);
                this.f.p();
                return;
            default:
                throw new IllegalStateException("onError() should not be possible from state: ".concat(AbstractC5894mj.x(this.f.m0)));
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f.toString();
        C8945yw c8945yw = this.f;
        c8945yw.V = cameraDevice;
        c8945yw.W = 0;
        this.e.N = -1L;
        int C = AbstractC8195vw.C(c8945yw.m0);
        if (C != 2) {
            if (C != 5) {
                if (C != 6) {
                    if (C != 7) {
                        throw new IllegalStateException("onOpened() should not be possible from state: ".concat(AbstractC5894mj.x(this.f.m0)));
                    }
                }
            }
            AbstractC9082zT2.h(null, this.f.v());
            this.f.V.close();
            this.f.V = null;
            return;
        }
        this.f.C(4);
        C7203ry c7203ry = this.f.b0;
        String id = cameraDevice.getId();
        C8945yw c8945yw2 = this.f;
        if (c7203ry.d(id, c8945yw2.a0.f(c8945yw2.V.getId()))) {
            this.f.y();
        }
    }
}
