package defpackage;

import androidx.compose.foundation.layout.d;
import androidx.compose.material3.MinimumInteractiveModifier;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;

/* renamed from: d12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3466d12 {
    public static final float a = AbstractC4218g12.d;
    public static final float b;
    public static final long c;
    public static final float d;
    public static final float e;

    static {
        float f = AbstractC4218g12.c;
        b = f;
        c = AbstractC3042bK2.a(f, AbstractC4218g12.b);
        d = AbstractC4218g12.a;
        e = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(float f, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, ZG zg, int i, InterfaceC0439Ef0 interfaceC0439Ef0, R02 r02, C7121rd1 c7121rd1, TO to, int i2, int i3) {
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i5;
        int i6;
        int i7;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i8;
        Object Q;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C7121rd1 c7121rd12;
        boolean z2;
        InterfaceC0216Cb1 interfaceC0216Cb14;
        int i9;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        boolean z3;
        C7121rd1 c7121rd13;
        C5276kF1 v;
        to.d0(-202044027);
        if ((i2 & 6) == 0) {
            i4 = (to.d(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i4 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            int i11 = i4 | 3072;
            if ((i2 & 24576) == 0) {
                i11 |= to.g(zg) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i11 |= 196608;
            } else if ((196608 & i2) == 0) {
                i6 = i;
                i11 |= to.e(i6) ? 131072 : 65536;
                i7 = i3 & 64;
                if (i7 != 0) {
                    i11 |= 1572864;
                } else if ((1572864 & i2) == 0) {
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                    i11 |= to.i(interfaceC0439Ef02) ? 1048576 : 524288;
                    if ((12582912 & i2) == 0) {
                        i11 |= to.g(r02) ? 8388608 : 4194304;
                    }
                    i8 = i11 | 100663296;
                    if ((38347923 & i8) == 38347922 || !to.F()) {
                        to.X();
                        if ((i2 & 1) != 0 || to.D()) {
                            InterfaceC0216Cb1 interfaceC0216Cb15 = i10 == 0 ? C9113zb1.b : interfaceC0216Cb12;
                            if (i5 != 0) {
                                i6 = 0;
                            }
                            if (i7 != 0) {
                                interfaceC0439Ef02 = null;
                            }
                            Q = to.Q();
                            if (Q == OO.a) {
                                Q = AbstractC6454oy.b(to);
                            }
                            interfaceC0216Cb13 = interfaceC0216Cb15;
                            c7121rd12 = (C7121rd1) Q;
                            z2 = true;
                        } else {
                            to.V();
                            z2 = z;
                            c7121rd12 = c7121rd1;
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                        }
                        int i12 = i6;
                        InterfaceC0439Ef0 interfaceC0439Ef04 = interfaceC0439Ef02;
                        to.s();
                        int i13 = i8 >> 6;
                        b(f, interfaceC0543Ff0, interfaceC0216Cb13, z2, interfaceC0439Ef04, r02, c7121rd12, i12, AbstractC1416Np2.o(308249025, to, new C7988v60(c7121rd12, r02, z2, 4)), AbstractC1416Np2.o(-1843234110, to, new C5115jc(z2, r02, 6)), zg, to, (i8 & 14) | 905969664 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i13) | (458752 & i13) | (i13 & 3670016) | ((i8 << 6) & 29360128), (i8 >> 12) & 14);
                        interfaceC0216Cb14 = interfaceC0216Cb13;
                        i9 = i12;
                        interfaceC0439Ef03 = interfaceC0439Ef04;
                        z3 = z2;
                        c7121rd13 = c7121rd12;
                    } else {
                        to.V();
                        c7121rd13 = c7121rd1;
                        interfaceC0216Cb14 = interfaceC0216Cb12;
                        interfaceC0439Ef03 = interfaceC0439Ef02;
                        i9 = i6;
                        z3 = z;
                    }
                    v = to.v();
                    if (v == null) {
                        v.d = new X02(f, interfaceC0543Ff0, interfaceC0216Cb14, z3, zg, i9, interfaceC0439Ef03, r02, c7121rd13, i2, i3);
                        return;
                    }
                    return;
                }
                interfaceC0439Ef02 = interfaceC0439Ef0;
                if ((12582912 & i2) == 0) {
                }
                i8 = i11 | 100663296;
                if ((38347923 & i8) == 38347922) {
                }
                to.X();
                if ((i2 & 1) != 0) {
                }
                if (i10 == 0) {
                }
                if (i5 != 0) {
                }
                if (i7 != 0) {
                }
                Q = to.Q();
                if (Q == OO.a) {
                }
                interfaceC0216Cb13 = interfaceC0216Cb15;
                c7121rd12 = (C7121rd1) Q;
                z2 = true;
                int i122 = i6;
                InterfaceC0439Ef0 interfaceC0439Ef042 = interfaceC0439Ef02;
                to.s();
                int i132 = i8 >> 6;
                b(f, interfaceC0543Ff0, interfaceC0216Cb13, z2, interfaceC0439Ef042, r02, c7121rd12, i122, AbstractC1416Np2.o(308249025, to, new C7988v60(c7121rd12, r02, z2, 4)), AbstractC1416Np2.o(-1843234110, to, new C5115jc(z2, r02, 6)), zg, to, (i8 & 14) | 905969664 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i132) | (458752 & i132) | (i132 & 3670016) | ((i8 << 6) & 29360128), (i8 >> 12) & 14);
                interfaceC0216Cb14 = interfaceC0216Cb13;
                i9 = i122;
                interfaceC0439Ef03 = interfaceC0439Ef042;
                z3 = z2;
                c7121rd13 = c7121rd12;
                v = to.v();
                if (v == null) {
                }
            }
            i6 = i;
            i7 = i3 & 64;
            if (i7 != 0) {
            }
            interfaceC0439Ef02 = interfaceC0439Ef0;
            if ((12582912 & i2) == 0) {
            }
            i8 = i11 | 100663296;
            if ((38347923 & i8) == 38347922) {
            }
            to.X();
            if ((i2 & 1) != 0) {
            }
            if (i10 == 0) {
            }
            if (i5 != 0) {
            }
            if (i7 != 0) {
            }
            Q = to.Q();
            if (Q == OO.a) {
            }
            interfaceC0216Cb13 = interfaceC0216Cb15;
            c7121rd12 = (C7121rd1) Q;
            z2 = true;
            int i1222 = i6;
            InterfaceC0439Ef0 interfaceC0439Ef0422 = interfaceC0439Ef02;
            to.s();
            int i1322 = i8 >> 6;
            b(f, interfaceC0543Ff0, interfaceC0216Cb13, z2, interfaceC0439Ef0422, r02, c7121rd12, i1222, AbstractC1416Np2.o(308249025, to, new C7988v60(c7121rd12, r02, z2, 4)), AbstractC1416Np2.o(-1843234110, to, new C5115jc(z2, r02, 6)), zg, to, (i8 & 14) | 905969664 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i1322) | (458752 & i1322) | (i1322 & 3670016) | ((i8 << 6) & 29360128), (i8 >> 12) & 14);
            interfaceC0216Cb14 = interfaceC0216Cb13;
            i9 = i1222;
            interfaceC0439Ef03 = interfaceC0439Ef0422;
            z3 = z2;
            c7121rd13 = c7121rd12;
            v = to.v();
            if (v == null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        int i112 = i4 | 3072;
        if ((i2 & 24576) == 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 64;
        if (i7 != 0) {
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        if ((12582912 & i2) == 0) {
        }
        i8 = i112 | 100663296;
        if ((38347923 & i8) == 38347922) {
        }
        to.X();
        if ((i2 & 1) != 0) {
        }
        if (i10 == 0) {
        }
        if (i5 != 0) {
        }
        if (i7 != 0) {
        }
        Q = to.Q();
        if (Q == OO.a) {
        }
        interfaceC0216Cb13 = interfaceC0216Cb15;
        c7121rd12 = (C7121rd1) Q;
        z2 = true;
        int i12222 = i6;
        InterfaceC0439Ef0 interfaceC0439Ef04222 = interfaceC0439Ef02;
        to.s();
        int i13222 = i8 >> 6;
        b(f, interfaceC0543Ff0, interfaceC0216Cb13, z2, interfaceC0439Ef04222, r02, c7121rd12, i12222, AbstractC1416Np2.o(308249025, to, new C7988v60(c7121rd12, r02, z2, 4)), AbstractC1416Np2.o(-1843234110, to, new C5115jc(z2, r02, 6)), zg, to, (i8 & 14) | 905969664 | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i13222) | (458752 & i13222) | (i13222 & 3670016) | ((i8 << 6) & 29360128), (i8 >> 12) & 14);
        interfaceC0216Cb14 = interfaceC0216Cb13;
        i9 = i12222;
        interfaceC0439Ef03 = interfaceC0439Ef04222;
        z3 = z2;
        c7121rd13 = c7121rd12;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(float f, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, R02 r02, C7121rd1 c7121rd1, int i, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, ZG zg, TO to, int i2, int i3) {
        int i4;
        int i5;
        to.d0(1191170377);
        if ((i2 & 6) == 0) {
            i4 = (to.d(f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= to.g(r02) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= to.g(c7121rd1) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= to.e(i) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= to.i(interfaceC1063Kf0) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= to.i(interfaceC1063Kf02) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (to.g(zg) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 3) == 2 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i2 & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            boolean z2 = ((29360128 & i4) == 8388608) | ((((i5 & 14) ^ 6) > 4 && to.g(zg)) || (i5 & 6) == 4);
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C3967f12(f, i, interfaceC0439Ef0, zg);
                to.l0(Q);
            }
            C3967f12 c3967f12 = (C3967f12) Q;
            c3967f12.O = interfaceC0439Ef0;
            c3967f12.R = interfaceC0543Ff0;
            c3967f12.d(f);
            int i6 = ((i4 >> 3) & 1008) | ((i4 >> 6) & 57344);
            int i7 = i4 >> 9;
            c(c3967f12, interfaceC0216Cb1, z, null, c7121rd1, interfaceC1063Kf0, interfaceC1063Kf02, to, i6 | (458752 & i7) | (i7 & 3670016));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new Y02(f, interfaceC0543Ff0, interfaceC0216Cb1, z, interfaceC0439Ef0, r02, c7121rd1, i, interfaceC1063Kf0, interfaceC1063Kf02, zg, i2, i3);
        }
    }

    public static final void c(C3967f12 c3967f12, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, R02 r02, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, TO to, int i) {
        int i2;
        int i3;
        R02 e2;
        R02 r022;
        to.d0(-1303883986);
        if ((i & 6) == 0) {
            i2 = (to.i(c3967f12) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.g(c7121rd1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.i(interfaceC1063Kf02) ? 1048576 : 524288;
        }
        if ((599187 & i2) == 599186 && to.F()) {
            to.V();
            r022 = r02;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                W02 w02 = W02.a;
                i3 = i2 & (-7169);
                e2 = W02.e((C4547hL) to.l(AbstractC4798iL.a));
            } else {
                to.V();
                i3 = i2 & (-7169);
                e2 = r02;
            }
            to.s();
            if (c3967f12.N < 0) {
                throw new IllegalArgumentException("steps should be >= 0".toString());
            }
            int i4 = i3 >> 3;
            d(interfaceC0216Cb1, c3967f12, z, c7121rd1, interfaceC1063Kf0, interfaceC1063Kf02, to, (i3 & 896) | (i4 & 14) | ((i3 << 3) & 112) | (i4 & 7168) | (57344 & i4) | (i4 & 458752));
            r022 = e2;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4619hd(c3967f12, interfaceC0216Cb1, z, r022, c7121rd1, interfaceC1063Kf0, interfaceC1063Kf02, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0175, code lost:
    
        if (r6 == r3) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r17v2, types: [androidx.compose.ui.input.pointer.SuspendPointerInputElement] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(InterfaceC0216Cb1 interfaceC0216Cb1, C3967f12 c3967f12, boolean z, C7121rd1 c7121rd1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1063Kf0 interfaceC1063Kf02, TO to, int i) {
        int i2;
        CS cs;
        C9113zb1 c9113zb1;
        int i3;
        C9113zb1 c9113zb12;
        C0767Hj0 c0767Hj0;
        boolean z2;
        to.d0(1390990089);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c3967f12) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c7121rd1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC1063Kf02) ? 131072 : 65536;
        }
        int i4 = i2;
        if ((i4 & 74899) == 74898 && to.F()) {
            to.V();
        } else {
            c3967f12.U = to.l(AbstractC3560dP.l) == HD0.O;
            C9113zb1 c9113zb13 = C9113zb1.b;
            if (z) {
                C3215c12 c3215c12 = new C3215c12(c3967f12, null);
                HA1 ha1 = AbstractC8372wd2.a;
                cs = null;
                c9113zb1 = c9113zb13;
                i3 = 2;
                c9113zb12 = new SuspendPointerInputElement(c3967f12, c7121rd1, null, c3215c12, 4);
            } else {
                cs = null;
                c9113zb1 = c9113zb13;
                i3 = 2;
                c9113zb12 = c9113zb1;
            }
            EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
            boolean z3 = c3967f12.U;
            boolean booleanValue = ((Boolean) c3967f12.X.getValue()).booleanValue();
            boolean i5 = to.i(c3967f12);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (i5 || Q == c0767Hj02) {
                Q = new MU(c3967f12, cs, i3);
                to.l0(Q);
            }
            ?? r17 = cs;
            InterfaceC0216Cb1 a2 = N00.a(c9113zb1, c3967f12, enumC2135Un1, z, c7121rd1, booleanValue, (InterfaceC1063Kf0) Q, z3, 32);
            C3356ca2 c3356ca2 = AbstractC1346My0.a;
            InterfaceC0216Cb1 k = AbstractC6832qT1.b(d.k(interfaceC0216Cb1.k(MinimumInteractiveModifier.b), b, a, 0.0f, 0.0f, 12), false, new AQ0(z, c3967f12, i3)).k(H1.b);
            float h = c3967f12.Q.h();
            ZG zg = c3967f12.P;
            C8017vD1 c8017vD1 = new C8017vD1(h, new ZG(zg.a, zg.b), c3967f12.N);
            int i6 = 1;
            InterfaceC0216Cb1 k2 = androidx.compose.foundation.d.a(AbstractC6832qT1.b(k, true, c8017vD1), z, c7121rd1).k(c9113zb12).k(a2);
            boolean i7 = to.i(c3967f12);
            Object Q2 = to.Q();
            if (i7) {
                c0767Hj0 = c0767Hj02;
            } else {
                c0767Hj0 = c0767Hj02;
            }
            Q2 = new C4540hJ0(c3967f12, i6);
            to.l0(Q2);
            I61 i61 = (I61) Q2;
            int i8 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, k2);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw r17;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, i61);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h2);
            C9113zb1 c9113zb14 = c9113zb1;
            InterfaceC0216Cb1 t = d.t(a.c(c9113zb14, S02.N));
            boolean i9 = to.i(c3967f12);
            Object Q3 = to.Q();
            if (i9 || Q3 == c0767Hj0) {
                z2 = false;
                Q3 = new Z02(c3967f12, 0 == true ? 1 : 0);
                to.l0(Q3);
            } else {
                z2 = false;
            }
            InterfaceC0216Cb1 e2 = a.e(t, (InterfaceC0543Ff0) Q3);
            C2657Zo c2657Zo = C7363sb1.O;
            I61 e3 = AbstractC5426kr.e(c2657Zo, z2);
            int i10 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, e2);
            if (!z4) {
                AbstractC7216s03.c();
                throw r17;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e3);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                AbstractC4244g8.n(i10, to, i10, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            int i11 = (i4 >> 3) & 14;
            interfaceC1063Kf0.i(c3967f12, to, Integer.valueOf(((i4 >> 9) & 112) | i11));
            to.r(true);
            InterfaceC0216Cb1 c2 = a.c(c9113zb14, S02.O);
            I61 e4 = AbstractC5426kr.e(c2657Zo, false);
            int i12 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c2);
            if (!z4) {
                AbstractC7216s03.c();
                throw r17;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e4);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                AbstractC4244g8.n(i12, to, i12, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            interfaceC1063Kf02.i(c3967f12, to, Integer.valueOf(i11 | ((i4 >> 12) & 112)));
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(interfaceC0216Cb1, c3967f12, z, c7121rd1, interfaceC1063Kf0, interfaceC1063Kf02, i, 5);
        }
    }

    public static final float e(float f, float f2, float f3, float[] fArr) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f4 = fArr[0];
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f4);
            } else {
                float abs = Math.abs(G03.k(f2, f3, f4) - f);
                C8954yy0 it = new C8704xy0(1, length, 1).iterator();
                while (it.P) {
                    float f5 = fArr[it.a()];
                    float abs2 = Math.abs(G03.k(f2, f3, f5) - f);
                    if (Float.compare(abs, abs2) > 0) {
                        f4 = f5;
                        abs = abs2;
                    }
                }
                valueOf = Float.valueOf(f4);
            }
        }
        return valueOf != null ? G03.k(f2, f3, valueOf.floatValue()) : f;
    }
}
