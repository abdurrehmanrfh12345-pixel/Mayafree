package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.WeakHashMap;

/* renamed from: xf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8629xf1 {
    public static final float a = 400;
    public static final float b = 240;
    public static final C0793Hp2 c = new C0793Hp2(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, (InterfaceC5223k20) null, 6);

    public static final void a(float f, int i, long j, long j2, C5802mM c5802mM, TO to, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, OD2 od2) {
        int i2;
        to.d0(-151557245);
        if ((i & 6) == 0) {
            i2 = (to.g(null) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(od2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(interfaceC5352kY1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.f(j) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.f(j2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= to.d(f) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= to.i(c5802mM) ? 8388608 : 4194304;
        }
        if ((4793491 & i2) == 4793490 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            int i3 = i2 >> 6;
            AbstractC3118bd2.a(d.o(interfaceC0216Cb1, b, 0.0f, AbstractC4467h10.b, 10).k(C9113zb1.b).k(d.b), interfaceC5352kY1, j, j2, f, 0.0f, null, AbstractC1416Np2.o(669057502, to, new K8(to.l(AbstractC3560dP.l) == HD0.O, od2, c5802mM)), to, (i3 & 112) | 12582912 | (i3 & 896) | (i3 & 7168) | (i3 & 57344), 96);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7129rf1(od2, interfaceC0216Cb1, interfaceC5352kY1, j, j2, f, c5802mM, i);
        }
    }

    public static final void b(float f, int i, long j, long j2, C5802mM c5802mM, TO to, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC5352kY1 interfaceC5352kY1, OD2 od2) {
        int i2;
        long b2;
        OD2 gi0;
        InterfaceC5352kY1 interfaceC5352kY12;
        float f2;
        int i3;
        float f3;
        InterfaceC5352kY1 interfaceC5352kY13;
        OD2 od22;
        long j3;
        to.d0(1001163336);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= 1024;
        }
        int i4 = i2 | 24576;
        if ((196608 & i) == 0) {
            i4 = 90112 | i2;
        }
        if ((1572864 & i) == 0) {
            i4 |= to.i(c5802mM) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && to.F()) {
            to.V();
            f3 = f;
            j3 = j2;
            interfaceC5352kY13 = interfaceC5352kY1;
            od22 = od2;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                float f4 = AbstractC4467h10.a;
                float f5 = AbstractC8879yf1.a;
                InterfaceC5352kY1 a2 = AbstractC6352oY1.a(7, to);
                b2 = AbstractC4798iL.b(j, to);
                float f6 = AbstractC4467h10.a;
                WeakHashMap weakHashMap = C6273oE2.v;
                int i5 = i4 & (-466033);
                gi0 = new GI0(C0555Fi0.h(to).g, ZT2.f | ZT2.a);
                interfaceC5352kY12 = a2;
                f2 = f6;
                i3 = i5;
            } else {
                to.V();
                int i6 = i4 & (-466033);
                b2 = j2;
                interfaceC5352kY12 = interfaceC5352kY1;
                gi0 = od2;
                i3 = i6;
                f2 = f;
            }
            to.s();
            int i7 = i3 << 6;
            a(f2, 6 | (i7 & 896) | (57344 & i7) | (i7 & 3670016) | ((i3 << 3) & 29360128), j, b2, c5802mM, to, interfaceC0216Cb1, interfaceC5352kY12, gi0);
            long j4 = b2;
            f3 = f2;
            interfaceC5352kY13 = interfaceC5352kY12;
            od22 = gi0;
            j3 = j4;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7129rf1(interfaceC0216Cb1, interfaceC5352kY13, j, j3, f3, od22, c5802mM, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0357 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C5802mM c5802mM, InterfaceC0216Cb1 interfaceC0216Cb1, C5218k10 c5218k10, boolean z, long j, C5802mM c5802mM2, TO to, int i) {
        int i2;
        int i3;
        long b2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        Object obj;
        boolean z2;
        boolean g;
        Object Q;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z3;
        Object obj2;
        C6060nO c6060nO;
        Object obj3;
        int i4;
        boolean z4;
        boolean z5;
        Object Q2;
        int i5;
        int i6;
        boolean z6;
        Object Q3;
        boolean g2;
        Object Q4;
        C2559Yp1 c2559Yp1;
        boolean g3;
        Object Q5;
        long j2;
        to.d0(-1169303680);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i7 = i2 | 48;
        if ((i & 384) == 0) {
            i7 |= to.g(c5218k10) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i7 |= to.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i7 |= 8192;
        }
        if ((196608 & i) == 0) {
            i7 |= to.i(c5802mM2) ? 131072 : 65536;
        }
        if ((74899 & i7) == 74898 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            j2 = j;
        } else {
            to.X();
            int i8 = i & 1;
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (i8 == 0 || to.D()) {
                float f = AbstractC4467h10.a;
                i3 = i7 & (-57345);
                b2 = ZK.b(0.32f, AbstractC4798iL.d(30, to));
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                i3 = i7 & (-57345);
                interfaceC0216Cb12 = interfaceC0216Cb1;
                b2 = j;
            }
            int i9 = i3;
            to.s();
            Object Q6 = to.Q();
            Object obj4 = OO.a;
            if (Q6 == obj4) {
                Q6 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            Object obj5 = ((C3810eP) Q6).N;
            Object d = AbstractC6890qi.d(R.string.navigation_menu, to);
            Object obj6 = (PW) to.l(AbstractC3560dP.f);
            Object Q7 = to.Q();
            if (Q7 == obj4) {
                Q7 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q7;
            boolean g4 = to.g(obj6);
            Object Q8 = to.Q();
            if (g4 || Q8 == obj4) {
                Q8 = JT2.k(0.0f);
                to.l0(Q8);
            }
            C2559Yp1 c2559Yp12 = (C2559Yp1) Q8;
            int i10 = (i9 & 896) ^ 384;
            if (i10 <= 256 || !to.g(c5218k10)) {
                obj = d;
                if ((i9 & 384) != 256) {
                    z2 = false;
                    g = z2 | to.g(obj6);
                    Q = to.Q();
                    if (!g || Q == obj4) {
                        Q = new C5982n41(5, c5218k10, obj6);
                        to.l0(Q);
                    }
                    AbstractC6793qJ2.i((InterfaceC0439Ef0) Q, to);
                    boolean z7 = to.l(AbstractC3560dP.l) != HD0.O;
                    InterfaceC0216Cb1 k = interfaceC0216Cb12.k(d.c);
                    C6027nF2 c6027nF2 = c5218k10.a;
                    EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.O;
                    Object obj7 = obj;
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    InterfaceC0216Cb1 a2 = N00.a(k, (C4275gF2) c6027nF2.f, enumC2135Un1, z, null, ((C3419cq1) c6027nF2.l).getValue() == null, new C4499h9(c6027nF2, null), z7, 32);
                    C2657Zo c2657Zo = C7363sb1.O;
                    I61 e = AbstractC5426kr.e(c2657Zo, false);
                    int i11 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, a2);
                    KO.f.getClass();
                    InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
                    z3 = to.a instanceof InterfaceC1693Qh;
                    if (z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef0);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO2 = JO.f;
                    YQ2.c(to, c6060nO2, e);
                    C6060nO c6060nO3 = JO.e;
                    YQ2.c(to, c6060nO3, n);
                    C6060nO c6060nO4 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to, i11, c6060nO4);
                    }
                    C6060nO c6060nO5 = JO.d;
                    YQ2.c(to, c6060nO5, h);
                    I61 e2 = AbstractC5426kr.e(c2657Zo, false);
                    int i12 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(interfaceC0439Ef0);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO2, e2);
                    YQ2.c(to, c6060nO3, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i12))) {
                        AbstractC4244g8.n(i12, to, i12, c6060nO4);
                    }
                    YQ2.c(to, c6060nO5, h2);
                    c5802mM2.j(to, Integer.valueOf((i9 >> 15) & 14));
                    to.r(true);
                    boolean c2 = c5218k10.c();
                    boolean i13 = ((i9 & 7168) == 2048) | ((i10 > 256 && to.g(c5218k10)) || (i9 & 384) == 256) | to.i(obj5);
                    Object Q9 = to.Q();
                    if (i13) {
                        obj2 = obj4;
                    } else {
                        obj2 = obj4;
                        if (Q9 != obj2) {
                            obj3 = obj5;
                            c6060nO = c6060nO4;
                            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q9;
                            boolean g5 = to.g(c2559Yp12);
                            if (i10 > 256 || !to.g(c5218k10)) {
                                i4 = i10;
                                if ((i9 & 384) != 256) {
                                    z4 = false;
                                    z5 = z4 | g5;
                                    Q2 = to.Q();
                                    if (!z5 || Q2 == obj2) {
                                        i5 = 6;
                                        Q2 = new C5982n41(i5, c5218k10, c2559Yp12);
                                        to.l0(Q2);
                                    } else {
                                        i5 = 6;
                                    }
                                    Object obj8 = obj3;
                                    i6 = i4;
                                    C6060nO c6060nO6 = c6060nO;
                                    e(c2, interfaceC0439Ef02, (InterfaceC0439Ef0) Q2, b2, to, 0);
                                    z6 = (i6 <= 256 && to.g(c5218k10)) || (i9 & 384) == 256;
                                    Q3 = to.Q();
                                    if (!z6 || Q3 == obj2) {
                                        Q3 = new C2893ak0(c5218k10, 25);
                                        to.l0(Q3);
                                    }
                                    InterfaceC0216Cb1 i14 = a.i(c9113zb1, (InterfaceC0543Ff0) Q3);
                                    g2 = to.g(obj7) | ((i6 <= 256 && to.g(c5218k10)) || (i9 & 384) == 256) | to.i(obj8);
                                    Q4 = to.Q();
                                    if (!g2 || Q4 == obj2) {
                                        Q4 = new C8036vI0(obj7, c5218k10, (AS) obj8, 10);
                                        to.l0(Q4);
                                    }
                                    boolean z8 = false;
                                    InterfaceC0216Cb1 b3 = AbstractC6832qT1.b(i14, false, (InterfaceC0543Ff0) Q4);
                                    if ((i6 > 256 || !to.g(c5218k10)) && (i9 & 384) != 256) {
                                        c2559Yp1 = c2559Yp12;
                                    } else {
                                        c2559Yp1 = c2559Yp12;
                                        z8 = true;
                                    }
                                    g3 = z8 | to.g(c2559Yp1);
                                    Q5 = to.Q();
                                    if (!g3 || Q5 == obj2) {
                                        Q5 = new C7879uf1(c5218k10, interfaceC1367Nd1, c2559Yp1);
                                        to.l0(Q5);
                                    }
                                    I61 i61 = (I61) Q5;
                                    int i15 = to.P;
                                    InterfaceC3431ct1 n3 = to.n();
                                    InterfaceC0216Cb1 h3 = CP0.h(to, b3);
                                    int i16 = (((i9 & 14) << 6) & 896) | 6;
                                    if (!z3) {
                                        AbstractC7216s03.c();
                                        throw null;
                                    }
                                    to.f0();
                                    if (to.O) {
                                        to.m(interfaceC0439Ef0);
                                    } else {
                                        to.o0();
                                    }
                                    YQ2.c(to, c6060nO2, i61);
                                    YQ2.c(to, c6060nO3, n3);
                                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i15))) {
                                        AbstractC4244g8.n(i15, to, i15, c6060nO6);
                                    }
                                    YQ2.c(to, c6060nO5, h3);
                                    c5802mM.j(to, Integer.valueOf((i16 >> 6) & 14));
                                    to.r(true);
                                    to.r(true);
                                    j2 = b2;
                                }
                            } else {
                                i4 = i10;
                            }
                            z4 = true;
                            z5 = z4 | g5;
                            Q2 = to.Q();
                            if (z5) {
                            }
                            i5 = 6;
                            Q2 = new C5982n41(i5, c5218k10, c2559Yp12);
                            to.l0(Q2);
                            Object obj82 = obj3;
                            i6 = i4;
                            C6060nO c6060nO62 = c6060nO;
                            e(c2, interfaceC0439Ef02, (InterfaceC0439Ef0) Q2, b2, to, 0);
                            if (i6 <= 256) {
                            }
                            Q3 = to.Q();
                            if (!z6) {
                            }
                            Q3 = new C2893ak0(c5218k10, 25);
                            to.l0(Q3);
                            InterfaceC0216Cb1 i142 = a.i(c9113zb1, (InterfaceC0543Ff0) Q3);
                            g2 = to.g(obj7) | ((i6 <= 256 && to.g(c5218k10)) || (i9 & 384) == 256) | to.i(obj82);
                            Q4 = to.Q();
                            if (!g2) {
                            }
                            Q4 = new C8036vI0(obj7, c5218k10, (AS) obj82, 10);
                            to.l0(Q4);
                            boolean z82 = false;
                            InterfaceC0216Cb1 b32 = AbstractC6832qT1.b(i142, false, (InterfaceC0543Ff0) Q4);
                            if (i6 > 256) {
                            }
                            c2559Yp1 = c2559Yp12;
                            g3 = z82 | to.g(c2559Yp1);
                            Q5 = to.Q();
                            if (!g3) {
                            }
                            Q5 = new C7879uf1(c5218k10, interfaceC1367Nd1, c2559Yp1);
                            to.l0(Q5);
                            I61 i612 = (I61) Q5;
                            int i152 = to.P;
                            InterfaceC3431ct1 n32 = to.n();
                            InterfaceC0216Cb1 h32 = CP0.h(to, b32);
                            int i162 = (((i9 & 14) << 6) & 896) | 6;
                            if (!z3) {
                            }
                        }
                    }
                    c6060nO = c6060nO4;
                    obj3 = obj5;
                    Q9 = new C2824aT(z, c5218k10, (AS) obj5, 9);
                    to.l0(Q9);
                    InterfaceC0439Ef0 interfaceC0439Ef022 = (InterfaceC0439Ef0) Q9;
                    boolean g52 = to.g(c2559Yp12);
                    if (i10 > 256) {
                    }
                    i4 = i10;
                    if ((i9 & 384) != 256) {
                    }
                    z4 = true;
                    z5 = z4 | g52;
                    Q2 = to.Q();
                    if (z5) {
                    }
                    i5 = 6;
                    Q2 = new C5982n41(i5, c5218k10, c2559Yp12);
                    to.l0(Q2);
                    Object obj822 = obj3;
                    i6 = i4;
                    C6060nO c6060nO622 = c6060nO;
                    e(c2, interfaceC0439Ef022, (InterfaceC0439Ef0) Q2, b2, to, 0);
                    if (i6 <= 256) {
                    }
                    Q3 = to.Q();
                    if (!z6) {
                    }
                    Q3 = new C2893ak0(c5218k10, 25);
                    to.l0(Q3);
                    InterfaceC0216Cb1 i1422 = a.i(c9113zb1, (InterfaceC0543Ff0) Q3);
                    g2 = to.g(obj7) | ((i6 <= 256 && to.g(c5218k10)) || (i9 & 384) == 256) | to.i(obj822);
                    Q4 = to.Q();
                    if (!g2) {
                    }
                    Q4 = new C8036vI0(obj7, c5218k10, (AS) obj822, 10);
                    to.l0(Q4);
                    boolean z822 = false;
                    InterfaceC0216Cb1 b322 = AbstractC6832qT1.b(i1422, false, (InterfaceC0543Ff0) Q4);
                    if (i6 > 256) {
                    }
                    c2559Yp1 = c2559Yp12;
                    g3 = z822 | to.g(c2559Yp1);
                    Q5 = to.Q();
                    if (!g3) {
                    }
                    Q5 = new C7879uf1(c5218k10, interfaceC1367Nd1, c2559Yp1);
                    to.l0(Q5);
                    I61 i6122 = (I61) Q5;
                    int i1522 = to.P;
                    InterfaceC3431ct1 n322 = to.n();
                    InterfaceC0216Cb1 h322 = CP0.h(to, b322);
                    int i1622 = (((i9 & 14) << 6) & 896) | 6;
                    if (!z3) {
                    }
                }
            } else {
                obj = d;
            }
            z2 = true;
            g = z2 | to.g(obj6);
            Q = to.Q();
            if (!g) {
            }
            Q = new C5982n41(5, c5218k10, obj6);
            to.l0(Q);
            AbstractC6793qJ2.i((InterfaceC0439Ef0) Q, to);
            if (to.l(AbstractC3560dP.l) != HD0.O) {
            }
            InterfaceC0216Cb1 k2 = interfaceC0216Cb12.k(d.c);
            C6027nF2 c6027nF22 = c5218k10.a;
            EnumC2135Un1 enumC2135Un12 = EnumC2135Un1.O;
            Object obj72 = obj;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            InterfaceC0216Cb1 a22 = N00.a(k2, (C4275gF2) c6027nF22.f, enumC2135Un12, z, null, ((C3419cq1) c6027nF22.l).getValue() == null, new C4499h9(c6027nF22, null), z7, 32);
            C2657Zo c2657Zo2 = C7363sb1.O;
            I61 e3 = AbstractC5426kr.e(c2657Zo2, false);
            int i112 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, a22);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef03 = JO.b;
            z3 = to.a instanceof InterfaceC1693Qh;
            if (z3) {
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8129vf1(c5802mM, interfaceC0216Cb13, c5218k10, z, j2, c5802mM2, i);
        }
    }

    public static final void d(C5802mM c5802mM, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC5352kY1 interfaceC5352kY1, BV bv, C7121rd1 c7121rd1, TO to, int i) {
        int i2;
        int i3;
        InterfaceC5352kY1 a2;
        C7121rd1 c7121rd12;
        InterfaceC5352kY1 interfaceC5352kY12;
        C7121rd1 c7121rd13;
        to.d0(-1304626543);
        if ((i & 6) == 0) {
            i2 = (to.i(c5802mM) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC0959Jf02) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= to.g(bv) ? 8388608 : 4194304;
        }
        int i4 = i2 | 100663296;
        if ((38347923 & i4) == 38347922 && to.F()) {
            to.V();
            interfaceC5352kY12 = interfaceC5352kY1;
            c7121rd13 = c7121rd1;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                float f = AbstractC8879yf1.a;
                i3 = i4 & (-3670017);
                a2 = AbstractC6352oY1.a(5, to);
                c7121rd12 = null;
            } else {
                to.V();
                i3 = i4 & (-3670017);
                a2 = interfaceC5352kY1;
                c7121rd12 = c7121rd1;
            }
            to.s();
            InterfaceC0216Cb1 d = d.d(d.h(AbstractC6832qT1.b(interfaceC0216Cb1, false, C0644Ge1.Z), AbstractC8879yf1.a, 0.0f, 2), 1.0f);
            int i5 = i3 >> 3;
            bv.getClass();
            to.b0(-433512770);
            InterfaceC1367Nd1 m = AbstractC6217o03.m(new ZK(z ? bv.e : bv.f), to);
            to.r(false);
            AbstractC3118bd2.b(z, interfaceC0439Ef0, d, false, a2, ((ZK) m.getValue()).a, 0.0f, null, c7121rd12, AbstractC1416Np2.o(191488423, to, new C2665Zq(interfaceC0959Jf0, bv, z, interfaceC0959Jf02, c5802mM, 4)), to, i5 & 126, 968);
            interfaceC5352kY12 = a2;
            c7121rd13 = c7121rd12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8652xl0(c5802mM, z, interfaceC0439Ef0, interfaceC0216Cb1, interfaceC0959Jf0, interfaceC0959Jf02, interfaceC5352kY12, bv, c7121rd13, i);
        }
    }

    public static final void e(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, long j, TO to, int i) {
        int i2;
        to.d0(2106487387);
        if ((i & 6) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.f(j) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            String d = AbstractC6890qi.d(R.string.close_drawer, to);
            to.b0(-1784754787);
            Object obj = OO.a;
            InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
            if (z) {
                int i3 = i2 & 112;
                boolean z2 = i3 == 32;
                Object Q = to.Q();
                if (z2 || Q == obj) {
                    Q = new C8379wf1(interfaceC0439Ef0, null);
                    to.l0(Q);
                }
                InterfaceC0216Cb1 a2 = AbstractC8372wd2.a(interfaceC0216Cb1, interfaceC0439Ef0, (InterfaceC0959Jf0) Q);
                boolean g = (i3 == 32) | to.g(d);
                Object Q2 = to.Q();
                if (g || Q2 == obj) {
                    Q2 = new C5864mb1(1, interfaceC0439Ef0, d);
                    to.l0(Q2);
                }
                interfaceC0216Cb1 = AbstractC6832qT1.b(a2, true, (InterfaceC0543Ff0) Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 k = d.c.k(interfaceC0216Cb1);
            boolean z3 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object Q3 = to.Q();
            if (z3 || Q3 == obj) {
                Q3 = new C1537Ou(j, interfaceC0439Ef02, 7);
                to.l0(Q3);
            }
            FY2.a(k, (InterfaceC0543Ff0) Q3, to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6903ql0(z, interfaceC0439Ef0, interfaceC0439Ef02, j, i);
        }
    }

    public static final C5218k10 f(TO to) {
        C0644Ge1 c0644Ge1 = C0644Ge1.a0;
        Object[] objArr = new Object[0];
        C6060nO c6060nO = C6060nO.n0;
        C3683du c3683du = new C3683du(1, c0644Ge1);
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        C4275gF2 c4275gF22 = new C4275gF2(15, c6060nO, c3683du);
        boolean g = to.g(c0644Ge1);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new C5982n41(c0644Ge1);
            to.l0(Q);
        }
        return (C5218k10) AbstractC9098zX2.b(objArr, c4275gF22, (InterfaceC0439Ef0) Q, to, 0, 4);
    }
}
