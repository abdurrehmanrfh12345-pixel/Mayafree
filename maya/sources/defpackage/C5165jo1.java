package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;

/* renamed from: jo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5165jo1 {
    public static final C5165jo1 a = new Object();
    public static final float b = 56;
    public static final float c = 280;
    public static final float d = 1;
    public static final float e = 2;

    public static C2895ak2 c(long j, long j2, long j3, long j4, long j5, long j6, long j7, TO to, int i) {
        long j8 = ZK.h;
        long j9 = (i & 16) != 0 ? j8 : j3;
        long j10 = (i & 32) != 0 ? j8 : j4;
        C2895ak2 d2 = d((C4547hL) to.l(AbstractC4798iL.a), to);
        long j11 = j != 16 ? j : d2.a;
        long j12 = j2 != 16 ? j2 : d2.b;
        long j13 = j8 != 16 ? j8 : d2.c;
        long j14 = j8 != 16 ? j8 : d2.d;
        if (j9 == 16) {
            j9 = d2.e;
        }
        long j15 = j9;
        if (j10 == 16) {
            j10 = d2.f;
        }
        long j16 = j10;
        long j17 = j8 != 16 ? j8 : d2.g;
        long j18 = j8 != 16 ? j8 : d2.h;
        long j19 = j5 != 16 ? j5 : d2.i;
        long j20 = j8 != 16 ? j8 : d2.j;
        long j21 = j6 != 16 ? j6 : d2.l;
        long j22 = j7 != 16 ? j7 : d2.m;
        long j23 = j8 != 16 ? j8 : d2.n;
        long j24 = j8 != 16 ? j8 : d2.o;
        long j25 = j8 != 16 ? j8 : d2.p;
        long j26 = j8 != 16 ? j8 : d2.q;
        long j27 = j8 != 16 ? j8 : d2.r;
        long j28 = j8 != 16 ? j8 : d2.s;
        long j29 = j8 != 16 ? j8 : d2.t;
        long j30 = j8 != 16 ? j8 : d2.u;
        long j31 = j8 != 16 ? j8 : d2.v;
        long j32 = j8 != 16 ? j8 : d2.w;
        long j33 = j8 != 16 ? j8 : d2.x;
        long j34 = j8 != 16 ? j8 : d2.y;
        long j35 = j8 != 16 ? j8 : d2.z;
        long j36 = j8 != 16 ? j8 : d2.A;
        long j37 = j8 != 16 ? j8 : d2.B;
        long j38 = j8 != 16 ? j8 : d2.C;
        long j39 = j8 != 16 ? j8 : d2.D;
        long j40 = j8 != 16 ? j8 : d2.E;
        long j41 = j8 != 16 ? j8 : d2.F;
        long j42 = j8 != 16 ? j8 : d2.G;
        long j43 = j8 != 16 ? j8 : d2.H;
        long j44 = j8 != 16 ? j8 : d2.I;
        long j45 = j8 != 16 ? j8 : d2.J;
        long j46 = j8 != 16 ? j8 : d2.K;
        long j47 = j8 != 16 ? j8 : d2.L;
        long j48 = j8 != 16 ? j8 : d2.M;
        long j49 = j8 != 16 ? j8 : d2.N;
        long j50 = j8 != 16 ? j8 : d2.O;
        long j51 = j8 != 16 ? j8 : d2.P;
        if (j8 == 16) {
            j8 = d2.Q;
        }
        return new C2895ak2(j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, d2.k, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j40, j41, j42, j43, j44, j45, j46, j47, j48, j49, j50, j51, j8);
    }

    public static C2895ak2 d(C4547hL c4547hL, TO to) {
        C2895ak2 c2895ak2 = c4547hL.W;
        to.b0(1540400102);
        if (c2895ak2 == null) {
            long c2 = AbstractC4798iL.c(c4547hL, 18);
            long c3 = AbstractC4798iL.c(c4547hL, 18);
            long b2 = ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18));
            long c4 = AbstractC4798iL.c(c4547hL, 18);
            long j = ZK.g;
            c2895ak2 = new C2895ak2(c2, c3, b2, c4, j, j, j, j, AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 2), (C5405kl2) to.l(AbstractC5655ll2.a), AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 24), ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 2), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 2), AbstractC4798iL.c(c4547hL, 26), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 2), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), AbstractC4798iL.c(c4547hL, 2), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 19)), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), AbstractC4798iL.c(c4547hL, 19), ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 19)), AbstractC4798iL.c(c4547hL, 19));
            c4547hL.W = c2895ak2;
        }
        to.r(false);
        return c2895ak2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ef  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, boolean z2, C7121rd1 c7121rd1, InterfaceC0216Cb1 interfaceC0216Cb1, C2895ak2 c2895ak2, InterfaceC5352kY1 interfaceC5352kY1, float f, float f2, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        float f3;
        float f4;
        int i4;
        float f5;
        J92 m;
        float f6;
        J92 m2;
        float f7;
        float f8;
        C5276kF1 v;
        int i5;
        int i6;
        to.d0(1035477640);
        if ((i & 6) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.h(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.g(c7121rd1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 2048 : 1024;
            if ((i & 24576) == 0) {
                i3 |= to.g(c2895ak2) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                i3 |= to.g(interfaceC5352kY1) ? 131072 : 65536;
            }
            if ((1572864 & i) != 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    if (to.d(f3)) {
                        i6 = 1048576;
                        i3 |= i6;
                    }
                } else {
                    f3 = f;
                }
                i6 = 524288;
                i3 |= i6;
            } else {
                f3 = f;
            }
            if ((12582912 & i) != 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    if (to.d(f4)) {
                        i5 = 8388608;
                        i3 |= i5;
                    }
                } else {
                    f4 = f2;
                }
                i5 = 4194304;
                i3 |= i5;
            } else {
                f4 = f2;
            }
            if ((100663296 & i) == 0) {
                i3 |= to.g(this) ? 67108864 : 33554432;
            }
            if ((i3 & 38347923) == 38347922 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    if (i7 != 0) {
                        interfaceC0216Cb12 = C9113zb1.b;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                        f3 = e;
                    }
                    if ((128 & i2) != 0) {
                        i3 &= -29360129;
                        f4 = d;
                    }
                } else {
                    to.V();
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    if ((128 & i2) != 0) {
                        i3 &= -29360129;
                    }
                }
                InterfaceC0216Cb1 interfaceC0216Cb13 = interfaceC0216Cb12;
                float f9 = f3;
                to.s();
                boolean booleanValue = ((Boolean) GQ2.a(c7121rd1, to, (i3 >> 6) & 14).getValue()).booleanValue();
                float f10 = AbstractC5401kk2.b;
                long j = z ? c2895ak2.n : z2 ? c2895ak2.o : booleanValue ? c2895ak2.l : c2895ak2.m;
                if (z) {
                    i4 = 0;
                    f5 = f4;
                    to.b0(1023165505);
                    m = AbstractC6217o03.m(new ZK(j), to);
                    to.r(false);
                } else {
                    to.b0(1023053998);
                    f5 = f4;
                    m = AbstractC4605hZ1.a(j, AbstractC4833iT2.q(150, 0, null, 6), null, to, 48, 12);
                    i4 = 0;
                    to.r(false);
                }
                if (z) {
                    to.b0(1023478388);
                    f6 = f5;
                    m2 = AbstractC6217o03.m(new LZ(f6), to);
                    to.r(i4);
                } else {
                    to.b0(1023269417);
                    m2 = AbstractC1881Sc.a(booleanValue ? f9 : f5, AbstractC4833iT2.q(150, i4, null, 6), null, to, 48, 12);
                    to.r(i4);
                    f6 = f5;
                }
                InterfaceC1367Nd1 m3 = AbstractC6217o03.m(CX2.a(((LZ) m2.getValue()).N, ((ZK) m.getValue()).a), to);
                J92 a2 = AbstractC4605hZ1.a(z ? c2895ak2.g : z2 ? c2895ak2.h : booleanValue ? c2895ak2.e : c2895ak2.f, AbstractC4833iT2.q(150, i4, null, 6), null, to, 48, 12);
                C0794Hq c0794Hq = (C0794Hq) m3.getValue();
                AbstractC5426kr.a(a.b(interfaceC0216Cb13.k(new BorderModifierNodeElement(c0794Hq.a, c0794Hq.b, interfaceC5352kY1)), new C6916qo1(29, interfaceC5352kY1, new C3647dk2(new C8770yE0(0, 3, J92.class, a2, "value", "getValue()Ljava/lang/Object;")))), to, i4);
                interfaceC0216Cb12 = interfaceC0216Cb13;
                f7 = f9;
                f8 = f6;
            } else {
                to.V();
                f7 = f3;
                f8 = f4;
            }
            v = to.v();
            if (v == null) {
                v.d = new C4665ho1(this, z, z2, c7121rd1, interfaceC0216Cb12, c2895ak2, interfaceC5352kY1, f7, f8, i, i2);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i & 24576) == 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((1572864 & i) != 0) {
        }
        if ((12582912 & i) != 0) {
        }
        if ((100663296 & i) == 0) {
        }
        if ((i3 & 38347923) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 64) != 0) {
        }
        if ((128 & i2) != 0) {
        }
        InterfaceC0216Cb1 interfaceC0216Cb132 = interfaceC0216Cb12;
        float f92 = f3;
        to.s();
        boolean booleanValue2 = ((Boolean) GQ2.a(c7121rd1, to, (i3 >> 6) & 14).getValue()).booleanValue();
        float f102 = AbstractC5401kk2.b;
        if (z) {
        }
        if (z) {
        }
        if (z) {
        }
        InterfaceC1367Nd1 m32 = AbstractC6217o03.m(CX2.a(((LZ) m2.getValue()).N, ((ZK) m.getValue()).a), to);
        J92 a22 = AbstractC4605hZ1.a(z ? c2895ak2.g : z2 ? c2895ak2.h : booleanValue2 ? c2895ak2.e : c2895ak2.f, AbstractC4833iT2.q(150, i4, null, 6), null, to, 48, 12);
        C0794Hq c0794Hq2 = (C0794Hq) m32.getValue();
        AbstractC5426kr.a(a.b(interfaceC0216Cb132.k(new BorderModifierNodeElement(c0794Hq2.a, c0794Hq2.b, interfaceC5352kY1)), new C6916qo1(29, interfaceC5352kY1, new C3647dk2(new C8770yE0(0, 3, J92.class, a22, "value", "getValue()Ljava/lang/Object;")))), to, i4);
        interfaceC0216Cb12 = interfaceC0216Cb132;
        f7 = f92;
        f8 = f6;
        v = to.v();
        if (v == null) {
        }
    }

    public final void b(int i, int i2, TO to, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, InterfaceC0959Jf0 interfaceC0959Jf08, InterfaceC0959Jf0 interfaceC0959Jf09, C7121rd1 c7121rd1, InterfaceC8669xp1 interfaceC8669xp1, C2895ak2 c2895ak2, InterfaceC2376Wv2 interfaceC2376Wv2, String str, boolean z, boolean z2, boolean z3) {
        int i3;
        int i4;
        InterfaceC8669xp1 c9169zp1;
        int i5;
        InterfaceC8669xp1 interfaceC8669xp12;
        to.d0(-350442135);
        if ((i & 6) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.h(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.g(interfaceC2376Wv2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= to.g(c7121rd1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= to.h(z3) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.i(interfaceC0959Jf03) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.i(interfaceC0959Jf04) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (to.i(interfaceC0959Jf05) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.i(interfaceC0959Jf06) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.i(interfaceC0959Jf07) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.i(interfaceC0959Jf08) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= to.g(c2895ak2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= to.i(interfaceC0959Jf09) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= to.g(this) ? 8388608 : 4194304;
        }
        if ((i3 & 306783379) == 306783378 && (4793491 & i4) == 4793490 && to.F()) {
            to.V();
            interfaceC8669xp12 = interfaceC8669xp1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                float f = AbstractC5401kk2.b;
                c9169zp1 = new C9169zp1(f, f, f, f);
                i5 = (-458753) & i4;
            } else {
                to.V();
                i5 = i4 & (-458753);
                c9169zp1 = interfaceC8669xp1;
            }
            to.s();
            int i6 = i3 << 3;
            int i7 = i3 >> 3;
            int i8 = i3 >> 9;
            int i9 = i5 << 21;
            AbstractC5401kk2.a((i6 & 112) | 6 | (i6 & 896) | (i7 & 7168) | (i8 & 57344) | (i8 & 458752) | (i8 & 3670016) | (i9 & 29360128) | (i9 & 234881024) | (i9 & 1879048192), (i3 & 896) | ((i5 >> 9) & 14) | ((i3 >> 6) & 112) | (i8 & 7168) | (i7 & 57344) | ((i5 << 6) & 3670016) | ((i5 << 3) & 29360128), to, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC0959Jf06, interfaceC0959Jf07, interfaceC0959Jf08, interfaceC0959Jf09, c7121rd1, c9169zp1, c2895ak2, interfaceC2376Wv2, str, z2, z, z3);
            interfaceC8669xp12 = c9169zp1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4915io1(this, str, interfaceC0959Jf0, z, z2, interfaceC2376Wv2, c7121rd1, z3, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC0959Jf06, interfaceC0959Jf07, interfaceC0959Jf08, c2895ak2, interfaceC8669xp12, interfaceC0959Jf09, i, i2);
        }
    }
}
