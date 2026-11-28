package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* renamed from: ez, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3954ez implements InterfaceC2712a10 {
    public final C3703dz N;
    public final C4526hF2 O;
    public C8861yb P;
    public C8861yb Q;

    /* JADX WARN: Type inference failed for: r0v0, types: [dz, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [Xy, java.lang.Object] */
    public C3954ez() {
        QW qw = AbstractC6293oJ2.a;
        HD0 hd0 = HD0.N;
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj2.a = qw;
        obj2.b = hd0;
        obj2.c = obj;
        obj2.d = 0L;
        this.N = obj2;
        this.O = new C4526hF2(this);
    }

    public static C8861yb b(C3954ez c3954ez, long j, AbstractC3213c10 abstractC3213c10, float f, AbstractC3043bL abstractC3043bL, int i) {
        C8861yb e = c3954ez.e(abstractC3213c10);
        if (f != 1.0f) {
            j = ZK.b(ZK.d(j) * f, j);
        }
        if (!ZK.c(AbstractC5216k03.b(((Paint) e.O).getColor()), j)) {
            e.l(j);
        }
        if (((Shader) e.P) != null) {
            e.p(null);
        }
        if (!TX2.b((AbstractC3043bL) e.Q, abstractC3043bL)) {
            e.m(abstractC3043bL);
        }
        if (!AbstractC7348sX2.a(e.N, i)) {
            e.k(i);
        }
        if (!AbstractC3567dQ2.a(((Paint) e.O).isFilterBitmap() ? 1 : 0, 1)) {
            e.n(1);
        }
        return e;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void A0(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.j(C7891ui1.e(j2), C7891ui1.f(j2), C5716m02.d(j3) + C7891ui1.e(j2), C5716m02.b(j3) + C7891ui1.f(j2), b(this, j, abstractC3213c10, f, abstractC3043bL, i));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void D(long j, float f, long j2, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.c(f, j2, b(this, j, abstractC3213c10, f2, abstractC3043bL, i));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void E(C4109fb c4109fb, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.g(c4109fb, j, c(null, abstractC3213c10, f, abstractC3043bL, i, 1));
    }

    @Override // defpackage.InterfaceC2712a10
    public final C4526hF2 F() {
        return this.O;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void H(C4109fb c4109fb, long j, long j2, long j3, long j4, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i, int i2) {
        this.N.c.h(c4109fb, j, j2, j3, j4, c(null, abstractC3213c10, f, abstractC3043bL, i, i2));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void P(long j, long j2, long j3, long j4, AbstractC3213c10 abstractC3213c10, float f, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.l(C7891ui1.e(j2), C7891ui1.f(j2), C5716m02.d(j3) + C7891ui1.e(j2), C5716m02.b(j3) + C7891ui1.f(j2), AbstractC4579hT.b(j4), AbstractC4579hT.c(j4), b(this, j, abstractC3213c10, f, abstractC3043bL, i));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void R(InterfaceC5424kq1 interfaceC5424kq1, AbstractC1321Ms abstractC1321Ms, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.i(interfaceC5424kq1, c(abstractC1321Ms, abstractC3213c10, f, abstractC3043bL, i, 1));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void S(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.s(C7891ui1.e(j2), C7891ui1.f(j2), C5716m02.d(j3) + C7891ui1.e(j2), C5716m02.b(j3) + C7891ui1.f(j2), b(this, j, abstractC3213c10, f, abstractC3043bL, i));
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N.a.a();
    }

    public final C8861yb c(AbstractC1321Ms abstractC1321Ms, AbstractC3213c10 abstractC3213c10, float f, AbstractC3043bL abstractC3043bL, int i, int i2) {
        C8861yb e = e(abstractC3213c10);
        if (abstractC1321Ms != null) {
            abstractC1321Ms.a(f, d(), e);
        } else {
            if (((Shader) e.P) != null) {
                e.p(null);
            }
            long b = AbstractC5216k03.b(((Paint) e.O).getColor());
            long j = ZK.b;
            if (!ZK.c(b, j)) {
                e.l(j);
            }
            if (((Paint) e.O).getAlpha() / 255.0f != f) {
                e.j(f);
            }
        }
        if (!TX2.b((AbstractC3043bL) e.Q, abstractC3043bL)) {
            e.m(abstractC3043bL);
        }
        if (!AbstractC7348sX2.a(e.N, i)) {
            e.k(i);
        }
        if (!AbstractC3567dQ2.a(((Paint) e.O).isFilterBitmap() ? 1 : 0, i2)) {
            e.n(i2);
        }
        return e;
    }

    public final C8861yb e(AbstractC3213c10 abstractC3213c10) {
        if (TX2.b(abstractC3213c10, C1770Ra0.a)) {
            C8861yb c8861yb = this.P;
            if (c8861yb != null) {
                return c8861yb;
            }
            C8861yb a = OS2.a();
            a.t(0);
            this.P = a;
            return a;
        }
        if (!(abstractC3213c10 instanceof C2500Ya2)) {
            throw new RuntimeException();
        }
        C8861yb c8861yb2 = this.Q;
        if (c8861yb2 == null) {
            c8861yb2 = OS2.a();
            c8861yb2.t(1);
            this.Q = c8861yb2;
        }
        Paint paint = (Paint) c8861yb2.O;
        float strokeWidth = paint.getStrokeWidth();
        C2500Ya2 c2500Ya2 = (C2500Ya2) abstractC3213c10;
        float f = c2500Ya2.a;
        if (strokeWidth != f) {
            c8861yb2.s(f);
        }
        int g = c8861yb2.g();
        int i = c2500Ya2.c;
        if (!AbstractC1417Nq.g(g, i)) {
            c8861yb2.q(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = c2500Ya2.b;
        if (strokeMiter != f2) {
            ((Paint) c8861yb2.O).setStrokeMiter(f2);
        }
        int h = c8861yb2.h();
        int i2 = c2500Ya2.d;
        if (!AbstractC7583tU.b(h, i2)) {
            c8861yb2.r(i2);
        }
        C0630Gb c0630Gb = (C0630Gb) c8861yb2.R;
        C0630Gb c0630Gb2 = c2500Ya2.e;
        if (!TX2.b(c0630Gb, c0630Gb2)) {
            c8861yb2.o(c0630Gb2);
        }
        return c8861yb2;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void e0(AbstractC1321Ms abstractC1321Ms, long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.l(C7891ui1.e(j), C7891ui1.f(j), C5716m02.d(j2) + C7891ui1.e(j), C5716m02.b(j2) + C7891ui1.f(j), AbstractC4579hT.b(j3), AbstractC4579hT.c(j3), c(abstractC1321Ms, abstractC3213c10, f, abstractC3043bL, i, 1));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void g0(InterfaceC5424kq1 interfaceC5424kq1, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.i(interfaceC5424kq1, b(this, j, abstractC3213c10, f, abstractC3043bL, i));
    }

    @Override // defpackage.InterfaceC2712a10
    public final HD0 getLayoutDirection() {
        return this.N.b;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void h0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.v(C7891ui1.e(j2), C7891ui1.f(j2), C5716m02.d(j3) + C7891ui1.e(j2), C5716m02.b(j3) + C7891ui1.f(j2), f, f2, b(this, j, abstractC3213c10, f3, abstractC3043bL, i));
    }

    @Override // defpackage.PW
    public final float n() {
        return this.N.a.n();
    }

    @Override // defpackage.InterfaceC2712a10
    public final void r(C0433Ed2 c0433Ed2, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.v(C7891ui1.e(j), C7891ui1.f(j), C5716m02.d(j2) + C7891ui1.e(j), C5716m02.b(j2) + C7891ui1.f(j), 0.0f, 360.0f, c(c0433Ed2, abstractC3213c10, f, abstractC3043bL, i, 1));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void w(long j, long j2, long j3, float f, int i, C0630Gb c0630Gb, float f2, AbstractC3043bL abstractC3043bL, int i2) {
        InterfaceC2489Xy interfaceC2489Xy = this.N.c;
        C8861yb c8861yb = this.Q;
        if (c8861yb == null) {
            c8861yb = OS2.a();
            c8861yb.t(1);
            this.Q = c8861yb;
        }
        long b = f2 == 1.0f ? j : ZK.b(ZK.d(j) * f2, j);
        if (!ZK.c(AbstractC5216k03.b(((Paint) c8861yb.O).getColor()), b)) {
            c8861yb.l(b);
        }
        if (((Shader) c8861yb.P) != null) {
            c8861yb.p(null);
        }
        if (!TX2.b((AbstractC3043bL) c8861yb.Q, abstractC3043bL)) {
            c8861yb.m(abstractC3043bL);
        }
        if (!AbstractC7348sX2.a(c8861yb.N, i2)) {
            c8861yb.k(i2);
        }
        Paint paint = (Paint) c8861yb.O;
        if (paint.getStrokeWidth() != f) {
            c8861yb.s(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            ((Paint) c8861yb.O).setStrokeMiter(4.0f);
        }
        if (!AbstractC1417Nq.g(c8861yb.g(), i)) {
            c8861yb.q(i);
        }
        if (!AbstractC7583tU.b(c8861yb.h(), 0)) {
            c8861yb.r(0);
        }
        if (!TX2.b((C0630Gb) c8861yb.R, c0630Gb)) {
            c8861yb.o(c0630Gb);
        }
        if (!AbstractC3567dQ2.a(paint.isFilterBitmap() ? 1 : 0, 1)) {
            c8861yb.n(1);
        }
        interfaceC2489Xy.p(j2, j3, c8861yb);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void w0(AbstractC1321Ms abstractC1321Ms, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.s(C7891ui1.e(j), C7891ui1.f(j), C5716m02.d(j2) + C7891ui1.e(j), C5716m02.b(j2) + C7891ui1.f(j), c(abstractC1321Ms, abstractC3213c10, f, abstractC3043bL, i, 1));
    }

    @Override // defpackage.InterfaceC2712a10
    public final void z0(AbstractC4099fY1 abstractC4099fY1, float f, long j, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.c.c(f, j, c(abstractC4099fY1, abstractC3213c10, f2, abstractC3043bL, i, 1));
    }
}
