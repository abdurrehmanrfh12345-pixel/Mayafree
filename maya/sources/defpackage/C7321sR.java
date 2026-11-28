package defpackage;

/* renamed from: sR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7321sR extends AbstractC0112Bb1 implements ED0, ZO {
    public EnumC2135Un1 a0;
    public final FQ1 b0;
    public boolean c0;
    public InterfaceC4428gs d0;
    public GD0 f0;
    public WF1 g0;
    public boolean h0;
    public boolean j0;
    public final C2253Vr e0 = new C2253Vr(0);
    public long i0 = 0;

    public C7321sR(EnumC2135Un1 enumC2135Un1, FQ1 fq1, boolean z, InterfaceC4428gs interfaceC4428gs) {
        this.a0 = enumC2135Un1;
        this.b0 = fq1;
        this.c0 = z;
        this.d0 = interfaceC4428gs;
    }

    public static final float Q0(C7321sR c7321sR, InterfaceC4428gs interfaceC4428gs) {
        WF1 wf1;
        float a;
        int compare;
        if (C0411Dy0.a(c7321sR.i0, 0L)) {
            return 0.0f;
        }
        C2199Vd1 c2199Vd1 = c7321sR.e0.a;
        int i = c2199Vd1.P;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c2199Vd1.N;
            wf1 = null;
            while (true) {
                WF1 wf12 = (WF1) ((C6572pR) objArr[i2]).a.a();
                if (wf12 != null) {
                    long e = wf12.e();
                    long c = OX2.c(c7321sR.i0);
                    int ordinal = c7321sR.a0.ordinal();
                    if (ordinal == 0) {
                        compare = Float.compare(C5716m02.b(e), C5716m02.b(c));
                    } else {
                        if (ordinal != 1) {
                            throw new RuntimeException();
                        }
                        compare = Float.compare(C5716m02.d(e), C5716m02.d(c));
                    }
                    if (compare <= 0) {
                        wf1 = wf12;
                    } else if (wf1 == null) {
                        wf1 = wf12;
                    }
                }
                i2--;
                if (i2 < 0) {
                    break;
                }
            }
        } else {
            wf1 = null;
        }
        if (wf1 == null) {
            WF1 R0 = c7321sR.h0 ? c7321sR.R0() : null;
            if (R0 == null) {
                return 0.0f;
            }
            wf1 = R0;
        }
        long c2 = OX2.c(c7321sR.i0);
        int ordinal2 = c7321sR.a0.ordinal();
        if (ordinal2 == 0) {
            float f = wf1.d;
            float f2 = wf1.b;
            a = interfaceC4428gs.a(f2, f - f2, C5716m02.b(c2));
        } else {
            if (ordinal2 != 1) {
                throw new RuntimeException();
            }
            float f3 = wf1.c;
            float f4 = wf1.a;
            a = interfaceC4428gs.a(f4, f3 - f4, C5716m02.d(c2));
        }
        return a;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    public final WF1 R0() {
        if (!this.Z) {
            return null;
        }
        AbstractC8883yg1 f = AbstractC4793iJ2.f(this);
        GD0 gd0 = this.f0;
        if (gd0 != null) {
            if (!gd0.I()) {
                gd0 = null;
            }
            if (gd0 != null) {
                return f.N(gd0, false);
            }
        }
        return null;
    }

    public final boolean S0(WF1 wf1, long j) {
        long U0 = U0(wf1, j);
        return Math.abs(C7891ui1.e(U0)) <= 0.5f && Math.abs(C7891ui1.f(U0)) <= 0.5f;
    }

    public final void T0() {
        InterfaceC4428gs interfaceC4428gs = this.d0;
        if (interfaceC4428gs == null) {
            interfaceC4428gs = (InterfaceC4428gs) AbstractC8216w03.b(this, AbstractC4929is.a);
        }
        if (!(!this.j0)) {
            throw new IllegalStateException("launchAnimation called when previous animation was running".toString());
        }
        KX2.d(E0(), null, 4, new C7071rR(this, new C0385Dr2(interfaceC4428gs.b()), interfaceC4428gs, null), 1);
    }

    public final long U0(WF1 wf1, long j) {
        long c = OX2.c(j);
        int ordinal = this.a0.ordinal();
        if (ordinal == 0) {
            InterfaceC4428gs interfaceC4428gs = this.d0;
            if (interfaceC4428gs == null) {
                interfaceC4428gs = (InterfaceC4428gs) AbstractC8216w03.b(this, AbstractC4929is.a);
            }
            float f = wf1.d;
            float f2 = wf1.b;
            return HO2.a(0.0f, interfaceC4428gs.a(f2, f - f2, C5716m02.b(c)));
        }
        if (ordinal != 1) {
            throw new RuntimeException();
        }
        InterfaceC4428gs interfaceC4428gs2 = this.d0;
        if (interfaceC4428gs2 == null) {
            interfaceC4428gs2 = (InterfaceC4428gs) AbstractC8216w03.b(this, AbstractC4929is.a);
        }
        float f3 = wf1.c;
        float f4 = wf1.a;
        return HO2.a(interfaceC4428gs2.a(f4, f3 - f4, C5716m02.d(c)), 0.0f);
    }

    @Override // defpackage.ED0
    public final void t(long j) {
        int c;
        WF1 R0;
        long j2 = this.i0;
        this.i0 = j;
        int ordinal = this.a0.ordinal();
        if (ordinal == 0) {
            c = TX2.c((int) (j & 4294967295L), (int) (4294967295L & j2));
        } else {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            c = TX2.c((int) (j >> 32), (int) (j2 >> 32));
        }
        if (c < 0 && (R0 = R0()) != null) {
            WF1 wf1 = this.g0;
            if (wf1 == null) {
                wf1 = R0;
            }
            if (!this.j0 && !this.h0 && S0(wf1, j2) && !S0(R0, j)) {
                this.h0 = true;
                T0();
            }
            this.g0 = R0;
        }
    }
}
