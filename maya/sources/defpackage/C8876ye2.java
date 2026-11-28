package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: ye2 */
/* loaded from: classes.dex */
public final class C8876ye2 extends C8626xe2 {
    public final Object o;
    public List p;
    public C2414Xf0 q;
    public final C4624he0 r;
    public final C2180Uy2 s;
    public final q13 t;

    /* JADX WARN: Type inference failed for: r1v1, types: [q13, java.lang.Object] */
    public C8876ye2(C6522pE1 c6522pE1, C6522pE1 c6522pE12, C4911in1 c4911in1, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(c4911in1, executor, scheduledExecutorService, handler);
        this.o = new Object();
        this.r = new C4624he0(c6522pE1, c6522pE12);
        this.s = new C2180Uy2(c6522pE1);
        ?? obj = new Object();
        this.t = obj;
    }

    public static /* synthetic */ InterfaceFutureC8790yJ0 s(C8876ye2 c8876ye2, CameraDevice cameraDevice, C5836mU1 c5836mU1, List list) {
        return super.l(cameraDevice, c5836mU1, list);
    }

    @Override // defpackage.C8626xe2, defpackage.AbstractC7876ue2
    public final void c(C8626xe2 c8626xe2) {
        synchronized (this.o) {
            C4624he0 c4624he0 = this.r;
            List list = this.p;
            if ((c4624he0.a || c4624he0.b || c4624he0.c) && list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((AbstractC4842iW) it.next()).a();
                }
            }
        }
        super.c(c8626xe2);
    }

    @Override // defpackage.C8626xe2, defpackage.AbstractC7876ue2
    public final void e(C8626xe2 c8626xe2) {
        C4911in1 c4911in1 = this.b;
        synchronized (c4911in1.b) {
            new ArrayList((LinkedHashSet) c4911in1.e);
        }
        synchronized (c4911in1.b) {
            new ArrayList((LinkedHashSet) c4911in1.c);
        }
        q13 q13Var = this.t;
        q13Var.getClass();
        super.e(c8626xe2);
        q13Var.getClass();
    }

    @Override // defpackage.C8626xe2
    public final void i() {
        C2180Uy2 c2180Uy2 = this.s;
        synchronized (c2180Uy2.b) {
            try {
                if (c2180Uy2.a && !c2180Uy2.e) {
                    c2180Uy2.c.cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        OJ2.g(this.s.c).a(new WB1(this, 12), this.d);
    }

    @Override // defpackage.C8626xe2
    public final InterfaceFutureC8790yJ0 k() {
        return OJ2.g(this.s.c);
    }

    @Override // defpackage.C8626xe2
    public final InterfaceFutureC8790yJ0 l(CameraDevice cameraDevice, C5836mU1 c5836mU1, List list) {
        ArrayList arrayList;
        InterfaceFutureC8790yJ0 g;
        synchronized (this.o) {
            C2180Uy2 c2180Uy2 = this.s;
            C4911in1 c4911in1 = this.b;
            synchronized (c4911in1.b) {
                arrayList = new ArrayList((LinkedHashSet) c4911in1.d);
            }
            N2 n2 = new N2(this, 28);
            c2180Uy2.getClass();
            C2414Xf0 a = C2180Uy2.a(cameraDevice, c5836mU1, list, arrayList, n2);
            this.q = a;
            g = OJ2.g(a);
        }
        return g;
    }

    @Override // defpackage.C8626xe2
    public final int n(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        int n;
        C2180Uy2 c2180Uy2 = this.s;
        synchronized (c2180Uy2.b) {
            try {
                if (c2180Uy2.a) {
                    C0194Bw c0194Bw = new C0194Bw(Arrays.asList(c2180Uy2.f, captureCallback));
                    c2180Uy2.e = true;
                    captureCallback = c0194Bw;
                }
                n = super.n(captureRequest, captureCallback);
            } catch (Throwable th) {
                throw th;
            }
        }
        return n;
    }

    @Override // defpackage.C8626xe2
    public final InterfaceFutureC8790yJ0 o(ArrayList arrayList) {
        InterfaceFutureC8790yJ0 o;
        synchronized (this.o) {
            this.p = arrayList;
            o = super.o(arrayList);
        }
        return o;
    }

    @Override // defpackage.C8626xe2
    public final boolean p() {
        boolean z;
        boolean p;
        synchronized (this.o) {
            try {
                synchronized (this.a) {
                    z = this.h != null;
                }
                if (z) {
                    C4624he0 c4624he0 = this.r;
                    List list = this.p;
                    if ((c4624he0.a || c4624he0.b || c4624he0.c) && list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((AbstractC4842iW) it.next()).a();
                        }
                    }
                } else {
                    C2414Xf0 c2414Xf0 = this.q;
                    if (c2414Xf0 != null) {
                        c2414Xf0.cancel(true);
                    }
                }
                p = super.p();
            } catch (Throwable th) {
                throw th;
            }
        }
        return p;
    }
}
