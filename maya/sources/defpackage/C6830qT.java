package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: qT, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6830qT extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater V = AtomicIntegerFieldUpdater.newUpdater(C6830qT.class, "workerCtl$volatile");
    public final C5026jF2 N;
    public final UG1 O;
    public int P;
    public long Q;
    public long R;
    public int S;
    public boolean T;
    public final /* synthetic */ ExecutorC7079rT U;
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, UG1] */
    public C6830qT(ExecutorC7079rT executorC7079rT, int i) {
        this.U = executorC7079rT;
        setDaemon(true);
        setContextClassLoader(executorC7079rT.getClass().getClassLoader());
        this.N = new C5026jF2();
        this.O = new Object();
        this.P = 4;
        this.nextParkedWorker = ExecutorC7079rT.X;
        int nanoTime = (int) System.nanoTime();
        this.S = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final AbstractRunnableC5635lg2 a(boolean z) {
        AbstractRunnableC5635lg2 e;
        AbstractRunnableC5635lg2 e2;
        ExecutorC7079rT executorC7079rT;
        long j;
        int i = this.P;
        AbstractRunnableC5635lg2 abstractRunnableC5635lg2 = null;
        C5026jF2 c5026jF2 = this.N;
        ExecutorC7079rT executorC7079rT2 = this.U;
        if (i != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7079rT.V;
            do {
                executorC7079rT = this.U;
                j = atomicLongFieldUpdater.get(executorC7079rT);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c5026jF2.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5026jF2.b;
                        AbstractRunnableC5635lg2 abstractRunnableC5635lg22 = (AbstractRunnableC5635lg2) atomicReferenceFieldUpdater.get(c5026jF2);
                        if (abstractRunnableC5635lg22 == null || abstractRunnableC5635lg22.O.N != 1) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(c5026jF2, abstractRunnableC5635lg22, null)) {
                            if (atomicReferenceFieldUpdater.get(c5026jF2) != abstractRunnableC5635lg22) {
                                break;
                            }
                        }
                        abstractRunnableC5635lg2 = abstractRunnableC5635lg22;
                    }
                    int i2 = C5026jF2.d.get(c5026jF2);
                    int i3 = C5026jF2.c.get(c5026jF2);
                    while (true) {
                        if (i2 == i3 || C5026jF2.e.get(c5026jF2) == 0) {
                            break;
                        }
                        i3--;
                        AbstractRunnableC5635lg2 c = c5026jF2.c(i3, true);
                        if (c != null) {
                            abstractRunnableC5635lg2 = c;
                            break;
                        }
                    }
                    if (abstractRunnableC5635lg2 != null) {
                        return abstractRunnableC5635lg2;
                    }
                    AbstractRunnableC5635lg2 abstractRunnableC5635lg23 = (AbstractRunnableC5635lg2) executorC7079rT2.S.d();
                    return abstractRunnableC5635lg23 == null ? i(1) : abstractRunnableC5635lg23;
                }
            } while (!ExecutorC7079rT.V.compareAndSet(executorC7079rT, j, j - 4398046511104L));
            this.P = 1;
        }
        if (z) {
            boolean z2 = d(executorC7079rT2.N * 2) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            c5026jF2.getClass();
            AbstractRunnableC5635lg2 abstractRunnableC5635lg24 = (AbstractRunnableC5635lg2) C5026jF2.b.getAndSet(c5026jF2, null);
            if (abstractRunnableC5635lg24 == null) {
                abstractRunnableC5635lg24 = c5026jF2.b();
            }
            if (abstractRunnableC5635lg24 != null) {
                return abstractRunnableC5635lg24;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            AbstractRunnableC5635lg2 e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.S;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.S = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i5 & i6 : (i5 & Reader.READ_DONE) % i;
    }

    public final AbstractRunnableC5635lg2 e() {
        int d = d(2);
        ExecutorC7079rT executorC7079rT = this.U;
        if (d == 0) {
            AbstractRunnableC5635lg2 abstractRunnableC5635lg2 = (AbstractRunnableC5635lg2) executorC7079rT.R.d();
            return abstractRunnableC5635lg2 != null ? abstractRunnableC5635lg2 : (AbstractRunnableC5635lg2) executorC7079rT.S.d();
        }
        AbstractRunnableC5635lg2 abstractRunnableC5635lg22 = (AbstractRunnableC5635lg2) executorC7079rT.S.d();
        return abstractRunnableC5635lg22 != null ? abstractRunnableC5635lg22 : (AbstractRunnableC5635lg2) executorC7079rT.R.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.U.Q);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i) {
        int i2 = this.P;
        boolean z = i2 == 1;
        if (z) {
            ExecutorC7079rT.V.addAndGet(this.U, 4398046511104L);
        }
        if (i2 != i) {
            this.P = i;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0082, code lost:
    
        r19 = r6;
        r6 = -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractRunnableC5635lg2 i(int i) {
        int i2;
        AbstractRunnableC5635lg2 abstractRunnableC5635lg2;
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7079rT.V;
        ExecutorC7079rT executorC7079rT = this.U;
        int i3 = (int) (atomicLongFieldUpdater.get(executorC7079rT) & 2097151);
        AbstractRunnableC5635lg2 abstractRunnableC5635lg22 = null;
        if (i3 < 2) {
            return null;
        }
        int d = d(i3);
        int i4 = 0;
        long j2 = Long.MAX_VALUE;
        while (i4 < i3) {
            int i5 = d + 1;
            if (i5 > i3) {
                i5 = 1;
            }
            C6830qT c6830qT = (C6830qT) executorC7079rT.T.b(i5);
            if (c6830qT == null || c6830qT == this) {
                i2 = i5;
            } else {
                C5026jF2 c5026jF2 = c6830qT.N;
                if (i == 3) {
                    abstractRunnableC5635lg2 = c5026jF2.b();
                } else {
                    c5026jF2.getClass();
                    int i6 = C5026jF2.d.get(c5026jF2);
                    int i7 = C5026jF2.c.get(c5026jF2);
                    boolean z = i == 1;
                    while (i6 != i7 && (!z || C5026jF2.e.get(c5026jF2) != 0)) {
                        int i8 = i6 + 1;
                        abstractRunnableC5635lg2 = c5026jF2.c(i6, z);
                        if (abstractRunnableC5635lg2 != null) {
                            break;
                        }
                        i6 = i8;
                    }
                    abstractRunnableC5635lg2 = abstractRunnableC5635lg22;
                }
                UG1 ug1 = this.O;
                if (abstractRunnableC5635lg2 == null) {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5026jF2.b;
                        AbstractRunnableC5635lg2 abstractRunnableC5635lg23 = (AbstractRunnableC5635lg2) atomicReferenceFieldUpdater.get(c5026jF2);
                        if (abstractRunnableC5635lg23 == null) {
                            break;
                        }
                        if (((abstractRunnableC5635lg23.O.N == 1 ? 1 : 2) & i) == 0) {
                            break;
                        }
                        AbstractC7134rg2.f.getClass();
                        i2 = i5;
                        long nanoTime = System.nanoTime() - abstractRunnableC5635lg23.N;
                        long j3 = AbstractC7134rg2.b;
                        if (nanoTime < j3) {
                            j = j3 - nanoTime;
                            abstractRunnableC5635lg22 = null;
                            break;
                        }
                        do {
                            abstractRunnableC5635lg22 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(c5026jF2, abstractRunnableC5635lg23, null)) {
                                ug1.N = abstractRunnableC5635lg23;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(c5026jF2) == abstractRunnableC5635lg23);
                        i5 = i2;
                        abstractRunnableC5635lg22 = null;
                    }
                } else {
                    ug1.N = abstractRunnableC5635lg2;
                    i2 = i5;
                }
                j = -1;
                if (j == -1) {
                    AbstractRunnableC5635lg2 abstractRunnableC5635lg24 = (AbstractRunnableC5635lg2) ug1.N;
                    ug1.N = abstractRunnableC5635lg22;
                    return abstractRunnableC5635lg24;
                }
                if (j > 0) {
                    j2 = Math.min(j2, j);
                }
            }
            i4++;
            d = i2;
            abstractRunnableC5635lg22 = null;
        }
        if (j2 == Long.MAX_VALUE) {
            j2 = 0;
        }
        this.R = j2;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        int i;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                ExecutorC7079rT executorC7079rT = this.U;
                executorC7079rT.getClass();
                int i2 = 5;
                if (ExecutorC7079rT.W.get(executorC7079rT) == 0 && this.P != 5) {
                    AbstractRunnableC5635lg2 a = a(this.T);
                    int i3 = 3;
                    if (a != null) {
                        this.R = 0L;
                        int i4 = a.O.N;
                        this.Q = 0L;
                        if (this.P == 3) {
                            this.P = 2;
                        }
                        ExecutorC7079rT executorC7079rT2 = this.U;
                        if (i4 != 0 && h(2) && !executorC7079rT2.y() && !executorC7079rT2.w(ExecutorC7079rT.V.get(executorC7079rT2))) {
                            executorC7079rT2.y();
                        }
                        executorC7079rT2.getClass();
                        try {
                            a.run();
                        } catch (Throwable th) {
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
                        }
                        if (i4 != 0) {
                            ExecutorC7079rT.V.addAndGet(executorC7079rT2, -2097152L);
                            if (this.P != 5) {
                                this.P = 4;
                            }
                        }
                    } else {
                        this.T = false;
                        if (this.R == 0) {
                            Object obj = this.nextParkedWorker;
                            R50 r50 = ExecutorC7079rT.X;
                            if (obj != r50) {
                                V.set(this, -1);
                                while (this.nextParkedWorker != ExecutorC7079rT.X) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = V;
                                    if (atomicIntegerFieldUpdater.get(this) == -1) {
                                        ExecutorC7079rT executorC7079rT3 = this.U;
                                        executorC7079rT3.getClass();
                                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = ExecutorC7079rT.W;
                                        if (atomicIntegerFieldUpdater2.get(executorC7079rT3) == 0 && this.P != i2) {
                                            h(i3);
                                            Thread.interrupted();
                                            if (this.Q == 0) {
                                                this.Q = System.nanoTime() + this.U.P;
                                            }
                                            LockSupport.parkNanos(this.U.P);
                                            if (System.nanoTime() - this.Q >= 0) {
                                                this.Q = 0L;
                                                ExecutorC7079rT executorC7079rT4 = this.U;
                                                synchronized (executorC7079rT4.T) {
                                                    try {
                                                        if (!(atomicIntegerFieldUpdater2.get(executorC7079rT4) != 0)) {
                                                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = ExecutorC7079rT.V;
                                                            if (((int) (atomicLongFieldUpdater2.get(executorC7079rT4) & 2097151)) > executorC7079rT4.N) {
                                                                if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                                    int i5 = this.indexInArray;
                                                                    f(0);
                                                                    executorC7079rT4.m(this, i5, 0);
                                                                    int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(executorC7079rT4) & 2097151);
                                                                    if (andDecrement != i5) {
                                                                        C6830qT c6830qT = (C6830qT) executorC7079rT4.T.b(andDecrement);
                                                                        executorC7079rT4.T.c(i5, c6830qT);
                                                                        c6830qT.f(i5);
                                                                        executorC7079rT4.m(c6830qT, andDecrement, i5);
                                                                    }
                                                                    executorC7079rT4.T.c(andDecrement, null);
                                                                    this.P = 5;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                            }
                                            i2 = 5;
                                            i3 = 3;
                                        }
                                    }
                                }
                            } else {
                                ExecutorC7079rT executorC7079rT5 = this.U;
                                executorC7079rT5.getClass();
                                if (this.nextParkedWorker == r50) {
                                    do {
                                        atomicLongFieldUpdater = ExecutorC7079rT.U;
                                        j = atomicLongFieldUpdater.get(executorC7079rT5);
                                        i = this.indexInArray;
                                        this.nextParkedWorker = executorC7079rT5.T.b((int) (j & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(executorC7079rT5, j, ((j + 2097152) & (-2097152)) | i));
                                }
                            }
                        } else {
                            if (z) {
                                h(3);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.R);
                                this.R = 0L;
                                break;
                            }
                            z = true;
                        }
                    }
                }
            }
        }
        h(5);
    }
}
