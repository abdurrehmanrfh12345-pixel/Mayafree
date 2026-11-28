package defpackage;

import java.util.HashMap;

/* renamed from: kr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5426kr {
    public static final HashMap a = c(true);
    public static final HashMap b = c(false);
    public static final C1561Pa c = C1561Pa.e;

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-211209833);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && to.F()) {
            to.V();
        } else {
            int i3 = to.P;
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
            InterfaceC3431ct1 n = to.n();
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
            YQ2.c(to, JO.f, c);
            YQ2.c(to, JO.e, n);
            YQ2.c(to, JO.d, h);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb1, i, 0);
        }
    }

    public static final void b(AbstractC8443wv1 abstractC8443wv1, AbstractC8693xv1 abstractC8693xv1, F61 f61, HD0 hd0, int i, int i2, P8 p8) {
        P8 p82;
        Object i3 = f61.i();
        C2041Tq c2041Tq = i3 instanceof C2041Tq ? (C2041Tq) i3 : null;
        AbstractC8443wv1.e(abstractC8443wv1, abstractC8693xv1, ((c2041Tq == null || (p82 = c2041Tq.a0) == null) ? p8 : p82).a(OX2.a(abstractC8693xv1.N, abstractC8693xv1.O), OX2.a(i, i2), hd0));
    }

    public static final HashMap c(boolean z) {
        HashMap hashMap = new HashMap(9);
        d(hashMap, z, C7363sb1.O);
        d(hashMap, z, C7363sb1.P);
        d(hashMap, z, C7363sb1.Q);
        d(hashMap, z, C7363sb1.R);
        d(hashMap, z, C7363sb1.S);
        d(hashMap, z, C7363sb1.T);
        d(hashMap, z, C7363sb1.U);
        d(hashMap, z, C7363sb1.V);
        d(hashMap, z, C7363sb1.W);
        return hashMap;
    }

    public static final void d(HashMap hashMap, boolean z, C2657Zo c2657Zo) {
        hashMap.put(c2657Zo, new C6176nr(c2657Zo, z));
    }

    public static final I61 e(P8 p8, boolean z) {
        I61 i61 = (I61) (z ? a : b).get(p8);
        return i61 == null ? new C6176nr(p8, z) : i61;
    }
}
