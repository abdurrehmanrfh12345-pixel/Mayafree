package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class GZ2 {
    public static final ArrayList A(int i, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C5256kA1 c5256kA1 = (C5256kA1) obj;
            if (c5256kA1.e == i && c5256kA1.d != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((C5256kA1) it.next()).d));
        }
        return arrayList2;
    }

    public static String B(String str) {
        Object rk1;
        try {
            rk1 = new String(Base64.getDecoder().decode(str), GC.a);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        return (String) rk1;
    }

    public static final void a(C8015vD c8015vD, TO to, int i) {
        C6633pg0 c6633pg0;
        C6633pg0 c6633pg02;
        List list;
        int i2;
        TO to2;
        Z8 z8;
        C0767Hj0 c0767Hj0;
        String str;
        to.d0(-2102770058);
        Z8 z82 = c8015vD.a;
        to.b0(2127153262);
        boolean g = to.g(c8015vD);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        Object obj = Q;
        if (g || Q == c0767Hj02) {
            try {
                c6633pg0 = new C6633pg0(c8015vD.c);
                Iterator it = c8015vD.d.iterator();
                while (it.hasNext() && c6633pg0.c((String) it.next()) != null) {
                }
            } catch (Exception unused) {
                c6633pg0 = null;
            }
            to.l0(c6633pg0);
            obj = c6633pg0;
        }
        C6633pg0 c6633pg03 = (C6633pg0) obj;
        to.r(false);
        to.b0(2127156240);
        boolean g2 = to.g(c8015vD);
        Object Q2 = to.Q();
        if (g2 || Q2 == c0767Hj02) {
            C0844Ic1 c0844Ic1 = (C0844Ic1) SK.M(z82.b);
            Q2 = AbstractC5717m03.i(c0844Ic1 != null ? c0844Ic1.a : -1);
            to.l0(Q2);
        }
        to.r(false);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_analysis_title, to), null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
        int[][] iArr = z82.d;
        int i3 = c8015vD.b;
        int[] iArr2 = iArr[i3];
        C9113zb1 c9113zb1 = C9113zb1.b;
        C9113zb1 c9113zb12 = c9113zb1;
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(1908934629, to, new C8131vg(z82, c8015vD, iArr2, 4)), to, 14155782, 62);
        to.b0(2127189236);
        List list2 = z82.a;
        if (c6633pg03 == null || c2663Zp1.h() < 0) {
            c6633pg02 = c6633pg03;
            list = list2;
            i2 = i3;
            to2 = to;
            z8 = z82;
            c0767Hj0 = c0767Hj02;
        } else {
            C0844Ic1 c0844Ic12 = (C0844Ic1) SK.N(c2663Zp1.h(), list2);
            int h = c2663Zp1.h();
            C4007fB1 g3 = AbstractC7582tT2.g(c6633pg03.a);
            ArrayList arrayList = c6633pg03.c;
            int size = arrayList.size();
            if (h > size) {
                h = size;
            }
            for (int i4 = 0; i4 < h; i4++) {
                g3.h(((C5256kA1) arrayList.get(i4)).a);
            }
            C5256kA1 c5256kA1 = (C5256kA1) SK.N(c2663Zp1.h(), arrayList);
            int i5 = c5256kA1 != null ? c5256kA1.a : 0;
            if (c0844Ic12 == null || (str = c0844Ic12.g) == null) {
                str = "";
            }
            int i6 = g3.i(str);
            C5040jJ0 c5040jJ0 = new C5040jJ0();
            if (i5 != 0) {
                c5040jJ0.add(new C5171jq(AbstractC7023rF.g, i5 & 63, (i5 >> 6) & 63));
            }
            if (i6 != 0 && i6 != i5) {
                c5040jJ0.add(new C5171jq(AbstractC7023rF.f, i6 & 63, (i6 >> 6) & 63));
            }
            C5040jJ0 e = AbstractC4716i03.e(c5040jJ0);
            int[] iArr3 = g3.a;
            z8 = z82;
            i2 = i3;
            c0767Hj0 = c0767Hj02;
            list = list2;
            c6633pg02 = c6633pg03;
            to2 = to;
            AbstractC7515tD.a(Arrays.copyOf(iArr3, iArr3.length), i3 == 1, H30.N, 0, g3.e() ? g3.h[g3.b] : -1, null, null, e, null, 0, p13.g(R.string.toolsui_chess_board_desc, to), null, null, to, 16780680, 0, 7008);
        }
        boolean z = false;
        to2.r(false);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_turning, to2), null, false, true, AbstractC0547Fg0.t, null, to, 27648, 38);
        to2.b0(2127219021);
        List<C0844Ic1> list3 = z8.b;
        if (list3.isEmpty()) {
            AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_no_turning, to2), null, false, false, null, null, to, 0, 62);
        }
        to2.r(false);
        to2.b0(2127223402);
        for (C0844Ic1 c0844Ic13 : list3) {
            int i7 = i2;
            String g4 = p13.g(c0844Ic13.b == i7 ? R.string.toolsui_chess_you : R.string.toolsui_chess_her, to2);
            int h2 = c2663Zp1.h();
            int i8 = c0844Ic13.a;
            boolean z2 = h2 == i8 ? true : z;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.t1);
            C9113zb1 c9113zb13 = c9113zb12;
            InterfaceC0216Cb1 f = LZ2.f(d.d(c9113zb13, 1.0f), b);
            long j = z2 ? C0651Gg0.c : C0651Gg0.b;
            C2366Wt0 c2366Wt0 = PO2.a;
            InterfaceC0216Cb1 c = BX2.c(z2 ? AbstractC0443Eg0.u1 : 1, z2 ? C0651Gg0.q : C0651Gg0.g, a.b(f, j, c2366Wt0), b);
            to2.b0(2127238262);
            C2663Zp1 c2663Zp12 = c2663Zp1;
            boolean g5 = to2.g(c2663Zp12) | to2.g(c0844Ic13);
            Object Q3 = to.Q();
            C0767Hj0 c0767Hj03 = c0767Hj0;
            if (g5 || Q3 == c0767Hj03) {
                Q3 = new D1(15, c0844Ic13, c2663Zp12);
                to2.l0(Q3);
            }
            to2.r(z);
            float f2 = 10;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(a.e(c, false, null, null, (InterfaceC0439Ef0) Q3, 7), f2);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
            int i9 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to2, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to2.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, b2);
            YQ2.c(to2, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to2, i9, c6060nO);
            }
            YQ2.c(to2, JO.d, h3);
            InterfaceC0216Cb1 f3 = LZ2.f(d.l(c9113zb13, f2), AbstractC6304oM1.a);
            EnumC0636Gc1 enumC0636Gc1 = c0844Ic13.d;
            AbstractC5426kr.a(a.b(f3, w(enumC0636Gc1), c2366Wt0), to2, 0);
            AbstractC8216w03.a(to2, d.p(c9113zb13, f2));
            String valueOf = String.valueOf((i8 / 2) + 1);
            StringBuilder i10 = AbstractC1815Rl1.i(g4, ": ");
            i10.append(c0844Ic13.c);
            AbstractC2020Tk2.b(p13.h(R.string.toolsui_chess_turning_row, new Object[]{valueOf, i10.toString(), x(enumC0636Gc1, to2), c0844Ic13.f}, to2), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to, 0, 1572864, 65530);
            to2.r(true);
            c2663Zp1 = c2663Zp12;
            c9113zb12 = c9113zb13;
            i2 = i7;
            z = false;
            c0767Hj0 = c0767Hj03;
        }
        to2.r(z);
        if (c6633pg02 != null) {
            ArrayList arrayList2 = c6633pg02.c;
            List list4 = list;
            ArrayList arrayList3 = new ArrayList(UK.t(list4, 10));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C0844Ic1) it2.next()).d);
            }
            e(arrayList2, arrayList3, to2, 72);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(c8015vD, i, 2);
        }
    }

    public static final void b(String str, String str2, GU0 gu0, TO to, int i) {
        int i2;
        boolean z;
        InterfaceC2629Zh g;
        to.d0(1220934284);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(gu0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            AbstractC6793qJ2.e(to, new RE(context, null), c0589Fq2);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(C5520lE.e, to);
            C2663Zp1 c2663Zp1 = (C2663Zp1) AbstractC9098zX2.b(new Object[0], null, C8429ws.a0, to, 3080, 6);
            to.b0(568466254);
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == obj) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
            Long valueOf = Long.valueOf(((CD) d.getValue()).t);
            to.b0(568475517);
            boolean g2 = to.g(d) | to.g(c2663Zp1);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                Q3 = new SE(null, d, c2663Zp1);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q3, valueOf);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(C5520lE.f, to);
            C1727Qp1 c1727Qp1 = (C1727Qp1) d2.getValue();
            to.b0(568506082);
            boolean g3 = to.g(d2) | to.g(c2663Zp1);
            Object Q4 = to.Q();
            if (g3 || Q4 == obj) {
                Q4 = new TE(null, d2, c2663Zp1);
                to.l0(Q4);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q4, c1727Qp1);
            boolean z2 = c2663Zp1.h() != 0;
            to.b0(568513216);
            boolean g4 = to.g(c2663Zp1);
            Object Q5 = to.Q();
            if (g4 || Q5 == obj) {
                Q5 = new C4635hh(4, c2663Zp1);
                to.l0(Q5);
            }
            to.r(false);
            PU2.a(z2, (InterfaceC0439Ef0) Q5, to, 0, 0);
            to.b0(568515679);
            boolean g5 = to.g(c2663Zp1);
            Object Q6 = to.Q();
            if (g5 || Q6 == obj) {
                Q6 = new C6136nh(4, c2663Zp1);
                to.l0(Q6);
            }
            to.r(false);
            AbstractC6793qJ2.b(c0589Fq2, (InterfaceC0543Ff0) Q6, to);
            to.b0(568521282);
            String obj2 = AbstractC1564Pa2.s0(str).toString();
            if (AbstractC2396Xa2.p(obj2)) {
                obj2 = p13.g(R.string.toolsui_chess_you, to);
            }
            String str3 = obj2;
            to.r(false);
            String obj3 = AbstractC1564Pa2.s0(str2).toString();
            if (AbstractC2396Xa2.p(obj3)) {
                obj3 = "Maya";
            }
            String str4 = obj3;
            boolean z3 = c2663Zp1.h() == 1 && !(c2663Zp1.h() == 1 && !((CD) d.getValue()).b && ((CD) d.getValue()).o == null);
            String g6 = p13.g(R.string.toolsui_chess_title, to);
            to.b0(568538565);
            boolean g7 = to.g(c2663Zp1) | ((i3 & 896) == 256);
            Object Q7 = to.Q();
            if (g7 || Q7 == obj) {
                z = false;
                Q7 = new UE(gu0, c2663Zp1, 0);
                to.l0(Q7);
            } else {
                z = false;
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q7;
            to.r(z);
            String g8 = p13.g(R.string.toolsui_gz_back, to);
            boolean z4 = !z3;
            if (z3) {
                g = AbstractC3385ci.c;
            } else {
                C7562tO2 c7562tO2 = AbstractC3385ci.a;
                g = AbstractC3385ci.g(AbstractC0443Eg0.e1);
            }
            int i4 = 1;
            AbstractC5833mT2.f(g6, interfaceC0439Ef0, g8, null, z4, g, KM.a, AbstractC1416Np2.o(1827521124, to, new C2975b4(d, c2663Zp1, str3, str4, interfaceC1367Nd1, 2)), to, 14155776, 8);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                C5770mE c5770mE = ((CD) d.getValue()).p;
                to.b0(568566879);
                Object Q8 = to.Q();
                if (Q8 == obj) {
                    Q8 = new HA(interfaceC1367Nd1, 16);
                    to.l0(Q8);
                }
                to.r(false);
                f(c5770mE, (InterfaceC0439Ef0) Q8, new C9179zs((AS) interfaceC7329sT, interfaceC1367Nd1, c2663Zp1, i4), to, 56);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6008nB(str, str2, gu0, i, 1);
        }
    }

    public static final void c(C8765yD c8765yD, String str, TO to, int i) {
        int i2;
        to.d0(630994779);
        if ((i & 14) == 0) {
            i2 = (to.g(c8765yD) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            float f = 12;
            AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, C0651Gg0.c, CX2.a(1, C0651Gg0.h), new C9169zp1(f, f, f, f), null, null, AbstractC1416Np2.o(826254028, to, new C3726e4(4, c8765yD, str)), to, 12607494, 98);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c8765yD, str, i, 10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0339, code lost:
    
        if (r4 != null) goto L129;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x043f  */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v66, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r37v0, types: [TO] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(CD cd, AD ad, TO to, int i) {
        ?? r12;
        C4029fH c4029fH;
        String g;
        int i2;
        int intValue;
        int i3;
        int[] iArr;
        H30 h30;
        AbstractC6532pH abstractC6532pH;
        H30 h302;
        C0428Ec1 c0428Ec1;
        ?? r10;
        String str;
        C4280gH c4280gH;
        C4531hH h;
        int[] iArr2;
        C4007fB1 g2;
        Object obj;
        Integer num;
        Object obj2;
        Object obj3;
        int i4;
        to.d0(-10531223);
        boolean u = AbstractC2396Xa2.u(ad.a.a, "puzzle.", false);
        List list = C6782qH.a;
        C4531hH c4531hH = ad.a;
        C4029fH g3 = C6782qH.g(c4531hH.a);
        to.b0(-944883123);
        String str2 = c4531hH.a;
        boolean g4 = to.g(str2);
        Object Q = to.Q();
        Object obj4 = OO.a;
        if (g4 || Q == obj4) {
            Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        boolean z = ad.g;
        Boolean valueOf = Boolean.valueOf(z);
        int i5 = ad.f;
        AbstractC6793qJ2.f(valueOf, Integer.valueOf(i5), new C2768aF(ad, null), to);
        C8429ws c8429ws = C8429ws.c0;
        C1914Sk0 c1914Sk0 = AbstractC2018Tk0.m;
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = 14;
        float f2 = 8;
        AbstractC8582xT2.e(c8429ws, c1914Sk0, d.h(c9113zb1, 44, 0.0f, 2), false, false, null, null, new C9169zp1(f, f2, f, f2), KM.b, to, 113246646, 120);
        int i6 = -1;
        if (u) {
            to.b0(-944858096);
            Iterator it = C6782qH.a.iterator();
            int i7 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = 1;
                    i7 = -1;
                    break;
                }
                if (TX2.b("puzzle." + ((C4280gH) it.next()).a, str2)) {
                    i4 = 1;
                    break;
                }
                i7++;
            }
            g = p13.h(R.string.toolsui_chess_puzzle_title, new Object[]{String.valueOf(i7 + i4)}, to);
            r12 = 0;
            to.r(false);
            c4029fH = g3;
        } else {
            r12 = 0;
            to.b0(774320386);
            c4029fH = g3;
            if (c4029fH == null) {
                g = null;
            } else {
                Map map = AbstractC8032vH0.a;
                g = p13.g(AbstractC8032vH0.a(c4029fH.a), to);
            }
            if (g == null) {
                g = "";
            }
            to.r(false);
        }
        AbstractC5833mT2.h(g, null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
        to.b0(-944849027);
        if (c4029fH != null) {
            List list2 = c4029fH.c;
            i2 = 1;
            AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_step_of, new Object[]{String.valueOf(list2.indexOf(c4531hH) + 1), String.valueOf(list2.size())}, to), null, false, false, AbstractC0547Fg0.M, null, to, 24576, 46);
        } else {
            i2 = 1;
        }
        to.r(r12);
        if (u) {
            intValue = R.string.toolsui_chess_puzzles_body;
        } else {
            Map map2 = AbstractC8032vH0.a;
            Integer num2 = (Integer) AbstractC8032vH0.a.get(str2);
            intValue = num2 != null ? num2.intValue() : R.string.toolsui_chess_learn_body;
        }
        AbstractC5833mT2.h(p13.g(intValue, to), null, false, true, AbstractC0547Fg0.a0, null, to, 27648, 38);
        C6282oH c6282oH = C6282oH.a;
        AbstractC6532pH abstractC6532pH2 = ad.e;
        boolean b = TX2.b(abstractC6532pH2, c6282oH);
        SZ2 sz2 = c4531hH.c;
        C5782mH c5782mH = sz2 instanceof C5782mH ? (C5782mH) sz2 : null;
        HashMap hashMap = new HashMap();
        if (c5782mH != null && b) {
            hashMap.put(Integer.valueOf(c5782mH.c), new ZK(AbstractC7023rF.i));
        }
        if (z && i5 != 0) {
            hashMap.put(Integer.valueOf((i5 >> 6) & 63), new ZK(AbstractC7023rF.h));
        }
        if (b && i5 != 0) {
            hashMap.put(Integer.valueOf((i5 >> 6) & 63), new ZK(AbstractC7023rF.i));
        }
        boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
        String str3 = c4531hH.b;
        if (booleanValue && !b) {
            List list3 = C6782qH.a;
            C4007fB1 g5 = AbstractC7582tT2.g(str3);
            if (g5 != null) {
                ArrayList g6 = g5.g();
                if (sz2 instanceof C5282kH) {
                    i3 = g5.i((String) SK.J(((C5282kH) sz2).c));
                } else if (sz2 instanceof C5031jH) {
                    Iterator it2 = g6.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj3 = null;
                            break;
                        } else {
                            obj3 = it2.next();
                            if ((((Number) obj3).intValue() & 63) == ((C5031jH) sz2).c) {
                                break;
                            }
                        }
                    }
                    Integer num3 = (Integer) obj3;
                    if (num3 != null) {
                        i3 = num3.intValue();
                    }
                } else if (TX2.b(sz2, C4782iH.c)) {
                    Iterator it3 = g6.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it3.next();
                        g5.h(((Number) obj2).intValue());
                        boolean e = g5.e();
                        g5.m();
                        if (e) {
                            break;
                        }
                    }
                    Integer num4 = (Integer) obj2;
                    if (num4 != null) {
                        i3 = num4.intValue();
                    }
                } else if (TX2.b(sz2, C4782iH.d)) {
                    C4007fB1 b2 = g5.b();
                    Iterator it4 = g6.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            num = null;
                            break;
                        }
                        int intValue2 = ((Number) it4.next()).intValue();
                        b2.h(intValue2);
                        int i8 = (b2.e() && b2.g().isEmpty()) ? i2 : r12;
                        b2.m();
                        if (i8 != 0) {
                            num = Integer.valueOf(intValue2);
                            break;
                        }
                    }
                    if (num != null) {
                        i3 = num.intValue();
                    }
                } else if (sz2 instanceof C5532lH) {
                    Iterator it5 = g6.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it5.next();
                        int intValue3 = ((Number) obj).intValue();
                        List list4 = C6782qH.a;
                        if (C6782qH.a(c4531hH, intValue3).equals(c6282oH)) {
                            break;
                        }
                    }
                    Integer num5 = (Integer) obj;
                    if (num5 != null) {
                        i3 = num5.intValue();
                    }
                } else if (!(sz2 instanceof C5782mH)) {
                    throw new RuntimeException();
                }
                int[] iArr3 = ad.b;
                if (z && i5 != 0 && (g2 = AbstractC7582tT2.g(str3)) != null) {
                    if (g2.g().contains(Integer.valueOf(i5))) {
                        iArr = null;
                    } else {
                        g2.h(i5);
                        int[] iArr4 = g2.a;
                        iArr = Arrays.copyOf(iArr4, iArr4.length);
                    }
                }
                iArr = iArr3;
                H30 h303 = H30.N;
                h30 = (c5782mH == null || b || z) ? h303 : ad.d;
                int i9 = (i5 == 0 && (b || z)) ? i5 : r12;
                if (i5 == 0 && (b || z)) {
                    h302 = h30;
                    abstractC6532pH = abstractC6532pH2;
                    long j = (i5 * 7) + (b ? i2 : 2);
                    C4007fB1 g7 = AbstractC7582tT2.g(str3);
                    c0428Ec1 = new C0428Ec1(j, i5, (g7 == null || (iArr2 = g7.a) == null) ? 0 : iArr2[(i5 >> 6) & 63]);
                } else {
                    abstractC6532pH = abstractC6532pH2;
                    h302 = h30;
                    c0428Ec1 = null;
                }
                H30 singletonList = i3 == 0 ? Collections.singletonList(new C5171jq(AbstractC7023rF.e, i3 & 63, (i3 >> 6) & 63)) : h303;
                String g8 = p13.g(R.string.toolsui_chess_board_desc, to);
                C2908ao c2908ao = C2908ao.m0;
                C2908ao c2908ao2 = (c5782mH != null || b) ? null : C2908ao.n0;
                String str4 = str2;
                C5782mH c5782mH2 = c5782mH;
                H30 h304 = singletonList;
                AbstractC6532pH abstractC6532pH3 = abstractC6532pH;
                String str5 = "puzzle.";
                AbstractC7515tD.a(iArr, false, h302, i9, -1, null, c0428Ec1, h304, hashMap, 0, g8, c2908ao, c2908ao2, to, 151020088, 48, 544);
                androidx.compose.animation.a.c(abstractC6532pH3 == null, null, null, null, null, AbstractC1416Np2.o(-1528880495, to, new I4(abstractC6532pH3, 5)), to, 196608, 30);
                InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
                int i10 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, d);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, b3);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                    AbstractC4244g8.n(i10, to, i10, c6060nO);
                }
                YQ2.c(to, JO.d, h2);
                String g9 = p13.g(R.string.toolsui_chess_retry, to);
                to.b0(-1705616233);
                boolean g10 = to.g(interfaceC1367Nd1);
                Object Q2 = to.Q();
                if (g10 || Q2 == obj4) {
                    Q2 = new HA(interfaceC1367Nd1, 17);
                    to.l0(Q2);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q2;
                to.r(false);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC5833mT2.r(g9, interfaceC0439Ef0, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), M03.l0(), null, false, to, 0, 48);
                to.b0(-1705611531);
                if (b || c5782mH2 != null) {
                    r10 = 1;
                } else {
                    String g11 = p13.g(R.string.toolsui_chess_show, to);
                    to.b0(-1705608522);
                    boolean g12 = to.g(interfaceC1367Nd1);
                    Object Q3 = to.Q();
                    if (g12 || Q3 == obj4) {
                        Q3 = new HA(interfaceC1367Nd1, 18);
                        to.l0(Q3);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q3;
                    to.r(false);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    r10 = 1;
                    AbstractC5833mT2.r(g11, interfaceC0439Ef02, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), AbstractC7606tZ2.b(), null, false, to, 0, 48);
                }
                to.r(false);
                to.r(r10);
                if (b) {
                    if (u) {
                        Iterator it6 = C6782qH.a.iterator();
                        int i11 = 0;
                        while (true) {
                            if (!it6.hasNext()) {
                                str = str4;
                                break;
                            }
                            String str6 = str5;
                            str = str4;
                            if (TX2.b(str6 + ((C4280gH) it6.next()).a, str)) {
                                i6 = i11;
                                break;
                            } else {
                                i11 += r10;
                                str4 = str;
                                str5 = str6;
                            }
                        }
                        c4280gH = (C4280gH) SK.N(i6 + 1, C6782qH.a);
                    } else {
                        str = str4;
                        c4280gH = null;
                    }
                    if (u) {
                        h = null;
                    } else {
                        List list5 = C6782qH.a;
                        h = C6782qH.h(str);
                    }
                    if (c4280gH == null && h == null) {
                        to.b0(778367808);
                        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_done_all, to), null, false, false, AbstractC0547Fg0.a0, new ZK(C0651Gg0.A), to, 24576, 14);
                        to.r(false);
                    } else {
                        to.b0(778099317);
                        String g13 = p13.g(R.string.toolsui_chess_next, to);
                        to.b0(-944729121);
                        boolean g14 = to.g(c4280gH) | to.g(h);
                        Object Q4 = to.Q();
                        if (g14 || Q4 == obj4) {
                            Q4 = new D1(16, c4280gH, h);
                            to.l0(Q4);
                        }
                        to.r(false);
                        AbstractC5833mT2.q(g13, (InterfaceC0439Ef0) Q4, null, M03.M(), false, to, 0, 20);
                        to.r(false);
                    }
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C8217w1(cd, ad, i, 11);
                    return;
                }
                return;
            }
        }
        i3 = r12;
        int[] iArr32 = ad.b;
        if (z) {
            if (g2.g().contains(Integer.valueOf(i5))) {
            }
        }
        iArr = iArr32;
        H30 h3032 = H30.N;
        if (c5782mH == null) {
        }
        if (i5 == 0) {
        }
        if (i5 == 0) {
        }
        abstractC6532pH = abstractC6532pH2;
        h302 = h30;
        c0428Ec1 = null;
        if (i3 == 0) {
        }
        String g82 = p13.g(R.string.toolsui_chess_board_desc, to);
        C2908ao c2908ao3 = C2908ao.m0;
        if (c5782mH != null) {
        }
        String str42 = str2;
        C5782mH c5782mH22 = c5782mH;
        H30 h3042 = singletonList;
        AbstractC6532pH abstractC6532pH32 = abstractC6532pH;
        String str52 = "puzzle.";
        AbstractC7515tD.a(iArr, false, h302, i9, -1, null, c0428Ec1, h3042, hashMap, 0, g82, c2908ao3, c2908ao2, to, 151020088, 48, 544);
        androidx.compose.animation.a.c(abstractC6532pH32 == null, null, null, null, null, AbstractC1416Np2.o(-1528880495, to, new I4(abstractC6532pH32, 5)), to, 196608, 30);
        InterfaceC0216Cb1 d2 = d.d(c9113zb1, 1.0f);
        C8803yM1 b32 = AbstractC8553xM1.b(AbstractC3385ci.g(10), C7363sb1.X, to, 6);
        int i102 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h22 = CP0.h(to, d2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void e(List list, ArrayList arrayList, TO to, int i) {
        boolean z;
        C5256kA1 c5256kA1;
        Throwable th;
        C2553Yo c2553Yo;
        int i2;
        C9113zb1 c9113zb1;
        TO to2;
        ?? r5;
        TO to3 = to;
        to3.d0(-54618497);
        to3.b0(2058304637);
        int i3 = 0;
        if (list.isEmpty()) {
            AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_moves_empty, to3), null, false, false, null, null, to, 0, 62);
            to3.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C3520dF(i, 0, arrayList, list);
                return;
            }
            return;
        }
        to3.r(false);
        int i4 = 1;
        C3816eQ1 d = FY2.d(0, to3, 0, 1);
        Integer valueOf = Integer.valueOf(list.size());
        to3.b0(2058310362);
        boolean g = to3.g(d);
        Object Q = to.Q();
        Throwable th2 = null;
        if (g || Q == OO.a) {
            Q = new C3770eF(d, null);
            to3.l0(Q);
        }
        to3.r(false);
        AbstractC6793qJ2.e(to3, (InterfaceC0959Jf0) Q, valueOf);
        C9113zb1 c9113zb12 = C9113zb1.b;
        InterfaceC0216Cb1 b = FY2.b(d.d(c9113zb12, 1.0f), d);
        C2553Yo c2553Yo2 = C7363sb1.Y;
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo2, to3, 48);
        int i5 = to3.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to3, b);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        boolean z2 = to3.a instanceof InterfaceC1693Qh;
        if (!z2) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to3.O) {
            to3.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to3, JO.f, b2);
        YQ2.c(to3, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to3.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
            AbstractC4244g8.n(i5, to3, i5, c6060nO);
        }
        YQ2.c(to3, JO.d, h);
        C5256kA1 c5256kA12 = (C5256kA1) SK.M(list);
        boolean z3 = c5256kA12 != null && c5256kA12.e == 1;
        to3.b0(-1526220968);
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                Throwable th3 = th2;
                TK.s();
                throw th3;
            }
            C5256kA1 c5256kA13 = (C5256kA1) obj;
            int i8 = c5256kA13.e == 0 ? i4 : i3;
            to3.b0(-1526218936);
            if (i8 != 0 || (i6 == 0 && z3)) {
                z = z2;
                c5256kA1 = c5256kA13;
                th = th2;
                c2553Yo = c2553Yo2;
                i2 = i6;
                c9113zb1 = c9113zb12;
                AbstractC2020Tk2.b(AbstractC8195vw.f((z3 ? i7 / 2 : i6 / 2) + i4, "."), androidx.compose.foundation.layout.a.q(c9113zb12, 6, 0.0f, 2, 0.0f, 10), C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, 48, 1572864, 65528);
                to2 = to;
                r5 = 0;
            } else {
                i2 = i6;
                c9113zb1 = c9113zb12;
                z = z2;
                c5256kA1 = c5256kA13;
                th = th2;
                c2553Yo = c2553Yo2;
                r5 = i3;
                to2 = to3;
            }
            to2.r(r5);
            int i9 = i2;
            boolean z4 = i9 == list.size() - 1 ? true : r5;
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 f = LZ2.f(c9113zb13, AbstractC6304oM1.b(AbstractC0443Eg0.p));
            long j = z4 ? C0651Gg0.c : ZK.g;
            C2366Wt0 c2366Wt0 = PO2.a;
            float f2 = 3;
            InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(a.b(f, j, c2366Wt0), 6, f2);
            C2553Yo c2553Yo3 = c2553Yo;
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo3, to2, 48);
            int i10 = to2.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to2, n2);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            if (!z) {
                AbstractC7216s03.c();
                throw th;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo02);
            } else {
                to.o0();
            }
            YQ2.c(to2, JO.f, b3);
            YQ2.c(to2, JO.e, n3);
            C6060nO c6060nO2 = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                AbstractC4244g8.n(i10, to2, i10, c6060nO2);
            }
            YQ2.c(to2, JO.d, h2);
            EnumC0636Gc1 enumC0636Gc1 = arrayList != null ? (EnumC0636Gc1) SK.N(i9, arrayList) : th;
            to2.b0(-2088139373);
            if (enumC0636Gc1 != 0) {
                AbstractC5426kr.a(a.b(LZ2.f(d.l(c9113zb13, 7), AbstractC6304oM1.a), w(enumC0636Gc1), c2366Wt0), to2, r5);
                AbstractC8216w03.a(to2, d.p(c9113zb13, f2));
            }
            to2.r(r5);
            AbstractC2020Tk2.b(c5256kA1.b, null, z4 ? C0651Gg0.q : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to, 0, 1572864, 65530);
            to.r(true);
            to3 = to;
            i4 = 1;
            i6 = i7;
            c2553Yo2 = c2553Yo3;
            z2 = z;
            c9113zb12 = c9113zb13;
            th2 = th;
            i3 = 0;
        }
        C5276kF1 f3 = AbstractC4244g8.f(to3, i3, i4);
        if (f3 != null) {
            f3.d = new C3520dF(i, 1, arrayList, list);
        }
    }

    public static final void f(C5770mE c5770mE, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1167Lf0 interfaceC1167Lf0, TO to, int i) {
        to.d0(-1215277441);
        to.b0(1906809275);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC5717m03.i(2);
            to.l0(Q);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
        Object k = AbstractC2628Zg2.k(1906811843, to, false);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (k == c0767Hj0) {
            k = AbstractC6454oy.c(c5770mE.c, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(1906813682, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Float.valueOf(c5770mE.d), c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(1906816036, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6454oy.c(c5770mE.e, c7562tO2, to);
        }
        to.r(false);
        DS2.a(interfaceC0439Ef0, null, AbstractC1416Np2.o(151274248, to, new C4021fF(interfaceC1167Lf0, interfaceC0439Ef0, c2663Zp1, interfaceC1367Nd1, c5770mE, interfaceC1367Nd12, (InterfaceC1367Nd1) k3)), to, ((i >> 3) & 14) | 384, 2);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c5770mE, interfaceC0439Ef0, (Object) interfaceC1167Lf0, i, 11);
        }
    }

    public static final void g(String str, int i, ArrayList arrayList, int i2, boolean z, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i3, int i4) {
        String str2;
        to.d0(-2128964836);
        InterfaceC0959Jf0 interfaceC0959Jf02 = (i4 & 64) != 0 ? null : interfaceC0959Jf0;
        int i5 = 0;
        while (true) {
            if (i5 >= str.length()) {
                str2 = "?";
                break;
            }
            int codePointAt = str.codePointAt(i5);
            if (Character.isLetterOrDigit(codePointAt)) {
                str2 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                break;
            }
            i5 += Character.charCount(codePointAt);
        }
        List list = C0651Gg0.H;
        int size = list.size();
        AbstractC5833mT2.j(str2, str, ((ZK) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, AbstractC1416Np2.o(1096860522, to, new C4774iF(i, i2, arrayList)), AbstractC1416Np2.o(-905813199, to, new C5023jF(z2, interfaceC0959Jf02, 0)), to, ((i3 << 3) & 112) | 1769472 | ((i3 >> 3) & 7168), 16);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5274kF(str, i, arrayList, i2, z, z2, interfaceC0959Jf02, i3, i4);
        }
    }

    public static final void h(int i, A1 a1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2) {
        int i3;
        to.d0(-2099720863);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.i(a1) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            DS2.a(interfaceC0439Ef0, null, AbstractC1416Np2.o(1675622648, to, new C6274oF(i, 0, a1)), to, ((i3 >> 6) & 14) | 384, 2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2237Vn(i, a1, interfaceC0439Ef0, i2, 2);
        }
    }

    public static final void i(CD cd, TO to, int i) {
        to.d0(-1911003272);
        InterfaceC0216Cb1 d = d.d(C9113zb1.b, 1.0f);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        float f = 8;
        AbstractC6617pc0.a(d, AbstractC3385ci.h(f), AbstractC3385ci.g(f + AbstractC0443Eg0.q1), 0, 0, null, AbstractC1416Np2.o(1687051869, to, new I4(cd, 7)), to, 1573302, 56);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new WE(cd, i, 4);
        }
    }

    public static final void j(CD cd, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        to.d0(-1515920082);
        C9113zb1 c9113zb1 = C9113zb1.b;
        AbstractC8216w03.a(to, d.f(c9113zb1, 2));
        int[] iArr = AbstractC7582tT2.g("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1").a;
        AbstractC7515tD.a(Arrays.copyOf(iArr, iArr.length), false, H30.N, 0, -1, AbstractC6829qS2.a(c9113zb1, 0.92f), null, null, null, 0, p13.g(R.string.toolsui_chess_board_desc, to), null, null, to, 224696, 0, 7104);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_welcome_title, to), null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_welcome_body, to), null, false, false, AbstractC0547Fg0.a0, null, to, 24576, 46);
        AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_rating_line, new Object[]{String.valueOf(cd.p.a)}, to), null, false, false, AbstractC0547Fg0.t, new ZK(C0651Gg0.n), to, 24576, 14);
        AbstractC5833mT2.q(p13.g(R.string.toolsui_chess_new_game, to), interfaceC0439Ef0, null, M03.r(), false, to, i & 112, 20);
        AbstractC5833mT2.r(p13.g(R.string.toolsui_chess_welcome_learn, to), interfaceC0439Ef02, null, M03.t(), null, false, to, (i >> 3) & 112, 52);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) cd, interfaceC0439Ef0, (Object) interfaceC0439Ef02, i, 12);
        }
    }

    public static final void k(ArrayList arrayList, TO to, int i) {
        to.d0(-67332234);
        if (arrayList.isEmpty()) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new QE(i, 0, arrayList);
                return;
            }
            return;
        }
        FY2.a(d.p(d.f(C9113zb1.b, 20), (r0.size() * 12) + 8), new C1457Oa(6, SK.k0(arrayList, new C6108na(20))), to, 0);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new QE(i, 1, arrayList);
        }
    }

    public static final void l(CD cd, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, TO to, int i) {
        int i2;
        to.d0(-1329421763);
        to.b0(121515659);
        Object Q = to.Q();
        if (Q == OO.a) {
            int[] iArr = AbstractC7582tT2.g("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1").a;
            Q = Arrays.copyOf(iArr, iArr.length);
            to.l0(Q);
        }
        to.r(false);
        C9113zb1 c9113zb1 = C9113zb1.b;
        AbstractC8216w03.a(to, d.f(c9113zb1, 2));
        AbstractC7515tD.a((int[]) Q, false, H30.N, 0, -1, null, null, null, null, 0, p13.g(R.string.toolsui_chess_board_desc, to), null, null, to, 28088, 0, 7136);
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(-1961331986, to, new C6718q1((Context) to.l(AndroidCompositionLocals_androidKt.b), 1)), to, 14155782, 62);
        AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_rating_line, new Object[]{String.valueOf(cd.p.a)}, to), null, false, false, AbstractC0547Fg0.t, new ZK(C0651Gg0.n), to, 24576, 14);
        if (cd.b) {
            to.b0(-526616191);
            i2 = i;
            AbstractC5833mT2.l((i2 << 3) & 896, to, interfaceC0439Ef0, null, p13.g(R.string.toolsui_chess_home_continue, to), p13.g(cd.d == cd.e ? R.string.toolsui_chess_your_turn : R.string.toolsui_chess_her_turn, to));
            to.r(false);
        } else {
            i2 = i;
            to.b0(-526353962);
            AbstractC5833mT2.i(M03.r(), p13.g(R.string.toolsui_chess_tab_play, to), p13.g(R.string.toolsui_chess_home_play_sub, to), interfaceC0439Ef0, null, C1914Sk0.a(AbstractC2018Tk0.a, 0L, 0L, 0L, AbstractC0547Fg0.l, 95), C0651Gg0.p, to, (i2 << 6) & 7168, 16);
            to.r(false);
        }
        AbstractC5833mT2.i(M03.t(), p13.g(R.string.toolsui_chess_tab_learn, to), p13.g(R.string.toolsui_chess_home_learn_sub, to), interfaceC0439Ef02, null, null, 0L, to, (i2 << 3) & 7168, 112);
        AbstractC5833mT2.i(M03.P(), p13.g(R.string.toolsui_chess_tab_games, to), p13.g(R.string.toolsui_chess_home_games_sub, to), interfaceC0439Ef03, null, null, 0L, to, i2 & 7168, 112);
        TS0.d("chess", null, to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8((Object) cd, (Object) interfaceC0439Ef0, (InterfaceC0751Hf0) interfaceC0439Ef02, (InterfaceC0751Hf0) interfaceC0439Ef03, i, 1);
        }
    }

    public static final void m(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    public static final void n(C9015zD c9015zD, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(2069093083);
        if ((i & 14) == 0) {
            i2 = (to.g(c9015zD) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            boolean z = c9015zD.b == c9015zD.c;
            int i3 = c9015zD.a;
            String f = AbstractC3830eU.a(i3) ? AT0.f(to, -1249418171, R.string.toolsui_chess_end_draw, to, false) : z ? AT0.f(to, -1249416156, R.string.toolsui_chess_end_win, to, false) : AT0.f(to, -1249414139, R.string.toolsui_chess_end_loss, to, false);
            int C = AbstractC8195vw.C(i3);
            String g = p13.g(C != 1 ? C != 2 ? C != 3 ? C != 4 ? C != 6 ? R.string.toolsui_chess_why_material : R.string.toolsui_chess_why_resigned : R.string.toolsui_chess_why_repetition : R.string.toolsui_chess_why_fifty : R.string.toolsui_chess_why_stalemate : R.string.toolsui_chess_why_checkmate, to);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 b = a.b(LZ2.f(d.c, AbstractC6304oM1.b(14)), AbstractC7023rF.k, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(FY2.e(c9113zb1, FY2.d(0, to, 0, 1)), 16);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, m);
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, C0651Gg0.b, CX2.a(AbstractC0443Eg0.u1, z ? C0651Gg0.n : C0651Gg0.h), null, AbstractC3385ci.g(8), C7363sb1.b0, AbstractC1416Np2.o(-344053296, to, new C5258kB(z, f, g, c9015zD, interfaceC0439Ef0, interfaceC0439Ef02)), to, 14352390, 18);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c9015zD, interfaceC0439Ef0, (Object) interfaceC0439Ef02, i, 10);
        }
    }

    public static final void o(CD cd, TO to, int i) {
        boolean z;
        C9113zb1 c9113zb1;
        to.d0(-2107073144);
        AbstractC8856yZ2 abstractC8856yZ2 = cd.r;
        boolean z2 = abstractC8856yZ2 instanceof C8515xD;
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (z2) {
            to.b0(-1229180565);
            z = false;
            c9113zb1 = c9113zb12;
            AbstractC8582xT2.d(d.d(c9113zb12, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(593086959, to, new I4(abstractC8856yZ2, 4)), to, 14155782, 62);
            to.r(false);
        } else {
            z = false;
            c9113zb1 = c9113zb12;
            if (abstractC8856yZ2 instanceof C8015vD) {
                to.b0(1068745027);
                a((C8015vD) abstractC8856yZ2, to, 8);
                to.r(false);
            } else if (TX2.b(abstractC8856yZ2, C8265wD.a)) {
                to.b0(-1228588372);
                to.r(false);
            } else {
                to.b0(-1228580498);
                to.r(false);
            }
        }
        to.b0(1068747329);
        List list = cd.q;
        if (list.isEmpty()) {
            AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_games_empty, to), null, false, false, AbstractC0547Fg0.a0, null, to, 24576, 46);
            to.r(z);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new WE(cd, i, 0);
                return;
            }
            return;
        }
        Object k = AbstractC2628Zg2.k(1068752258, to, z);
        int i2 = 2;
        if (k == OO.a) {
            k = DateFormat.getDateInstance(2);
            to.l0(k);
        }
        DateFormat dateFormat = (DateFormat) k;
        to.r(z);
        Iterator it = new C3076bT0(list).iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) ((WK1) it).O;
            if (!listIterator.hasPrevious()) {
                break;
            }
            C5863mb0 c5863mb0 = (C5863mb0) listIterator.previous();
            boolean b = TX2.b(c5863mb0.e, "1-0");
            boolean z3 = true;
            String str = c5863mb0.e;
            int i3 = c5863mb0.h;
            if ((!b || i3 != 0) && (!TX2.b(str, "0-1") || i3 != 1)) {
                z3 = z;
            }
            C9113zb1 c9113zb13 = c9113zb1;
            float f = 14;
            float f2 = 10;
            AbstractC8582xT2.e(new C8461x(c5863mb0, 10), AbstractC2018Tk0.q, d.h(d.d(c9113zb13, 1.0f), AbstractC0443Eg0.m1, 0.0f, i2), false, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(395326468, to, new XE(TX2.b(str, "1/2-1/2"), z3, c5863mb0, dateFormat)), to, 113246640, 120);
            dateFormat = dateFormat;
            i2 = i2;
            c9113zb1 = c9113zb13;
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new WE(cd, i, 1);
        }
    }

    public static final void p(CD cd, TO to, int i) {
        int i2;
        int i3;
        int i4 = 2;
        to.d0(-940231989);
        AD ad = cd.s;
        to.b0(516608860);
        if (ad != null) {
            d(cd, ad, to, 72);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new WE(cd, i, i4);
                return;
            }
            return;
        }
        to.r(false);
        Iterator it = C6782qH.b.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            i5 += ((C4029fH) it.next()).c.size();
        }
        C5770mE c5770mE = cd.p;
        Set<String> set = c5770mE.f;
        if ((set instanceof Collection) && set.isEmpty()) {
            i2 = 0;
        } else {
            int i6 = 0;
            for (String str : set) {
                List list = C6782qH.a;
                if (C6782qH.j(str) != null && (i6 = i6 + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
            i2 = i6;
        }
        int i7 = i2;
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_learn_title, to), null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_learn_body, to), null, false, false, AbstractC0547Fg0.a0, null, to, 24576, 46);
        AbstractC5833mT2.k(i5 == 0 ? 0.0f : i7 / i5, 0, 2, C0651Gg0.A, to, null);
        float f = 0.0f;
        AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_learn_progress, new Object[]{String.valueOf(i7), String.valueOf(i5)}, to), null, false, false, AbstractC0547Fg0.M, null, to, 24576, 46);
        to.b0(516629209);
        int i8 = 0;
        for (Object obj : C6782qH.b) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                TK.s();
                throw null;
            }
            C4029fH c4029fH = (C4029fH) obj;
            List list2 = c4029fH.c;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i3 = 0;
            } else {
                Iterator it2 = list2.iterator();
                i3 = 0;
                while (it2.hasNext()) {
                    if (c5770mE.f.contains(((C4531hH) it2.next()).a) && (i3 = i3 + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            float f2 = 14;
            float f3 = 10;
            AbstractC8582xT2.e(new C8461x(c4029fH, 11), AbstractC2018Tk0.q, d.h(d.d(C9113zb1.b, 1.0f), AbstractC0443Eg0.m1, f, i4), false, false, null, null, new C9169zp1(f2, f3, f2, f3), AbstractC1416Np2.o(-1425935036, to, new ZE(i3 == c4029fH.c.size(), c4029fH, i8, i3)), to, 113246640, 120);
            f = f;
            i8 = i9;
            c5770mE = c5770mE;
            i4 = 2;
        }
        to.r(false);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_puzzles, to), null, false, true, AbstractC0547Fg0.l, null, to, 27648, 38);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_chess_puzzles_body, to), null, false, false, AbstractC0547Fg0.a0, null, to, 24576, 46);
        i(cd, to, 8);
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new WE(cd, i, 3);
        }
    }

    public static final void q(C7797uL c7797uL, CD cd, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        InterfaceC0216Cb1 a;
        InterfaceC7329sT interfaceC7329sT;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        C0428Ec1 c0428Ec1;
        EnumC3097bY1 enumC3097bY1;
        C5770mE c5770mE;
        List list;
        C6633pg0 c6633pg0;
        C4007fB1 b;
        int i7;
        boolean z;
        int i8;
        boolean z2;
        InterfaceC0216Cb1 a2;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C6633pg0 c6633pg02;
        int i9;
        C0767Hj0 c0767Hj02;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        to.d0(926543359);
        to.b0(-1902231901);
        Object Q = to.Q();
        C0767Hj0 c0767Hj03 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj03) {
            Q = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-1902229981, to, false);
        if (k == c0767Hj03) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k;
        to.r(false);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj03) {
            Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q2).N;
        boolean z3 = cd.b;
        C5770mE c5770mE2 = cd.p;
        C9015zD c9015zD = cd.o;
        if (z3 || c9015zD != null) {
            to.b0(1160754014);
            int i10 = cd.e;
            int i11 = i10 ^ 1;
            List list2 = cd.g;
            e(list2, null, to, 56);
            C9113zb1 c9113zb1 = C9113zb1.b;
            a = c7797uL.a(c9113zb1, true);
            AbstractC8216w03.a(to, a);
            ArrayList A = A(i11, list2);
            int[] iArr2 = cd.c;
            int u = u(i11, iArr2);
            int i12 = cd.h;
            int i13 = cd.d;
            boolean z4 = cd.b;
            interfaceC7329sT = interfaceC7329sT2;
            g(str2, cd.f, A, u, z4 && i13 == i11 && !AbstractC3830eU.b(i12), cd.l, null, to, ((i >> 9) & 14) | 512, 64);
            AbstractC8216w03.a(to, d.f(c9113zb1, 22));
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i14 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i14))) {
                AbstractC4244g8.n(i14, to, i14, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            b bVar = b.a;
            C5256kA1 c5256kA1 = (C5256kA1) SK.T(list2);
            if (cd.j) {
                int length = iArr2.length;
                int i15 = 0;
                while (true) {
                    if (i15 >= length) {
                        i15 = -1;
                        break;
                    } else if (iArr2[i15] == ((i13 << 3) | 6)) {
                        break;
                    } else {
                        i15++;
                    }
                }
                i2 = i15;
            } else {
                i2 = -1;
            }
            if (i12 == 2) {
                int length2 = iArr2.length;
                int i16 = 0;
                while (true) {
                    if (i16 >= length2) {
                        i9 = -1;
                        break;
                    } else {
                        if (iArr2[i16] == (6 | (i13 << 3))) {
                            i9 = i16;
                            break;
                        }
                        i16++;
                    }
                }
                i3 = i9;
            } else {
                i3 = -1;
            }
            int i17 = cd.m;
            List singletonList = i17 != 0 ? Collections.singletonList(new C5171jq(AbstractC7023rF.e, i17 & 63, (i17 >> 6) & 63)) : H30.N;
            boolean z5 = i10 == 1;
            int i18 = c5256kA1 != null ? c5256kA1.a : 0;
            if (c5256kA1 != null) {
                i5 = i2;
                i6 = i10;
                int i19 = c5256kA1.a;
                i4 = i12;
                iArr = iArr2;
                c0428Ec1 = new C0428Ec1((list2.size() * 31) + i19, i19, c5256kA1.d);
            } else {
                i4 = i12;
                iArr = iArr2;
                i5 = i2;
                i6 = i10;
                c0428Ec1 = null;
            }
            int i20 = i6;
            AbstractC7515tD.a(cd.c, z5, cd.k, i18, i5, null, c0428Ec1, singletonList, null, i3, p13.g(R.string.toolsui_chess_board_desc, to), C2908ao.o0, null, to, 16777736, 48, 4384);
            Long valueOf = c9015zD != null ? Long.valueOf(c9015zD.g) : null;
            if (c9015zD != null) {
                enumC3097bY1 = AbstractC3830eU.a(c9015zD.a) ? EnumC3097bY1.i0 : c9015zD.b == c9015zD.c ? EnumC3097bY1.g0 : EnumC3097bY1.h0;
            } else {
                enumC3097bY1 = null;
            }
            LR2.a(valueOf, enumC3097bY1, 650L, to, 384);
            androidx.compose.animation.a.c((c9015zD == null || z4) ? false : true, bVar.a(), S40.a(AbstractC4833iT2.q(500, 650, null, 4), 2).a(S40.c(AbstractC4833iT2.q(500, 650, null, 4), 0.9f, 4)), S40.b(null, 3), null, AbstractC1416Np2.o(-536372675, to, new C8131vg((Object) c9015zD, (Object) interfaceC0439Ef02, interfaceC1367Nd15, 5)), to, 200064, 16);
            to.r(true);
            float f = 8;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            int i21 = c5770mE2.a;
            ArrayList A2 = A(i20, list2);
            int u2 = u(i20, iArr);
            boolean z6 = z4 && i13 == i20 && !AbstractC3830eU.b(i4);
            c5770mE = c5770mE2;
            g(str, i21, A2, u2, z6, false, AbstractC1416Np2.o(1119120574, to, new K(cd, 9)), to, ((i >> 6) & 14) | 1769984, 0);
            to.b0(-1902130184);
            C8765yD c8765yD = cd.n;
            if (c8765yD == null) {
                list = list2;
                z = false;
            } else {
                AbstractC8216w03.a(to, d.f(c9113zb1, f));
                list = list2;
                List l0 = SK.l0(list, c8765yD.a);
                ArrayList arrayList = new ArrayList(UK.t(l0, 10));
                Iterator it = l0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5256kA1) it.next()).c);
                }
                try {
                    c6633pg0 = new C6633pg0("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext() && c6633pg0.c((String) it2.next()) != null) {
                    }
                } catch (Exception unused) {
                    c6633pg0 = null;
                }
                String str3 = c8765yD.e;
                if (c6633pg0 != null && (i7 = (b = c6633pg0.b.b()).i(str3)) != 0) {
                    str3 = C7363sb1.p(b, i7, b.g());
                }
                z = false;
                c(c8765yD, str3, to, 0);
            }
            to.r(z);
            to.b0(-1902125892);
            if (i17 != 0) {
                ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((C5256kA1) it3.next()).c);
                }
                try {
                    c6633pg02 = new C6633pg0("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1");
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext() && c6633pg02.c((String) it4.next()) != null) {
                    }
                } catch (Exception unused2) {
                    c6633pg02 = null;
                }
                C4007fB1 b2 = c6633pg02 == null ? null : c6633pg02.b.b();
                String p = b2 != null ? C7363sb1.p(b2, i17, b2.g()) : CJ2.d(i17);
                AbstractC8216w03.a(to, d.f(c9113zb1, 6));
                i8 = 10;
                AbstractC5833mT2.h(p13.h(R.string.toolsui_chess_hint_line, new Object[]{p}, to), null, false, false, null, new ZK(C0651Gg0.A), to, 0, 30);
                z2 = false;
            } else {
                i8 = 10;
                z2 = z;
            }
            to.r(z2);
            a2 = c7797uL.a(c9113zb1, true);
            AbstractC8216w03.a(to, a2);
            float f2 = i8;
            AbstractC8216w03.a(to, d.f(c9113zb1, f2));
            if (z4) {
                to.b0(1164070642);
                AbstractC5833mT2.a(null, AbstractC1416Np2.o(2019237619, to, new C8131vg((Object) cd, (Object) interfaceC1367Nd16, (Object) interfaceC1367Nd15, 6)), to, 48);
                to.r(z2);
                interfaceC1367Nd1 = interfaceC1367Nd16;
                interfaceC1367Nd12 = interfaceC1367Nd15;
                c0767Hj0 = c0767Hj03;
            } else {
                to.b0(1165024512);
                String g = p13.g(R.string.toolsui_chess_new_game, to);
                to.b0(-1902079085);
                Object Q3 = to.Q();
                if (Q3 == c0767Hj03) {
                    Q3 = new HA(interfaceC1367Nd15, 26);
                    to.l0(Q3);
                }
                to.r(z2);
                c0767Hj0 = c0767Hj03;
                interfaceC1367Nd1 = interfaceC1367Nd16;
                interfaceC1367Nd12 = interfaceC1367Nd15;
                AbstractC5833mT2.q(g, (InterfaceC0439Ef0) Q3, null, M03.i(), false, to, 48, 20);
                AbstractC5833mT2.r(IB0.h(c9113zb1, f2, to, R.string.toolsui_chess_analyse, to), new D1(18, cd, interfaceC0439Ef02), null, M03.s(), null, false, to, 0, 52);
                to.r(z2);
            }
            to.r(z2);
        } else {
            Object h2 = AbstractC4244g8.h(1160529016, -1902225357, to);
            if (h2 == c0767Hj03) {
                h2 = new HA(interfaceC1367Nd15, 20);
                to.l0(h2);
            }
            to.r(false);
            j(cd, (InterfaceC0439Ef0) h2, interfaceC0439Ef0, to, ((i >> 6) & 896) | 56);
            to.r(false);
            interfaceC1367Nd12 = interfaceC1367Nd15;
            c0767Hj0 = c0767Hj03;
            interfaceC1367Nd1 = interfaceC1367Nd16;
            c5770mE = c5770mE2;
            interfaceC7329sT = interfaceC7329sT2;
            z2 = false;
        }
        to.b0(-1902069654);
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            to.b0(-1902068268);
            Object Q4 = to.Q();
            c0767Hj02 = c0767Hj0;
            if (Q4 == c0767Hj02) {
                interfaceC1367Nd14 = interfaceC1367Nd12;
                Q4 = new HA(interfaceC1367Nd14, 27);
                to.l0(Q4);
            } else {
                interfaceC1367Nd14 = interfaceC1367Nd12;
            }
            to.r(z2);
            f(c5770mE, (InterfaceC0439Ef0) Q4, new C4523hF(0, (AS) interfaceC7329sT, interfaceC1367Nd14), to, 56);
        } else {
            c0767Hj02 = c0767Hj0;
        }
        to.r(z2);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            String g2 = p13.g(R.string.toolsui_chess_resign_confirm, to);
            to.b0(-1902057830);
            Object Q5 = to.Q();
            if (Q5 == c0767Hj02) {
                interfaceC1367Nd13 = interfaceC1367Nd1;
                Q5 = new HA(interfaceC1367Nd13, 21);
                to.l0(Q5);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd1;
            }
            InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q5;
            to.r(z2);
            String g3 = p13.g(R.string.toolsui_chess_cancel, to);
            String g4 = p13.g(R.string.toolsui_chess_resign_yes, to);
            to.b0(-1902051295);
            Object Q6 = to.Q();
            if (Q6 == c0767Hj02) {
                Q6 = new HA(interfaceC1367Nd13, 22);
                to.l0(Q6);
            }
            to.r(z2);
            AbstractC8082vT2.b(g2, interfaceC0439Ef03, g3, null, g4, (InterfaceC0439Ef0) Q6, true, to, 1769520, 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c7797uL, cd, str, str2, interfaceC0439Ef0, interfaceC0439Ef02, i);
        }
    }

    public static final void r(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final void s(CD cd, TO to, int i) {
        String f;
        to.d0(-2042455594);
        if (!cd.b) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new WE(cd, i, 5);
                return;
            }
            return;
        }
        boolean z = cd.l;
        boolean z2 = cd.j;
        if (z) {
            to.b0(1569064375);
            to.r(false);
            f = null;
        } else {
            int i2 = cd.e;
            int i3 = cd.d;
            f = (z2 && i3 == i2) ? AT0.f(to, -1889045774, R.string.toolsui_chess_check, to, false) : i3 == i2 ? AT0.f(to, -1889043050, R.string.toolsui_chess_your_turn, to, false) : AT0.f(to, -1889040971, R.string.toolsui_chess_her_turn, to, false);
        }
        if (f == null) {
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new WE(cd, i, 7);
                return;
            }
            return;
        }
        AbstractC2020Tk2.b(f, null, z2 ? AbstractC7023rF.d : C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.N, to, 0, 1575936, 57338);
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new WE(cd, i, 6);
        }
    }

    public static final void t(int i, TO to) {
        to.d0(-130312994);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C2945ax0 a = BX2.a(BX2.e(0, to, "dots"), 0.0f, 3.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(900, 0, null, 6), 0, 6), "phase", to, 29112, 0);
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C2945ax0 c2945ax0 = a;
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_chess_thinking, to), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, 0, 1572864, 65530);
            AbstractC8216w03.a(to, d.p(c9113zb1, 4));
            to.b0(1388211397);
            int i3 = 0;
            while (i3 < 3) {
                C2945ax0 c2945ax02 = c2945ax0;
                AbstractC5426kr.a(a.b(LZ2.f(d.l(androidx.compose.foundation.layout.a.o(c9113zb1, (float) 1.5d, 0.0f, 2), 5), AbstractC6304oM1.a), ZK.b(((int) ((Number) c2945ax02.Q.getValue()).floatValue()) == i3 ? 1.0f : 0.3f, C0651Gg0.q), PO2.a), to, 0);
                i3++;
                c2945ax0 = c2945ax02;
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 14);
        }
    }

    public static final int u(int i, int[] iArr) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            if (i4 != 0) {
                int i5 = i4 >> 3;
                int[] iArr2 = AbstractC9062zO2.a;
                if (i5 == i) {
                    i2 += iArr2[i4 & 7];
                } else {
                    i3 += iArr2[i4 & 7];
                }
            }
        }
        int i6 = (i2 - i3) / 100;
        if (i6 < 0) {
            return 0;
        }
        return i6;
    }

    public static String v(String str, LJ0 lj0, String str2) {
        StringBuilder sb = new StringBuilder("__maya_lf=\"");
        String concat = str2.concat("/.maya/live");
        sb.append(str2 + "/.maya/live/" + str + ".log");
        AbstractC3637di0.o(sb, "\"; __maya_lo=; __maya_le=; __maya_t0=0; __maya_live_end() { __maya_rc=$?; unset MAYA_RUN; exec >/dev/null 2>&1; __maya_i=0; while [ \"$__maya_i\" -lt 35 ] && { { [ -n \"$__maya_lo\" ] && kill -0 \"$__maya_lo\"; } || { [ -n \"$__maya_le\" ] && kill -0 \"$__maya_le\"; }; }; do if [ \"$__maya_i\" -lt 10 ]; then sleep 0.01; else sleep 0.1; fi; __maya_i=$((__maya_i+1)); done; __maya_t1=${EPOCHREALTIME:-0}; __maya_t1=${__maya_t1//[!0-9]/}; printf '%s rc=%s us=%s\\n' '#MAYA_LIVE1 end ", str, "' \"$__maya_rc\" \"$((__maya_t1-__maya_t0))\" >> \"$__maya_lf\" 2>/dev/null; }; if { command -v tee && mkdir -p \"", concat);
        sb.append("\" && printf '%s\\n' '");
        String str3 = lj0.c;
        boolean z = str3.length() > 1200;
        String str4 = lj0.a.N;
        Base64.Encoder encoder = Base64.getEncoder();
        Charset charset = GC.a;
        sb.append(AbstractC5894mj.n(AbstractC8195vw.o("#MAYA_LIVE1 begin ", str, " ", str4, " wd="), encoder.encodeToString(lj0.b.getBytes(charset)), " cmd=", Base64.getEncoder().encodeToString(AbstractC1564Pa2.p0(1200, str3).getBytes(charset)), z ? " cut=1" : ""));
        sb.append("' > \"$__maya_lf\" && : > >(:); } >/dev/null 2>&1; then __maya_t0=${EPOCHREALTIME:-0}; __maya_t0=${__maya_t0//[!0-9]/}; export PYTHONUNBUFFERED=1; ");
        sb.append("exec > >(unset MAYA_RUN; export MAYA_TEE=" + str + "; exec tee -a \"$__maya_lf\" 2>/dev/null); __maya_lo=$!; ");
        sb.append("exec 2> >(unset MAYA_RUN; export MAYA_TEE=" + str + "; exec tee -a \"$__maya_lf\" >&2 2>/dev/null); __maya_le=$!; ");
        sb.append("trap __maya_live_end EXIT; fi");
        return sb.toString();
    }

    public static final long w(EnumC0636Gc1 enumC0636Gc1) {
        int ordinal = enumC0636Gc1.ordinal();
        if (ordinal == 0) {
            int i = AbstractC7023rF.q;
            return AbstractC7023rF.l;
        }
        if (ordinal == 1) {
            int i2 = AbstractC7023rF.q;
            return AbstractC7023rF.m;
        }
        if (ordinal == 2) {
            int i3 = AbstractC7023rF.q;
            return AbstractC7023rF.n;
        }
        if (ordinal == 3) {
            int i4 = AbstractC7023rF.q;
            return AbstractC7023rF.o;
        }
        if (ordinal != 4) {
            throw new RuntimeException();
        }
        int i5 = AbstractC7023rF.q;
        return AbstractC7023rF.p;
    }

    public static final String x(EnumC0636Gc1 enumC0636Gc1, TO to) {
        int i;
        to.b0(-1310097510);
        int ordinal = enumC0636Gc1.ordinal();
        if (ordinal == 0) {
            i = R.string.toolsui_chess_class_best;
        } else if (ordinal == 1) {
            i = R.string.toolsui_chess_class_good;
        } else if (ordinal == 2) {
            i = R.string.toolsui_chess_class_inaccuracy;
        } else if (ordinal == 3) {
            i = R.string.toolsui_chess_class_mistake;
        } else {
            if (ordinal != 4) {
                throw new RuntimeException();
            }
            i = R.string.toolsui_chess_class_blunder;
        }
        String g = p13.g(i, to);
        to.r(false);
        return g;
    }

    public static int y(Collection collection, boolean z, boolean z2, ArrayList arrayList) {
        if (collection.isEmpty() || !z) {
            return 3;
        }
        if (z2) {
            if (arrayList.isEmpty()) {
                return 3;
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    Collection collection2 = collection;
                    if (!collection2.isEmpty()) {
                        Iterator it2 = collection2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC2396Xa2.o((String) it2.next(), str)) {
                                return 1;
                            }
                        }
                    }
                }
            }
        }
        return 2;
    }

    public static String z(String str, String str2) {
        return AbstractC1564Pa2.Z(AT0.i("export MAYA_RUN=", str, "; { echo $$ > \"", AT0.i("${TMPDIR:-", str2, "/tmp}/maya-run-", str, ".pid"), "\"; } 2>/dev/null\n"), "\n");
    }
}
