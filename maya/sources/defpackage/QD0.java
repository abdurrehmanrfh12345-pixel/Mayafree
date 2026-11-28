package defpackage;

/* loaded from: classes.dex */
public final class QD0 extends AbstractC8883yg1 {
    public static final C8861yb B0;
    public C1901Sh A0;
    public OD0 y0;
    public AbstractC8552xM0 z0;

    static {
        C8861yb a = OS2.a();
        int i = ZK.i;
        a.l(ZK.f);
        a.s(1.0f);
        a.t(1);
        B0 = a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QD0(UD0 ud0, OD0 od0) {
        super(ud0);
        this.y0 = od0;
        this.z0 = ud0.P != null ? new PD0(this) : null;
        if ((((AbstractC0112Bb1) od0).N.P & 512) == 0) {
            this.A0 = null;
        } else {
            IB0.k(od0);
            throw null;
        }
    }

    @Override // defpackage.AbstractC8883yg1
    public final void U0() {
        if (this.z0 == null) {
            this.z0 = new PD0(this);
        }
    }

    @Override // defpackage.F61
    public final int X(int i) {
        if (this.A0 == null) {
            return this.y0.c(this, this.a0, i);
        }
        throw null;
    }

    @Override // defpackage.AbstractC8883yg1
    public final AbstractC8552xM0 X0() {
        return this.z0;
    }

    @Override // defpackage.AbstractC8883yg1
    public final AbstractC0112Bb1 Z0() {
        return ((AbstractC0112Bb1) this.y0).N;
    }

    @Override // defpackage.F61
    public final AbstractC8693xv1 b(long j) {
        s0(j);
        C1901Sh c1901Sh = this.A0;
        if (c1901Sh == null) {
            p1(this.y0.h(this, this.a0, j));
            j1();
            return this;
        }
        J61 I0 = c1901Sh.N.z0.I0();
        I0.b();
        I0.a();
        throw null;
    }

    @Override // defpackage.F61
    public final int d0(int i) {
        if (this.A0 == null) {
            return this.y0.b(this, this.a0, i);
        }
        throw null;
    }

    @Override // defpackage.F61
    public final int e(int i) {
        if (this.A0 == null) {
            return this.y0.i(this, this.a0, i);
        }
        throw null;
    }

    @Override // defpackage.F61
    public final int i0(int i) {
        if (this.A0 == null) {
            return this.y0.g(this, this.a0, i);
        }
        throw null;
    }

    @Override // defpackage.AbstractC8883yg1
    public final void l1(InterfaceC2489Xy interfaceC2489Xy, C1183Lj0 c1183Lj0) {
        this.a0.R0(interfaceC2489Xy, c1183Lj0);
        if (((C4105fa) XD0.a(this.Y)).getShowLayoutBounds()) {
            S0(interfaceC2489Xy, B0);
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
        if (this.A0 != null) {
            throw null;
        }
        I0().d();
        this.a0.Z = false;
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
        if (this.A0 != null) {
            throw null;
        }
        I0().d();
        this.a0.Z = false;
    }

    @Override // defpackage.AbstractC8052vM0
    public final int t0(C0683Go0 c0683Go0) {
        AbstractC8552xM0 abstractC8552xM0 = this.z0;
        if (abstractC8552xM0 == null) {
            return JY2.a(this, c0683Go0);
        }
        Integer num = (Integer) abstractC8552xM0.d0.get(c0683Go0);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x1(OD0 od0) {
        if (!TX2.b(od0, this.y0)) {
            if ((((AbstractC0112Bb1) od0).N.P & 512) != 0) {
                AbstractC8232w42.l(od0);
                C1901Sh c1901Sh = this.A0;
                if (c1901Sh != null) {
                    AbstractC8232w42.l(od0);
                } else {
                    AbstractC8232w42.l(od0);
                    c1901Sh = new C1901Sh(this);
                }
                this.A0 = c1901Sh;
            } else {
                this.A0 = null;
            }
        }
        this.y0 = od0;
    }
}
