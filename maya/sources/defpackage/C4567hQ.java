package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;

/* renamed from: hQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4567hQ extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ YP P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4567hQ(YP yp, int i) {
        super(3);
        this.O = i;
        this.P = yp;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                int i = 16;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    for (String str : this.P.f) {
                        C9113zb1 c9113zb1 = C9113zb1.b;
                        InterfaceC0216Cb1 o = a.o(c9113zb1, 0.0f, X51.a, 1);
                        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
                        int i2 = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h = CP0.h(to, o);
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
                        YQ2.c(to, JO.f, b);
                        YQ2.c(to, JO.e, n);
                        C6060nO c6060nO = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to, i2, c6060nO);
                        }
                        YQ2.c(to, JO.d, h);
                        C1854Rv0 q = M03.q();
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        AbstractC0699Gs0.a(q, null, d.l(a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), i), C1589Ph.c().n, to, 432, 0);
                        AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                        C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        to.r(true);
                        i = i;
                    }
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    int i3 = 0;
                    int i4 = 0;
                    for (Object obj4 : this.P.j) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            TK.s();
                            throw null;
                        }
                        String str2 = (String) obj4;
                        C9113zb1 c9113zb12 = C9113zb1.b;
                        InterfaceC0216Cb1 o2 = a.o(c9113zb12, 0.0f, X51.a, 1);
                        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to2, i3);
                        int i6 = to2.P;
                        InterfaceC3431ct1 n2 = to2.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to2, o2);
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
                        YQ2.c(to2, JO.f, b2);
                        YQ2.c(to2, JO.e, n2);
                        C6060nO c6060nO2 = JO.g;
                        if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i6))) {
                            AbstractC4244g8.n(i6, to2, i6, c6060nO2);
                        }
                        YQ2.c(to2, JO.d, h2);
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph c1589Ph2 = C1589Ph.a;
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(i5 + ".", null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to2, 0, 0, 65530);
                        AbstractC8216w03.a(to2, d.p(c9113zb12, X51.b));
                        C6655pl2 I3 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        c1589Ph2.a();
                        AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to2, 0, 0, 65530);
                        to2.r(true);
                        i4 = i5;
                        i3 = i3;
                    }
                }
                return C0589Fq2.a;
        }
    }
}
