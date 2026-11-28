package defpackage;

/* renamed from: kx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5451kx0 extends AbstractC8883yg1 {
    public static final C8861yb A0;
    public final C8630xf2 y0;
    public AbstractC8552xM0 z0;

    static {
        C8861yb a = OS2.a();
        int i = ZK.i;
        a.l(ZK.e);
        a.s(1.0f);
        a.t(1);
        A0 = a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, xf2] */
    public C5451kx0(UD0 ud0) {
        super(ud0);
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.Q = 0;
        this.y0 = abstractC0112Bb1;
        abstractC0112Bb1.U = this;
        this.z0 = ud0.P != null ? new AbstractC8552xM0(this) : null;
    }

    @Override // defpackage.AbstractC8883yg1
    public final void U0() {
        if (this.z0 == null) {
            this.z0 = new AbstractC8552xM0(this);
        }
    }

    @Override // defpackage.F61
    public final int X(int i) {
        C7700tx0 r = this.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.i((AbstractC8883yg1) ud0.j0.d, ud0.m(), i);
    }

    @Override // defpackage.AbstractC8883yg1
    public final AbstractC8552xM0 X0() {
        return this.z0;
    }

    @Override // defpackage.AbstractC8883yg1
    public final AbstractC0112Bb1 Z0() {
        return this.y0;
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        s0(j);
        UD0 ud0 = this.Y;
        C2199Vd1 v = ud0.v();
        int i = v.P;
        if (i > 0) {
            Object[] objArr = v.N;
            int i2 = 0;
            do {
                ((UD0) objArr[i2]).k0.r.X = 3;
                i2++;
            } while (i2 < i);
        }
        p1(ud0.c0.f(this, ud0.m(), j));
        j1();
        return this;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        C7700tx0 r = this.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.b((AbstractC8883yg1) ud0.j0.d, ud0.m(), i);
    }

    @Override // defpackage.F61
    public final int e(int i) {
        C7700tx0 r = this.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.a((AbstractC8883yg1) ud0.j0.d, ud0.m(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8883yg1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        boolean z3;
        InterfaceC1619Po1 interfaceC1619Po1;
        UD0 ud0 = this.Y;
        boolean z4 = false;
        if (interfaceC8133vg1.k(ud0)) {
            if (HO2.e(j) && ((interfaceC1619Po1 = this.r0) == null || !this.d0 || interfaceC1619Po1.l(j))) {
                z3 = z2;
            } else if (z) {
                float Q0 = Q0(j, Y0());
                if (!Float.isInfinite(Q0) && !Float.isNaN(Q0)) {
                    z3 = false;
                }
            }
            z4 = true;
            if (z4) {
                return;
            }
            int i = c8410wn0.P;
            C2199Vd1 u = ud0.u();
            int i2 = u.P;
            if (i2 > 0) {
                Object[] objArr = u.N;
                int i3 = i2 - 1;
                do {
                    UD0 ud02 = (UD0) objArr[i3];
                    if (ud02.F()) {
                        interfaceC8133vg1.d(ud02, j, c8410wn0, z, z3);
                        long d = c8410wn0.d();
                        if (Float.intBitsToFloat((int) (d >> 32)) < 0.0f && ((int) (d & 4294967295L)) != 0) {
                            if (!c8410wn0.R) {
                                break;
                            } else {
                                c8410wn0.P = c8410wn0.Q - 1;
                            }
                        }
                    }
                    i3--;
                } while (i3 >= 0);
            }
            c8410wn0.P = i;
            return;
        }
        z3 = z2;
        if (z4) {
        }
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        C7700tx0 r = this.Y.r();
        I61 E = r.E();
        UD0 ud0 = (UD0) r.O;
        return E.g((AbstractC8883yg1) ud0.j0.d, ud0.m(), i);
    }

    @Override // defpackage.AbstractC8883yg1
    public final void l1(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        UD0 ud0 = this.Y;
        InterfaceC1723Qo1 a = XD0.a(ud0);
        C2199Vd1 u = ud0.u();
        int i = u.P;
        if (i > 0) {
            Object[] objArr = u.N;
            int i2 = 0;
            do {
                UD0 ud02 = (UD0) objArr[i2];
                if (ud02.F()) {
                    ud02.j(interfaceC2489Xy, c1183Lj0);
                }
                i2++;
            } while (i2 < i);
        }
        if (((C4105fa) a).getShowLayoutBounds()) {
            S0(interfaceC2489Xy, A0);
        }
    }

    @Override // defpackage.AbstractC8883yg1
    public final void m1(long j, float f, C1183Lj0 c1183Lj0) {
        if (this.Z) {
            n1(X0().Z, f, null, c1183Lj0);
        } else {
            n1(j, f, null, c1183Lj0);
        }
        if (this.T) {
            return;
        }
        k1();
        this.Y.k0.r.H0();
    }

    @Override // defpackage.AbstractC8693xv1
    public final void p0(long j, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (this.Z) {
            n1(X0().Z, f, interfaceC0543Ff0, null);
        } else {
            n1(j, f, interfaceC0543Ff0, null);
        }
        if (this.T) {
            return;
        }
        k1();
        this.Y.k0.r.H0();
    }

    @Override // defpackage.AbstractC8052vM0
    public final int t0(C0683Go0 c0683Go0) {
        AbstractC8552xM0 abstractC8552xM0 = this.z0;
        if (abstractC8552xM0 != null) {
            return abstractC8552xM0.t0(c0683Go0);
        }
        C2765aE0 c2765aE0 = this.Y.k0.r;
        boolean z = c2765aE0.Y;
        VD0 vd0 = c2765aE0.h0;
        if (!z) {
            C3016bE0 c3016bE0 = c2765aE0.u0;
            if (c3016bE0.c == 1) {
                vd0.f = true;
                if (vd0.b) {
                    c3016bE0.e = true;
                    c3016bE0.f = true;
                }
            } else {
                vd0.g = true;
            }
        }
        c2765aE0.l().U = true;
        c2765aE0.p();
        c2765aE0.l().U = false;
        Integer num = (Integer) vd0.i.get(c0683Go0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}
