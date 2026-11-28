package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: xb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8611xb {
    public static final C3005bB1 a = new C3005bB1(true, 14);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, C3816eQ1 c3816eQ1, C3005bB1 c3005bB1, InterfaceC5352kY1 interfaceC5352kY1, long j2, float f, float f2, C0794Hq c0794Hq, C5802mM c5802mM, TO to, int i, int i2, int i3) {
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        long floatToRawIntBits;
        C3816eQ1 d;
        C3005bB1 c3005bB12;
        InterfaceC5352kY1 a2;
        float f3;
        float f4;
        int i6;
        long j3;
        C0794Hq c0794Hq2;
        Object Q;
        Object obj;
        C1783Rd1 c1783Rd1;
        Object Q2;
        C3005bB1 c3005bB13;
        boolean g;
        Object Q3;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        float f5;
        long j4;
        C3005bB1 c3005bB14;
        C3816eQ1 c3816eQ12;
        InterfaceC5352kY1 interfaceC5352kY12;
        float f6;
        C0794Hq c0794Hq3;
        long j5;
        C5276kF1 v;
        to.d0(1431928300);
        if ((i & 6) == 0) {
            i4 = (to.h(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i4 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            int i8 = i4 | 3072;
            if ((i & 24576) == 0) {
                i8 = i4 | 11264;
            }
            int i9 = 196608 | i8;
            if ((1572864 & i) == 0) {
                i9 = 720896 | i8;
            }
            if ((12582912 & i) == 0) {
                i9 |= 4194304;
            }
            i5 = i9 | 905969664;
            int i10 = i2 | 6;
            if ((i2 & 48) == 0) {
                i10 |= to.i(c5802mM) ? 32 : 16;
            }
            if ((306783379 & i5) != 306783378 && (i10 & 19) == 18 && to.F()) {
                to.V();
                j5 = j;
                c3816eQ12 = c3816eQ1;
                c3005bB14 = c3005bB1;
                j4 = j2;
                f5 = f;
                f6 = f2;
                c0794Hq3 = c0794Hq;
                interfaceC0216Cb14 = interfaceC0216Cb12;
                interfaceC5352kY12 = interfaceC5352kY1;
            } else {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    interfaceC0216Cb13 = i7 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                    float f7 = 0;
                    floatToRawIntBits = (Float.floatToRawIntBits(f7) & 4294967295L) | (Float.floatToRawIntBits(f7) << 32);
                    d = FY2.d(0, to, 0, 1);
                    c3005bB12 = a;
                    float f8 = Q81.a;
                    a2 = AbstractC6352oY1.a(AbstractC5502l91.b, to);
                    long d2 = AbstractC4798iL.d(37, to);
                    f3 = Q81.a;
                    f4 = Q81.b;
                    i6 = i5 & (-33087489);
                    j3 = d2;
                    c0794Hq2 = null;
                } else {
                    to.V();
                    int i11 = i5 & (-33087489);
                    floatToRawIntBits = j;
                    c3005bB12 = c3005bB1;
                    a2 = interfaceC5352kY1;
                    j3 = j2;
                    f3 = f;
                    f4 = f2;
                    c0794Hq2 = c0794Hq;
                    i6 = i11;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    d = c3816eQ1;
                }
                to.s();
                Q = to.Q();
                obj = OO.a;
                if (Q == obj) {
                    Q = new C1783Rd1(Boolean.FALSE);
                    to.l0(Q);
                }
                c1783Rd1 = (C1783Rd1) Q;
                c1783Rd1.c.setValue(Boolean.valueOf(z));
                if (!((Boolean) c1783Rd1.b.getValue()).booleanValue() || ((Boolean) c1783Rd1.c.getValue()).booleanValue()) {
                    Q2 = to.Q();
                    if (Q2 == obj) {
                        Q2 = AbstractC6217o03.g(new C0269Co2(C0269Co2.b), C7562tO2.d0);
                        to.l0(Q2);
                    }
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
                    PW pw = (PW) to.l(AbstractC3560dP.f);
                    c3005bB13 = c3005bB12;
                    g = ((i6 & 7168) != 2048) | to.g(pw);
                    Q3 = to.Q();
                    if (!g || Q3 == obj) {
                        Q3 = new D10(floatToRawIntBits, pw, new C7225s3(interfaceC1367Nd1, 1));
                        to.l0(Q3);
                    }
                    AbstractC2293Wb.a((D10) Q3, interfaceC0439Ef0, c3005bB13, AbstractC1416Np2.o(2126968933, to, new C7861ub(interfaceC0216Cb13, c1783Rd1, interfaceC1367Nd1, d, a2, j3, f3, f4, c0794Hq2, c5802mM)), to, (i6 & 112) | 3072 | ((i6 >> 9) & 896), 0);
                } else {
                    c3005bB13 = c3005bB12;
                }
                interfaceC0216Cb14 = interfaceC0216Cb13;
                f5 = f3;
                j4 = j3;
                long j6 = floatToRawIntBits;
                c3005bB14 = c3005bB13;
                c3816eQ12 = d;
                interfaceC5352kY12 = a2;
                f6 = f4;
                c0794Hq3 = c0794Hq2;
                j5 = j6;
            }
            v = to.v();
            if (v == null) {
                v.d = new C8111vb(z, interfaceC0439Ef0, interfaceC0216Cb14, j5, c3816eQ12, c3005bB14, interfaceC5352kY12, j4, f5, f6, c0794Hq3, c5802mM, i, i2, i3);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        int i82 = i4 | 3072;
        if ((i & 24576) == 0) {
        }
        int i92 = 196608 | i82;
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i5 = i92 | 905969664;
        int i102 = i2 | 6;
        if ((i2 & 48) == 0) {
        }
        if ((306783379 & i5) != 306783378) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i7 == 0) {
        }
        float f72 = 0;
        floatToRawIntBits = (Float.floatToRawIntBits(f72) & 4294967295L) | (Float.floatToRawIntBits(f72) << 32);
        d = FY2.d(0, to, 0, 1);
        c3005bB12 = a;
        float f82 = Q81.a;
        a2 = AbstractC6352oY1.a(AbstractC5502l91.b, to);
        long d22 = AbstractC4798iL.d(37, to);
        f3 = Q81.a;
        f4 = Q81.b;
        i6 = i5 & (-33087489);
        j3 = d22;
        c0794Hq2 = null;
        to.s();
        Q = to.Q();
        obj = OO.a;
        if (Q == obj) {
        }
        c1783Rd1 = (C1783Rd1) Q;
        c1783Rd1.c.setValue(Boolean.valueOf(z));
        if (((Boolean) c1783Rd1.b.getValue()).booleanValue()) {
        }
        Q2 = to.Q();
        if (Q2 == obj) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q2;
        PW pw2 = (PW) to.l(AbstractC3560dP.f);
        c3005bB13 = c3005bB12;
        g = ((i6 & 7168) != 2048) | to.g(pw2);
        Q3 = to.Q();
        if (!g) {
        }
        Q3 = new D10(floatToRawIntBits, pw2, new C7225s3(interfaceC1367Nd12, 1));
        to.l0(Q3);
        AbstractC2293Wb.a((D10) Q3, interfaceC0439Ef0, c3005bB13, AbstractC1416Np2.o(2126968933, to, new C7861ub(interfaceC0216Cb13, c1783Rd1, interfaceC1367Nd12, d, a2, j3, f3, f4, c0794Hq2, c5802mM)), to, (i6 & 112) | 3072 | ((i6 >> 9) & 896), 0);
        interfaceC0216Cb14 = interfaceC0216Cb13;
        f5 = f3;
        j4 = j3;
        long j62 = floatToRawIntBits;
        c3005bB14 = c3005bB13;
        c3816eQ12 = d;
        interfaceC5352kY12 = a2;
        f6 = f4;
        c0794Hq3 = c0794Hq2;
        j5 = j62;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C5802mM c5802mM, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, boolean z, R81 r81, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, TO to, int i, int i2) {
        int i3;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        int i4;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        int i5;
        R81 r812;
        boolean z2;
        int i6;
        InterfaceC0959Jf0 interfaceC0959Jf05;
        InterfaceC8669xp1 interfaceC8669xp12;
        R81 r813;
        InterfaceC0959Jf0 interfaceC0959Jf06;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C7121rd1 c7121rd12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC0959Jf0 interfaceC0959Jf07;
        boolean z3;
        R81 r814;
        InterfaceC8669xp1 interfaceC8669xp13;
        C7121rd1 c7121rd13;
        C5276kF1 v;
        to.d0(1826340448);
        if ((i & 6) == 0) {
            i3 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i7 = i3 | 384;
        int i8 = i2 & 8;
        if (i8 != 0) {
            i7 = i3 | 3456;
        } else if ((i & 3072) == 0) {
            interfaceC0959Jf03 = interfaceC0959Jf0;
            i7 |= to.i(interfaceC0959Jf03) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i7 |= 24576;
            } else if ((i & 24576) == 0) {
                interfaceC0959Jf04 = interfaceC0959Jf02;
                i7 |= to.i(interfaceC0959Jf04) ? 16384 : 8192;
                int i9 = 196608 | i7;
                if ((1572864 & i) == 0) {
                    i9 = 720896 | i7;
                }
                i5 = 113246208 | i9;
                if ((38347923 & i5) == 38347922 || !to.F()) {
                    to.X();
                    if ((i & 1) != 0 || to.D()) {
                        C9113zb1 c9113zb1 = C9113zb1.b;
                        if (i8 != 0) {
                            interfaceC0959Jf03 = null;
                        }
                        if (i4 != 0) {
                            interfaceC0959Jf04 = null;
                        }
                        float f = Q81.a;
                        C4547hL c4547hL = (C4547hL) to.l(AbstractC4798iL.a);
                        r812 = c4547hL.S;
                        if (r812 == null) {
                            r812 = new R81(AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.i), AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.j), AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.k), ZK.b(AbstractC8040vJ0.a, AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.f)), ZK.b(AbstractC8040vJ0.b, AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.g)), ZK.b(AbstractC8040vJ0.c, AbstractC4798iL.c(c4547hL, AbstractC8040vJ0.h)));
                            c4547hL.S = r812;
                        }
                        z2 = true;
                        i6 = i5 & (-3670017);
                        interfaceC0959Jf05 = interfaceC0959Jf03;
                        interfaceC8669xp12 = Q81.c;
                        r813 = r812;
                        interfaceC0959Jf06 = interfaceC0959Jf04;
                        interfaceC0216Cb12 = c9113zb1;
                        c7121rd12 = null;
                    } else {
                        to.V();
                        i6 = i5 & (-3670017);
                        interfaceC0216Cb12 = interfaceC0216Cb1;
                        z2 = z;
                        r813 = r81;
                        interfaceC8669xp12 = interfaceC8669xp1;
                        c7121rd12 = c7121rd1;
                        interfaceC0959Jf05 = interfaceC0959Jf03;
                        interfaceC0959Jf06 = interfaceC0959Jf04;
                    }
                    to.s();
                    W81.b(c5802mM, interfaceC0439Ef0, interfaceC0216Cb12, interfaceC0959Jf05, interfaceC0959Jf06, z2, r813, interfaceC8669xp12, c7121rd12, to, i6 & 268435454);
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    interfaceC0959Jf07 = interfaceC0959Jf05;
                    interfaceC0959Jf04 = interfaceC0959Jf06;
                    z3 = z2;
                    r814 = r813;
                    interfaceC8669xp13 = interfaceC8669xp12;
                    c7121rd13 = c7121rd12;
                } else {
                    to.V();
                    interfaceC0216Cb13 = interfaceC0216Cb1;
                    z3 = z;
                    r814 = r81;
                    interfaceC8669xp13 = interfaceC8669xp1;
                    c7121rd13 = c7121rd1;
                    interfaceC0959Jf07 = interfaceC0959Jf03;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C8361wb(c5802mM, interfaceC0439Ef0, interfaceC0216Cb13, interfaceC0959Jf07, interfaceC0959Jf04, z3, r814, interfaceC8669xp13, c7121rd13, i, i2);
                    return;
                }
                return;
            }
            interfaceC0959Jf04 = interfaceC0959Jf02;
            int i92 = 196608 | i7;
            if ((1572864 & i) == 0) {
            }
            i5 = 113246208 | i92;
            if ((38347923 & i5) == 38347922) {
            }
            to.X();
            if ((i & 1) != 0) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            float f2 = Q81.a;
            C4547hL c4547hL2 = (C4547hL) to.l(AbstractC4798iL.a);
            r812 = c4547hL2.S;
            if (r812 == null) {
            }
            z2 = true;
            i6 = i5 & (-3670017);
            interfaceC0959Jf05 = interfaceC0959Jf03;
            interfaceC8669xp12 = Q81.c;
            r813 = r812;
            interfaceC0959Jf06 = interfaceC0959Jf04;
            interfaceC0216Cb12 = c9113zb12;
            c7121rd12 = null;
            to.s();
            W81.b(c5802mM, interfaceC0439Ef0, interfaceC0216Cb12, interfaceC0959Jf05, interfaceC0959Jf06, z2, r813, interfaceC8669xp12, c7121rd12, to, i6 & 268435454);
            interfaceC0216Cb13 = interfaceC0216Cb12;
            interfaceC0959Jf07 = interfaceC0959Jf05;
            interfaceC0959Jf04 = interfaceC0959Jf06;
            z3 = z2;
            r814 = r813;
            interfaceC8669xp13 = interfaceC8669xp12;
            c7121rd13 = c7121rd12;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0959Jf03 = interfaceC0959Jf0;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        interfaceC0959Jf04 = interfaceC0959Jf02;
        int i922 = 196608 | i7;
        if ((1572864 & i) == 0) {
        }
        i5 = 113246208 | i922;
        if ((38347923 & i5) == 38347922) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        float f22 = Q81.a;
        C4547hL c4547hL22 = (C4547hL) to.l(AbstractC4798iL.a);
        r812 = c4547hL22.S;
        if (r812 == null) {
        }
        z2 = true;
        i6 = i5 & (-3670017);
        interfaceC0959Jf05 = interfaceC0959Jf03;
        interfaceC8669xp12 = Q81.c;
        r813 = r812;
        interfaceC0959Jf06 = interfaceC0959Jf04;
        interfaceC0216Cb12 = c9113zb122;
        c7121rd12 = null;
        to.s();
        W81.b(c5802mM, interfaceC0439Ef0, interfaceC0216Cb12, interfaceC0959Jf05, interfaceC0959Jf06, z2, r813, interfaceC8669xp12, c7121rd12, to, i6 & 268435454);
        interfaceC0216Cb13 = interfaceC0216Cb12;
        interfaceC0959Jf07 = interfaceC0959Jf05;
        interfaceC0959Jf04 = interfaceC0959Jf06;
        z3 = z2;
        r814 = r813;
        interfaceC8669xp13 = interfaceC8669xp12;
        c7121rd13 = c7121rd12;
        v = to.v();
        if (v != null) {
        }
    }
}
