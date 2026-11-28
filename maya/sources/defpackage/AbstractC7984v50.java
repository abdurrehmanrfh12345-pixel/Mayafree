package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: v50, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC7984v50 extends AbstractC8234w50 implements InterfaceC6842qW {
    public static final /* synthetic */ AtomicReferenceFieldUpdater S = AtomicReferenceFieldUpdater.newUpdater(AbstractC7984v50.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater T = AtomicReferenceFieldUpdater.newUpdater(AbstractC7984v50.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater U = AtomicIntegerFieldUpdater.newUpdater(AbstractC7984v50.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    @Override // defpackage.AbstractC8234w50
    public final long A0() {
        Runnable runnable;
        AbstractRunnableC7484t50 abstractRunnableC7484t50;
        AbstractRunnableC7484t50 b;
        if (B0()) {
            return 0L;
        }
        C7734u50 c7734u50 = (C7734u50) T.get(this);
        if (c7734u50 != null && C0673Gl2.b.get(c7734u50) != 0) {
            long nanoTime = System.nanoTime();
            do {
                synchronized (c7734u50) {
                    try {
                        AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr = c7734u50.a;
                        AbstractRunnableC7484t50 abstractRunnableC7484t502 = abstractRunnableC7484t50Arr != null ? abstractRunnableC7484t50Arr[0] : null;
                        if (abstractRunnableC7484t502 == null) {
                            b = null;
                        } else {
                            b = ((nanoTime - abstractRunnableC7484t502.N) > 0L ? 1 : ((nanoTime - abstractRunnableC7484t502.N) == 0L ? 0 : -1)) >= 0 ? E0(abstractRunnableC7484t502) : false ? c7734u50.b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (b != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                break;
            }
            if (!(obj instanceof PL0)) {
                if (obj == AbstractC7792uJ2.b) {
                    break;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                runnable = (Runnable) obj;
                break loop1;
            }
            PL0 pl0 = (PL0) obj;
            Object d = pl0.d();
            if (d != PL0.g) {
                runnable = (Runnable) d;
                break;
            }
            PL0 c = pl0.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
            }
        }
        runnable = null;
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C3886ei c3886ei = this.Q;
        if (((c3886ei == null || c3886ei.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = S.get(this);
        if (obj2 != null) {
            if (!(obj2 instanceof PL0)) {
                if (obj2 != AbstractC7792uJ2.b) {
                    return 0L;
                }
                return Long.MAX_VALUE;
            }
            long j = PL0.f.get((PL0) obj2);
            if (!(((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
        }
        C7734u50 c7734u502 = (C7734u50) T.get(this);
        if (c7734u502 != null) {
            synchronized (c7734u502) {
                AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr2 = c7734u502.a;
                abstractRunnableC7484t50 = abstractRunnableC7484t50Arr2 != null ? abstractRunnableC7484t50Arr2[0] : null;
            }
            if (abstractRunnableC7484t50 != null) {
                return BU2.f(abstractRunnableC7484t50.N - System.nanoTime(), 0L);
            }
        }
        return Long.MAX_VALUE;
    }

    public void D0(Runnable runnable) {
        if (!E0(runnable)) {
            DV.V.D0(runnable);
            return;
        }
        Thread x0 = x0();
        if (Thread.currentThread() != x0) {
            LockSupport.unpark(x0);
        }
    }

    public final boolean E0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (U.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof PL0)) {
                if (obj == AbstractC7792uJ2.b) {
                    return false;
                }
                PL0 pl0 = new PL0(8, true);
                pl0.a((Runnable) obj);
                pl0.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, pl0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            PL0 pl02 = (PL0) obj;
            int a = pl02.a(runnable);
            if (a == 0) {
                return true;
            }
            if (a == 1) {
                PL0 c = pl02.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (a == 2) {
                return false;
            }
        }
    }

    public final boolean F0() {
        C3886ei c3886ei = this.Q;
        if (!(c3886ei != null ? c3886ei.isEmpty() : true)) {
            return false;
        }
        C7734u50 c7734u50 = (C7734u50) T.get(this);
        if (c7734u50 != null && C0673Gl2.b.get(c7734u50) != 0) {
            return false;
        }
        Object obj = S.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof PL0) {
            long j = PL0.f.get((PL0) obj);
            if (((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC7792uJ2.b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [u50, java.lang.Object] */
    public final void G0(long j, AbstractRunnableC7484t50 abstractRunnableC7484t50) {
        int c;
        Thread x0;
        boolean z = U.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = T;
        if (z) {
            c = 1;
        } else {
            C7734u50 c7734u50 = (C7734u50) atomicReferenceFieldUpdater.get(this);
            if (c7734u50 == null) {
                ?? obj = new Object();
                obj.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, obj) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                c7734u50 = (C7734u50) atomicReferenceFieldUpdater.get(this);
            }
            c = abstractRunnableC7484t50.c(j, c7734u50, this);
        }
        if (c != 0) {
            if (c == 1) {
                C0(j, abstractRunnableC7484t50);
                return;
            } else {
                if (c != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        C7734u50 c7734u502 = (C7734u50) atomicReferenceFieldUpdater.get(this);
        if (c7734u502 != null) {
            synchronized (c7734u502) {
                AbstractRunnableC7484t50[] abstractRunnableC7484t50Arr = c7734u502.a;
                r4 = abstractRunnableC7484t50Arr != null ? abstractRunnableC7484t50Arr[0] : null;
            }
        }
        if (r4 != abstractRunnableC7484t50 || Thread.currentThread() == (x0 = x0())) {
            return;
        }
        LockSupport.unpark(x0);
    }

    public BY c0(long j, Runnable runnable, InterfaceC5580lT interfaceC5580lT) {
        return EV.a.c0(j, runnable, interfaceC5580lT);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        D0(runnable);
    }

    @Override // defpackage.AbstractC8234w50
    public void shutdown() {
        AbstractRunnableC7484t50 b;
        ThreadLocal threadLocal = AbstractC0465El2.a;
        AbstractC0465El2.a.set(null);
        U.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = S;
            Object obj = atomicReferenceFieldUpdater.get(this);
            R50 r50 = AbstractC7792uJ2.b;
            if (obj != null) {
                if (!(obj instanceof PL0)) {
                    if (obj != r50) {
                        PL0 pl0 = new PL0(8, true);
                        pl0.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, pl0)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((PL0) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, r50)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        do {
        } while (A0() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            C7734u50 c7734u50 = (C7734u50) T.get(this);
            if (c7734u50 == null) {
                return;
            }
            synchronized (c7734u50) {
                b = C0673Gl2.b.get(c7734u50) > 0 ? c7734u50.b(0) : null;
            }
            if (b == null) {
                return;
            } else {
                C0(nanoTime, b);
            }
        }
    }

    @Override // defpackage.InterfaceC6842qW
    public final void w(long j, C1865Ry c1865Ry) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            C6984r50 c6984r50 = new C6984r50(this, j2 + nanoTime, c1865Ry);
            G0(nanoTime, c6984r50);
            AbstractC7602tY2.b(c1865Ry, new C1034Jy(c6984r50, 2));
        }
    }
}
