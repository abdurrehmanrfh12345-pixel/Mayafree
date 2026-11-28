package defpackage;

import android.graphics.Paint;

/* loaded from: classes.dex */
public final class WD0 implements InterfaceC2712a10 {
    public final C3954ez N = new C3954ez();
    public Z00 O;

    @Override // defpackage.InterfaceC2712a10
    public final void A0(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.A0(j, j2, j3, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final float B(float f) {
        return this.N.a() * f;
    }

    @Override // defpackage.PW
    public final float B0(float f) {
        return f / this.N.a();
    }

    @Override // defpackage.InterfaceC2712a10
    public final void D(long j, float f, long j2, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.D(j, f, j2, f2, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void E(C4109fb c4109fb, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.E(c4109fb, j, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final C4526hF2 F() {
        return this.N.O;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void H(C4109fb c4109fb, long j, long j2, long j3, long j4, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i, int i2) {
        this.N.H(c4109fb, j, j2, j3, j4, f, abstractC3213c10, abstractC3043bL, i, i2);
    }

    @Override // defpackage.PW
    public final int J(long j) {
        return this.N.J(j);
    }

    @Override // defpackage.PW
    public final float L(long j) {
        return this.N.L(j);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void P(long j, long j2, long j3, long j4, AbstractC3213c10 abstractC3213c10, float f, AbstractC3043bL abstractC3043bL, int i) {
        this.N.P(j, j2, j3, j4, abstractC3213c10, f, abstractC3043bL, i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void R(InterfaceC5424kq1 interfaceC5424kq1, AbstractC1321Ms abstractC1321Ms, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.R(interfaceC5424kq1, abstractC1321Ms, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void S(long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.S(j, j2, j3, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final int T(float f) {
        return this.N.T(f);
    }

    @Override // defpackage.InterfaceC2712a10
    public final long Y() {
        return this.N.Y();
    }

    @Override // defpackage.PW
    public final float a() {
        return this.N.a();
    }

    public final void b() {
        C3954ez c3954ez = this.N;
        InterfaceC2489Xy t = c3954ez.O.t();
        InterfaceC8341wW interfaceC8341wW = this.O;
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) interfaceC8341wW;
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N.S;
        if (abstractC0112Bb12 != null && (abstractC0112Bb12.Q & 4) != 0) {
            while (abstractC0112Bb12 != null) {
                int i = abstractC0112Bb12.P;
                if ((i & 2) != 0) {
                    break;
                } else if ((i & 4) != 0) {
                    break;
                } else {
                    abstractC0112Bb12 = abstractC0112Bb12.S;
                }
            }
        }
        abstractC0112Bb12 = null;
        if (abstractC0112Bb12 == null) {
            AbstractC8883yg1 e = AbstractC4793iJ2.e(interfaceC8341wW, 4);
            if (e.Z0() == abstractC0112Bb1.N) {
                e = e.a0;
            }
            e.l1(t, (C1183Lj0) c3954ez.O.P);
            return;
        }
        C2199Vd1 c2199Vd1 = null;
        while (abstractC0112Bb12 != null) {
            if (abstractC0112Bb12 instanceof Z00) {
                Z00 z00 = (Z00) abstractC0112Bb12;
                C1183Lj0 c1183Lj0 = (C1183Lj0) c3954ez.O.P;
                AbstractC8883yg1 e2 = AbstractC4793iJ2.e(z00, 4);
                long c = OX2.c(e2.P);
                UD0 ud0 = e2.Y;
                ud0.getClass();
                ((C4105fa) XD0.a(ud0)).getSharedDrawScope().c(t, c, e2, z00, c1183Lj0);
            } else if ((abstractC0112Bb12.P & 4) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                int i2 = 0;
                for (AbstractC0112Bb1 abstractC0112Bb13 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb13 != null; abstractC0112Bb13 = abstractC0112Bb13.S) {
                    if ((abstractC0112Bb13.P & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            abstractC0112Bb12 = abstractC0112Bb13;
                        } else {
                            if (c2199Vd1 == null) {
                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC0112Bb12 != null) {
                                c2199Vd1.c(abstractC0112Bb12);
                                abstractC0112Bb12 = null;
                            }
                            c2199Vd1.c(abstractC0112Bb13);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd1);
        }
    }

    public final void c(InterfaceC2489Xy interfaceC2489Xy, long j, AbstractC8883yg1 abstractC8883yg1, Z00 z00, C1183Lj0 c1183Lj0) {
        Z00 z002 = this.O;
        this.O = z00;
        HD0 hd0 = abstractC8883yg1.Y.f0;
        C3954ez c3954ez = this.N;
        PW v = c3954ez.O.v();
        C4526hF2 c4526hF2 = c3954ez.O;
        HD0 z = c4526hF2.z();
        InterfaceC2489Xy t = c4526hF2.t();
        long C = c4526hF2.C();
        C1183Lj0 c1183Lj02 = (C1183Lj0) c4526hF2.P;
        c4526hF2.R(abstractC8883yg1);
        c4526hF2.T(hd0);
        c4526hF2.Q(interfaceC2489Xy);
        c4526hF2.U(j);
        c4526hF2.P = c1183Lj0;
        interfaceC2489Xy.o();
        try {
            z00.e(this);
            interfaceC2489Xy.k();
            c4526hF2.R(v);
            c4526hF2.T(z);
            c4526hF2.Q(t);
            c4526hF2.U(C);
            c4526hF2.P = c1183Lj02;
            this.O = z002;
        } catch (Throwable th) {
            interfaceC2489Xy.k();
            c4526hF2.R(v);
            c4526hF2.T(z);
            c4526hF2.Q(t);
            c4526hF2.U(C);
            c4526hF2.P = c1183Lj02;
            throw th;
        }
    }

    @Override // defpackage.InterfaceC2712a10
    public final long d() {
        return this.N.d();
    }

    public final void e(AbstractC1321Ms abstractC1321Ms, long j, long j2, float f, int i, C0630Gb c0630Gb, float f2, AbstractC3043bL abstractC3043bL, int i2) {
        C3954ez c3954ez = this.N;
        InterfaceC2489Xy interfaceC2489Xy = c3954ez.N.c;
        C8861yb c8861yb = c3954ez.Q;
        if (c8861yb == null) {
            c8861yb = OS2.a();
            c8861yb.t(1);
            c3954ez.Q = c8861yb;
        }
        if (abstractC1321Ms != null) {
            abstractC1321Ms.a(f2, c3954ez.d(), c8861yb);
        } else if (((Paint) c8861yb.O).getAlpha() / 255.0f != f2) {
            c8861yb.j(f2);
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
        interfaceC2489Xy.p(j, j2, c8861yb);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void e0(AbstractC1321Ms abstractC1321Ms, long j, long j2, long j3, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.e0(abstractC1321Ms, j, j2, j3, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final long f0(long j) {
        return this.N.f0(j);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void g0(InterfaceC5424kq1 interfaceC5424kq1, long j, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.g0(interfaceC5424kq1, j, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final HD0 getLayoutDirection() {
        return this.N.N.b;
    }

    @Override // defpackage.InterfaceC2712a10
    public final void h0(long j, float f, float f2, long j2, long j3, float f3, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.h0(j, f, f2, j2, j3, f3, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final float k0(long j) {
        return this.N.k0(j);
    }

    @Override // defpackage.PW
    public final float n() {
        return this.N.n();
    }

    @Override // defpackage.InterfaceC2712a10
    public final void r(C0433Ed2 c0433Ed2, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.r(c0433Ed2, j, j2, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final long r0(float f) {
        return this.N.r0(f);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void w(long j, long j2, long j3, float f, int i, C0630Gb c0630Gb, float f2, AbstractC3043bL abstractC3043bL, int i2) {
        this.N.w(j, j2, j3, f, i, c0630Gb, f2, abstractC3043bL, i2);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void w0(AbstractC1321Ms abstractC1321Ms, long j, long j2, float f, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.w0(abstractC1321Ms, j, j2, f, abstractC3213c10, abstractC3043bL, i);
    }

    @Override // defpackage.PW
    public final long x(float f) {
        return this.N.x(f);
    }

    @Override // defpackage.PW
    public final long y(long j) {
        return this.N.y(j);
    }

    @Override // defpackage.PW
    public final float y0(int i) {
        return this.N.y0(i);
    }

    @Override // defpackage.InterfaceC2712a10
    public final void z0(AbstractC4099fY1 abstractC4099fY1, float f, long j, float f2, AbstractC3213c10 abstractC3213c10, AbstractC3043bL abstractC3043bL, int i) {
        this.N.z0(abstractC4099fY1, f, j, f2, abstractC3213c10, abstractC3043bL, i);
    }
}
