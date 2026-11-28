package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class ZO0 extends AbstractC0112Bb1 implements InterfaceC7144rj0, Z00, InterfaceC7081rT1, InterfaceC4390gi1 {
    public InterfaceC0543Ff0 a0;
    public InterfaceC0543Ff0 b0;
    public InterfaceC0543Ff0 c0;
    public float d0;
    public boolean e0;
    public long f0;
    public float g0;
    public float h0;
    public boolean i0;
    public InterfaceC8447ww1 j0;
    public View k0;
    public PW l0;
    public InterfaceC8197vw1 m0;
    public C2840aX o0;
    public C0411Dy0 q0;
    public C4181ft r0;
    public final C3419cq1 n0 = AbstractC6217o03.g(null, UG.Y);
    public long p0 = 9205357640488583168L;

    public ZO0(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, float f, boolean z, long j, float f2, float f3, boolean z2, InterfaceC8447ww1 interfaceC8447ww1) {
        this.a0 = interfaceC0543Ff0;
        this.b0 = interfaceC0543Ff02;
        this.c0 = interfaceC0543Ff03;
        this.d0 = f;
        this.e0 = z;
        this.f0 = j;
        this.g0 = f2;
        this.h0 = f3;
        this.i0 = z2;
        this.j0 = interfaceC8447ww1;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        M();
        this.r0 = AbstractC5607lZ2.a(0, 0, 7);
        KX2.d(E0(), null, 0, new YO0(this, null), 3);
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        InterfaceC8197vw1 interfaceC8197vw1 = this.m0;
        if (interfaceC8197vw1 != null) {
            ((C8697xw1) interfaceC8197vw1).b();
        }
        this.m0 = null;
    }

    @Override // defpackage.InterfaceC4390gi1
    public final void M() {
        BO2.a(this, new XO0(this, 2));
    }

    @Override // defpackage.InterfaceC7081rT1
    public final void N(C6332oT1 c6332oT1) {
        c6332oT1.f(AbstractC2809aP0.a, new XO0(this, 1));
    }

    public final long Q0() {
        if (this.o0 == null) {
            this.o0 = AbstractC6217o03.e(new XO0(this, 0));
        }
        C2840aX c2840aX = this.o0;
        if (c2840aX != null) {
            return ((C7891ui1) c2840aX.getValue()).a;
        }
        return 9205357640488583168L;
    }

    public final void R0() {
        InterfaceC8197vw1 interfaceC8197vw1 = this.m0;
        if (interfaceC8197vw1 != null) {
            ((C8697xw1) interfaceC8197vw1).b();
        }
        View view = this.k0;
        if (view == null) {
            view = AbstractC5042jJ2.c(this);
        }
        View view2 = view;
        this.k0 = view2;
        PW pw = this.l0;
        if (pw == null) {
            pw = AbstractC4793iJ2.g(this).e0;
        }
        PW pw2 = pw;
        this.l0 = pw2;
        this.m0 = this.j0.b(view2, this.e0, this.f0, this.g0, this.h0, this.i0, pw2, this.d0);
        T0();
    }

    public final void S0() {
        PW pw = this.l0;
        if (pw == null) {
            pw = AbstractC4793iJ2.g(this).e0;
            this.l0 = pw;
        }
        long j = ((C7891ui1) this.a0.l(pw)).a;
        long j2 = 9205357640488583168L;
        if (!HO2.f(j) || !HO2.f(Q0())) {
            this.p0 = 9205357640488583168L;
            InterfaceC8197vw1 interfaceC8197vw1 = this.m0;
            if (interfaceC8197vw1 != null) {
                ((C8697xw1) interfaceC8197vw1).b();
                return;
            }
            return;
        }
        this.p0 = C7891ui1.i(Q0(), j);
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b0;
        if (interfaceC0543Ff0 != null) {
            long j3 = ((C7891ui1) interfaceC0543Ff0.l(pw)).a;
            C7891ui1 c7891ui1 = new C7891ui1(j3);
            if (!HO2.f(j3)) {
                c7891ui1 = null;
            }
            if (c7891ui1 != null) {
                j2 = C7891ui1.i(Q0(), c7891ui1.a);
            }
        }
        long j4 = j2;
        if (this.m0 == null) {
            R0();
        }
        InterfaceC8197vw1 interfaceC8197vw12 = this.m0;
        if (interfaceC8197vw12 != null) {
            interfaceC8197vw12.a(this.d0, this.p0, j4);
        }
        T0();
    }

    public final void T0() {
        PW pw;
        InterfaceC8197vw1 interfaceC8197vw1 = this.m0;
        if (interfaceC8197vw1 == null || (pw = this.l0) == null) {
            return;
        }
        C8697xw1 c8697xw1 = (C8697xw1) interfaceC8197vw1;
        long c = c8697xw1.c();
        C0411Dy0 c0411Dy0 = this.q0;
        if ((c0411Dy0 instanceof C0411Dy0) && c == c0411Dy0.a) {
            return;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.c0;
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(new OZ(pw.y(OX2.c(c8697xw1.c()))));
        }
        this.q0 = new C0411Dy0(c8697xw1.c());
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        wd0.b();
        C4181ft c4181ft = this.r0;
        if (c4181ft != null) {
            c4181ft.o(C0589Fq2.a);
        }
    }

    @Override // defpackage.InterfaceC7144rj0
    public final void v(AbstractC8883yg1 abstractC8883yg1) {
        this.n0.setValue(abstractC8883yg1);
    }
}
