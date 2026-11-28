package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: nG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6028nG {
    static {
        C6054nM1 c6054nM1 = AbstractC6304oM1.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C1854Rv0 c1854Rv0, boolean z2, boolean z3, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z4;
        int i5;
        C1854Rv0 c1854Rv02;
        int i6;
        boolean z5;
        int i7;
        Object Q;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z6;
        C1854Rv0 c1854Rv03;
        boolean z7;
        boolean z8;
        to.d0(1081950);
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
                z4 = z;
                i3 |= to.h(z4) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((57344 & i) == 0) {
                    c1854Rv02 = c1854Rv0;
                    i3 |= to.g(c1854Rv02) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((458752 & i) == 0) {
                        z5 = z2;
                        i3 |= to.h(z5) ? 131072 : 65536;
                        i7 = i3 | 1572864;
                        if ((2995931 & i7) == 599186 || !to.F()) {
                            C9113zb1 c9113zb1 = C9113zb1.b;
                            InterfaceC0216Cb1 interfaceC0216Cb14 = i8 != 0 ? c9113zb1 : interfaceC0216Cb12;
                            boolean z9 = i4 != 0 ? false : z4;
                            C1854Rv0 c1854Rv04 = i5 != 0 ? null : c1854Rv02;
                            boolean z10 = i6 != 0 ? true : z5;
                            EnumC6528pG enumC6528pG = z9 ? EnumC6528pG.R : EnumC6528pG.Q;
                            long d = z9 ? enumC6528pG.a().d : AbstractC2772aG.d();
                            float f = 18;
                            InterfaceC0216Cb1 g = JZ2.g(FG.l(d.h(interfaceC0216Cb14, 50, 0.0f, 2), !z10), enumC6528pG, f);
                            to.b0(1009989792);
                            Q = to.Q();
                            if (Q == OO.a) {
                                Q = AbstractC6454oy.b(to);
                            }
                            to.r(false);
                            InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.d(g, (C7121rd1) Q, null, z10, null, null, interfaceC0439Ef0, 24), 22, 0.0f, 2);
                            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
                            int i9 = to.P;
                            InterfaceC3431ct1 n = to.n();
                            InterfaceC0216Cb1 h = CP0.h(to, o);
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
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                                AbstractC4244g8.n(i9, to, i9, c6060nO);
                            }
                            YQ2.c(to, JO.d, h);
                            to.b0(-1232480636);
                            if (c1854Rv04 != null) {
                                interfaceC0216Cb13 = interfaceC0216Cb14;
                                AbstractC0699Gs0.a(c1854Rv04, null, d.l(c9113zb1, f), z9 ? enumC6528pG.a().d : AbstractC2772aG.a(), to, ((i7 >> 12) & 14) | 432, 0);
                                AbstractC8216w03.a(to, d.p(c9113zb1, 8));
                            } else {
                                interfaceC0216Cb13 = interfaceC0216Cb14;
                            }
                            to.r(false);
                            AbstractC2020Tk2.b(str, null, d, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, C7562tO2.M(15.0f, C3370ce0.W, 0.0f), to, i7 & 14, 3120, 55290);
                            to.r(true);
                            z6 = z9;
                            c1854Rv03 = c1854Rv04;
                            z7 = z10;
                            interfaceC0216Cb12 = interfaceC0216Cb13;
                            z8 = false;
                        } else {
                            to.V();
                            z6 = z4;
                            c1854Rv03 = c1854Rv02;
                            z7 = z5;
                            z8 = z3;
                        }
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C3774eG(str, interfaceC0439Ef0, interfaceC0216Cb12, z6, c1854Rv03, z7, z8, i, i2);
                            return;
                        }
                        return;
                    }
                    z5 = z2;
                    i7 = i3 | 1572864;
                    if ((2995931 & i7) == 599186) {
                    }
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    if (i8 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    EnumC6528pG enumC6528pG2 = z9 ? EnumC6528pG.R : EnumC6528pG.Q;
                    long d2 = z9 ? enumC6528pG2.a().d : AbstractC2772aG.d();
                    float f2 = 18;
                    InterfaceC0216Cb1 g2 = JZ2.g(FG.l(d.h(interfaceC0216Cb14, 50, 0.0f, 2), !z10), enumC6528pG2, f2);
                    to.b0(1009989792);
                    Q = to.Q();
                    if (Q == OO.a) {
                    }
                    to.r(false);
                    InterfaceC0216Cb1 o2 = a.o(androidx.compose.foundation.a.d(g2, (C7121rd1) Q, null, z10, null, null, interfaceC0439Ef0, 24), 22, 0.0f, 2);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
                    int i92 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, o2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                    }
                }
                c1854Rv02 = c1854Rv0;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                z5 = z2;
                i7 = i3 | 1572864;
                if ((2995931 & i7) == 599186) {
                }
                C9113zb1 c9113zb122 = C9113zb1.b;
                if (i8 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                EnumC6528pG enumC6528pG22 = z9 ? EnumC6528pG.R : EnumC6528pG.Q;
                long d22 = z9 ? enumC6528pG22.a().d : AbstractC2772aG.d();
                float f22 = 18;
                InterfaceC0216Cb1 g22 = JZ2.g(FG.l(d.h(interfaceC0216Cb14, 50, 0.0f, 2), !z10), enumC6528pG22, f22);
                to.b0(1009989792);
                Q = to.Q();
                if (Q == OO.a) {
                }
                to.r(false);
                InterfaceC0216Cb1 o22 = a.o(androidx.compose.foundation.a.d(g22, (C7121rd1) Q, null, z10, null, null, interfaceC0439Ef0, 24), 22, 0.0f, 2);
                C8803yM1 b22 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
                int i922 = to.P;
                InterfaceC3431ct1 n22 = to.n();
                InterfaceC0216Cb1 h22 = CP0.h(to, o22);
                KO.f.getClass();
                C0995Jo0 c0995Jo022 = JO.b;
                if (!(to.a instanceof InterfaceC1693Qh)) {
                }
            }
            z4 = z;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            c1854Rv02 = c1854Rv0;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            z5 = z2;
            i7 = i3 | 1572864;
            if ((2995931 & i7) == 599186) {
            }
            C9113zb1 c9113zb1222 = C9113zb1.b;
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            EnumC6528pG enumC6528pG222 = z9 ? EnumC6528pG.R : EnumC6528pG.Q;
            long d222 = z9 ? enumC6528pG222.a().d : AbstractC2772aG.d();
            float f222 = 18;
            InterfaceC0216Cb1 g222 = JZ2.g(FG.l(d.h(interfaceC0216Cb14, 50, 0.0f, 2), !z10), enumC6528pG222, f222);
            to.b0(1009989792);
            Q = to.Q();
            if (Q == OO.a) {
            }
            to.r(false);
            InterfaceC0216Cb1 o222 = a.o(androidx.compose.foundation.a.d(g222, (C7121rd1) Q, null, z10, null, null, interfaceC0439Ef0, 24), 22, 0.0f, 2);
            C8803yM1 b222 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
            int i9222 = to.P;
            InterfaceC3431ct1 n222 = to.n();
            InterfaceC0216Cb1 h222 = CP0.h(to, o222);
            KO.f.getClass();
            C0995Jo0 c0995Jo0222 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z4 = z;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        c1854Rv02 = c1854Rv0;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        z5 = z2;
        i7 = i3 | 1572864;
        if ((2995931 & i7) == 599186) {
        }
        C9113zb1 c9113zb12222 = C9113zb1.b;
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        EnumC6528pG enumC6528pG2222 = z9 ? EnumC6528pG.R : EnumC6528pG.Q;
        long d2222 = z9 ? enumC6528pG2222.a().d : AbstractC2772aG.d();
        float f2222 = 18;
        InterfaceC0216Cb1 g2222 = JZ2.g(FG.l(d.h(interfaceC0216Cb14, 50, 0.0f, 2), !z10), enumC6528pG2222, f2222);
        to.b0(1009989792);
        Q = to.Q();
        if (Q == OO.a) {
        }
        to.r(false);
        InterfaceC0216Cb1 o2222 = a.o(androidx.compose.foundation.a.d(g2222, (C7121rd1) Q, null, z10, null, null, interfaceC0439Ef0, 24), 22, 0.0f, 2);
        C8803yM1 b2222 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
        int i92222 = to.P;
        InterfaceC3431ct1 n2222 = to.n();
        InterfaceC0216Cb1 h2222 = CP0.h(to, o2222);
        KO.f.getClass();
        C0995Jo0 c0995Jo02222 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, EnumC6528pG enumC6528pG, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i) {
        int i2;
        to.d0(852887876);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(enumC6528pG) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 16384 : 8192;
        }
        if ((i2 & 46811) == 9362 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 g = JZ2.g(FG.l(d.h(interfaceC0216Cb1, 50, 0.0f, 2), !z), enumC6528pG, 18);
            to.b0(779959931);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6454oy.b(to);
            }
            to.r(false);
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.d(g, (C7121rd1) Q, null, z, null, new JL1(0), interfaceC0439Ef0, 8), 20, 8);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            long d = enumC6528pG == EnumC6528pG.R ? enumC6528pG.a().d : AbstractC2772aG.d();
            AbstractC8466x03.a(AbstractC4244g8.e(d, AbstractC6072nR.a), AbstractC1416Np2.o(2043331176, to, new C0626Ga(d, interfaceC1063Kf0, 1)), to, 56);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4173fr(interfaceC0439Ef0, interfaceC0216Cb1, z, enumC6528pG, interfaceC1063Kf0, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC5352kY1 interfaceC5352kY1, C1325Mt c1325Mt, C1845Rt c1845Rt, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z2;
        InterfaceC5352kY1 interfaceC5352kY12;
        C1325Mt c1325Mt2;
        int i5;
        C1845Rt b;
        InterfaceC8669xp1 interfaceC8669xp12;
        int i6;
        C0794Hq c0794Hq2;
        C7121rd1 c7121rd12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z3;
        InterfaceC5352kY1 interfaceC5352kY13;
        C1325Mt c1325Mt3;
        C1845Rt c1845Rt2;
        C0794Hq c0794Hq3;
        InterfaceC8669xp1 interfaceC8669xp13;
        C7121rd1 c7121rd13;
        int i7;
        int i8;
        to.d0(-157722777);
        if ((i & 14) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                z2 = z;
                i3 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i & 7168) == 0) {
                    if ((i2 & 8) == 0) {
                        interfaceC5352kY12 = interfaceC5352kY1;
                        if (to.g(interfaceC5352kY12)) {
                            i8 = 2048;
                            i3 |= i8;
                        }
                    } else {
                        interfaceC5352kY12 = interfaceC5352kY1;
                    }
                    i8 = 1024;
                    i3 |= i8;
                } else {
                    interfaceC5352kY12 = interfaceC5352kY1;
                }
                if ((i & 57344) == 0) {
                    if ((i2 & 16) == 0) {
                        c1325Mt2 = c1325Mt;
                        if (to.g(c1325Mt2)) {
                            i7 = 16384;
                            i3 |= i7;
                        }
                    } else {
                        c1325Mt2 = c1325Mt;
                    }
                    i7 = 8192;
                    i3 |= i7;
                } else {
                    c1325Mt2 = c1325Mt;
                }
                if ((458752 & i) == 0) {
                    i3 |= 65536;
                }
                int i10 = 1572864 | i3;
                if ((29360128 & i) == 0) {
                    i10 = 5767168 | i3;
                }
                i5 = 100663296 | i10;
                if ((1879048192 & i) == 0) {
                    i5 |= to.i(interfaceC1063Kf0) ? 536870912 : 268435456;
                }
                if ((1533916891 & i5) == 306783378 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        if (i9 != 0) {
                            interfaceC0216Cb12 = C9113zb1.b;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 8) != 0) {
                            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                            i5 &= -7169;
                            interfaceC5352kY12 = AbstractC6352oY1.a(AbstractC1978Ta0.b, to);
                        }
                        if ((i2 & 16) != 0) {
                            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                            i5 &= -57345;
                            c1325Mt2 = AbstractC1429Nt.c((C4547hL) to.l(AbstractC4798iL.a));
                        }
                        b = AbstractC1429Nt.b();
                        interfaceC8669xp12 = AbstractC1429Nt.a;
                        i6 = i5 & (-29818881);
                        c0794Hq2 = null;
                        c7121rd12 = null;
                    } else {
                        to.V();
                        if ((i2 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i5 &= -57345;
                        }
                        i6 = i5 & (-29818881);
                        b = c1845Rt;
                        c0794Hq2 = c0794Hq;
                        interfaceC8669xp12 = interfaceC8669xp1;
                        c7121rd12 = c7121rd1;
                    }
                    InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                    boolean z4 = z2;
                    InterfaceC5352kY1 interfaceC5352kY14 = interfaceC5352kY12;
                    C1325Mt c1325Mt4 = c1325Mt2;
                    to.s();
                    to.b0(600634670);
                    if (!JZ2.i()) {
                        RX2.a(interfaceC0439Ef0, interfaceC0216Cb14, z4, interfaceC5352kY14, c1325Mt4, b, c0794Hq2, interfaceC8669xp12, c7121rd12, interfaceC1063Kf0, to, i6 & 2147483646, 0);
                        to.r(false);
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb14, z4, interfaceC5352kY14, c1325Mt4, b, c0794Hq2, interfaceC8669xp12, c7121rd12, interfaceC1063Kf0, i, i2, 3);
                            return;
                        }
                        return;
                    }
                    to.r(false);
                    b(interfaceC0439Ef0, interfaceC0216Cb14, z4, EnumC6528pG.R, interfaceC1063Kf0, to, ((i6 >> 15) & 57344) | (i6 & 14) | 3072 | (i6 & 112) | (i6 & 896));
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                    z3 = z4;
                    interfaceC5352kY13 = interfaceC5352kY14;
                    c1325Mt3 = c1325Mt4;
                    c1845Rt2 = b;
                    c0794Hq3 = c0794Hq2;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    c7121rd13 = c7121rd12;
                } else {
                    to.V();
                    interfaceC8669xp13 = interfaceC8669xp1;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    z3 = z2;
                    interfaceC5352kY13 = interfaceC5352kY12;
                    c1325Mt3 = c1325Mt2;
                    c1845Rt2 = c1845Rt;
                    c0794Hq3 = c0794Hq;
                    c7121rd13 = c7121rd1;
                }
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb13, z3, interfaceC5352kY13, c1325Mt3, c1845Rt2, c0794Hq3, interfaceC8669xp13, c7121rd13, interfaceC1063Kf0, i, i2, 4);
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 7168) == 0) {
            }
            if ((i & 57344) == 0) {
            }
            if ((458752 & i) == 0) {
            }
            int i102 = 1572864 | i3;
            if ((29360128 & i) == 0) {
            }
            i5 = 100663296 | i102;
            if ((1879048192 & i) == 0) {
            }
            if ((1533916891 & i5) == 306783378) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i9 != 0) {
            }
            if (i4 != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            b = AbstractC1429Nt.b();
            interfaceC8669xp12 = AbstractC1429Nt.a;
            i6 = i5 & (-29818881);
            c0794Hq2 = null;
            c7121rd12 = null;
            InterfaceC0216Cb1 interfaceC0216Cb142 = interfaceC0216Cb12;
            boolean z42 = z2;
            InterfaceC5352kY1 interfaceC5352kY142 = interfaceC5352kY12;
            C1325Mt c1325Mt42 = c1325Mt2;
            to.s();
            to.b0(600634670);
            if (!JZ2.i()) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 7168) == 0) {
        }
        if ((i & 57344) == 0) {
        }
        if ((458752 & i) == 0) {
        }
        int i1022 = 1572864 | i3;
        if ((29360128 & i) == 0) {
        }
        i5 = 100663296 | i1022;
        if ((1879048192 & i) == 0) {
        }
        if ((1533916891 & i5) == 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i9 != 0) {
        }
        if (i4 != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        b = AbstractC1429Nt.b();
        interfaceC8669xp12 = AbstractC1429Nt.a;
        i6 = i5 & (-29818881);
        c0794Hq2 = null;
        c7121rd12 = null;
        InterfaceC0216Cb1 interfaceC0216Cb1422 = interfaceC0216Cb12;
        boolean z422 = z2;
        InterfaceC5352kY1 interfaceC5352kY1422 = interfaceC5352kY12;
        C1325Mt c1325Mt422 = c1325Mt2;
        to.s();
        to.b0(600634670);
        if (!JZ2.i()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC5352kY1 interfaceC5352kY1, OR1 or1, RR1 rr1, C0794Hq c0794Hq, C7121rd1 c7121rd1, TO to, int i, int i2, int i3) {
        int i4;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        int i5;
        OR1 or12;
        int i6;
        OR1 or13;
        InterfaceC5352kY1 interfaceC5352kY12;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C0794Hq a;
        int i7;
        OR1 or14;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        int i8;
        C7121rd1 c7121rd12;
        RR1 rr12;
        boolean z3;
        InterfaceC0959Jf0 interfaceC0959Jf05;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z4;
        InterfaceC0959Jf0 interfaceC0959Jf06;
        InterfaceC0959Jf0 interfaceC0959Jf07;
        InterfaceC5352kY1 interfaceC5352kY13;
        OR1 or15;
        RR1 rr13;
        C0794Hq c0794Hq2;
        C7121rd1 c7121rd13;
        int i9;
        to.d0(614853699);
        if ((i & 14) == 0) {
            i4 = (to.h(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 112) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i4 |= to.i(c5802mM) ? 256 : 128;
        }
        int i10 = i4 | 27648;
        int i11 = 32 & i3;
        if (i11 != 0) {
            i10 = 224256 | i4;
        } else if ((458752 & i) == 0) {
            interfaceC0959Jf03 = interfaceC0959Jf0;
            i10 |= to.i(interfaceC0959Jf03) ? 131072 : 65536;
            i5 = 1572864 | i10;
            if ((29360128 & i) == 0) {
                i5 = 5767168 | i10;
            }
            if ((234881024 & i) != 0) {
                if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) == 0) {
                    or12 = or1;
                    if (to.g(or12)) {
                        i9 = 67108864;
                        i5 |= i9;
                    }
                } else {
                    or12 = or1;
                }
                i9 = 33554432;
                i5 |= i9;
            } else {
                or12 = or1;
            }
            if ((1879048192 & i) == 0) {
                i5 |= 268435456;
            }
            i6 = ((i2 & 14) != 0 ? i2 | 2 : i2) | 48;
            if ((i5 & 1533916891) != 306783378 && (i6 & 91) == 18 && to.F()) {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb1;
                interfaceC5352kY13 = interfaceC5352kY1;
                rr13 = rr1;
                c0794Hq2 = c0794Hq;
                c7121rd13 = c7121rd1;
                interfaceC0959Jf06 = interfaceC0959Jf03;
                or15 = or12;
                z4 = z2;
                interfaceC0959Jf07 = interfaceC0959Jf02;
            } else {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    if (i11 != 0) {
                        interfaceC0959Jf03 = null;
                    }
                    float f = AbstractC2186Va0.a;
                    float f2 = AbstractC2290Wa0.a;
                    InterfaceC5352kY1 a2 = AbstractC6352oY1.a(11, to);
                    int i12 = i5 & (-29360129);
                    if ((256 & i3) == 0) {
                        or13 = AbstractC2186Va0.b((C4547hL) to.l(AbstractC4798iL.a));
                        i12 = i5 & (-264241153);
                    } else {
                        or13 = or12;
                    }
                    float f3 = AbstractC2290Wa0.c;
                    RR1 rr14 = new RR1(f3, AbstractC2290Wa0.i, AbstractC2290Wa0.f, AbstractC2290Wa0.g, AbstractC2290Wa0.b, f3);
                    int i13 = i12 & (-1879048193);
                    long d = AbstractC4798iL.d(AbstractC2290Wa0.o, to);
                    long j = ZK.g;
                    ZK.b(AbstractC2290Wa0.e, AbstractC4798iL.d(AbstractC2290Wa0.m, to));
                    float f4 = AbstractC2290Wa0.j;
                    float f5 = AbstractC2290Wa0.h;
                    long j2 = !z ? j : d;
                    if (z) {
                        f4 = f5;
                    }
                    int i14 = i6 & (-15);
                    interfaceC5352kY12 = a2;
                    interfaceC0216Cb12 = c9113zb1;
                    a = CX2.a(f4, j2);
                    i7 = i13;
                    or14 = or13;
                    interfaceC0959Jf04 = interfaceC0959Jf03;
                    i8 = i14;
                    c7121rd12 = null;
                    rr12 = rr14;
                    z3 = true;
                    interfaceC0959Jf05 = null;
                } else {
                    to.V();
                    int i15 = i5 & (-29360129);
                    if ((i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0) {
                        i15 = i5 & (-264241153);
                    }
                    i7 = i15 & (-1879048193);
                    i8 = i6 & (-15);
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    z3 = z2;
                    interfaceC0959Jf05 = interfaceC0959Jf02;
                    interfaceC5352kY12 = interfaceC5352kY1;
                    rr12 = rr1;
                    a = c0794Hq;
                    c7121rd12 = c7121rd1;
                    interfaceC0959Jf04 = interfaceC0959Jf03;
                    or14 = or12;
                }
                to.s();
                to.b0(2043945196);
                if (JZ2.i()) {
                    InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                    SF.a(z, interfaceC0439Ef0, c5802mM, interfaceC0216Cb12, z3, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC5352kY12, or14, rr12, a, c7121rd12, to, i7 & 2147483646, i8 & 126);
                    to.r(false);
                    C5276kF1 v = to.v();
                    if (v != null) {
                        v.d = new C4527hG(z, interfaceC0439Ef0, c5802mM, interfaceC0216Cb14, z3, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC5352kY12, or14, rr12, a, c7121rd12, i, i2, i3, 0);
                        return;
                    }
                    return;
                }
                InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb12;
                to.r(false);
                EnumC6528pG enumC6528pG = z ? EnumC6528pG.R : EnumC6528pG.Q;
                long d2 = z ? enumC6528pG.a().d : AbstractC2772aG.d();
                InterfaceC0216Cb1 g = JZ2.g(FG.l(d.h(a.o(interfaceC0216Cb15, 0.0f, 4, 1), 36, 0.0f, 2), !z3), enumC6528pG, 999);
                to.b0(2043968237);
                Object Q = to.Q();
                if (Q == OO.a) {
                    Q = AbstractC6454oy.b(to);
                }
                to.r(false);
                InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.d(g, (C7121rd1) Q, null, z3, null, null, interfaceC0439Ef0, 24), 14, 6);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                int i16 = to.P;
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
                YQ2.c(to, JO.f, b);
                YQ2.c(to, JO.e, n2);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i16))) {
                    AbstractC4244g8.n(i16, to, i16, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                AbstractC8466x03.a(AbstractC4244g8.e(d2, AbstractC6072nR.a), AbstractC1416Np2.o(-5929825, to, new C4778iG(interfaceC0959Jf04, d2, interfaceC0959Jf05, c5802mM, 0)), to, 56);
                to.r(true);
                interfaceC0216Cb13 = interfaceC0216Cb15;
                z4 = z3;
                interfaceC0959Jf06 = interfaceC0959Jf04;
                interfaceC0959Jf07 = interfaceC0959Jf05;
                interfaceC5352kY13 = interfaceC5352kY12;
                or15 = or14;
                rr13 = rr12;
                c0794Hq2 = a;
                c7121rd13 = c7121rd12;
            }
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new C4527hG(z, interfaceC0439Ef0, c5802mM, interfaceC0216Cb13, z4, interfaceC0959Jf06, interfaceC0959Jf07, interfaceC5352kY13, or15, rr13, c0794Hq2, c7121rd13, i, i2, i3, 1);
                return;
            }
            return;
        }
        interfaceC0959Jf03 = interfaceC0959Jf0;
        i5 = 1572864 | i10;
        if ((29360128 & i) == 0) {
        }
        if ((234881024 & i) != 0) {
        }
        if ((1879048192 & i) == 0) {
        }
        i6 = ((i2 & 14) != 0 ? i2 | 2 : i2) | 48;
        if ((i5 & 1533916891) != 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i11 != 0) {
        }
        float f6 = AbstractC2186Va0.a;
        float f22 = AbstractC2290Wa0.a;
        InterfaceC5352kY1 a22 = AbstractC6352oY1.a(11, to);
        int i122 = i5 & (-29360129);
        if ((256 & i3) == 0) {
        }
        float f32 = AbstractC2290Wa0.c;
        RR1 rr142 = new RR1(f32, AbstractC2290Wa0.i, AbstractC2290Wa0.f, AbstractC2290Wa0.g, AbstractC2290Wa0.b, f32);
        int i132 = i122 & (-1879048193);
        long d3 = AbstractC4798iL.d(AbstractC2290Wa0.o, to);
        long j3 = ZK.g;
        ZK.b(AbstractC2290Wa0.e, AbstractC4798iL.d(AbstractC2290Wa0.m, to));
        float f42 = AbstractC2290Wa0.j;
        float f52 = AbstractC2290Wa0.h;
        if (!z) {
        }
        if (z) {
        }
        int i142 = i6 & (-15);
        interfaceC5352kY12 = a22;
        interfaceC0216Cb12 = c9113zb12;
        a = CX2.a(f42, j2);
        i7 = i132;
        or14 = or13;
        interfaceC0959Jf04 = interfaceC0959Jf03;
        i8 = i142;
        c7121rd12 = null;
        rr12 = rr142;
        z3 = true;
        interfaceC0959Jf05 = null;
        to.s();
        to.b0(2043945196);
        if (JZ2.i()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, TO to, int i, int i2) {
        int i3;
        long j3;
        long j4;
        long d;
        long j5;
        long j6;
        long j7;
        to.d0(1849730238);
        if ((i & 14) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            j3 = j;
            i3 |= ((i2 & 4) == 0 && to.f(j3)) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        } else {
            j3 = j;
        }
        if ((i & 7168) == 0) {
            j4 = j2;
            i3 |= ((i2 & 8) == 0 && to.f(j4)) ? 2048 : 1024;
        } else {
            j4 = j2;
        }
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            j6 = j3;
            j7 = j4;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                if ((i2 & 4) != 0) {
                    float f = AbstractC6018nD1.a;
                    float f2 = AbstractC7767uD1.a;
                    j3 = AbstractC4798iL.d(26, to);
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    float f3 = AbstractC6018nD1.a;
                    float f4 = AbstractC7767uD1.a;
                    i3 &= -7169;
                    d = AbstractC4798iL.d(32, to);
                    j5 = j3;
                    to.s();
                    to.b0(238872644);
                    if (JZ2.i()) {
                        AbstractC7517tD1.b(interfaceC0439Ef0, interfaceC0216Cb1, j5, d, 0, 0.0f, null, to, i3 & 8190, 112);
                        to.r(false);
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C5027jG(interfaceC0439Ef0, interfaceC0216Cb1, j5, d, i, i2, 0);
                            return;
                        }
                        return;
                    }
                    to.r(false);
                    FG.g(((Number) interfaceC0439Ef0.a()).floatValue(), interfaceC0216Cb1, to, i3 & 112, 0);
                    j6 = j5;
                    j7 = d;
                }
            } else {
                to.V();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            j5 = j3;
            d = j4;
            to.s();
            to.b0(238872644);
            if (JZ2.i()) {
            }
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C5027jG(interfaceC0439Ef0, interfaceC0216Cb1, j6, j7, i, i2, 1);
        }
    }

    public static final void f(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, C8957yz c8957yz, C9207zz c9207zz, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i) {
        int i2;
        int i3;
        C9207zz c9207zz2;
        C0794Hq c0794Hq2;
        C9207zz c9207zz3;
        C0794Hq c0794Hq3;
        to.d0(2089058237);
        if ((i & 14) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(interfaceC5352kY1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(c8957yz) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= 1024;
        }
        int i4 = i2 | 24576;
        if ((458752 & i) == 0) {
            i4 |= to.i(c5802mM) ? 131072 : 65536;
        }
        if ((374491 & i4) == 74898 && to.F()) {
            to.V();
            c9207zz3 = c9207zz;
            c0794Hq3 = c0794Hq;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i4 & (-7169);
                c9207zz2 = new C9207zz(AbstractC2082Ua0.a, AbstractC2082Ua0.h, AbstractC2082Ua0.f, AbstractC2082Ua0.g, AbstractC2082Ua0.e, AbstractC2082Ua0.c);
                c0794Hq2 = null;
            } else {
                to.V();
                i3 = i4 & (-7169);
                c9207zz2 = c9207zz;
                c0794Hq2 = c0794Hq;
            }
            to.s();
            to.b0(-1569057581);
            if (!JZ2.i()) {
                IY2.a(interfaceC0216Cb1, interfaceC5352kY1, c8957yz, c9207zz2, c0794Hq2, c5802mM, to, i3 & 524286);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C0102Az(interfaceC0216Cb1, interfaceC5352kY1, c8957yz, c9207zz2, c0794Hq2, c5802mM, i, 1);
                    return;
                }
                return;
            }
            to.r(false);
            float f = 32;
            InterfaceC0216Cb1 f2 = LZ2.f(JZ2.g(interfaceC0216Cb1, EnumC6528pG.P, f), AbstractC6304oM1.b(f));
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, f2);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC8466x03.a(AbstractC4244g8.e(AbstractC2772aG.d(), AbstractC6072nR.a), AbstractC1416Np2.o(-1488482573, to, new C2097Ue(c5802mM, 2)), to, 56);
            to.r(true);
            c9207zz3 = c9207zz2;
            c0794Hq3 = c0794Hq2;
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new C0102Az(interfaceC0216Cb1, interfaceC5352kY1, c8957yz, c9207zz3, c0794Hq3, c5802mM, i, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC5352kY1 interfaceC5352kY1, C1325Mt c1325Mt, C1845Rt c1845Rt, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z2;
        InterfaceC5352kY1 interfaceC5352kY12;
        C1325Mt c1325Mt2;
        InterfaceC8669xp1 interfaceC8669xp12;
        int i5;
        C0794Hq c0794Hq2;
        int i6;
        C1845Rt c1845Rt2;
        C7121rd1 c7121rd12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z3;
        InterfaceC5352kY1 interfaceC5352kY13;
        C1325Mt c1325Mt3;
        C1845Rt c1845Rt3;
        C0794Hq c0794Hq3;
        InterfaceC8669xp1 interfaceC8669xp13;
        C7121rd1 c7121rd13;
        int i7;
        int i8;
        int i9;
        to.d0(-148105675);
        if ((i & 14) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = 2 & i2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            i4 = 4 & i2;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                z2 = z;
                i3 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                if ((i & 7168) == 0) {
                    if ((i2 & 8) == 0) {
                        interfaceC5352kY12 = interfaceC5352kY1;
                        if (to.g(interfaceC5352kY12)) {
                            i9 = 2048;
                            i3 |= i9;
                        }
                    } else {
                        interfaceC5352kY12 = interfaceC5352kY1;
                    }
                    i9 = 1024;
                    i3 |= i9;
                } else {
                    interfaceC5352kY12 = interfaceC5352kY1;
                }
                if ((i & 57344) == 0) {
                    if ((i2 & 16) == 0) {
                        c1325Mt2 = c1325Mt;
                        if (to.g(c1325Mt2)) {
                            i8 = 16384;
                            i3 |= i8;
                        }
                    } else {
                        c1325Mt2 = c1325Mt;
                    }
                    i8 = 8192;
                    i3 |= i8;
                } else {
                    c1325Mt2 = c1325Mt;
                }
                int i11 = 196608 | i3;
                if ((i & 3670016) == 0) {
                    i11 = 720896 | i3;
                }
                if ((29360128 & i) == 0) {
                    if ((i2 & 128) == 0) {
                        interfaceC8669xp12 = interfaceC8669xp1;
                        if (to.g(interfaceC8669xp12)) {
                            i7 = 8388608;
                            i11 |= i7;
                        }
                    } else {
                        interfaceC8669xp12 = interfaceC8669xp1;
                    }
                    i7 = 4194304;
                    i11 |= i7;
                } else {
                    interfaceC8669xp12 = interfaceC8669xp1;
                }
                i5 = i11 | 100663296;
                if ((i & 1879048192) == 0) {
                    i5 |= to.i(interfaceC1063Kf0) ? 536870912 : 268435456;
                }
                if ((i5 & 1533916891) == 306783378 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        if (i10 != 0) {
                            interfaceC0216Cb12 = C9113zb1.b;
                        }
                        if (i4 != 0) {
                            z2 = true;
                        }
                        if ((i2 & 8) != 0) {
                            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                            float f = AbstractC4414go1.a;
                            i5 &= -7169;
                            interfaceC5352kY12 = AbstractC6352oY1.a(5, to);
                        }
                        if ((i2 & 16) != 0) {
                            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                            i5 &= -57345;
                            c1325Mt2 = AbstractC1429Nt.d((C4547hL) to.l(AbstractC4798iL.a));
                        }
                        C9169zp1 c9169zp13 = AbstractC1429Nt.a;
                        C0794Hq a = CX2.a(AbstractC4414go1.a, AbstractC4798iL.d(24, to));
                        int i12 = i5 & (-3670017);
                        if ((128 & i2) != 0) {
                            interfaceC8669xp12 = AbstractC1429Nt.a;
                            i12 = i5 & (-33030145);
                        }
                        c0794Hq2 = a;
                        i6 = i12;
                        c1845Rt2 = null;
                        c7121rd12 = null;
                    } else {
                        to.V();
                        if ((i2 & 8) != 0) {
                            i5 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i5 &= -57345;
                        }
                        i6 = i5 & (-3670017);
                        if ((128 & i2) != 0) {
                            i6 = i5 & (-33030145);
                        }
                        c1845Rt2 = c1845Rt;
                        c0794Hq2 = c0794Hq;
                        c7121rd12 = c7121rd1;
                    }
                    InterfaceC8669xp1 interfaceC8669xp14 = interfaceC8669xp12;
                    InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                    boolean z4 = z2;
                    InterfaceC5352kY1 interfaceC5352kY14 = interfaceC5352kY12;
                    C1325Mt c1325Mt4 = c1325Mt2;
                    to.s();
                    to.b0(-412986060);
                    if (!JZ2.i()) {
                        RX2.b(interfaceC0439Ef0, interfaceC0216Cb14, z4, interfaceC5352kY14, c1325Mt4, c1845Rt2, c0794Hq2, interfaceC8669xp14, c7121rd12, interfaceC1063Kf0, to, i6 & 2147483646, 0);
                        to.r(false);
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb14, z4, interfaceC5352kY14, c1325Mt4, c1845Rt2, c0794Hq2, interfaceC8669xp14, c7121rd12, interfaceC1063Kf0, i, i2, 5);
                            return;
                        }
                        return;
                    }
                    to.r(false);
                    b(interfaceC0439Ef0, interfaceC0216Cb14, z4, EnumC6528pG.Q, interfaceC1063Kf0, to, ((i6 >> 15) & 57344) | (i6 & 14) | 3072 | (i6 & 112) | (i6 & 896));
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                    z3 = z4;
                    interfaceC5352kY13 = interfaceC5352kY14;
                    c1325Mt3 = c1325Mt4;
                    c1845Rt3 = c1845Rt2;
                    c0794Hq3 = c0794Hq2;
                    interfaceC8669xp13 = interfaceC8669xp14;
                    c7121rd13 = c7121rd12;
                } else {
                    to.V();
                    c7121rd13 = c7121rd1;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    z3 = z2;
                    interfaceC5352kY13 = interfaceC5352kY12;
                    c1845Rt3 = c1845Rt;
                    c0794Hq3 = c0794Hq;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    c1325Mt3 = c1325Mt2;
                }
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C2053Tt(interfaceC0439Ef0, interfaceC0216Cb13, z3, interfaceC5352kY13, c1325Mt3, c1845Rt3, c0794Hq3, interfaceC8669xp13, c7121rd13, interfaceC1063Kf0, i, i2, 6);
                    return;
                }
                return;
            }
            z2 = z;
            if ((i & 7168) == 0) {
            }
            if ((i & 57344) == 0) {
            }
            int i112 = 196608 | i3;
            if ((i & 3670016) == 0) {
            }
            if ((29360128 & i) == 0) {
            }
            i5 = i112 | 100663296;
            if ((i & 1879048192) == 0) {
            }
            if ((i5 & 1533916891) == 306783378) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            if (i10 != 0) {
            }
            if (i4 != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            C9169zp1 c9169zp132 = AbstractC1429Nt.a;
            C0794Hq a2 = CX2.a(AbstractC4414go1.a, AbstractC4798iL.d(24, to));
            int i122 = i5 & (-3670017);
            if ((128 & i2) != 0) {
            }
            c0794Hq2 = a2;
            i6 = i122;
            c1845Rt2 = null;
            c7121rd12 = null;
            InterfaceC8669xp1 interfaceC8669xp142 = interfaceC8669xp12;
            InterfaceC0216Cb1 interfaceC0216Cb142 = interfaceC0216Cb12;
            boolean z42 = z2;
            InterfaceC5352kY1 interfaceC5352kY142 = interfaceC5352kY12;
            C1325Mt c1325Mt42 = c1325Mt2;
            to.s();
            to.b0(-412986060);
            if (!JZ2.i()) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = 4 & i2;
        if (i4 == 0) {
        }
        z2 = z;
        if ((i & 7168) == 0) {
        }
        if ((i & 57344) == 0) {
        }
        int i1122 = 196608 | i3;
        if ((i & 3670016) == 0) {
        }
        if ((29360128 & i) == 0) {
        }
        i5 = i1122 | 100663296;
        if ((i & 1879048192) == 0) {
        }
        if ((i5 & 1533916891) == 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i10 != 0) {
        }
        if (i4 != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        C9169zp1 c9169zp1322 = AbstractC1429Nt.a;
        C0794Hq a22 = CX2.a(AbstractC4414go1.a, AbstractC4798iL.d(24, to));
        int i1222 = i5 & (-3670017);
        if ((128 & i2) != 0) {
        }
        c0794Hq2 = a22;
        i6 = i1222;
        c1845Rt2 = null;
        c7121rd12 = null;
        InterfaceC8669xp1 interfaceC8669xp1422 = interfaceC8669xp12;
        InterfaceC0216Cb1 interfaceC0216Cb1422 = interfaceC0216Cb12;
        boolean z422 = z2;
        InterfaceC5352kY1 interfaceC5352kY1422 = interfaceC5352kY12;
        C1325Mt c1325Mt422 = c1325Mt2;
        to.s();
        to.b0(-412986060);
        if (!JZ2.i()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, boolean z2, C0745Hd2 c0745Hd2, C7121rd1 c7121rd1, TO to, int i, int i2) {
        int i3;
        boolean z3;
        C0745Hd2 c0745Hd22;
        int i4;
        C9113zb1 c9113zb1;
        C0745Hd2 c0745Hd23;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C0745Hd2 c0745Hd24;
        boolean z4;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        C7121rd1 c7121rd12;
        int i5;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        boolean z5;
        C0745Hd2 c0745Hd25;
        C7121rd1 c7121rd13;
        int i6;
        to.d0(752036860);
        if ((i & 14) == 0) {
            i3 = i | (to.h(z) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i7 = i3 | 3456;
        int i8 = i2 & 16;
        if (i8 != 0) {
            i7 = i3 | 28032;
        } else if ((i & 57344) == 0) {
            z3 = z2;
            i7 |= to.h(z3) ? 16384 : 8192;
            if ((i & 458752) != 0) {
                if ((i2 & 32) == 0) {
                    c0745Hd22 = c0745Hd2;
                    if (to.g(c0745Hd22)) {
                        i6 = 131072;
                        i7 |= i6;
                    }
                } else {
                    c0745Hd22 = c0745Hd2;
                }
                i6 = 65536;
                i7 |= i6;
            } else {
                c0745Hd22 = c0745Hd2;
            }
            i4 = i7 | 1572864;
            if ((2995931 & i4) == 599186 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    if (i8 != 0) {
                        z3 = true;
                    }
                    if ((i2 & 32) == 0) {
                        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                        c0745Hd23 = c4547hL.V;
                        if (c0745Hd23 == null) {
                            float f = AbstractC5126je2.a;
                            long c = AbstractC4798iL.c(c4547hL, 10);
                            long c2 = AbstractC4798iL.c(c4547hL, 26);
                            long j = ZK.g;
                            long c3 = AbstractC4798iL.c(c4547hL, 11);
                            long c4 = AbstractC4798iL.c(c4547hL, 24);
                            long c5 = AbstractC4798iL.c(c4547hL, 39);
                            long c6 = AbstractC4798iL.c(c4547hL, 24);
                            long c7 = AbstractC4798iL.c(c4547hL, 39);
                            long b = ZK.b(1.0f, AbstractC4798iL.c(c4547hL, 35));
                            long j2 = c4547hL.p;
                            c9113zb1 = c9113zb12;
                            c0745Hd23 = new C0745Hd2(c, c2, j, c3, c4, c5, c6, c7, AbstractC5216k03.g(b, j2), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 18)), j2), j, AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), j2), AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 18)), j2), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 39)), j2), AbstractC5216k03.g(ZK.b(0.12f, AbstractC4798iL.c(c4547hL, 18)), j2), AbstractC5216k03.g(ZK.b(0.38f, AbstractC4798iL.c(c4547hL, 39)), j2));
                            c4547hL.V = c0745Hd23;
                            i5 = -458753;
                        } else {
                            c9113zb1 = c9113zb12;
                            i5 = -458753;
                        }
                        i4 &= i5;
                    } else {
                        c9113zb1 = c9113zb12;
                        c0745Hd23 = c0745Hd22;
                    }
                    interfaceC0216Cb12 = c9113zb1;
                    c0745Hd24 = c0745Hd23;
                    z4 = z3;
                    interfaceC0959Jf02 = null;
                    c7121rd12 = null;
                } else {
                    to.V();
                    if ((i2 & 32) != 0) {
                        i4 &= -458753;
                    }
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    interfaceC0959Jf02 = interfaceC0959Jf0;
                    c7121rd12 = c7121rd1;
                    z4 = z3;
                    c0745Hd24 = c0745Hd22;
                }
                to.s();
                to.b0(1623537721);
                if (JZ2.i()) {
                    androidx.compose.material3.a.a(z, interfaceC0543Ff0, interfaceC0216Cb12, interfaceC0959Jf02, z4, c0745Hd24, c7121rd12, to, i4 & 4194302, 0);
                    to.r(false);
                    C5276kF1 v = to.v();
                    if (v != null) {
                        v.d = new C5278kG(z, interfaceC0543Ff0, interfaceC0216Cb12, interfaceC0959Jf02, z4, c0745Hd24, c7121rd12, i, i2, 0);
                        return;
                    }
                    return;
                }
                to.r(false);
                int i9 = i4 >> 6;
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i10 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb12);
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
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                    AbstractC4244g8.n(i10, to, i10, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                FG.j(z, interfaceC0543Ff0, z4, to, (i9 & 896) | (i4 & 126));
                to.r(true);
                interfaceC0216Cb13 = interfaceC0216Cb12;
                interfaceC0959Jf03 = interfaceC0959Jf02;
                z5 = z4;
                c0745Hd25 = c0745Hd24;
                c7121rd13 = c7121rd12;
            } else {
                to.V();
                interfaceC0959Jf03 = interfaceC0959Jf0;
                c7121rd13 = c7121rd1;
                c0745Hd25 = c0745Hd22;
                z5 = z3;
                interfaceC0216Cb13 = interfaceC0216Cb1;
            }
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new C5278kG(z, interfaceC0543Ff0, interfaceC0216Cb13, interfaceC0959Jf03, z5, c0745Hd25, c7121rd13, i, i2, 1);
                return;
            }
            return;
        }
        z3 = z2;
        if ((i & 458752) != 0) {
        }
        i4 = i7 | 1572864;
        if ((2995931 & i4) == 599186) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i8 != 0) {
        }
        if ((i2 & 32) == 0) {
        }
        interfaceC0216Cb12 = c9113zb1;
        c0745Hd24 = c0745Hd23;
        z4 = z3;
        interfaceC0959Jf02 = null;
        c7121rd12 = null;
        to.s();
        to.b0(1623537721);
        if (JZ2.i()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, boolean z3, InterfaceC2376Wv2 interfaceC2376Wv2, C6013nC0 c6013nC0, C5513lC0 c5513lC0, boolean z4, int i, int i2, InterfaceC5352kY1 interfaceC5352kY1, C2895ak2 c2895ak2, TO to, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        C6655pl2 c6655pl22;
        int i10;
        int i11;
        InterfaceC0959Jf0 interfaceC0959Jf08;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        InterfaceC5352kY1 interfaceC5352kY12;
        C2895ak2 c2895ak22;
        InterfaceC0959Jf0 interfaceC0959Jf09;
        InterfaceC0959Jf0 interfaceC0959Jf010;
        int i23;
        boolean z5;
        InterfaceC0959Jf0 interfaceC0959Jf011;
        InterfaceC2376Wv2 interfaceC2376Wv22;
        C6013nC0 c6013nC02;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C6655pl2 c6655pl23;
        InterfaceC0959Jf0 interfaceC0959Jf012;
        boolean z6;
        InterfaceC0959Jf0 interfaceC0959Jf013;
        InterfaceC0959Jf0 interfaceC0959Jf014;
        boolean z7;
        InterfaceC0959Jf0 interfaceC0959Jf015;
        int i24;
        C5513lC0 c5513lC02;
        boolean z8;
        int i25;
        InterfaceC5352kY1 interfaceC5352kY13;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z9;
        boolean z10;
        C6655pl2 c6655pl24;
        InterfaceC0959Jf0 interfaceC0959Jf016;
        InterfaceC0959Jf0 interfaceC0959Jf017;
        InterfaceC0959Jf0 interfaceC0959Jf018;
        InterfaceC0959Jf0 interfaceC0959Jf019;
        InterfaceC0959Jf0 interfaceC0959Jf020;
        InterfaceC0959Jf0 interfaceC0959Jf021;
        InterfaceC0959Jf0 interfaceC0959Jf022;
        boolean z11;
        InterfaceC2376Wv2 interfaceC2376Wv23;
        C6013nC0 c6013nC03;
        C5513lC0 c5513lC03;
        boolean z12;
        int i26;
        int i27;
        InterfaceC5352kY1 interfaceC5352kY14;
        C2895ak2 c2895ak23;
        int i28 = 16;
        to.d0(-1616139253);
        if ((i3 & 14) == 0) {
            i7 = i3 | (to.g(str) ? 4 : 2);
        } else {
            i7 = i3;
        }
        if ((i3 & 112) == 0) {
            i7 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i29 = i7;
        int i30 = i6 & 4;
        if (i30 != 0) {
            i29 |= 384;
        } else if ((i3 & 896) == 0) {
            i29 |= to.g(interfaceC0216Cb1) ? 256 : 128;
            i8 = i6 & 8;
            if (i8 == 0) {
                i29 |= 3072;
            } else if ((i3 & 7168) == 0) {
                i29 |= to.h(z) ? 2048 : 1024;
                i9 = i6 & 16;
                if (i9 != 0) {
                    i29 |= 24576;
                } else if ((i3 & 57344) == 0) {
                    i29 |= to.h(z2) ? 16384 : 8192;
                }
                if ((i3 & 458752) == 0) {
                    c6655pl22 = c6655pl2;
                    i29 |= ((i6 & 32) == 0 && to.g(c6655pl22)) ? 131072 : 65536;
                } else {
                    c6655pl22 = c6655pl2;
                }
                i10 = i6 & 64;
                if (i10 != 0) {
                    i29 |= 1572864;
                } else if ((i3 & 3670016) == 0) {
                    i29 |= to.i(interfaceC0959Jf0) ? 1048576 : 524288;
                }
                i11 = i6 & 128;
                if (i11 != 0) {
                    i29 |= 12582912;
                    interfaceC0959Jf08 = interfaceC0959Jf02;
                } else {
                    interfaceC0959Jf08 = interfaceC0959Jf02;
                    if ((i3 & 29360128) == 0) {
                        i29 |= to.i(interfaceC0959Jf08) ? 8388608 : 4194304;
                    }
                }
                i12 = i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                if (i12 != 0) {
                    i29 |= 100663296;
                } else if ((i3 & 234881024) == 0) {
                    i29 |= to.i(interfaceC0959Jf03) ? 67108864 : 33554432;
                }
                i13 = i6 & 512;
                if (i13 != 0) {
                    i29 |= 805306368;
                } else if ((i3 & 1879048192) == 0) {
                    i29 |= to.i(interfaceC0959Jf04) ? 536870912 : 268435456;
                }
                int i31 = i4 | 54;
                i14 = i6 & 4096;
                if (i14 != 0) {
                    i15 = i4 | 438;
                } else {
                    if ((i4 & 896) == 0) {
                        i31 |= to.i(interfaceC0959Jf07) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    }
                    i15 = i31;
                }
                i16 = i6 & 8192;
                if (i16 != 0) {
                    i15 |= 3072;
                } else if ((i4 & 7168) == 0) {
                    i15 |= to.h(z3) ? 2048 : 1024;
                }
                i17 = i6 & 16384;
                if (i17 != 0) {
                    i15 |= 24576;
                } else if ((i4 & 57344) == 0) {
                    i15 |= to.g(interfaceC2376Wv2) ? 16384 : 8192;
                }
                i18 = i6 & 32768;
                if (i18 != 0) {
                    i15 |= 196608;
                } else if ((i4 & 458752) == 0) {
                    i15 |= to.g(c6013nC0) ? 131072 : 65536;
                }
                i19 = i6 & 65536;
                if (i19 != 0) {
                    i15 |= 1572864;
                } else if ((i4 & 3670016) == 0) {
                    i15 |= to.g(c5513lC0) ? 1048576 : 524288;
                }
                i20 = i6 & 131072;
                if (i20 != 0) {
                    i15 |= 12582912;
                } else if ((i4 & 29360128) == 0) {
                    i15 |= to.h(z4) ? 8388608 : 4194304;
                }
                if ((i4 & 234881024) == 0) {
                    i15 |= 33554432;
                }
                i21 = i6 & 524288;
                if (i21 != 0) {
                    i15 |= 805306368;
                } else if ((i4 & 1879048192) == 0) {
                    i15 |= to.e(i2) ? 536870912 : 268435456;
                }
                if ((i5 & 14) == 0) {
                    i22 = i5 | (((i6 & 1048576) == 0 && to.g(interfaceC5352kY1)) ? 4 : 2);
                } else {
                    i22 = i5;
                }
                if ((i5 & 112) == 0) {
                    if ((i6 & 2097152) == 0 && to.g(c2895ak2)) {
                        i28 = 32;
                    }
                    i22 |= i28;
                }
                if ((i29 & 1533916891) != 306783378 && (i15 & 1533916891) == 306783378 && (i22 & 91) == 18 && to.F()) {
                    to.V();
                    interfaceC0216Cb13 = interfaceC0216Cb1;
                    z9 = z;
                    z10 = z2;
                    interfaceC0959Jf016 = interfaceC0959Jf0;
                    interfaceC0959Jf018 = interfaceC0959Jf03;
                    interfaceC0959Jf021 = interfaceC0959Jf06;
                    interfaceC0959Jf022 = interfaceC0959Jf07;
                    z11 = z3;
                    c6013nC03 = c6013nC0;
                    c5513lC03 = c5513lC0;
                    z12 = z4;
                    i26 = i;
                    i27 = i2;
                    interfaceC5352kY14 = interfaceC5352kY1;
                    c2895ak23 = c2895ak2;
                    c6655pl24 = c6655pl22;
                    interfaceC0959Jf017 = interfaceC0959Jf08;
                    interfaceC0959Jf019 = interfaceC0959Jf04;
                    interfaceC0959Jf020 = interfaceC0959Jf05;
                    interfaceC2376Wv23 = interfaceC2376Wv2;
                } else {
                    to.X();
                    if ((i3 & 1) != 0 || to.D()) {
                        InterfaceC0216Cb1 interfaceC0216Cb14 = i30 != 0 ? C9113zb1.b : interfaceC0216Cb1;
                        boolean z13 = i8 != 0 ? true : z;
                        boolean z14 = i9 != 0 ? false : z2;
                        if ((i6 & 32) != 0) {
                            c6655pl22 = (C6655pl2) to.l(AbstractC2020Tk2.a);
                            i29 &= -458753;
                        }
                        InterfaceC0959Jf0 interfaceC0959Jf023 = i10 != 0 ? null : interfaceC0959Jf0;
                        if (i11 != 0) {
                            interfaceC0959Jf08 = null;
                        }
                        InterfaceC0959Jf0 interfaceC0959Jf024 = i12 != 0 ? null : interfaceC0959Jf03;
                        InterfaceC0959Jf0 interfaceC0959Jf025 = i13 != 0 ? null : interfaceC0959Jf04;
                        InterfaceC0959Jf0 interfaceC0959Jf026 = i14 != 0 ? null : interfaceC0959Jf07;
                        boolean z15 = i16 != 0 ? false : z3;
                        InterfaceC2376Wv2 interfaceC2376Wv24 = i17 != 0 ? C7363sb1.o0 : interfaceC2376Wv2;
                        C6013nC0 c6013nC04 = i18 != 0 ? C6013nC0.g : c6013nC0;
                        C5513lC0 c5513lC04 = i19 != 0 ? C5513lC0.g : c5513lC0;
                        boolean z16 = i20 != 0 ? false : z4;
                        int i32 = z16 ? 1 : Reader.READ_DONE;
                        int i33 = i15 & (-234881025);
                        int i34 = i21 != 0 ? 1 : i2;
                        if ((i6 & 1048576) != 0) {
                            C5165jo1 c5165jo1 = C5165jo1.a;
                            interfaceC5352kY12 = AbstractC6352oY1.a(3, to);
                            i22 &= -15;
                        } else {
                            interfaceC5352kY12 = interfaceC5352kY1;
                        }
                        if ((i6 & 2097152) != 0) {
                            C5165jo1 c5165jo12 = C5165jo1.a;
                            i22 &= -113;
                            interfaceC0959Jf09 = interfaceC0959Jf025;
                            interfaceC0959Jf010 = interfaceC0959Jf026;
                            i23 = i33;
                            c2895ak22 = C5165jo1.d((C4547hL) to.l(AbstractC4798iL.a), to);
                        } else {
                            c2895ak22 = c2895ak2;
                            interfaceC0959Jf09 = interfaceC0959Jf025;
                            interfaceC0959Jf010 = interfaceC0959Jf026;
                            i23 = i33;
                        }
                        z5 = z15;
                        interfaceC0959Jf011 = interfaceC0959Jf024;
                        interfaceC2376Wv22 = interfaceC2376Wv24;
                        c6013nC02 = c6013nC04;
                        interfaceC0216Cb12 = interfaceC0216Cb14;
                        c6655pl23 = c6655pl22;
                        interfaceC0959Jf012 = interfaceC0959Jf08;
                        z6 = z13;
                        interfaceC0959Jf013 = null;
                        interfaceC0959Jf014 = null;
                        z7 = z14;
                        interfaceC0959Jf015 = interfaceC0959Jf023;
                        i24 = i34;
                        c5513lC02 = c5513lC04;
                        z8 = z16;
                        i25 = i32;
                        interfaceC5352kY13 = interfaceC5352kY12;
                    } else {
                        to.V();
                        if ((i6 & 32) != 0) {
                            i29 &= -458753;
                        }
                        i23 = (-234881025) & i15;
                        if ((i6 & 1048576) != 0) {
                            i22 &= -15;
                        }
                        if ((i6 & 2097152) != 0) {
                            i22 &= -113;
                        }
                        interfaceC0216Cb12 = interfaceC0216Cb1;
                        z6 = z;
                        z7 = z2;
                        interfaceC0959Jf015 = interfaceC0959Jf0;
                        interfaceC0959Jf011 = interfaceC0959Jf03;
                        interfaceC0959Jf09 = interfaceC0959Jf04;
                        interfaceC0959Jf013 = interfaceC0959Jf05;
                        interfaceC0959Jf014 = interfaceC0959Jf06;
                        interfaceC0959Jf010 = interfaceC0959Jf07;
                        z5 = z3;
                        interfaceC2376Wv22 = interfaceC2376Wv2;
                        c6013nC02 = c6013nC0;
                        c5513lC02 = c5513lC0;
                        z8 = z4;
                        i25 = i;
                        i24 = i2;
                        interfaceC5352kY13 = interfaceC5352kY1;
                        c2895ak22 = c2895ak2;
                        c6655pl23 = c6655pl22;
                        interfaceC0959Jf012 = interfaceC0959Jf08;
                    }
                    to.s();
                    to.b0(1359254443);
                    if (!JZ2.i()) {
                        AbstractC7165ro1.a(str, interfaceC0543Ff0, interfaceC0216Cb12, z6, z7, c6655pl23, interfaceC0959Jf015, interfaceC0959Jf012, interfaceC0959Jf011, interfaceC0959Jf09, interfaceC0959Jf013, interfaceC0959Jf014, interfaceC0959Jf010, z5, interfaceC2376Wv22, c6013nC02, c5513lC02, z8, i25, i24, null, interfaceC5352kY13, c2895ak22, to, i29 & 2147483646, i23 & 2147483646, (i22 << 3) & 1008);
                        to.r(false);
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C5528lG(str, interfaceC0543Ff0, interfaceC0216Cb12, z6, z7, c6655pl23, interfaceC0959Jf015, interfaceC0959Jf012, interfaceC0959Jf011, interfaceC0959Jf09, interfaceC0959Jf013, interfaceC0959Jf014, interfaceC0959Jf010, z5, interfaceC2376Wv22, c6013nC02, c5513lC02, z8, i25, i24, interfaceC5352kY13, c2895ak22, i3, i4, i5, i6, 0);
                            return;
                        }
                        return;
                    }
                    to.r(false);
                    int i35 = i23 << 3;
                    AbstractC0266Co.a(str, interfaceC0543Ff0, interfaceC0216Cb12, z6, z7, C6655pl2.a(C7562tO2.M(15.0f, C3370ce0.U, 0.0f), z6 ? AbstractC2772aG.d() : AbstractC2772aG.e(), 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c6013nC02, c5513lC02, z8, i25, i24, interfaceC2376Wv22, null, null, new L62(AbstractC2772aG.c()), AbstractC1416Np2.o(-1814044095, to, new C5778mG(str, interfaceC0959Jf015, interfaceC0959Jf012, interfaceC0959Jf011, interfaceC0959Jf09, interfaceC0959Jf013, interfaceC0959Jf014, interfaceC0959Jf010, z5, z8)), to, (i29 & 65534) | (i35 & 3670016) | (i35 & 29360128) | (i35 & 234881024), ((i23 >> 9) & 112) | ((i23 >> 27) & 14) | 196608, 12288);
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    z9 = z6;
                    z10 = z7;
                    c6655pl24 = c6655pl23;
                    interfaceC0959Jf016 = interfaceC0959Jf015;
                    interfaceC0959Jf017 = interfaceC0959Jf012;
                    interfaceC0959Jf018 = interfaceC0959Jf011;
                    interfaceC0959Jf019 = interfaceC0959Jf09;
                    interfaceC0959Jf020 = interfaceC0959Jf013;
                    interfaceC0959Jf021 = interfaceC0959Jf014;
                    interfaceC0959Jf022 = interfaceC0959Jf010;
                    z11 = z5;
                    interfaceC2376Wv23 = interfaceC2376Wv22;
                    c6013nC03 = c6013nC02;
                    c5513lC03 = c5513lC02;
                    z12 = z8;
                    i26 = i25;
                    i27 = i24;
                    interfaceC5352kY14 = interfaceC5352kY13;
                    c2895ak23 = c2895ak22;
                }
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C5528lG(str, interfaceC0543Ff0, interfaceC0216Cb13, z9, z10, c6655pl24, interfaceC0959Jf016, interfaceC0959Jf017, interfaceC0959Jf018, interfaceC0959Jf019, interfaceC0959Jf020, interfaceC0959Jf021, interfaceC0959Jf022, z11, interfaceC2376Wv23, c6013nC03, c5513lC03, z12, i26, i27, interfaceC5352kY14, c2895ak23, i3, i4, i5, i6, 1);
                    return;
                }
                return;
            }
            i9 = i6 & 16;
            if (i9 != 0) {
            }
            if ((i3 & 458752) == 0) {
            }
            i10 = i6 & 64;
            if (i10 != 0) {
            }
            i11 = i6 & 128;
            if (i11 != 0) {
            }
            i12 = i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
            if (i12 != 0) {
            }
            i13 = i6 & 512;
            if (i13 != 0) {
            }
            int i312 = i4 | 54;
            i14 = i6 & 4096;
            if (i14 != 0) {
            }
            i16 = i6 & 8192;
            if (i16 != 0) {
            }
            i17 = i6 & 16384;
            if (i17 != 0) {
            }
            i18 = i6 & 32768;
            if (i18 != 0) {
            }
            i19 = i6 & 65536;
            if (i19 != 0) {
            }
            i20 = i6 & 131072;
            if (i20 != 0) {
            }
            if ((i4 & 234881024) == 0) {
            }
            i21 = i6 & 524288;
            if (i21 != 0) {
            }
            if ((i5 & 14) == 0) {
            }
            if ((i5 & 112) == 0) {
            }
            if ((i29 & 1533916891) != 306783378) {
            }
            to.X();
            if ((i3 & 1) != 0) {
            }
            if (i30 != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            if ((i6 & 32) != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            if (i18 != 0) {
            }
            if (i19 != 0) {
            }
            if (i20 != 0) {
            }
            if (z16) {
            }
            int i332 = i15 & (-234881025);
            if (i21 != 0) {
            }
            if ((i6 & 1048576) != 0) {
            }
            if ((i6 & 2097152) != 0) {
            }
            z5 = z15;
            interfaceC0959Jf011 = interfaceC0959Jf024;
            interfaceC2376Wv22 = interfaceC2376Wv24;
            c6013nC02 = c6013nC04;
            interfaceC0216Cb12 = interfaceC0216Cb14;
            c6655pl23 = c6655pl22;
            interfaceC0959Jf012 = interfaceC0959Jf08;
            z6 = z13;
            interfaceC0959Jf013 = null;
            interfaceC0959Jf014 = null;
            z7 = z14;
            interfaceC0959Jf015 = interfaceC0959Jf023;
            i24 = i34;
            c5513lC02 = c5513lC04;
            z8 = z16;
            i25 = i32;
            interfaceC5352kY13 = interfaceC5352kY12;
            to.s();
            to.b0(1359254443);
            if (!JZ2.i()) {
            }
        }
        i8 = i6 & 8;
        if (i8 == 0) {
        }
        i9 = i6 & 16;
        if (i9 != 0) {
        }
        if ((i3 & 458752) == 0) {
        }
        i10 = i6 & 64;
        if (i10 != 0) {
        }
        i11 = i6 & 128;
        if (i11 != 0) {
        }
        i12 = i6 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        if (i12 != 0) {
        }
        i13 = i6 & 512;
        if (i13 != 0) {
        }
        int i3122 = i4 | 54;
        i14 = i6 & 4096;
        if (i14 != 0) {
        }
        i16 = i6 & 8192;
        if (i16 != 0) {
        }
        i17 = i6 & 16384;
        if (i17 != 0) {
        }
        i18 = i6 & 32768;
        if (i18 != 0) {
        }
        i19 = i6 & 65536;
        if (i19 != 0) {
        }
        i20 = i6 & 131072;
        if (i20 != 0) {
        }
        if ((i4 & 234881024) == 0) {
        }
        i21 = i6 & 524288;
        if (i21 != 0) {
        }
        if ((i5 & 14) == 0) {
        }
        if ((i5 & 112) == 0) {
        }
        if ((i29 & 1533916891) != 306783378) {
        }
        to.X();
        if ((i3 & 1) != 0) {
        }
        if (i30 != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        if ((i6 & 32) != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        if (i18 != 0) {
        }
        if (i19 != 0) {
        }
        if (i20 != 0) {
        }
        if (z16) {
        }
        int i3322 = i15 & (-234881025);
        if (i21 != 0) {
        }
        if ((i6 & 1048576) != 0) {
        }
        if ((i6 & 2097152) != 0) {
        }
        z5 = z15;
        interfaceC0959Jf011 = interfaceC0959Jf024;
        interfaceC2376Wv22 = interfaceC2376Wv24;
        c6013nC02 = c6013nC04;
        interfaceC0216Cb12 = interfaceC0216Cb14;
        c6655pl23 = c6655pl22;
        interfaceC0959Jf012 = interfaceC0959Jf08;
        z6 = z13;
        interfaceC0959Jf013 = null;
        interfaceC0959Jf014 = null;
        z7 = z14;
        interfaceC0959Jf015 = interfaceC0959Jf023;
        i24 = i34;
        c5513lC02 = c5513lC04;
        z8 = z16;
        i25 = i32;
        interfaceC5352kY13 = interfaceC5352kY12;
        to.s();
        to.b0(1359254443);
        if (!JZ2.i()) {
        }
    }

    public static final void j(boolean z, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, InterfaceC0959Jf0 interfaceC0959Jf08, boolean z2, boolean z3, TO to, int i, int i2) {
        int i3;
        int i4;
        boolean z4;
        C2657Zo c2657Zo;
        long e;
        to.d0(1179572243);
        if ((i & 14) == 0) {
            i3 = (to.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.i(interfaceC0959Jf02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.i(interfaceC0959Jf03) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.i(interfaceC0959Jf04) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= to.i(interfaceC0959Jf05) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i3 |= to.i(interfaceC0959Jf06) ? 1048576 : 524288;
        }
        if ((i & 29360128) == 0) {
            i3 |= to.i(interfaceC0959Jf07) ? 8388608 : 4194304;
        }
        if ((i & 234881024) == 0) {
            i3 |= to.i(interfaceC0959Jf08) ? 67108864 : 33554432;
        }
        if ((i & 1879048192) == 0) {
            i3 |= to.h(z2) ? 536870912 : 268435456;
        }
        if ((i2 & 14) == 0) {
            i4 = i2 | (to.h(z3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 1533916891) == 306783378 && (i4 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z5 = to.a instanceof InterfaceC1693Qh;
            if (!z5) {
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
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            to.b0(-348835184);
            C2657Zo c2657Zo2 = C7363sb1.O;
            if (interfaceC0959Jf02 != null) {
                float f = 6;
                InterfaceC0216Cb1 q = a.q(c9113zb1, f, 0.0f, f, 8, 2);
                I61 e2 = AbstractC5426kr.e(c2657Zo2, false);
                int i6 = to.P;
                c2657Zo = c2657Zo2;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, q);
                if (!z5) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                z4 = z5;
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
                AbstractC8466x03.a(AbstractC4244g8.e(AbstractC2772aG.e(), AbstractC6072nR.a), AbstractC1416Np2.o(-1658914084, to, new A8(interfaceC0959Jf02, 3)), to, 56);
                to.r(true);
            } else {
                z4 = z5;
                c2657Zo = c2657Zo2;
            }
            to.r(false);
            InterfaceC0216Cb1 n3 = a.n(androidx.compose.ui.draw.a.b(d.h(d.d(c9113zb1, 1.0f), 52, 0.0f, 2), new C7027rG(EnumC6528pG.S, 18, z2)), (interfaceC0959Jf04 == null && interfaceC0959Jf05 == null) ? 16 : 8, z3 ? 0 : 14);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i7 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, n3);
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
            YQ2.c(to, c6060nO, b);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            boolean z6 = z4;
            C2657Zo c2657Zo3 = c2657Zo;
            AbstractC8466x03.a(AbstractC4244g8.e(AbstractC2772aG.e(), AbstractC6072nR.a), AbstractC1416Np2.o(1913026233, to, new C4025fG(interfaceC0959Jf04, interfaceC0959Jf06, interfaceC0959Jf05, interfaceC0959Jf07, z, interfaceC0959Jf03, interfaceC0959Jf0)), to, 56);
            to.r(true);
            to.b0(-348777095);
            if (interfaceC0959Jf08 != null) {
                float f2 = 6;
                InterfaceC0216Cb1 q2 = a.q(c9113zb1, f2, f2, f2, 0.0f, 8);
                I61 e3 = AbstractC5426kr.e(c2657Zo3, false);
                int i8 = to.P;
                InterfaceC3431ct1 n5 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, q2);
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
                YQ2.c(to, c6060nO, e3);
                YQ2.c(to, c6060nO2, n5);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h4);
                C6655pl2 M = C7562tO2.M(13.0f, C3370ce0.U, 0.0f);
                if (z2) {
                    C1589Ph.a.a();
                    e = C1589Ph.c().o;
                } else {
                    e = AbstractC2772aG.e();
                }
                AbstractC2020Tk2.a(C6655pl2.a(M, e, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), AbstractC1416Np2.o(779918068, to, new A8(interfaceC0959Jf08, 7)), to, 48);
                to.r(true);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4276gG(z, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC0959Jf03, interfaceC0959Jf04, interfaceC0959Jf05, interfaceC0959Jf06, interfaceC0959Jf07, interfaceC0959Jf08, z2, z3, i, i2);
        }
    }
}
