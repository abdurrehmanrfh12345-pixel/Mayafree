package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: xe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C8626xe2 extends AbstractC7876ue2 {
    public final C4911in1 b;
    public final Handler c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public AbstractC7876ue2 f;
    public C4804iM1 g;
    public C2477Xv h;
    public C2165Uv i;
    public C2414Xf0 j;
    public final Object a = new Object();
    public List k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    public C8626xe2(C4911in1 c4911in1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = c4911in1;
        this.c = handler;
        this.d = executor;
        this.e = scheduledExecutorService;
    }

    @Override // defpackage.AbstractC7876ue2
    public final void a(C8626xe2 c8626xe2) {
        Objects.requireNonNull(this.f);
        this.f.a(c8626xe2);
    }

    @Override // defpackage.AbstractC7876ue2
    public final void b(C8626xe2 c8626xe2) {
        Objects.requireNonNull(this.f);
        this.f.b(c8626xe2);
    }

    @Override // defpackage.AbstractC7876ue2
    public void c(C8626xe2 c8626xe2) {
        C2477Xv c2477Xv;
        synchronized (this.a) {
            try {
                if (this.l) {
                    c2477Xv = null;
                } else {
                    this.l = true;
                    AbstractC9082zT2.g(this.h, "Need to call openCaptureSession before using this API.");
                    c2477Xv = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m();
        if (c2477Xv != null) {
            c2477Xv.O.a(new RunnableC8126ve2(this, c8626xe2, 0), AbstractC7102rY2.k());
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public final void d(C8626xe2 c8626xe2) {
        C8626xe2 c8626xe22;
        Objects.requireNonNull(this.f);
        m();
        C4911in1 c4911in1 = this.b;
        Iterator it = c4911in1.l().iterator();
        while (it.hasNext() && (c8626xe22 = (C8626xe2) it.next()) != this) {
            c8626xe22.m();
        }
        synchronized (c4911in1.b) {
            ((LinkedHashSet) c4911in1.e).remove(this);
        }
        this.f.d(c8626xe2);
    }

    @Override // defpackage.AbstractC7876ue2
    public void e(C8626xe2 c8626xe2) {
        C8626xe2 c8626xe22;
        Objects.requireNonNull(this.f);
        C4911in1 c4911in1 = this.b;
        synchronized (c4911in1.b) {
            ((LinkedHashSet) c4911in1.c).add(this);
            ((LinkedHashSet) c4911in1.e).remove(this);
        }
        Iterator it = c4911in1.l().iterator();
        while (it.hasNext() && (c8626xe22 = (C8626xe2) it.next()) != this) {
            c8626xe22.m();
        }
        this.f.e(c8626xe2);
    }

    @Override // defpackage.AbstractC7876ue2
    public final void f(C8626xe2 c8626xe2) {
        Objects.requireNonNull(this.f);
        this.f.f(c8626xe2);
    }

    @Override // defpackage.AbstractC7876ue2
    public final void g(C8626xe2 c8626xe2) {
        C2477Xv c2477Xv;
        synchronized (this.a) {
            try {
                if (this.n) {
                    c2477Xv = null;
                } else {
                    this.n = true;
                    AbstractC9082zT2.g(this.h, "Need to call openCaptureSession before using this API.");
                    c2477Xv = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2477Xv != null) {
            c2477Xv.O.a(new RunnableC8126ve2(this, c8626xe2, 1), AbstractC7102rY2.k());
        }
    }

    @Override // defpackage.AbstractC7876ue2
    public final void h(C8626xe2 c8626xe2, Surface surface) {
        Objects.requireNonNull(this.f);
        this.f.h(c8626xe2, surface);
    }

    public void i() {
        AbstractC9082zT2.g(this.g, "Need to call openCaptureSession before using this API.");
        C4911in1 c4911in1 = this.b;
        synchronized (c4911in1.b) {
            ((LinkedHashSet) c4911in1.d).add(this);
        }
        ((CameraCaptureSession) ((C6527pF2) this.g.O).O).close();
        this.d.execute(new WB1(this, 11));
    }

    public final void j(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            this.g = new C4804iM1(cameraCaptureSession, this.c);
        }
    }

    public InterfaceFutureC8790yJ0 k() {
        return C5196jw0.P;
    }

    public InterfaceFutureC8790yJ0 l(CameraDevice cameraDevice, C5836mU1 c5836mU1, List list) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new C5196jw0(new CancellationException("Opener is disabled"), 1);
                }
                C4911in1 c4911in1 = this.b;
                synchronized (c4911in1.b) {
                    ((LinkedHashSet) c4911in1.e).add(this);
                }
                C2477Xv b = AbstractC4853iY2.b(new C8376we2(this, list, new CP(cameraDevice, this.c), c5836mU1));
                this.h = b;
                OJ2.a(b, new C2258Vs0(this, 23), AbstractC7102rY2.k());
                return OJ2.g(this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m() {
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((AbstractC4842iW) it.next()).b();
                    }
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        AbstractC9082zT2.g(this.g, "Need to call openCaptureSession before using this API.");
        return ((C6527pF2) this.g.O).j(captureRequest, this.d, captureCallback);
    }

    public InterfaceFutureC8790yJ0 o(ArrayList arrayList) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return new C5196jw0(new CancellationException("Opener is disabled"), 1);
                }
                final Executor executor = this.d;
                final ScheduledExecutorService scheduledExecutorService = this.e;
                final ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(OJ2.g(((AbstractC4842iW) it.next()).c()));
                }
                C2414Xf0 b = C2414Xf0.b(AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: jW
                    public final /* synthetic */ long Q = 5000;

                    @Override // defpackage.InterfaceC2269Vv
                    public final Object p(C2165Uv c2165Uv) {
                        C6041nJ0 i = OJ2.i(arrayList2);
                        Executor executor2 = executor;
                        ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new RunnableC3221c3(executor2, i, c2165Uv, 7), this.Q, TimeUnit.MILLISECONDS);
                        c2165Uv.a(new Q9(i, 22), executor2);
                        OJ2.a(i, new C4862ib(c2165Uv, schedule), executor2);
                        return "surfaceList";
                    }
                }));
                C0922Iw c0922Iw = new C0922Iw(7, this, arrayList);
                Executor executor2 = this.d;
                b.getClass();
                RunnableC3508dC j = OJ2.j(b, c0922Iw, executor2);
                this.j = j;
                return OJ2.g(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        boolean z;
        boolean z2;
        try {
            synchronized (this.a) {
                try {
                    if (!this.m) {
                        C2414Xf0 c2414Xf0 = this.j;
                        r1 = c2414Xf0 != null ? c2414Xf0 : null;
                        this.m = true;
                    }
                    synchronized (this.a) {
                        z = this.h != null;
                    }
                    z2 = !z;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return z2;
        } finally {
            if (r1 != null) {
                r1.cancel(true);
            }
        }
    }

    public final C4804iM1 q() {
        this.g.getClass();
        return this.g;
    }
}
