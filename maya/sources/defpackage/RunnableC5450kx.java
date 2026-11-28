package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* renamed from: kx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC5450kx implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C5700lx O;
    public final /* synthetic */ CameraCaptureSession P;

    public /* synthetic */ RunnableC5450kx(C5700lx c5700lx, CameraCaptureSession cameraCaptureSession, int i) {
        this.N = i;
        this.O = c5700lx;
        this.P = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.a.onActive(this.P);
                return;
            case 1:
                this.O.a.onClosed(this.P);
                return;
            case 2:
                AbstractC5374ke.b(this.O.a, this.P);
                return;
            case 3:
                this.O.a.onConfigured(this.P);
                return;
            case 4:
                this.O.a.onReady(this.P);
                return;
            default:
                this.O.a.onConfigureFailed(this.P);
                return;
        }
    }
}
