package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class Z implements InterfaceFutureC8790yJ0 {
    public static final boolean Q = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger R = Logger.getLogger(Z.class.getName());
    public static final AbstractC8320wQ2 S;
    public static final Object T;
    public volatile Object N;
    public volatile U O;
    public volatile Y P;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [wQ2] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    static {
        ?? r2;
        try {
            th = null;
            r2 = new V(AtomicReferenceFieldUpdater.newUpdater(Y.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(Y.class, Y.class, "b"), AtomicReferenceFieldUpdater.newUpdater(Z.class, Y.class, "P"), AtomicReferenceFieldUpdater.newUpdater(Z.class, U.class, "O"), AtomicReferenceFieldUpdater.newUpdater(Z.class, Object.class, "N"));
        } catch (Throwable th) {
            th = th;
            r2 = new Object();
        }
        S = r2;
        if (th != null) {
            R.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        T = new Object();
    }

    public static void c(Z z) {
        U u;
        U u2;
        U u3 = null;
        while (true) {
            Y y = z.P;
            if (S.d(z, y, Y.c)) {
                while (y != null) {
                    Thread thread = y.a;
                    if (thread != null) {
                        y.a = null;
                        LockSupport.unpark(thread);
                    }
                    y = y.b;
                }
                do {
                    u = z.O;
                } while (!S.b(z, u, U.d));
                while (true) {
                    u2 = u3;
                    u3 = u;
                    if (u3 == null) {
                        break;
                    }
                    u = u3.c;
                    u3.c = u2;
                }
                while (u2 != null) {
                    u3 = u2.c;
                    Runnable runnable = u2.a;
                    if (runnable instanceof W) {
                        W w = (W) runnable;
                        z = w.N;
                        if (z.N == w) {
                            if (S.c(z, w, f(w.O))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, u2.b);
                    }
                    u2 = u3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            R.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) {
        if (obj instanceof Q) {
            Throwable th = ((Q) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof T) {
            throw new ExecutionException(((T) obj).a);
        }
        if (obj == T) {
            return null;
        }
        return obj;
    }

    public static Object f(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        if (interfaceFutureC8790yJ0 instanceof Z) {
            Object obj = ((Z) interfaceFutureC8790yJ0).N;
            if (!(obj instanceof Q)) {
                return obj;
            }
            Q q = (Q) obj;
            return q.a ? q.b != null ? new Q(false, (CancellationException) q.b) : Q.d : obj;
        }
        boolean isCancelled = interfaceFutureC8790yJ0.isCancelled();
        if ((!Q) && isCancelled) {
            return Q.d;
        }
        try {
            Object g = g(interfaceFutureC8790yJ0);
            return g == null ? T : g;
        } catch (CancellationException e) {
            if (isCancelled) {
                return new Q(false, e);
            }
            return new T(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + interfaceFutureC8790yJ0, e));
        } catch (ExecutionException e2) {
            return new T(e2.getCause());
        } catch (Throwable th) {
            return new T(th);
        }
    }

    public static Object g(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        U u = this.O;
        U u2 = U.d;
        if (u != u2) {
            U u3 = new U(runnable, executor);
            do {
                u3.c = u;
                if (S.b(this, u, u3)) {
                    return;
                } else {
                    u = this.O;
                }
            } while (u != u2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        try {
            Object g = g(this);
            sb.append("SUCCESS, result=[");
            sb.append(g == this ? "this future" : String.valueOf(g));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.N;
        if (!(obj == null) && !(obj instanceof W)) {
            return false;
        }
        Q q = Q ? new Q(z, new CancellationException("Future.cancel() was called.")) : z ? Q.c : Q.d;
        Z z2 = this;
        boolean z3 = false;
        while (true) {
            if (S.c(z2, obj, q)) {
                c(z2);
                if (!(obj instanceof W)) {
                    return true;
                }
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = ((W) obj).O;
                if (!(interfaceFutureC8790yJ0 instanceof Z)) {
                    interfaceFutureC8790yJ0.cancel(z);
                    return true;
                }
                z2 = (Z) interfaceFutureC8790yJ0;
                obj = z2.N;
                if (!(obj == null) && !(obj instanceof W)) {
                    return true;
                }
                z3 = true;
            } else {
                obj = z2.N;
                if (!(obj instanceof W)) {
                    return z3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00a8 -> B:33:0x0074). Please report as a decompilation issue!!! */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.N;
            if ((obj != null) & (!(obj instanceof W))) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                Y y = this.P;
                Y y2 = Y.c;
                if (y != y2) {
                    Y y3 = new Y();
                    do {
                        AbstractC8320wQ2 abstractC8320wQ2 = S;
                        abstractC8320wQ2.e(y3, y);
                        if (abstractC8320wQ2.d(this, y, y3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.N;
                                    if ((obj2 != null) & (!(obj2 instanceof W))) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    i(y3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            i(y3);
                            j2 = 0;
                            if (nanos > j2) {
                                Object obj3 = this.N;
                                if ((obj3 != null) & (!(obj3 instanceof W))) {
                                    return e(obj3);
                                }
                                if (!Thread.interrupted()) {
                                    nanos = nanoTime - System.nanoTime();
                                    j2 = 0;
                                    if (nanos > j2) {
                                    }
                                } else {
                                    throw new InterruptedException();
                                }
                            } else {
                                String z = toString();
                                String obj4 = timeUnit.toString();
                                Locale locale = Locale.ROOT;
                                String lowerCase = obj4.toLowerCase(locale);
                                StringBuilder f = AbstractC8232w42.f(j, "Waited ", " ");
                                f.append(timeUnit.toString().toLowerCase(locale));
                                String sb = f.toString();
                                if (nanos + 1000 < 0) {
                                    String j3 = AbstractC5894mj.j(sb, " (plus ");
                                    long j4 = -nanos;
                                    long convert = timeUnit.convert(j4, TimeUnit.NANOSECONDS);
                                    long nanos2 = j4 - timeUnit.toNanos(convert);
                                    boolean z2 = convert == 0 || nanos2 > 1000;
                                    if (convert > 0) {
                                        String str = j3 + convert + " " + lowerCase;
                                        if (z2) {
                                            str = AbstractC5894mj.j(str, ",");
                                        }
                                        j3 = AbstractC5894mj.j(str, " ");
                                    }
                                    if (z2) {
                                        j3 = j3 + nanos2 + " nanoseconds ";
                                    }
                                    sb = AbstractC5894mj.j(j3, "delay)");
                                }
                                if (isDone()) {
                                    throw new TimeoutException(AbstractC5894mj.j(sb, " but future completed as timeout expired"));
                                }
                                throw new TimeoutException(AbstractC3830eU.j(sb, " for ", z));
                            }
                        } else {
                            y = this.P;
                        }
                    } while (y != y2);
                }
                return e(this.N);
            }
            j2 = 0;
            if (nanos > j2) {
            }
        } else {
            throw new InterruptedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        Object obj = this.N;
        if (obj instanceof W) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = ((W) obj).O;
            return AbstractC6454oy.g(sb, interfaceFutureC8790yJ0 == this ? "this future" : String.valueOf(interfaceFutureC8790yJ0), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void i(Y y) {
        y.a = null;
        while (true) {
            Y y2 = this.P;
            if (y2 == Y.c) {
                return;
            }
            Y y3 = null;
            while (y2 != null) {
                Y y4 = y2.b;
                if (y2.a != null) {
                    y3 = y2;
                } else if (y3 != null) {
                    y3.b = y4;
                    if (y3.a == null) {
                        break;
                    }
                } else if (!S.d(this, y2, y4)) {
                    break;
                }
                y2 = y4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.N instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof W)) & (this.N != null);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.N instanceof Q) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = h();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.N;
            if ((obj2 != null) & (!(obj2 instanceof W))) {
                return e(obj2);
            }
            Y y = this.P;
            Y y2 = Y.c;
            if (y != y2) {
                Y y3 = new Y();
                do {
                    AbstractC8320wQ2 abstractC8320wQ2 = S;
                    abstractC8320wQ2.e(y3, y);
                    if (abstractC8320wQ2.d(this, y, y3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.N;
                            } else {
                                i(y3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof W))));
                        return e(obj);
                    }
                    y = this.P;
                } while (y != y2);
            }
            return e(this.N);
        }
        throw new InterruptedException();
    }
}
