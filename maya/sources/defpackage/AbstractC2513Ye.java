package defpackage;

import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;
import java.util.WeakHashMap;

/* renamed from: Ye, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2513Ye {
    public static final float a;
    public static final float b;

    static {
        new XT(0.8f, 0.0f, 0.8f, 0.15f);
        float f = 4;
        a = f;
        b = 16 - f;
    }

    public static final void a(C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, float f, OD2 od2, C2907an2 c2907an2, TO to, int i) {
        int i2;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        float f2;
        OD2 gi0;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        OD2 od22;
        float f3;
        to.d0(1952988048);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= to.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= to.i(interfaceC1063Kf0) ? 2048 : 1024;
        }
        int i5 = i4 | 24576;
        if ((196608 & i) == 0) {
            i5 = 90112 | i4;
        }
        if ((1572864 & i) == 0) {
            i5 |= to.g(c2907an2) ? 1048576 : 524288;
        }
        int i6 = 12582912 | i5;
        if ((4793491 & i6) == 4793490 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            f3 = f;
            od22 = od2;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f4 = AbstractC3158bn2.a;
                WeakHashMap weakHashMap = C6273oE2.v;
                i3 = i6 & (-458753);
                interfaceC0216Cb12 = c9113zb1;
                f2 = f4;
                gi0 = new GI0(C0555Fi0.h(to).g, ZT2.e | 16);
            } else {
                to.V();
                i3 = i6 & (-458753);
                interfaceC0216Cb12 = interfaceC0216Cb1;
                f2 = f;
                gi0 = od2;
            }
            to.s();
            int i7 = ((i3 >> 3) & 14) | 3072 | ((i3 << 3) & 112);
            int i8 = i3 << 6;
            b(interfaceC0216Cb12, c5802mM, AbstractC4423gq2.a(AbstractC4160fn2.b, to), interfaceC0959Jf0, interfaceC1063Kf0, (LZ.a(f2, Float.NaN) || LZ.a(f2, Float.POSITIVE_INFINITY)) ? AbstractC3158bn2.a : f2, gi0, c2907an2, to, i7 | (57344 & i8) | (458752 & i8) | (234881024 & i8) | (i8 & 1879048192));
            interfaceC0216Cb13 = interfaceC0216Cb12;
            od22 = gi0;
            f3 = f2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1785Re(c5802mM, interfaceC0216Cb13, interfaceC0959Jf0, interfaceC1063Kf0, f3, od22, c2907an2, i);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC1063Kf0 interfaceC1063Kf0, float f, OD2 od2, C2907an2 c2907an2, TO to, int i) {
        int i2;
        to.d0(-342194911);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c6655pl2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.h(true) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.d(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= to.g(od2) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= to.g(c2907an2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= to.g(null) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) != 306783378 || !to.F()) {
            if (!Float.isNaN(f)) {
                if (!(f == Float.POSITIVE_INFINITY)) {
                    int i3 = i2 & 1879048192;
                    boolean d = (i3 == 536870912) | to.d(BU2.e(((PW) to.l(AbstractC3560dP.f)).B(f), 0.0f));
                    Object Q = to.Q();
                    C0767Hj0 c0767Hj0 = OO.a;
                    if (d || Q == c0767Hj0) {
                        Q = new C7690tu2(0, 9);
                        to.l0(Q);
                    }
                    AbstractC6793qJ2.i((InterfaceC0439Ef0) Q, to);
                    boolean z = i3 == 536870912;
                    Object Q2 = to.Q();
                    if (z || Q2 == c0767Hj0) {
                        Q2 = AbstractC6217o03.e(new C7690tu2(0, 10));
                        to.l0(Q2);
                    }
                    float floatValue = ((Number) ((J92) Q2).getValue()).floatValue();
                    c2907an2.getClass();
                    J92 a2 = AbstractC4605hZ1.a(AbstractC5216k03.h(AbstractC5473l20.c.c(floatValue), c2907an2.a, c2907an2.b), AbstractC4833iT2.o(0.0f, 400.0f, null, 5), null, to, 48, 12);
                    C5802mM o = AbstractC1416Np2.o(1370231018, to, new C2097Ue(interfaceC1063Kf0, 0));
                    to.b0(-1193605157);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    to.r(false);
                    AbstractC3118bd2.a(interfaceC0216Cb1.k(c9113zb1), null, ((ZK) a2.getValue()).a, 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1943739546, to, new C1889Se(od2, f, c2907an2, c5802mM, c6655pl2, interfaceC0959Jf0, o)), to, 12582912, 122);
                }
            }
            throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite".toString());
        }
        to.V();
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1993Te(interfaceC0216Cb1, c5802mM, c6655pl2, interfaceC0959Jf0, interfaceC1063Kf0, f, od2, c2907an2, i);
        }
    }

    public static final void c(InterfaceC0216Cb1 interfaceC0216Cb1, C1961Sw c1961Sw, long j, long j2, long j3, C5802mM c5802mM, C6655pl2 c6655pl2, C2317Wh c2317Wh, InterfaceC2421Xh interfaceC2421Xh, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM2, TO to, int i, int i2) {
        int i3;
        int i4;
        to.d0(-742442296);
        if ((i & 6) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? to.g(c1961Sw) : to.i(c1961Sw) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.f(j3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= to.g(c6655pl2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.d(1.0f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.g(c2317Wh) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.g(interfaceC2421Xh) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.e(0) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.h(false) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.i(interfaceC0959Jf0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.i(c5802mM2) ? 2048 : 1024;
        }
        int i5 = i4;
        if ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            boolean z = ((i3 & 112) == 32 || ((i3 & 64) != 0 && to.i(c1961Sw))) | ((1879048192 & i3) == 536870912) | ((234881024 & i3) == 67108864) | ((i5 & 14) == 4);
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new C2305We(c1961Sw, interfaceC2421Xh, c2317Wh);
                to.l0(Q);
            }
            I61 i61 = (I61) Q;
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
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
            YQ2.c(to, c6060nO, i61);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 c = a.c(c9113zb1, "navigationIcon");
            float f = a;
            InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(c, f, 0.0f, 0.0f, 0.0f, 14);
            C2657Zo c2657Zo = C7363sb1.O;
            int i7 = i3;
            I61 e = AbstractC5426kr.e(c2657Zo, false);
            int i8 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, q);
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
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C4061fP c4061fP = AbstractC6072nR.a;
            AbstractC8466x03.a(AbstractC4244g8.e(j, c4061fP), interfaceC0959Jf0, to, ((i5 >> 3) & 112) | 8);
            to.r(true);
            InterfaceC0216Cb1 b2 = androidx.compose.ui.graphics.a.b(androidx.compose.foundation.layout.a.o(a.c(c9113zb1, "title"), f, 0.0f, 2).k(c9113zb1), 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, null, false, 131067);
            I61 e2 = AbstractC5426kr.e(c2657Zo, false);
            int i9 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, b2);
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
            YQ2.c(to, c6060nO, e2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to, i9, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            int i10 = i7 >> 9;
            ZT2.b(j2, c6655pl2, c5802mM, to, (i10 & 14) | ((i7 >> 15) & 112) | (i10 & 896));
            to.r(true);
            InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(a.c(c9113zb1, "actionIcons"), 0.0f, 0.0f, f, 0.0f, 11);
            I61 e3 = AbstractC5426kr.e(c2657Zo, false);
            int i11 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, q2);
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
            YQ2.c(to, c6060nO, e3);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                AbstractC4244g8.n(i11, to, i11, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            AbstractC8466x03.a(c4061fP.a(new ZK(j3)), c5802mM2, to, ((i5 >> 6) & 112) | 8);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2409Xe(interfaceC0216Cb1, c1961Sw, j, j2, j3, c5802mM, c6655pl2, c2317Wh, interfaceC2421Xh, interfaceC0959Jf0, c5802mM2, i, i2);
        }
    }
}
