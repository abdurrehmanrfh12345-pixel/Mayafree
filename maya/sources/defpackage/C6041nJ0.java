package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: nJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6041nJ0 implements InterfaceFutureC8790yJ0 {
    public List N;
    public ArrayList O;
    public final boolean P;
    public final AtomicInteger Q;
    public final C2477Xv R = AbstractC4853iY2.b(new C0123Be0(this, 13));
    public C2165Uv S;

    public C6041nJ0(ArrayList arrayList, boolean z, ExecutorC5600lY executorC5600lY) {
        this.N = arrayList;
        this.O = new ArrayList(arrayList.size());
        this.P = z;
        this.Q = new AtomicInteger(arrayList.size());
        a(new RunnableC3353ca(this, 8), AbstractC7102rY2.k());
        if (this.N.isEmpty()) {
            this.S.b(new ArrayList(this.O));
            return;
        }
        for (int i = 0; i < this.N.size(); i++) {
            this.O.add(null);
        }
        List list = this.N;
        for (int i2 = 0; i2 < list.size(); i2++) {
            InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) list.get(i2);
            interfaceFutureC8790yJ0.a(new RunnableC5127jf(this, i2, interfaceFutureC8790yJ0, 1), executorC5600lY);
        }
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        this.R.O.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        List list = this.N;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceFutureC8790yJ0) it.next()).cancel(z);
            }
        }
        return this.R.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return (List) this.R.O.get(j, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.R.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.R.O.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        List<InterfaceFutureC8790yJ0> list = this.N;
        if (list != null && !isDone()) {
            loop0: for (InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 : list) {
                while (!interfaceFutureC8790yJ0.isDone()) {
                    try {
                        interfaceFutureC8790yJ0.get();
                    } catch (Error e) {
                        throw e;
                    } catch (InterruptedException e2) {
                        throw e2;
                    } catch (Throwable unused) {
                        if (this.P) {
                            break loop0;
                        }
                    }
                }
            }
        }
        return (List) this.R.O.get();
    }
}
