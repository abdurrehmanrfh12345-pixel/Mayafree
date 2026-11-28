package defpackage;

import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: gj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4392gj {
    public final ExecutorC3081bU1 a;
    public final C2673Zs d;
    public final VY1 e;
    public final long f;
    public boolean i;
    public Executor j;
    public C6527pF2 k;
    public C4480h40 l;
    public C6510pB1 m;
    public C4141fj n;
    public boolean o;
    public long p;
    public boolean q;
    public boolean r;
    public byte[] s;
    public double t;
    public final int v;
    public final AtomicReference b = new AtomicReference(null);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public int g = 1;
    public EnumC2361Ws h = EnumC2361Ws.O;
    public long u = 0;

    public C4392gj(C1289Mk c1289Mk, ExecutorC3081bU1 executorC3081bU1, Context context) {
        ExecutorC3081bU1 executorC3081bU12 = new ExecutorC3081bU1(executorC3081bU1);
        this.a = executorC3081bU12;
        this.f = TimeUnit.MILLISECONDS.toNanos(3000L);
        try {
            C2673Zs c2673Zs = new C2673Zs(new C5644lj(c1289Mk, context), c1289Mk);
            this.d = c2673Zs;
            c2673Zs.g(new CP(this, 11), executorC3081bU12);
            this.e = new VY1(c1289Mk);
            this.v = c1289Mk.d;
        } catch (C4893ij | IllegalArgumentException e) {
            throw new Exception("Unable to create AudioStream", e);
        }
    }

    public final void a() {
        Executor executor = this.j;
        C6527pF2 c6527pF2 = this.k;
        if (executor == null || c6527pF2 == null) {
            return;
        }
        boolean z = this.r || this.o || this.q;
        if (Objects.equals(this.b.getAndSet(Boolean.valueOf(z)), Boolean.valueOf(z))) {
            return;
        }
        executor.execute(new RunnableC3890ej(c6527pF2, z, 0));
    }

    public final void b(C4480h40 c4480h40) {
        C4480h40 c4480h402 = this.l;
        EnumC2361Ws enumC2361Ws = null;
        if (c4480h402 != null) {
            C4141fj c4141fj = this.n;
            Objects.requireNonNull(c4141fj);
            c4480h402.d(c4141fj);
            this.l = null;
            this.n = null;
            this.m = null;
            this.h = EnumC2361Ws.O;
            d();
        }
        if (c4480h40 != null) {
            this.l = c4480h40;
            this.n = new C4141fj(this, c4480h40);
            this.m = new C6510pB1(this, c4480h40, false, 2);
            try {
                InterfaceFutureC8790yJ0 b = c4480h40.b();
                if (((C2477Xv) b).O.isDone()) {
                    enumC2361Ws = (EnumC2361Ws) ((C2477Xv) b).O.get();
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
            if (enumC2361Ws != null) {
                this.h = enumC2361Ws;
                d();
            }
            this.l.c(this.a, this.n);
        }
    }

    public final void c() {
        C4480h40 c4480h40 = this.l;
        Objects.requireNonNull(c4480h40);
        C2477Xv b = AbstractC4853iY2.b(new C3727e40(c4480h40, 1));
        C6510pB1 c6510pB1 = this.m;
        Objects.requireNonNull(c6510pB1);
        OJ2.a(b, c6510pB1, this.a);
    }

    public final void d() {
        int i = this.g;
        C2673Zs c2673Zs = this.d;
        if (i != 2) {
            if (this.i) {
                this.i = false;
                c2673Zs.f();
                return;
            }
            return;
        }
        boolean z = this.h == EnumC2361Ws.N;
        boolean z2 = !z;
        Executor executor = this.j;
        C6527pF2 c6527pF2 = this.k;
        if (executor != null && c6527pF2 != null && this.c.getAndSet(z2) != z2) {
            executor.execute(new Q9(c6527pF2, z2));
        }
        if (!z) {
            if (this.i) {
                this.i = false;
                c2673Zs.f();
                return;
            }
            return;
        }
        if (this.i) {
            return;
        }
        try {
            c2673Zs.d();
            this.o = false;
        } catch (C4893ij unused) {
            this.o = true;
            this.e.d();
            this.p = System.nanoTime();
            a();
        }
        this.i = true;
        c();
    }
}
