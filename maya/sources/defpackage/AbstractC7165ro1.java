package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;

/* renamed from: ro1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7165ro1 {
    public static final float a = 4;
    public static final long b;

    static {
        C1694Qh0 c1694Qh0 = AbstractC1520Op2.a;
        long j = AbstractC1520Op2.l;
        UO2.b(j);
        b = UO2.g(C7404sl2.c(j) / 2, 1095216660480L & j);
    }

    public static final void a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, boolean z3, InterfaceC2376Wv2 interfaceC2376Wv2, C6013nC0 c6013nC0, C5513lC0 c5513lC0, boolean z4, int i, int i2, C7121rd1 c7121rd1, InterfaceC5352kY1 interfaceC5352kY1, C2895ak2 c2895ak2, TO to, int i3, int i4, int i5) {
        int i6;
        int i7;
        C7121rd1 c7121rd12;
        C7121rd1 c7121rd13;
        C7121rd1 c7121rd14;
        to.d0(-1922450045);
        if ((i3 & 6) == 0) {
            i6 = (to.g(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= to.g(interfaceC0216Cb1) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= to.h(z) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= to.h(z2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= to.g(c6655pl2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= to.i(interfaceC0959Jf0) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= to.i(interfaceC0959Jf02) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= to.i(interfaceC0959Jf03) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= to.i(interfaceC0959Jf04) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i7 = (to.i(interfaceC0959Jf05) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= to.i(interfaceC0959Jf06) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= to.i(interfaceC0959Jf07) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= to.h(z3) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 |= to.g(interfaceC2376Wv2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i7 |= to.g(c6013nC0) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i7 |= to.g(c5513lC0) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i7 |= to.h(z4) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i7 |= to.e(i) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i7 |= to.e(i2) ? 536870912 : 268435456;
        }
        int i8 = i5 | 6;
        if ((i5 & 48) == 0) {
            i8 |= to.g(interfaceC5352kY1) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i8 |= to.g(c2895ak2) ? 256 : 128;
        }
        int i9 = i8;
        if ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i9 & 147) == 146 && to.F()) {
            to.V();
            c7121rd14 = c7121rd1;
        } else {
            to.X();
            if ((i3 & 1) == 0 || to.D()) {
                c7121rd12 = null;
            } else {
                to.V();
                c7121rd12 = c7121rd1;
            }
            to.s();
            to.b0(30062948);
            if (c7121rd12 == null) {
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = AbstractC6454oy.b(to);
                }
                c7121rd13 = (C7121rd1) Q;
            } else {
                c7121rd13 = c7121rd12;
            }
            to.r(false);
            to.b0(30069058);
            long b2 = c6655pl2.b();
            if (b2 == 16) {
                b2 = !z ? c2895ak2.c : z3 ? c2895ak2.d : ((Boolean) GQ2.a(c7121rd13, to, 0).getValue()).booleanValue() ? c2895ak2.a : c2895ak2.b;
            }
            long j = b2;
            to.r(false);
            AbstractC8466x03.a(AbstractC5655ll2.a.a(c2895ak2.k), AbstractC1416Np2.o(-1886965181, to, new C5916mo1(interfaceC0216Cb1, interfaceC0959Jf0, (PW) to.l(AbstractC3560dP.f), z3, c2895ak2, str, interfaceC0543Ff0, z, z2, c6655pl2.d(new C6655pl2(j, 0L, null, null, 0L, null, 0, 0L, null, 16777214)), c6013nC0, c5513lC0, z4, i, i2, interfaceC2376Wv2, c7121rd13, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC0959Jf06, interfaceC0959Jf07, interfaceC5352kY1)), to, 56);
            c7121rd14 = c7121rd12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6166no1(str, interfaceC0543Ff0, interfaceC0216Cb1, z, z2, c6655pl2, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC0959Jf06, interfaceC0959Jf07, z3, interfaceC2376Wv2, c6013nC0, c5513lC0, z4, i, i2, c7121rd14, interfaceC5352kY1, c2895ak2, i3, i4, i5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v23 */
    public static final void b(InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, C5802mM c5802mM2, C5802mM c5802mM3, C5802mM c5802mM4, C5802mM c5802mM5, C5802mM c5802mM6, boolean z, float f, InterfaceC0543Ff0 interfaceC0543Ff0, C5802mM c5802mM7, C5802mM c5802mM8, InterfaceC8669xp1 interfaceC8669xp1, TO to, int i, int i2) {
        int i3;
        int i4;
        InterfaceC8669xp1 interfaceC8669xp12;
        C9113zb1 c9113zb1;
        boolean z2;
        int i5;
        ?? r3;
        float f2;
        InterfaceC1693Qh interfaceC1693Qh;
        float f3;
        C0995Jo0 c0995Jo0;
        boolean z3;
        C9113zb1 c9113zb12 = C9113zb1.b;
        to.d0(1408290209);
        if ((i & 6) == 0) {
            i3 = (to.g(c9113zb12) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.i(c5802mM) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.i(c5802mM2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.i(c5802mM3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= to.i(c5802mM4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= to.i(c5802mM5) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= to.i(c5802mM6) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= to.h(z) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= to.d(f) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (to.i(interfaceC0543Ff0) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.i(c5802mM7) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.i(c5802mM8) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            interfaceC8669xp12 = interfaceC8669xp1;
            c9113zb1 = c9113zb12;
            i4 |= to.g(interfaceC8669xp12) ? 2048 : 1024;
        } else {
            interfaceC8669xp12 = interfaceC8669xp1;
            c9113zb1 = c9113zb12;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            boolean z4 = ((i4 & 14) == 4) | ((234881024 & i3) == 67108864) | ((1879048192 & i3) == 536870912) | ((i4 & 7168) == 2048);
            Object Q = to.Q();
            if (z4 || Q == OO.a) {
                Q = new C7665to1(interfaceC0543Ff0, z, f, interfaceC8669xp12);
                to.l0(Q);
            }
            C7665to1 c7665to1 = (C7665to1) Q;
            HD0 hd0 = (HD0) to.l(AbstractC3560dP.l);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            InterfaceC1693Qh interfaceC1693Qh2 = to.a;
            boolean z5 = interfaceC1693Qh2 instanceof InterfaceC1693Qh;
            if (!z5) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, c7665to1);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            c5802mM7.j(to, Integer.valueOf((i4 >> 3) & 14));
            to.b0(250370369);
            C2657Zo c2657Zo = C7363sb1.S;
            if (c5802mM3 != null) {
                InterfaceC0216Cb1 k = a.c(c9113zb1, "Leading").k(AbstractC5401kk2.i);
                I61 e = AbstractC5426kr.e(c2657Zo, false);
                int i7 = to.P;
                i5 = i4;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, k);
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                z2 = z5;
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                AbstractC3830eU.m((i3 >> 12) & 14, c5802mM3, to, true);
            } else {
                z2 = z5;
                i5 = i4;
            }
            to.r(false);
            to.b0(250379492);
            if (c5802mM4 != null) {
                InterfaceC0216Cb1 k2 = a.c(c9113zb1, "Trailing").k(AbstractC5401kk2.i);
                I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                int i8 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, k2);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e2);
                YQ2.c(to, c6060nO2, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h3);
                AbstractC3830eU.m((i3 >> 15) & 14, c5802mM4, to, true);
                r3 = 0;
            } else {
                r3 = 0;
            }
            to.r(r3);
            float g = androidx.compose.foundation.layout.a.g(interfaceC8669xp1, hd0);
            float f4 = androidx.compose.foundation.layout.a.f(interfaceC8669xp1, hd0);
            if (c5802mM3 != null) {
                g = BU2.e(g - AbstractC5401kk2.c, (float) r3);
            }
            if (c5802mM4 != null) {
                f4 = BU2.e(f4 - AbstractC5401kk2.c, (float) r3);
            }
            to.b0(250410106);
            C2657Zo c2657Zo2 = C7363sb1.O;
            boolean z6 = z2;
            if (c5802mM5 != null) {
                InterfaceC0216Cb1 q = androidx.compose.foundation.layout.a.q(d.r(d.h(a.c(c9113zb1, "Prefix"), AbstractC5401kk2.f, 0.0f, 2)), g, 0.0f, AbstractC5401kk2.e, 0.0f, 10);
                I61 e3 = AbstractC5426kr.e(c2657Zo2, false);
                int i9 = to.P;
                InterfaceC3431ct1 n4 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, q);
                if (!z6) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                f2 = g;
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e3);
                YQ2.c(to, c6060nO2, n4);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h4);
                AbstractC3830eU.m((i3 >> 18) & 14, c5802mM5, to, true);
            } else {
                f2 = g;
            }
            to.r(false);
            to.b0(250422072);
            if (c5802mM6 != null) {
                interfaceC1693Qh = interfaceC1693Qh2;
                InterfaceC0216Cb1 q2 = androidx.compose.foundation.layout.a.q(d.r(d.h(a.c(c9113zb1, "Suffix"), AbstractC5401kk2.f, 0.0f, 2)), AbstractC5401kk2.e, 0.0f, f4, 0.0f, 10);
                I61 e4 = AbstractC5426kr.e(c2657Zo2, false);
                int i10 = to.P;
                InterfaceC3431ct1 n5 = to.n();
                InterfaceC0216Cb1 h5 = CP0.h(to, q2);
                if (!z6) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                f3 = f4;
                if (to.O) {
                    to.m(c0995Jo02);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e4);
                YQ2.c(to, c6060nO2, n5);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                    AbstractC4244g8.n(i10, to, i10, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h5);
                AbstractC3830eU.m((i3 >> 21) & 14, c5802mM6, to, true);
            } else {
                interfaceC1693Qh = interfaceC1693Qh2;
                f3 = f4;
            }
            to.r(false);
            float f5 = AbstractC5401kk2.f;
            InterfaceC0216Cb1 q3 = androidx.compose.foundation.layout.a.q(d.r(d.h(c9113zb1, f5, 0.0f, 2)), c5802mM5 == null ? f2 : 0, 0.0f, c5802mM6 == null ? f3 : 0, 0.0f, 10);
            to.b0(250444361);
            if (c5802mM != null) {
                c5802mM.i(a.c(c9113zb1, "Hint").k(q3), to, Integer.valueOf((i3 >> 3) & 112));
            }
            to.r(false);
            InterfaceC0216Cb1 k3 = a.c(c9113zb1, "TextField").k(q3);
            I61 e5 = AbstractC5426kr.e(c2657Zo2, true);
            int i11 = to.P;
            InterfaceC3431ct1 n6 = to.n();
            InterfaceC0216Cb1 h6 = CP0.h(to, k3);
            if (!z6) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e5);
            YQ2.c(to, c6060nO2, n6);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                AbstractC4244g8.n(i11, to, i11, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h6);
            interfaceC0959Jf0.j(to, Integer.valueOf((i3 >> 3) & 14));
            to.r(true);
            to.b0(250455481);
            if (c5802mM2 != null) {
                c0995Jo0 = c0995Jo02;
                InterfaceC0216Cb1 c = a.c(d.r(d.h(c9113zb1, G03.k(f5, AbstractC5401kk2.g, f), 0.0f, 2)), "Label");
                I61 e6 = AbstractC5426kr.e(c2657Zo2, false);
                int i12 = to.P;
                InterfaceC3431ct1 n7 = to.n();
                InterfaceC0216Cb1 h7 = CP0.h(to, c);
                if (!z6) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, e6);
                YQ2.c(to, c6060nO2, n7);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                    AbstractC4244g8.n(i12, to, i12, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h7);
                AbstractC3830eU.m((i3 >> 9) & 14, c5802mM2, to, true);
            } else {
                c0995Jo0 = c0995Jo02;
            }
            to.r(false);
            to.b0(250473414);
            if (c5802mM8 != null) {
                InterfaceC0216Cb1 r = d.r(d.h(a.c(c9113zb1, "Supporting"), AbstractC5401kk2.h, 0.0f, 2));
                float f6 = AbstractC5401kk2.b;
                InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(r, new C9169zp1(f6, AbstractC5401kk2.d, f6, 0));
                I61 e7 = AbstractC5426kr.e(c2657Zo2, false);
                int i13 = to.P;
                InterfaceC3431ct1 n8 = to.n();
                InterfaceC0216Cb1 h8 = CP0.h(to, l);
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
                YQ2.c(to, c6060nO, e7);
                YQ2.c(to, c6060nO2, n8);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                    AbstractC4244g8.n(i13, to, i13, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h8);
                z3 = true;
                AbstractC3830eU.m((i5 >> 6) & 14, c5802mM8, to, true);
            } else {
                z3 = true;
            }
            to.r(false);
            to.r(z3);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6416oo1(interfaceC0959Jf0, c5802mM, c5802mM2, c5802mM3, c5802mM4, c5802mM5, c5802mM6, z, f, interfaceC0543Ff0, c5802mM7, c5802mM8, interfaceC8669xp1, i, i2);
        }
    }

    public static final int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, InterfaceC8669xp1 interfaceC8669xp1) {
        int[] iArr = {i7, i3, i4, G03.l(f, i6, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i5 = Math.max(i5, iArr[i9]);
        }
        float d = interfaceC8669xp1.d() * f2;
        return Math.max(JQ.j(j), Math.max(i, Math.max(i2, AbstractC4078fT0.e(G03.k(d, Math.max(d, i6 / 2.0f), f) + i5 + (interfaceC8669xp1.c() * f2)))) + i8);
    }

    public static final int d(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, float f2, InterfaceC8669xp1 interfaceC8669xp1) {
        int i8 = i3 + i4;
        int max = Math.max(i5 + i8, Math.max(i7 + i8, G03.l(f, i6, 0))) + i + i2;
        HD0 hd0 = HD0.N;
        return Math.max(max, Math.max(AbstractC4078fT0.e((i6 + ((interfaceC8669xp1.b(hd0) + interfaceC8669xp1.a(hd0)) * f2)) * f), JQ.k(j)));
    }

    public static final int e(boolean z, int i, int i2, AbstractC8693xv1 abstractC8693xv1, AbstractC8693xv1 abstractC8693xv12) {
        if (z) {
            i2 = Math.round((1 + 0.0f) * ((i - abstractC8693xv12.O) / 2.0f));
        }
        return Math.max(i2, AbstractC5401kk2.e(abstractC8693xv1) / 2);
    }
}
