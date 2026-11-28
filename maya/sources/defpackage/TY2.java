package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class TY2 {
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, JF0 jf0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, InterfaceC2629Zh interfaceC2629Zh, O8 o8, GV gv, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i, int i2) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        JF0 jf02;
        InterfaceC8669xp1 interfaceC8669xp12;
        InterfaceC2629Zh interfaceC2629Zh2;
        int i4;
        JF0 jf03;
        InterfaceC2629Zh interfaceC2629Zh3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        JF0 jf04;
        int i5;
        boolean z3;
        InterfaceC2629Zh interfaceC2629Zh4;
        InterfaceC8669xp1 interfaceC8669xp13;
        O8 o82;
        GV b;
        boolean z4;
        JF0 jf05;
        InterfaceC8669xp1 interfaceC8669xp14;
        boolean z5;
        InterfaceC2629Zh interfaceC2629Zh5;
        O8 o83;
        GV gv2;
        boolean z6;
        C5276kF1 v;
        int i6;
        int i7;
        to.d0(-740714857);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i & 6) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                jf02 = jf0;
                if (to.g(jf02)) {
                    i7 = 32;
                    i3 |= i7;
                }
            } else {
                jf02 = jf0;
            }
            i7 = 16;
            i3 |= i7;
        } else {
            jf02 = jf0;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            interfaceC8669xp12 = interfaceC8669xp1;
            i3 |= to.g(interfaceC8669xp12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            int i10 = i3 | 3072;
            if ((i & 24576) != 0) {
                if ((i2 & 16) == 0) {
                    interfaceC2629Zh2 = interfaceC2629Zh;
                    if (to.g(interfaceC2629Zh2)) {
                        i6 = 16384;
                        i10 |= i6;
                    }
                } else {
                    interfaceC2629Zh2 = interfaceC2629Zh;
                }
                i6 = 8192;
                i10 |= i6;
            } else {
                interfaceC2629Zh2 = interfaceC2629Zh;
            }
            int i11 = 196608 | i10;
            if ((1572864 & i) == 0) {
                i11 = 720896 | i10;
            }
            i4 = 12582912 | i11;
            if ((100663296 & i) == 0) {
                i4 |= to.i(interfaceC0543Ff0) ? 67108864 : 33554432;
            }
            if ((38347923 & i4) == 38347922 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i8 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if ((i2 & 2) == 0) {
                        jf03 = KF0.a(to);
                        i4 &= -113;
                    } else {
                        jf03 = jf02;
                    }
                    if (i9 != 0) {
                        float f = 0;
                        interfaceC8669xp12 = new C9169zp1(f, f, f, f);
                    }
                    if ((i2 & 16) == 0) {
                        interfaceC2629Zh3 = AbstractC3385ci.c;
                        i4 &= -57345;
                    } else {
                        interfaceC2629Zh3 = interfaceC2629Zh2;
                    }
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                    jf04 = jf03;
                    i5 = i4 & (-3670017);
                    z3 = false;
                    interfaceC2629Zh4 = interfaceC2629Zh3;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    o82 = C7363sb1.a0;
                    b = GY2.b(to);
                    z4 = true;
                } else {
                    to.V();
                    if ((i2 & 2) != 0) {
                        i4 &= -113;
                    }
                    if ((i2 & 16) != 0) {
                        i4 &= -57345;
                    }
                    i5 = i4 & (-3670017);
                    z3 = z;
                    o82 = o8;
                    b = gv;
                    z4 = z2;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    jf04 = jf02;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    interfaceC2629Zh4 = interfaceC2629Zh2;
                }
                to.s();
                AbstractC5106jZ2.d(interfaceC0216Cb13, jf04, interfaceC8669xp13, z3, true, b, z4, 0, o82, interfaceC2629Zh4, null, null, interfaceC0543Ff0, to, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i5 >> 3) & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, 3200);
                interfaceC0216Cb12 = interfaceC0216Cb13;
                jf05 = jf04;
                interfaceC8669xp14 = interfaceC8669xp13;
                z5 = z3;
                interfaceC2629Zh5 = interfaceC2629Zh4;
                o83 = o82;
                gv2 = b;
                z6 = z4;
            } else {
                to.V();
                z5 = z;
                gv2 = gv;
                z6 = z2;
                jf05 = jf02;
                interfaceC8669xp14 = interfaceC8669xp12;
                interfaceC2629Zh5 = interfaceC2629Zh2;
                o83 = o8;
            }
            v = to.v();
            if (v == null) {
                v.d = new C1502Ol0(interfaceC0216Cb12, jf05, interfaceC8669xp14, z5, interfaceC2629Zh5, o83, gv2, z6, interfaceC0543Ff0, i, i2, 1);
                return;
            }
            return;
        }
        interfaceC8669xp12 = interfaceC8669xp1;
        int i102 = i3 | 3072;
        if ((i & 24576) != 0) {
        }
        int i112 = 196608 | i102;
        if ((1572864 & i) == 0) {
        }
        i4 = 12582912 | i112;
        if ((100663296 & i) == 0) {
        }
        if ((38347923 & i4) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i8 == 0) {
        }
        if ((i2 & 2) == 0) {
        }
        if (i9 != 0) {
        }
        if ((i2 & 16) == 0) {
        }
        interfaceC0216Cb13 = interfaceC0216Cb14;
        jf04 = jf03;
        i5 = i4 & (-3670017);
        z3 = false;
        interfaceC2629Zh4 = interfaceC2629Zh3;
        interfaceC8669xp13 = interfaceC8669xp12;
        o82 = C7363sb1.a0;
        b = GY2.b(to);
        z4 = true;
        to.s();
        AbstractC5106jZ2.d(interfaceC0216Cb13, jf04, interfaceC8669xp13, z3, true, b, z4, 0, o82, interfaceC2629Zh4, null, null, interfaceC0543Ff0, to, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i5 >> 3) & 3670016) | ((i5 << 9) & 234881024) | ((i5 << 15) & 1879048192), (i5 >> 18) & 896, 3200);
        interfaceC0216Cb12 = interfaceC0216Cb13;
        jf05 = jf04;
        interfaceC8669xp14 = interfaceC8669xp13;
        z5 = z3;
        interfaceC2629Zh5 = interfaceC2629Zh4;
        o83 = o82;
        gv2 = b;
        z6 = z4;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, JF0 jf0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, InterfaceC2421Xh interfaceC2421Xh, C2553Yo c2553Yo, GV gv, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i, int i2) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i3;
        JF0 jf02;
        InterfaceC8669xp1 interfaceC8669xp12;
        int i4;
        JF0 jf03;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        JF0 jf04;
        int i5;
        boolean z3;
        C2553Yo c2553Yo2;
        InterfaceC8669xp1 interfaceC8669xp13;
        GV b;
        boolean z4;
        JF0 jf05;
        InterfaceC8669xp1 interfaceC8669xp14;
        boolean z5;
        C2553Yo c2553Yo3;
        GV gv2;
        boolean z6;
        C5276kF1 v;
        int i6;
        to.d0(-1724297413);
        int i7 = i2 & 1;
        if (i7 != 0) {
            i3 = i | 6;
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else if ((i & 6) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = (to.g(interfaceC0216Cb12) ? 4 : 2) | i;
        } else {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                jf02 = jf0;
                if (to.g(jf02)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                jf02 = jf0;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            jf02 = jf0;
        }
        int i8 = i2 & 4;
        if (i8 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            interfaceC8669xp12 = interfaceC8669xp1;
            i3 |= to.g(interfaceC8669xp12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            int i9 = i3 | 3072;
            if ((i & 24576) == 0) {
                i9 |= to.g(interfaceC2421Xh) ? 16384 : 8192;
            }
            int i10 = 196608 | i9;
            if ((1572864 & i) == 0) {
                i10 = 720896 | i9;
            }
            i4 = 12582912 | i10;
            if ((100663296 & i) == 0) {
                i4 |= to.i(interfaceC0543Ff0) ? 67108864 : 33554432;
            }
            if ((38347923 & i4) == 38347922 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    InterfaceC0216Cb1 interfaceC0216Cb14 = i7 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    if ((i2 & 2) == 0) {
                        jf03 = KF0.a(to);
                        i4 &= -113;
                    } else {
                        jf03 = jf02;
                    }
                    if (i8 != 0) {
                        float f = 0;
                        interfaceC8669xp12 = new C9169zp1(f, f, f, f);
                    }
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                    jf04 = jf03;
                    i5 = i4 & (-3670017);
                    z3 = false;
                    c2553Yo2 = C7363sb1.X;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    b = GY2.b(to);
                    z4 = true;
                } else {
                    to.V();
                    if ((i2 & 2) != 0) {
                        i4 &= -113;
                    }
                    i5 = i4 & (-3670017);
                    z3 = z;
                    c2553Yo2 = c2553Yo;
                    b = gv;
                    z4 = z2;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    jf04 = jf02;
                    interfaceC8669xp13 = interfaceC8669xp12;
                }
                to.s();
                AbstractC5106jZ2.d(interfaceC0216Cb13, jf04, interfaceC8669xp13, z3, false, b, z4, 0, null, null, c2553Yo2, interfaceC2421Xh, interfaceC0543Ff0, to, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i5 >> 3) & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & 112) | ((i5 >> 18) & 896), 896);
                interfaceC0216Cb12 = interfaceC0216Cb13;
                jf05 = jf04;
                interfaceC8669xp14 = interfaceC8669xp13;
                z5 = z3;
                c2553Yo3 = c2553Yo2;
                gv2 = b;
                z6 = z4;
            } else {
                to.V();
                z5 = z;
                c2553Yo3 = c2553Yo;
                gv2 = gv;
                z6 = z2;
                jf05 = jf02;
                interfaceC8669xp14 = interfaceC8669xp12;
            }
            v = to.v();
            if (v == null) {
                v.d = new C1502Ol0(interfaceC0216Cb12, jf05, interfaceC8669xp14, z5, interfaceC2421Xh, c2553Yo3, gv2, z6, interfaceC0543Ff0, i, i2, 2);
                return;
            }
            return;
        }
        interfaceC8669xp12 = interfaceC8669xp1;
        int i92 = i3 | 3072;
        if ((i & 24576) == 0) {
        }
        int i102 = 196608 | i92;
        if ((1572864 & i) == 0) {
        }
        i4 = 12582912 | i102;
        if ((100663296 & i) == 0) {
        }
        if ((38347923 & i4) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 == 0) {
        }
        if ((i2 & 2) == 0) {
        }
        if (i8 != 0) {
        }
        interfaceC0216Cb13 = interfaceC0216Cb14;
        jf04 = jf03;
        i5 = i4 & (-3670017);
        z3 = false;
        c2553Yo2 = C7363sb1.X;
        interfaceC8669xp13 = interfaceC8669xp12;
        b = GY2.b(to);
        z4 = true;
        to.s();
        AbstractC5106jZ2.d(interfaceC0216Cb13, jf04, interfaceC8669xp13, z3, false, b, z4, 0, null, null, c2553Yo2, interfaceC2421Xh, interfaceC0543Ff0, to, (i5 & 14) | 24576 | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i5 >> 3) & 3670016), ((i5 >> 15) & 14) | ((i5 >> 9) & 112) | ((i5 >> 18) & 896), 896);
        interfaceC0216Cb12 = interfaceC0216Cb13;
        jf05 = jf04;
        interfaceC8669xp14 = interfaceC8669xp13;
        z5 = z3;
        c2553Yo3 = c2553Yo2;
        gv2 = b;
        z6 = z4;
        v = to.v();
        if (v == null) {
        }
    }

    public static final WR1 c(InterfaceC6578pS1 interfaceC6578pS1, InterfaceC1833Rq interfaceC1833Rq) {
        boolean z = interfaceC6578pS1.k() == 1;
        return new WR1(f(interfaceC6578pS1.e(), z, true, interfaceC6578pS1.f(), interfaceC1833Rq), f(interfaceC6578pS1.j(), z, false, interfaceC6578pS1.i(), interfaceC1833Rq), z);
    }

    public static final VR1 d(InterfaceC6578pS1 interfaceC6578pS1, SR1 sr1, VR1 vr1) {
        int i = interfaceC6578pS1.a() ? sr1.c : sr1.d;
        if ((interfaceC6578pS1.a() ? interfaceC6578pS1.f() : interfaceC6578pS1.i()) != sr1.b) {
            return sr1.a(i);
        }
        InterfaceC6021nE0 d = AbstractC3102bZ2.d(new OR0(sr1, i));
        InterfaceC6021nE0 d2 = AbstractC3102bZ2.d(new YR1(sr1, i, interfaceC6578pS1.a() ? sr1.d : sr1.c, interfaceC6578pS1, d));
        if (sr1.a != vr1.c) {
            return (VR1) d2.getValue();
        }
        int i2 = sr1.e;
        if (i == i2) {
            return vr1;
        }
        C2332Wk2 c2332Wk2 = sr1.f;
        if (((Number) d.getValue()).intValue() != c2332Wk2.f(i2)) {
            return (VR1) d2.getValue();
        }
        int i3 = vr1.b;
        long l = c2332Wk2.l(i3);
        boolean a = interfaceC6578pS1.a();
        if (i2 != -1) {
            if (i != i2) {
                if (!(a ^ (sr1.b() == 1))) {
                }
            }
            return sr1.a(i);
        }
        int i4 = C4904il2.c;
        return (i3 == ((int) (l >> 32)) || i3 == ((int) (l & 4294967295L))) ? (VR1) d2.getValue() : sr1.a(i);
    }

    public static void e(long[] jArr, long[] jArr2, boolean[] zArr, ArrayList arrayList, ArrayList arrayList2) {
        int[] iArr = new int[40];
        int i = 0;
        for (int i2 = 0; i2 < 20; i2++) {
            int i3 = i2 * 2;
            iArr[i3] = (int) jArr[i2];
            iArr[i3 + 1] = (int) jArr2[i2];
            if (zArr[i2]) {
                i |= 1 << i2;
            }
        }
        arrayList.add(iArr);
        arrayList2.add(Integer.valueOf(i));
    }

    public static final VR1 f(SR1 sr1, boolean z, boolean z2, int i, InterfaceC1833Rq interfaceC1833Rq) {
        long j;
        int i2 = z2 ? sr1.c : sr1.d;
        if (i != sr1.b) {
            return sr1.a(i2);
        }
        long h = interfaceC1833Rq.h(sr1, i2);
        if (z ^ z2) {
            int i3 = C4904il2.c;
            j = h >> 32;
        } else {
            int i4 = C4904il2.c;
            j = 4294967295L & h;
        }
        return sr1.a((int) j);
    }

    public static long g(long j, long j2) {
        return j2 >= 0 ? ((j * j2) + 16383) / 16384 : -(((j * (-j2)) + 16383) / 16384);
    }

    public static final VR1 h(VR1 vr1, SR1 sr1, int i) {
        return new VR1(sr1.f.a(i), i, vr1.c);
    }

    public static void i(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, boolean[] zArr, int i, ArrayList arrayList, ArrayList arrayList2) {
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (zArr[i2]) {
                for (int i3 = 0; i3 < 4; i3++) {
                    long j = jArr[i2];
                    long[] jArr5 = AbstractC2127Ul1.a;
                    long j2 = j - jArr5[i3];
                    if (j2 < 91136 && (-j2) < 91136) {
                        long j3 = jArr2[i2];
                        long[] jArr6 = AbstractC2127Ul1.b;
                        long j4 = j3 - jArr6[i3];
                        if (j4 < 91136 && (-j4) < 91136) {
                            if ((j4 * j4) + (j2 * j2) < 8305770496L) {
                                zArr[i2] = false;
                                jArr3[i2] = 0;
                                jArr4[i2] = 0;
                                jArr[i2] = jArr5[i3];
                                jArr2[i2] = jArr6[i3];
                                arrayList.add(Integer.valueOf(i2));
                                arrayList2.add(Integer.valueOf(i));
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
}
