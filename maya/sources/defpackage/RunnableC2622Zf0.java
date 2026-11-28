package defpackage;

import android.animation.ValueAnimator;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;
import androidx.work.Worker;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Zf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2622Zf0 implements Runnable {
    public final /* synthetic */ int N;
    public Object O;
    public final Object P;

    public /* synthetic */ RunnableC2622Zf0(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    private final void a() {
        C5777mF2 c5777mF2;
        PC1 pc1 = ((C0853Ie2) this.P).N.n;
        String str = (String) this.O;
        synchronized (pc1.k) {
            try {
                RunnableC7776uF2 c = pc1.c(str);
                c5777mF2 = c != null ? c.P : null;
            } finally {
            }
        }
        if (c5777mF2 == null || !c5777mF2.b()) {
            return;
        }
        synchronized (((C0853Ie2) this.P).P) {
            ((C0853Ie2) this.P).S.put(AbstractC9086zU2.d(c5777mF2), c5777mF2);
            C0853Ie2 c0853Ie2 = (C0853Ie2) this.P;
            ((C0853Ie2) this.P).T.put(AbstractC9086zU2.d(c5777mF2), KE2.a(c0853Ie2.U, c5777mF2, c0853Ie2.O.b, c0853Ie2));
        }
    }

    private final void b() {
        synchronized (((IP2) this.P).P) {
            try {
                InterfaceC6146nj1 interfaceC6146nj1 = (InterfaceC6146nj1) ((IP2) this.P).Q;
                if (interfaceC6146nj1 != null) {
                    interfaceC6146nj1.i((C2966b13) this.O);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c() {
        synchronized (((IP2) this.P).P) {
            try {
                InterfaceC0152Bl1 interfaceC0152Bl1 = (InterfaceC0152Bl1) ((IP2) this.P).Q;
                if (interfaceC0152Bl1 != null) {
                    Exception c = ((C2966b13) this.O).c();
                    AbstractC8082vT2.k(c);
                    interfaceC0152Bl1.m(c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, in1] */
    private final void d() {
        C7836uU2 c7836uU2 = (C7836uU2) this.O;
        C5885mg2 c5885mg2 = (C5885mg2) this.P;
        int decrementAndGet = c7836uU2.b.decrementAndGet();
        if (decrementAndGet < 0) {
            throw new IllegalStateException();
        }
        if (decrementAndGet == 0) {
            synchronized (c7836uU2) {
                try {
                    c7836uU2.e.b();
                    C7836uU2.j = true;
                    ?? obj = new Object();
                    AY2 ay2 = c7836uU2.i ? AY2.TYPE_THICK : AY2.TYPE_THIN;
                    C5221k13 c5221k13 = c7836uU2.f;
                    obj.c = ay2;
                    C6484p5 c6484p5 = new C6484p5(17, false);
                    c6484p5.c = AbstractC8542xJ2.a(c7836uU2.d);
                    obj.d = new OY2(c6484p5);
                    KP2.N.execute(new PB(c5221k13, new C3874ef((C4911in1) obj, 0), CY2.ON_DEVICE_BARCODE_CLOSE, c5221k13.c()));
                } catch (Throwable th) {
                    throw th;
                }
            }
            c7836uU2.c.set(false);
        }
        NY2.N.clear();
        AbstractC7856uZ2.a.clear();
        c5885mg2.a.h(null);
    }

    private final void e() {
        synchronized (((IP2) this.P).P) {
            try {
                InterfaceC0568Fl1 interfaceC0568Fl1 = (InterfaceC0568Fl1) ((IP2) this.P).Q;
                if (interfaceC0568Fl1 != null) {
                    interfaceC0568Fl1.e(((C2966b13) this.O).d());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0005. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v61, types: [vU1] */
    /* JADX WARN: Type inference failed for: r4v14, types: [mH2] */
    /* JADX WARN: Type inference failed for: r8v0, types: [vU1, java.lang.Object, yJ0] */
    @Override // java.lang.Runnable
    public final void run() {
        N81 n81;
        C1779Rc1 c1779Rc1;
        InterfaceC8430ws0 interfaceC8430ws0;
        Set set;
        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = null;
        InterfaceC8430ws0 interfaceC8430ws02 = null;
        try {
            switch (this.N) {
                case 0:
                    InterfaceC2310Wf0 interfaceC2310Wf0 = (InterfaceC2310Wf0) this.P;
                    try {
                        interfaceC2310Wf0.e(OJ2.d((Future) this.O));
                        return;
                    } catch (Error e) {
                        e = e;
                        interfaceC2310Wf0.o(e);
                        return;
                    } catch (RuntimeException e2) {
                        e = e2;
                        interfaceC2310Wf0.o(e);
                        return;
                    } catch (ExecutionException e3) {
                        Throwable cause = e3.getCause();
                        if (cause == null) {
                            interfaceC2310Wf0.o(e3);
                            return;
                        } else {
                            interfaceC2310Wf0.o(cause);
                            return;
                        }
                    }
                case 1:
                    C7971v2 c7971v2 = (C7971v2) this.P;
                    P81 p81 = c7971v2.P;
                    if (p81 != null && (n81 = p81.e) != null) {
                        n81.k(p81);
                    }
                    ActionMenuView actionMenuView = c7971v2.T;
                    if (actionMenuView != null && actionMenuView.getWindowToken() != null) {
                        C7221s2 c7221s2 = (C7221s2) this.O;
                        if (!c7221s2.b()) {
                            if (c7221s2.f != null) {
                                c7221s2.d(0, 0, false, false);
                            }
                        }
                        c7971v2.e0 = c7221s2;
                    }
                    c7971v2.g0 = null;
                    return;
                case 2:
                    HX2 hx2 = (HX2) ((C2258Vs0) this.O).O;
                    if (hx2 != null) {
                        hx2.c((Typeface) this.P);
                        return;
                    }
                    return;
                case 3:
                    try {
                        RunnableC3508dC runnableC3508dC = (RunnableC3508dC) this.P;
                        Object e4 = OJ2.e((InterfaceFutureC8790yJ0) this.O);
                        C2165Uv c2165Uv = runnableC3508dC.O;
                        if (c2165Uv != null) {
                            c2165Uv.b(e4);
                        }
                    } catch (CancellationException unused) {
                        ((RunnableC3508dC) this.P).cancel(false);
                    } catch (ExecutionException e5) {
                        RunnableC3508dC runnableC3508dC2 = (RunnableC3508dC) this.P;
                        Throwable cause2 = e5.getCause();
                        C2165Uv c2165Uv2 = runnableC3508dC2.O;
                        if (c2165Uv2 != null) {
                            c2165Uv2.c(cause2);
                        }
                    }
                    return;
                case 4:
                    C6912qn1 c6912qn1 = (C6912qn1) this.O;
                    UD1 ud1 = (UD1) this.P;
                    if (c6912qn1.b != C5302kM.c) {
                        throw new IllegalStateException("provide() can be called only once.");
                    }
                    synchronized (c6912qn1) {
                        c1779Rc1 = c6912qn1.a;
                        c6912qn1.a = null;
                        c6912qn1.b = ud1;
                    }
                    c1779Rc1.getClass();
                    return;
                case 5:
                    QF0 qf0 = (QF0) this.O;
                    UD1 ud12 = (UD1) this.P;
                    synchronized (qf0) {
                        try {
                            if (qf0.b == null) {
                                qf0.a.add(ud12);
                            } else {
                                qf0.b.add(ud12.get());
                            }
                        } finally {
                        }
                    }
                    return;
                case 6:
                    C7363sb1 m = C7363sb1.m();
                    int i = C8091vW.e;
                    C5777mF2 c5777mF2 = (C5777mF2) this.O;
                    String str = c5777mF2.a;
                    m.getClass();
                    ((C8091vW) this.P).a.c(c5777mF2);
                    return;
                case 7:
                    ((InterfaceC1761Qy) this.O).f((C2646Zl0) this.P);
                    return;
                case 8:
                    int i2 = JobInfoSchedulerService.N;
                    ((JobInfoSchedulerService) this.O).jobFinished((JobParameters) this.P, false);
                    return;
                case 9:
                    while (true) {
                        try {
                            ((Runnable) this.O).run();
                        } catch (Throwable th) {
                            AbstractC5565lP0.c(F30.N, th);
                        }
                        HI0 hi0 = (HI0) this.P;
                        Runnable v0 = hi0.v0();
                        if (v0 == null) {
                            return;
                        }
                        this.O = v0;
                        r1++;
                        if (r1 >= 16) {
                            AbstractC5830mT abstractC5830mT = hi0.O;
                            if (abstractC5830mT.u0()) {
                                abstractC5830mT.s0(hi0, this);
                                return;
                            }
                        }
                    }
                case 10:
                    ((PQ) this.O).a(this.P);
                    return;
                case 11:
                    ((InterfaceC1761Qy) this.P).f((AbstractC5830mT) this.O);
                    return;
                case 12:
                    try {
                        ((Runnable) this.P).run();
                        synchronized (((ExecutorC3331cU1) this.O).R) {
                            ((ExecutorC3331cU1) this.O).a();
                        }
                        return;
                    } catch (Throwable th2) {
                        synchronized (((ExecutorC3331cU1) this.O).R) {
                            ((ExecutorC3331cU1) this.O).a();
                            throw th2;
                        }
                    }
                case TYPE_UINT32_VALUE:
                    a();
                    return;
                case TYPE_ENUM_VALUE:
                    SD2.g((View) this.O);
                    ((ValueAnimator) this.P).start();
                    return;
                case 15:
                    if (((PE2) this.P).N.N instanceof Q) {
                        return;
                    }
                    try {
                        C5124je0 c5124je0 = (C5124je0) ((C8085vU1) this.O).get();
                        if (c5124je0 == null) {
                            throw new IllegalStateException("Worker was marked important (" + ((PE2) this.P).P.c + ") but did not provide ForegroundInfo");
                        }
                        C7363sb1 m2 = C7363sb1.m();
                        int i3 = PE2.T;
                        String str2 = ((PE2) this.P).P.c;
                        m2.getClass();
                        PE2 pe2 = (PE2) this.P;
                        ?? r1 = pe2.N;
                        InterfaceC5625le0 interfaceC5625le0 = pe2.R;
                        Context context = pe2.O;
                        UUID uuid = pe2.Q.O.a;
                        RE2 re2 = (RE2) interfaceC5625le0;
                        re2.getClass();
                        ?? obj = new Object();
                        re2.a.a(new QE2(re2, (C8085vU1) obj, uuid, c5124je0, context));
                        r1.l(obj);
                        return;
                    } catch (Throwable th3) {
                        ((PE2) this.P).N.k(th3);
                        return;
                    }
                case 16:
                    try {
                        ((Worker) this.P).getClass();
                        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
                    } catch (Throwable th4) {
                        ((C8085vU1) this.O).k(th4);
                        return;
                    }
                case TYPE_SINT32_VALUE:
                    if (((RunnableC7776uF2) this.P).c0.N instanceof Q) {
                        return;
                    }
                    try {
                        ((InterfaceFutureC8790yJ0) this.O).get();
                        C7363sb1 m3 = C7363sb1.m();
                        int i4 = RunnableC7776uF2.e0;
                        String str3 = ((RunnableC7776uF2) this.P).P.c;
                        m3.getClass();
                        RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.P;
                        runnableC7776uF2.c0.l(runnableC7776uF2.Q.d());
                        return;
                    } catch (Throwable th5) {
                        ((RunnableC7776uF2) this.P).c0.k(th5);
                        return;
                    }
                case TYPE_SINT64_VALUE:
                    C7785uI c7785uI = (C7785uI) this.P;
                    C7284sH2 c7284sH2 = (C7284sH2) ((C0559Fj0) c7785uI.S).j.get((C6374oe) c7785uI.P);
                    if (c7284sH2 == null) {
                        return;
                    }
                    C8313wP c8313wP = (C8313wP) this.O;
                    if ((c8313wP.O == 0 ? 1 : 0) == 0) {
                        c7284sH2.p(c8313wP, null);
                        return;
                    }
                    c7785uI.N = true;
                    InterfaceC1469Od interfaceC1469Od = (InterfaceC1469Od) c7785uI.O;
                    if (interfaceC1469Od.l()) {
                        if (!c7785uI.N || (interfaceC8430ws0 = (InterfaceC8430ws0) c7785uI.Q) == null) {
                            return;
                        }
                        interfaceC1469Od.m(interfaceC8430ws0, (Set) c7785uI.R);
                        return;
                    }
                    try {
                        interfaceC1469Od.m(null, interfaceC1469Od.c());
                        return;
                    } catch (SecurityException unused2) {
                        interfaceC1469Od.d("Failed to get service from broker.");
                        c7284sH2.p(new C8313wP(10), null);
                        return;
                    }
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    SH2 sh2 = (SH2) this.O;
                    C8313wP c8313wP2 = sh2.O;
                    r1 = c8313wP2.O == 0 ? 1 : 0;
                    DH2 dh2 = (DH2) this.P;
                    if (r1 != 0) {
                        C2783aI2 c2783aI2 = sh2.P;
                        AbstractC8082vT2.k(c2783aI2);
                        C8313wP c8313wP3 = c2783aI2.P;
                        if (c8313wP3.O != 0) {
                            String valueOf = String.valueOf(c8313wP3);
                            new Exception();
                            "Sign-in succeeded with resolve account failure: ".concat(valueOf);
                            dh2.h.d(c8313wP3);
                            dh2.g.k();
                            return;
                        }
                        C7785uI c7785uI2 = dh2.h;
                        IBinder iBinder = c2783aI2.O;
                        if (iBinder != null) {
                            int i5 = P1.b;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            interfaceC8430ws02 = queryLocalInterface instanceof InterfaceC8430ws0 ? (InterfaceC8430ws0) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                        }
                        c7785uI2.getClass();
                        if (interfaceC8430ws02 == null || (set = dh2.e) == null) {
                            new Exception();
                            c7785uI2.d(new C8313wP(4));
                        } else {
                            c7785uI2.Q = interfaceC8430ws02;
                            c7785uI2.R = set;
                            if (c7785uI2.N) {
                                ((InterfaceC1469Od) c7785uI2.O).m(interfaceC8430ws02, set);
                            }
                        }
                    } else {
                        dh2.h.d(c8313wP2);
                    }
                    dh2.g.k();
                    return;
                case 20:
                    ReferenceQueue referenceQueue = (ReferenceQueue) this.O;
                    while (!((Set) this.P).isEmpty()) {
                        try {
                            C9050zL2 c9050zL2 = (C9050zL2) referenceQueue.remove();
                            if (c9050zL2.a.remove(c9050zL2)) {
                                c9050zL2.clear();
                                c9050zL2.b.run();
                            }
                        } catch (InterruptedException unused3) {
                        }
                    }
                    return;
                case 21:
                    Callable callable = (Callable) this.O;
                    C5885mg2 c5885mg2 = (C5885mg2) this.P;
                    try {
                        c5885mg2.a.h(callable.call());
                        return;
                    } catch (C0836Ia1 e6) {
                        c5885mg2.a.g(e6);
                        return;
                    } catch (Exception e7) {
                        c5885mg2.a.g(new C0836Ia1("Internal error has occurred when executing ML Kit tasks", e7));
                        return;
                    }
                case 22:
                    b();
                    return;
                case 23:
                    c();
                    return;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    d();
                    return;
                case 25:
                    e();
                    return;
                case 26:
                    IP2 ip2 = (IP2) this.P;
                    try {
                        C2966b13 p = ((C9126ze2) ip2.P).p(((C2966b13) this.O).d());
                        ExecutorC5600lY executorC5600lY = AbstractC6135ng2.b;
                        p.b(executorC5600lY, ip2);
                        p.a(executorC5600lY, ip2);
                        p.b.y(new IP2(executorC5600lY, (InterfaceC5896mj1) ip2));
                        p.l();
                        return;
                    } catch (EM1 e8) {
                        if (e8.getCause() instanceof Exception) {
                            ip2.m((Exception) e8.getCause());
                            return;
                        } else {
                            ip2.m(e8);
                            return;
                        }
                    } catch (CancellationException unused4) {
                        ip2.d();
                        return;
                    } catch (Exception e9) {
                        ip2.m(e9);
                        return;
                    }
                default:
                    C0311Cz0 c0311Cz0 = (C0311Cz0) this.O;
                    AtomicReference atomicReference = (AtomicReference) c0311Cz0.d;
                    AtomicReference atomicReference2 = (AtomicReference) c0311Cz0.d;
                    if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                        throw new IllegalStateException();
                    }
                    try {
                        ((Runnable) this.P).run();
                        atomicReference2.set(null);
                        c0311Cz0.k();
                        return;
                    } catch (Throwable th6) {
                        try {
                            atomicReference2.set(null);
                            c0311Cz0.k();
                        } catch (Throwable th7) {
                            th6.addSuppressed(th7);
                        }
                        throw th6;
                    }
            }
        } finally {
            ((RunnableC3508dC) this.P).T = null;
        }
    }

    public String toString() {
        switch (this.N) {
            case 0:
                return RunnableC2622Zf0.class.getSimpleName() + "," + ((InterfaceC2310Wf0) this.P);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC2622Zf0(Object obj, Object obj2, boolean z, int i) {
        this.N = i;
        this.P = obj;
        this.O = obj2;
    }

    public RunnableC2622Zf0(View view, WD2 wd2, C7700tx0 c7700tx0, ValueAnimator valueAnimator) {
        this.N = 14;
        this.O = view;
        this.P = valueAnimator;
    }
}
