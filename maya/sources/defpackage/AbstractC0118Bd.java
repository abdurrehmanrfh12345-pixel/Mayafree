package defpackage;

import java.util.List;

/* renamed from: Bd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0118Bd {
    public static final C1727Qp1 a;

    static {
        H30 h30 = H30.N;
        a = new C1727Qp1(h30, h30);
    }

    public static final void a(C9119zd c9119zd, List list, TO to, int i) {
        to.d0(-1794596951);
        int i2 = (i & 6) == 0 ? (to.g(c9119zd) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= to.i(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                C8869yd c8869yd = (C8869yd) list.get(i3);
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) c8869yd.a;
                C1561Pa c1561Pa = C1561Pa.d;
                C9113zb1 c9113zb1 = C9113zb1.b;
                int i4 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
                YQ2.c(to, JO.f, c1561Pa);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                    AbstractC4244g8.n(i4, to, i4, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                interfaceC1063Kf0.i(c9119zd.subSequence(c8869yd.b, c8869yd.c).N, to, 0);
                to.r(true);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c9119zd, list, i, 4);
        }
    }
}
