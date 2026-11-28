package defpackage;

import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.input.nestedscroll.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;

/* renamed from: nb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6114nb1 {
    public static final float a = 48;
    public static final float b = 24;
    public static final long c = PP2.a(0.5f, 0.0f);

    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, IY1 iy1, float f, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, float f2, long j3, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, C6364ob1 c6364ob1, C5802mM c5802mM, TO to, int i, int i2, int i3) {
        int i4;
        long j4;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        IY1 iy12;
        float f3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC5352kY1 interfaceC5352kY12;
        int i5;
        long j5;
        InterfaceC0959Jf0 interfaceC0959Jf04;
        InterfaceC0959Jf0 interfaceC0959Jf05;
        long j6;
        C6364ob1 c6364ob12;
        float f4;
        IY1 iy13;
        int i6;
        IY1 iy14;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        float f5;
        InterfaceC5352kY1 interfaceC5352kY13;
        float f6;
        long j7;
        InterfaceC0959Jf0 interfaceC0959Jf06;
        InterfaceC0959Jf0 interfaceC0959Jf07;
        C6364ob1 c6364ob13;
        int i7;
        boolean z = true;
        to.d0(2132719801);
        if ((i & 6) == 0) {
            i4 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i8 = i4 | 48;
        if ((i & 384) == 0) {
            if ((i3 & 4) == 0 && to.g(iy1)) {
                i7 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                i8 |= i7;
            }
            i7 = 128;
            i8 |= i7;
        }
        int i9 = i8 | 3072;
        if ((i & 24576) == 0) {
            i9 = i8 | 11264;
        }
        if ((196608 & i) == 0) {
            i9 |= to.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            j4 = j2;
            i9 |= ((i3 & 64) == 0 && to.f(j4)) ? 1048576 : 524288;
        } else {
            j4 = j2;
        }
        int i10 = 12582912 | i9;
        if ((i & 100663296) == 0) {
            i10 = 46137344 | i9;
        }
        int i11 = i3 & 512;
        if (i11 != 0) {
            i10 |= 805306368;
            interfaceC0959Jf03 = interfaceC0959Jf0;
        } else {
            interfaceC0959Jf03 = interfaceC0959Jf0;
            if ((i & 805306368) == 0) {
                i10 |= to.i(interfaceC0959Jf03) ? 536870912 : 268435456;
            }
        }
        int i12 = ((i2 & 6) == 0 ? i2 | 2 : i2) | 48;
        if ((i2 & 384) == 0) {
            i12 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i13 = i12;
        if ((i10 & 306783379) == 306783378 && (i13 & 147) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            iy14 = iy1;
            f5 = f;
            interfaceC5352kY13 = interfaceC5352kY1;
            f6 = f2;
            j7 = j3;
            interfaceC0959Jf07 = interfaceC0959Jf02;
            c6364ob13 = c6364ob1;
            interfaceC0959Jf06 = interfaceC0959Jf03;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if ((i3 & 4) != 0) {
                    iy12 = f(0, 3, to, false);
                    i10 &= -897;
                } else {
                    iy12 = iy1;
                }
                f3 = C1313Mq.b;
                C1313Mq c1313Mq = C1313Mq.a;
                float f7 = EY1.a;
                InterfaceC5352kY1 a2 = AbstractC6352oY1.a(2, to);
                int i14 = i10 & (-57345);
                if ((i3 & 64) != 0) {
                    j4 = AbstractC4798iL.b(j, to);
                    i14 = i10 & (-3727361);
                }
                IY1 iy15 = iy12;
                float f8 = 0;
                long b2 = ZK.b(0.32f, AbstractC4798iL.d(30, to));
                int i15 = i14 & (-234881025);
                if (i11 != 0) {
                    interfaceC0959Jf03 = AbstractC8805yN.a;
                }
                interfaceC0216Cb12 = c9113zb1;
                interfaceC5352kY12 = a2;
                i5 = i13 & (-15);
                j5 = b2;
                interfaceC0959Jf04 = interfaceC0959Jf03;
                interfaceC0959Jf05 = MF0.Q;
                j6 = j4;
                c6364ob12 = AbstractC5797mK2.a;
                f4 = f8;
                iy13 = iy15;
                i6 = i15;
            } else {
                to.V();
                if ((i3 & 4) != 0) {
                    i10 &= -897;
                }
                int i16 = i10 & (-57345);
                if ((i3 & 64) != 0) {
                    i16 = i10 & (-3727361);
                }
                interfaceC0216Cb12 = interfaceC0216Cb1;
                f3 = f;
                interfaceC5352kY12 = interfaceC5352kY1;
                f4 = f2;
                j5 = j3;
                interfaceC0959Jf05 = interfaceC0959Jf02;
                c6364ob12 = c6364ob1;
                i5 = i13 & (-15);
                i6 = i16 & (-234881025);
                interfaceC0959Jf04 = interfaceC0959Jf03;
                j6 = j4;
                iy13 = iy1;
            }
            to.s();
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            Object obj2 = ((C3810eP) Q).N;
            int i17 = (i6 & 896) ^ 384;
            int i18 = i6 & 14;
            boolean i19 = ((i17 > 256 && to.g(iy13)) || (i6 & 384) == 256) | to.i(obj2) | (i18 == 4);
            Object Q2 = to.Q();
            if (i19 || Q2 == obj) {
                Q2 = new GR0(iy13, (AS) obj2, interfaceC0439Ef0, 7);
                to.l0(Q2);
            }
            InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q2;
            boolean i20 = to.i(obj2) | ((i17 > 256 && to.g(iy13)) || (i6 & 384) == 256) | (i18 == 4);
            Object Q3 = to.Q();
            if (i20 || Q3 == obj) {
                Q3 = new C8036vI0((AS) obj2, iy13, interfaceC0439Ef0, 8);
                to.l0(Q3);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q3;
            Object Q4 = to.Q();
            if (Q4 == obj) {
                Q4 = AbstractC6209nz0.a(0.0f);
                to.l0(Q4);
            }
            C1569Pc c1569Pc = (C1569Pc) Q4;
            boolean i21 = ((i17 > 256 && to.g(iy13)) || (i6 & 384) == 256) | to.i(obj2) | to.i(c1569Pc) | (i18 == 4);
            Object Q5 = to.Q();
            if (i21 || Q5 == obj) {
                Q5 = new C6246o8(29, iy13, (AS) obj2, c1569Pc, interfaceC0439Ef0, false);
                to.l0(Q5);
            }
            int i22 = i6;
            IY1 iy16 = iy13;
            AbstractC6293oJ2.a((InterfaceC0439Ef0) Q5, c6364ob12, c1569Pc, AbstractC1416Np2.o(-314673510, to, new C2858ab1(j5, interfaceC0439Ef02, iy13, c1569Pc, (AS) obj2, interfaceC0543Ff0, interfaceC0216Cb12, f3, interfaceC5352kY12, j, j6, f4, interfaceC0959Jf04, interfaceC0959Jf05, c5802mM)), to, (i5 & 112) | 3584);
            if (iy16.c.f().a.containsKey(JY1.O)) {
                if ((i17 <= 256 || !to.g(iy16)) && (i22 & 384) != 256) {
                    z = false;
                }
                Object Q6 = to.Q();
                if (z || Q6 == obj) {
                    Q6 = new C3109bb1(iy16, null);
                    to.l0(Q6);
                }
                AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q6, iy16);
            }
            iy14 = iy16;
            interfaceC0216Cb13 = interfaceC0216Cb12;
            f5 = f3;
            interfaceC5352kY13 = interfaceC5352kY12;
            j4 = j6;
            f6 = f4;
            j7 = j5;
            interfaceC0959Jf06 = interfaceC0959Jf04;
            interfaceC0959Jf07 = interfaceC0959Jf05;
            c6364ob13 = c6364ob12;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3359cb1(interfaceC0439Ef0, interfaceC0216Cb13, iy14, f5, interfaceC5352kY13, j, j4, f6, j7, interfaceC0959Jf06, interfaceC0959Jf07, c6364ob13, c5802mM, i, i2, i3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x0281, code lost:
    
        if (r56.i(r7) != false) goto L185;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C1569Pc c1569Pc, AS as, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, IY1 iy1, float f, InterfaceC5352kY1 interfaceC5352kY1, long j, long j2, float f2, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        int i4;
        Object obj;
        boolean z;
        Object Q;
        b bVar = b.a;
        to.d0(-1676960531);
        if ((i & 6) == 0) {
            i3 = (to.g(bVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? to.g(c1569Pc) : to.i(c1569Pc) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.i(as) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= to.g(iy1) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= to.d(f) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= to.g(interfaceC5352kY1) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= to.f(j) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (to.f(j2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= to.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= to.i(interfaceC0959Jf0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= to.i(c5802mM) ? 16384 : 8192;
        }
        int i6 = i4;
        if ((i5 & 306783379) == 306783378 && (i6 & 9363) == 9362 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            String d = AbstractC6890qi.d(R.string.m3c_bottom_sheet_pane_title, to);
            InterfaceC0216Cb1 d2 = d.d(d.q(bVar.b(interfaceC0216Cb1, C7363sb1.P), f), 1.0f);
            int i7 = (i5 & 3670016) ^ 1572864;
            boolean z2 = (i7 > 1048576 && to.g(iy1)) || (i5 & 1572864) == 1048576;
            Object Q2 = to.Q();
            Object obj2 = OO.a;
            if (z2 || Q2 == obj2) {
                float f3 = HY1.a;
                Q2 = new FY1(iy1, interfaceC0543Ff0);
                to.l0(Q2);
            }
            InterfaceC0216Cb1 a2 = a.a(d2, (InterfaceC1271Mf1) Q2, null);
            C6027nF2 c6027nF2 = iy1.c;
            EnumC2135Un1 enumC2135Un1 = EnumC2135Un1.N;
            boolean z3 = (i7 > 1048576 && to.g(iy1)) || (i5 & 1572864) == 1048576;
            Object Q3 = to.Q();
            if (z3 || Q3 == obj2) {
                Q3 = new K(iy1, 23);
                to.l0(Q3);
            }
            InterfaceC0216Cb1 c2 = androidx.compose.material3.internal.a.c(a2, c6027nF2, (InterfaceC0959Jf0) Q3);
            C4275gF2 c4275gF2 = (C4275gF2) iy1.c.f;
            boolean c3 = iy1.c();
            boolean z4 = ((C3419cq1) iy1.c.l).getValue() != null;
            boolean z5 = (i5 & 57344) == 16384;
            Object Q4 = to.Q();
            if (z5 || Q4 == obj2) {
                Q4 = new C4362gb1(interfaceC0543Ff0, null);
                to.l0(Q4);
            }
            InterfaceC0216Cb1 a3 = N00.a(c2, c4275gF2, enumC2135Un1, c3, null, z4, (InterfaceC1063Kf0) Q4, false, 168);
            boolean g = to.g(d);
            Object Q5 = to.Q();
            if (g || Q5 == obj2) {
                Q5 = new C3334cV0(d, 7);
                to.l0(Q5);
            }
            boolean z6 = false;
            InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(a3, false, (InterfaceC0543Ff0) Q5);
            boolean z7 = (i7 > 1048576 && to.g(iy1)) || (i5 & 1572864) == 1048576;
            if ((i5 & 112) != 32) {
                obj = c1569Pc;
                if ((i5 & 64) != 0) {
                }
                z = z7 | z6;
                Q = to.Q();
                if (!z || Q == obj2) {
                    Q = new C80(24, iy1, obj);
                    to.l0(Q);
                }
                int i8 = i5 >> 21;
                int i9 = i6 << 9;
                AbstractC3118bd2.a(androidx.compose.ui.graphics.a.a(b2, (InterfaceC0543Ff0) Q), interfaceC5352kY1, j, j2, f2, 0.0f, null, AbstractC1416Np2.o(-692668920, to, new C4021fF(interfaceC0959Jf02, c1569Pc, interfaceC0959Jf0, iy1, interfaceC0439Ef0, as, c5802mM)), to, (i8 & 896) | (i8 & 112) | 12582912 | (i9 & 7168) | (i9 & 57344), 96);
            } else {
                obj = c1569Pc;
            }
            z6 = true;
            z = z7 | z6;
            Q = to.Q();
            if (!z) {
            }
            Q = new C80(24, iy1, obj);
            to.l0(Q);
            int i82 = i5 >> 21;
            int i92 = i6 << 9;
            AbstractC3118bd2.a(androidx.compose.ui.graphics.a.a(b2, (InterfaceC0543Ff0) Q), interfaceC5352kY1, j, j2, f2, 0.0f, null, AbstractC1416Np2.o(-692668920, to, new C4021fF(interfaceC0959Jf02, c1569Pc, interfaceC0959Jf0, iy1, interfaceC0439Ef0, as, c5802mM)), to, (i82 & 896) | (i82 & 112) | 12582912 | (i92 & 7168) | (i92 & 57344), 96);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5113jb1(c1569Pc, as, interfaceC0439Ef0, interfaceC0543Ff0, interfaceC0216Cb1, iy1, f, interfaceC5352kY1, j, j2, f2, interfaceC0959Jf0, interfaceC0959Jf02, c5802mM, i, i2);
        }
    }

    public static final void c(long j, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, TO to, int i) {
        int i2;
        boolean z2;
        to.d0(951870469);
        if ((i & 6) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 147) == 146 && to.F()) {
            to.V();
        } else if (j != 16) {
            J92 b2 = AbstractC1881Sc.b(z ? 1.0f : 0.0f, new C0793Hp2(0, (InterfaceC5223k20) null, 7), null, to, 48, 28);
            String d = AbstractC6890qi.d(R.string.close_sheet, to);
            to.b0(-1785653838);
            Object obj = OO.a;
            InterfaceC0216Cb1 interfaceC0216Cb1 = C9113zb1.b;
            if (z) {
                int i4 = i3 & 112;
                boolean z3 = i4 == 32;
                Object Q = to.Q();
                if (z3 || Q == obj) {
                    Q = new C5614lb1(interfaceC0439Ef0, null);
                    to.l0(Q);
                }
                InterfaceC0216Cb1 a2 = AbstractC8372wd2.a(interfaceC0216Cb1, interfaceC0439Ef0, (InterfaceC0959Jf0) Q);
                boolean g = (i4 == 32) | to.g(d);
                Object Q2 = to.Q();
                if (g || Q2 == obj) {
                    Q2 = new C5864mb1(0, interfaceC0439Ef0, d);
                    to.l0(Q2);
                }
                interfaceC0216Cb1 = AbstractC6832qT1.b(a2, true, (InterfaceC0543Ff0) Q2);
                z2 = false;
            } else {
                z2 = false;
            }
            to.r(z2);
            InterfaceC0216Cb1 k = d.c.k(interfaceC0216Cb1);
            boolean g2 = to.g(b2) | ((i3 & 14) == 4);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                Q3 = new C5364kb1(j, b2, 0);
                to.l0(Q3);
            }
            FY2.a(k, (InterfaceC0543Ff0) Q3, to, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0059Ao0(j, interfaceC0439Ef0, z, i);
        }
    }

    public static final float d(TK1 tk1, float f) {
        float d = C5716m02.d(tk1.e0);
        if (Float.isNaN(d) || d == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (G03.k(0.0f, Math.min(tk1.a() * a, d), f) / d);
    }

    public static final float e(TK1 tk1, float f) {
        float b2 = C5716m02.b(tk1.e0);
        if (Float.isNaN(b2) || b2 == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (G03.k(0.0f, Math.min(tk1.a() * b, b2), f) / b2);
    }

    public static final IY1 f(int i, int i2, TO to, boolean z) {
        JY1 jy1 = JY1.N;
        boolean z2 = true;
        if ((i2 & 1) != 0) {
            z = false;
        }
        C3995f81 c3995f81 = C3995f81.Y;
        int i3 = (i & 14) | 384;
        float f = HY1.a;
        PW pw = (PW) to.l(AbstractC3560dP.f);
        Object[] objArr = {Boolean.valueOf(z), c3995f81, Boolean.FALSE};
        C8807yN1 c8807yN1 = C8807yN1.n0;
        ZS zs = new ZS(z, pw, c3995f81, false);
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        C4275gF2 c4275gF22 = new C4275gF2(15, c8807yN1, zs);
        if ((((i3 & 14) ^ 6) <= 4 || !to.h(z)) && (i3 & 6) != 4) {
            z2 = false;
        }
        boolean g = to.g(pw) | z2 | to.g(c3995f81) | to.h(false);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new GY1(z, pw, jy1, (InterfaceC0543Ff0) c3995f81, false);
            to.l0(Q);
        }
        return (IY1) AbstractC9098zX2.b(objArr, c4275gF22, (InterfaceC0439Ef0) Q, to, 0, 4);
    }
}
