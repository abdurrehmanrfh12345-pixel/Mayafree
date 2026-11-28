package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class W81 {
    public static final float a;
    public static final float b;
    public static final float c = 12;
    public static final float d = 8;
    public static final float e = 112;
    public static final float f = 280;

    static {
        float f2 = 48;
        a = f2;
        b = f2;
    }

    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, C1783Rd1 c1783Rd1, InterfaceC1367Nd1 interfaceC1367Nd1, C3816eQ1 c3816eQ1, InterfaceC5352kY1 interfaceC5352kY1, long j, float f2, float f3, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i) {
        int i2;
        boolean z;
        float f4;
        boolean z2;
        float f5;
        C3419cq1 c3419cq1;
        boolean z3;
        C0793Hp2 q;
        boolean z4;
        int i3;
        to.d0(-151448888);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? to.g(c1783Rd1) : to.i(c1783Rd1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC1367Nd1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c3816eQ1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(interfaceC5352kY1) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= to.f(j) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= to.d(f2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= to.d(f3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= to.g(c0794Hq) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= to.i(c5802mM) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && to.F()) {
            to.V();
        } else {
            int i4 = ((i2 >> 3) & 14) | 48;
            int i5 = AbstractC2036To2.a;
            boolean z5 = (((i4 & 14) ^ 6) > 4 && to.g(c1783Rd1)) || (i4 & 6) == 4;
            Object Q = to.Q();
            Object obj = OO.a;
            if (z5 || Q == obj) {
                Q = new C1620Po2(c1783Rd1, null, "DropDownMenu");
                to.l0(Q);
            }
            C1620Po2 c1620Po2 = (C1620Po2) Q;
            to.b0(1030875195);
            c1620Po2.a(c1783Rd1.c.getValue(), to, 0);
            to.r(false);
            boolean g = to.g(c1620Po2);
            Object Q2 = to.Q();
            if (g || Q2 == obj) {
                Q2 = new C1932So2(c1620Po2, 0);
                to.l0(Q2);
            }
            AbstractC6793qJ2.b(c1620Po2, (InterfaceC0543Ff0) Q2, to);
            C0897Ip2 c0897Ip2 = AbstractC7936ut2.a;
            boolean booleanValue = ((Boolean) c1620Po2.c()).booleanValue();
            to.b0(2139028452);
            if (booleanValue) {
                f4 = 1.0f;
                z = false;
            } else {
                z = false;
                f4 = 0.8f;
            }
            to.r(z);
            Float valueOf = Float.valueOf(f4);
            C3419cq1 c3419cq12 = c1620Po2.d;
            boolean booleanValue2 = ((Boolean) c3419cq12.getValue()).booleanValue();
            to.b0(2139028452);
            if (booleanValue2) {
                f5 = 1.0f;
                z2 = false;
            } else {
                z2 = false;
                f5 = 0.8f;
            }
            to.r(z2);
            Float valueOf2 = Float.valueOf(f5);
            InterfaceC1205Lo2 f6 = c1620Po2.f();
            to.b0(1033023423);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (f6.b(bool, bool2)) {
                c3419cq1 = c3419cq12;
                q = AbstractC4833iT2.q(120, 0, AbstractC5473l20.b, 2);
                z4 = false;
                z3 = true;
            } else {
                c3419cq1 = c3419cq12;
                z3 = true;
                q = AbstractC4833iT2.q(1, 74, null, 4);
                z4 = false;
            }
            to.r(z4);
            boolean z6 = z3;
            C3419cq1 c3419cq13 = c3419cq1;
            C1412No2 b2 = AbstractC2036To2.b(c1620Po2, valueOf, valueOf2, q, c0897Ip2, to, 0);
            boolean booleanValue3 = ((Boolean) c1620Po2.c()).booleanValue();
            to.b0(-249413128);
            float f7 = booleanValue3 ? 1.0f : 0.0f;
            to.r(false);
            Float valueOf3 = Float.valueOf(f7);
            boolean booleanValue4 = ((Boolean) c3419cq13.getValue()).booleanValue();
            to.b0(-249413128);
            float f8 = booleanValue4 ? 1.0f : 0.0f;
            to.r(false);
            Float valueOf4 = Float.valueOf(f8);
            InterfaceC1205Lo2 f9 = c1620Po2.f();
            to.b0(-1355418157);
            C0793Hp2 q2 = f9.b(bool, bool2) ? AbstractC4833iT2.q(30, 0, null, 6) : AbstractC4833iT2.q(75, 0, null, 6);
            to.r(false);
            boolean z7 = false;
            C1412No2 b3 = AbstractC2036To2.b(c1620Po2, valueOf3, valueOf4, q2, c0897Ip2, to, 0);
            boolean booleanValue5 = ((Boolean) to.l(AbstractC0823Hx0.a)).booleanValue();
            C9113zb1 c9113zb1 = C9113zb1.b;
            boolean h = (((i2 & 112) == 32 || ((i2 & 64) != 0 && to.i(c1783Rd1))) ? z6 : false) | to.h(booleanValue5) | to.g(b2) | to.g(b3);
            if ((i2 & 896) == 256) {
                z7 = z6;
            }
            boolean z8 = z7 | h;
            Object Q3 = to.Q();
            if (z8 || Q3 == obj) {
                i3 = i2;
                Object yq = new YQ(booleanValue5, c1783Rd1, interfaceC1367Nd1, b2, b3);
                to.l0(yq);
                Q3 = yq;
            } else {
                i3 = i2;
            }
            int i6 = i3 >> 9;
            int i7 = i3 >> 6;
            AbstractC3118bd2.a(a.a(c9113zb1, (InterfaceC0543Ff0) Q3), interfaceC5352kY1, j, 0L, f2, f3, c0794Hq, AbstractC1416Np2.o(1573559053, to, new L7(interfaceC0216Cb1, c3816eQ1, c5802mM, 11)), to, (i6 & 896) | (i6 & 112) | 12582912 | (57344 & i7) | (458752 & i7) | (i7 & 3670016), 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new V81(interfaceC0216Cb1, c1783Rd1, interfaceC1367Nd1, c3816eQ1, interfaceC5352kY1, j, f2, f3, c0794Hq, c5802mM, i);
        }
    }

    public static final void b(C5802mM c5802mM, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, boolean z, R81 r81, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        to.d0(-1564716777);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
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
            i2 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0959Jf02) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.g(r81) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= to.g(interfaceC8669xp1) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= to.g(c7121rd1) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(d.o(d.d(androidx.compose.foundation.a.d(interfaceC0216Cb1, c7121rd1, AbstractC9049zL1.b(true, 0.0f, 0L, to, 6, 6), z, null, null, interfaceC0439Ef0, 24), 1.0f), e, b, f, 8), interfaceC8669xp1);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, l);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.a(((C4172fq2) to.l(AbstractC4423gq2.a)).m, AbstractC1416Np2.o(1065051884, to, new C2665Zq(interfaceC0959Jf0, r81, z, interfaceC0959Jf02, c5802mM, 3)), to, 48);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8652xl0(c5802mM, interfaceC0439Ef0, interfaceC0216Cb1, interfaceC0959Jf0, interfaceC0959Jf02, z, r81, interfaceC8669xp1, c7121rd1, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long c(C0099Ay0 c0099Ay0, C0099Ay0 c0099Ay02) {
        float min;
        int i = c0099Ay02.a;
        float f2 = 1.0f;
        if (i < c0099Ay0.c) {
            int i2 = c0099Ay02.c;
            if (i2 <= c0099Ay0.a) {
                min = 1.0f;
            } else if (i2 - i != 0) {
                min = (((Math.min(c0099Ay0.c, i2) + Math.max(r4, i)) / 2) - i) / (i2 - c0099Ay02.a);
            }
            if (c0099Ay02.b < c0099Ay0.d) {
                if (c0099Ay02.d > c0099Ay0.b) {
                    if (c0099Ay02.b() != 0) {
                        f2 = (((Math.min(r4, r5) + Math.max(r6, r1)) / 2) - r1) / c0099Ay02.b();
                    }
                }
                return PP2.a(min, f2);
            }
            f2 = 0.0f;
            return PP2.a(min, f2);
        }
        min = 0.0f;
        if (c0099Ay02.b < c0099Ay0.d) {
        }
        f2 = 0.0f;
        return PP2.a(min, f2);
    }
}
