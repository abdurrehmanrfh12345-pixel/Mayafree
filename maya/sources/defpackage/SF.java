package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class SF {
    public static final float a;
    public static final C9169zp1 b;

    static {
        float f = 8;
        a = f;
        a.b(f, 0.0f, 2);
        b = a.b(f, 0.0f, 2);
        a.b(f, 0.0f, 2);
    }

    public static final void a(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC5352kY1 interfaceC5352kY1, OR1 or1, RR1 rr1, C0794Hq c0794Hq, C7121rd1 c7121rd1, TO to, int i, int i2) {
        int i3;
        int i4;
        to.d0(-1711985619);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.g(or1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.g(rr1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.g(c0794Hq) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.g(c7121rd1) ? 32 : 16;
        }
        if ((306783379 & i3) == 306783378 && (i4 & 19) == 18 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            int i5 = i3 << 3;
            int i6 = (i5 & 896) | (i3 & 14) | 12582912 | ((i3 >> 6) & 112) | ((i3 >> 3) & 7168);
            int i7 = i3 << 6;
            int i8 = i3 >> 24;
            b(z, interfaceC0216Cb1, interfaceC0439Ef0, z2, c5802mM, AbstractC4423gq2.a(AbstractC2290Wa0.p, to), interfaceC0959Jf0, interfaceC0959Jf02, interfaceC5352kY1, or1, rr1, c0794Hq, AbstractC2186Va0.a, b, c7121rd1, to, (i5 & 3670016) | i6 | (i7 & 57344) | (234881024 & i7) | (1879048192 & i7), (i8 & 112) | (i8 & 14) | 27648 | ((i4 << 6) & 896) | ((i4 << 12) & 458752));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new PF(z, interfaceC0439Ef0, c5802mM, interfaceC0216Cb1, z2, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC5352kY1, or1, rr1, c0794Hq, c7121rd1, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9, types: [int, boolean] */
    public static final void b(boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z2, C5802mM c5802mM, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC5352kY1 interfaceC5352kY1, OR1 or1, RR1 rr1, C0794Hq c0794Hq, float f, C9169zp1 c9169zp1, C7121rd1 c7121rd1, TO to, int i, int i2) {
        int i3;
        int i4;
        C7121rd1 c7121rd12;
        int i5;
        C7121rd1 c7121rd13;
        C7121rd1 c7121rd14;
        boolean z3;
        C6620pd c6620pd;
        ?? r7;
        to.d0(402951308);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        int i6 = i & 384;
        int i7 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i6 == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.i(c5802mM) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= to.g(c6655pl2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.i(null) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.g(or1) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.g(rr1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if (!to.g(c0794Hq)) {
                i7 = 128;
            }
            i4 |= i7;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.d(f) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= to.g(c9169zp1) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= to.g(c7121rd1) ? 131072 : 65536;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 74899) == 74898 && to.F()) {
            to.V();
        } else {
            to.b0(2072749057);
            Object obj = OO.a;
            if (c7121rd1 == null) {
                Object Q = to.Q();
                if (Q == obj) {
                    Q = AbstractC6454oy.b(to);
                }
                c7121rd12 = (C7121rd1) Q;
            } else {
                c7121rd12 = c7121rd1;
            }
            to.r(false);
            InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(interfaceC0216Cb1, false, C2908ao.s0);
            long j = !z2 ? z ? or1.j : or1.e : !z ? or1.a : or1.i;
            to.b0(2072762384);
            if (rr1 == null) {
                i5 = i3;
                c7121rd14 = c7121rd12;
                c6620pd = null;
                r7 = 0;
            } else {
                int i8 = ((i3 >> 9) & 14) | ((i4 << 3) & 896);
                Object Q2 = to.Q();
                if (Q2 == obj) {
                    Q2 = AbstractC5894mj.f(to);
                }
                C6986r52 c6986r52 = (C6986r52) Q2;
                Object Q3 = to.Q();
                if (Q3 == obj) {
                    i5 = i3;
                    Q3 = AbstractC6217o03.g(null, C7562tO2.d0);
                    to.l0(Q3);
                } else {
                    i5 = i3;
                }
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
                boolean g = to.g(c7121rd12);
                Object Q4 = to.Q();
                if (g || Q4 == obj) {
                    Q4 = new PR1(c7121rd12, c6986r52, null);
                    to.l0(Q4);
                }
                AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, c7121rd12);
                InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) SK.T(c6986r52);
                float f2 = !z2 ? rr1.f : interfaceC1139Ky0 instanceof SB1 ? rr1.b : interfaceC1139Ky0 instanceof C2138Uo0 ? rr1.d : interfaceC1139Ky0 instanceof C0115Bc0 ? rr1.c : interfaceC1139Ky0 instanceof I00 ? rr1.e : rr1.a;
                Object Q5 = to.Q();
                if (Q5 == obj) {
                    c7121rd13 = c7121rd12;
                    Q5 = new C1569Pc(new LZ(f2), AbstractC7936ut2.c, null, 12);
                    to.l0(Q5);
                } else {
                    c7121rd13 = c7121rd12;
                }
                C1569Pc c1569Pc = (C1569Pc) Q5;
                LZ lz = new LZ(f2);
                boolean i9 = to.i(c1569Pc) | to.d(f2) | ((((i8 & 14) ^ 6) > 4 && to.h(z2)) || (i8 & 6) == 4) | to.i(interfaceC1139Ky0);
                Object Q6 = to.Q();
                if (i9 || Q6 == obj) {
                    c7121rd14 = c7121rd13;
                    i5 = i5;
                    z3 = false;
                    QR1 qr1 = new QR1(c1569Pc, f2, z2, interfaceC1139Ky0, interfaceC1367Nd1, null);
                    to.l0(qr1);
                    Q6 = qr1;
                } else {
                    c7121rd14 = c7121rd13;
                    z3 = false;
                }
                AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q6, lz);
                c6620pd = c1569Pc.c;
                r7 = z3;
            }
            to.r(r7);
            int i10 = i5;
            AbstractC3118bd2.b(z, interfaceC0439Ef0, b2, z2, interfaceC5352kY1, j, c6620pd != null ? ((LZ) c6620pd.O.getValue()).N : (float) r7, c0794Hq, c7121rd14, AbstractC1416Np2.o(-577614814, to, new QF(or1, z2, z, c5802mM, c6655pl2, interfaceC0959Jf0, interfaceC0959Jf02, f, c9169zp1)), to, (i10 & 14) | ((i10 >> 3) & 112) | (i10 & 7168) | ((i10 >> 15) & 57344) | ((i4 << 21) & 1879048192), 192);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new RF(z, interfaceC0216Cb1, interfaceC0439Ef0, z2, c5802mM, c6655pl2, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC5352kY1, or1, rr1, c0794Hq, f, c9169zp1, c7121rd1, i, i2);
        }
    }

    public static final void c(C5802mM c5802mM, C6655pl2 c6655pl2, long j, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, long j2, long j3, float f, C9169zp1 c9169zp1, TO to, int i) {
        int i2;
        to.d0(-782878228);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(c6655pl2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC0959Jf02) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.f(j2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= to.f(j3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= to.d(f) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= to.g(c9169zp1) ? 536870912 : 268435456;
        }
        if ((i2 & 306783379) == 306783378 && to.F()) {
            to.V();
        } else {
            AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(j, AbstractC6072nR.a), AbstractC2020Tk2.a.a(c6655pl2)}, AbstractC1416Np2.o(1748799148, to, new NF(f, c9169zp1, interfaceC0959Jf0, interfaceC0959Jf02, j2, c5802mM, j3)), to, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new OF(c5802mM, c6655pl2, j, interfaceC0959Jf0, interfaceC0959Jf02, j2, j3, f, c9169zp1, i);
        }
    }
}
