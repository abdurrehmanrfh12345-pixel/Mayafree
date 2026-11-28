package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: i03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4716i03 {
    public static final void a(A42 a42, ArrayList arrayList, Integer num, boolean z, Set set, Set set2, TO to, int i, int i2) {
        to.d0(1923378956);
        int i3 = i2 & 16;
        M30 m30 = M30.N;
        Set set3 = i3 != 0 ? m30 : set;
        Set set4 = (i2 & 32) != 0 ? m30 : set2;
        float f = 1.0f;
        InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.X, to, 6);
        int i4 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, d);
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
        YQ2.c(to, JO.f, b);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(-740857404);
        int i5 = 0;
        while (i5 < a42.a) {
            boolean z2 = (a42.b() || z || a42.c != i5) ? false : true;
            long j = ((ZK) O32.a.get(i5)).a;
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5833mT2.m(z2, j, new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true), AbstractC1416Np2.o(-183800271, to, new C8732y42(a42, i5, set4, set3, arrayList, num)), to, 3072);
            i5++;
            f = 1.0f;
        }
        C5276kF1 f2 = AbstractC4244g8.f(to, false, true);
        if (f2 != null) {
            f2.d = new C4368gd(a42, arrayList, num, z, set3, set4, i, i2);
        }
    }

    public static final void b(GU0 gu0, GU0 gu02, TO to, int i) {
        int i2;
        to.d0(-1911079907);
        if ((i & 14) == 0) {
            i2 = (to.i(gu0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(gu02) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC6793qJ2.e(to, new C8982z42((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
            AbstractC5833mT2.f(p13.g(R.string.toolsui_snakes_title, to), gu02, p13.g(R.string.toolsui_gz_back, to), null, false, null, YN.a, AbstractC1416Np2.o(879434053, to, new C3726e4(gu0, AbstractC6571pQ2.d(N32.e, to), 24)), to, (i2 & 112) | 14155776, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7475t3(gu0, gu02, i, 10);
        }
    }

    public static final void c(C8728y32 c8728y32, A42 a42, TO to, int i) {
        long j;
        C0767Hj0 c0767Hj0;
        TO to2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        String h;
        long j2;
        to.d0(-688441825);
        to.b0(-862789328);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj02) {
            Q = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-862787472, to, false);
        if (k == c0767Hj02) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        to.r(false);
        C3857ea2 c3857ea2 = (C3857ea2) SK.T(c8728y32.d);
        long size = (c8728y32.f * 1000) + c8728y32.d.size();
        to.b0(-862782430);
        C9204zy0 v = BU2.v(0, a42.a);
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        C8954yy0 it = v.iterator();
        while (true) {
            boolean z = true;
            if (!it.P) {
                break;
            }
            int a = it.a();
            if (a != 0) {
                z = false;
            }
            arrayList.add(h(a, to, z));
        }
        to.r(false);
        a(a42, arrayList, 0, ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), null, null, to, 456, 48);
        String g = p13.g(R.string.toolsui_snakes_board_desc, to);
        to.b0(-862772832);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj02) {
            Q2 = new C5733m42(interfaceC1367Nd12, 1);
            to.l0(Q2);
        }
        to.r(false);
        AbstractC7478t32.a(a42, c3857ea2, size, g, null, (InterfaceC0543Ff0) Q2, to, 196680, 16);
        boolean z2 = c8728y32.a() && !((Boolean) interfaceC1367Nd12.getValue()).booleanValue();
        Long valueOf = a42.b() ? Long.valueOf(size) : null;
        Integer num = a42.e;
        EnumC3097bY1 enumC3097bY1 = (num != null && num.intValue() == 0) ? EnumC3097bY1.g0 : EnumC3097bY1.h0;
        if (c3857ea2 != null) {
            long size2 = (c3857ea2.a().size() * 170) + 700;
            int C = AbstractC8195vw.C(c3857ea2.f);
            if (C == 0) {
                j2 = 0;
            } else if (C == 1) {
                j2 = 900;
            } else {
                if (C != 2) {
                    throw new RuntimeException();
                }
                j2 = 1200;
            }
            j = size2 + j2 + 250;
        } else {
            j = 0;
        }
        LR2.a(valueOf, enumC3097bY1, j, to, 0);
        boolean z3 = z2;
        AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(-166053490, to, new LU1(c3857ea2, size, z2, a42, c8728y32, arrayList, interfaceC1367Nd12, 2)), to, 12582918, 126);
        to.b0(-862709595);
        if (!a42.b() || ((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            c0767Hj0 = c0767Hj02;
            to2 = to;
        } else {
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 0) {
                h = AT0.f(to, -862705959, R.string.toolsui_snakes_won, to, false);
            } else {
                to.b0(-862704380);
                h = p13.h(R.string.toolsui_snakes_lost, new Object[]{arrayList.get(intValue)}, to);
                to.r(false);
            }
            C1854Rv0 v2 = M03.v();
            boolean z4 = intValue == 0;
            c0767Hj0 = c0767Hj02;
            to2 = to;
            AbstractC5833mT2.d(h, v2, z4, null, null, AbstractC1416Np2.o(2113560920, to, new I4(a42, 27)), to, 196608, 24);
        }
        to2.r(false);
        if (a42.b()) {
            interfaceC1367Nd1 = interfaceC1367Nd13;
            to2.b0(-973244571);
            AbstractC5833mT2.r(p13.g(R.string.toolsui_snakes_new_game, to2), FL1.l0, null, M03.i(), null, false, to, 48, 52);
            to2.r(false);
        } else {
            to2.b0(-973676835);
            interfaceC1367Nd1 = interfaceC1367Nd13;
            AbstractC5833mT2.a(null, AbstractC1416Np2.o(-815496953, to2, new C5115jc(z3, interfaceC1367Nd1, 7)), to2, 48);
            to2.r(false);
        }
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            String g2 = p13.g(R.string.toolsui_snakes_quit_confirm, to2);
            to2.b0(-862670011);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new C6348oX1(interfaceC1367Nd1, 14);
                to2.l0(Q3);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q3;
            to2.r(false);
            String g3 = p13.g(R.string.toolsui_snakes_cancel, to2);
            String g4 = p13.g(R.string.toolsui_snakes_yes, to2);
            to2.b0(-862663700);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = new C6348oX1(interfaceC1367Nd1, 15);
                to2.l0(Q4);
            }
            to2.r(false);
            AbstractC8082vT2.b(g2, interfaceC0439Ef0, g3, null, g4, (InterfaceC0439Ef0) Q4, true, to, 1769520, 8);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C6126ne1(c8728y32, a42, i, 9);
        }
    }

    public static final void d(C8728y32 c8728y32, GU0 gu0, TO to, int i) {
        to.d0(-24802292);
        C2663Zp1 c2663Zp1 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, FL1.m0, to, 3080, 6);
        int h = c2663Zp1.h();
        to.b0(-821298869);
        boolean e = to.e(h);
        Object Q = to.Q();
        if (e || Q == OO.a) {
            int h2 = c2663Zp1.h();
            C5229k32 c5229k32 = C5229k32.c;
            ArrayList arrayList = new ArrayList(h2);
            for (int i2 = 0; i2 < h2; i2++) {
                arrayList.add(0);
            }
            A42 a42 = new A42(h2, arrayList, 0, 0, null, c5229k32, M30.N);
            to.l0(a42);
            Q = a42;
        }
        to.r(false);
        AbstractC7478t32.a((A42) Q, null, 0L, p13.g(R.string.toolsui_snakes_board_desc, to), null, null, to, 440, 48);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_snakes_card_sub, to), null, false, false, null, null, to, 0, 62);
        AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(404791099, to, new C3726e4(23, c2663Zp1, c8728y32)), to, 14155782, 62);
        PZ2.b("snakes", null, gu0, to, ((i << 3) & 896) | 6, 2);
        TS0.d("snakes", null, to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c8728y32, gu0, i, 10);
        }
    }

    public static C5040jJ0 e(C5040jJ0 c5040jJ0) {
        if (c5040jJ0.R != null) {
            throw new IllegalStateException();
        }
        c5040jJ0.k();
        c5040jJ0.Q = true;
        return c5040jJ0.P > 0 ? c5040jJ0 : C5040jJ0.T;
    }

    public static final String f(C3857ea2 c3857ea2, ArrayList arrayList, TO to) {
        String h;
        int i;
        int i2;
        to.b0(1301178010);
        int i3 = c3857ea2.g;
        if (i3 == 3) {
            i = 587028110;
            i2 = R.string.toolsui_snakes_last_third_six;
        } else {
            if (i3 != 2) {
                int i4 = c3857ea2.d;
                int i5 = c3857ea2.e;
                int i6 = c3857ea2.f;
                if (i6 == 2) {
                    to.b0(587033939);
                    h = p13.h(R.string.toolsui_snakes_last_ladder, new Object[]{String.valueOf(i4), String.valueOf(i5)}, to);
                    to.r(false);
                } else if (i6 == 3) {
                    to.b0(587037938);
                    h = p13.h(R.string.toolsui_snakes_last_snake, new Object[]{String.valueOf(i4), String.valueOf(i5)}, to);
                    to.r(false);
                } else {
                    to.b0(587041359);
                    h = p13.h(R.string.toolsui_snakes_last_move, new Object[]{String.valueOf(c3857ea2.c), String.valueOf(i5)}, to);
                    to.r(false);
                }
                int i7 = c3857ea2.a;
                String str = p13.h(R.string.toolsui_snakes_last, new Object[]{(i7 >= 0 || i7 > TK.l(arrayList)) ? "" : arrayList.get(i7), String.valueOf(c3857ea2.b)}, to) + " · " + h;
                to.r(false);
                return str;
            }
            i = 587031054;
            i2 = R.string.toolsui_snakes_last_overshoot;
        }
        h = AT0.f(to, i, i2, to, false);
        int i72 = c3857ea2.a;
        String str2 = p13.h(R.string.toolsui_snakes_last, new Object[]{(i72 >= 0 || i72 > TK.l(arrayList)) ? "" : arrayList.get(i72), String.valueOf(c3857ea2.b)}, to) + " · " + h;
        to.r(false);
        return str2;
    }

    public static List g(Object obj) {
        return Collections.singletonList(obj);
    }

    public static final String h(int i, TO to, boolean z) {
        String h;
        to.b0(1854677352);
        if (z) {
            h = AT0.f(to, 630231780, R.string.toolsui_snakes_you, to, false);
        } else {
            to.b0(630233366);
            to.b0(950652947);
            String g = p13.g(i != 0 ? i != 1 ? i != 2 ? R.string.toolsui_snakes_colour_blue : R.string.toolsui_snakes_colour_yellow : R.string.toolsui_snakes_colour_green : R.string.toolsui_snakes_colour_red, to);
            to.r(false);
            h = p13.h(R.string.toolsui_snakes_her, new Object[]{g}, to);
            to.r(false);
        }
        to.r(false);
        return h;
    }
}
