package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* loaded from: classes.dex */
public final class DG0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ List Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DG0(List list, List list2, int i) {
        super(2);
        this.O = i;
        this.P = list;
        this.Q = list2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    boolean z = false;
                    InterfaceC0216Cb1 e = FY2.e(d.h(c9113zb1, 0.0f, 400, 1), FY2.d(0, to, 0, 1));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, e);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.b0(-882601888);
                    int i2 = 0;
                    for (Object obj3 : this.P) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            TK.s();
                            throw null;
                        }
                        int intValue = ((Number) obj3).intValue();
                        List list = this.Q;
                        AbstractC6028nG.i((String) ((InterfaceC1367Nd1) list.get(i2)).getValue(), new CG0(list, i2, 0), a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7), false, false, null, AbstractC1416Np2.o(-893037945, to, new C7211s(intValue, 23)), null, null, null, null, null, null, false, null, null, null, true, 0, 0, null, AbstractC5106jZ2.o(to), to, 1573248, 12582912, 0, 1966008);
                        i2 = i3;
                        c9113zb1 = c9113zb1;
                        z = false;
                    }
                    to.r(z);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    boolean z2 = false;
                    InterfaceC0216Cb1 e2 = FY2.e(d.h(c9113zb12, 0.0f, 420, 1), FY2.d(0, to2, 0, 1));
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i4 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, e2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo02);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO2 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to2, i4, c6060nO2);
                    }
                    YQ2.c(to2, JO.d, h2);
                    to2.b0(1161277333);
                    int i5 = 0;
                    for (Object obj4 : this.P) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            TK.s();
                            throw null;
                        }
                        String str = (String) ((C1727Qp1) obj4).N;
                        List list2 = this.Q;
                        AbstractC6028nG.i((String) ((InterfaceC1367Nd1) list2.get(i5)).getValue(), new CG0(list2, i5, 1), a.q(d.d(c9113zb12, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7), false, false, null, AbstractC1416Np2.o(1365842715, to2, new C4909in(str, 5)), null, null, null, null, null, null, false, null, null, null, false, 0, 0, null, AbstractC5106jZ2.o(to2), to2, 1573248, 0, 0, 2097080);
                        i5 = i6;
                        c9113zb12 = c9113zb12;
                        z2 = false;
                    }
                    to2.r(z2);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
