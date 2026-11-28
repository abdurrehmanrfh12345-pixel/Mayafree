package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.ImageReader;
import android.util.Range;
import android.util.Size;
import java.util.concurrent.Executor;

/* renamed from: Ps0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634Ps0 extends AbstractC5933ms2 {
    public static final C1426Ns0 r = new Object();
    public final AbstractC1946Ss0 m;
    public final Object n;
    public InterfaceC1115Ks0 o;
    public C4083fU1 p;
    public C5447kw0 q;

    public C1634Ps0(C2154Us0 c2154Us0) {
        super(c2154Us0);
        this.n = new Object();
        if (((Integer) ((C2154Us0) this.f).d(C2154Us0.O, 0)).intValue() == 1) {
            this.m = new AbstractC1946Ss0();
        } else {
            this.m = new C2570Ys0((Executor) c2154Us0.d(InterfaceC0257Cl2.B, AbstractC7102rY2.l()));
        }
        this.m.Q = E();
        this.m.R = ((Boolean) ((C2154Us0) this.f).d(C2154Us0.T, Boolean.FALSE)).booleanValue();
    }

    public final void C() {
        synchronized (this.n) {
            AbstractC1946Ss0 abstractC1946Ss0 = this.m;
            abstractC1946Ss0.d();
            synchronized (abstractC1946Ss0.e0) {
                abstractC1946Ss0.N = null;
                abstractC1946Ss0.T = null;
            }
            if (this.o != null) {
                this.c = 2;
                p();
            }
            this.o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4083fU1 D(String str, C2154Us0 c2154Us0, C1086Kl c1086Kl) {
        boolean z;
        NM1 nm1;
        InterfaceC1030Jx c;
        InterfaceC5814mP interfaceC5814mP;
        C5447kw0 c5447kw0;
        AbstractC2811aP2.a();
        Size size = c1086Kl.a;
        Executor executor = (Executor) c2154Us0.d(InterfaceC0257Cl2.B, AbstractC7102rY2.l());
        executor.getClass();
        boolean z2 = true;
        int intValue = ((Integer) ((C2154Us0) this.f).d(C2154Us0.O, 0)).intValue() == 1 ? ((Integer) ((C2154Us0) this.f).d(C2154Us0.P, 6)).intValue() : 4;
        AbstractC8232w42.l(c2154Us0.d(C2154Us0.Q, null));
        NM1 nm12 = new NM1(new C4862ib(ImageReader.newInstance(size.getWidth(), size.getHeight(), this.f.n(), intValue)));
        if (c() != null) {
            InterfaceC1030Jx c2 = c();
            if (((Boolean) ((C2154Us0) this.f).d(C2154Us0.T, Boolean.FALSE)).booleanValue() && h(c2, false) % 180 != 0) {
                z = true;
                int height = !z ? size.getHeight() : size.getWidth();
                int width = !z ? size.getWidth() : size.getHeight();
                int i = E() != 2 ? 1 : 35;
                boolean z3 = this.f.n() != 35 && E() == 2;
                if (this.f.n() == 35 || ((c() == null || h(c(), false) == 0) && !Boolean.TRUE.equals((Boolean) ((C2154Us0) this.f).d(C2154Us0.S, null)))) {
                    z2 = false;
                }
                nm1 = (!z3 || z2) ? new NM1(new C4862ib(ImageReader.newInstance(height, width, i, nm12.u()))) : null;
                if (nm1 != null) {
                    AbstractC1946Ss0 abstractC1946Ss0 = this.m;
                    synchronized (abstractC1946Ss0.e0) {
                        abstractC1946Ss0.U = nm1;
                    }
                }
                c = c();
                if (c != null) {
                    this.m.O = h(c, false);
                }
                nm12.q(this.m, executor);
                C4083fU1 e = C4083fU1.e(c2154Us0, c1086Kl.a);
                interfaceC5814mP = c1086Kl.d;
                if (interfaceC5814mP != null) {
                    e.b.c(interfaceC5814mP);
                }
                c5447kw0 = this.q;
                if (c5447kw0 != null) {
                    c5447kw0.a();
                }
                C5447kw0 c5447kw02 = new C5447kw0(nm12.f(), size, this.f.n());
                this.q = c5447kw02;
                OJ2.g(c5447kw02.e).a(new RunnableC4731i40(7, nm12, nm1), AbstractC7102rY2.n());
                Range range = c1086Kl.c;
                C5207jz c5207jz = e.b;
                c5207jz.getClass();
                c5207jz.b.p(C5458kz.k, range);
                e.c(this.q, c1086Kl.b);
                e.a(new C1011Js0(this, str, c2154Us0, c1086Kl, 0));
                return e;
            }
        }
        z = false;
        if (!z) {
        }
        if (!z) {
        }
        if (E() != 2) {
        }
        if (this.f.n() != 35) {
        }
        if (this.f.n() == 35) {
        }
        z2 = false;
        if (z3) {
        }
        if (nm1 != null) {
        }
        c = c();
        if (c != null) {
        }
        nm12.q(this.m, executor);
        C4083fU1 e2 = C4083fU1.e(c2154Us0, c1086Kl.a);
        interfaceC5814mP = c1086Kl.d;
        if (interfaceC5814mP != null) {
        }
        c5447kw0 = this.q;
        if (c5447kw0 != null) {
        }
        C5447kw0 c5447kw022 = new C5447kw0(nm12.f(), size, this.f.n());
        this.q = c5447kw022;
        OJ2.g(c5447kw022.e).a(new RunnableC4731i40(7, nm12, nm1), AbstractC7102rY2.n());
        Range range2 = c1086Kl.c;
        C5207jz c5207jz2 = e2.b;
        c5207jz2.getClass();
        c5207jz2.b.p(C5458kz.k, range2);
        e2.c(this.q, c1086Kl.b);
        e2.a(new C1011Js0(this, str, c2154Us0, c1086Kl, 0));
        return e2;
    }

    public final int E() {
        return ((Integer) ((C2154Us0) this.f).d(C2154Us0.R, 1)).intValue();
    }

    public final void F(Executor executor, InterfaceC1115Ks0 interfaceC1115Ks0) {
        synchronized (this.n) {
            try {
                AbstractC1946Ss0 abstractC1946Ss0 = this.m;
                N2 n2 = new N2(interfaceC1115Ks0, 13);
                synchronized (abstractC1946Ss0.e0) {
                    abstractC1946Ss0.N = n2;
                    abstractC1946Ss0.T = executor;
                }
                if (this.o == null) {
                    n();
                }
                this.o = interfaceC1115Ks0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 f(boolean z, InterfaceC7432ss2 interfaceC7432ss2) {
        r.getClass();
        C2154Us0 c2154Us0 = C1426Ns0.a;
        InterfaceC5814mP a = interfaceC7432ss2.a(c2154Us0.l(), 1);
        if (z) {
            a = InterfaceC5814mP.t(a, c2154Us0);
        }
        if (a == null) {
            return null;
        }
        return new C2154Us0(C7411sn1.e(((C1322Ms0) j(a)).b));
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6433os2 j(InterfaceC5814mP interfaceC5814mP) {
        return new C1322Ms0(C0120Bd1.m(interfaceC5814mP), 0);
    }

    @Override // defpackage.AbstractC5933ms2
    public final void q() {
        this.m.f0 = true;
    }

    @Override // defpackage.AbstractC5933ms2
    public final InterfaceC6683ps2 s(InterfaceC0822Hx interfaceC0822Hx, InterfaceC6433os2 interfaceC6433os2) {
        Boolean bool = (Boolean) ((C2154Us0) this.f).d(C2154Us0.S, null);
        boolean a = interfaceC0822Hx.l().a(InterfaceC0672Gl1.class);
        AbstractC1946Ss0 abstractC1946Ss0 = this.m;
        if (bool != null) {
            a = bool.booleanValue();
        }
        abstractC1946Ss0.S = a;
        synchronized (this.n) {
        }
        return interfaceC6433os2.b();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(g());
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl v(InterfaceC5814mP interfaceC5814mP) {
        this.p.b(interfaceC5814mP);
        B(this.p.d());
        C1476Oe2 a = this.g.a();
        a.R = interfaceC5814mP;
        return a.g();
    }

    @Override // defpackage.AbstractC5933ms2
    public final C1086Kl w(C1086Kl c1086Kl) {
        C4083fU1 D = D(e(), (C2154Us0) this.f, c1086Kl);
        this.p = D;
        B(D.d());
        return c1086Kl;
    }

    @Override // defpackage.AbstractC5933ms2
    public final void x() {
        AbstractC2811aP2.a();
        C5447kw0 c5447kw0 = this.q;
        if (c5447kw0 != null) {
            c5447kw0.a();
            this.q = null;
        }
        AbstractC1946Ss0 abstractC1946Ss0 = this.m;
        abstractC1946Ss0.f0 = false;
        abstractC1946Ss0.d();
    }

    @Override // defpackage.AbstractC5933ms2
    public final void y(Matrix matrix) {
        super.y(matrix);
        AbstractC1946Ss0 abstractC1946Ss0 = this.m;
        synchronized (abstractC1946Ss0.e0) {
            abstractC1946Ss0.Y = matrix;
            abstractC1946Ss0.Z = new Matrix(abstractC1946Ss0.Y);
        }
    }

    @Override // defpackage.AbstractC5933ms2
    public final void z(Rect rect) {
        this.i = rect;
        AbstractC1946Ss0 abstractC1946Ss0 = this.m;
        synchronized (abstractC1946Ss0.e0) {
            abstractC1946Ss0.W = rect;
            abstractC1946Ss0.X = new Rect(abstractC1946Ss0.W);
        }
    }
}
