package defpackage;

/* loaded from: classes.dex */
public final class KA1 extends AbstractC0112Bb1 implements InterfaceC2915ap2, RA1, ZO {
    public LA1 a0;
    public boolean b0;
    public boolean c0;

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        S0();
    }

    @Override // defpackage.RA1
    public final void K(HA1 ha1, IA1 ia1, long j) {
        if (ia1 == IA1.O) {
            if (AbstractC3579dT2.c(ha1.d, 4)) {
                this.c0 = true;
                R0();
            } else if (AbstractC3579dT2.c(ha1.d, 5)) {
                S0();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, UG1] */
    public final void Q0() {
        LA1 la1;
        ?? obj = new Object();
        RP2.e(this, new E41(obj, 3));
        KA1 ka1 = (KA1) obj.N;
        if (ka1 == null || (la1 = ka1.a0) == null) {
            la1 = this.a0;
        }
        MA1 ma1 = (MA1) AbstractC8216w03.b(this, AbstractC3560dP.s);
        if (ma1 != null) {
            Z9 z9 = (Z9) ma1;
            if (la1 == null) {
                LA1.a.getClass();
                la1 = EO2.a;
            }
            C8607xa.a.a(z9.a, la1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, QG1] */
    public final void R0() {
        ?? obj = new Object();
        obj.N = true;
        if (!this.b0) {
            RP2.f(this, new C4211g00(obj, 1));
        }
        if (obj.N) {
            Q0();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, UG1] */
    public final void S0() {
        C0589Fq2 c0589Fq2;
        MA1 ma1;
        if (this.c0) {
            this.c0 = false;
            if (this.Z) {
                ?? obj = new Object();
                RP2.e(this, new E41(obj, 1));
                KA1 ka1 = (KA1) obj.N;
                if (ka1 != null) {
                    ka1.Q0();
                    c0589Fq2 = C0589Fq2.a;
                } else {
                    c0589Fq2 = null;
                }
                if (c0589Fq2 != null || (ma1 = (MA1) AbstractC8216w03.b(this, AbstractC3560dP.s)) == null) {
                    return;
                }
                LA1.a.getClass();
                C8607xa.a.a(((Z9) ma1).a, EO2.a);
            }
        }
    }

    @Override // defpackage.RA1
    public final void m0() {
        S0();
    }

    @Override // defpackage.InterfaceC2915ap2
    public final /* bridge */ /* synthetic */ Object q() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }
}
