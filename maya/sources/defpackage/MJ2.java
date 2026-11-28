package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public abstract class MJ2 {
    public static final int[] a = new int[2];
    public static C1854Rv0 b;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(float f, int i, int i2, long j, TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        int i3;
        float f2;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        float f3;
        boolean z;
        Object Q;
        float f4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C5276kF1 v;
        to.d0(75144485);
        boolean z2 = true;
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            f2 = f;
            i3 |= to.d(f) ? 32 : 16;
            if ((i & 384) != 0) {
                j2 = j;
                i3 |= ((i2 & 4) == 0 && to.f(j2)) ? 256 : 128;
            } else {
                j2 = j;
            }
            if ((i3 & 147) == 146 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    interfaceC0216Cb12 = i4 == 0 ? C9113zb1.b : interfaceC0216Cb1;
                    f3 = i5 == 0 ? HY.a : f2;
                    if ((i2 & 4) != 0) {
                        float f5 = HY.a;
                        float f6 = KY.a;
                        i3 &= -897;
                        j2 = AbstractC4798iL.d(25, to);
                    }
                } else {
                    to.V();
                    if ((i2 & 4) != 0) {
                        i3 &= -897;
                    }
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    f3 = f2;
                }
                to.s();
                InterfaceC0216Cb1 f7 = d.f(d.d(interfaceC0216Cb12, 1.0f), f3);
                boolean z3 = (i3 & 112) != 32;
                if ((((i3 & 896) ^ 384) > 256 || !to.f(j2)) && (i3 & 384) != 256) {
                    z2 = false;
                }
                z = z2 | z3;
                Q = to.Q();
                if (!z || Q == OO.a) {
                    Q = new IY(f3, j2);
                    to.l0(Q);
                }
                FY2.a(f7, (InterfaceC0543Ff0) Q, to, 0);
                f4 = f3;
                interfaceC0216Cb13 = interfaceC0216Cb12;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb1;
                f4 = f2;
            }
            long j3 = j2;
            v = to.v();
            if (v == null) {
                v.d = new JY(interfaceC0216Cb13, f4, j3, i, i2);
                return;
            }
            return;
        }
        f2 = f;
        if ((i & 384) != 0) {
        }
        if ((i3 & 147) == 146) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        if ((i2 & 4) != 0) {
        }
        to.s();
        InterfaceC0216Cb1 f72 = d.f(d.d(interfaceC0216Cb12, 1.0f), f3);
        if ((i3 & 112) != 32) {
        }
        if (((i3 & 896) ^ 384) > 256) {
        }
        z2 = false;
        z = z2 | z3;
        Q = to.Q();
        if (!z) {
        }
        Q = new IY(f3, j2);
        to.l0(Q);
        FY2.a(f72, (InterfaceC0543Ff0) Q, to, 0);
        f4 = f3;
        interfaceC0216Cb13 = interfaceC0216Cb12;
        long j32 = j2;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1205549288);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2945ax0 a2 = BX2.a(BX2.e(0, to, "pill"), 1.0f, 0.25f, AbstractC4833iT2.m(AbstractC4833iT2.q(700, 0, AbstractC5473l20.d, 2), 2, 4), "pillDot", to, 29112, 0);
            String g = p13.g(R.string.toolsui_term_pill_desc, to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 f = LZ2.f(c9113zb1, AbstractC6304oM1.a());
            long j = AbstractC1280Mh2.a;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 b2 = a.b(f, j, c2366Wt0);
            long j2 = AbstractC1280Mh2.k;
            InterfaceC0216Cb1 e = a.e(BX2.c(1, ZK.b(0.7f, j2), b2, AbstractC6304oM1.a()), false, null, new JL1(0), interfaceC0439Ef0, 3);
            to.b0(-1495484462);
            boolean g2 = to.g(g);
            Object Q = to.Q();
            Object obj = OO.a;
            if (g2 || Q == obj) {
                Q = new K22(g, 7);
                to.l0(Q);
            }
            to.r(false);
            float f2 = 8;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q), 14, f2);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, b3);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 9);
            to.b0(374984961);
            boolean g3 = to.g(a2);
            Object Q2 = to.Q();
            if (g3 || Q2 == obj) {
                Q2 = new DX(a2, 4);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC5426kr.a(a.b(LZ2.f(androidx.compose.ui.graphics.a.a(l, (InterfaceC0543Ff0) Q2), AbstractC6304oM1.a), j2, c2366Wt0), to, 0);
            AbstractC8216w03.a(to, d.p(c9113zb1, f2));
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_term_pill, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6655pl2.a(AbstractC1280Mh2.D, AbstractC1280Mh2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), to, 0, 0, 65534);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 20, interfaceC0439Ef0);
        }
    }
}
