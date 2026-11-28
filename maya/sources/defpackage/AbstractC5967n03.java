package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: n03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5967n03 {
    public static final void a(String str, String str2, GU0 gu0, TO to, int i) {
        int i2;
        to.d0(1985445584);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(gu0) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC6793qJ2.e(to, new C5811mO0((Context) to.l(AndroidCompositionLocals_androidKt.b), null), C0589Fq2.a);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C5056jN0.e, to);
            C2663Zp1 c2663Zp1 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.Y, to, 3080, 6);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(C5056jN0.f, to);
            Integer valueOf = Integer.valueOf(((Number) d2.getValue()).intValue());
            to.b0(411896489);
            boolean g = to.g(d2) | to.g(c2663Zp1);
            Object Q = to.Q();
            Object obj = OO.a;
            if (g || Q == obj) {
                Q = new C6061nO0(null, d2, c2663Zp1);
                to.l0(Q);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q, valueOf);
            boolean z = c2663Zp1.h() != 0;
            to.b0(411900988);
            boolean g2 = to.g(c2663Zp1);
            Object Q2 = to.Q();
            if (g2 || Q2 == obj) {
                Q2 = new C4635hh(15, c2663Zp1);
                to.l0(Q2);
            }
            to.r(false);
            PU2.a(z, (InterfaceC0439Ef0) Q2, to, 0, 0);
            to.b0(411902653);
            String obj2 = AbstractC1564Pa2.s0(str).toString();
            if (AbstractC2396Xa2.p(obj2)) {
                obj2 = p13.g(R.string.toolsui_ludo_you, to);
            }
            String str3 = obj2;
            to.r(false);
            String obj3 = AbstractC1564Pa2.s0(str2).toString();
            if (AbstractC2396Xa2.p(obj3)) {
                obj3 = "Maya";
            }
            String str4 = obj3;
            Object Q3 = to.Q();
            if (Q3 == obj) {
                Q3 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q3).N;
            String g3 = p13.g(R.string.toolsui_ludo_title, to);
            to.b0(411910465);
            boolean g4 = to.g(c2663Zp1) | ((i2 & 896) == 256);
            Object Q4 = to.Q();
            if (g4 || Q4 == obj) {
                Q4 = new UE(gu0, c2663Zp1, 1);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC5833mT2.f(g3, (InterfaceC0439Ef0) Q4, p13.g(R.string.toolsui_gz_back, to), null, false, null, AbstractC6056nN.a, AbstractC1416Np2.o(1456506360, to, new C2975b4(c2663Zp1, str3, str4, d, (AS) interfaceC7329sT)), to, 14155776, 56);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6008nB(str, str2, gu0, i, 3);
        }
    }

    public static final void b(C8060vO0 c8060vO0, int i, ArrayList arrayList, int i2, Set set, Set set2, TO to, int i3, int i4) {
        to.d0(864839374);
        int i5 = i4 & 16;
        M30 m30 = M30.N;
        Set set3 = i5 != 0 ? m30 : set;
        Set set4 = (i4 & 32) != 0 ? m30 : set2;
        float f = 1.0f;
        InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.X, to, 6);
        int i6 = to.P;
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
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(-1137728622);
        int i7 = 0;
        while (i7 < c8060vO0.a) {
            PM0 c = c8060vO0.c(i7);
            boolean z = i7 == i2;
            long b2 = AbstractC5557lN0.b(c);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC5833mT2.m(z, b2, new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true), AbstractC1416Np2.o(608393971, to, new C6496p8(i7, set3, set4, c8060vO0, c, arrayList, i)), to, 3072);
            i7++;
            f = 1.0f;
        }
        C5276kF1 f2 = AbstractC4244g8.f(to, false, true);
        if (f2 != null) {
            f2.d = new C6561pO0(c8060vO0, i, arrayList, i2, set3, set4, i3, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(TM0 tm0, InterfaceC0439Ef0 interfaceC0439Ef0, K8 k8, TO to, int i) {
        Object obj;
        PM0 pm0;
        int indexOf;
        int i2;
        C5276kF1 v;
        String obj2;
        to.d0(-1732950761);
        C2663Zp1 c2663Zp1 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.X, to, 3080, 6);
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7294sK0.W, to, 3080, 6);
        Set set = C8060vO0.g;
        List g = C0555Fi0.g(c2663Zp1.h());
        C2366Wt0 c2366Wt0 = PM0.P;
        String str = (String) interfaceC1367Nd1.getValue();
        c2366Wt0.getClass();
        Iterator it = PM0.V.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (TX2.b(((PM0) obj).O, (str == null || (obj2 = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj2.toLowerCase(Locale.ROOT))) {
                    break;
                }
            }
        }
        PM0 pm02 = (PM0) obj;
        if (pm02 != null) {
            if (!g.contains(pm02)) {
                pm02 = null;
            }
            if (pm02 != null) {
                pm0 = pm02;
                Set set2 = C8060vO0.g;
                C8060vO0 t = C0555Fi0.t(c2663Zp1.h());
                indexOf = g.indexOf(pm0);
                if (indexOf < 0) {
                    indexOf = 0;
                }
                PM0 pm03 = pm0;
                NM0.a(t, indexOf, H30.N, -1, null, 0L, p13.g(R.string.toolsui_ludo_board_desc, to), null, null, to, 224648, 384);
                to.b0(1654135733);
                if (tm0.c) {
                    AbstractC5833mT2.l((i << 3) & 896, to, interfaceC0439Ef0, null, p13.g(R.string.toolsui_ludo_continue, to), p13.g(R.string.toolsui_ludo_continue_sub, to));
                }
                to.r(false);
                AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(2066032838, to, new C2975b4(g, pm03, k8, c2663Zp1, interfaceC1367Nd1, 5)), to, 14155782, 62);
                PZ2.b("ludo", null, null, to, 6, 6);
                TS0.d("ludo", null, to, 6);
                C8310wO0 c8310wO0 = tm0.m;
                i2 = c8310wO0.a;
                if (i2 > 0) {
                    AbstractC5833mT2.h(p13.h(R.string.toolsui_ludo_stats, new Object[]{String.valueOf(i2), String.valueOf(c8310wO0.b)}, to), null, false, false, null, null, to, 0, 62);
                }
                v = to.v();
                if (v == null) {
                    v.d = new B1((Object) tm0, interfaceC0439Ef0, (Object) k8, i, 28);
                    return;
                }
                return;
            }
        }
        pm0 = PM0.Q;
        Set set22 = C8060vO0.g;
        C8060vO0 t2 = C0555Fi0.t(c2663Zp1.h());
        indexOf = g.indexOf(pm0);
        if (indexOf < 0) {
        }
        PM0 pm032 = pm0;
        NM0.a(t2, indexOf, H30.N, -1, null, 0L, p13.g(R.string.toolsui_ludo_board_desc, to), null, null, to, 224648, 384);
        to.b0(1654135733);
        if (tm0.c) {
        }
        to.r(false);
        AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(2066032838, to, new C2975b4(g, pm032, k8, c2663Zp1, interfaceC1367Nd1, 5)), to, 14155782, 62);
        PZ2.b("ludo", null, null, to, 6, 6);
        TS0.d("ludo", null, to, 6);
        C8310wO0 c8310wO02 = tm0.m;
        i2 = c8310wO02.a;
        if (i2 > 0) {
        }
        v = to.v();
        if (v == null) {
        }
    }

    public static final void d(TM0 tm0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long j;
        int i3 = 1;
        to.d0(423583924);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(1880117330);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        C8060vO0 c8060vO0 = tm0.b;
        to.b0(1880119484);
        C9113zb1 c9113zb1 = C9113zb1.b;
        if (c8060vO0 == null) {
            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(6970494, to, new C8725y3(interfaceC0439Ef0, 8)), to, 14155782, 62);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C4058fO0(tm0, str, str2, interfaceC0439Ef0, i, 0);
                return;
            }
            return;
        }
        to.r(false);
        to.b0(1880132835);
        C9204zy0 v2 = BU2.v(0, c8060vO0.a);
        ArrayList arrayList = new ArrayList(UK.t(v2, 10));
        C8954yy0 it = v2.iterator();
        while (true) {
            boolean z = it.P;
            i2 = tm0.d;
            if (!z) {
                break;
            }
            int a = it.a();
            to.b0(1880133019);
            String h = a == i2 ? str : p13.h(R.string.toolsui_ludo_her_seat, new Object[]{str2, g(c8060vO0.c(a), to)}, to);
            to.r(false);
            arrayList.add(h);
        }
        to.r(false);
        boolean z2 = tm0.c;
        int i4 = c8060vO0.c;
        b(c8060vO0, tm0.d, arrayList, z2 ? i4 : -1, null, null, to, 520, 48);
        boolean z3 = tm0.h;
        List list = z3 ? tm0.i : H30.N;
        int i5 = tm0.d;
        AS as = (AS) interfaceC7329sT;
        NM0.a(c8060vO0, i5, list, z3 ? i5 : -1, tm0.j, tm0.k, p13.g(R.string.toolsui_ludo_board_desc, to), null, new C4507hB(as, i3), to, 33288, 128);
        boolean z4 = z2 && i4 == i2 && !tm0.l;
        boolean z5 = z4 && !z3;
        Long valueOf = c8060vO0.e() ? Long.valueOf(tm0.k) : null;
        EnumC3097bY1 enumC3097bY1 = c8060vO0.e == i2 ? EnumC3097bY1.g0 : EnumC3097bY1.h0;
        C5807mN0 c5807mN0 = tm0.j;
        if (c5807mN0 != null) {
            C5056jN0 c5056jN0 = C5056jN0.a;
            j = C5056jN0.a(c5807mN0);
        } else {
            j = 0;
        }
        LR2.a(valueOf, enumC3097bY1, j, to, 0);
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(-1264069405, to, new C7075rS(tm0, c8060vO0, z5, as, arrayList)), to, 12582918, 126);
        if (z2) {
            to.b0(-1842385172);
            AbstractC5833mT2.a(null, AbstractC1416Np2.o(-911024740, to, new C5311kO0(z5, str2, z4, as, interfaceC1367Nd1)), to, 48);
            to.r(false);
        } else {
            to.b0(-1841847260);
            AbstractC5833mT2.q(p13.g(R.string.toolsui_ludo_new_game, to), interfaceC0439Ef0, null, M03.l0(), false, to, (i >> 6) & 112, 20);
            to.r(false);
        }
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            String g = p13.g(R.string.toolsui_ludo_quit_confirm, to);
            to.b0(1880256071);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new ON0(interfaceC1367Nd1, 5);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC8082vT2.b(g, (InterfaceC0439Ef0) Q3, p13.g(R.string.toolsui_ludo_cancel, to), null, p13.g(R.string.toolsui_ludo_quit_yes, to), new JA(as, interfaceC1367Nd1, 3), true, to, 1572912, 8);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C4058fO0(tm0, str, str2, interfaceC0439Ef0, i, 1);
        }
    }

    public static final String e(ArrayList arrayList, int i) {
        return (String) ((i < 0 || i > TK.l(arrayList)) ? "?" : arrayList.get(i));
    }

    public static final void f(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    public static final String g(PM0 pm0, TO to) {
        int i;
        to.b0(-2070697208);
        int ordinal = pm0.ordinal();
        if (ordinal == 0) {
            i = R.string.toolsui_ludo_red;
        } else if (ordinal == 1) {
            i = R.string.toolsui_ludo_green;
        } else if (ordinal == 2) {
            i = R.string.toolsui_ludo_yellow;
        } else {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            i = R.string.toolsui_ludo_blue;
        }
        String g = p13.g(i, to);
        to.r(false);
        return g;
    }

    public static final Object h(CS cs, InterfaceC1151Lb0 interfaceC1151Lb0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC1047Kb0[] interfaceC1047Kb0Arr) {
        C8797yL c8797yL = new C8797yL(null, interfaceC1151Lb0, interfaceC0439Ef0, interfaceC1063Kf0, interfaceC1047Kb0Arr);
        C1254Mb0 c1254Mb0 = new C1254Mb0(cs.h(), cs, 0);
        Object j = DQ2.j(c1254Mb0, c1254Mb0, c8797yL);
        return j == EnumC7579tT.N ? j : C0589Fq2.a;
    }

    public static final C2918aq1 i(long j) {
        int i = S2.b;
        return new C2918aq1(j);
    }
}
