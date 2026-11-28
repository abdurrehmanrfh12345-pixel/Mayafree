package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class U03 {
    public static C1854Rv0 a;

    public static final void a(C8575xS c8575xS, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(645832757);
        if ((i & 6) == 0) {
            i2 = (to.g(c8575xS) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            AbstractC8325wS abstractC8325wS = (AbstractC8325wS) c8575xS.a.getValue();
            if (!(abstractC8325wS instanceof C8075vS)) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C5576lS(c8575xS, interfaceC0439Ef0, c9113zb1, interfaceC0543Ff0, i, 0);
                    return;
                }
                return;
            }
            boolean g = to.g(abstractC8325wS);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C6826qS(MX2.c(((C8075vS) abstractC8325wS).a));
                to.l0(Q);
            }
            AbstractC8825yS.d((C6826qS) Q, interfaceC0439Ef0, c9113zb1, interfaceC0543Ff0, to, i3 & 8176);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C5576lS(c8575xS, interfaceC0439Ef0, interfaceC0216Cb12, interfaceC0543Ff0, i, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C8575xS c8575xS, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        boolean z2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z3;
        to.d0(-84584070);
        if ((i & 6) == 0) {
            i3 = (to.g(c8575xS) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3 | 3072;
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 = i3 | 27648;
        } else if ((i & 24576) == 0) {
            z2 = z;
            i4 |= to.h(z2) ? 16384 : 8192;
            if ((196608 & i) == 0) {
                i4 |= to.i(c5802mM) ? 131072 : 65536;
            }
            if ((74899 & i4) == 74898 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                boolean z4 = i5 == 0 ? true : z2;
                InterfaceC0216Cb1 a2 = !z4 ? AbstractC8372wd2.a(c9113zb1, C0767Hj0.S, new C6326oS(c8575xS, null)) : c9113zb1;
                I61 e = AbstractC5426kr.e(C7363sb1.O, true);
                int i6 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, a2);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, e);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                c5802mM.j(to, Integer.valueOf((i4 >> 15) & 14));
                a(c8575xS, interfaceC0439Ef0, null, interfaceC0543Ff0, to, (i4 & 126) | ((i4 << 3) & 7168));
                to.r(true);
                interfaceC0216Cb12 = c9113zb1;
                z3 = z4;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z3 = z2;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C4368gd(c8575xS, interfaceC0439Ef0, interfaceC0543Ff0, interfaceC0216Cb12, z3, c5802mM, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((196608 & i) == 0) {
        }
        if ((74899 & i4) == 74898) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i5 == 0) {
        }
        if (!z4) {
        }
        I61 e2 = AbstractC5426kr.e(C7363sb1.O, true);
        int i62 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, a2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }
}
