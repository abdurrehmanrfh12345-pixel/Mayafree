package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class CL1 extends AbstractC0112Bb1 implements ZO, Z00, ED0 {
    public final C7121rd1 a0;
    public final boolean b0;
    public final float c0;
    public final InterfaceC4296gL d0;
    public final InterfaceC0439Ef0 e0;
    public C7567tQ f0;
    public float g0;
    public boolean i0;
    public long h0 = 0;
    public final C9121zd1 j0 = new C9121zd1();

    public CL1(C7121rd1 c7121rd1, boolean z, float f, CW cw, DW dw) {
        this.a0 = c7121rd1;
        this.b0 = z;
        this.c0 = f;
        this.d0 = cw;
        this.e0 = dw;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final boolean F0() {
        return false;
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        KX2.d(E0(), null, 0, new BL1(this, null), 3);
    }

    public abstract void Q0(SB1 sb1, long j, float f);

    public abstract void R0(InterfaceC2712a10 interfaceC2712a10);

    public final void S0(UB1 ub1) {
        if (ub1 instanceof SB1) {
            Q0((SB1) ub1, this.h0, this.g0);
        } else if (ub1 instanceof TB1) {
            T0(((TB1) ub1).a);
        } else if (ub1 instanceof RB1) {
            T0(((RB1) ub1).a);
        }
    }

    public abstract void T0(SB1 sb1);

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        wd0.b();
        C7567tQ c7567tQ = this.f0;
        if (c7567tQ != null) {
            c7567tQ.j(wd0, this.g0, this.d0.a());
        }
        R0(wd0);
    }

    @Override // defpackage.ED0
    public final void t(long j) {
        this.i0 = true;
        PW pw = AbstractC4793iJ2.g(this).e0;
        this.h0 = OX2.c(j);
        float f = this.c0;
        this.g0 = Float.isNaN(f) ? AbstractC7549tL1.a(pw, this.b0, this.h0) : pw.B(f);
        C9121zd1 c9121zd1 = this.j0;
        Object[] objArr = c9121zd1.a;
        int i = c9121zd1.b;
        for (int i2 = 0; i2 < i; i2++) {
            S0((UB1) objArr[i2]);
        }
        Arrays.fill(c9121zd1.a, 0, c9121zd1.b, (Object) null);
        c9121zd1.b = 0;
    }
}
