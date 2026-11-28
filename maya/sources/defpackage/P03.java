package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;

/* loaded from: classes.dex */
public abstract class P03 {
    public static C1854Rv0 a;

    /* JADX WARN: Removed duplicated region for block: B:106:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        String str3;
        long j2;
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i5;
        long j3;
        String str4;
        int i6;
        long j4;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0216Cb1 c;
        boolean z;
        String str5;
        long j5;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i7;
        to.d0(-1117438532);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        int i8 = i3 | 384;
        int i9 = i2 & 8;
        if (i9 != 0) {
            i8 = i3 | 3456;
        } else if ((i & 7168) == 0) {
            str3 = str2;
            i8 |= to.g(str3) ? 2048 : 1024;
            if ((57344 & i) != 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i7 = 16384;
                        i8 |= i7;
                    }
                } else {
                    j2 = j;
                }
                i7 = 8192;
                i8 |= i7;
            } else {
                j2 = j;
            }
            i4 = i2 & 32;
            if (i4 == 0) {
                i8 |= 196608;
            } else if ((458752 & i) == 0) {
                interfaceC0439Ef02 = interfaceC0439Ef0;
                i8 |= to.i(interfaceC0439Ef02) ? 131072 : 65536;
                if ((374491 & i8) == 74898 || !to.F()) {
                    to.X();
                    i5 = i & 1;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    if (i5 != 0 || to.D()) {
                        if (i9 != 0) {
                            str3 = null;
                        }
                        if ((i2 & 16) != 0) {
                            C1589Ph.a.a();
                            j3 = C1589Ph.c().q;
                            i8 &= -57345;
                        } else {
                            j3 = j2;
                        }
                        str4 = str3;
                        i6 = i8;
                        j4 = j3;
                        if (i4 != 0) {
                            interfaceC0216Cb12 = c9113zb1;
                            interfaceC0439Ef03 = null;
                        } else {
                            interfaceC0439Ef03 = interfaceC0439Ef02;
                            interfaceC0216Cb12 = c9113zb1;
                        }
                    } else {
                        to.V();
                        if ((i2 & 16) != 0) {
                            i8 &= -57345;
                        }
                        interfaceC0216Cb12 = interfaceC0216Cb1;
                        str4 = str3;
                        i6 = i8;
                        j4 = j2;
                        interfaceC0439Ef03 = interfaceC0439Ef02;
                    }
                    to.s();
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    C6054nM1 b = AbstractC6304oM1.b(C1589Ph.b().O * 14);
                    if (JZ2.i()) {
                        c = JZ2.g(c9113zb1, EnumC6528pG.Q, 18);
                    } else {
                        InterfaceC0216Cb1 f = LZ2.f(c9113zb1, b);
                        c1589Ph.a();
                        InterfaceC0216Cb1 b2 = a.b(f, C1589Ph.c().i, PO2.a);
                        c1589Ph.a();
                        c = BX2.c(1, C1589Ph.c().j, b2, b);
                    }
                    InterfaceC0216Cb1 k = interfaceC0216Cb12.k(c).k(interfaceC0439Ef03 != null ? a.e(c9113zb1, false, null, null, interfaceC0439Ef03, 7) : c9113zb1);
                    float f2 = X51.c;
                    float f3 = X51.b;
                    InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(k, f2, f3);
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
                    int i10 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, n);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    z = to.a instanceof InterfaceC1693Qh;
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
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to, c6060nO, b3);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n2);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to, i10, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    int i11 = i6 >> 3;
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 16), j4, to, (i6 & 14) | 432 | (i11 & 7168), 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, f3));
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i12 = to.P;
                    InterfaceC3431ct1 n3 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, c6060nO, a2);
                    YQ2.c(to, c6060nO2, n3);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to, i12, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    c1589Ph.a();
                    InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                    AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, I, to, i11 & 14, 3072, 57338);
                    to.b0(-1844344795);
                    if (str4 != null) {
                        C6655pl2 D = C1779Rc1.D();
                        c1589Ph.a();
                        AbstractC2020Tk2.b(str4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D, to, (i6 >> 9) & 14, 3072, 57338);
                    }
                    AbstractC8232w42.k(to, false, true, true);
                    str5 = str4;
                    j5 = j4;
                    interfaceC0439Ef02 = interfaceC0439Ef03;
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                } else {
                    to.V();
                    interfaceC0216Cb13 = interfaceC0216Cb1;
                    j5 = j2;
                    str5 = str3;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new Q31(c1854Rv0, str, interfaceC0216Cb13, str5, j5, interfaceC0439Ef02, i, i2);
                    return;
                }
                return;
            }
            interfaceC0439Ef02 = interfaceC0439Ef0;
            if ((374491 & i8) == 74898) {
            }
            to.X();
            i5 = i & 1;
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i5 != 0) {
            }
            if (i9 != 0) {
            }
            if ((i2 & 16) != 0) {
            }
            str4 = str3;
            i6 = i8;
            j4 = j3;
            if (i4 != 0) {
            }
            to.s();
            C1589Ph c1589Ph2 = C1589Ph.a;
            c1589Ph2.a();
            C6054nM1 b4 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
            if (JZ2.i()) {
            }
            InterfaceC0216Cb1 k2 = interfaceC0216Cb12.k(c).k(interfaceC0439Ef03 != null ? a.e(c9113zb12, false, null, null, interfaceC0439Ef03, 7) : c9113zb12);
            float f22 = X51.c;
            float f32 = X51.b;
            InterfaceC0216Cb1 n4 = androidx.compose.foundation.layout.a.n(k2, f22, f32);
            C8803yM1 b32 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i102 = to.P;
            InterfaceC3431ct1 n22 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, n4);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
            }
        }
        str3 = str2;
        if ((57344 & i) != 0) {
        }
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        if ((374491 & i8) == 74898) {
        }
        to.X();
        i5 = i & 1;
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i5 != 0) {
        }
        if (i9 != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        str4 = str3;
        i6 = i8;
        j4 = j3;
        if (i4 != 0) {
        }
        to.s();
        C1589Ph c1589Ph22 = C1589Ph.a;
        c1589Ph22.a();
        C6054nM1 b42 = AbstractC6304oM1.b(C1589Ph.b().O * 14);
        if (JZ2.i()) {
        }
        InterfaceC0216Cb1 k22 = interfaceC0216Cb12.k(c).k(interfaceC0439Ef03 != null ? a.e(c9113zb122, false, null, null, interfaceC0439Ef03, 7) : c9113zb122);
        float f222 = X51.c;
        float f322 = X51.b;
        InterfaceC0216Cb1 n42 = androidx.compose.foundation.layout.a.n(k22, f222, f322);
        C8803yM1 b322 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i1022 = to.P;
        InterfaceC3431ct1 n222 = to.n();
        InterfaceC0216Cb1 h32 = CP0.h(to, n42);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        z = to.a instanceof InterfaceC1693Qh;
        if (!z) {
        }
    }
}
