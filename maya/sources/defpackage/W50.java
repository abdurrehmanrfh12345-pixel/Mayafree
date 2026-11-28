package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class W50 extends V50 implements InterfaceC6842qW {
    public final Executor O;

    public W50(Executor executor) {
        Method method;
        this.O = executor;
        Method method2 = AbstractC5063jP.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = AbstractC5063jP.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.InterfaceC6842qW
    public final BY c0(long j, Runnable runnable, InterfaceC5580lT interfaceC5580lT) {
        Executor executor = this.O;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC3599dY2.b(interfaceC5580lT, cancellationException);
            }
        }
        return scheduledFuture != null ? new AY(scheduledFuture) : DV.V.c0(j, runnable, interfaceC5580lT);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.O;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof W50) && ((W50) obj).O == this.O;
    }

    public final int hashCode() {
        return System.identityHashCode(this.O);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        try {
            this.O.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            AbstractC3599dY2.b(interfaceC5580lT, cancellationException);
            AbstractC7349sY.b.s0(interfaceC5580lT, runnable);
        }
    }

    @Override // defpackage.AbstractC5830mT
    public final String toString() {
        return this.O.toString();
    }

    @Override // defpackage.InterfaceC6842qW
    public final void w(long j, C1865Ry c1865Ry) {
        Executor executor = this.O;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new RunnableC2622Zf0(11, this, c1865Ry), j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                AbstractC3599dY2.b(c1865Ry.R, cancellationException);
            }
        }
        if (scheduledFuture != null) {
            AbstractC7602tY2.b(c1865Ry, new C1034Jy(scheduledFuture, 0));
        } else {
            DV.V.w(j, c1865Ry);
        }
    }
}
