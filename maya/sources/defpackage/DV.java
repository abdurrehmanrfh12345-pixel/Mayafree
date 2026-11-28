package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class DV extends AbstractC7984v50 implements Runnable {
    public static final DV V;
    public static final long W;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX WARN: Type inference failed for: r0v0, types: [v50, DV, w50] */
    static {
        Long l;
        ?? abstractC7984v50 = new AbstractC7984v50();
        V = abstractC7984v50;
        abstractC7984v50.y0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        W = timeUnit.toNanos(l.longValue());
    }

    @Override // defpackage.AbstractC8234w50
    public final void C0(long j, AbstractRunnableC7484t50 abstractRunnableC7484t50) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // defpackage.AbstractC7984v50
    public final void D0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.D0(runnable);
    }

    public final synchronized void H0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            AbstractC7984v50.S.set(this, null);
            AbstractC7984v50.T.set(this, null);
            notifyAll();
        }
    }

    @Override // defpackage.AbstractC7984v50, defpackage.InterfaceC6842qW
    public final BY c0(long j, Runnable runnable, InterfaceC5580lT interfaceC5580lT) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return C0756Hg1.N;
        }
        long nanoTime = System.nanoTime();
        C7234s50 c7234s50 = new C7234s50(j2 + nanoTime, runnable);
        G0(nanoTime, c7234s50);
        return c7234s50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean F0;
        AbstractC0465El2.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (F0) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                long j2 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long A0 = A0();
                    if (A0 == j) {
                        long nanoTime = System.nanoTime();
                        if (j2 == j) {
                            j2 = W + nanoTime;
                        }
                        long j3 = j2 - nanoTime;
                        if (j3 <= 0) {
                            _thread = null;
                            H0();
                            if (F0()) {
                                return;
                            }
                            x0();
                            return;
                        }
                        A0 = BU2.i(A0, j3);
                    } else {
                        j2 = Long.MAX_VALUE;
                    }
                    if (A0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            H0();
                            if (F0()) {
                                return;
                            }
                            x0();
                            return;
                        }
                        LockSupport.parkNanos(this, A0);
                    }
                    j = Long.MAX_VALUE;
                }
            }
        } finally {
            _thread = null;
            H0();
            if (!F0()) {
                x0();
            }
        }
    }

    @Override // defpackage.AbstractC7984v50, defpackage.AbstractC8234w50
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.AbstractC8234w50
    public final Thread x0() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(DV.class.getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }
}
