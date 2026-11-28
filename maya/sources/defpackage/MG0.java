package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* loaded from: classes.dex */
public final class MG0 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MG0(List list, Object obj, long j, int i) {
        super(4);
        this.O = i;
        this.P = list;
        this.R = obj;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        switch (this.O) {
            case 0:
                TE0 te0 = (TE0) obj;
                int intValue = ((Number) obj2).intValue();
                TO to = (TO) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i = (to.g(te0) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= to.e(intValue) ? 32 : 16;
                }
                if ((i & 147) == 146 && to.F()) {
                    to.V();
                } else {
                    C1727Qp1 c1727Qp1 = (C1727Qp1) this.P.get(intValue);
                    to.b0(-1405905898);
                    VF0 vf0 = (VF0) c1727Qp1.N;
                    HR2.b(d.d(C9113zb1.b, 1.0f), new B80(15, vf0, (InterfaceC1367Nd1) this.R), null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1676289906, to, new LG0(vf0, this.Q, (YF0) c1727Qp1.O, 0)), to, 12582918, 124);
                    to.r(false);
                }
                return C0589Fq2.a;
            default:
                C9020zE0 c9020zE0 = (C9020zE0) obj;
                int intValue3 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i2 = (to2.g(c9020zE0) ? 4 : 2) | intValue4;
                } else {
                    i2 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i2 |= to2.e(intValue3) ? 32 : 16;
                }
                if ((i2 & 147) == 146 && to2.F()) {
                    to2.V();
                } else {
                    C6191nu2 c6191nu2 = (C6191nu2) this.P.get(intValue3);
                    to2.b0(1039781136);
                    InterfaceC0216Cb1 f = d.f(d.d(C9113zb1.b, 1.0f), 116);
                    to2.b0(172092765);
                    InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
                    boolean g = to2.g(interfaceC0543Ff0) | to2.g(c6191nu2);
                    Object Q = to2.Q();
                    if (g || Q == OO.a) {
                        Q = new VZ1(17, (Q7) interfaceC0543Ff0, c6191nu2);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    float f2 = 14;
                    HR2.a(a.e(f, false, null, null, (InterfaceC0439Ef0) Q, 7), this.Q, 20, new C9169zp1(f2, f2, f2, f2), AbstractC1416Np2.o(-1481902572, to2, new C0357Dk2(c6191nu2, 4)), to2, 28032, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
        }
    }
}
