package defpackage;

import androidx.compose.foundation.a;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class HR2 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, long j, float f, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, TO to, int i, int i2) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        float f2;
        InterfaceC8669xp1 interfaceC8669xp12;
        float f3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        float f4;
        InterfaceC8669xp1 c9169zp1;
        float f5;
        int i4;
        to.d0(-1213987766);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i & 14) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                f2 = f;
                if (to.d(f2)) {
                    i4 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    i3 |= i4;
                }
            } else {
                f2 = f;
            }
            i4 = 128;
            i3 |= i4;
        } else {
            f2 = f;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            interfaceC8669xp12 = interfaceC8669xp1;
            i3 |= to.g(interfaceC8669xp12) ? 2048 : 1024;
            if ((57344 & i) == 0) {
                i3 |= to.i(c5802mM) ? 16384 : 8192;
            }
            if ((46731 & i3) == 9346 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i5 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if ((i2 & 4) == 0) {
                        C1589Ph.a.a();
                        f3 = 24 * C1589Ph.b().O;
                        i3 &= -897;
                    } else {
                        f3 = f2;
                    }
                    if (i6 == 0) {
                        float f6 = X51.d;
                        interfaceC0216Cb13 = interfaceC0216Cb14;
                        f4 = f3;
                        c9169zp1 = new C9169zp1(f6, f6, f6, f6);
                        to.s();
                        int i7 = i3 << 9;
                        b(interfaceC0216Cb13, null, AbstractC6304oM1.b(f4), 0L, null, 0.0f, c9169zp1, c5802mM, to, (i3 & 14) | (3670016 & i7) | (i7 & 29360128), 58);
                        interfaceC0216Cb12 = interfaceC0216Cb13;
                        f5 = f4;
                        interfaceC8669xp12 = c9169zp1;
                    } else {
                        interfaceC0216Cb13 = interfaceC0216Cb14;
                        f4 = f3;
                    }
                } else {
                    to.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    f4 = f2;
                }
                c9169zp1 = interfaceC8669xp12;
                to.s();
                int i72 = i3 << 9;
                b(interfaceC0216Cb13, null, AbstractC6304oM1.b(f4), 0L, null, 0.0f, c9169zp1, c5802mM, to, (i3 & 14) | (3670016 & i72) | (i72 & 29360128), 58);
                interfaceC0216Cb12 = interfaceC0216Cb13;
                f5 = f4;
                interfaceC8669xp12 = c9169zp1;
            } else {
                to.V();
                f5 = f2;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C1016Jt1(interfaceC0216Cb12, j, f5, interfaceC8669xp12, c5802mM, i, i2);
                return;
            }
            return;
        }
        interfaceC8669xp12 = interfaceC8669xp1;
        if ((57344 & i) == 0) {
        }
        if ((46731 & i3) == 9346) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i5 == 0) {
        }
        if ((i2 & 4) == 0) {
        }
        if (i6 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC5352kY1 interfaceC5352kY1, long j, ZK zk, float f, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        InterfaceC5352kY1 interfaceC5352kY12;
        long j2;
        ZK zk2;
        int i4;
        float f2;
        int i5;
        int i6;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC8669xp1 c9169zp1;
        float f3;
        Object Q;
        float f4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC5352kY1 interfaceC5352kY13;
        ZK zk3;
        long j3;
        float f5;
        InterfaceC8669xp1 interfaceC8669xp12;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        int i7;
        int i8;
        to.d0(-686180218);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i3 |= to.i(interfaceC0439Ef02) ? 32 : 16;
            if ((i & 896) != 0) {
                if ((i2 & 4) == 0) {
                    interfaceC5352kY12 = interfaceC5352kY1;
                    if (to.g(interfaceC5352kY12)) {
                        i8 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        i3 |= i8;
                    }
                } else {
                    interfaceC5352kY12 = interfaceC5352kY1;
                }
                i8 = 128;
                i3 |= i8;
            } else {
                interfaceC5352kY12 = interfaceC5352kY1;
            }
            if ((i & 7168) != 0) {
                j2 = j;
                i3 |= ((i2 & 8) == 0 && to.f(j2)) ? 2048 : 1024;
            } else {
                j2 = j;
            }
            if ((57344 & i) != 0) {
                if ((i2 & 16) == 0) {
                    zk2 = zk;
                    if (to.g(zk2)) {
                        i7 = 16384;
                        i3 |= i7;
                    }
                } else {
                    zk2 = zk;
                }
                i7 = 8192;
                i3 |= i7;
            } else {
                zk2 = zk;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((458752 & i) == 0) {
                f2 = f;
                i3 |= to.d(f2) ? 131072 : 65536;
                i5 = i2 & 64;
                if (i5 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    i3 |= to.g(interfaceC8669xp1) ? 1048576 : 524288;
                }
                if ((i & 29360128) == 0) {
                    i3 |= to.i(c5802mM) ? 8388608 : 4194304;
                }
                if ((i3 & 23967451) == 4793490 || !to.F()) {
                    to.X();
                    i6 = i & 1;
                    interfaceC0216Cb12 = C9113zb1.b;
                    if (i6 != 0 || to.D()) {
                        interfaceC0216Cb13 = i9 != 0 ? interfaceC0216Cb12 : interfaceC0216Cb1;
                        if (i10 != 0) {
                            interfaceC0439Ef02 = null;
                        }
                        if ((i2 & 4) != 0) {
                            C1589Ph c1589Ph = C1589Ph.a;
                            if (C1589Ph.d() == Y51.U) {
                                c1589Ph.a();
                                f3 = ((LZ) BU2.g(new LZ(C1589Ph.b().O * 34), new LZ(20))).N;
                            } else {
                                c1589Ph.a();
                                f3 = C1589Ph.b().O * 24;
                            }
                            i3 &= -897;
                            interfaceC5352kY12 = AbstractC6304oM1.b(f3);
                        }
                        if ((i2 & 8) != 0) {
                            C1589Ph.a.a();
                            j2 = C1589Ph.c().h;
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            C1589Ph.a.a();
                            zk2 = new ZK(C1589Ph.c().j);
                            i3 &= -57345;
                        }
                        if (i4 != 0) {
                            f2 = 2;
                        }
                        if (i5 != 0) {
                            float f6 = X51.d;
                            c9169zp1 = new C9169zp1(f6, f6, f6, f6);
                            to.s();
                            to.b0(-1425250550);
                            Q = to.Q();
                            if (Q == OO.a) {
                                Q = AbstractC6454oy.b(to);
                            }
                            C7121rd1 c7121rd1 = (C7121rd1) Q;
                            to.r(false);
                            InterfaceC1367Nd1 b = HT2.b(c7121rd1, to);
                            InterfaceC0216Cb1 b2 = AbstractC5353kY2.b(interfaceC0216Cb13, ((Number) AbstractC1881Sc.b((interfaceC0439Ef02 == null && ((Boolean) b.getValue()).booleanValue()) ? 0.985f : 1.0f, null, "cardPress", to, 3072, 22).getValue()).floatValue());
                            C1589Ph c1589Ph2 = C1589Ph.a;
                            Y51 d = C1589Ph.d();
                            O31 c = C1589Ph.c();
                            InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb13;
                            if (C1589Ph.d() != Y51.U) {
                                c1589Ph2.a();
                                f4 = ((LZ) BU2.g(new LZ(C1589Ph.b().O * 34), new LZ(20))).N;
                            } else {
                                c1589Ph2.a();
                                f4 = C1589Ph.b().O * 24;
                            }
                            InterfaceC0216Cb1 b3 = OS2.b(b2, interfaceC5352kY12, j2, zk2, f2, d, c, f4, interfaceC0439Ef02 == null && ((Boolean) b.getValue()).booleanValue());
                            if (interfaceC0439Ef02 != null) {
                                interfaceC0216Cb12 = a.d(interfaceC0216Cb12, c7121rd1, null, false, null, null, interfaceC0439Ef02, 28);
                            }
                            InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(b3.k(interfaceC0216Cb12), c9169zp1);
                            int i11 = (i3 >> 12) & 7168;
                            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                            int i12 = to.P;
                            InterfaceC3431ct1 n = to.n();
                            InterfaceC0216Cb1 h = CP0.h(to, l);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo0 = JO.b;
                            InterfaceC8669xp1 interfaceC8669xp13 = c9169zp1;
                            if (to.a instanceof InterfaceC1693Qh) {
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
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                                AbstractC4244g8.n(i12, to, i12, c6060nO);
                            }
                            YQ2.c(to, JO.d, h);
                            c5802mM.i(C7797uL.a, to, Integer.valueOf(((i11 >> 6) & 112) | 6));
                            to.r(true);
                            interfaceC0439Ef03 = interfaceC0439Ef02;
                            interfaceC5352kY13 = interfaceC5352kY12;
                            zk3 = zk2;
                            j3 = j2;
                            f5 = f2;
                            interfaceC8669xp12 = interfaceC8669xp13;
                            interfaceC0216Cb14 = interfaceC0216Cb15;
                        }
                    } else {
                        to.V();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        interfaceC0216Cb13 = interfaceC0216Cb1;
                    }
                    c9169zp1 = interfaceC8669xp1;
                    to.s();
                    to.b0(-1425250550);
                    Q = to.Q();
                    if (Q == OO.a) {
                    }
                    C7121rd1 c7121rd12 = (C7121rd1) Q;
                    to.r(false);
                    InterfaceC1367Nd1 b4 = HT2.b(c7121rd12, to);
                    InterfaceC0216Cb1 b22 = AbstractC5353kY2.b(interfaceC0216Cb13, ((Number) AbstractC1881Sc.b((interfaceC0439Ef02 == null && ((Boolean) b4.getValue()).booleanValue()) ? 0.985f : 1.0f, null, "cardPress", to, 3072, 22).getValue()).floatValue());
                    C1589Ph c1589Ph22 = C1589Ph.a;
                    Y51 d2 = C1589Ph.d();
                    O31 c2 = C1589Ph.c();
                    InterfaceC0216Cb1 interfaceC0216Cb152 = interfaceC0216Cb13;
                    if (C1589Ph.d() != Y51.U) {
                    }
                    InterfaceC0216Cb1 b32 = OS2.b(b22, interfaceC5352kY12, j2, zk2, f2, d2, c2, f4, interfaceC0439Ef02 == null && ((Boolean) b4.getValue()).booleanValue());
                    if (interfaceC0439Ef02 != null) {
                    }
                    InterfaceC0216Cb1 l2 = androidx.compose.foundation.layout.a.l(b32.k(interfaceC0216Cb12), c9169zp1);
                    int i112 = (i3 >> 12) & 7168;
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i122 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, l2);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    InterfaceC8669xp1 interfaceC8669xp132 = c9169zp1;
                    if (to.a instanceof InterfaceC1693Qh) {
                    }
                } else {
                    to.V();
                    interfaceC0216Cb14 = interfaceC0216Cb1;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    interfaceC5352kY13 = interfaceC5352kY12;
                    zk3 = zk2;
                    j3 = j2;
                    f5 = f2;
                    interfaceC8669xp12 = interfaceC8669xp1;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C1398Nl0(interfaceC0216Cb14, interfaceC0439Ef03, interfaceC5352kY13, j3, zk3, f5, interfaceC8669xp12, c5802mM, i, i2);
                    return;
                }
                return;
            }
            f2 = f;
            i5 = i2 & 64;
            if (i5 != 0) {
            }
            if ((i & 29360128) == 0) {
            }
            if ((i3 & 23967451) == 4793490) {
            }
            to.X();
            i6 = i & 1;
            interfaceC0216Cb12 = C9113zb1.b;
            if (i6 != 0) {
            }
            if (i9 != 0) {
            }
            if (i10 != 0) {
            }
            if ((i2 & 4) != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            c9169zp1 = interfaceC8669xp1;
            to.s();
            to.b0(-1425250550);
            Q = to.Q();
            if (Q == OO.a) {
            }
            C7121rd1 c7121rd122 = (C7121rd1) Q;
            to.r(false);
            InterfaceC1367Nd1 b42 = HT2.b(c7121rd122, to);
            InterfaceC0216Cb1 b222 = AbstractC5353kY2.b(interfaceC0216Cb13, ((Number) AbstractC1881Sc.b((interfaceC0439Ef02 == null && ((Boolean) b42.getValue()).booleanValue()) ? 0.985f : 1.0f, null, "cardPress", to, 3072, 22).getValue()).floatValue());
            C1589Ph c1589Ph222 = C1589Ph.a;
            Y51 d22 = C1589Ph.d();
            O31 c22 = C1589Ph.c();
            InterfaceC0216Cb1 interfaceC0216Cb1522 = interfaceC0216Cb13;
            if (C1589Ph.d() != Y51.U) {
            }
            InterfaceC0216Cb1 b322 = OS2.b(b222, interfaceC5352kY12, j2, zk2, f2, d22, c22, f4, interfaceC0439Ef02 == null && ((Boolean) b42.getValue()).booleanValue());
            if (interfaceC0439Ef02 != null) {
            }
            InterfaceC0216Cb1 l22 = androidx.compose.foundation.layout.a.l(b322.k(interfaceC0216Cb12), c9169zp1);
            int i1122 = (i3 >> 12) & 7168;
            C7547tL a22 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i1222 = to.P;
            InterfaceC3431ct1 n22 = to.n();
            InterfaceC0216Cb1 h22 = CP0.h(to, l22);
            KO.f.getClass();
            C0995Jo0 c0995Jo022 = JO.b;
            InterfaceC8669xp1 interfaceC8669xp1322 = c9169zp1;
            if (to.a instanceof InterfaceC1693Qh) {
            }
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        if ((i & 896) != 0) {
        }
        if ((i & 7168) != 0) {
        }
        if ((57344 & i) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        f2 = f;
        i5 = i2 & 64;
        if (i5 != 0) {
        }
        if ((i & 29360128) == 0) {
        }
        if ((i3 & 23967451) == 4793490) {
        }
        to.X();
        i6 = i & 1;
        interfaceC0216Cb12 = C9113zb1.b;
        if (i6 != 0) {
        }
        if (i9 != 0) {
        }
        if (i10 != 0) {
        }
        if ((i2 & 4) != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        c9169zp1 = interfaceC8669xp1;
        to.s();
        to.b0(-1425250550);
        Q = to.Q();
        if (Q == OO.a) {
        }
        C7121rd1 c7121rd1222 = (C7121rd1) Q;
        to.r(false);
        InterfaceC1367Nd1 b422 = HT2.b(c7121rd1222, to);
        InterfaceC0216Cb1 b2222 = AbstractC5353kY2.b(interfaceC0216Cb13, ((Number) AbstractC1881Sc.b((interfaceC0439Ef02 == null && ((Boolean) b422.getValue()).booleanValue()) ? 0.985f : 1.0f, null, "cardPress", to, 3072, 22).getValue()).floatValue());
        C1589Ph c1589Ph2222 = C1589Ph.a;
        Y51 d222 = C1589Ph.d();
        O31 c222 = C1589Ph.c();
        InterfaceC0216Cb1 interfaceC0216Cb15222 = interfaceC0216Cb13;
        if (C1589Ph.d() != Y51.U) {
        }
        InterfaceC0216Cb1 b3222 = OS2.b(b2222, interfaceC5352kY12, j2, zk2, f2, d222, c222, f4, interfaceC0439Ef02 == null && ((Boolean) b422.getValue()).booleanValue());
        if (interfaceC0439Ef02 != null) {
        }
        InterfaceC0216Cb1 l222 = androidx.compose.foundation.layout.a.l(b3222.k(interfaceC0216Cb12), c9169zp1);
        int i11222 = (i3 >> 12) & 7168;
        C7547tL a222 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i12222 = to.P;
        InterfaceC3431ct1 n222 = to.n();
        InterfaceC0216Cb1 h222 = CP0.h(to, l222);
        KO.f.getClass();
        C0995Jo0 c0995Jo0222 = JO.b;
        InterfaceC8669xp1 interfaceC8669xp13222 = c9169zp1;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final void c(E7 e7, OA1 oa1) {
        boolean a = AbstractC2827aT2.a(oa1);
        C7726u30 c7726u30 = (C7726u30) e7.N;
        C7726u30 c7726u302 = (C7726u30) e7.P;
        if (a) {
            AbstractC6140ni.t((EU[]) c7726u302.e, null);
            c7726u302.d = 0;
            AbstractC6140ni.t((EU[]) c7726u30.e, null);
            c7726u30.d = 0;
            e7.O = 0L;
        }
        boolean c = AbstractC2827aT2.c(oa1);
        long j = oa1.b;
        if (!c) {
            List list = oa1.k;
            if (list == null) {
                list = H30.N;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C7410sn0 c7410sn0 = (C7410sn0) list.get(i);
                long j2 = c7410sn0.a;
                long j3 = c7410sn0.c;
                c7726u302.a(C7891ui1.e(j3), j2);
                c7726u30.a(C7891ui1.f(j3), j2);
            }
            long j4 = oa1.l;
            c7726u302.a(C7891ui1.e(j4), j);
            c7726u30.a(C7891ui1.f(j4), j);
        }
        if (AbstractC2827aT2.c(oa1) && j - e7.O > 40) {
            AbstractC6140ni.t((EU[]) c7726u302.e, null);
            c7726u302.d = 0;
            AbstractC6140ni.t((EU[]) c7726u30.e, null);
            c7726u30.d = 0;
            e7.O = 0L;
        }
        e7.O = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [H30] */
    public static C3629dg0 d(String str) {
        Object rk1;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        ?? arrayList;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject("photos")) == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Long l = AbstractC2292Wa2.l(next);
            if (l != null && (optJSONObject2 = optJSONObject.optJSONObject(next)) != null) {
                JSONArray optJSONArray = optJSONObject2.optJSONArray("p");
                long optLong = optJSONObject2.optLong("m");
                String optString = optJSONObject2.optString("s");
                if (optJSONArray == null) {
                    arrayList = H30.N;
                } else {
                    C9204zy0 v = BU2.v(0, optJSONArray.length());
                    ArrayList arrayList2 = new ArrayList(UK.t(v, 10));
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        arrayList2.add(optJSONArray.optString(it.a()));
                    }
                    arrayList = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (!AbstractC2396Xa2.p((String) next2)) {
                            arrayList.add(next2);
                        }
                    }
                }
                hashMap.put(l, new C3879eg0(optLong, optString, arrayList));
            }
        }
        return new C3629dg0(jSONObject.optString("model"), hashMap);
    }

    public static final float e(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f = 0.0f;
        for (int i = 0; i < length; i++) {
            f += fArr[i] * fArr2[i];
        }
        return f;
    }

    public static String f(C3629dg0 c3629dg0) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put("model", c3629dg0.a);
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : c3629dg0.b.entrySet()) {
            long longValue = ((Number) entry.getKey()).longValue();
            C3879eg0 c3879eg0 = (C3879eg0) entry.getValue();
            String valueOf = String.valueOf(longValue);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("m", c3879eg0.a);
            jSONObject3.put("s", c3879eg0.b);
            List list = c3879eg0.c;
            if (!list.isEmpty()) {
                jSONObject3.put("p", new JSONArray((Collection) list));
            }
            jSONObject2.put(valueOf, jSONObject3);
        }
        jSONObject.put("photos", jSONObject2);
        return jSONObject.toString();
    }

    public static String g(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            N80 n80 = (N80) it.next();
            String str = n80.a;
            long j = 0;
            while (n80.d.iterator().hasNext()) {
                j += Arrays.hashCode((float[]) r1.next());
            }
            arrayList2.add(str + ":" + j);
        }
        long hashCode = SK.R(SK.j0(arrayList2), ",", null, null, null, 62).hashCode() & 4294967295L;
        AbstractC5857mZ2.a(36);
        return Long.toString(hashCode, 36);
    }

    public static final C0912It1 h(EnumC0392Dt1 enumC0392Dt1) {
        C1854Rv0 c1854Rv0;
        int ordinal = enumC0392Dt1.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                return new C0912It1(AbstractC5216k03.d(4282236555L), AbstractC5216k03.d(4278718990L), AbstractC5216k03.d(4278851346L), AbstractC5216k03.d(4284470950L), "Venom", AX2.a());
            }
            if (ordinal == 3) {
                return new C0912It1(AbstractC5216k03.d(4284190649L), AbstractC5216k03.d(4278717716L), AbstractC5216k03.d(4278915616L), AbstractC5216k03.d(4286563583L), "Jarvis", AZ2.a());
            }
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().k;
            c1589Ph.a();
            long j2 = C1589Ph.c().f;
            long d = AbstractC5216k03.d(4279047204L);
            c1589Ph.a();
            return new C0912It1(j, j2, d, C1589Ph.c().l, "Maya", RP2.d());
        }
        long d2 = AbstractC5216k03.d(4282098646L);
        long d3 = AbstractC5216k03.d(4278850078L);
        long d4 = AbstractC5216k03.d(4279048230L);
        long d5 = AbstractC5216k03.d(4283417591L);
        C1854Rv0 c1854Rv02 = AbstractC6087nU2.a;
        if (c1854Rv02 != null) {
            c1854Rv0 = c1854Rv02;
        } else {
            C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Work", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i = AbstractC8936yt2.a;
            L62 l62 = new L62(ZK.b);
            C0622Fz c0622Fz = new C0622Fz(3, false);
            c0622Fz.l(20.0f, 6.0f);
            c0622Fz.i(-4.0f);
            c0622Fz.j(16.0f, 4.0f);
            c0622Fz.g(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
            c0622Fz.i(-4.0f);
            c0622Fz.g(-1.11f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
            c0622Fz.r(2.0f);
            c0622Fz.j(4.0f, 6.0f);
            c0622Fz.g(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
            c0622Fz.j(2.0f, 19.0f);
            c0622Fz.g(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
            c0622Fz.i(16.0f);
            c0622Fz.g(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
            c0622Fz.j(22.0f, 8.0f);
            c0622Fz.g(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
            c0622Fz.e();
            c0622Fz.l(14.0f, 6.0f);
            c0622Fz.i(-4.0f);
            c0622Fz.j(10.0f, 4.0f);
            c0622Fz.i(4.0f);
            c0622Fz.r(2.0f);
            c0622Fz.e();
            C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
            C1854Rv0 b = c1750Qv0.b();
            AbstractC6087nU2.a = b;
            c1854Rv0 = b;
        }
        return new C0912It1(d2, d3, d4, d5, "Friday", c1854Rv0);
    }

    public static final void i(float[] fArr, float[] fArr2, int i, float[] fArr3) {
        if (i == 0) {
            EX2.d("At least one point must be provided");
            throw null;
        }
        int i2 = 2 >= i ? i - 1 : 2;
        int i3 = i2 + 1;
        float[][] fArr4 = new float[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            fArr4[i4] = new float[i];
        }
        for (int i5 = 0; i5 < i; i5++) {
            fArr4[0][i5] = 1.0f;
            for (int i6 = 1; i6 < i3; i6++) {
                fArr4[i6][i5] = fArr4[i6 - 1][i5] * fArr[i5];
            }
        }
        float[][] fArr5 = new float[i3];
        for (int i7 = 0; i7 < i3; i7++) {
            fArr5[i7] = new float[i];
        }
        float[][] fArr6 = new float[i3];
        for (int i8 = 0; i8 < i3; i8++) {
            fArr6[i8] = new float[i3];
        }
        int i9 = 0;
        while (i9 < i3) {
            float[] fArr7 = fArr5[i9];
            System.arraycopy(fArr4[i9], 0, fArr7, 0, i);
            for (int i10 = 0; i10 < i9; i10++) {
                float[] fArr8 = fArr5[i10];
                float e = e(fArr7, fArr8);
                for (int i11 = 0; i11 < i; i11++) {
                    fArr7[i11] = fArr7[i11] - (fArr8[i11] * e);
                }
            }
            float sqrt = (float) Math.sqrt(e(fArr7, fArr7));
            if (sqrt < 1.0E-6f) {
                sqrt = 1.0E-6f;
            }
            float f = 1.0f / sqrt;
            for (int i12 = 0; i12 < i; i12++) {
                fArr7[i12] = fArr7[i12] * f;
            }
            float[] fArr9 = fArr6[i9];
            int i13 = 0;
            while (i13 < i3) {
                fArr9[i13] = i13 < i9 ? 0.0f : e(fArr7, fArr4[i13]);
                i13++;
            }
            i9++;
        }
        for (int i14 = i2; -1 < i14; i14--) {
            float e2 = e(fArr5[i14], fArr2);
            float[] fArr10 = fArr6[i14];
            int i15 = i14 + 1;
            if (i15 <= i2) {
                int i16 = i2;
                while (true) {
                    e2 -= fArr10[i16] * fArr3[i16];
                    if (i16 != i15) {
                        i16--;
                    }
                }
            }
            fArr3[i14] = e2 / fArr10[i14];
        }
    }
}
