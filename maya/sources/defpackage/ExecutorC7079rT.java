package defpackage;

import java.io.Closeable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: rT, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class ExecutorC7079rT implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater U = AtomicLongFieldUpdater.newUpdater(ExecutorC7079rT.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater V = AtomicLongFieldUpdater.newUpdater(ExecutorC7079rT.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(ExecutorC7079rT.class, "_isTerminated$volatile");
    public static final R50 X = new R50("NOT_IN_STACK", 2);
    public final int N;
    public final int O;
    public final long P;
    public final String Q;
    public final C7394sj0 R;
    public final C7394sj0 S;
    public final C5296kK1 T;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Type inference failed for: r4v8, types: [NL0, sj0] */
    /* JADX WARN: Type inference failed for: r4v9, types: [NL0, sj0] */
    public ExecutorC7079rT(int i, int i2, long j, String str) {
        this.N = i;
        this.O = i2;
        this.P = j;
        this.Q = str;
        if (i < 1) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Core pool size ", i, " should be at least 1").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i2, i, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i2 > 2097150) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j <= 0) {
            throw new IllegalArgumentException(AbstractC1815Rl1.f(j, "Idle worker keep alive time ", " must be positive").toString());
        }
        this.R = new NL0();
        this.S = new NL0();
        this.T = new C5296kK1((i + 1) * 2);
        this.controlState$volatile = i << 42;
        this._isTerminated$volatile = 0;
    }

    public static /* synthetic */ void g(ExecutorC7079rT executorC7079rT, Runnable runnable, boolean z, int i) {
        C6664po c6664po = AbstractC7134rg2.g;
        if ((i & 4) != 0) {
            z = false;
        }
        executorC7079rT.d(runnable, c6664po, z);
    }

    public final int c() {
        synchronized (this.T) {
            try {
                if (W.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = V;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.N) {
                    return 0;
                }
                if (i >= this.O) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.T.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                C6830qT c6830qT = new C6830qT(this, i3);
                this.T.c(i3, c6830qT);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                int i4 = i2 + 1;
                c6830qT.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() {
        int i;
        AbstractRunnableC5635lg2 abstractRunnableC5635lg2;
        if (W.compareAndSet(this, 0, 1)) {
            Thread currentThread = Thread.currentThread();
            C6830qT c6830qT = currentThread instanceof C6830qT ? (C6830qT) currentThread : null;
            if (c6830qT == null || !TX2.b(c6830qT.U, this)) {
                c6830qT = null;
            }
            synchronized (this.T) {
                i = (int) (V.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    C6830qT c6830qT2 = (C6830qT) this.T.b(i2);
                    if (c6830qT2 != c6830qT) {
                        while (c6830qT2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(c6830qT2);
                            c6830qT2.join(10000L);
                        }
                        C5026jF2 c5026jF2 = c6830qT2.N;
                        C7394sj0 c7394sj0 = this.S;
                        c5026jF2.getClass();
                        AbstractRunnableC5635lg2 abstractRunnableC5635lg22 = (AbstractRunnableC5635lg2) C5026jF2.b.getAndSet(c5026jF2, null);
                        if (abstractRunnableC5635lg22 != null) {
                            c7394sj0.a(abstractRunnableC5635lg22);
                        }
                        while (true) {
                            AbstractRunnableC5635lg2 b = c5026jF2.b();
                            if (b == null) {
                                break;
                            } else {
                                c7394sj0.a(b);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            this.S.b();
            this.R.b();
            while (true) {
                if (c6830qT != null) {
                    abstractRunnableC5635lg2 = c6830qT.a(true);
                }
                abstractRunnableC5635lg2 = (AbstractRunnableC5635lg2) this.R.d();
                if (abstractRunnableC5635lg2 == null && (abstractRunnableC5635lg2 = (AbstractRunnableC5635lg2) this.S.d()) == null) {
                    break;
                }
                try {
                    abstractRunnableC5635lg2.run();
                } catch (Throwable th) {
                    Thread currentThread2 = Thread.currentThread();
                    currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
                }
            }
            if (c6830qT != null) {
                c6830qT.h(5);
            }
            U.set(this, 0L);
            V.set(this, 0L);
        }
    }

    public final void d(Runnable runnable, C6664po c6664po, boolean z) {
        AbstractRunnableC5635lg2 c6385og2;
        int i;
        AbstractC7134rg2.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC5635lg2) {
            c6385og2 = (AbstractRunnableC5635lg2) runnable;
            c6385og2.N = nanoTime;
            c6385og2.O = c6664po;
        } else {
            c6385og2 = new C6385og2(runnable, nanoTime, c6664po);
        }
        boolean z2 = false;
        boolean z3 = c6385og2.O.N == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = V;
        long addAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        C6830qT c6830qT = currentThread instanceof C6830qT ? (C6830qT) currentThread : null;
        if (c6830qT == null || !TX2.b(c6830qT.U, this)) {
            c6830qT = null;
        }
        if (c6830qT != null && (i = c6830qT.P) != 5 && (c6385og2.O.N != 0 || i != 2)) {
            c6830qT.T = true;
            C5026jF2 c5026jF2 = c6830qT.N;
            if (z) {
                c6385og2 = c5026jF2.a(c6385og2);
            } else {
                c5026jF2.getClass();
                AbstractRunnableC5635lg2 abstractRunnableC5635lg2 = (AbstractRunnableC5635lg2) C5026jF2.b.getAndSet(c5026jF2, c6385og2);
                c6385og2 = abstractRunnableC5635lg2 == null ? null : c5026jF2.a(abstractRunnableC5635lg2);
            }
        }
        if (c6385og2 != null) {
            if (!(c6385og2.O.N == 1 ? this.S.a(c6385og2) : this.R.a(c6385og2))) {
                throw new RejectedExecutionException(AbstractC6454oy.g(new StringBuilder(), this.Q, " was terminated"));
            }
        }
        if (z && c6830qT != null) {
            z2 = true;
        }
        if (z3) {
            if (z2 || y() || w(addAndGet)) {
                return;
            }
            y();
            return;
        }
        if (z2 || y() || w(atomicLongFieldUpdater.get(this))) {
            return;
        }
        y();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g(this, runnable, false, 6);
    }

    public final void m(C6830qT c6830qT, int i, int i2) {
        while (true) {
            long j = U.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = c6830qT.c();
                    while (true) {
                        if (c == X) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        C6830qT c6830qT2 = (C6830qT) c;
                        int b = c6830qT2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = c6830qT2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                if (U.compareAndSet(this, j, i3 | j2)) {
                    return;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C5296kK1 c5296kK1 = this.T;
        int a = c5296kK1.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            C6830qT c6830qT = (C6830qT) c5296kK1.b(i6);
            if (c6830qT != null) {
                C5026jF2 c5026jF2 = c6830qT.N;
                c5026jF2.getClass();
                int i7 = C5026jF2.b.get(c5026jF2) != null ? (C5026jF2.c.get(c5026jF2) - C5026jF2.d.get(c5026jF2)) + 1 : C5026jF2.c.get(c5026jF2) - C5026jF2.d.get(c5026jF2);
                int C = AbstractC8195vw.C(c6830qT.P);
                if (C == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (C == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (C == 2) {
                    i3++;
                } else if (C == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (C == 4) {
                    i5++;
                }
            }
        }
        long j = V.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.Q);
        sb4.append('@');
        sb4.append(AbstractC6588pV.b(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.N;
        sb4.append(i8);
        sb4.append(", max = ");
        AbstractC8195vw.x(sb4, this.O, "}, Worker States {CPU = ", i, ", blocking = ");
        AbstractC8195vw.x(sb4, i2, ", parked = ", i3, ", dormant = ");
        AbstractC8195vw.x(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.R.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.S.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }

    public final boolean w(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.N;
        if (i < i2) {
            int c = c();
            if (c == 1 && i2 > 1) {
                c();
            }
            if (c > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean y() {
        R50 r50;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = U;
            long j = atomicLongFieldUpdater.get(this);
            C6830qT c6830qT = (C6830qT) this.T.b((int) (2097151 & j));
            if (c6830qT == null) {
                c6830qT = null;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = c6830qT.c();
                while (true) {
                    r50 = X;
                    if (c == r50) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    C6830qT c6830qT2 = (C6830qT) c;
                    i = c6830qT2.b();
                    if (i != 0) {
                        break;
                    }
                    c = c6830qT2.c();
                }
                if (i >= 0 && atomicLongFieldUpdater.compareAndSet(this, j, j2 | i)) {
                    c6830qT.g(r50);
                }
            }
            if (c6830qT == null) {
                return false;
            }
            if (C6830qT.V.compareAndSet(c6830qT, -1, 0)) {
                LockSupport.unpark(c6830qT);
                return true;
            }
        }
    }
}
