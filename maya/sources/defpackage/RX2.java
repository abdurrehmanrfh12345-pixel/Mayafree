package defpackage;

import androidx.compose.ui.graphics.a;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class RX2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0172  */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC5352kY1 interfaceC5352kY1, C1325Mt c1325Mt, C1845Rt c1845Rt, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        C0794Hq c0794Hq2;
        int i4;
        C7121rd1 c7121rd12;
        C1845Rt c1845Rt2;
        C1845Rt c1845Rt3;
        C0794Hq c0794Hq3;
        C7121rd1 c7121rd13;
        C7121rd1 c7121rd14;
        long j;
        C7121rd1 c7121rd15;
        long j2;
        C7121rd1 c7121rd16;
        C1845Rt c1845Rt4;
        C6620pd c6620pd;
        ?? r3;
        C1845Rt c1845Rt5;
        C0794Hq c0794Hq4;
        C7121rd1 c7121rd17;
        int i5;
        to.d0(650121315);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.g(c1325Mt) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0 && to.g(c1845Rt)) {
                i5 = 131072;
                i3 |= i5;
            }
            i5 = 65536;
            i3 |= i5;
        }
        int i6 = i2 & 64;
        if (i6 != 0) {
            i3 |= 1572864;
        } else if ((1572864 & i) == 0) {
            c0794Hq2 = c0794Hq;
            i3 |= to.g(c0794Hq2) ? 1048576 : 524288;
            if ((12582912 & i) == 0) {
                i3 |= to.g(interfaceC8669xp1) ? 8388608 : 4194304;
            }
            i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i4 == 0) {
                i3 |= 100663296;
                c7121rd12 = c7121rd1;
            } else {
                c7121rd12 = c7121rd1;
                if ((i & 100663296) == 0) {
                    i3 |= to.g(c7121rd12) ? 67108864 : 33554432;
                }
            }
            if ((i & 805306368) == 0) {
                i3 |= to.i(interfaceC1063Kf0) ? 536870912 : 268435456;
            }
            if ((i3 & 306783379) == 306783378 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    if ((i2 & 32) == 0) {
                        c1845Rt2 = AbstractC1429Nt.b();
                        i3 &= -458753;
                    } else {
                        c1845Rt2 = c1845Rt;
                    }
                    if (i6 != 0) {
                        c0794Hq2 = null;
                    }
                    if (i4 == 0) {
                        c1845Rt3 = c1845Rt2;
                        c0794Hq3 = c0794Hq2;
                        c7121rd13 = null;
                        to.s();
                        to.b0(-239156623);
                        Object obj = OO.a;
                        if (c7121rd13 != null) {
                            Object Q = to.Q();
                            if (Q == obj) {
                                Q = AbstractC6454oy.b(to);
                            }
                            c7121rd14 = (C7121rd1) Q;
                        } else {
                            c7121rd14 = c7121rd13;
                        }
                        to.r(false);
                        long j3 = !z ? c1325Mt.a : c1325Mt.c;
                        long j4 = !z ? c1325Mt.b : c1325Mt.d;
                        to.b0(-239150048);
                        if (c1845Rt3 != null) {
                            j2 = j4;
                            c7121rd16 = c7121rd14;
                            c1845Rt4 = c1845Rt3;
                            r3 = 0;
                            c6620pd = null;
                        } else {
                            int i7 = ((i3 >> 9) & 896) | ((i3 >> 6) & 14);
                            Object Q2 = to.Q();
                            if (Q2 == obj) {
                                Q2 = AbstractC5894mj.f(to);
                            }
                            C6986r52 c6986r52 = (C6986r52) Q2;
                            boolean g = to.g(c7121rd14);
                            Object Q3 = to.Q();
                            if (g || Q3 == obj) {
                                j = j4;
                                Q3 = new C1637Pt(c7121rd14, c6986r52, null);
                                to.l0(Q3);
                            } else {
                                j = j4;
                            }
                            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, c7121rd14);
                            InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) SK.T(c6986r52);
                            float f = !z ? c1845Rt3.e : interfaceC1139Ky0 instanceof SB1 ? c1845Rt3.b : interfaceC1139Ky0 instanceof C2138Uo0 ? c1845Rt3.d : interfaceC1139Ky0 instanceof C0115Bc0 ? c1845Rt3.c : c1845Rt3.a;
                            Object Q4 = to.Q();
                            if (Q4 == obj) {
                                c7121rd15 = c7121rd14;
                                Q4 = new C1569Pc(new LZ(f), AbstractC7936ut2.c, null, 12);
                                to.l0(Q4);
                            } else {
                                c7121rd15 = c7121rd14;
                            }
                            C1569Pc c1569Pc = (C1569Pc) Q4;
                            LZ lz = new LZ(f);
                            boolean i8 = to.i(c1569Pc) | to.d(f) | ((((i7 & 14) ^ 6) > 4 && to.h(z)) || (i7 & 6) == 4) | ((((i7 & 896) ^ 384) > 256 && to.g(c1845Rt3)) || (i7 & 384) == 256) | to.i(interfaceC1139Ky0);
                            Object Q5 = to.Q();
                            if (i8 || Q5 == obj) {
                                j2 = j;
                                c7121rd16 = c7121rd15;
                                c1845Rt4 = c1845Rt3;
                                C1741Qt c1741Qt = new C1741Qt(c1569Pc, f, z, c1845Rt3, interfaceC1139Ky0, null);
                                to.l0(c1741Qt);
                                Q5 = c1741Qt;
                            } else {
                                c1845Rt4 = c1845Rt3;
                                j2 = j;
                                c7121rd16 = c7121rd15;
                            }
                            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q5, lz);
                            c6620pd = c1569Pc.c;
                            r3 = 0;
                        }
                        to.r(r3);
                        float f2 = c6620pd == null ? ((LZ) c6620pd.O.getValue()).N : (float) r3;
                        InterfaceC0216Cb1 b = AbstractC6832qT1.b(interfaceC0216Cb1, r3, C2908ao.Z);
                        C5802mM o = AbstractC1416Np2.o(956488494, to, new C1949St(j2, interfaceC8669xp1, interfaceC1063Kf0, 0));
                        C4061fP c4061fP = AbstractC3118bd2.a;
                        float f3 = ((LZ) to.l(c4061fP)).N + 0;
                        AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(j2, AbstractC6072nR.a), c4061fP.a(new LZ(f3))}, AbstractC1416Np2.o(1279702876, to, new C2612Zc2(b, interfaceC5352kY1, j3, f3, c0794Hq3, c7121rd16, z, interfaceC0439Ef0, f2, o)), to, 56);
                        c1845Rt5 = c1845Rt4;
                        c0794Hq4 = c0794Hq3;
                        c7121rd17 = c7121rd13;
                    } else {
                        c1845Rt3 = c1845Rt2;
                    }
                } else {
                    to.V();
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    c1845Rt3 = c1845Rt;
                }
                c7121rd13 = c7121rd12;
                c0794Hq3 = c0794Hq2;
                to.s();
                to.b0(-239156623);
                Object obj2 = OO.a;
                if (c7121rd13 != null) {
                }
                to.r(false);
                long j32 = !z ? c1325Mt.a : c1325Mt.c;
                if (!z) {
                }
                to.b0(-239150048);
                if (c1845Rt3 != null) {
                }
                to.r(r3);
                float f22 = c6620pd == null ? ((LZ) c6620pd.O.getValue()).N : (float) r3;
                InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(interfaceC0216Cb1, r3, C2908ao.Z);
                C5802mM o2 = AbstractC1416Np2.o(956488494, to, new C1949St(j2, interfaceC8669xp1, interfaceC1063Kf0, 0));
                C4061fP c4061fP2 = AbstractC3118bd2.a;
                float f32 = ((LZ) to.l(c4061fP2)).N + 0;
                AbstractC8466x03.b(new SD1[]{AbstractC4244g8.e(j2, AbstractC6072nR.a), c4061fP2.a(new LZ(f32))}, AbstractC1416Np2.o(1279702876, to, new C2612Zc2(b2, interfaceC5352kY1, j32, f32, c0794Hq3, c7121rd16, z, interfaceC0439Ef0, f22, o2)), to, 56);
                c1845Rt5 = c1845Rt4;
                c0794Hq4 = c0794Hq3;
                c7121rd17 = c7121rd13;
            } else {
                to.V();
                c7121rd17 = c7121rd12;
                c0794Hq4 = c0794Hq2;
                c1845Rt5 = c1845Rt;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb1, z, interfaceC5352kY1, c1325Mt, c1845Rt5, c0794Hq4, interfaceC8669xp1, c7121rd17, interfaceC1063Kf0, i, i2, 0);
                return;
            }
            return;
        }
        c0794Hq2 = c0794Hq;
        if ((12582912 & i) == 0) {
        }
        i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i4 == 0) {
        }
        if ((i & 805306368) == 0) {
        }
        if ((i3 & 306783379) == 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        if (i6 != 0) {
        }
        if (i4 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC5352kY1 interfaceC5352kY1, C1325Mt c1325Mt, C1845Rt c1845Rt, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        int i4;
        C7121rd1 c7121rd12;
        C1845Rt c1845Rt2;
        C1845Rt c1845Rt3;
        C7121rd1 c7121rd13;
        C5276kF1 v;
        to.d0(-1694808287);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.g(c1325Mt) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 != 0) {
            i3 |= 196608;
        } else if ((196608 & i) == 0) {
            i3 |= to.g(c1845Rt) ? 131072 : 65536;
            if ((1572864 & i) == 0) {
                i3 |= to.g(c0794Hq) ? 1048576 : 524288;
            }
            if ((12582912 & i) == 0) {
                i3 |= to.g(interfaceC8669xp1) ? 8388608 : 4194304;
            }
            i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i4 == 0) {
                i3 |= 100663296;
            } else if ((100663296 & i) == 0) {
                i3 |= to.g(c7121rd1) ? 67108864 : 33554432;
                if ((805306368 & i) == 0) {
                    i3 |= to.i(interfaceC1063Kf0) ? 536870912 : 268435456;
                }
                if ((i3 & 306783379) == 306783378 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        C1845Rt c1845Rt4 = i5 != 0 ? null : c1845Rt;
                        if (i4 != 0) {
                            c1845Rt2 = c1845Rt4;
                            c7121rd12 = null;
                        } else {
                            c7121rd12 = c7121rd1;
                            c1845Rt2 = c1845Rt4;
                        }
                    } else {
                        to.V();
                        c1845Rt2 = c1845Rt;
                        c7121rd12 = c7121rd1;
                    }
                    to.s();
                    a(interfaceC0439Ef0, interfaceC0216Cb1, z, interfaceC5352kY1, c1325Mt, c1845Rt2, c0794Hq, interfaceC8669xp1, c7121rd12, interfaceC1063Kf0, to, i3 & 2147483646, 0);
                    c1845Rt3 = c1845Rt2;
                    c7121rd13 = c7121rd12;
                } else {
                    to.V();
                    c1845Rt3 = c1845Rt;
                    c7121rd13 = c7121rd1;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb1, z, interfaceC5352kY1, c1325Mt, c1845Rt3, c0794Hq, interfaceC8669xp1, c7121rd13, interfaceC1063Kf0, i, i2, 1);
                    return;
                }
                return;
            }
            if ((805306368 & i) == 0) {
            }
            if ((i3 & 306783379) == 306783378) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            to.s();
            a(interfaceC0439Ef0, interfaceC0216Cb1, z, interfaceC5352kY1, c1325Mt, c1845Rt2, c0794Hq, interfaceC8669xp1, c7121rd12, interfaceC1063Kf0, to, i3 & 2147483646, 0);
            c1845Rt3 = c1845Rt2;
            c7121rd13 = c7121rd12;
            v = to.v();
            if (v != null) {
            }
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i4 = i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i4 == 0) {
        }
        if ((805306368 & i) == 0) {
        }
        if ((i3 & 306783379) == 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        to.s();
        a(interfaceC0439Ef0, interfaceC0216Cb1, z, interfaceC5352kY1, c1325Mt, c1845Rt2, c0794Hq, interfaceC8669xp1, c7121rd12, interfaceC1063Kf0, to, i3 & 2147483646, 0);
        c1845Rt3 = c1845Rt2;
        c7121rd13 = c7121rd12;
        v = to.v();
        if (v != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC5352kY1 interfaceC5352kY1, C1325Mt c1325Mt, C1845Rt c1845Rt, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z2;
        int i5;
        C1325Mt c1325Mt2;
        InterfaceC5352kY1 interfaceC5352kY12;
        int i6;
        C1325Mt c1325Mt3;
        InterfaceC8669xp1 interfaceC8669xp12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z3;
        C1845Rt c1845Rt2;
        C0794Hq c0794Hq2;
        C7121rd1 c7121rd12;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        boolean z4;
        InterfaceC5352kY1 interfaceC5352kY13;
        C1325Mt c1325Mt4;
        C1845Rt c1845Rt3;
        C0794Hq c0794Hq3;
        InterfaceC8669xp1 interfaceC8669xp13;
        C7121rd1 c7121rd13;
        C5276kF1 v;
        to.d0(-2106428362);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                z2 = z;
                i3 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i & 3072) == 0) {
                    i3 |= 1024;
                }
                if ((i & 24576) == 0) {
                    i3 |= 8192;
                }
                i5 = i3 | 115015680;
                if ((805306368 & i) == 0) {
                    i5 |= to.i(interfaceC1063Kf0) ? 536870912 : 268435456;
                }
                if ((306783379 & i5) == 306783378 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        if (i7 != 0) {
                            interfaceC0216Cb12 = C9113zb1.b;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        InterfaceC5352kY1 a = AbstractC6352oY1.a(5, to);
                        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                        c1325Mt2 = c4547hL.M;
                        if (c1325Mt2 == null) {
                            long j = ZK.g;
                            c1325Mt2 = new C1325Mt(j, AbstractC4798iL.c(c4547hL, 26), j, ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)));
                            c4547hL.M = c1325Mt2;
                        }
                        interfaceC5352kY12 = a;
                        i6 = i5 & (-64513);
                        c1325Mt3 = c1325Mt2;
                        interfaceC8669xp12 = AbstractC1429Nt.b;
                        interfaceC0216Cb13 = interfaceC0216Cb12;
                        z3 = z2;
                        c1845Rt2 = null;
                        c0794Hq2 = null;
                        c7121rd12 = null;
                    } else {
                        to.V();
                        i6 = i5 & (-64513);
                        interfaceC5352kY12 = interfaceC5352kY1;
                        c1325Mt3 = c1325Mt;
                        c1845Rt2 = c1845Rt;
                        c0794Hq2 = c0794Hq;
                        interfaceC8669xp12 = interfaceC8669xp1;
                        c7121rd12 = c7121rd1;
                        interfaceC0216Cb13 = interfaceC0216Cb12;
                        z3 = z2;
                    }
                    to.s();
                    a(interfaceC0439Ef0, interfaceC0216Cb13, z3, interfaceC5352kY12, c1325Mt3, c1845Rt2, c0794Hq2, interfaceC8669xp12, c7121rd12, interfaceC1063Kf0, to, i6 & 2147483646, 0);
                    interfaceC0216Cb14 = interfaceC0216Cb13;
                    z4 = z3;
                    interfaceC5352kY13 = interfaceC5352kY12;
                    c1325Mt4 = c1325Mt3;
                    c1845Rt3 = c1845Rt2;
                    c0794Hq3 = c0794Hq2;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    c7121rd13 = c7121rd12;
                } else {
                    to.V();
                    c1845Rt3 = c1845Rt;
                    c0794Hq3 = c0794Hq;
                    interfaceC8669xp13 = interfaceC8669xp1;
                    c7121rd13 = c7121rd1;
                    interfaceC0216Cb14 = interfaceC0216Cb12;
                    z4 = z2;
                    interfaceC5352kY13 = interfaceC5352kY1;
                    c1325Mt4 = c1325Mt;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb14, z4, interfaceC5352kY13, c1325Mt4, c1845Rt3, c0794Hq3, interfaceC8669xp13, c7121rd13, interfaceC1063Kf0, i, i2, 2);
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            i5 = i3 | 115015680;
            if ((805306368 & i) == 0) {
            }
            if ((306783379 & i5) == 306783378) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
            InterfaceC5352kY1 a2 = AbstractC6352oY1.a(5, to);
            C4547hL c4547hL2 = (C4547hL) to.l(AbstractC4798iL.a);
            c1325Mt2 = c4547hL2.M;
            if (c1325Mt2 == null) {
            }
            interfaceC5352kY12 = a2;
            i6 = i5 & (-64513);
            c1325Mt3 = c1325Mt2;
            interfaceC8669xp12 = AbstractC1429Nt.b;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            z3 = z2;
            c1845Rt2 = null;
            c0794Hq2 = null;
            c7121rd12 = null;
            to.s();
            a(interfaceC0439Ef0, interfaceC0216Cb13, z3, interfaceC5352kY12, c1325Mt3, c1845Rt2, c0794Hq2, interfaceC8669xp12, c7121rd12, interfaceC1063Kf0, to, i6 & 2147483646, 0);
            interfaceC0216Cb14 = interfaceC0216Cb13;
            z4 = z3;
            interfaceC5352kY13 = interfaceC5352kY12;
            c1325Mt4 = c1325Mt3;
            c1845Rt3 = c1845Rt2;
            c0794Hq3 = c0794Hq2;
            interfaceC8669xp13 = interfaceC8669xp12;
            c7121rd13 = c7121rd12;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i5 = i3 | 115015680;
        if ((805306368 & i) == 0) {
        }
        if ((306783379 & i5) == 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        C9169zp1 c9169zp122 = AbstractC1429Nt.a;
        InterfaceC5352kY1 a22 = AbstractC6352oY1.a(5, to);
        C4547hL c4547hL22 = (C4547hL) to.l(AbstractC4798iL.a);
        c1325Mt2 = c4547hL22.M;
        if (c1325Mt2 == null) {
        }
        interfaceC5352kY12 = a22;
        i6 = i5 & (-64513);
        c1325Mt3 = c1325Mt2;
        interfaceC8669xp12 = AbstractC1429Nt.b;
        interfaceC0216Cb13 = interfaceC0216Cb12;
        z3 = z2;
        c1845Rt2 = null;
        c0794Hq2 = null;
        c7121rd12 = null;
        to.s();
        a(interfaceC0439Ef0, interfaceC0216Cb13, z3, interfaceC5352kY12, c1325Mt3, c1845Rt2, c0794Hq2, interfaceC8669xp12, c7121rd12, interfaceC1063Kf0, to, i6 & 2147483646, 0);
        interfaceC0216Cb14 = interfaceC0216Cb13;
        z4 = z3;
        interfaceC5352kY13 = interfaceC5352kY12;
        c1325Mt4 = c1325Mt3;
        c1845Rt3 = c1845Rt2;
        c0794Hq3 = c0794Hq2;
        interfaceC8669xp13 = interfaceC8669xp12;
        c7121rd13 = c7121rd12;
        v = to.v();
        if (v != null) {
        }
    }

    public static QX2 d(EnumC4457gz0 enumC4457gz0, C3454cz0 c3454cz0) {
        if (c3454cz0.g && enumC4457gz0 != EnumC4457gz0.N) {
            return new C3203bz0(EnumC3704dz0.T);
        }
        EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.P;
        C2953az0 c2953az0 = C2953az0.a;
        return enumC4457gz0 != enumC4457gz02 ? c2953az0 : !c3454cz0.a ? new C3203bz0(EnumC3704dz0.N) : !c3454cz0.b ? new C3203bz0(EnumC3704dz0.O) : !c3454cz0.c ? new C3203bz0(EnumC3704dz0.P) : c3454cz0.e ? new C3203bz0(EnumC3704dz0.Q) : !c3454cz0.d ? new C3203bz0(EnumC3704dz0.R) : c3454cz0.f < 1 ? new C3203bz0(EnumC3704dz0.S) : c2953az0;
    }

    public static EnumC4457gz0 e(EnumC4457gz0 enumC4457gz0, C3454cz0 c3454cz0) {
        EnumC4457gz0 enumC4457gz02;
        if (c3454cz0.g) {
            enumC4457gz02 = EnumC4457gz0.N;
        } else {
            EnumC4457gz0 enumC4457gz03 = EnumC4457gz0.P;
            enumC4457gz02 = d(enumC4457gz03, c3454cz0) instanceof C2953az0 ? enumC4457gz03 : EnumC4457gz0.O;
        }
        return enumC4457gz0.ordinal() <= enumC4457gz02.ordinal() ? enumC4457gz0 : enumC4457gz02;
    }

    public static final InterfaceC0216Cb1 f(InterfaceC0216Cb1 interfaceC0216Cb1, float f) {
        return f == 0.0f ? interfaceC0216Cb1 : a.b(interfaceC0216Cb1, 0.0f, 0.0f, 0.0f, 0.0f, f, null, false, 130815);
    }
}
