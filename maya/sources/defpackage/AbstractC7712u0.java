package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7712u0 implements InterfaceFutureC8790yJ0 {
    public static final boolean Q = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger R = Logger.getLogger(AbstractC7712u0.class.getName());
    public static final BQ2 S;
    public static final Object T;
    public volatile Object N;
    public volatile C6713q0 O;
    public volatile C7462t0 P;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [BQ2] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    static {
        ?? r2;
        try {
            th = null;
            r2 = new C6962r0(AtomicReferenceFieldUpdater.newUpdater(C7462t0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C7462t0.class, C7462t0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7712u0.class, C7462t0.class, "P"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7712u0.class, C6713q0.class, "O"), AtomicReferenceFieldUpdater.newUpdater(AbstractC7712u0.class, Object.class, "N"));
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

    public static void c(AbstractC7712u0 abstractC7712u0) {
        C7462t0 c7462t0;
        C6713q0 c6713q0;
        C6713q0 c6713q02;
        C6713q0 c6713q03;
        do {
            c7462t0 = abstractC7712u0.P;
        } while (!S.c(abstractC7712u0, c7462t0, C7462t0.c));
        while (true) {
            c6713q0 = null;
            if (c7462t0 == null) {
                break;
            }
            Thread thread = c7462t0.a;
            if (thread != null) {
                c7462t0.a = null;
                LockSupport.unpark(thread);
            }
            c7462t0 = c7462t0.b;
        }
        do {
            c6713q02 = abstractC7712u0.O;
        } while (!S.a(abstractC7712u0, c6713q02, C6713q0.d));
        while (true) {
            c6713q03 = c6713q0;
            c6713q0 = c6713q02;
            if (c6713q0 == null) {
                break;
            }
            c6713q02 = c6713q0.c;
            c6713q0.c = c6713q03;
        }
        while (c6713q03 != null) {
            C6713q0 c6713q04 = c6713q03.c;
            d(c6713q03.a, c6713q03.b);
            c6713q03 = c6713q04;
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
        if (obj instanceof C6213o0) {
            Throwable th = ((C6213o0) obj).a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof C6463p0) {
            throw new ExecutionException(((C6463p0) obj).a);
        }
        if (obj == T) {
            return null;
        }
        return obj;
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        C6713q0 c6713q0 = this.O;
        C6713q0 c6713q02 = C6713q0.d;
        if (c6713q0 != c6713q02) {
            C6713q0 c6713q03 = new C6713q0(runnable, executor);
            do {
                c6713q03.c = c6713q0;
                if (S.a(this, c6713q0, c6713q03)) {
                    return;
                } else {
                    c6713q0 = this.O;
                }
            } while (c6713q0 != c6713q02);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(obj == this ? "this future" : String.valueOf(obj));
        sb.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.N;
        if (obj != null) {
            return false;
        }
        if (!S.b(this, obj, Q ? new C6213o0(z, new CancellationException("Future.cancel() was called.")) : z ? C6213o0.b : C6213o0.c)) {
            return false;
        }
        c(this);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String f() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(C7462t0 c7462t0) {
        c7462t0.a = null;
        while (true) {
            C7462t0 c7462t02 = this.P;
            if (c7462t02 == C7462t0.c) {
                return;
            }
            C7462t0 c7462t03 = null;
            while (c7462t02 != null) {
                C7462t0 c7462t04 = c7462t02.b;
                if (c7462t02.a != null) {
                    c7462t03 = c7462t02;
                } else if (c7462t03 != null) {
                    c7462t03.b = c7462t04;
                    if (c7462t03.a == null) {
                        break;
                    }
                } else if (!S.c(this, c7462t02, c7462t04)) {
                    break;
                }
                c7462t02 = c7462t04;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.N;
            if (obj != null) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C7462t0 c7462t0 = this.P;
                C7462t0 c7462t02 = C7462t0.c;
                if (c7462t0 != c7462t02) {
                    C7462t0 c7462t03 = new C7462t0();
                    do {
                        BQ2 bq2 = S;
                        bq2.f(c7462t03, c7462t0);
                        if (bq2.c(this, c7462t0, c7462t03)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.N;
                                    if (obj2 != null) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    g(c7462t03);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(c7462t03);
                        } else {
                            c7462t0 = this.P;
                        }
                    } while (c7462t0 != c7462t02);
                }
                return e(this.N);
            }
            while (nanos > 0) {
                Object obj3 = this.N;
                if (obj3 != null) {
                    return e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String abstractC7712u0 = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            StringBuilder f = AbstractC8232w42.f(j, "Waited ", " ");
            f.append(timeUnit.toString().toLowerCase(locale));
            String sb = f.toString();
            if (nanos + 1000 < 0) {
                String j2 = AbstractC5894mj.j(sb, " (plus ");
                long j3 = -nanos;
                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit.toNanos(convert);
                boolean z = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str = j2 + convert + " " + lowerCase;
                    if (z) {
                        str = AbstractC5894mj.j(str, ",");
                    }
                    j2 = AbstractC5894mj.j(str, " ");
                }
                if (z) {
                    j2 = j2 + nanos2 + " nanoseconds ";
                }
                sb = AbstractC5894mj.j(j2, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(AbstractC5894mj.j(sb, " but future completed as timeout expired"));
            }
            throw new TimeoutException(AbstractC3830eU.j(sb, " for ", abstractC7712u0));
        }
        throw new InterruptedException();
    }

    public boolean h(Throwable th) {
        th.getClass();
        if (!S.b(this, null, new C6463p0(th))) {
            return false;
        }
        c(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.N instanceof C6213o0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.N != null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.N instanceof C6213o0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = f();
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
            if (obj2 != null) {
                return e(obj2);
            }
            C7462t0 c7462t0 = this.P;
            C7462t0 c7462t02 = C7462t0.c;
            if (c7462t0 != c7462t02) {
                C7462t0 c7462t03 = new C7462t0();
                do {
                    BQ2 bq2 = S;
                    bq2.f(c7462t03, c7462t0);
                    if (bq2.c(this, c7462t0, c7462t03)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.N;
                            } else {
                                g(c7462t03);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    c7462t0 = this.P;
                } while (c7462t0 != c7462t02);
            }
            return e(this.N);
        }
        throw new InterruptedException();
    }
}
