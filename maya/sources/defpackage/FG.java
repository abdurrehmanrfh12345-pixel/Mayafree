package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.List;

/* loaded from: classes.dex */
public abstract class FG {
    public static final long a = AbstractC5216k03.d(4294956367L);
    public static final long b = AbstractC5216k03.d(4282199552L);

    public static final void a(int i, TO to, String str, boolean z) {
        int i2;
        to.d0(1929696213);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            EnumC6528pG enumC6528pG = z ? EnumC6528pG.X : EnumC6528pG.Y;
            InterfaceC0216Cb1 n = a.n(JZ2.g(C9113zb1.b, enumC6528pG, 999), 10, 3);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, enumC6528pG.a().d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C7562tO2.M(11.5f, C3370ce0.W, 0.3f), to, i2 & 14, 3072, 57338);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8027vG(i, 0, str, z);
        }
    }

    public static final void b(int i, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, C1854Rv0 c1854Rv0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, boolean z) {
        int i2;
        to.d0(-658691570);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(c1854Rv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 46811) == 9362 && to.F()) {
            to.V();
        } else {
            float f = 28;
            InterfaceC0216Cb1 g = JZ2.g(d.f(interfaceC0216Cb1, 118), z ? EnumC6528pG.R : EnumC6528pG.Q, f);
            to.b0(1606621360);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            float f2 = 16;
            float f3 = 14;
            InterfaceC0216Cb1 p = a.p(androidx.compose.foundation.a.d(g, (C7121rd1) Q, null, false, null, new JL1(3), interfaceC0439Ef0, 12), f2, f3, f3, f2);
            C2317Wh c2317Wh = AbstractC3385ci.g;
            C7547tL a2 = AbstractC7047rL.a(c2317Wh, C7363sb1.a0, to, 6);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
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
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
            C8803yM1 b2 = AbstractC8553xM1.b(c2317Wh, C7363sb1.X, to, 54);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, d);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            c(c1854Rv0, 42, 15, z, false, 21, to, ((i3 >> 3) & 14) | 197040 | ((i3 << 3) & 7168), 16);
            h(z, f, null, to, ((i3 >> 6) & 14) | 48, 4);
            to.r(true);
            C6655pl2 M = C7562tO2.M(17.0f, C3370ce0.W, 0.0f);
            long j = C7562tO2.M(17.0f, C3370ce0.W, 0.0f).a.b;
            UO2.b(j);
            AbstractC2020Tk2.b(str, null, z ? EnumC6528pG.R.a().d : AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, C6655pl2.a(M, 0L, 0L, null, null, null, null, 0L, null, 0, UO2.g(C7404sl2.c(j) * 1.15f, 1095216660480L & j), null, null, 16646143), to, i3 & 14, 3072, 57338);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8277wG(str, c1854Rv0, z, interfaceC0216Cb1, interfaceC0439Ef0, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C1854Rv0 c1854Rv0, float f, float f2, boolean z, boolean z2, float f3, TO to, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        to.d0(381584702);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            z3 = z;
            i3 |= to.h(z3) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                z4 = z2;
                i3 |= to.h(z4) ? 16384 : 8192;
                if ((458752 & i) == 0) {
                    i3 |= to.d(f3) ? 131072 : 65536;
                }
                if ((374491 & i3) == 74898 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        if (i5 != 0) {
                            z3 = false;
                        }
                        if (i4 != 0) {
                            z4 = false;
                        }
                    } else {
                        to.V();
                    }
                    boolean z7 = z3;
                    boolean z8 = z4;
                    to.s();
                    EnumC6528pG enumC6528pG = z7 ? EnumC6528pG.U : EnumC6528pG.T;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC0216Cb1 g = JZ2.g(l(d.l(c9113zb1, f), z8), enumC6528pG, f2);
                    I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                    int i6 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, g);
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
                    YQ2.c(to, JO.f, e);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                        AbstractC4244g8.n(i6, to, i6, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.b0(938117062);
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, f3), enumC6528pG.a().d, to, (i3 & 14) | 48, 0);
                    to.r(false);
                    to.r(true);
                    z5 = z8;
                    z6 = z7;
                } else {
                    to.V();
                    z6 = z3;
                    z5 = z4;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8527xG(c1854Rv0, f, f2, z6, z5, f3, i, i2);
                    return;
                }
                return;
            }
            z4 = z2;
            if ((458752 & i) == 0) {
            }
            if ((374491 & i3) == 74898) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            boolean z72 = z3;
            boolean z82 = z4;
            to.s();
            if (z72) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 g2 = JZ2.g(l(d.l(c9113zb12, f), z82), enumC6528pG, f2);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i62 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, g2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        z3 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z4 = z2;
        if ((458752 & i) == 0) {
        }
        if ((374491 & i3) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        boolean z722 = z3;
        boolean z822 = z4;
        to.s();
        if (z722) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        InterfaceC0216Cb1 g22 = JZ2.g(l(d.l(c9113zb122, f), z822), enumC6528pG, f2);
        I61 e22 = AbstractC5426kr.e(C7363sb1.S, false);
        int i622 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, g22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    public static final void d(C1854Rv0 c1854Rv0, String str, float f, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        float f2;
        to.d0(2046261410);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            f2 = f;
        } else {
            float f3 = 46;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 g = JZ2.g(d.l(c9113zb1, f3), EnumC6528pG.Q, f3);
            to.b0(1980502945);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 d = androidx.compose.foundation.a.d(g, (C7121rd1) Q, null, false, str, new JL1(0), interfaceC0439Ef0, 4);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC0699Gs0.a(c1854Rv0, str, d.l(c9113zb1, 0.48f * f3), AbstractC2772aG.d(), to, i3 & 126, 0);
            to.r(true);
            f2 = f3;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8777yG(c1854Rv0, str, f2, interfaceC0439Ef0, i);
        }
    }

    public static final void e(int i, TO to, boolean z) {
        int i2;
        to.d0(-404825074);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 l = d.l(C9113zb1.b, 11);
            to.b0(-1422954037);
            boolean z2 = (i2 & 14) == 4;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C9027zG(z, 0);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5426kr.a(androidx.compose.ui.draw.a.a(l, (InterfaceC0543Ff0) Q), to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B3(i, 1, z);
        }
    }

    public static final void f(int i, TO to, String str, boolean z) {
        int i2;
        boolean z2;
        to.d0(-1144186815);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            z2 = z;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 9;
            InterfaceC0216Cb1 p = a.p(JZ2.g(c9113zb1, EnumC6528pG.Q, 999), 12, f, 16, f);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            e((i3 >> 3) & 14, to, true);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            AbstractC2020Tk2.b(str, null, AbstractC2772aG.d(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7562tO2.M(13.0f, C3370ce0.V, 0.0f), to, i3 & 14, 0, 65530);
            z2 = true;
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8027vG(i, 1, str, z2);
        }
    }

    public static final void g(float f, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        to.d0(-1073738457);
        if ((i & 14) == 0) {
            i3 = (to.d(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            if (i4 != 0) {
                interfaceC0216Cb1 = C9113zb1.b;
            }
            FX2.a(a.m(JZ2.g(d.f(d.d(interfaceC0216Cb1, 1.0f), 18), EnumC6528pG.a0, 999), 4), null, false, AbstractC1416Np2.o(-1322108419, to, new AG(f, 0)), to, 3072);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new BG(f, interfaceC0216Cb1, i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(boolean z, float f, ZK zk, TO to, int i, int i2) {
        int i3;
        float f2;
        int i4;
        ZK zk2;
        float f3;
        ZK zk3;
        C5276kF1 v;
        to.d0(-421074601);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            f2 = f;
            i3 |= to.d(f2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                zk2 = zk;
                i3 |= to.g(zk2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i3 & 731) == 146 || !to.F()) {
                    float f4 = i5 != 0 ? 30 : f2;
                    ZK zk4 = i4 != 0 ? null : zk2;
                    C2657Zo c2657Zo = C7363sb1.S;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    InterfaceC1693Qh interfaceC1693Qh = to.a;
                    if (z) {
                        to.b0(672819529);
                        InterfaceC0216Cb1 l = d.l(c9113zb1, f4);
                        EnumC6528pG enumC6528pG = EnumC6528pG.V;
                        InterfaceC0216Cb1 g = JZ2.g(l, enumC6528pG, f4);
                        I61 e = AbstractC5426kr.e(c2657Zo, false);
                        int i6 = to.P;
                        InterfaceC3431ct1 n = to.n();
                        InterfaceC0216Cb1 h = CP0.h(to, g);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo0 = JO.b;
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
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
                        AbstractC0699Gs0.a(M03.q(), null, d.l(c9113zb1, 0.55f * f4), enumC6528pG.a().d, to, 48, 0);
                        to.r(true);
                        to.r(false);
                    } else {
                        to.b0(673069792);
                        InterfaceC0216Cb1 g2 = JZ2.g(d.l(c9113zb1, f4), EnumC6528pG.S, f4);
                        I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                        int i7 = to.P;
                        InterfaceC3431ct1 n2 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, g2);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo02 = JO.b;
                        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                            AbstractC7216s03.c();
                            throw null;
                        }
                        to.f0();
                        if (to.O) {
                            to.m(c0995Jo02);
                        } else {
                            to.o0();
                        }
                        YQ2.c(to, JO.f, e2);
                        YQ2.c(to, JO.e, n2);
                        C6060nO c6060nO2 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                            AbstractC4244g8.n(i7, to, i7, c6060nO2);
                        }
                        YQ2.c(to, JO.d, h2);
                        to.b0(1354499169);
                        if (zk4 != null) {
                            AbstractC0699Gs0.a(TZ2.b(), null, d.l(c9113zb1, 0.5f * f4), zk4.a, to, ((i3 << 3) & 7168) | 48, 0);
                        }
                        AbstractC8232w42.k(to, false, true, false);
                    }
                    f3 = f4;
                    zk3 = zk4;
                } else {
                    to.V();
                    f3 = f2;
                    zk3 = zk2;
                }
                v = to.v();
                if (v != null) {
                    v.d = new CG(z, f3, zk3, i, i2);
                    return;
                }
                return;
            }
            zk2 = zk;
            if ((i3 & 731) == 146) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            C2657Zo c2657Zo2 = C7363sb1.S;
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            if (z) {
            }
            f3 = f4;
            zk3 = zk4;
            v = to.v();
            if (v != null) {
            }
        }
        f2 = f;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        zk2 = zk;
        if ((i3 & 731) == 146) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        C2657Zo c2657Zo22 = C7363sb1.S;
        C9113zb1 c9113zb122 = C9113zb1.b;
        InterfaceC1693Qh interfaceC1693Qh22 = to.a;
        if (z) {
        }
        f3 = f4;
        zk3 = zk4;
        v = to.v();
        if (v != null) {
        }
    }

    public static final void i(List list, Enum r46, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        TO to2 = to;
        to2.d0(1744416510);
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = 1.0f;
        InterfaceC0216Cb1 m = a.m(JZ2.g(d.d(c9113zb1, 1.0f), EnumC6528pG.S, 18), 5);
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.X, to2, 6);
        int i2 = to2.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to2, m);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z = to2.a instanceof InterfaceC1693Qh;
        if (!z) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to2.O) {
            to2.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to2, JO.f, b2);
        YQ2.c(to2, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to2, i2, c6060nO);
        }
        YQ2.c(to2, JO.d, h);
        to2.b0(802060879);
        for (Object obj : list) {
            boolean b3 = TX2.b(obj, r46);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            InterfaceC0216Cb1 k = d.f(new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true), 42).k(b3 ? JZ2.g(c9113zb1, EnumC6528pG.W, 14) : c9113zb1);
            to2.b0(-1474485219);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to2.r(false);
            InterfaceC0216Cb1 d = androidx.compose.foundation.a.d(k, (C7121rd1) Q, null, false, null, null, new D1(19, interfaceC0543Ff02, obj), 28);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to2.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, e);
            YQ2.c(to2, JO.e, n2);
            C6060nO c6060nO2 = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to2, i3, c6060nO2);
            }
            YQ2.c(to2, JO.d, h2);
            String str = (String) interfaceC0543Ff0.l(obj);
            C3370ce0 c3370ce0 = C3370ce0.V;
            C6655pl2 M = C7562tO2.M(15.0f, c3370ce0, 0.0f);
            if (b3) {
                c3370ce0 = C3370ce0.W;
            }
            AbstractC2020Tk2.b(str, null, b3 ? EnumC6528pG.W.a().d : AbstractC2772aG.e(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(M, 0L, C7562tO2.M(14.0f, C3370ce0.V, 0.0f).a.b, c3370ce0, null, null, null, 0L, null, 0, 0L, null, null, 16777209), to, 0, 0, 65530);
            to.r(true);
            to2 = to;
            z = z;
            f = f;
            c9113zb1 = c9113zb1;
        }
        C9113zb1 c9113zb12 = c9113zb1;
        C5276kF1 f2 = AbstractC4244g8.f(to2, false, true);
        if (f2 != null) {
            f2.d = new C0946Jc(list, r46, interfaceC0543Ff0, interfaceC0543Ff02, c9113zb12, i);
        }
    }

    public static final void j(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z2, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb1;
        to.d0(-1613487712);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            J92 b2 = AbstractC1881Sc.b(z ? 1.0f : 0.0f, null, "claySwitch", to, 3072, 22);
            to.b0(614739635);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6454oy.b(to);
            }
            C7121rd1 c7121rd1 = (C7121rd1) Q;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 g = JZ2.g(l(d.m(c9113zb1, 62, 34), !z2), z ? EnumC6528pG.R : EnumC6528pG.S, 999);
            to.b0(614747329);
            if (interfaceC0543Ff0 == null || !z2) {
                interfaceC0216Cb1 = c9113zb1;
            } else {
                JL1 jl1 = new JL1(2);
                to.b0(614752585);
                boolean z3 = ((i3 & 112) == 32) | ((i3 & 14) == 4);
                Object Q2 = to.Q();
                if (z3 || Q2 == c0767Hj0) {
                    Q2 = new C3512dD(interfaceC0543Ff0, z, 1);
                    to.l0(Q2);
                }
                to.r(false);
                interfaceC0216Cb1 = androidx.compose.foundation.a.d(c9113zb1, c7121rd1, null, false, null, jl1, (InterfaceC0439Ef0) Q2, 12);
            }
            to.r(false);
            InterfaceC0216Cb1 m = a.m(g.k(interfaceC0216Cb1), 4);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            float f = 26;
            AbstractC5426kr.a(JZ2.g(d.l(a.k(c9113zb1, ((Number) b2.getValue()).floatValue() * 28, 0.0f, 2), f), z ? EnumC6528pG.V : EnumC6528pG.T, f), to, 0);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new DG(z, interfaceC0543Ff0, z2, i, 0);
        }
    }

    public static final void k(int i, TO to, String str) {
        int i2;
        to.d0(993041991);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.b(C9113zb1.b, a, AbstractC6304oM1.b(999)), 7, 1);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, C7562tO2.M(11.5f, C3370ce0.W, 0.3f), to, (i2 & 14) | 384, 3072, 57338);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 4);
        }
    }

    public static final InterfaceC0216Cb1 l(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z) {
        return !z ? interfaceC0216Cb1 : androidx.compose.ui.graphics.a.a(interfaceC0216Cb1, EG.P);
    }
}
