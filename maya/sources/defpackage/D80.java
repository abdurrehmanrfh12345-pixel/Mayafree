package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class D80 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D80(List list, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(4);
        this.O = i;
        this.P = list;
        this.Q = interfaceC1367Nd1;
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
                    C1381Nh c1381Nh = (C1381Nh) this.P.get(intValue);
                    to.b0(-386490708);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(d, false, null, null, new B80(0, c1381Nh, interfaceC1367Nd1), 7), 0.0f, 4, 1);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i3 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, o);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to, i3, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 34), AbstractC6304oM1.b(8));
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(f, C1589Ph.c().i, PO2.a);
                    I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                    int i4 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, b2);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, e);
                    YQ2.c(to, c6060nO2, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to, i4, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    C4109fb c4109fb = c1381Nh.c;
                    to.b0(-1335233460);
                    if (c4109fb != null) {
                        AbstractC4088fV2.b(c4109fb, null, d.c, null, to, 440, 248);
                    }
                    to.r(false);
                    to.r(true);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 10));
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    c1589Ph.a();
                    long j = C1589Ph.c().p;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    AbstractC2020Tk2.b(c1381Nh.b, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65528);
                    boolean contains = ((Set) interfaceC1367Nd1.getValue()).contains(c1381Nh.a);
                    C80 c80 = new C80(0, c1381Nh, interfaceC1367Nd1);
                    c1589Ph.a();
                    AbstractC4013fD.a(contains, c80, null, false, AbstractC7606tZ2.a(C1589Ph.c().k, to), null, to, 0);
                    to.r(true);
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
                    AbstractC2054Tt0 abstractC2054Tt0 = (AbstractC2054Tt0) this.P.get(intValue3);
                    to2.b0(-229241613);
                    to2.b0(-1254320322);
                    boolean g = to2.g(abstractC2054Tt0);
                    Object Q = to2.Q();
                    if (g || Q == OO.a) {
                        Q = new C5982n41(4, abstractC2054Tt0, this.Q);
                        to2.l0(Q);
                    }
                    to2.r(false);
                    AbstractC8375we1.d(abstractC2054Tt0, (InterfaceC0439Ef0) Q, to2, 0);
                    to2.r(false);
                }
                return C0589Fq2.a;
        }
    }
}
