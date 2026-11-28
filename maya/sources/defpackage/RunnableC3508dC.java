package defpackage;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: dC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC3508dC extends C2414Xf0 implements Runnable {
    public InterfaceC0138Bi P;
    public final LinkedBlockingQueue Q = new LinkedBlockingQueue(1);
    public final CountDownLatch R = new CountDownLatch(1);
    public InterfaceFutureC8790yJ0 S;
    public volatile InterfaceFutureC8790yJ0 T;

    public RunnableC3508dC(InterfaceC0138Bi interfaceC0138Bi, InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        this.P = interfaceC0138Bi;
        interfaceFutureC8790yJ0.getClass();
        this.S = interfaceFutureC8790yJ0;
    }

    public static Object c(LinkedBlockingQueue linkedBlockingQueue) {
        Object take;
        boolean z = false;
        while (true) {
            try {
                take = linkedBlockingQueue.take();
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
        return take;
    }

    @Override // defpackage.C2414Xf0, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean z2 = false;
        if (!this.N.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.Q.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = this.S;
        if (interfaceFutureC8790yJ0 != null) {
            interfaceFutureC8790yJ0.cancel(z);
        }
        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ02 = this.T;
        if (interfaceFutureC8790yJ02 != null) {
            interfaceFutureC8790yJ02.cancel(z);
        }
        return true;
    }

    @Override // defpackage.C2414Xf0, java.util.concurrent.Future
    public final Object get() {
        if (!this.N.isDone()) {
            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = this.S;
            if (interfaceFutureC8790yJ0 != null) {
                interfaceFutureC8790yJ0.get();
            }
            this.R.await();
            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ02 = this.T;
            if (interfaceFutureC8790yJ02 != null) {
                interfaceFutureC8790yJ02.get();
            }
        }
        return this.N.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        InterfaceFutureC8790yJ0 apply;
        try {
            try {
                try {
                    try {
                        try {
                            apply = this.P.apply(OJ2.e(this.S));
                            this.T = apply;
                        } catch (Exception e) {
                            C2165Uv c2165Uv = this.O;
                            if (c2165Uv != null) {
                                c2165Uv.c(e);
                            }
                        }
                    } catch (Error e2) {
                        C2165Uv c2165Uv2 = this.O;
                        if (c2165Uv2 != null) {
                            c2165Uv2.c(e2);
                        }
                    }
                } finally {
                    this.P = null;
                    this.S = null;
                    this.R.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e3) {
                Throwable cause = e3.getCause();
                C2165Uv c2165Uv3 = this.O;
                if (c2165Uv3 != null) {
                    c2165Uv3.c(cause);
                }
            }
        } catch (UndeclaredThrowableException e4) {
            Throwable cause2 = e4.getCause();
            C2165Uv c2165Uv4 = this.O;
            if (c2165Uv4 != null) {
                c2165Uv4.c(cause2);
            }
        }
        if (this.N.isCancelled()) {
            apply.cancel(((Boolean) c(this.Q)).booleanValue());
            this.T = null;
        } else {
            apply.a(new RunnableC2622Zf0((Object) this, (Object) apply, false, 3), AbstractC7102rY2.k());
        }
    }

    @Override // defpackage.C2414Xf0, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        if (!this.N.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = this.S;
            if (interfaceFutureC8790yJ0 != null) {
                long nanoTime = System.nanoTime();
                interfaceFutureC8790yJ0.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.R.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - nanoTime2);
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ02 = this.T;
                if (interfaceFutureC8790yJ02 != null) {
                    interfaceFutureC8790yJ02.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.N.get(j, timeUnit);
    }
}
