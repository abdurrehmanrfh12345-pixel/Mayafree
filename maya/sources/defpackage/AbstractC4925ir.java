package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* renamed from: ir, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4925ir {
    public static final C6013nC0 a = new C6013nC0(0, Boolean.FALSE, 7, 0, 120);

    public static final void a(boolean z, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C4021fF c4021fF, TO to, int i) {
        int i2;
        to.d0(-1434901422);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c4021fF) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            to.b0(-956792638);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-956790974, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g("", c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-956789413, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            to.r(false);
            boolean z2 = DX2.a((String) interfaceC1367Nd1.getValue()) != null;
            C1589Ph.a.a();
            long j = C1589Ph.c().h;
            to.b0(-956783203);
            boolean z3 = ((i2 & 14) == 4) | ((i2 & 896) == 256);
            Object Q2 = to.Q();
            if (z3 || Q2 == c0767Hj0) {
                Q2 = new C2145Uq(0, interfaceC0439Ef0, z);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q2, AbstractC1416Np2.o(-153980662, to, new C2249Vq(c4021fF, z, z2, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13)), null, AbstractC1416Np2.o(134838728, to, new C2353Wq(0, interfaceC0439Ef0, z)), null, EM.f, AbstractC1416Np2.o(568067813, to, new C2249Vq(z, z2, str, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13)), null, j, 0L, 0L, 0L, 0.0f, null, to, 1772592, 0, 16020);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(z, str, interfaceC0439Ef0, c4021fF, i, 1);
        }
    }

    public static final void b(String str, String str2, boolean z, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(1142472006);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(str3) ? 2048 : 1024;
        }
        if ((i & 57344) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 131072 : 65536;
        }
        if ((374491 & i2) == 74898 && to.F()) {
            to.V();
        } else {
            to.b0(-1229547691);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-1229540960, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
            to.r(false);
            C1589Ph.a.a();
            long j = C1589Ph.c().h;
            to.b0(-1229536752);
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 57344) == 16384);
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new C2145Uq(1, interfaceC0439Ef0, z);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q2, AbstractC1416Np2.o(-206746626, to, new C2561Yq(interfaceC0543Ff0, z, interfaceC1367Nd1, interfaceC1367Nd12)), null, AbstractC1416Np2.o(-1129914052, to, new C2353Wq(1, interfaceC0439Ef0, z)), null, AbstractC1416Np2.o(-2053081478, to, new C4909in(str, 1)), AbstractC1416Np2.o(-367181543, to, new C2665Zq(str2, z, str3, interfaceC1367Nd1, interfaceC1367Nd12)), null, j, 0L, 0L, 0L, 0.0f, null, to, 1772592, 0, 16020);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(str, str2, z, str3, interfaceC0439Ef0, interfaceC0543Ff0, i, 0);
        }
    }

    public static final void c(C8970z12 c8970z12, boolean z, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C4021fF c4021fF, TO to, int i) {
        int i2;
        to.d0(-546194823);
        to.b0(-975043126);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-975041622, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g("", c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-975040054, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-975038493, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
        to.r(false);
        String str2 = (String) interfaceC1367Nd12.getValue();
        boolean z2 = true;
        if (str2.length() < 4) {
            i2 = 1;
        } else if (str2.length() > 32) {
            i2 = 2;
        } else {
            int i3 = 0;
            while (true) {
                if (i3 < str2.length()) {
                    char charAt = str2.charAt(i3);
                    if (charAt < ' ' || charAt > '~') {
                        break;
                    } else {
                        i3++;
                    }
                } else if (AbstractC1564Pa2.E(str2) != ' ' && AbstractC1564Pa2.N(str2) != ' ') {
                    i2 = str2.equals("admin") ? 4 : 0;
                }
            }
            i2 = 3;
        }
        boolean z3 = ((String) interfaceC1367Nd13.getValue()).length() > 0 && !TX2.b((String) interfaceC1367Nd13.getValue(), (String) interfaceC1367Nd12.getValue());
        C1589Ph.a.a();
        long j = C1589Ph.c().h;
        to.b0(-975030555);
        boolean z4 = (((i & 112) ^ 48) > 32 && to.h(z)) || (i & 48) == 32;
        if ((((i & 7168) ^ 3072) <= 2048 || !to.g(interfaceC0439Ef0)) && (i & 3072) != 2048) {
            z2 = false;
        }
        boolean z5 = z4 | z2;
        Object Q2 = to.Q();
        if (z5 || Q2 == c0767Hj0) {
            Q2 = new C2145Uq(2, interfaceC0439Ef0, z);
            to.l0(Q2);
        }
        to.r(false);
        boolean z6 = c8970z12.k;
        int i4 = i2;
        AbstractC7578tS2.a((InterfaceC0439Ef0) Q2, AbstractC1416Np2.o(577700545, to, new C3421cr(c4021fF, z6, z, i4, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd14, interfaceC1367Nd13)), null, AbstractC1416Np2.o(2024281411, to, new C2353Wq(2, interfaceC0439Ef0, z)), null, AbstractC1416Np2.o(-824105019, to, new C3671dr(z6, 0)), AbstractC1416Np2.o(-100814586, to, new C3922er(z6, c8970z12, z, i4, z3, str, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14)), null, j, 0L, 0L, 0L, 0.0f, null, to, 1772592, 0, 16020);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4173fr(c8970z12, z, str, interfaceC0439Ef0, c4021fF, i);
        }
    }

    public static final void d(C8970z12 c8970z12, InterfaceC0439Ef0 interfaceC0439Ef0, C6246o8 c6246o8, TO to, int i) {
        to.d0(1550669963);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        C1589Ph.a.a();
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(564294467, to, new L7(c8970z12, c6246o8, context, 3)), null, AbstractC1416Np2.o(1239454593, to, new C5476l3(interfaceC0439Ef0, 7)), null, AbstractC1416Np2.o(1914614719, to, new C4675hr(c8970z12, 0)), AbstractC1416Np2.o(104711134, to, new K8(2, c8970z12, context)), null, C1589Ph.c().h, 0L, 0L, 0L, 0.0f, null, to, ((i >> 3) & 14) | 1772592, 0, 16020);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c8970z12, interfaceC0439Ef0, (Object) c6246o8, i, 8);
        }
    }

    public static final void e(int i, TO to, String str) {
        int i2;
        to.d0(-2038854102);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i3 = to.P;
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC7517tD1.a(d.l(c9113zb1, 16), C1589Ph.c().k, 2, 0L, 0, to, 390, 24);
            AbstractC8216w03.a(to, d.p(c9113zb1, 10));
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, i2 & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 3);
        }
    }
}
