package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public abstract class UY2 {
    public static final void a(C2326Wj0 c2326Wj0, InterfaceC0216Cb1 interfaceC0216Cb1, QE0 qe0, InterfaceC8669xp1 interfaceC8669xp1, boolean z, InterfaceC2629Zh interfaceC2629Zh, InterfaceC2421Xh interfaceC2421Xh, GV gv, boolean z2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        int i3;
        C0767Hj0 c0767Hj0;
        QE0 qe02;
        GV b;
        int i4;
        boolean z3;
        boolean z4;
        QE0 qe03;
        boolean z5;
        GV gv2;
        boolean z6;
        int i5 = 1;
        int i6 = 6;
        to.d0(1485410512);
        if ((i & 6) == 0) {
            i2 = (to.g(c2326Wj0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(interfaceC8669xp1) ? 2048 : 1024;
        }
        int i7 = i2 | 24576;
        if ((i & 196608) == 0) {
            i7 |= to.g(interfaceC2629Zh) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i7 |= to.g(interfaceC2421Xh) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i7 |= 4194304;
        }
        int i8 = i7 | 100663296;
        if ((805306368 & i) == 0) {
            i8 |= to.i(interfaceC0543Ff0) ? 536870912 : 268435456;
        }
        int i9 = i8;
        if ((i9 & 306783379) == 306783378 && to.F()) {
            to.V();
            qe03 = qe0;
            z5 = z;
            gv2 = gv;
            z6 = z2;
        } else {
            to.X();
            int i10 = i & 1;
            C0767Hj0 c0767Hj02 = OO.a;
            int i11 = 0;
            if (i10 == 0 || to.D()) {
                EE0 ee0 = SE0.a;
                Object[] objArr = new Object[0];
                C4275gF2 c4275gF2 = QE0.t;
                boolean e = to.e(0) | to.e(0);
                Object Q = to.Q();
                if (e || Q == c0767Hj02) {
                    Q = new C4033fI(i11, i11, i5);
                    to.l0(Q);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
                i3 = 0;
                c0767Hj0 = c0767Hj02;
                int i12 = i9 & (-29361025);
                qe02 = (QE0) AbstractC9098zX2.b(objArr, c4275gF2, interfaceC0439Ef0, to, 0, 4);
                b = GY2.b(to);
                i4 = i12;
                z3 = true;
                z4 = false;
            } else {
                to.V();
                i4 = i9 & (-29361025);
                qe02 = qe0;
                z4 = z;
                b = gv;
                z3 = z2;
                i3 = 0;
                c0767Hj0 = c0767Hj02;
            }
            to.s();
            int i13 = i4 >> 3;
            int i14 = (i4 & 14) | ((i4 >> 15) & 112) | (i13 & 896);
            int i15 = (((((i14 & 14) ^ 6) <= 4 || !to.g(c2326Wj0)) && (i14 & 6) != 4) ? i3 : 1) | (((((i14 & 112) ^ 48) <= 32 || !to.g(interfaceC2421Xh)) && (i14 & 48) != 32) ? i3 : 1);
            if ((((i14 & 896) ^ 384) <= 256 || !to.g(interfaceC8669xp1)) && (i14 & 384) != 256) {
                i5 = i3;
            }
            int i16 = i15 | i5;
            Object Q2 = to.Q();
            if (i16 != 0 || Q2 == c0767Hj0) {
                Q2 = new C2534Yj0(new L7(interfaceC8669xp1, c2326Wj0, interfaceC2421Xh, i6));
                to.l0(Q2);
            }
            int i17 = (i13 & 14) | 196608 | (i4 & 7168) | (57344 & i4) | (i13 & 29360128);
            int i18 = i4 << 9;
            VY2.b(interfaceC0216Cb1, qe02, (C2534Yj0) Q2, interfaceC8669xp1, z4, b, z3, interfaceC2629Zh, interfaceC2421Xh, interfaceC0543Ff0, to, i17 | (234881024 & i18) | (i18 & 1879048192), (i4 >> 27) & 14);
            qe03 = qe02;
            z5 = z4;
            gv2 = b;
            z6 = z3;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7520tE0(c2326Wj0, interfaceC0216Cb1, qe03, interfaceC8669xp1, z5, interfaceC2629Zh, interfaceC2421Xh, gv2, z6, interfaceC0543Ff0, i);
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        to.d0(-1075498320);
        int i2 = i | 6;
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            WR1 wr1 = (WR1) interfaceC1367Nd1.getValue();
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new TR0(interfaceC1367Nd1, 24);
                to.l0(Q2);
            }
            c(interfaceC0216Cb1, wr1, (InterfaceC0543Ff0) Q2, c5802mM, to, (i2 & 14) | 384 | ((i2 << 6) & 7168));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1665Qa(interfaceC0216Cb1, c5802mM, i, 1);
        }
    }

    public static final void c(InterfaceC0216Cb1 interfaceC0216Cb1, WR1 wr1, InterfaceC0543Ff0 interfaceC0543Ff0, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(2078139907);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(wr1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            DS1 ds1 = (DS1) AbstractC9098zX2.b(new Object[0], DS1.l, FL1.U, to, 3072, 4);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = new C8827yS1(ds1);
                to.l0(Q);
            }
            C8827yS1 c8827yS1 = (C8827yS1) Q;
            c8827yS1.e = (InterfaceC0259Cm0) to.l(AbstractC3560dP.j);
            c8827yS1.f = (TG) to.l(AbstractC3560dP.d);
            c8827yS1.g = (InterfaceC6905ql2) to.l(AbstractC3560dP.o);
            c8827yS1.d = new C6916qo1(13, c8827yS1, interfaceC0543Ff0);
            c8827yS1.m(wr1);
            AbstractC3717e13.a(c8827yS1, AbstractC1416Np2.o(-123806316, to, new Q6(ds1, interfaceC0216Cb1, c8827yS1, c5802mM, 15)), to, 48);
            boolean i3 = to.i(c8827yS1);
            Object Q2 = to.Q();
            if (i3 || Q2 == obj) {
                Q2 = new C3073bS1(c8827yS1, 0);
                to.l0(Q2);
            }
            AbstractC6793qJ2.b(c8827yS1, (InterfaceC0543Ff0) Q2, to);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) interfaceC0216Cb1, (Object) wr1, (InterfaceC0751Hf0) interfaceC0543Ff0, (InterfaceC0751Hf0) c5802mM, i, 14);
        }
    }
}
