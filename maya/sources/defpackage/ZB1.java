package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class ZB1 extends AbstractC5933ms2 {
    public static final XB1 s = new Object();
    public static final ScheduledExecutorServiceC3653dm0 t = AbstractC7102rY2.n();
    public YB1 m;
    public Executor n;
    public C4083fU1 o;
    public C5447kw0 p;
    public C2300Wc2 q;
    public C5373kd2 r;

    public final void C() {
        C5447kw0 c5447kw0 = this.p;
        if (c5447kw0 != null) {
            c5447kw0.a();
            this.p = null;
        }
        C2300Wc2 c2300Wc2 = this.q;
        if (c2300Wc2 != null) {
            AbstractC2811aP2.a();
            c2300Wc2.d();
            c2300Wc2.o = true;
            this.q = null;
        }
        this.r = null;
    }

    public final C4083fU1 D(String str, C2758aC1 c2758aC1, C1086Kl c1086Kl) {
        Rect rect;
        AbstractC2811aP2.a();
        InterfaceC1030Jx c = c();
        Objects.requireNonNull(c);
        C();
        AbstractC9082zT2.h(null, this.q == null);
        Matrix matrix = this.j;
        boolean g = c.g();
        Size size = c1086Kl.a;
        Rect rect2 = this.i;
        if (rect2 != null) {
            rect = rect2;
        } else {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        C2300Wc2 c2300Wc2 = new C2300Wc2(1, 34, c1086Kl, matrix, g, rect, h(c, l(c)), b(), c.g() && l(c));
        this.q = c2300Wc2;
        c2300Wc2.a(new WB1(this, 0));
        C5373kd2 c2 = this.q.c(c);
        this.r = c2;
        this.p = c2.k;
        if (this.m != null) {
            InterfaceC1030Jx c3 = c();
            C2300Wc2 c2300Wc22 = this.q;
            if (c3 != null && c2300Wc22 != null) {
                c2300Wc22.g(h(c3, l(c3)), b());
            }
            YB1 yb1 = this.m;
            yb1.getClass();
            C5373kd2 c5373kd2 = this.r;
            c5373kd2.getClass();
            this.n.execute(new RunnableC4731i40(14, yb1, c5373kd2));
        }
        C4083fU1 e = C4083fU1.e(c2758aC1, c1086Kl.a);
        C5207jz c5207jz = e.b;
        c5207jz.getClass();
        c5207jz.b.p(C5458kz.k, c1086Kl.c);
        InterfaceC5814mP interfaceC5814mP = c1086Kl.d;
        if (interfaceC5814mP != null) {
            c5207jz.c(interfaceC5814mP);
        }
        if (this.m != null) {
            e.c(this.p, c1086Kl.b);
        }
        e.a(new C1011Js0(this, str, c2758aC1, c1086Kl, 2));
        return e;
    }

    public final void E(YB1 yb1) {
        AbstractC2811aP2.a();
        if (yb1 == null) {
            this.m = null;
            this.c = 2;
            p();
            return;
        }
        this.m = yb1;
        this.n = t;
        C1086Kl c1086Kl = this.g;
        if ((c1086Kl != null ? c1086Kl.a : null) != null) {
            C4083fU1 D = D(e(), (C2758aC1) this.f, this.g);
            this.o = D;
            B(D.d());
            o();
        }
        n();
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 f(boolean z, InterfaceC7432ss2 interfaceC7432ss2) {
        s.getClass();
        C2758aC1 c2758aC1 = XB1.a;
        InterfaceC5814mP a = interfaceC7432ss2.a(c2758aC1.l(), 1);
        if (z) {
            a = InterfaceC5814mP.t(a, c2758aC1);
        }
        if (a == null) {
            return null;
        }
        return new C2758aC1(C7411sn1.e(((C1322Ms0) j(a)).b));
    }

    @Override // defpackage.AbstractC5933ms2
    public final int h(InterfaceC1030Jx interfaceC1030Jx, boolean z) {
        if (interfaceC1030Jx.g()) {
            return super.h(interfaceC1030Jx, z);
        }
        return 0;
    }

    @Override // defpackage.AbstractC5933ms2
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP) {
        return new C1322Ms0(C0120Bd1.m(interfaceC5814mP), 2);
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2) {
        ((C0120Bd1) interfaceC6433os2.a()).p(InterfaceC3684du0.j, 34);
        return interfaceC6433os2.b();
    }

    public final String toString() {
        return "Preview:".concat(g());
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl v(InterfaceC5814mP interfaceC5814mP) {
        this.o.b(interfaceC5814mP);
        B(this.o.d());
        C1476Oe2 a = this.g.a();
        a.R = interfaceC5814mP;
        return a.g();
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl w(C1086Kl c1086Kl) {
        C4083fU1 D = D(e(), (C2758aC1) this.f, c1086Kl);
        this.o = D;
        B(D.d());
        return c1086Kl;
    }

    @Override // defpackage.AbstractC5933ms2
    public final void x() {
        C();
    }

    @Override // defpackage.AbstractC5933ms2
    public final void z(Rect rect) {
        this.i = rect;
        InterfaceC1030Jx c = c();
        C2300Wc2 c2300Wc2 = this.q;
        if (c == null || c2300Wc2 == null) {
            return;
        }
        c2300Wc2.g(h(c, l(c)), b());
    }
}
