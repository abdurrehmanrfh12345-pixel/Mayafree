package defpackage;

import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: kd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5373kd2 {
    public static final Range o = C1086Kl.e;
    public final Object a = new Object();
    public final Size b;
    public final V10 c;
    public final Range d;
    public final InterfaceC1030Jx e;
    public final C2477Xv f;
    public final C2165Uv g;
    public final C2477Xv h;
    public final C2165Uv i;
    public final C2165Uv j;
    public final C5447kw0 k;
    public C1813Rl l;
    public InterfaceC5122jd2 m;
    public Executor n;

    public C5373kd2(Size size, InterfaceC1030Jx interfaceC1030Jx, V10 v10, Range range, RunnableC1884Sc2 runnableC1884Sc2) {
        this.b = size;
        this.e = interfaceC1030Jx;
        this.c = v10;
        this.d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        final int i = 0;
        C2477Xv b = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: gd2
            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i) {
                    case 0:
                        atomicReference.set(c2165Uv);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference.set(c2165Uv);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-status");
                    default:
                        atomicReference.set(c2165Uv);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-Surface");
                }
            }
        });
        C2165Uv c2165Uv = (C2165Uv) atomicReference.get();
        c2165Uv.getClass();
        this.j = c2165Uv;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        final int i2 = 1;
        C2477Xv b2 = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: gd2
            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv2) {
                switch (i2) {
                    case 0:
                        atomicReference2.set(c2165Uv2);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference2.set(c2165Uv2);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-status");
                    default:
                        atomicReference2.set(c2165Uv2);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.h = b2;
        OJ2.a(b2, new C6510pB1(16, c2165Uv, b), AbstractC7102rY2.k());
        C2165Uv c2165Uv2 = (C2165Uv) atomicReference2.get();
        c2165Uv2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        final int i3 = 2;
        C2477Xv b3 = AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: gd2
            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv22) {
                switch (i3) {
                    case 0:
                        atomicReference3.set(c2165Uv22);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-cancellation");
                    case 1:
                        atomicReference3.set(c2165Uv22);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-status");
                    default:
                        atomicReference3.set(c2165Uv22);
                        return AbstractC6454oy.g(new StringBuilder(), str, "-Surface");
                }
            }
        });
        this.f = b3;
        C2165Uv c2165Uv3 = (C2165Uv) atomicReference3.get();
        c2165Uv3.getClass();
        this.g = c2165Uv3;
        C5447kw0 c5447kw0 = new C5447kw0(this, size);
        this.k = c5447kw0;
        InterfaceFutureC8790yJ0 g = OJ2.g(c5447kw0.e);
        OJ2.a(b3, new C0556Fi1(g, c2165Uv2, str, 12), AbstractC7102rY2.k());
        g.a(new ZV(this, 1), AbstractC7102rY2.k());
        ExecutorC5600lY k = AbstractC7102rY2.k();
        AtomicReference atomicReference4 = new AtomicReference(null);
        OJ2.a(AbstractC4853iY2.b(new C0922Iw(6, this, atomicReference4)), new C2258Vs0(runnableC1884Sc2, 22), k);
        C2165Uv c2165Uv4 = (C2165Uv) atomicReference4.get();
        c2165Uv4.getClass();
        this.i = c2165Uv4;
    }

    public final boolean a() {
        return this.f.O.isDone();
    }

    public final void b(final Surface surface, Executor executor, final PQ pq) {
        if (!this.g.b(surface)) {
            C2477Xv c2477Xv = this.f;
            if (!c2477Xv.isCancelled()) {
                AbstractC9082zT2.h(null, c2477Xv.O.isDone());
                try {
                    c2477Xv.get();
                    final int i = 0;
                    executor.execute(new Runnable() { // from class: hd2
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i) {
                                case 0:
                                    pq.a(new C1709Ql(3, surface));
                                    return;
                                default:
                                    pq.a(new C1709Ql(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                } catch (InterruptedException | ExecutionException unused) {
                    final int i2 = 1;
                    executor.execute(new Runnable() { // from class: hd2
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i2) {
                                case 0:
                                    pq.a(new C1709Ql(3, surface));
                                    return;
                                default:
                                    pq.a(new C1709Ql(4, surface));
                                    return;
                            }
                        }
                    });
                    return;
                }
            }
        }
        OJ2.a(this.h, new C4275gF2(16, pq, surface), executor);
    }

    public final void c(Executor executor, InterfaceC5122jd2 interfaceC5122jd2) {
        C1813Rl c1813Rl;
        synchronized (this.a) {
            this.m = interfaceC5122jd2;
            this.n = executor;
            c1813Rl = this.l;
        }
        if (c1813Rl != null) {
            executor.execute(new RunnableC4120fd2(interfaceC5122jd2, c1813Rl, 1));
        }
    }

    public final void d() {
        this.g.c(new Exception("Surface request will not complete."));
    }
}
