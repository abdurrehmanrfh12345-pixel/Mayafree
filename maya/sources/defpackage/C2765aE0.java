package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* renamed from: aE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2765aE0 extends AbstractC8693xv1 implements F61, T8, InterfaceC2503Yb1 {
    public boolean S;
    public boolean V;
    public boolean W;
    public boolean Y;
    public InterfaceC0543Ff0 a0;
    public C1183Lj0 b0;
    public float c0;
    public Object e0;
    public boolean f0;
    public boolean g0;
    public boolean k0;
    public float m0;
    public boolean n0;
    public InterfaceC0543Ff0 o0;
    public C1183Lj0 p0;
    public float r0;
    public final B80 s0;
    public boolean t0;
    public final /* synthetic */ C3016bE0 u0;
    public int T = Reader.READ_DONE;
    public int U = Reader.READ_DONE;
    public int X = 3;
    public long Z = 0;
    public boolean d0 = true;
    public final VD0 h0 = new VD0(this, 0);
    public final C2199Vd1 i0 = new C2199Vd1(new C2765aE0[16]);
    public boolean j0 = true;
    public final C7450sx0 l0 = new C7450sx0(this, 2);
    public long q0 = 0;

    public C2765aE0(C3016bE0 c3016bE0) {
        this.u0 = c3016bE0;
        this.s0 = new B80(10, c3016bE0, this);
    }

    public final void E0() {
        if (this.f0) {
            int i = 0;
            this.f0 = false;
            C3016bE0 c3016bE0 = this.u0;
            XO xo = c3016bE0.a.j0;
            AbstractC8883yg1 abstractC8883yg1 = ((C5451kx0) xo.c).a0;
            for (AbstractC8883yg1 abstractC8883yg12 = (AbstractC8883yg1) xo.d; !TX2.b(abstractC8883yg12, abstractC8883yg1) && abstractC8883yg12 != null; abstractC8883yg12 = abstractC8883yg12.a0) {
                if (abstractC8883yg12.r0 != null) {
                    if (abstractC8883yg12.s0 != null) {
                        abstractC8883yg12.s0 = null;
                    }
                    abstractC8883yg12.v1(null, false);
                    abstractC8883yg12.Y.T(false);
                }
            }
            C2199Vd1 v = c3016bE0.a.v();
            int i2 = v.P;
            if (i2 > 0) {
                Object[] objArr = v.N;
                do {
                    ((UD0) objArr[i]).k0.r.E0();
                    i++;
                } while (i < i2);
            }
        }
    }

    public final void F0() {
        C2199Vd1 v;
        int i;
        C3016bE0 c3016bE0 = this.u0;
        if (c3016bE0.n <= 0 || (i = (v = c3016bE0.a.v()).P) <= 0) {
            return;
        }
        Object[] objArr = v.N;
        int i2 = 0;
        do {
            UD0 ud0 = (UD0) objArr[i2];
            C3016bE0 c3016bE02 = ud0.k0;
            if ((c3016bE02.l || c3016bE02.m) && !c3016bE02.e) {
                ud0.T(false);
            }
            c3016bE02.r.F0();
            i2++;
        } while (i2 < i);
    }

    public final void G0() {
        int i;
        C3016bE0 c3016bE0 = this.u0;
        UD0.U(c3016bE0.a, false, 7);
        UD0 ud0 = c3016bE0.a;
        UD0 s = ud0.s();
        if (s == null || ud0.u0 != 3) {
            return;
        }
        int C = AbstractC8195vw.C(s.k0.c);
        if (C != 0) {
            i = 2;
            if (C != 2) {
                i = s.u0;
            }
        } else {
            i = 1;
        }
        ud0.u0 = i;
    }

    public final void H0() {
        this.n0 = true;
        C3016bE0 c3016bE0 = this.u0;
        UD0 s = c3016bE0.a.s();
        float f = l().l0;
        XO xo = c3016bE0.a.j0;
        AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) xo.d;
        while (abstractC8883yg1 != ((C5451kx0) xo.c)) {
            QD0 qd0 = (QD0) abstractC8883yg1;
            f += qd0.l0;
            abstractC8883yg1 = qd0.a0;
        }
        if (f != this.m0) {
            this.m0 = f;
            if (s != null) {
                s.L();
            }
            if (s != null) {
                s.y();
            }
        }
        if (!this.f0) {
            if (s != null) {
                s.y();
            }
            x0();
            if (this.S && s != null) {
                s.T(false);
            }
        }
        if (s == null) {
            this.U = 0;
        } else if (!this.S) {
            C3016bE0 c3016bE02 = s.k0;
            if (c3016bE02.c == 3) {
                if (this.U != Integer.MAX_VALUE) {
                    EX2.e("Place was called on a node which was placed already");
                    throw null;
                }
                int i = c3016bE02.k;
                this.U = i;
                c3016bE02.k = i + 1;
            }
        }
        p();
    }

    public final void I0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0, C1183Lj0 c1183Lj0) {
        C3016bE0 c3016bE0 = this.u0;
        UD0 ud0 = c3016bE0.a;
        if (!(!ud0.t0)) {
            EX2.d("place is called on a deactivated node");
            throw null;
        }
        c3016bE0.c = 3;
        this.Z = j;
        this.c0 = f;
        this.a0 = interfaceC0543Ff0;
        this.b0 = c1183Lj0;
        this.W = true;
        this.n0 = false;
        InterfaceC1723Qo1 a = XD0.a(ud0);
        if (c3016bE0.e || !this.f0) {
            this.h0.g = false;
            c3016bE0.d(false);
            this.o0 = interfaceC0543Ff0;
            this.q0 = j;
            this.r0 = f;
            this.p0 = c1183Lj0;
            C2914ap1 snapshotObserver = ((C4105fa) a).getSnapshotObserver();
            snapshotObserver.a(c3016bE0.a, snapshotObserver.f, this.s0);
        } else {
            AbstractC8883yg1 a2 = c3016bE0.a();
            a2.n1(C8454wy0.c(j, a2.R), f, interfaceC0543Ff0, c1183Lj0);
            H0();
        }
        c3016bE0.c = 5;
    }

    public final void J0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0, C1183Lj0 c1183Lj0) {
        AbstractC8443wv1 placementScope;
        this.g0 = true;
        boolean a = C8454wy0.a(j, this.Z);
        boolean z = false;
        C3016bE0 c3016bE0 = this.u0;
        if (!a || this.t0) {
            if (c3016bE0.m || c3016bE0.l || this.t0) {
                c3016bE0.e = true;
                this.t0 = false;
            }
            F0();
        }
        if (RY2.b(c3016bE0.a)) {
            AbstractC8883yg1 abstractC8883yg1 = c3016bE0.a().b0;
            UD0 ud0 = c3016bE0.a;
            if (abstractC8883yg1 == null || (placementScope = abstractC8883yg1.V) == null) {
                placementScope = ((C4105fa) XD0.a(ud0)).getPlacementScope();
            }
            ZD0 zd0 = c3016bE0.s;
            UD0 s = ud0.s();
            if (s != null) {
                s.k0.j = 0;
            }
            zd0.U = Reader.READ_DONE;
            AbstractC8443wv1.d(placementScope, zd0, (int) (j >> 32), (int) (4294967295L & j));
        }
        ZD0 zd02 = c3016bE0.s;
        if (zd02 != null && !zd02.X) {
            z = true;
        }
        if (true ^ z) {
            I0(j, f, interfaceC0543Ff0, c1183Lj0);
        } else {
            EX2.e("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    public final boolean K0(long j) {
        C3016bE0 c3016bE0 = this.u0;
        UD0 ud0 = c3016bE0.a;
        boolean z = true;
        if (!(!ud0.t0)) {
            EX2.d("measure is called on a deactivated node");
            throw null;
        }
        InterfaceC1723Qo1 a = XD0.a(ud0);
        UD0 ud02 = c3016bE0.a;
        UD0 s = ud02.s();
        ud02.i0 = ud02.i0 || (s != null && s.i0);
        if (!ud02.k0.d && JQ.c(this.Q, j)) {
            ((C4105fa) a).x0.f(ud02, false);
            ud02.W();
            return false;
        }
        this.h0.f = false;
        C2199Vd1 v = ud02.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).k0.r.h0.c = false;
                i2++;
            } while (i2 < i);
        }
        this.V = true;
        long j2 = c3016bE0.a().P;
        s0(j);
        if (c3016bE0.c != 5) {
            EX2.e("layout state is not idle before measure starts");
            throw null;
        }
        c3016bE0.c = 1;
        c3016bE0.d = false;
        c3016bE0.t = j;
        C2914ap1 snapshotObserver = ((C4105fa) XD0.a(ud02)).getSnapshotObserver();
        snapshotObserver.a(ud02, snapshotObserver.c, c3016bE0.u);
        if (c3016bE0.c == 1) {
            c3016bE0.e = true;
            c3016bE0.f = true;
            c3016bE0.c = 5;
        }
        if (C0411Dy0.a(c3016bE0.a().P, j2) && c3016bE0.a().N == this.N && c3016bE0.a().O == this.O) {
            z = false;
        }
        q0(OX2.a(c3016bE0.a().N, c3016bE0.a().O));
        return z;
    }

    @Override // defpackage.InterfaceC2503Yb1
    public final void Q(boolean z) {
        C3016bE0 c3016bE0 = this.u0;
        boolean z2 = c3016bE0.a().S;
        if (z != z2) {
            c3016bE0.a().S = z2;
            this.t0 = true;
        }
    }

    @Override // defpackage.F61
    public final int X(int i) {
        G0();
        return this.u0.a().X(i);
    }

    @Override // defpackage.T8
    public final void Z() {
        UD0.U(this.u0.a, false, 7);
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        int i;
        C3016bE0 c3016bE0 = this.u0;
        UD0 ud0 = c3016bE0.a;
        if (ud0.u0 == 3) {
            ud0.f();
        }
        UD0 ud02 = c3016bE0.a;
        if (RY2.b(ud02)) {
            ZD0 zd0 = c3016bE0.s;
            zd0.V = 3;
            zd0.b(j);
        }
        UD0 s = ud02.s();
        if (s == null) {
            this.X = 3;
        } else {
            if (this.X != 3 && !ud02.i0) {
                EX2.e("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            C3016bE0 c3016bE02 = s.k0;
            int C = AbstractC8195vw.C(c3016bE02.c);
            if (C != 0) {
                i = 2;
                if (C != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(IB0.o(c3016bE02.c)));
                }
            } else {
                i = 1;
            }
            this.X = i;
        }
        K0(j);
        return this;
    }

    @Override // defpackage.T8
    public final VD0 c() {
        return this.h0;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        G0();
        return this.u0.a().d0(i);
    }

    @Override // defpackage.F61
    public final int e(int i) {
        G0();
        return this.u0.a().e(i);
    }

    @Override // defpackage.T8
    public final void h(I i) {
        C2199Vd1 v = this.u0.a.v();
        int i2 = v.P;
        if (i2 > 0) {
            Object[] objArr = v.N;
            int i3 = 0;
            do {
                i.l(((UD0) objArr[i3]).k0.r);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // defpackage.AbstractC8693xv1, defpackage.F61
    public final Object i() {
        return this.e0;
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        G0();
        return this.u0.a().i0(i);
    }

    @Override // defpackage.AbstractC8693xv1
    public final int j0(C0683Go0 c0683Go0) {
        C3016bE0 c3016bE0 = this.u0;
        UD0 s = c3016bE0.a.s();
        int i = s != null ? s.k0.c : 0;
        VD0 vd0 = this.h0;
        if (i == 1) {
            vd0.c = true;
        } else {
            UD0 s2 = c3016bE0.a.s();
            if ((s2 != null ? s2.k0.c : 0) == 3) {
                vd0.d = true;
            }
        }
        this.Y = true;
        int j0 = c3016bE0.a().j0(c0683Go0);
        this.Y = false;
        return j0;
    }

    @Override // defpackage.T8
    public final C5451kx0 l() {
        return (C5451kx0) this.u0.a.j0.c;
    }

    @Override // defpackage.AbstractC8693xv1
    public final int l0() {
        return this.u0.a().l0();
    }

    @Override // defpackage.T8
    public final T8 m() {
        C3016bE0 c3016bE0;
        UD0 s = this.u0.a.s();
        if (s == null || (c3016bE0 = s.k0) == null) {
            return null;
        }
        return c3016bE0.r;
    }

    @Override // defpackage.AbstractC8693xv1
    public final int m0() {
        return this.u0.a().m0();
    }

    @Override // defpackage.T8
    public final void p() {
        C2199Vd1 v;
        int i;
        this.k0 = true;
        VD0 vd0 = this.h0;
        vd0.i();
        C3016bE0 c3016bE0 = this.u0;
        boolean z = c3016bE0.e;
        UD0 ud0 = c3016bE0.a;
        if (z && (i = (v = ud0.v()).P) > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                C3016bE0 c3016bE02 = ud02.k0;
                if (c3016bE02.d && c3016bE02.r.X == 1 && UD0.N(ud02)) {
                    UD0.U(ud0, false, 7);
                }
                i2++;
            } while (i2 < i);
        }
        if (c3016bE0.f || (!this.Y && !l().U && c3016bE0.e)) {
            c3016bE0.e = false;
            int i3 = c3016bE0.c;
            c3016bE0.c = 3;
            c3016bE0.e(false);
            C2914ap1 snapshotObserver = ((C4105fa) XD0.a(ud0)).getSnapshotObserver();
            snapshotObserver.a(ud0, snapshotObserver.e, this.l0);
            c3016bE0.c = i3;
            if (l().U && c3016bE0.l) {
                requestLayout();
            }
            c3016bE0.f = false;
        }
        if (vd0.d) {
            vd0.e = true;
        }
        if (vd0.b && vd0.f()) {
            vd0.h();
        }
        this.k0 = false;
    }

    @Override // defpackage.AbstractC8693xv1
    public final void p0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        J0(j, f, interfaceC0543Ff0, null);
    }

    @Override // defpackage.T8
    public final boolean q() {
        return this.f0;
    }

    @Override // defpackage.T8
    public final void requestLayout() {
        this.u0.a.T(false);
    }

    public final List t0() {
        C3016bE0 c3016bE0 = this.u0;
        c3016bE0.a.d0();
        boolean z = this.j0;
        C2199Vd1 c2199Vd1 = this.i0;
        if (!z) {
            return c2199Vd1.g();
        }
        UD0 ud0 = c3016bE0.a;
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (c2199Vd1.P <= i2) {
                    c2199Vd1.c(ud02.k0.r);
                } else {
                    C2765aE0 c2765aE0 = ud02.k0.r;
                    Object[] objArr2 = c2199Vd1.N;
                    Object obj = objArr2[i2];
                    objArr2[i2] = c2765aE0;
                }
                i2++;
            } while (i2 < i);
        }
        c2199Vd1.p(ud0.n().size(), c2199Vd1.P);
        this.j0 = false;
        return c2199Vd1.g();
    }

    public final void x0() {
        boolean z = this.f0;
        this.f0 = true;
        UD0 ud0 = this.u0.a;
        if (!z) {
            C3016bE0 c3016bE0 = ud0.k0;
            if (c3016bE0.d) {
                UD0.U(ud0, true, 6);
            } else if (c3016bE0.g) {
                UD0.S(ud0, true, 6);
            }
        }
        XO xo = ud0.j0;
        AbstractC8883yg1 abstractC8883yg1 = ((C5451kx0) xo.c).a0;
        for (AbstractC8883yg1 abstractC8883yg12 = (AbstractC8883yg1) xo.d; !TX2.b(abstractC8883yg12, abstractC8883yg1) && abstractC8883yg12 != null; abstractC8883yg12 = abstractC8883yg12.a0) {
            if (abstractC8883yg12.q0) {
                abstractC8883yg12.f1();
            }
        }
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (ud02.t() != Integer.MAX_VALUE) {
                    ud02.k0.r.x0();
                    UD0.V(ud02);
                }
                i2++;
            } while (i2 < i);
        }
    }
}
