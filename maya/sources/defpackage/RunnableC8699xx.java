package defpackage;

import android.hardware.camera2.CameraDevice;

/* renamed from: xx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC8699xx implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C8949yx O;
    public final /* synthetic */ CameraDevice P;

    public /* synthetic */ RunnableC8699xx(C8949yx c8949yx, CameraDevice cameraDevice, int i) {
        this.N = i;
        this.O = c8949yx;
        this.P = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.a.onClosed(this.P);
                return;
            case 1:
                this.O.a.onDisconnected(this.P);
                return;
            default:
                this.O.a.onOpened(this.P);
                return;
        }
    }
}
