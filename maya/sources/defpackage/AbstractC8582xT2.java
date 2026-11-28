package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.foundation.selection.b;
import androidx.security.crypto.MasterKey;

/* renamed from: xT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8582xT2 {
    public static final void a(float f, int i, long j, TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        int i2;
        to.d0(-706427110);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 432) & 731) == 146 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            f = AbstractC0443Eg0.o;
            AbstractC5426kr.a(a.b(d.l(interfaceC0216Cb1, f), j, AbstractC6304oM1.a), to, 0);
        }
        float f2 = f;
        InterfaceC0216Cb1 interfaceC0216Cb12 = interfaceC0216Cb1;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0983Jl0(j, interfaceC0216Cb12, f2, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e4, code lost:
    
        if (r1 == r0) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, C6655pl2 c6655pl2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, int i, long j2, TO to, int i2, int i3) {
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        int i6;
        int i7;
        int i8;
        long e;
        boolean z;
        Object Q;
        C2559Yp1 c2559Yp1;
        boolean z2;
        Object Q2;
        long j3;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        int i9;
        boolean z3;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        long j4;
        boolean g;
        Object obj;
        boolean g2;
        Object Q3;
        long j5;
        int i10;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C5276kF1 v;
        int i11;
        to.d0(-409542181);
        if ((i2 & 14) == 0) {
            i4 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= to.g(c6655pl2) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i12 = i3 & 8;
        if (i12 != 0) {
            i4 |= 3072;
        } else if ((i2 & 7168) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i4 |= to.g(interfaceC0216Cb12) ? 2048 : 1024;
            if ((57344 & i2) != 0) {
                if ((i3 & 16) == 0) {
                    i5 = i;
                    if (to.e(i5)) {
                        i11 = 16384;
                        i4 |= i11;
                    }
                } else {
                    i5 = i;
                }
                i11 = 8192;
                i4 |= i11;
            } else {
                i5 = i;
            }
            i6 = i4 | 196608;
            if ((374491 & i6) == 74898 || !to.F()) {
                to.X();
                if ((i2 & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i12 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                        i5 = 3;
                    }
                    i7 = i6;
                    interfaceC0216Cb12 = interfaceC0216Cb14;
                    i8 = i5;
                    e = UO2.e(9);
                } else {
                    to.V();
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                    }
                    e = j2;
                    i7 = i6;
                    i8 = i5;
                }
                to.s();
                to.b0(526684153);
                int i13 = i7 & 14;
                int i14 = i7 & 112;
                z = (i13 != 4) | (i14 != 32);
                Q = to.Q();
                Object obj2 = OO.a;
                if (!z || Q == obj2) {
                    Q = JT2.k(1.0f);
                    to.l0(Q);
                }
                c2559Yp1 = (C2559Yp1) Q;
                to.r(false);
                to.b0(526686295);
                z2 = (i13 != 4) | (i14 != 32);
                Q2 = to.Q();
                if (!z2 || Q2 == obj2) {
                    Q2 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                    to.l0(Q2);
                }
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
                to.r(false);
                C7494t72 c7494t72 = c6655pl2.a;
                InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb12;
                long j6 = c7494t72.b;
                float h = c2559Yp1.h();
                UO2.b(j6);
                int i15 = i7;
                long g3 = UO2.g(C7404sl2.c(j6) * h, j6 & 1095216660480L);
                j3 = c7494t72.h;
                if (!UO2.f(j3)) {
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                    i9 = i14;
                } else {
                    float h2 = c2559Yp1.h();
                    UO2.b(j3);
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                    i9 = i14;
                    j3 = UO2.g(C7404sl2.c(j3) * h2, j3 & 1095216660480L);
                }
                long j7 = j3;
                C2351Wp1 c2351Wp1 = c6655pl2.b;
                z3 = !UO2.f(c2351Wp1.c);
                long j8 = c2351Wp1.c;
                if (z3) {
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                    j4 = j8;
                } else {
                    float h3 = c2559Yp1.h();
                    UO2.b(j8);
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                    j4 = UO2.g(C7404sl2.c(j8) * h3, j8 & 1095216660480L);
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = interfaceC1367Nd12;
                int i16 = i9;
                int i17 = i8;
                C6655pl2 a = C6655pl2.a(c6655pl2, 0L, g3, null, null, null, null, j7, null, 0, j4, null, null, 16646013);
                to.b0(526704644);
                g = to.g(interfaceC1367Nd14);
                Object Q4 = to.Q();
                if (g) {
                    obj = obj2;
                } else {
                    obj = obj2;
                }
                Q4 = new E80(interfaceC1367Nd14, 7);
                to.l0(Q4);
                to.r(false);
                InterfaceC0216Cb1 c = androidx.compose.ui.draw.a.c(interfaceC0216Cb15, (InterfaceC0543Ff0) Q4);
                C1496Oj2 c1496Oj2 = new C1496Oj2(i17);
                to.b0(526706444);
                g2 = (i16 != 32) | to.g(c2559Yp1) | ((458752 & i15) == 131072) | to.g(interfaceC1367Nd14);
                Q3 = to.Q();
                if (!g2 || Q3 == obj) {
                    Object c0482Eq = new C0482Eq(1, e, c6655pl2, c2559Yp1, interfaceC1367Nd14);
                    to.l0(c0482Eq);
                    Q3 = c0482Eq;
                }
                to.r(false);
                AbstractC2020Tk2.b(str, c, j, 0L, null, null, null, 0L, null, c1496Oj2, 0L, 1, false, 1, 0, (InterfaceC0543Ff0) Q3, a, to, (i15 & 910) | ((i15 << 15) & 1879048192), 3504, 17912);
                j5 = e;
                i10 = i17;
                interfaceC0216Cb13 = interfaceC0216Cb15;
            } else {
                to.V();
                j5 = j2;
                i10 = i5;
                interfaceC0216Cb13 = interfaceC0216Cb12;
            }
            v = to.v();
            if (v == null) {
                v.d = new C1087Kl0(str, c6655pl2, j, interfaceC0216Cb13, i10, j5, i2, i3);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((57344 & i2) != 0) {
        }
        i6 = i4 | 196608;
        if ((374491 & i6) == 74898) {
        }
        to.X();
        if ((i2 & 1) != 0) {
        }
        if (i12 == 0) {
        }
        if ((i3 & 16) != 0) {
        }
        i7 = i6;
        interfaceC0216Cb12 = interfaceC0216Cb14;
        i8 = i5;
        e = UO2.e(9);
        to.s();
        to.b0(526684153);
        int i132 = i7 & 14;
        int i142 = i7 & 112;
        z = (i132 != 4) | (i142 != 32);
        Q = to.Q();
        Object obj22 = OO.a;
        if (!z) {
        }
        Q = JT2.k(1.0f);
        to.l0(Q);
        c2559Yp1 = (C2559Yp1) Q;
        to.r(false);
        to.b0(526686295);
        z2 = (i132 != 4) | (i142 != 32);
        Q2 = to.Q();
        if (!z2) {
        }
        Q2 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
        to.l0(Q2);
        InterfaceC1367Nd1 interfaceC1367Nd132 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        C7494t72 c7494t722 = c6655pl2.a;
        InterfaceC0216Cb1 interfaceC0216Cb152 = interfaceC0216Cb12;
        long j62 = c7494t722.b;
        float h4 = c2559Yp1.h();
        UO2.b(j62);
        int i152 = i7;
        long g32 = UO2.g(C7404sl2.c(j62) * h4, j62 & 1095216660480L);
        j3 = c7494t722.h;
        if (!UO2.f(j3)) {
        }
        long j72 = j3;
        C2351Wp1 c2351Wp12 = c6655pl2.b;
        z3 = !UO2.f(c2351Wp12.c);
        long j82 = c2351Wp12.c;
        if (z3) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd142 = interfaceC1367Nd12;
        int i162 = i9;
        int i172 = i8;
        C6655pl2 a2 = C6655pl2.a(c6655pl2, 0L, g32, null, null, null, null, j72, null, 0, j4, null, null, 16646013);
        to.b0(526704644);
        g = to.g(interfaceC1367Nd142);
        Object Q42 = to.Q();
        if (g) {
        }
        Q42 = new E80(interfaceC1367Nd142, 7);
        to.l0(Q42);
        to.r(false);
        InterfaceC0216Cb1 c2 = androidx.compose.ui.draw.a.c(interfaceC0216Cb152, (InterfaceC0543Ff0) Q42);
        C1496Oj2 c1496Oj22 = new C1496Oj2(i172);
        to.b0(526706444);
        g2 = (i162 != 32) | to.g(c2559Yp1) | ((458752 & i152) == 131072) | to.g(interfaceC1367Nd142);
        Q3 = to.Q();
        if (!g2) {
        }
        Object c0482Eq2 = new C0482Eq(1, e, c6655pl2, c2559Yp1, interfaceC1367Nd142);
        to.l0(c0482Eq2);
        Q3 = c0482Eq2;
        to.r(false);
        AbstractC2020Tk2.b(str, c2, j, 0L, null, null, null, 0L, null, c1496Oj22, 0L, 1, false, 1, 0, (InterfaceC0543Ff0) Q3, a2, to, (i152 & 910) | ((i152 << 15) & 1879048192), 3504, 17912);
        j5 = e;
        i10 = i172;
        interfaceC0216Cb13 = interfaceC0216Cb152;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void c(long j, float f, float f2, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(603471630);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.d(f) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.d(f2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C2945ax0 a = BX2.a(BX2.e(0, to, "gzPulse"), 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(1400, 0, AbstractC5473l20.d, 2), 1, 4), "gzPulseP", to, 29112, 0);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f);
            to.b0(502818394);
            boolean g = to.g(a) | ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C1191Ll0(a, j, f2);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5426kr.a(androidx.compose.ui.draw.a.a(l, (InterfaceC0543Ff0) Q), to, 0);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1294Ml0(j, f, f2, interfaceC0216Cb12, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(InterfaceC0216Cb1 interfaceC0216Cb1, float f, long j, C0794Hq c0794Hq, InterfaceC8669xp1 interfaceC8669xp1, InterfaceC2629Zh interfaceC2629Zh, O8 o8, C5802mM c5802mM, TO to, int i, int i2) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        float f2;
        long j2;
        C0794Hq c0794Hq2;
        int i4;
        InterfaceC8669xp1 interfaceC8669xp12;
        int i5;
        int i6;
        int i7;
        long j3;
        InterfaceC2629Zh interfaceC2629Zh2;
        O8 o82;
        long j4;
        O8 o83;
        float f3;
        C0794Hq c0794Hq3;
        InterfaceC8669xp1 interfaceC8669xp13;
        long j5;
        InterfaceC2629Zh interfaceC2629Zh3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        int i8;
        int i9;
        to.d0(192386593);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i & 14) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            f2 = f;
            i3 |= to.d(f2) ? 32 : 16;
            if ((i & 896) != 0) {
                if ((i2 & 4) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i9 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                        i3 |= i9;
                    }
                } else {
                    j2 = j;
                }
                i9 = 128;
                i3 |= i9;
            } else {
                j2 = j;
            }
            if ((i & 7168) != 0) {
                if ((i2 & 8) == 0) {
                    c0794Hq2 = c0794Hq;
                    if (to.g(c0794Hq2)) {
                        i8 = 2048;
                        i3 |= i8;
                    }
                } else {
                    c0794Hq2 = c0794Hq;
                }
                i8 = 1024;
                i3 |= i8;
            } else {
                c0794Hq2 = c0794Hq;
            }
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                interfaceC8669xp12 = interfaceC8669xp1;
                i3 |= to.g(interfaceC8669xp12) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((i & 458752) == 0) {
                    i3 |= to.g(interfaceC2629Zh) ? 131072 : 65536;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    i3 |= to.g(o8) ? 1048576 : 524288;
                }
                if ((i & 29360128) == 0) {
                    i3 |= to.i(c5802mM) ? 8388608 : 4194304;
                }
                if ((i3 & 23967451) == 4793490 || !to.F()) {
                    to.X();
                    i7 = i & 1;
                    InterfaceC0216Cb1 interfaceC0216Cb14 = C9113zb1.b;
                    if (i7 != 0 || to.D()) {
                        if (i10 != 0) {
                            interfaceC0216Cb12 = interfaceC0216Cb14;
                        }
                        if (i11 != 0) {
                            f2 = AbstractC0443Eg0.A;
                        }
                        if ((i2 & 4) != 0) {
                            j3 = C0651Gg0.b;
                            i3 &= -897;
                        } else {
                            j3 = j2;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                            c0794Hq2 = CX2.a(1, C0651Gg0.g);
                        }
                        if (i4 != 0) {
                            float f4 = AbstractC0443Eg0.B;
                            interfaceC8669xp12 = new C9169zp1(f4, f4, f4, f4);
                        }
                        if (i5 != 0) {
                            C7562tO2 c7562tO2 = AbstractC3385ci.a;
                            interfaceC2629Zh2 = AbstractC3385ci.g(AbstractC0443Eg0.C);
                        } else {
                            interfaceC2629Zh2 = interfaceC2629Zh;
                        }
                        o82 = i6 != 0 ? C7363sb1.a0 : o8;
                    } else {
                        to.V();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        interfaceC2629Zh2 = interfaceC2629Zh;
                        o82 = o8;
                        j3 = j2;
                    }
                    to.s();
                    C6054nM1 b = AbstractC6304oM1.b(f2);
                    InterfaceC0216Cb1 b2 = a.b(interfaceC0216Cb12, j3, b);
                    if (c0794Hq2 != null) {
                        j4 = j3;
                        interfaceC0216Cb14 = new BorderModifierNodeElement(c0794Hq2.a, c0794Hq2.b, b);
                    } else {
                        j4 = j3;
                    }
                    InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(b2.k(interfaceC0216Cb14), interfaceC8669xp12);
                    int i12 = (i3 >> 12) & 8176;
                    C7547tL a = AbstractC7047rL.a(interfaceC2629Zh2, o82, to, (i12 >> 3) & 126);
                    int i13 = to.P;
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
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
                        AbstractC4244g8.n(i13, to, i13, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    c5802mM.i(C7797uL.a, to, Integer.valueOf(((i12 >> 6) & 112) | 6));
                    to.r(true);
                    o83 = o82;
                    f3 = f2;
                    c0794Hq3 = c0794Hq2;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    j5 = j4;
                    InterfaceC0216Cb1 interfaceC0216Cb15 = interfaceC0216Cb12;
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                    interfaceC0216Cb13 = interfaceC0216Cb15;
                } else {
                    to.V();
                    o83 = o8;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    f3 = f2;
                    j5 = j2;
                    c0794Hq3 = c0794Hq2;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    interfaceC2629Zh3 = interfaceC2629Zh;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C1398Nl0(interfaceC0216Cb13, f3, j5, c0794Hq3, interfaceC8669xp13, interfaceC2629Zh3, o83, c5802mM, i, i2);
                    return;
                }
                return;
            }
            interfaceC8669xp12 = interfaceC8669xp1;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 != 0) {
            }
            if ((i & 29360128) == 0) {
            }
            if ((i3 & 23967451) == 4793490) {
            }
            to.X();
            i7 = i & 1;
            InterfaceC0216Cb1 interfaceC0216Cb142 = C9113zb1.b;
            if (i7 != 0) {
            }
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if ((i2 & 4) != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            to.s();
            C6054nM1 b3 = AbstractC6304oM1.b(f2);
            InterfaceC0216Cb1 b22 = a.b(interfaceC0216Cb12, j3, b3);
            if (c0794Hq2 != null) {
            }
            InterfaceC0216Cb1 l2 = androidx.compose.foundation.layout.a.l(b22.k(interfaceC0216Cb142), interfaceC8669xp12);
            int i122 = (i3 >> 12) & 8176;
            C7547tL a2 = AbstractC7047rL.a(interfaceC2629Zh2, o82, to, (i122 >> 3) & 126);
            int i132 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, l2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        f2 = f;
        if ((i & 896) != 0) {
        }
        if ((i & 7168) != 0) {
        }
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        interfaceC8669xp12 = interfaceC8669xp1;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 != 0) {
        }
        if ((i & 29360128) == 0) {
        }
        if ((i3 & 23967451) == 4793490) {
        }
        to.X();
        i7 = i & 1;
        InterfaceC0216Cb1 interfaceC0216Cb1422 = C9113zb1.b;
        if (i7 != 0) {
        }
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if ((i2 & 4) != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        to.s();
        C6054nM1 b32 = AbstractC6304oM1.b(f2);
        InterfaceC0216Cb1 b222 = a.b(interfaceC0216Cb12, j3, b32);
        if (c0794Hq2 != null) {
        }
        InterfaceC0216Cb1 l22 = androidx.compose.foundation.layout.a.l(b222.k(interfaceC0216Cb1422), interfaceC8669xp12);
        int i1222 = (i3 >> 12) & 8176;
        C7547tL a22 = AbstractC7047rL.a(interfaceC2629Zh2, o82, to, (i1222 >> 3) & 126);
        int i1322 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, l22);
        KO.f.getClass();
        C0995Jo0 c0995Jo022 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0206 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(InterfaceC0439Ef0 interfaceC0439Ef0, C1914Sk0 c1914Sk0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, Boolean bool, String str, InterfaceC8669xp1 interfaceC8669xp1, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        C1914Sk0 c1914Sk02;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int i6;
        int i7;
        boolean z5;
        Boolean bool2;
        InterfaceC8669xp1 interfaceC8669xp12;
        String str2;
        boolean z6;
        C1914Sk0 a;
        Object Q;
        Object obj;
        C0255Cl0 c0255Cl0;
        Boolean bool3;
        Object obj2;
        C1914Sk0 c1914Sk03;
        InterfaceC0216Cb1 d;
        boolean g;
        Object Q2;
        String str3;
        boolean z7;
        boolean z8;
        Boolean bool4;
        boolean z9;
        InterfaceC8669xp1 interfaceC8669xp13;
        to.d0(1305653655);
        if ((i & 14) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            c1914Sk02 = c1914Sk0;
            i3 |= to.g(c1914Sk02) ? 32 : 16;
        } else {
            c1914Sk02 = c1914Sk0;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i2 & 8;
        if (i8 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            z3 = z;
            i3 |= to.h(z3) ? 2048 : 1024;
            i4 = 16 & i2;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                z4 = z2;
                i3 |= to.h(z4) ? 16384 : 8192;
                i5 = 32 & i2;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((i & 458752) == 0) {
                    i3 |= to.g(bool) ? 131072 : 65536;
                }
                i6 = i2 & 64;
                if (i6 != 0) {
                    i3 |= 1572864;
                } else if ((i & 3670016) == 0) {
                    i3 |= to.g(str) ? 1048576 : 524288;
                }
                i7 = 128 & i2;
                if (i7 != 0) {
                    i3 |= 12582912;
                } else if ((i & 29360128) == 0) {
                    i3 |= to.g(interfaceC8669xp1) ? 8388608 : 4194304;
                }
                if ((i & 234881024) == 0) {
                    i3 |= to.i(c5802mM) ? 67108864 : 33554432;
                }
                if ((i3 & 191739611) == 38347922 || !to.F()) {
                    z5 = i8 != 0 ? true : z3;
                    boolean z10 = i4 != 0 ? true : z4;
                    bool2 = i5 != 0 ? null : bool;
                    String str4 = i6 != 0 ? null : str;
                    if (i7 != 0) {
                        float f = 0;
                        interfaceC8669xp12 = new C9169zp1(f, f, f, f);
                    } else {
                        interfaceC8669xp12 = interfaceC8669xp1;
                    }
                    if (z5) {
                        str2 = str4;
                        z6 = false;
                        a = c1914Sk02;
                    } else {
                        C1914Sk0 c1914Sk04 = AbstractC2018Tk0.a;
                        str2 = str4;
                        z6 = false;
                        a = C1914Sk0.a(c1914Sk0, C0651Gg0.c, C0651Gg0.k, C0651Gg0.B, null, 56);
                    }
                    to.b0(369719783);
                    Q = to.Q();
                    obj = OO.a;
                    if (Q == obj) {
                        Q = AbstractC6454oy.b(to);
                    }
                    C7121rd1 c7121rd1 = (C7121rd1) Q;
                    to.r(z6);
                    boolean z11 = (!((Boolean) HT2.b(c7121rd1, to).getValue()).booleanValue() && z10 && z5) ? true : z6;
                    float f2 = AbstractC0443Eg0.e;
                    boolean z12 = z10;
                    float f3 = AbstractC0443Eg0.f;
                    float f4 = a.d;
                    c0255Cl0 = (z11 || f4 <= 0.0f) ? new C0255Cl0(0.0f, Math.max(f4, 0.0f), false) : new C0255Cl0(Math.min(f2, f4), f3, true);
                    InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
                    if (bool2 != null) {
                        bool3 = bool2;
                        obj2 = obj;
                        c1914Sk03 = a;
                        d = b.a(interfaceC0216Cb12, bool2.booleanValue(), c7121rd1, null, z5, new JL1(3), interfaceC0439Ef0);
                    } else {
                        bool3 = bool2;
                        obj2 = obj;
                        c1914Sk03 = a;
                        d = a.d(interfaceC0216Cb12, c7121rd1, null, z5, null, new JL1(0), interfaceC0439Ef0, 8);
                    }
                    to.b0(369739144);
                    g = to.g(c0255Cl0);
                    Q2 = to.Q();
                    if (!g || Q2 == obj2) {
                        Q2 = new C2893ak0(c0255Cl0, 1);
                        to.l0(Q2);
                    }
                    to.r(false);
                    InterfaceC0216Cb1 i9 = androidx.compose.foundation.layout.a.i(interfaceC0216Cb1, (InterfaceC0543Ff0) Q2);
                    long j = c0255Cl0.c ? C0651Gg0.C : c1914Sk03.c;
                    float f5 = c0255Cl0.b;
                    InterfaceC5352kY1 interfaceC5352kY1 = c1914Sk03.e;
                    InterfaceC0216Cb1 b = a.b(h(f5, j, i9, interfaceC5352kY1), c1914Sk03.a, interfaceC5352kY1);
                    C0794Hq c0794Hq = c1914Sk03.g;
                    InterfaceC0216Cb1 k = b.k(c0794Hq != null ? new BorderModifierNodeElement(c0794Hq.a, c0794Hq.b, interfaceC5352kY1) : interfaceC0216Cb12).k(d);
                    to.b0(369748689);
                    str3 = str2;
                    if (str3 != null) {
                        to.b0(369750256);
                        boolean z13 = (i3 & 3670016) == 1048576;
                        Object Q3 = to.Q();
                        if (z13 || Q3 == obj2) {
                            Q3 = new J8(str3, 18);
                            to.l0(Q3);
                        }
                        z7 = false;
                        to.r(false);
                        interfaceC0216Cb12 = AbstractC6832qT1.b(interfaceC0216Cb12, false, (InterfaceC0543Ff0) Q3);
                    } else {
                        z7 = false;
                    }
                    to.r(z7);
                    InterfaceC0216Cb1 l = androidx.compose.foundation.layout.a.l(k.k(interfaceC0216Cb12), interfaceC8669xp12);
                    C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
                    int i10 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, l);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef02 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef02);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, JO.f, b2);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                        AbstractC4244g8.n(i10, to, i10, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    AbstractC8466x03.b(new SD1[]{AbstractC6072nR.a.a(new ZK(c1914Sk03.b)), AbstractC2020Tk2.a.a(c1914Sk03.f)}, AbstractC1416Np2.o(1915461363, to, new C2097Ue(c5802mM, 4)), to, 56);
                    to.r(true);
                    z8 = z12;
                    bool4 = bool3;
                    z9 = z5;
                    interfaceC8669xp13 = interfaceC8669xp12;
                } else {
                    to.V();
                    bool4 = bool;
                    str3 = str;
                    interfaceC8669xp13 = interfaceC8669xp1;
                    z9 = z3;
                    z8 = z4;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C1502Ol0(interfaceC0439Ef0, c1914Sk0, interfaceC0216Cb1, z9, z8, bool4, str3, interfaceC8669xp13, c5802mM, i, i2);
                    return;
                }
                return;
            }
            z4 = z2;
            i5 = 32 & i2;
            if (i5 != 0) {
            }
            i6 = i2 & 64;
            if (i6 != 0) {
            }
            i7 = 128 & i2;
            if (i7 != 0) {
            }
            if ((i & 234881024) == 0) {
            }
            if ((i3 & 191739611) == 38347922) {
            }
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if (z5) {
            }
            to.b0(369719783);
            Q = to.Q();
            obj = OO.a;
            if (Q == obj) {
            }
            C7121rd1 c7121rd12 = (C7121rd1) Q;
            to.r(z6);
            if (!((Boolean) HT2.b(c7121rd12, to).getValue()).booleanValue()) {
            }
            float f22 = AbstractC0443Eg0.e;
            boolean z122 = z10;
            float f32 = AbstractC0443Eg0.f;
            float f42 = a.d;
            if (z11) {
            }
            InterfaceC0216Cb1 interfaceC0216Cb122 = C9113zb1.b;
            if (bool2 != null) {
            }
            to.b0(369739144);
            g = to.g(c0255Cl0);
            Q2 = to.Q();
            if (!g) {
            }
            Q2 = new C2893ak0(c0255Cl0, 1);
            to.l0(Q2);
            to.r(false);
            InterfaceC0216Cb1 i92 = androidx.compose.foundation.layout.a.i(interfaceC0216Cb1, (InterfaceC0543Ff0) Q2);
            if (c0255Cl0.c) {
            }
            float f52 = c0255Cl0.b;
            InterfaceC5352kY1 interfaceC5352kY12 = c1914Sk03.e;
            InterfaceC0216Cb1 b3 = a.b(h(f52, j, i92, interfaceC5352kY12), c1914Sk03.a, interfaceC5352kY12);
            C0794Hq c0794Hq2 = c1914Sk03.g;
            InterfaceC0216Cb1 k2 = b3.k(c0794Hq2 != null ? new BorderModifierNodeElement(c0794Hq2.a, c0794Hq2.b, interfaceC5352kY12) : interfaceC0216Cb122).k(d);
            to.b0(369748689);
            str3 = str2;
            if (str3 != null) {
            }
            to.r(z7);
            InterfaceC0216Cb1 l2 = androidx.compose.foundation.layout.a.l(k2.k(interfaceC0216Cb122), interfaceC8669xp12);
            C8803yM1 b22 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
            int i102 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, l2);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef022 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        z3 = z;
        i4 = 16 & i2;
        if (i4 == 0) {
        }
        z4 = z2;
        i5 = 32 & i2;
        if (i5 != 0) {
        }
        i6 = i2 & 64;
        if (i6 != 0) {
        }
        i7 = 128 & i2;
        if (i7 != 0) {
        }
        if ((i & 234881024) == 0) {
        }
        if ((i3 & 191739611) == 38347922) {
        }
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if (z5) {
        }
        to.b0(369719783);
        Q = to.Q();
        obj = OO.a;
        if (Q == obj) {
        }
        C7121rd1 c7121rd122 = (C7121rd1) Q;
        to.r(z6);
        if (!((Boolean) HT2.b(c7121rd122, to).getValue()).booleanValue()) {
        }
        float f222 = AbstractC0443Eg0.e;
        boolean z1222 = z10;
        float f322 = AbstractC0443Eg0.f;
        float f422 = a.d;
        if (z11) {
        }
        InterfaceC0216Cb1 interfaceC0216Cb1222 = C9113zb1.b;
        if (bool2 != null) {
        }
        to.b0(369739144);
        g = to.g(c0255Cl0);
        Q2 = to.Q();
        if (!g) {
        }
        Q2 = new C2893ak0(c0255Cl0, 1);
        to.l0(Q2);
        to.r(false);
        InterfaceC0216Cb1 i922 = androidx.compose.foundation.layout.a.i(interfaceC0216Cb1, (InterfaceC0543Ff0) Q2);
        if (c0255Cl0.c) {
        }
        float f522 = c0255Cl0.b;
        InterfaceC5352kY1 interfaceC5352kY122 = c1914Sk03.e;
        InterfaceC0216Cb1 b32 = a.b(h(f522, j, i922, interfaceC5352kY122), c1914Sk03.a, interfaceC5352kY122);
        C0794Hq c0794Hq22 = c1914Sk03.g;
        InterfaceC0216Cb1 k22 = b32.k(c0794Hq22 != null ? new BorderModifierNodeElement(c0794Hq22.a, c0794Hq22.b, interfaceC5352kY122) : interfaceC0216Cb1222).k(d);
        to.b0(369748689);
        str3 = str2;
        if (str3 != null) {
        }
        to.r(z7);
        InterfaceC0216Cb1 l22 = androidx.compose.foundation.layout.a.l(k22.k(interfaceC0216Cb1222), interfaceC8669xp12);
        C8803yM1 b222 = AbstractC8553xM1.b(AbstractC3385ci.e, C7363sb1.Y, to, 54);
        int i1022 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, l22);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef0222 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(String str, InterfaceC0439Ef0 interfaceC0439Ef0, C1914Sk0 c1914Sk0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, InterfaceC8669xp1 interfaceC8669xp1, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        C5276kF1 v;
        to.d0(-1442152833);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(c1914Sk0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 57344) == 0) {
                z3 = z;
                i3 |= to.h(z3) ? 16384 : 8192;
                i5 = i3 | 196608;
                if ((3670016 & i) == 0) {
                    i5 |= to.g(interfaceC8669xp1) ? 1048576 : 524288;
                }
                if ((2995931 & i5) == 599186 || !to.F()) {
                    InterfaceC0216Cb1 interfaceC0216Cb13 = i6 != 0 ? C9113zb1.b : interfaceC0216Cb12;
                    boolean z6 = i4 != 0 ? true : z3;
                    int i7 = i5 >> 3;
                    e(interfaceC0439Ef0, c1914Sk0, interfaceC0216Cb13, z6, true, null, null, interfaceC8669xp1, AbstractC1416Np2.o(-1161155035, to, new C4996j80(str, 2)), to, (i7 & 57344) | (i7 & 14) | 100663296 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i5 << 3) & 29360128), 96);
                    interfaceC0216Cb12 = interfaceC0216Cb13;
                    z4 = z6;
                    z5 = true;
                } else {
                    to.V();
                    z5 = z2;
                    z4 = z3;
                }
                v = to.v();
                if (v != null) {
                    v.d = new MU1(str, interfaceC0439Ef0, c1914Sk0, interfaceC0216Cb12, z4, z5, interfaceC8669xp1, i, i2);
                    return;
                }
                return;
            }
            z3 = z;
            i5 = i3 | 196608;
            if ((3670016 & i) == 0) {
            }
            if ((2995931 & i5) == 599186) {
            }
            if (i6 != 0) {
            }
            if (i4 != 0) {
            }
            int i72 = i5 >> 3;
            e(interfaceC0439Ef0, c1914Sk0, interfaceC0216Cb13, z6, true, null, null, interfaceC8669xp1, AbstractC1416Np2.o(-1161155035, to, new C4996j80(str, 2)), to, (i72 & 57344) | (i72 & 14) | 100663296 | (i72 & 112) | (i72 & 896) | (i72 & 7168) | ((i5 << 3) & 29360128), 96);
            interfaceC0216Cb12 = interfaceC0216Cb13;
            z4 = z6;
            z5 = true;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        z3 = z;
        i5 = i3 | 196608;
        if ((3670016 & i) == 0) {
        }
        if ((2995931 & i5) == 599186) {
        }
        if (i6 != 0) {
        }
        if (i4 != 0) {
        }
        int i722 = i5 >> 3;
        e(interfaceC0439Ef0, c1914Sk0, interfaceC0216Cb13, z6, true, null, null, interfaceC8669xp1, AbstractC1416Np2.o(-1161155035, to, new C4996j80(str, 2)), to, (i722 & 57344) | (i722 & 14) | 100663296 | (i722 & 112) | (i722 & 896) | (i722 & 7168) | ((i5 << 3) & 29360128), 96);
        interfaceC0216Cb12 = interfaceC0216Cb13;
        z4 = z6;
        z5 = true;
        v = to.v();
        if (v != null) {
        }
    }

    public static void g(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final InterfaceC0216Cb1 h(float f, long j, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1) {
        return Float.compare(f, (float) 0) <= 0 ? interfaceC0216Cb1 : androidx.compose.ui.draw.a.b(interfaceC0216Cb1, new C1191Ll0(interfaceC5352kY1, f, j));
    }

    public abstract void i(CB2 cb2, int i, String str);

    public abstract void j(CB2 cb2, int i, String str);

    public abstract void k(CB2 cb2, Throwable th, JK1 jk1);

    public void l(C3271cF1 c3271cF1, C2677Zt c2677Zt) {
    }

    public abstract void m(C3271cF1 c3271cF1, String str);

    public abstract void n(CB2 cb2);
}
