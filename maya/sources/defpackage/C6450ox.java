package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: ox, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6450ox extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ C6450ox(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                return;
            case 1:
                C8626xe2 c8626xe2 = (C8626xe2) this.b;
                c8626xe2.j(cameraCaptureSession);
                c8626xe2.a(c8626xe2);
                return;
            default:
                super.onActive(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC5374ke.b((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession);
                }
                return;
            case 1:
                C8626xe2 c8626xe2 = (C8626xe2) this.b;
                c8626xe2.j(cameraCaptureSession);
                c8626xe2.b(c8626xe2);
                return;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                return;
            case 1:
                C8626xe2 c8626xe2 = (C8626xe2) this.b;
                c8626xe2.j(cameraCaptureSession);
                c8626xe2.c(c8626xe2);
                return;
            default:
                super.onClosed(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        C2165Uv c2165Uv;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((C8626xe2) this.b).j(cameraCaptureSession);
                    C8626xe2 c8626xe2 = (C8626xe2) this.b;
                    c8626xe2.d(c8626xe2);
                    synchronized (((C8626xe2) this.b).a) {
                        AbstractC9082zT2.g(((C8626xe2) this.b).i, "OpenCaptureSession completer should not null");
                        C8626xe2 c8626xe22 = (C8626xe2) this.b;
                        c2165Uv = c8626xe22.i;
                        c8626xe22.i = null;
                    }
                    c2165Uv.c(new IllegalStateException("onConfigureFailed"));
                    return;
                } catch (Throwable th) {
                    synchronized (((C8626xe2) this.b).a) {
                        AbstractC9082zT2.g(((C8626xe2) this.b).i, "OpenCaptureSession completer should not null");
                        C8626xe2 c8626xe23 = (C8626xe2) this.b;
                        C2165Uv c2165Uv2 = c8626xe23.i;
                        c8626xe23.i = null;
                        c2165Uv2.c(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        C2165Uv c2165Uv;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((C8626xe2) this.b).j(cameraCaptureSession);
                    C8626xe2 c8626xe2 = (C8626xe2) this.b;
                    c8626xe2.e(c8626xe2);
                    synchronized (((C8626xe2) this.b).a) {
                        AbstractC9082zT2.g(((C8626xe2) this.b).i, "OpenCaptureSession completer should not null");
                        C8626xe2 c8626xe22 = (C8626xe2) this.b;
                        c2165Uv = c8626xe22.i;
                        c8626xe22.i = null;
                    }
                    c2165Uv.b(null);
                    return;
                } catch (Throwable th) {
                    synchronized (((C8626xe2) this.b).a) {
                        AbstractC9082zT2.g(((C8626xe2) this.b).i, "OpenCaptureSession completer should not null");
                        C8626xe2 c8626xe23 = (C8626xe2) this.b;
                        C2165Uv c2165Uv2 = c8626xe23.i;
                        c8626xe23.i = null;
                        c2165Uv2.b(null);
                        throw th;
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    ((C4534hH2) this.b).j = ImageWriter.newInstance(inputSurface, 1);
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                return;
            case 1:
                C8626xe2 c8626xe2 = (C8626xe2) this.b;
                c8626xe2.j(cameraCaptureSession);
                c8626xe2.f(c8626xe2);
                return;
            default:
                super.onReady(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    AbstractC4874ie.a((CameraCaptureSession.StateCallback) it.next(), cameraCaptureSession, surface);
                }
                return;
            case 1:
                C8626xe2 c8626xe2 = (C8626xe2) this.b;
                c8626xe2.j(cameraCaptureSession);
                c8626xe2.h(c8626xe2, surface);
                return;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                return;
        }
    }

    public C6450ox(List list) {
        this.a = 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof C6700px)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }
}
