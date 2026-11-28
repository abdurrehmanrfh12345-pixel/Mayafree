package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* renamed from: Wc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2300Wc2 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final C1086Kl g;
    public int h;
    public int i;
    public C3619dd2 j;
    public C5373kd2 l;
    public C2196Vc2 m;
    public boolean k = false;
    public final HashSet n = new HashSet();
    public boolean o = false;

    public C2300Wc2(int i, int i2, C1086Kl c1086Kl, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = c1086Kl;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.m = new C2196Vc2(c1086Kl.a, i2);
    }

    public final void a(Runnable runnable) {
        AbstractC2811aP2.a();
        b();
        this.n.add(runnable);
    }

    public final void b() {
        AbstractC9082zT2.h("Edge is already closed.", !this.o);
    }

    public final C5373kd2 c(InterfaceC1030Jx interfaceC1030Jx) {
        AbstractC2811aP2.a();
        b();
        C1086Kl c1086Kl = this.g;
        C5373kd2 c5373kd2 = new C5373kd2(c1086Kl.a, interfaceC1030Jx, c1086Kl.b, c1086Kl.c, new RunnableC1884Sc2(this, 0));
        try {
            C5447kw0 c5447kw0 = c5373kd2.k;
            if (this.m.f(c5447kw0, new RunnableC1884Sc2(this, 1))) {
                OJ2.g(this.m.e).a(new RunnableC4340gW(c5447kw0, 1), AbstractC7102rY2.k());
            }
            this.l = c5373kd2;
            f();
            return c5373kd2;
        } catch (C4591hW e) {
            throw new AssertionError("Surface is somehow already closed", e);
        } catch (RuntimeException e2) {
            c5373kd2.d();
            throw e2;
        }
    }

    public final void d() {
        AbstractC2811aP2.a();
        this.m.a();
        C3619dd2 c3619dd2 = this.j;
        if (c3619dd2 != null) {
            c3619dd2.c();
            this.j = null;
        }
    }

    public final void e() {
        boolean z;
        AbstractC2811aP2.a();
        b();
        C2196Vc2 c2196Vc2 = this.m;
        c2196Vc2.getClass();
        AbstractC2811aP2.a();
        if (c2196Vc2.p == null) {
            synchronized (c2196Vc2.a) {
                z = c2196Vc2.c;
            }
            if (!z) {
                return;
            }
        }
        d();
        this.k = false;
        this.m = new C2196Vc2(this.g.a, this.a);
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public final void f() {
        InterfaceC5122jd2 interfaceC5122jd2;
        Executor executor;
        AbstractC2811aP2.a();
        C5373kd2 c5373kd2 = this.l;
        if (c5373kd2 != null) {
            C1813Rl c1813Rl = new C1813Rl(this.d, this.i, this.h, this.c, this.b, this.e);
            synchronized (c5373kd2.a) {
                c5373kd2.l = c1813Rl;
                interfaceC5122jd2 = c5373kd2.m;
                executor = c5373kd2.n;
            }
            if (interfaceC5122jd2 == null || executor == null) {
                return;
            }
            executor.execute(new RunnableC4120fd2(interfaceC5122jd2, c1813Rl, 0));
        }
    }

    public final void g(final int i, final int i2) {
        Runnable runnable = new Runnable() { // from class: Tc2
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C2300Wc2 c2300Wc2 = C2300Wc2.this;
                int i3 = c2300Wc2.i;
                int i4 = i;
                boolean z2 = true;
                if (i3 != i4) {
                    c2300Wc2.i = i4;
                    z = true;
                } else {
                    z = false;
                }
                int i5 = c2300Wc2.h;
                int i6 = i2;
                if (i5 != i6) {
                    c2300Wc2.h = i6;
                } else {
                    z2 = z;
                }
                if (z2) {
                    c2300Wc2.f();
                }
            }
        };
        if (AbstractC2811aP2.d()) {
            runnable.run();
        } else {
            AbstractC9082zT2.h("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
