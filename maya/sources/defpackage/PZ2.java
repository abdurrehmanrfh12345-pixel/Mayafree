package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.io.Closeable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class PZ2 {
    public static final void a(EK0 ek0, List list, List list2, MK0 mk0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        to.d0(-1459542003);
        to.b0(1130146012);
        Object Q = to.Q();
        if (Q == OO.a) {
            Q = new C7486t52();
            to.l0(Q);
        }
        C7486t52 c7486t52 = (C7486t52) Q;
        to.r(false);
        AbstractC6793qJ2.e(to, new GK0(c7486t52, list2, null), list2);
        AbstractC8082vT2.b(p13.g(R.string.toolsui_plobby_pick_title, to), interfaceC0439Ef0, p13.g(R.string.toolsui_plobby_pick_done, to), AbstractC1416Np2.o(70944952, to, new ZX(list, list2, ek0, mk0, c7486t52, 3)), null, null, false, to, ((i >> 9) & 112) | 3072, 112);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc((Object) ek0, (Object) list, (Object) list2, (AbstractC5016jD0) mk0, interfaceC0439Ef0, i, 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i4;
        Object Q;
        Object obj;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Object Q2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C5276kF1 v;
        to.d0(-1749216264);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | 48;
        int i6 = i2 & 4;
        if (i6 != 0) {
            i5 = i3 | 432;
        } else if ((i & 896) == 0) {
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i5 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i5;
            if ((i4 & 731) == 146 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (i6 != 0) {
                    interfaceC0439Ef02 = null;
                }
                InterfaceC0439Ef0 interfaceC0439Ef04 = interfaceC0439Ef02;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) to.l(TS0.a);
                C0204By1 k = YS2.k(to);
                to.b0(1665268372);
                Q = to.Q();
                obj = OO.a;
                if (Q == obj) {
                    Q = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
                    to.l0(Q);
                }
                interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
                to.r(false);
                String g = p13.g(R.string.toolsui_plobby_with_friends, to);
                to.b0(1665271745);
                Q2 = to.Q();
                if (Q2 == obj) {
                    Q2 = new C8750y90(interfaceC1367Nd1, 24);
                    to.l0(Q2);
                }
                to.r(false);
                AbstractC5833mT2.r(g, (InterfaceC0439Ef0) Q2, c9113zb1, M03.O(), null, false, to, ((i4 << 3) & 896) | 48, 48);
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    to.b0(1665277218);
                    Object Q3 = to.Q();
                    if (Q3 == obj) {
                        interfaceC1367Nd12 = interfaceC1367Nd1;
                        Q3 = new C8750y90(interfaceC1367Nd12, 25);
                        to.l0(Q3);
                    } else {
                        interfaceC1367Nd12 = interfaceC1367Nd1;
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) Q3;
                    to.r(false);
                    to.b0(1665278497);
                    boolean g2 = to.g(interfaceC0543Ff0);
                    Object Q4 = to.Q();
                    if (g2 || Q4 == obj) {
                        Q4 = new C8996z80(interfaceC0543Ff0, interfaceC1367Nd12, 2);
                        to.l0(Q4);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef06 = (InterfaceC0439Ef0) Q4;
                    to.r(false);
                    to.b0(1665280859);
                    boolean g3 = to.g(interfaceC0543Ff0) | ((i4 & 896) == 256);
                    Object Q5 = to.Q();
                    if (g3 || Q5 == obj) {
                        Q5 = new HK0(interfaceC0439Ef04, interfaceC0543Ff0, interfaceC1367Nd12);
                        to.l0(Q5);
                    }
                    to.r(false);
                    e(str, k, interfaceC0439Ef05, interfaceC0439Ef06, (InterfaceC0439Ef0) Q5, to, (i4 & 14) | 448);
                }
                interfaceC0216Cb12 = c9113zb1;
                interfaceC0439Ef03 = interfaceC0439Ef04;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                interfaceC0439Ef03 = interfaceC0439Ef02;
            }
            v = to.v();
            if (v == null) {
                v.d = new C1249Ma((Object) str, (Object) interfaceC0216Cb12, interfaceC0439Ef03, i, i2, 7);
                return;
            }
            return;
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        i4 = i5;
        if ((i4 & 731) == 146) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i6 != 0) {
        }
        InterfaceC0439Ef0 interfaceC0439Ef042 = interfaceC0439Ef02;
        InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) to.l(TS0.a);
        C0204By1 k2 = YS2.k(to);
        to.b0(1665268372);
        Q = to.Q();
        obj = OO.a;
        if (Q == obj) {
        }
        interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        String g4 = p13.g(R.string.toolsui_plobby_with_friends, to);
        to.b0(1665271745);
        Q2 = to.Q();
        if (Q2 == obj) {
        }
        to.r(false);
        AbstractC5833mT2.r(g4, (InterfaceC0439Ef0) Q2, c9113zb12, M03.O(), null, false, to, ((i4 << 3) & 896) | 48, 48);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
        }
        interfaceC0216Cb12 = c9113zb12;
        interfaceC0439Ef03 = interfaceC0439Ef042;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    public static final void c(C3299cM1 c3299cM1, C0204By1 c0204By1, String str, C0208Bz1 c0208Bz1, TO to, int i) {
        String str2;
        int i2;
        Iterator it;
        Object obj;
        boolean equals;
        String str3;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC7329sT interfaceC7329sT;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C0767Hj0 c0767Hj0;
        boolean z;
        EK0 ek0;
        TO to2;
        ?? r10;
        boolean z2;
        int i3;
        float f;
        Object obj2;
        String str4;
        to.d0(-1502368004);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c0204By1.g, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c0204By1.e, to);
        List list = FK0.a;
        List list2 = (List) d.getValue();
        String str5 = "0";
        String str6 = c3299cM1.w;
        String str7 = str6 == null ? "0" : str6;
        ArrayList arrayList = new ArrayList();
        List list3 = c3299cM1.c;
        for (Object obj3 : list3) {
            if (!AbstractC2396Xa2.p(((RL1) obj3).a)) {
                arrayList.add(obj3);
            }
        }
        Integer num = c3299cM1.v;
        int l = BU2.l(num != null ? num.intValue() : 4, 2, 4);
        int size = arrayList.size();
        int i4 = size <= 4 ? size : 4;
        if (l >= i4) {
            i4 = l;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            RL1 rl1 = (RL1) it2.next();
            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(rl1.c).toString());
            if (k != null) {
                str4 = str5;
                if (BU2.v(0, i4).e(k.intValue()) && !hashMap.containsKey(k)) {
                    hashMap.put(k, rl1);
                    str5 = str4;
                }
            } else {
                str4 = str5;
            }
            arrayList2.add(rl1);
            str5 = str4;
        }
        String str8 = str5;
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            RL1 rl12 = (RL1) it3.next();
            C8954yy0 it4 = BU2.v(0, i4).iterator();
            while (true) {
                if (it4.P) {
                    obj2 = it4.next();
                    if (!hashMap.containsKey(Integer.valueOf(((Number) obj2).intValue()))) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            Integer num2 = (Integer) obj2;
            if (num2 == null) {
                break;
            } else {
                hashMap.put(num2, rl12);
            }
        }
        C9204zy0 v = BU2.v(0, i4);
        ArrayList arrayList3 = new ArrayList(UK.t(v, 10));
        C8954yy0 it5 = v.iterator();
        while (it5.P) {
            int a = it5.a();
            RL1 rl13 = (RL1) hashMap.get(Integer.valueOf(a));
            C8954yy0 c8954yy0 = it5;
            arrayList3.add(new DK0(a, rl13, rl13 != null && TX2.b(rl13.c, str7), rl13 != null && TX2.b(rl13.a, str)));
            it5 = c8954yy0;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it6 = list2.iterator();
        while (true) {
            boolean hasNext = it6.hasNext();
            str2 = c3299cM1.a;
            if (!hasNext) {
                break;
            }
            Object next = it6.next();
            C0623Fz0 c0623Fz0 = (C0623Fz0) next;
            if (c0623Fz0.c && TX2.b(c0623Fz0.g, str2)) {
                arrayList4.add(next);
            }
        }
        if (arrayList4.isEmpty()) {
            i2 = 0;
        } else {
            Iterator it7 = arrayList4.iterator();
            i2 = 0;
            while (it7.hasNext()) {
                C0623Fz0 c0623Fz02 = (C0623Fz0) it7.next();
                if (c0623Fz02.f.O) {
                    it = it7;
                } else {
                    if (!list3.isEmpty()) {
                        Iterator it8 = list3.iterator();
                        while (it8.hasNext()) {
                            it = it7;
                            Iterator it9 = it8;
                            if (TX2.b(((RL1) it8.next()).a, c0623Fz02.d.a)) {
                                break;
                            }
                            it8 = it9;
                            it7 = it;
                        }
                    }
                    it = it7;
                    i2++;
                    if (i2 < 0) {
                        TK.r();
                        throw null;
                    }
                }
                it7 = it;
            }
        }
        int size2 = hashMap.size();
        Iterator it10 = list3.iterator();
        while (true) {
            if (it10.hasNext()) {
                obj = it10.next();
                if (TX2.b(((RL1) obj).c, str7)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        RL1 rl14 = (RL1) obj;
        String j = c3299cM1.j(str);
        if (j == null) {
            equals = false;
        } else {
            if (str6 == null) {
                str6 = str8;
            }
            equals = j.equals(str6);
        }
        if (rl14 == null || (str3 = rl14.b) == null) {
            str3 = null;
        } else if (AbstractC2396Xa2.p(str3)) {
            str3 = rl14.a;
        }
        if (str3 == null) {
            str3 = "";
        }
        String str9 = str3;
        int i5 = (i4 - size2) - i2;
        EK0 ek02 = new EK0(c3299cM1.a, c3299cM1.b, i4, arrayList3, size2, equals, str9, arrayList4, i5 < 0 ? 0 : i5);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        if (Q == c0767Hj02) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
        to.b0(236077883);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj02) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
        Object k2 = AbstractC2628Zg2.k(236079771, to, false);
        if (k2 == c0767Hj02) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(236081531, to, false);
        if (k3 == c0767Hj02) {
            k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(236083259, to, false);
        if (k4 == c0767Hj02) {
            k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
        to.r(false);
        to.b0(236084952);
        boolean g = to.g(str2);
        Object Q3 = to.Q();
        if (g || Q3 == c0767Hj02) {
            Q3 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f2 = 1.0f;
        AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, C7363sb1.b0, AbstractC1416Np2.o(12056557, to, new I4(ek02, 14)), to, 14155782, 62);
        to.b0(236104988);
        Iterator it11 = SK.u0(arrayList3, 2, 2, true).iterator();
        while (it11.hasNext()) {
            List list4 = (List) it11.next();
            InterfaceC0216Cb1 d3 = d.d(c9113zb1, f2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.X, to, 6);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d3);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            InterfaceC1367Nd1 interfaceC1367Nd18 = interfaceC1367Nd14;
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
            to.b0(503939559);
            Iterator it12 = list4.iterator();
            while (it12.hasNext()) {
                DK0 dk0 = (DK0) it12.next();
                Iterator it13 = it12;
                Iterator it14 = it11;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                f(dk0, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), to, 0);
                it11 = it14;
                it12 = it13;
            }
            Iterator it15 = it11;
            to.r(false);
            to.b0(503941478);
            if (list4.size() == 1) {
                f = 1.0f;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            } else {
                f = 1.0f;
            }
            to.r(false);
            to.r(true);
            f2 = f;
            interfaceC1367Nd14 = interfaceC1367Nd18;
            it11 = it15;
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = interfaceC1367Nd14;
        to.r(false);
        to.b0(236116059);
        List<C0623Fz0> list5 = ek02.h;
        if (!list5.isEmpty()) {
            interfaceC1367Nd12 = interfaceC1367Nd19;
            interfaceC1367Nd1 = interfaceC1367Nd13;
            interfaceC7329sT = interfaceC7329sT2;
            c0767Hj0 = c0767Hj02;
            AbstractC5833mT2.g(p13.g(R.string.toolsui_plobby_invites, to), null, 0L, to, 0);
            for (C0623Fz0 c0623Fz03 : list5) {
                d(c0623Fz03, new C4224g3((AS) interfaceC7329sT, c0204By1, c0623Fz03, 26), new C8628xf0(c0204By1, c0623Fz03, 1), to, 0);
            }
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd13;
            interfaceC7329sT = interfaceC7329sT2;
            interfaceC1367Nd12 = interfaceC1367Nd19;
            c0767Hj0 = c0767Hj02;
        }
        to.r(false);
        to.b0(236125101);
        boolean z3 = ek02.f;
        if (z3) {
            String g2 = p13.g(R.string.toolsui_plobby_invite, to);
            to.b0(236127019);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj0) {
                Q4 = new C8750y90(interfaceC1367Nd1, 28);
                to.l0(Q4);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q4;
            to.r(false);
            z = z3;
            TO to3 = to;
            AbstractC5833mT2.r(g2, interfaceC0439Ef0, null, M03.O(), AbstractC2018Tk0.r, ek02.i > 0, to, 24624, 4);
            to3.b0(236130425);
            int i7 = ek02.c;
            int i8 = ek02.e;
            if (i8 >= i7) {
                i3 = i8;
                ek0 = ek02;
                AbstractC5833mT2.h(p13.g(R.string.toolsui_plobby_full, to3), null, false, false, null, null, to, 0, 62);
            } else {
                i3 = i8;
                ek0 = ek02;
            }
            to3.r(false);
            int i9 = i3;
            AbstractC5833mT2.q(p13.g(R.string.toolsui_ludo_start, to3), new C1461Ob((AS) interfaceC7329sT, interfaceC1367Nd15, interfaceC1367Nd17, c0204By1, c3299cM1, 13), null, null, z && i9 >= 2 && !((Boolean) interfaceC1367Nd15.getValue()).booleanValue(), to, 0, 12);
            if (((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                to3.b0(236146513);
                r10 = 0;
                AbstractC5833mT2.h(p13.g(R.string.toolsui_plobby_starting, to3), null, false, false, null, null, to, 0, 62);
                to3.r(false);
                to2 = to3;
            } else {
                r10 = 0;
                r10 = 0;
                if (!z || i9 < 2) {
                    to3.b0(236149203);
                    AbstractC5833mT2.h(p13.g(R.string.toolsui_plobby_start_need, to3), null, false, false, null, null, to, 0, 62);
                    to3.r(false);
                    to2 = to3;
                } else {
                    to3.b0(-1269243639);
                    to3.r(false);
                    to2 = to3;
                }
            }
        } else {
            z = z3;
            ek0 = ek02;
            to2 = to;
            r10 = 0;
        }
        to2.r(r10);
        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) interfaceC1367Nd17.getValue();
        to2.b0(236151947);
        if (abstractC4701hx1 == null) {
            z2 = true;
        } else {
            z2 = true;
            YS2.c(v(abstractC4701hx1, to2), true, to2, 48, r10);
        }
        to2.r(r10);
        String g3 = p13.g(R.string.toolsui_plobby_leave, to2);
        to2.b0(236155600);
        Object Q5 = to.Q();
        if (Q5 == c0767Hj0) {
            Q5 = new C8750y90(interfaceC1367Nd12, 29);
            to2.l0(Q5);
        }
        to2.r(r10);
        AbstractC5833mT2.r(g3, (InterfaceC0439Ef0) Q5, null, M03.y(), AbstractC2018Tk0.s, ((Boolean) interfaceC1367Nd16.getValue()).booleanValue() ^ z2, to, 24624, 4);
        AbstractC5833mT2.h(p13.g(R.string.toolsui_plobby_expires, to2), null, false, false, null, null, to, 0, 62);
        to2.b0(236161333);
        if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
            List list6 = ((C0308Cy1) d2.getValue()).b;
            List list7 = (List) d.getValue();
            MK0 mk0 = new MK0((AS) interfaceC7329sT, c0204By1, c3299cM1, interfaceC1367Nd17, 0);
            to2.b0(236178252);
            Object Q6 = to.Q();
            if (Q6 == c0767Hj0) {
                Q6 = new C8750y90(interfaceC1367Nd1, 26);
                to2.l0(Q6);
            }
            to2.r(r10);
            a(ek0, list6, list7, mk0, (InterfaceC0439Ef0) Q6, to, 25160);
        }
        to2.r(r10);
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            String g4 = p13.g(z ? R.string.toolsui_plobby_leave_host_q : R.string.toolsui_plobby_leave_q, to2);
            to2.b0(236185265);
            Object Q7 = to.Q();
            if (Q7 == c0767Hj0) {
                Q7 = new C8750y90(interfaceC1367Nd12, 27);
                to2.l0(Q7);
            }
            to2.r(r10);
            AbstractC8082vT2.b(g4, (InterfaceC0439Ef0) Q7, p13.g(R.string.toolsui_proom_cancel, to2), null, p13.g(R.string.toolsui_plobby_leave_yes, to2), new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd12, interfaceC1367Nd16, (Object) c0204By1, (Object) c3299cM1, (Object) c0208Bz1, interfaceC1367Nd17, 5), true, to, 1572912, 8);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new L8((Object) c3299cM1, (Object) c0204By1, (Serializable) str, (InterfaceC0439Ef0) c0208Bz1, i, 8);
        }
    }

    public static final void d(C0623Fz0 c0623Fz0, C4224g3 c4224g3, C8628xf0 c8628xf0, TO to, int i) {
        int i2;
        to.d0(2142509761);
        if ((i & 14) == 0) {
            i2 = (to.g(c0623Fz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c4224g3) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c8628xf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(-2051420496, to, new C8131vg((Object) c0623Fz0, (Object) c4224g3, (Object) c8628xf0, 12, false)), to, 12582918, 126);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c0623Fz0, (InterfaceC0439Ef0) c4224g3, (Object) c8628xf0, i, 27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0103 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(String str, C0204By1 c0204By1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, TO to, int i) {
        C3299cM1 c3299cM1;
        C3697dx1 c3697dx1;
        boolean z;
        C5276kF1 v;
        to.d0(1098932049);
        YS2.b(c0204By1, to, 8);
        AbstractC6793qJ2.e(to, new NK0(c0204By1, null), C0589Fq2.a);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c0204By1.i, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c0204By1.c, to);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(240353272);
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = AbstractC5717m03.i(4);
            to.l0(Q2);
        }
        C2663Zp1 c2663Zp1 = (C2663Zp1) Q2;
        Object k = AbstractC2628Zg2.k(240355403, to, false);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(240357117, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
        to.r(false);
        InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(c0204By1.e, to);
        C3299cM1 c3299cM12 = (C3299cM1) d.getValue();
        if (c3299cM12 != null) {
            C5756mA1 c5756mA1 = ((C0308Cy1) d3.getValue()).a;
            String str2 = c5756mA1 != null ? c5756mA1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            if (c3299cM12.f(str2)) {
                c3299cM1 = c3299cM12;
                AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) interfaceC1367Nd12.getValue();
                c3697dx1 = !(abstractC4701hx1 instanceof C3697dx1) ? (C3697dx1) abstractC4701hx1 : null;
                if (c3697dx1 != null) {
                    List list = FK0.a;
                    if (FK0.a(c3697dx1.a, c3697dx1.b, c3697dx1.c) == 1) {
                        z = true;
                        String g = p13.g(R.string.toolsui_plobby_size_title, to);
                        String g2 = p13.g(R.string.toolsui_proom_cancel, to);
                        C5802mM o = AbstractC1416Np2.o(-1619981828, to, new OK0(c3299cM1, interfaceC0439Ef02, z, interfaceC0439Ef03, d2, c0204By1, c2663Zp1, interfaceC1367Nd1, interfaceC1367Nd12));
                        to.b0(240427373);
                        String g3 = (c3299cM1 == null || z || ((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) ? null : p13.g(R.string.toolsui_plobby_open, to);
                        to.r(false);
                        AbstractC8082vT2.b(g, interfaceC0439Ef0, g2, o, g3, new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd1, interfaceC1367Nd12, (Object) c0204By1, (Object) str, (Object) interfaceC0439Ef02, (InterfaceC1367Nd1) c2663Zp1, 6), false, to, ((i >> 3) & 112) | 3072, 64);
                        v = to.v();
                        if (v != null) {
                            v.d = new C0946Jc(str, c0204By1, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, i, 8);
                            return;
                        }
                        return;
                    }
                }
                z = false;
                String g4 = p13.g(R.string.toolsui_plobby_size_title, to);
                String g22 = p13.g(R.string.toolsui_proom_cancel, to);
                C5802mM o2 = AbstractC1416Np2.o(-1619981828, to, new OK0(c3299cM1, interfaceC0439Ef02, z, interfaceC0439Ef03, d2, c0204By1, c2663Zp1, interfaceC1367Nd1, interfaceC1367Nd12));
                to.b0(240427373);
                if (c3299cM1 == null) {
                }
                to.r(false);
                AbstractC8082vT2.b(g4, interfaceC0439Ef0, g22, o2, g3, new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd1, interfaceC1367Nd12, (Object) c0204By1, (Object) str, (Object) interfaceC0439Ef02, (InterfaceC1367Nd1) c2663Zp1, 6), false, to, ((i >> 3) & 112) | 3072, 64);
                v = to.v();
                if (v != null) {
                }
            }
        }
        c3299cM1 = null;
        AbstractC4701hx1 abstractC4701hx12 = (AbstractC4701hx1) interfaceC1367Nd12.getValue();
        if (!(abstractC4701hx12 instanceof C3697dx1)) {
        }
        if (c3697dx1 != null) {
        }
        z = false;
        String g42 = p13.g(R.string.toolsui_plobby_size_title, to);
        String g222 = p13.g(R.string.toolsui_proom_cancel, to);
        C5802mM o22 = AbstractC1416Np2.o(-1619981828, to, new OK0(c3299cM1, interfaceC0439Ef02, z, interfaceC0439Ef03, d2, c0204By1, c2663Zp1, interfaceC1367Nd1, interfaceC1367Nd12));
        to.b0(240427373);
        if (c3299cM1 == null) {
        }
        to.r(false);
        AbstractC8082vT2.b(g42, interfaceC0439Ef0, g222, o22, g3, new C4316gQ((AS) interfaceC7329sT, interfaceC1367Nd1, interfaceC1367Nd12, (Object) c0204By1, (Object) str, (Object) interfaceC0439Ef02, (InterfaceC1367Nd1) c2663Zp1, 6), false, to, ((i >> 3) & 112) | 3072, 64);
        v = to.v();
        if (v != null) {
        }
    }

    public static final void f(DK0 dk0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-2138662408);
        if ((i & 14) == 0) {
            i2 = (to.g(dk0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            AbstractC5833mT2.m(dk0.d, C0651Gg0.q, interfaceC0216Cb1, AbstractC1416Np2.o(1085533603, to, new C3726e4(13, dk0.b, dk0)), to, ((i2 << 3) & 896) | 3072);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(dk0, interfaceC0216Cb1, i, 24);
        }
    }

    public static final boolean g(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 67108864) != 0;
    }

    public static final int h(int i, int[] iArr) {
        return iArr[(i * 5) + 4];
    }

    public static final int i(int i, int[] iArr) {
        return iArr[(i * 5) + 3];
    }

    public static final boolean j(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 268435456) != 0;
    }

    public static final boolean k(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 536870912) != 0;
    }

    public static final boolean l(int i, int[] iArr) {
        return (iArr[(i * 5) + 1] & 1073741824) != 0;
    }

    public static final int m(int i, int i2, ArrayList arrayList) {
        int w = w(i, i2, arrayList);
        return w >= 0 ? w : -(w + 1);
    }

    public static final int n(int i, int[] iArr) {
        return iArr[(i * 5) + 1] & 67108863;
    }

    public static final int o(int i, int[] iArr) {
        return iArr[(i * 5) + 2];
    }

    public static final int p(int i, int[] iArr) {
        int i2 = i * 5;
        return t(iArr[i2 + 1] >> 28) + iArr[i2 + 4];
    }

    public static final void q(int i, int i2, int[] iArr) {
        ZE2.j(i2 >= 0);
        iArr[(i * 5) + 3] = i2;
    }

    public static final void r(int i, int i2, int[] iArr) {
        ZE2.j(i2 >= 0 && i2 < 67108863);
        int i3 = (i * 5) + 1;
        iArr[i3] = i2 | (iArr[i3] & (-67108864));
    }

    public static final void s(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC4817iP2.c(th, th2);
            }
        }
    }

    public static final int t(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final String u(String str, TO to) {
        int i;
        int i2;
        String s;
        to.b0(594158027);
        int hashCode = str.hashCode();
        if (hashCode == -875170884) {
            if (str.equals("lobby_expired")) {
                i = 1344980327;
                i2 = R.string.toolsui_plobby_reason_expired;
                s = AT0.f(to, i, i2, to, false);
            }
            to.b0(1344984995);
            s = VS2.s(str, to);
            to.r(false);
        } else if (hashCode != -800744605) {
            if (hashCode == -717509570 && str.equals("host_left")) {
                i = 1344977769;
                i2 = R.string.toolsui_plobby_reason_host_left;
                s = AT0.f(to, i, i2, to, false);
            }
            to.b0(1344984995);
            s = VS2.s(str, to);
            to.r(false);
        } else {
            if (str.equals("others_left")) {
                i = 1344982763;
                i2 = R.string.toolsui_plobby_reason_others_left;
                s = AT0.f(to, i, i2, to, false);
            }
            to.b0(1344984995);
            s = VS2.s(str, to);
            to.r(false);
        }
        to.r(false);
        return s;
    }

    public static final String v(AbstractC4701hx1 abstractC4701hx1, TO to) {
        to.b0(959071045);
        to.b0(-1750172346);
        if (abstractC4701hx1 instanceof C3697dx1) {
            List list = FK0.a;
            C3697dx1 c3697dx1 = (C3697dx1) abstractC4701hx1;
            switch (AbstractC8195vw.C(FK0.a(c3697dx1.a, c3697dx1.b, c3697dx1.c))) {
                case 0:
                    String f = AT0.f(to, 1579334920, R.string.toolsui_plobby_unsupported, to, false);
                    to.r(false);
                    to.r(false);
                    return f;
                case 1:
                    String f2 = AT0.f(to, 1579430090, R.string.toolsui_plobby_have_room, to, false);
                    to.r(false);
                    to.r(false);
                    return f2;
                case 2:
                    String f3 = AT0.f(to, 1579524423, R.string.toolsui_plobby_err_not_host, to, false);
                    to.r(false);
                    to.r(false);
                    return f3;
                case 3:
                    String f4 = AT0.f(to, 1579620616, R.string.toolsui_plobby_err_too_few, to, false);
                    to.r(false);
                    to.r(false);
                    return f4;
                case 4:
                    String f5 = AT0.f(to, 1579712655, R.string.toolsui_plobby_full, to, false);
                    to.r(false);
                    to.r(false);
                    return f5;
                case 5:
                    String f6 = AT0.f(to, 1579801160, R.string.toolsui_plobby_err_started, to, false);
                    to.r(false);
                    to.r(false);
                    return f6;
                case 6:
                    String f7 = AT0.f(to, 1579990601, R.string.toolsui_plobby_err_closed, to, false);
                    to.r(false);
                    to.r(false);
                    return f7;
                case 7:
                    String f8 = AT0.f(to, 1579896392, R.string.toolsui_plobby_inv_old_app, to, false);
                    to.r(false);
                    to.r(false);
                    return f8;
                case 8:
                    to.b0(1580081152);
                    to.r(false);
                    break;
                default:
                    to.b0(1580092994);
                    to.r(false);
                    break;
            }
        }
        to.r(false);
        String l = YS2.l(abstractC4701hx1, to);
        to.r(false);
        return l;
    }

    public static final int w(int i, int i2, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int i5 = ((C3245c9) arrayList.get(i4)).a;
            if (i5 < 0) {
                i5 += i2;
            }
            int c = TX2.c(i5, i);
            if (c < 0) {
                i3 = i4 + 1;
            } else {
                if (c <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }
}
