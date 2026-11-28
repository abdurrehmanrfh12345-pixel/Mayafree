package defpackage;

import java.util.List;

/* renamed from: m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5734m5 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ float P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5734m5(float f, Object obj, Object obj2, int i) {
        super(1);
        this.O = i;
        this.P = f;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                TK1 tk1 = (TK1) obj;
                C2945ax0 c2945ax0 = (C2945ax0) ((J92) this.Q);
                tk1.t(tk1.f0.a() * this.P * (-((Number) c2945ax0.Q.getValue()).floatValue()) * 0.07f);
                float floatValue = (((Number) c2945ax0.Q.getValue()).floatValue() * 0.05f) + 1.0f;
                tk1.h(floatValue);
                tk1.i(floatValue);
                tk1.g(((Number) ((J92) this.R).getValue()).floatValue() * 4.0f);
                return C0589Fq2.a;
            case 1:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                float f = this.P;
                C4109fb c4109fb = (C4109fb) this.Q;
                AbstractC3043bL abstractC3043bL = (AbstractC3043bL) this.R;
                C4526hF2 c4526hF2 = wd0.N.O;
                long C = c4526hF2.C();
                c4526hF2.t().o();
                try {
                    CP cp = (CP) c4526hF2.O;
                    cp.F(f, 0.0f);
                    cp.A(45.0f, 0L);
                    wd0.E(c4109fb, 0L, 1.0f, C1770Ra0.a, (C1725Qp) abstractC3043bL, 3);
                    AbstractC5894mj.r(c4526hF2, C);
                    return C0589Fq2.a;
                } catch (Throwable th) {
                    AbstractC5894mj.r(c4526hF2, C);
                    throw th;
                }
            case 2:
                List list = (List) this.Q;
                ((C9024zF0) obj).p(list.size(), null, new C1457Oa(21, list), new C5802mM(new C8914yo0(list, this.P, (InterfaceC0543Ff0) this.R), true, -632812321));
                return C0589Fq2.a;
            case 3:
                C6120nd c6120nd = (C6120nd) obj;
                float f2 = this.P;
                float f3 = 0.0f;
                if (f2 > 0.0f) {
                    f3 = BU2.h(((Number) c6120nd.e.getValue()).floatValue(), f2);
                } else if (f2 < 0.0f) {
                    f3 = BU2.e(((Number) c6120nd.e.getValue()).floatValue(), f2);
                }
                RG1 rg1 = (RG1) this.Q;
                float f4 = f3 - rg1.N;
                if (f4 != ((ZP1) this.R).a(f4) || f3 != ((Number) c6120nd.e.getValue()).floatValue()) {
                    c6120nd.a();
                }
                rg1.N += f4;
                return C0589Fq2.a;
            case 4:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                C1569Pc c1569Pc = ((C2024Tl2) this.R).d0;
                AbstractC8443wv1.f(abstractC8443wv1, (AbstractC8693xv1) this.Q, (int) (c1569Pc != null ? ((Number) c1569Pc.d()).floatValue() : this.P), 0);
                return C0589Fq2.a;
            default:
                long longValue = ((Number) obj).longValue();
                C0385Dr2 c0385Dr2 = (C0385Dr2) this.Q;
                if (c0385Dr2.b == Long.MIN_VALUE) {
                    c0385Dr2.b = longValue;
                }
                float f5 = c0385Dr2.e;
                C6870qd c6870qd = new C6870qd(f5);
                float f6 = this.P;
                C6870qd c6870qd2 = C0385Dr2.f;
                long b = f6 == 0.0f ? c0385Dr2.a.b(new C6870qd(f5), c6870qd2, c0385Dr2.c) : AbstractC4078fT0.f(((float) (longValue - c0385Dr2.b)) / f6);
                float f7 = ((C6870qd) c0385Dr2.a.o(b, c6870qd, c6870qd2, c0385Dr2.c)).a;
                c0385Dr2.c = (C6870qd) c0385Dr2.a.m(b, c6870qd, c6870qd2, c0385Dr2.c);
                c0385Dr2.b = longValue;
                float f8 = c0385Dr2.e - f7;
                c0385Dr2.e = f7;
                ((InterfaceC0543Ff0) this.R).l(Float.valueOf(f8));
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5734m5(AbstractC8693xv1 abstractC8693xv1, C2024Tl2 c2024Tl2, float f) {
        super(1);
        this.O = 4;
        this.Q = abstractC8693xv1;
        this.R = c2024Tl2;
        this.P = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5734m5(Object obj, float f, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = f;
        this.R = interfaceC0543Ff0;
    }
}
