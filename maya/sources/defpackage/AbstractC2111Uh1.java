package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Uh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2111Uh1 {
    public static final List a = TK.m(new C1727Qp1("is hafte", Integer.valueOf(R.string.toolsui_num_this_week)), new C1727Qp1("pichhle hafte", Integer.valueOf(R.string.toolsui_num_last_week)), new C1727Qp1("is mahine", Integer.valueOf(R.string.toolsui_num_this_month)), new C1727Qp1("pichhle mahine", Integer.valueOf(R.string.toolsui_num_last_month)));

    public static final void a(String str, InterfaceC0439Ef0 interfaceC0439Ef0, C2975b4 c2975b4, TO to, int i) {
        int i2;
        to.d0(-545991842);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c2975b4) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C2980b50 c2980b50 = XC0.a0;
            to.b0(-1274375366);
            Object Q = to.Q();
            Object obj = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            Object obj2 = Q;
            if (Q == obj) {
                ArrayList arrayList = new ArrayList(UK.t(c2980b50, 10));
                C2957b0 c2957b0 = new C2957b0(c2980b50, 0);
                while (c2957b0.hasNext()) {
                    arrayList.add(AbstractC6217o03.g("", c7562tO2));
                }
                to.l0(arrayList);
                obj2 = arrayList;
            }
            List list = (List) obj2;
            Object k = AbstractC2628Zg2.k(-1274373238, to, false);
            if (k == obj) {
                k = AbstractC6217o03.g("", c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1274371638, to, false);
            if (k2 == obj) {
                k2 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1773958054, to, new ZX(c2980b50, list, interfaceC1367Nd12, c2975b4, interfaceC1367Nd1, 5)), null, AbstractC1416Np2.o(1339452456, to, new C5476l3(interfaceC0439Ef0, 21)), null, AbstractC1416Np2.o(904946858, to, new C4909in(str, 8)), AbstractC1416Np2.o(-1459789589, to, new Q6(c2980b50, interfaceC1367Nd12, interfaceC1367Nd1, list, 13)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 3) & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) str, interfaceC0439Ef0, (InterfaceC0751Hf0) c2975b4, i, 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x04d1, code lost:
    
        if (r9 == r2) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C7797uL c7797uL, C8683xt c8683xt, TO to, int i) {
        C4265gD0 c4265gD0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        Object obj;
        Object obj2;
        C9113zb1 c9113zb1;
        Object obj3;
        Iterator it;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        int i2 = 6;
        to.d0(1711181641);
        to.b0(-553109112);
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
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        Object obj4 = OO.a;
        if (Q == obj4) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(-553102905);
        Object Q2 = to.Q();
        if (Q2 == obj4) {
            Q2 = C4265gD0.i.l(context);
            to.l0(Q2);
        }
        C4265gD0 c4265gD02 = (C4265gD0) Q2;
        to.r(false);
        AbstractC6793qJ2.e(to, new C1799Rh1(c4265gD02, null), C0589Fq2.a);
        InterfaceC1367Nd1 d = AbstractC6571pQ2.d(c4265gD02.f, to);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c4265gD02.h, to);
        long currentTimeMillis = System.currentTimeMillis();
        to.b0(-553094387);
        Object Q3 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q3 == obj4) {
            Q3 = AbstractC6217o03.g("is mahine", c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q3;
        Object k = AbstractC2628Zg2.k(-553092505, to, false);
        if (k == obj4) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-553090777, to, false);
        if (k2 == obj4) {
            c4265gD0 = c4265gD02;
            k2 = AbstractC6217o03.g(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("weekly_summary", false)), c7562tO2);
            to.l0(k2);
        } else {
            c4265gD0 = c4265gD02;
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(-553088063, to, false);
        if (k3 == obj4) {
            k3 = AbstractC6217o03.g(AbstractC6577pS0.d(context), c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
        to.r(false);
        Object obj5 = (List) d.getValue();
        to.b0(-553085589);
        boolean g = to.g(obj5);
        InterfaceC1367Nd1 interfaceC1367Nd18 = interfaceC1367Nd16;
        long j = c8683xt.a;
        boolean f = g | to.f(j);
        Object Q4 = to.Q();
        if (f || Q4 == obj4) {
            List list = (List) d.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Iterator it3 = it2;
                InterfaceC1367Nd1 interfaceC1367Nd19 = interfaceC1367Nd17;
                InterfaceC1367Nd1 interfaceC1367Nd110 = interfaceC1367Nd15;
                if (((SC0) next).b == j) {
                    arrayList.add(next);
                }
                it2 = it3;
                interfaceC1367Nd15 = interfaceC1367Nd110;
                interfaceC1367Nd17 = interfaceC1367Nd19;
            }
            interfaceC1367Nd1 = interfaceC1367Nd17;
            interfaceC1367Nd12 = interfaceC1367Nd15;
            to.l0(arrayList);
            obj = arrayList;
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd17;
            interfaceC1367Nd12 = interfaceC1367Nd15;
            obj = Q4;
        }
        List list2 = (List) obj;
        to.r(false);
        Object obj6 = (String) interfaceC1367Nd14.getValue();
        to.b0(-553082786);
        boolean g2 = to.g(obj6);
        Object Q5 = to.Q();
        if (g2 || Q5 == obj4) {
            List list3 = RC0.a;
            Q5 = RC0.c(currentTimeMillis, (String) interfaceC1367Nd14.getValue());
            to.l0(Q5);
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) Q5;
        to.r(false);
        if (c1727Qp1 == null) {
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new JG0(c7797uL, c8683xt, i, 7);
                return;
            }
            return;
        }
        to.b0(-553080054);
        boolean g3 = to.g(c1727Qp1);
        Object Q6 = to.Q();
        Object obj7 = c1727Qp1.O;
        Object obj8 = c1727Qp1.N;
        if (g3 || Q6 == obj4) {
            List list4 = RC0.a;
            Q6 = RC0.d(((Number) obj8).longValue(), ((Number) obj7).longValue());
            to.l0(Q6);
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) Q6;
        to.r(false);
        to.b0(-553077228);
        boolean g4 = to.g(list2) | to.g(c1727Qp1);
        Object Q7 = to.Q();
        if (g4 || Q7 == obj4) {
            obj2 = obj7;
            Q7 = WC0.i(list2, ((Number) obj8).longValue(), ((Number) obj7).longValue());
            to.l0(Q7);
        } else {
            obj2 = obj7;
        }
        VC0 vc0 = (VC0) Q7;
        to.r(false);
        to.b0(-553074060);
        boolean g5 = to.g(list2) | to.g(c1727Qp1);
        Object Q8 = to.Q();
        if (g5 || Q8 == obj4) {
            Q8 = WC0.i(list2, ((Number) c1727Qp12.N).longValue(), ((Number) c1727Qp12.O).longValue());
            to.l0(Q8);
        }
        VC0 vc02 = (VC0) Q8;
        to.r(false);
        Object obj9 = (C6327oS0) interfaceC1367Nd1.getValue();
        to.b0(-553068399);
        boolean g6 = to.g(obj9) | to.g(vc0) | to.g(vc02);
        Object Q9 = to.Q();
        if (g6 || Q9 == obj4) {
            Q9 = WC0.a(vc0, vc02, AbstractC6577pS0.a(context));
            to.l0(Q9);
        }
        List list5 = (List) Q9;
        to.r(false);
        String g7 = p13.g(R.string.toolsui_num_no_data, to);
        C4265gD0 c4265gD03 = c4265gD0;
        VC0 vc03 = vc0;
        Object obj10 = obj4;
        AbstractC5106jZ2.a(p13.h(R.string.toolsui_num_callout, new Object[]{g7}, to), null, EnumC2685Zv.N, to, 384, 2);
        C9113zb1 c9113zb12 = C9113zb1.b;
        AbstractC8216w03.a(to, d.f(c9113zb12, X51.d));
        InterfaceC0216Cb1 b = FY2.b(c9113zb12, FY2.d(0, to, 0, 1));
        C7562tO2 c7562tO22 = AbstractC3385ci.a;
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to, 6);
        int i3 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, b);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(interfaceC0439Ef0);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, b2);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(-1892428441);
        for (C1727Qp1 c1727Qp13 : a) {
            String str = (String) c1727Qp13.N;
            int intValue = ((Number) c1727Qp13.O).intValue();
            boolean b3 = TX2.b((String) interfaceC1367Nd14.getValue(), str);
            to.b0(-297018282);
            boolean g8 = to.g(str);
            Object Q10 = to.Q();
            if (g8 || Q10 == obj10) {
                Q10 = new C7250s90(str, interfaceC1367Nd14, 1);
                to.l0(Q10);
            }
            to.r(false);
            AbstractC6028nG.d(b3, (InterfaceC0439Ef0) Q10, AbstractC1416Np2.o(1076537911, to, new C8993z71(intValue, 4)), null, false, null, null, null, null, null, null, null, to, 384, 0, 4088);
            obj10 = obj10;
            interfaceC1367Nd18 = interfaceC1367Nd18;
            context = context;
            interfaceC1367Nd14 = interfaceC1367Nd14;
            vc02 = vc02;
            obj2 = obj2;
            vc03 = vc03;
        }
        Context context2 = context;
        Object obj11 = obj10;
        InterfaceC1367Nd1 interfaceC1367Nd111 = interfaceC1367Nd18;
        Object obj12 = obj2;
        to.r(false);
        to.r(true);
        InterfaceC1367Nd1 interfaceC1367Nd112 = interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd113 = interfaceC1367Nd12;
        int i4 = 0;
        HR2.b(AbstractC4244g8.d(c9113zb12, X51.c, to, c9113zb12, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1621545223, to, new C7467t1(c1727Qp1, vc03, g7, c8683xt, vc02, d2, interfaceC1367Nd113, context2, interfaceC1367Nd14)), to, 12582918, 126);
        to.b0(-552945204);
        if (!list5.isEmpty()) {
            c9113zb1 = c9113zb12;
            HR2.b(AbstractC4244g8.d(c9113zb1, X51.d, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(1805040715, to, new C1903Sh1(i4, list5)), to, 12582918, 126);
        } else {
            c9113zb1 = c9113zb12;
        }
        to.r(false);
        float f2 = X51.d;
        int i5 = 7;
        HR2.b(AbstractC4244g8.d(c9113zb1, f2, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1378777232, to, new F4(i5, interfaceC1367Nd111, context2)), to, 12582918, 126);
        HR2.b(AbstractC4244g8.d(c9113zb1, f2, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1319556495, to, new F4(8, interfaceC1367Nd112, context2)), to, 12582918, 126);
        to.b0(-552864564);
        boolean g9 = to.g(list2) | to.g(c1727Qp1);
        Object Q11 = to.Q();
        if (g9) {
            obj3 = obj11;
        } else {
            obj3 = obj11;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            SC0 sc0 = (SC0) next2;
            if (sc0.f >= ((Number) obj8).longValue()) {
                it = it4;
                if (sc0.g <= ((Number) obj12).longValue()) {
                    arrayList2.add(next2);
                }
            } else {
                it = it4;
            }
            it4 = it;
        }
        Q11 = SK.k0(arrayList2, new C4528hG0(29));
        to.l0(Q11);
        List list6 = (List) Q11;
        to.r(false);
        to.b0(-552858936);
        if (!list6.isEmpty()) {
            String h2 = IB0.h(c9113zb1, X51.d, to, R.string.toolsui_num_entries, to);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
            for (SC0 sc02 : SK.l0(list6, 40)) {
                to.Z(-1892225156, Long.valueOf(sc02.a));
                C4265gD0 c4265gD04 = c4265gD03;
                HR2.b(a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(666117606, to, new C8131vg(sc02, (AS) interfaceC7329sT, c4265gD04, 17)), to, 12582918, 126);
                to.r(false);
                c4265gD03 = c4265gD04;
            }
        }
        C4265gD0 c4265gD05 = c4265gD03;
        to.r(false);
        if (((Boolean) interfaceC1367Nd113.getValue()).booleanValue()) {
            List list7 = RC0.a;
            String a2 = RC0.a(((Number) obj8).longValue(), ((Number) obj12).longValue());
            to.b0(-552814569);
            Object Q12 = to.Q();
            if (Q12 == obj3) {
                interfaceC1367Nd13 = interfaceC1367Nd113;
                Q12 = new A71(interfaceC1367Nd13, i5);
                to.l0(Q12);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd113;
            }
            to.r(false);
            a(a2, (InterfaceC0439Ef0) Q12, new C2975b4((AS) interfaceC7329sT, interfaceC1367Nd13, c4265gD05, c8683xt, c1727Qp1), to, 48);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new JG0(c7797uL, c8683xt, i, 5);
        }
    }

    public static final void c(String str, String str2, TO to, int i) {
        int i2;
        to.d0(-1779961651);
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
            InterfaceC0216Cb1 o = a.o(d.d(C9113zb1.b, 1.0f), 0.0f, X51.a, 1);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i3 & 14, 0, 65528);
            C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, (i3 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new EG0(i, 5, str, str2);
        }
    }

    public static final void d(String str, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(-1436222273);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 o = a.o(d.d(C9113zb1.b, 1.0f), 0.0f, X51.a, 1);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().q;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, i3 & 14, 0, 65528);
            to.b0(-1452043772);
            int i5 = i3 & 896;
            boolean z = i5 == 256;
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (z || Q == c0767Hj0) {
                Q = new C4475h3(15, interfaceC0543Ff0);
                to.l0(Q);
            }
            to.r(false);
            RX2.c((InterfaceC0439Ef0) Q, null, false, null, null, null, null, null, null, DN.c, to, 805306368, 510);
            C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, (i3 >> 3) & 14, 0, 65530);
            to.b0(-1452037629);
            boolean z2 = i5 == 256;
            Object Q2 = to.Q();
            if (z2 || Q2 == c0767Hj0) {
                Q2 = new C4475h3(16, interfaceC0543Ff0);
                to.l0(Q2);
            }
            to.r(false);
            RX2.c((InterfaceC0439Ef0) Q2, null, false, null, null, null, null, null, null, DN.d, to, 805306368, 510);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(str, str2, interfaceC0543Ff0, i, 9);
        }
    }

    public static final int e(XC0 xc0) {
        switch (xc0.ordinal()) {
            case 0:
                return R.string.toolsui_num_m_reach;
            case 1:
                return R.string.toolsui_num_m_impressions;
            case 2:
                return R.string.toolsui_num_m_engagement;
            case 3:
                return R.string.toolsui_num_m_sessions;
            case 4:
                return R.string.toolsui_num_m_leads;
            case 5:
                return R.string.toolsui_num_m_conversions;
            case 6:
                return R.string.toolsui_num_m_spend;
            case 7:
                return R.string.toolsui_num_m_revenue;
            default:
                throw new RuntimeException();
        }
    }
}
