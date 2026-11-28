package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* renamed from: cf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3376cf2 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final long f;

    static {
        float f2 = AbstractC7263sC1.a;
        a = AbstractC7263sC1.b;
        b = 72;
        c = 16;
        d = 14;
        e = 6;
        f = UO2.e(20);
    }

    public static final void a(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, long j, long j2, C7121rd1 c7121rd1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-202735880);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.f(j2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.g(c7121rd1) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= to.i(c5802mM) ? 8388608 : 4194304;
        }
        int i3 = i2;
        if ((i3 & 4793491) == 4793490 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            int i4 = i3 >> 12;
            c(j, j2, z, AbstractC1416Np2.o(-551896140, to, new C2516Ye2(interfaceC0216Cb1, z, c7121rd1, AbstractC9049zL1.b(true, 0.0f, j, to, ((i3 >> 6) & 896) | 6, 2), z2, interfaceC0439Ef0, c5802mM)), to, (i4 & 112) | (i4 & 14) | 3072 | ((i3 << 6) & 896));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2620Ze2(z, interfaceC0439Ef0, interfaceC0216Cb1, z2, j, j2, c7121rd1, c5802mM, i);
        }
    }

    public static final void b(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, long j, long j2, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z3;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        C7121rd1 c7121rd12;
        long j3;
        long j4;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        long j5;
        long j6;
        C7121rd1 c7121rd13;
        to.d0(-350627181);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i4 = i2 | 3456;
        if ((i & 24576) == 0) {
            i4 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        if ((i & 12582912) == 0) {
            i5 |= 4194304;
        }
        int i6 = i5 | 100663296;
        if ((38347923 & i6) == 38347922 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            z3 = z2;
            interfaceC0959Jf04 = interfaceC0959Jf02;
            j5 = j;
            j6 = j2;
            c7121rd13 = c7121rd1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i6 & (-33030145);
                interfaceC0216Cb12 = C9113zb1.b;
                z3 = true;
                interfaceC0959Jf03 = null;
                c7121rd12 = null;
                j3 = ((ZK) to.l(AbstractC6072nR.a)).a;
                j4 = j3;
            } else {
                to.V();
                i3 = i6 & (-33030145);
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z3 = z2;
                interfaceC0959Jf03 = interfaceC0959Jf02;
                j3 = j;
                j4 = j2;
                c7121rd12 = c7121rd1;
            }
            to.s();
            to.b0(79583089);
            C5802mM o = interfaceC0959Jf0 != null ? AbstractC1416Np2.o(708874428, to, new A8(interfaceC0959Jf0, 13)) : null;
            to.r(false);
            a(z, interfaceC0439Ef0, interfaceC0216Cb12, z3, j3, j4, c7121rd12, AbstractC1416Np2.o(1540996038, to, new C3726e4(27, o, interfaceC0959Jf03)), to, 12582912 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | ((i3 >> 6) & 3670016));
            interfaceC0959Jf04 = interfaceC0959Jf03;
            j5 = j3;
            j6 = j4;
            c7121rd13 = c7121rd12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2412Xe2(z, interfaceC0439Ef0, interfaceC0216Cb12, z3, interfaceC0959Jf0, interfaceC0959Jf04, j5, j6, c7121rd13, i);
        }
    }

    public static final void c(long j, long j2, boolean z, C5802mM c5802mM, TO to, int i) {
        int i2;
        long j3;
        boolean z2;
        boolean z3;
        C0793Hp2 q;
        int i3 = 16;
        to.d0(735731848);
        if ((i & 6) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.f(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            int i4 = i2 >> 6;
            C1620Po2 c2 = AbstractC2036To2.c(Boolean.valueOf(z), null, to, i4 & 14, 2);
            C3419cq1 c3419cq1 = c2.d;
            boolean booleanValue = ((Boolean) c3419cq1.getValue()).booleanValue();
            to.b0(-1997025499);
            long j4 = booleanValue ? j : j2;
            to.r(false);
            AbstractC5047jL f2 = ZK.f(j4);
            boolean g = to.g(f2);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                EG eg = EG.i0;
                I i5 = new I(f2, i3);
                C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
                C0897Ip2 c0897Ip22 = new C0897Ip2(eg, i5);
                to.l0(c0897Ip22);
                Q = c0897Ip22;
            }
            C0897Ip2 c0897Ip23 = (C0897Ip2) Q;
            boolean booleanValue2 = ((Boolean) c2.c()).booleanValue();
            to.b0(-1997025499);
            if (booleanValue2) {
                z2 = false;
                j3 = j;
            } else {
                j3 = j2;
                z2 = false;
            }
            to.r(z2);
            ZK zk = new ZK(j3);
            boolean booleanValue3 = ((Boolean) c3419cq1.getValue()).booleanValue();
            to.b0(-1997025499);
            long j5 = booleanValue3 ? j : j2;
            to.r(false);
            ZK zk2 = new ZK(j5);
            InterfaceC1205Lo2 f3 = c2.f();
            to.b0(-899623535);
            if (f3.b(Boolean.FALSE, Boolean.TRUE)) {
                q = new C0793Hp2(150, 100, AbstractC5473l20.d);
                z3 = false;
            } else {
                z3 = false;
                q = AbstractC4833iT2.q(100, 0, AbstractC5473l20.d, 2);
            }
            to.r(z3);
            AbstractC8466x03.a(AbstractC4244g8.e(((ZK) AbstractC2036To2.b(c2, zk, zk2, q, c0897Ip23, to, 0).U.getValue()).a, AbstractC6072nR.a), c5802mM, to, (i4 & 112) | 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3126bf2(j, j2, z, c5802mM, i);
        }
    }

    public static final void d(C5802mM c5802mM, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        to.d0(514131524);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            int i4 = i2 & 14;
            boolean z3 = (i4 == 4) | ((i2 & 112) == 32);
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = new C1877Sb(1, c5802mM, interfaceC0959Jf0);
                to.l0(Q);
            }
            I61 i61 = (I61) Q;
            C9113zb1 c9113zb1 = C9113zb1.b;
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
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
            YQ2.c(to, c6060nO, i61);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            to.b0(871566271);
            C2657Zo c2657Zo = C7363sb1.O;
            if (c5802mM != null) {
                i3 = i2;
                InterfaceC0216Cb1 o = a.o(androidx.compose.ui.layout.a.c(c9113zb1, "text"), c, 0.0f, 2);
                I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                int i6 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, o);
                if (!z4) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                z = z4;
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e2);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC3830eU.m(i4, c5802mM, to, true);
            } else {
                i3 = i2;
                z = z4;
            }
            to.r(false);
            to.b0(871570579);
            if (interfaceC0959Jf0 != null) {
                InterfaceC0216Cb1 c2 = androidx.compose.ui.layout.a.c(c9113zb1, "icon");
                I61 e3 = AbstractC5426kr.e(c2657Zo, false);
                int i7 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c2);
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
                YQ2.c(to, c6060nO, e3);
                YQ2.c(to, c6060nO2, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h3);
                interfaceC0959Jf0.j(to, Integer.valueOf((i3 >> 3) & 14));
                z2 = true;
                to.r(true);
            } else {
                z2 = true;
            }
            to.r(false);
            to.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c5802mM, interfaceC0959Jf0, i, 11);
        }
    }
}
