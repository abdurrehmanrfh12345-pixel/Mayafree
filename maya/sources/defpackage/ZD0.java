package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* loaded from: classes.dex */
public final class ZD0 extends AbstractC8693xv1 implements F61, T8, InterfaceC2503Yb1 {
    public boolean S;
    public boolean W;
    public boolean X;
    public boolean Y;
    public JQ Z;
    public InterfaceC0543Ff0 b0;
    public C1183Lj0 c0;
    public boolean d0;
    public boolean h0;
    public Object j0;
    public boolean k0;
    public final /* synthetic */ C3016bE0 l0;
    public int T = Reader.READ_DONE;
    public int U = Reader.READ_DONE;
    public int V = 3;
    public long a0 = 0;
    public final VD0 e0 = new VD0(this, 1);
    public final C2199Vd1 f0 = new C2199Vd1(new ZD0[16]);
    public boolean g0 = true;
    public boolean i0 = true;

    public ZD0(C3016bE0 c3016bE0) {
        this.l0 = c3016bE0;
        this.j0 = c3016bE0.r.e0;
    }

    public final void E0() {
        C2199Vd1 v;
        int i;
        C3016bE0 c3016bE0 = this.l0;
        if (c3016bE0.q <= 0 || (i = (v = c3016bE0.a.v()).P) <= 0) {
            return;
        }
        Object[] objArr = v.N;
        int i2 = 0;
        do {
            UD0 ud0 = (UD0) objArr[i2];
            C3016bE0 c3016bE02 = ud0.k0;
            if ((c3016bE02.o || c3016bE02.p) && !c3016bE02.h) {
                ud0.R(false);
            }
            ZD0 zd0 = c3016bE02.s;
            if (zd0 != null) {
                zd0.E0();
            }
            i2++;
        } while (i2 < i);
    }

    public final void F0() {
        int i;
        C3016bE0 c3016bE0 = this.l0;
        UD0.S(c3016bE0.a, false, 7);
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

    public final void G0() {
        C3016bE0 c3016bE0;
        int i;
        this.k0 = true;
        UD0 s = this.l0.a.s();
        if (!this.d0) {
            t0();
            if (this.S && s != null) {
                s.R(false);
            }
        }
        if (s == null) {
            this.U = 0;
        } else if (!this.S && ((i = (c3016bE0 = s.k0).c) == 3 || i == 4)) {
            if (this.U != Integer.MAX_VALUE) {
                EX2.e("Place was called on a node which was placed already");
                throw null;
            }
            int i2 = c3016bE0.j;
            this.U = i2;
            c3016bE0.j = i2 + 1;
        }
        p();
    }

    public final void H0(long j, InterfaceC0543Ff0 interfaceC0543Ff0, C1183Lj0 c1183Lj0) {
        C3016bE0 c3016bE0 = this.l0;
        if (!(!c3016bE0.a.t0)) {
            EX2.d("place is called on a deactivated node");
            throw null;
        }
        c3016bE0.c = 4;
        this.X = true;
        this.k0 = false;
        if (!C8454wy0.a(j, this.a0)) {
            if (c3016bE0.p || c3016bE0.o) {
                c3016bE0.h = true;
            }
            E0();
        }
        UD0 ud0 = c3016bE0.a;
        InterfaceC1723Qo1 a = XD0.a(ud0);
        if (c3016bE0.h || !this.d0) {
            c3016bE0.f(false);
            this.e0.g = false;
            C2914ap1 snapshotObserver = ((C4105fa) a).getSnapshotObserver();
            YD0 yd0 = new YD0(c3016bE0, a, j, 0);
            snapshotObserver.getClass();
            if (ud0.P != null) {
                snapshotObserver.a(ud0, snapshotObserver.g, yd0);
            } else {
                snapshotObserver.a(ud0, snapshotObserver.f, yd0);
            }
        } else {
            AbstractC8552xM0 X0 = c3016bE0.a().X0();
            X0.P0(C8454wy0.c(j, X0.R));
            G0();
        }
        this.a0 = j;
        this.b0 = interfaceC0543Ff0;
        this.c0 = c1183Lj0;
        c3016bE0.c = 5;
    }

    public final boolean I0(long j) {
        C3016bE0 c3016bE0 = this.l0;
        UD0 ud0 = c3016bE0.a;
        if (!(!ud0.t0)) {
            EX2.d("measure is called on a deactivated node");
            throw null;
        }
        UD0 s = ud0.s();
        UD0 ud02 = c3016bE0.a;
        ud02.i0 = ud02.i0 || (s != null && s.i0);
        if (!ud02.k0.g) {
            JQ jq = this.Z;
            if (jq == null ? false : JQ.c(jq.a, j)) {
                InterfaceC1723Qo1 interfaceC1723Qo1 = ud02.V;
                if (interfaceC1723Qo1 != null) {
                    ((C4105fa) interfaceC1723Qo1).x0.f(ud02, true);
                }
                ud02.W();
                return false;
            }
        }
        this.Z = new JQ(j);
        s0(j);
        this.e0.f = false;
        C2199Vd1 v = ud02.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).k0.s.e0.c = false;
                i2++;
            } while (i2 < i);
        }
        long a = this.Y ? this.P : OX2.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.Y = true;
        AbstractC8552xM0 X0 = c3016bE0.a().X0();
        if (!(X0 != null)) {
            EX2.e("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        c3016bE0.c = 2;
        c3016bE0.g = false;
        C2914ap1 snapshotObserver = ((C4105fa) XD0.a(ud02)).getSnapshotObserver();
        C5866mc c5866mc = new C5866mc(c3016bE0, j, 1);
        snapshotObserver.getClass();
        if (ud02.P != null) {
            snapshotObserver.a(ud02, snapshotObserver.b, c5866mc);
        } else {
            snapshotObserver.a(ud02, snapshotObserver.c, c5866mc);
        }
        c3016bE0.h = true;
        c3016bE0.i = true;
        if (RY2.b(ud02)) {
            c3016bE0.e = true;
            c3016bE0.f = true;
        } else {
            c3016bE0.d = true;
        }
        c3016bE0.c = 5;
        q0(OX2.a(X0.N, X0.O));
        return (((int) (a >> 32)) == X0.N && ((int) (4294967295L & a)) == X0.O) ? false : true;
    }

    @Override // defpackage.InterfaceC2503Yb1
    public final void Q(boolean z) {
        AbstractC8552xM0 X0;
        C3016bE0 c3016bE0 = this.l0;
        AbstractC8552xM0 X02 = c3016bE0.a().X0();
        if (Boolean.valueOf(z).equals(X02 != null ? Boolean.valueOf(X02.S) : null) || (X0 = c3016bE0.a().X0()) == null) {
            return;
        }
        X0.S = z;
    }

    @Override // defpackage.F61
    public final int X(int i) {
        F0();
        return this.l0.a().X0().X(i);
    }

    @Override // defpackage.T8
    public final void Z() {
        UD0.S(this.l0.a, false, 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if ((r1 != null ? r1.k0.c : 0) == 4) goto L14;
     */
    @Override // defpackage.F61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC8693xv1 b(long j) {
        C3016bE0 c3016bE0 = this.l0;
        UD0 s = c3016bE0.a.s();
        int i = s != null ? s.k0.c : 0;
        int i2 = 2;
        UD0 ud0 = c3016bE0.a;
        if (i != 2) {
            UD0 s2 = ud0.s();
        }
        c3016bE0.b = false;
        UD0 s3 = ud0.s();
        if (s3 == null) {
            this.V = 3;
        } else {
            if (this.V != 3 && !ud0.i0) {
                EX2.e("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            C3016bE0 c3016bE02 = s3.k0;
            int C = AbstractC8195vw.C(c3016bE02.c);
            if (C == 0 || C == 1) {
                i2 = 1;
            } else if (C != 2 && C != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(IB0.o(c3016bE02.c)));
            }
            this.V = i2;
        }
        if (ud0.u0 == 3) {
            ud0.f();
        }
        I0(j);
        return this;
    }

    @Override // defpackage.T8
    public final VD0 c() {
        return this.e0;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        F0();
        return this.l0.a().X0().d0(i);
    }

    @Override // defpackage.F61
    public final int e(int i) {
        F0();
        return this.l0.a().X0().e(i);
    }

    @Override // defpackage.T8
    public final void h(I i) {
        C2199Vd1 v = this.l0.a.v();
        int i2 = v.P;
        if (i2 > 0) {
            Object[] objArr = v.N;
            int i3 = 0;
            do {
                i.l(((UD0) objArr[i3]).k0.s);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // defpackage.AbstractC8693xv1, defpackage.F61
    public final Object i() {
        return this.j0;
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        F0();
        return this.l0.a().X0().i0(i);
    }

    @Override // defpackage.AbstractC8693xv1
    public final int j0(C0683Go0 c0683Go0) {
        C3016bE0 c3016bE0 = this.l0;
        UD0 s = c3016bE0.a.s();
        int i = s != null ? s.k0.c : 0;
        VD0 vd0 = this.e0;
        if (i == 2) {
            vd0.c = true;
        } else {
            UD0 s2 = c3016bE0.a.s();
            if ((s2 != null ? s2.k0.c : 0) == 4) {
                vd0.d = true;
            }
        }
        this.W = true;
        int j0 = c3016bE0.a().X0().j0(c0683Go0);
        this.W = false;
        return j0;
    }

    @Override // defpackage.T8
    public final C5451kx0 l() {
        return (C5451kx0) this.l0.a.j0.c;
    }

    @Override // defpackage.AbstractC8693xv1
    public final int l0() {
        return this.l0.a().X0().l0();
    }

    @Override // defpackage.T8
    public final T8 m() {
        C3016bE0 c3016bE0;
        UD0 s = this.l0.a.s();
        if (s == null || (c3016bE0 = s.k0) == null) {
            return null;
        }
        return c3016bE0.s;
    }

    @Override // defpackage.AbstractC8693xv1
    public final int m0() {
        return this.l0.a().X0().m0();
    }

    @Override // defpackage.T8
    public final void p() {
        C2199Vd1 v;
        int i;
        this.h0 = true;
        VD0 vd0 = this.e0;
        vd0.i();
        C3016bE0 c3016bE0 = this.l0;
        boolean z = c3016bE0.h;
        UD0 ud0 = c3016bE0.a;
        if (z && (i = (v = ud0.v()).P) > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (ud02.k0.g && ud02.q() == 1) {
                    ZD0 zd0 = ud02.k0.s;
                    if (zd0.I0((zd0 != null ? zd0.Z : null).a)) {
                        UD0.S(ud0, false, 7);
                    }
                }
                i2++;
            } while (i2 < i);
        }
        AbstractC8552xM0 abstractC8552xM0 = l().z0;
        if (c3016bE0.i || (!this.W && !abstractC8552xM0.U && c3016bE0.h)) {
            c3016bE0.h = false;
            int i3 = c3016bE0.c;
            c3016bE0.c = 4;
            InterfaceC1723Qo1 a = XD0.a(ud0);
            c3016bE0.g(false);
            C2914ap1 snapshotObserver = ((C4105fa) a).getSnapshotObserver();
            C4224g3 c4224g3 = new C4224g3(this, (C5200jx0) abstractC8552xM0, c3016bE0, 21);
            snapshotObserver.getClass();
            if (ud0.P != null) {
                snapshotObserver.a(ud0, snapshotObserver.h, c4224g3);
            } else {
                snapshotObserver.a(ud0, snapshotObserver.e, c4224g3);
            }
            c3016bE0.c = i3;
            if (c3016bE0.o && abstractC8552xM0.U) {
                requestLayout();
            }
            c3016bE0.i = false;
        }
        if (vd0.d) {
            vd0.e = true;
        }
        if (vd0.b && vd0.f()) {
            vd0.h();
        }
        this.h0 = false;
    }

    @Override // defpackage.AbstractC8693xv1
    public final void p0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        H0(j, interfaceC0543Ff0, null);
    }

    @Override // defpackage.T8
    public final boolean q() {
        return this.d0;
    }

    @Override // defpackage.T8
    public final void requestLayout() {
        this.l0.a.R(false);
    }

    public final void t0() {
        boolean z = this.d0;
        this.d0 = true;
        C3016bE0 c3016bE0 = this.l0;
        if (!z && c3016bE0.g) {
            UD0.S(c3016bE0.a, true, 6);
        }
        C2199Vd1 v = c3016bE0.a.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                UD0 ud0 = (UD0) objArr[i2];
                ZD0 zd0 = ud0.k0.s;
                if (zd0 == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.".toString());
                }
                if (zd0.U != Integer.MAX_VALUE) {
                    zd0.t0();
                    UD0.V(ud0);
                }
                i2++;
            } while (i2 < i);
        }
    }

    public final void x0() {
        if (this.d0) {
            int i = 0;
            this.d0 = false;
            C2199Vd1 v = this.l0.a.v();
            int i2 = v.P;
            if (i2 > 0) {
                Object[] objArr = v.N;
                do {
                    ((UD0) objArr[i]).k0.s.x0();
                    i++;
                } while (i < i2);
            }
        }
    }
}
