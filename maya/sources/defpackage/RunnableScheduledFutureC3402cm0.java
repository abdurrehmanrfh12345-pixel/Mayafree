package defpackage;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: cm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableScheduledFutureC3402cm0 implements RunnableScheduledFuture {
    public final AtomicReference N = new AtomicReference(null);
    public final long O;
    public final Callable P;
    public final C2477Xv Q;

    public RunnableScheduledFutureC3402cm0(Handler handler, long j, Callable callable) {
        this.O = j;
        this.P = callable;
        this.Q = AbstractC4853iY2.b(new C4526hF2(this, handler, callable));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.Q.cancel(z);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.Q.O.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(this.O - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.Q.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.Q.O.isDone();
    }

    @Override // java.util.concurrent.RunnableScheduledFuture
    public final boolean isPeriodic() {
        return false;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        C2165Uv c2165Uv = (C2165Uv) this.N.getAndSet(null);
        if (c2165Uv != null) {
            try {
                c2165Uv.b(this.P.call());
            } catch (Exception e) {
                c2165Uv.c(e);
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.Q.O.get(j, timeUnit);
    }
}
