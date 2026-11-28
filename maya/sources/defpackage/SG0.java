package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class SG0 {
    public static final Map a;
    public static final SimpleDateFormat b;

    static {
        ZF0 zf0 = ZF0.Q;
        ZF0 zf02 = ZF0.R;
        C1727Qp1 c1727Qp1 = new C1727Qp1(zf0, zf02);
        ZF0 zf03 = ZF0.S;
        a = CP0.f(c1727Qp1, new C1727Qp1(zf02, zf03), new C1727Qp1(zf03, ZF0.T));
        b = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
    }

    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, P2 p2, TO to, int i) {
        int i2;
        to.d0(2006615404);
        if ((i & 14) == 0) {
            i2 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(p2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            List m = TK.m(Integer.valueOf(R.string.toolsui_mkt_f_name), Integer.valueOf(R.string.toolsui_mkt_p_phone), Integer.valueOf(R.string.toolsui_leads_f_need), Integer.valueOf(R.string.toolsui_leads_l_budget), Integer.valueOf(R.string.toolsui_leads_f_urgency), Integer.valueOf(R.string.toolsui_leads_f_source));
            to.b0(1642396793);
            Object Q = to.Q();
            Object obj = Q;
            if (Q == OO.a) {
                ArrayList arrayList = new ArrayList(UK.t(m, 10));
                Iterator it = m.iterator();
                while (it.hasNext()) {
                    ((Number) it.next()).intValue();
                    arrayList.add(AbstractC6217o03.g("", C7562tO2.d0));
                }
                to.l0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-1436921420, to, new K8(17, list, p2)), null, AbstractC1416Np2.o(492010806, to, new C5476l3(interfaceC0439Ef0, 11)), null, AbstractC5306kN.c, AbstractC1416Np2.o(1237925497, to, new DG0(m, list, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6226o3(interfaceC0439Ef0, p2, i, 2);
        }
    }

    public static final void b(VF0 vf0, YF0 yf0, InterfaceC0439Ef0 interfaceC0439Ef0, A1 a1, QG0 qg0, TO to, int i) {
        to.d0(-671782772);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(1074460977);
        long j = vf0.a;
        boolean f = to.f(j);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (f || Q == c0767Hj0) {
            Q = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        to.r(false);
        to.b0(1074463092);
        boolean f2 = to.f(j);
        Object Q2 = to.Q();
        if (f2 || Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q2);
        }
        to.r(false);
        long currentTimeMillis = System.currentTimeMillis();
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(382055124, to, new HG0(vf0, context, interfaceC0439Ef0, a1, currentTimeMillis)), null, AbstractC1416Np2.o(745521622, to, new IG0((InterfaceC1367Nd1) Q2, qg0, interfaceC0439Ef0)), null, AbstractC1416Np2.o(1108988120, to, new K8(18, vf0, yf0)), AbstractC1416Np2.o(1290721369, to, new C4778iG(vf0, currentTimeMillis, interfaceC1367Nd1, a1, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 6) & 14) | 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc((Object) vf0, (Object) yf0, (Object) interfaceC0439Ef0, (AbstractC5016jD0) a1, (InterfaceC0439Ef0) qg0, i, 6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x023b, code lost:
    
        if (defpackage.TX2.b(r48.Q(), java.lang.Integer.valueOf(r9)) == false) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C7797uL c7797uL, C8683xt c8683xt, TO to, int i) {
        InterfaceC7329sT interfaceC7329sT;
        C6029nG0 c6029nG0;
        Object obj;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC0216Cb1 a2;
        C7797uL c7797uL2;
        Object obj2;
        Context context;
        Object obj3;
        TO to2;
        InterfaceC7329sT interfaceC7329sT2;
        Object obj4;
        TO to3;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        int i2 = 0;
        to.d0(1560758051);
        to.b0(-591721349);
        if (c8683xt == null) {
            R03.a(p13.g(R.string.toolsui_mkt_add_business_first, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new JG0(c7797uL, c8683xt, i, i2);
                return;
            }
            return;
        }
        to.r(false);
        Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        Object obj5 = OO.a;
        if (Q == obj5) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT3 = ((C3810eP) Q).N;
        to.b0(-591715141);
        Object Q2 = to.Q();
        if (Q2 == obj5) {
            Q2 = C6029nG0.i.u(context2);
            to.l0(Q2);
        }
        C6029nG0 c6029nG02 = (C6029nG0) Q2;
        to.r(false);
        AbstractC6793qJ2.e(to, new KG0(c6029nG02, null), C0589Fq2.a);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c6029nG02.f, to);
        long currentTimeMillis = System.currentTimeMillis();
        to.b0(-591708635);
        Object Q3 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q3 == obj5) {
            Q3 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q3;
        Object k = AbstractC2628Zg2.k(-591706656, to, false);
        if (k == obj5) {
            k = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-591704774, to, false);
        if (k2 == obj5) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-591697465, to, false);
        if (k3 == obj5) {
            k3 = AbstractC6577pS0.b(context2);
            to.l0(k3);
        }
        XF0 xf0 = (XF0) k3;
        to.r(false);
        Object obj6 = (List) d.getValue();
        to.b0(-591695394);
        boolean g = to.g(obj6);
        long j = c8683xt.a;
        boolean f = g | to.f(j);
        Object Q4 = to.Q();
        if (f || Q4 == obj5) {
            List list = (List) d.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6029nG0 c6029nG03 = c6029nG02;
                Object next = it.next();
                Iterator it2 = it;
                InterfaceC7329sT interfaceC7329sT4 = interfaceC7329sT3;
                if (((VF0) next).b == j) {
                    arrayList.add(next);
                }
                c6029nG02 = c6029nG03;
                it = it2;
                interfaceC7329sT3 = interfaceC7329sT4;
            }
            interfaceC7329sT = interfaceC7329sT3;
            c6029nG0 = c6029nG02;
            to.l0(arrayList);
            obj = arrayList;
        } else {
            interfaceC7329sT = interfaceC7329sT3;
            c6029nG0 = c6029nG02;
            obj = Q4;
        }
        List list2 = (List) obj;
        to.r(false);
        Object obj7 = (ZF0) interfaceC1367Nd13.getValue();
        to.b0(-591692179);
        boolean g2 = to.g(obj7) | to.g(list2);
        Object Q5 = to.Q();
        if (g2 || Q5 == obj5) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj8 : list2) {
                VF0 vf0 = (VF0) obj8;
                if (((ZF0) interfaceC1367Nd13.getValue()) != null) {
                    if (vf0.k == ((ZF0) interfaceC1367Nd13.getValue())) {
                        arrayList2.add(obj8);
                    }
                } else if (!vf0.k.a()) {
                    arrayList2.add(obj8);
                }
            }
            ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                VF0 vf02 = (VF0) it3.next();
                arrayList3.add(new C1727Qp1(vf02, AbstractC5607lZ2.f(vf02, c8683xt, currentTimeMillis, xf0)));
            }
            Q5 = SK.k0(arrayList3, new C7107ra(new C7107ra(new RG0(0, currentTimeMillis), 12), 13));
            to.l0(Q5);
        }
        List list3 = (List) Q5;
        to.r(false);
        C7562tO2 c7562tO22 = AbstractC3385ci.a;
        float f2 = X51.b;
        C2525Yh g3 = AbstractC3385ci.g(f2);
        C9113zb1 c9113zb1 = C9113zb1.b;
        C2553Yo c2553Yo = C7363sb1.X;
        C8803yM1 b2 = AbstractC8553xM1.b(g3, c2553Yo, to, 6);
        int i3 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
        boolean z2 = to.a instanceof InterfaceC1693Qh;
        if (!z2) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef0);
        } else {
            to.o0();
        }
        C6060nO c6060nO = JO.f;
        YQ2.c(to, c6060nO, b2);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O) {
            z = z2;
        } else {
            z = z2;
        }
        AbstractC4244g8.n(i3, to, i3, c6060nO3);
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        String g4 = p13.g(R.string.toolsui_leads_add, to);
        to.b0(1131785224);
        Object Q6 = to.Q();
        if (Q6 == obj5) {
            Q6 = new C8750y90(interfaceC1367Nd15, 20);
            to.l0(Q6);
        }
        to.r(false);
        boolean z3 = z;
        C6029nG0 c6029nG04 = c6029nG0;
        OV0.a(g4, (InterfaceC0439Ef0) Q6, null, null, false, 0L, to, 48, 60);
        OV0.c(p13.g(R.string.toolsui_leads_export, to), new E0(context2, 27), null, null, !list2.isEmpty(), 0L, to, 0, 44);
        to.r(true);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
        InterfaceC0216Cb1 b3 = FY2.b(c9113zb1, FY2.d(0, to, 0, 1));
        C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo, to, 6);
        int i4 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, b3);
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
        YQ2.c(to, c6060nO, b4);
        YQ2.c(to, c6060nO2, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h2);
        boolean z4 = ((ZF0) interfaceC1367Nd13.getValue()) == null;
        to.b0(1131800328);
        Object Q7 = to.Q();
        if (Q7 == obj5) {
            interfaceC1367Nd1 = interfaceC1367Nd13;
            Q7 = new C8750y90(interfaceC1367Nd1, 21);
            to.l0(Q7);
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd13;
        }
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd16 = interfaceC1367Nd1;
        AbstractC6028nG.d(z4, (InterfaceC0439Ef0) Q7, AbstractC1416Np2.o(293338669, to, new LD0(1, list2)), null, false, null, null, null, null, null, null, null, to, 432, 0, 4088);
        to.b0(1131806353);
        C2980b50 c2980b50 = ZF0.X;
        C2957b0 j2 = AbstractC3637di0.j(c2980b50, c2980b50);
        while (j2.hasNext()) {
            Object obj9 = (ZF0) j2.next();
            boolean z5 = ((ZF0) interfaceC1367Nd16.getValue()) == obj9;
            to.b0(231726820);
            boolean g5 = to.g(obj9);
            Object Q8 = to.Q();
            if (g5 || Q8 == obj5) {
                interfaceC1367Nd12 = interfaceC1367Nd16;
                Q8 = new B80(14, obj9, interfaceC1367Nd12);
                to.l0(Q8);
            } else {
                interfaceC1367Nd12 = interfaceC1367Nd16;
            }
            to.r(false);
            AbstractC6028nG.d(z5, (InterfaceC0439Ef0) Q8, AbstractC1416Np2.o(53207640, to, new K8(19, obj9, list2)), null, false, null, null, null, null, null, null, null, to, 384, 0, 4088);
            interfaceC1367Nd16 = interfaceC1367Nd12;
        }
        to.r(false);
        to.r(true);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
        if (list3.isEmpty()) {
            to.b0(-1161046206);
            R03.a(p13.g(R.string.toolsui_leads_empty, to), null, null, to, 0);
            to.r(false);
            c7797uL2 = c7797uL;
            obj2 = null;
        } else {
            to.b0(-1160912069);
            a2 = c7797uL.a(c9113zb1, true);
            C7562tO2 c7562tO23 = AbstractC3385ci.a;
            c7797uL2 = c7797uL;
            obj2 = null;
            TY2.a(a2, null, null, false, AbstractC3385ci.g(X51.b), null, null, false, new C2609Zc(list3, interfaceC1367Nd14, currentTimeMillis, 2), to, 24576, 238);
            to.r(false);
        }
        to.b0(-591578633);
        if (((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
            to.b0(-591576950);
            Object Q9 = to.Q();
            if (Q9 == obj5) {
                Q9 = new C8750y90(interfaceC1367Nd15, 22);
                to.l0(Q9);
            }
            to.r(false);
            interfaceC7329sT2 = interfaceC7329sT;
            context = context2;
            obj3 = obj5;
            to2 = to;
            a((InterfaceC0439Ef0) Q9, new P2((AS) interfaceC7329sT, interfaceC1367Nd15, c6029nG04, c8683xt, context, 8), to2, 6);
        } else {
            context = context2;
            obj3 = obj5;
            to2 = to;
            interfaceC7329sT2 = interfaceC7329sT;
        }
        to2.r(false);
        Long l = (Long) interfaceC1367Nd14.getValue();
        if (l != null) {
            long longValue = l.longValue();
            Iterator it4 = ((List) d.getValue()).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj4 = null;
                    break;
                }
                Object next2 = it4.next();
                if (((VF0) next2).a == longValue) {
                    obj4 = next2;
                    break;
                }
            }
            VF0 vf03 = (VF0) obj4;
            to2.b0(-591566704);
            if (vf03 == null) {
                interfaceC1367Nd14.setValue(null);
                to3 = to2;
            } else {
                YF0 f3 = AbstractC5607lZ2.f(vf03, c8683xt, currentTimeMillis, xf0);
                to2.b0(1131895270);
                Object Q10 = to.Q();
                if (Q10 == obj3) {
                    Q10 = new C8750y90(interfaceC1367Nd14, 23);
                    to2.l0(Q10);
                }
                to2.r(false);
                AS as = (AS) interfaceC7329sT2;
                to3 = to2;
                b(vf03, f3, (InterfaceC0439Ef0) Q10, new A1(as, c6029nG04, context, 29), new QG0(0, longValue, as, interfaceC1367Nd14, c6029nG04, context), to, 456);
            }
            to3.r(false);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new JG0(c7797uL2, c8683xt, i, 1);
        }
    }

    public static final void d(String str, String str2, TO to, int i) {
        int i2;
        to.d0(1883917680);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            if (AbstractC2396Xa2.p(str2)) {
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new EG0(i, 0, str, str2);
                    return;
                }
                return;
            }
            String upperCase = str.toUpperCase(Locale.ROOT);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(upperCase, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i3 >> 3) & 14, 0, 65530);
            AbstractC8216w03.a(to, d.f(C9113zb1.b, X51.b));
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new EG0(i, 1, str, str2);
        }
    }

    public static final void e(A1 a1, long j, VF0 vf0, ZF0 zf0) {
        long j2 = zf0 == ZF0.R ? j : vf0.o;
        long j3 = zf0.a() ? 0L : vf0.p;
        StringBuilder g = AbstractC8232w42.g("Stage: ", vf0.k.O, " -> ");
        g.append(zf0.O);
        a1.l(VF0.a(vf0, 0L, 0L, null, null, null, null, null, null, null, null, zf0, SK.e0(new WF0(j, g.toString()), vf0.l), 0L, 0L, j2, j3, 0, 78847));
    }

    public static final int f(ZF0 zf0) {
        int ordinal = zf0.ordinal();
        if (ordinal == 0) {
            return R.string.toolsui_leads_stage_new;
        }
        if (ordinal == 1) {
            return R.string.toolsui_leads_stage_contacted;
        }
        if (ordinal == 2) {
            return R.string.toolsui_leads_stage_qualified;
        }
        if (ordinal == 3) {
            return R.string.toolsui_leads_stage_proposal;
        }
        if (ordinal == 4) {
            return R.string.toolsui_leads_stage_won;
        }
        if (ordinal == 5) {
            return R.string.toolsui_leads_stage_lost;
        }
        throw new RuntimeException();
    }
}
