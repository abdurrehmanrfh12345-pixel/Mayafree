package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class OV0 {
    public static final C6054nM1 a;
    public static final C9169zp1 b;
    public static final float c;

    static {
        C1589Ph.a.a();
        a = AbstractC6304oM1.b(C1589Ph.b().O * 18);
        float f = X51.e;
        float f2 = X51.c;
        b = new C9169zp1(f, f2, f, f2);
        c = 52;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, boolean z, long j, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        C1854Rv0 c1854Rv02;
        int i5;
        boolean z2;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i6;
        long j3;
        C1854Rv0 c1854Rv03;
        boolean z3;
        C1854Rv0 c1854Rv04;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        boolean z4;
        long j4;
        to.d0(-360331912);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                c1854Rv02 = c1854Rv0;
                i3 |= to.g(c1854Rv02) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    z2 = z;
                    i3 |= to.h(z2) ? 16384 : 8192;
                    if ((i & 458752) != 0) {
                        j2 = j;
                        i3 |= ((i2 & 32) == 0 && to.f(j2)) ? 131072 : 65536;
                    } else {
                        j2 = j;
                    }
                    if ((i3 & 374491) == 74898 || !to.F()) {
                        to.X();
                        if ((i & 1) != 0 || to.D()) {
                            InterfaceC0216Cb1 interfaceC0216Cb15 = i7 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                            if (i4 != 0) {
                                c1854Rv02 = null;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 32) == 0) {
                                C1589Ph.a.a();
                                j3 = C1589Ph.c().k;
                                interfaceC0216Cb13 = interfaceC0216Cb15;
                                i6 = i3 & (-458753);
                                c1854Rv03 = c1854Rv02;
                                z3 = z2;
                                to.s();
                                to.b0(-824169071);
                                if (!JZ2.i()) {
                                    int i8 = i6 << 3;
                                    AbstractC6028nG.a(str, interfaceC0439Ef0, interfaceC0216Cb13, true, c1854Rv03, z3, false, to, (i6 & 14) | 3072 | (i6 & 112) | (i6 & 896) | (57344 & i8) | (i8 & 458752), 64);
                                    to.r(false);
                                    C5276kF1 v = to.v();
                                    if (v != null) {
                                        v.d = new NV0(str, interfaceC0439Ef0, interfaceC0216Cb13, c1854Rv03, z3, j3, i, i2, 0);
                                        return;
                                    }
                                    return;
                                }
                                to.r(false);
                                C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                                long j5 = ZK.d;
                                C1589Ph c1589Ph = C1589Ph.a;
                                c1589Ph.a();
                                long j6 = C1589Ph.c().i;
                                c1589Ph.a();
                                int i9 = i6 >> 3;
                                RX2.a(interfaceC0439Ef0, interfaceC0216Cb13, z3, a, AbstractC1429Nt.a(j3, j5, j6, C1589Ph.c().r, to, 0), null, null, b, null, AbstractC1416Np2.o(595716456, to, new C4401gl0(3, c1854Rv03, str)), to, (i9 & 112) | (i9 & 14) | 817892352 | ((i6 >> 6) & 896), 352);
                                c1854Rv04 = c1854Rv03;
                                interfaceC0216Cb14 = interfaceC0216Cb13;
                                z4 = z3;
                                j4 = j3;
                            } else {
                                interfaceC0216Cb13 = interfaceC0216Cb15;
                                i6 = i3;
                            }
                        } else {
                            to.V();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            i6 = i3;
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                        }
                        z3 = z2;
                        j3 = j2;
                        c1854Rv03 = c1854Rv02;
                        to.s();
                        to.b0(-824169071);
                        if (!JZ2.i()) {
                        }
                    } else {
                        to.V();
                        interfaceC0216Cb14 = interfaceC0216Cb12;
                        c1854Rv04 = c1854Rv02;
                        z4 = z2;
                        j4 = j2;
                    }
                    C5276kF1 v2 = to.v();
                    if (v2 != null) {
                        v2.d = new NV0(str, interfaceC0439Ef0, interfaceC0216Cb14, c1854Rv04, z4, j4, i, i2, 1);
                        return;
                    }
                    return;
                }
                z2 = z;
                if ((i & 458752) != 0) {
                }
                if ((i3 & 374491) == 74898) {
                }
                to.X();
                if ((i & 1) != 0) {
                }
                if (i7 == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if ((i2 & 32) == 0) {
                }
            }
            c1854Rv02 = c1854Rv0;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z2 = z;
            if ((i & 458752) != 0) {
            }
            if ((i3 & 374491) == 74898) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i7 == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if ((i2 & 32) == 0) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        c1854Rv02 = c1854Rv0;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z2 = z;
        if ((i & 458752) != 0) {
        }
        if ((i3 & 374491) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if ((i2 & 32) == 0) {
        }
    }

    public static final void b(int i, long j, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, C1854Rv0 c1854Rv0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, boolean z) {
        int i2;
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j2;
        boolean z2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z3;
        long j3;
        int i4 = 4;
        to.d0(-72232127);
        if ((i & 14) == 0) {
            i2 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i5 = i2 | 27648;
        if ((458752 & i) == 0) {
            i5 = 93184 | i2;
        }
        if ((374491 & i5) == 74898 && to.F()) {
            to.V();
            j3 = j;
            interfaceC0216Cb13 = interfaceC0216Cb1;
            z3 = z;
        } else {
            to.X();
            int i6 = i & 1;
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (i6 == 0 || to.D()) {
                C1589Ph.a.a();
                i3 = i5 & (-458753);
                interfaceC0216Cb12 = c9113zb1;
                j2 = C1589Ph.c().p;
                z2 = true;
            } else {
                to.V();
                j2 = j;
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z2 = z;
                i3 = i5 & (-458753);
            }
            to.s();
            to.b0(905692741);
            boolean i7 = JZ2.i();
            float f = c;
            if (i7) {
                InterfaceC0216Cb1 e = a.e(JZ2.g(FG.l(d.l(interfaceC0216Cb12, f), !z2), EnumC6528pG.Q, 18), z2, null, null, interfaceC0439Ef0, 6);
                I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                int i8 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, e);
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
                YQ2.c(to, JO.f, e2);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                AbstractC0699Gs0.a(c1854Rv0, str, d.l(c9113zb1, 20), AbstractC2772aG.a(), to, (i3 & 14) | 384 | (i3 & 112), 0);
                C5276kF1 f2 = AbstractC4244g8.f(to, true, false);
                if (f2 != null) {
                    f2.d = new C6339oV0(c1854Rv0, str, interfaceC0439Ef0, interfaceC0216Cb12, z2, j2, i, 1);
                    return;
                }
                return;
            }
            to.r(false);
            InterfaceC0216Cb1 l = d.l(interfaceC0216Cb12, f);
            float f3 = 0;
            C9169zp1 c9169zp1 = new C9169zp1(f3, f3, f3, f3);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            C0794Hq a2 = CX2.a(1, C1589Ph.c().j);
            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
            c1589Ph.a();
            int i9 = i3 >> 6;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            RX2.b(interfaceC0439Ef0, l, z2, a, AbstractC1429Nt.e(j2, C1589Ph.c().r, to, 5), null, a2, c9169zp1, null, AbstractC1416Np2.o(1495893939, to, new C4401gl0(i4, c1854Rv0, str)), to, (i9 & 14) | 817892352 | (i9 & 896), 288);
            z3 = z2;
            j3 = j2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6339oV0(c1854Rv0, str, interfaceC0439Ef0, interfaceC0216Cb13, z3, j3, i, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, boolean z, long j, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        C1854Rv0 c1854Rv02;
        int i5;
        boolean z2;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i6;
        long j3;
        C1854Rv0 c1854Rv03;
        boolean z3;
        C1854Rv0 c1854Rv04;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        boolean z4;
        long j4;
        int i7;
        to.d0(517625080);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                c1854Rv02 = c1854Rv0;
                i3 |= to.g(c1854Rv02) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 57344) == 0) {
                    z2 = z;
                    i3 |= to.h(z2) ? 16384 : 8192;
                    if ((i & 458752) != 0) {
                        if ((i2 & 32) == 0) {
                            j2 = j;
                            if (to.f(j2)) {
                                i7 = 131072;
                                i3 |= i7;
                            }
                        } else {
                            j2 = j;
                        }
                        i7 = 65536;
                        i3 |= i7;
                    } else {
                        j2 = j;
                    }
                    if ((i3 & 374491) == 74898 || !to.F()) {
                        to.X();
                        if ((i & 1) != 0 || to.D()) {
                            InterfaceC0216Cb1 interfaceC0216Cb15 = i8 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                            if (i4 != 0) {
                                c1854Rv02 = null;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i2 & 32) == 0) {
                                C1589Ph.a.a();
                                interfaceC0216Cb13 = interfaceC0216Cb15;
                                j3 = C1589Ph.c().p;
                                c1854Rv03 = c1854Rv02;
                                z3 = z2;
                                i6 = i3 & (-458753);
                                to.s();
                                to.b0(947638034);
                                if (!JZ2.i()) {
                                    int i9 = i6 << 3;
                                    AbstractC6028nG.a(str, interfaceC0439Ef0, interfaceC0216Cb13, false, c1854Rv03, z3, false, to, (i6 & 14) | 3072 | (i6 & 112) | (i6 & 896) | (57344 & i9) | (i9 & 458752), 64);
                                    to.r(false);
                                    C5276kF1 v = to.v();
                                    if (v != null) {
                                        v.d = new NV0(str, interfaceC0439Ef0, interfaceC0216Cb13, c1854Rv03, z3, j3, i, i2, 2);
                                        return;
                                    }
                                    return;
                                }
                                to.r(false);
                                C1589Ph c1589Ph = C1589Ph.a;
                                c1589Ph.a();
                                C0794Hq a2 = CX2.a(1, C1589Ph.c().j);
                                C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                                c1589Ph.a();
                                int i10 = i6 >> 3;
                                RX2.b(interfaceC0439Ef0, interfaceC0216Cb13, z3, a, AbstractC1429Nt.e(j3, C1589Ph.c().r, to, 5), null, a2, b, null, AbstractC1416Np2.o(-677478294, to, new C4401gl0(5, c1854Rv03, str)), to, (i10 & 112) | (i10 & 14) | 817892352 | ((i6 >> 6) & 896), 288);
                                c1854Rv04 = c1854Rv03;
                                interfaceC0216Cb14 = interfaceC0216Cb13;
                                z4 = z3;
                                j4 = j3;
                            } else {
                                interfaceC0216Cb13 = interfaceC0216Cb15;
                                i6 = i3;
                            }
                        } else {
                            to.V();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            i6 = i3;
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                        }
                        z3 = z2;
                        j3 = j2;
                        c1854Rv03 = c1854Rv02;
                        to.s();
                        to.b0(947638034);
                        if (!JZ2.i()) {
                        }
                    } else {
                        to.V();
                        interfaceC0216Cb14 = interfaceC0216Cb12;
                        c1854Rv04 = c1854Rv02;
                        z4 = z2;
                        j4 = j2;
                    }
                    C5276kF1 v2 = to.v();
                    if (v2 != null) {
                        v2.d = new NV0(str, interfaceC0439Ef0, interfaceC0216Cb14, c1854Rv04, z4, j4, i, i2, 3);
                        return;
                    }
                    return;
                }
                z2 = z;
                if ((i & 458752) != 0) {
                }
                if ((i3 & 374491) == 74898) {
                }
                to.X();
                if ((i & 1) != 0) {
                }
                if (i8 == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if ((i2 & 32) == 0) {
                }
            }
            c1854Rv02 = c1854Rv0;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            z2 = z;
            if ((i & 458752) != 0) {
            }
            if ((i3 & 374491) == 74898) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i8 == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if ((i2 & 32) == 0) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        c1854Rv02 = c1854Rv0;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        z2 = z;
        if ((i & 458752) != 0) {
        }
        if ((i3 & 374491) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i8 == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if ((i2 & 32) == 0) {
        }
    }
}
