package defpackage;

import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class WR0 {
    public static final Map a = CP0.f(new C1727Qp1("name", Integer.valueOf(R.string.toolsui_mkt_f_name)), new C1727Qp1("type", Integer.valueOf(R.string.toolsui_mkt_f_type)), new C1727Qp1("location", Integer.valueOf(R.string.toolsui_mkt_f_location)), new C1727Qp1("audience", Integer.valueOf(R.string.toolsui_mkt_f_audience)), new C1727Qp1("services", Integer.valueOf(R.string.toolsui_mkt_f_services)), new C1727Qp1("usps", Integer.valueOf(R.string.toolsui_mkt_f_usps)), new C1727Qp1("tone", Integer.valueOf(R.string.toolsui_mkt_f_tone)), new C1727Qp1("offers", Integer.valueOf(R.string.toolsui_mkt_f_offers)), new C1727Qp1("faqs", Integer.valueOf(R.string.toolsui_mkt_f_faqs)), new C1727Qp1("pillars", Integer.valueOf(R.string.toolsui_mkt_f_pillars)), new C1727Qp1("platforms", Integer.valueOf(R.string.toolsui_mkt_f_platforms)), new C1727Qp1("language", Integer.valueOf(R.string.toolsui_mkt_f_language)), new C1727Qp1("handle", Integer.valueOf(R.string.toolsui_mkt_f_handle)), new C1727Qp1("phone", Integer.valueOf(R.string.toolsui_mkt_f_phone)), new C1727Qp1("website", Integer.valueOf(R.string.toolsui_mkt_p_website)));
    public static final SimpleDateFormat b;
    public static final SimpleDateFormat c;
    public static final SimpleDateFormat d;

    static {
        Locale locale = Locale.ENGLISH;
        b = new SimpleDateFormat("EEE d MMM", locale);
        c = new SimpleDateFormat("h:mm a", locale);
        d = new SimpleDateFormat("EEE d MMM, h:mm a", locale);
    }

    public static final void a(C7571tR c7571tR, String str, InterfaceC0439Ef0 interfaceC0439Ef0, C8036vI0 c8036vI0, C1461Ob c1461Ob, TO to, int i) {
        to.d0(788348616);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        Object obj = OO.a;
        if (Q == obj) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        long currentTimeMillis = System.currentTimeMillis();
        to.b0(1509460751);
        boolean g = to.g(c7571tR);
        Object Q2 = to.Q();
        if (g || Q2 == obj) {
            Q2 = T03.a(c7571tR);
            to.l0(Q2);
        }
        String str2 = (String) Q2;
        to.r(false);
        to.b0(1509465035);
        boolean f = to.f(c7571tR.a);
        Object Q3 = to.Q();
        if (f || Q3 == obj) {
            Q3 = AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        to.b0(1509541338);
        boolean g2 = to.g(interfaceC1367Nd1) | ((((i & 896) ^ 384) > 256 && to.g(interfaceC0439Ef0)) || (i & 384) == 256);
        Object Q4 = to.Q();
        if (g2 || Q4 == obj) {
            Q4 = new C3985f6(interfaceC0439Ef0, interfaceC1367Nd1, 8);
            to.l0(Q4);
        }
        to.r(false);
        AbstractC7578tS2.a((InterfaceC0439Ef0) Q4, AbstractC1416Np2.o(-560870016, to, new IR0(c7571tR, context, str2, interfaceC0439Ef0, currentTimeMillis, interfaceC1367Nd1, c8036vI0, (AS) interfaceC7329sT, str)), null, AbstractC1416Np2.o(-1484037442, to, new IG0(c1461Ob, interfaceC0439Ef0, interfaceC1367Nd1)), null, AbstractC1416Np2.o(1887762428, to, new JR0(c7571tR, 0)), AbstractC1416Np2.o(-721304933, to, new JR0(c7571tR, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc((Object) c7571tR, (Object) str, (Object) interfaceC0439Ef0, (AbstractC5016jD0) c8036vI0, (InterfaceC0439Ef0) c1461Ob, i, 11);
        }
    }

    public static final boolean b(InterfaceC1367Nd1 interfaceC1367Nd1) {
        return ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
    }

    public static void c(C7571tR c7571tR, C8036vI0 c8036vI0, AS as, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, String str, UR ur) {
        String h;
        if (b(interfaceC1367Nd1)) {
            return;
        }
        C1779Rc1 c1779Rc1 = UR.P;
        long currentTimeMillis = System.currentTimeMillis();
        c1779Rc1.getClass();
        S03 l = C1779Rc1.l(c7571tR, ur, currentTimeMillis, c7571tR.o);
        if (l instanceof SR) {
            if (ur == UR.S) {
                C7571tR c7571tR2 = ((SR) l).a;
                if (c7571tR2.t.isEmpty()) {
                    c8036vI0.l(c7571tR2);
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                    KX2.d(as, null, 0, new KR0(context, c8036vI0, l, str, interfaceC1367Nd1, null), 3);
                    return;
                }
            }
            c8036vI0.l(((SR) l).a);
            return;
        }
        if (l instanceof TR) {
            int C = AbstractC8195vw.C(((TR) l).a);
            if (C == 0) {
                h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_refused_same, AbstractC8320wQ2.h(context, p(ur), new Object[0]).toLowerCase(Locale.ROOT));
            } else if (C == 1) {
                h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_refused_copy, new Object[0]);
            } else if (C == 2) {
                h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_refused_approval, new Object[0]);
            } else if (C == 3) {
                h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_refused_time, new Object[0]);
            } else {
                if (C != 4) {
                    throw new RuntimeException();
                }
                h = AbstractC8320wQ2.h(context, R.string.toolsui_mkt_refused_past, new Object[0]);
            }
            Toast.makeText(context, h, 0).show();
        }
    }

    public static final void d(int i, TO to) {
        Object obj;
        C3572dS c3572dS;
        Object obj2;
        to.d0(-145422302);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-1278461249);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = C1221Lt.i.C(context);
                to.l0(Q2);
            }
            C1221Lt c1221Lt = (C1221Lt) Q2;
            Object k = AbstractC2628Zg2.k(-1278459234, to, false);
            if (k == c0767Hj0) {
                k = C3572dS.h.s(context);
                to.l0(k);
            }
            C3572dS c3572dS2 = (C3572dS) k;
            to.r(false);
            AbstractC6793qJ2.e(to, new NR0(c1221Lt, c3572dS2, null), C0589Fq2.a);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c1221Lt.f, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(c1221Lt.h, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(c3572dS2.g, to);
            Iterator it = ((List) d2.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (((C8683xt) obj).a == ((Number) d3.getValue()).longValue()) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            C8683xt c8683xt = (C8683xt) obj;
            List list = (List) d4.getValue();
            long longValue = ((Number) d3.getValue()).longValue();
            to.b0(-1278442309);
            boolean g = to.g(list) | to.f(longValue);
            Object Q3 = to.Q();
            if (g || Q3 == c0767Hj0) {
                CR cr = CR.a;
                List list2 = (List) d4.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    C3572dS c3572dS3 = c3572dS2;
                    if (((C7571tR) obj3).b == ((Number) d3.getValue()).longValue()) {
                        arrayList.add(obj3);
                    }
                    c3572dS2 = c3572dS3;
                }
                c3572dS = c3572dS2;
                Q3 = CR.c(arrayList);
                to.l0(Q3);
            } else {
                c3572dS = c3572dS2;
            }
            List list3 = (List) Q3;
            Object k2 = AbstractC2628Zg2.k(-1278438663, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
            Object k3 = AbstractC2628Zg2.k(-1278437049, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, C7562tO2.d0);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k3;
            to.r(false);
            R03.b(null, c2663Zp1.h() == 0 || c2663Zp1.h() >= 4, 0.0f, 0.0f, null, AbstractC1416Np2.o(1788697496, to, new C7217s1(c8683xt, c1221Lt, c3572dS, list3, c2663Zp1, d2, interfaceC1367Nd1)), to, 196608, 29);
            C7571tR c7571tR = (C7571tR) interfaceC1367Nd1.getValue();
            if (c7571tR != null) {
                Iterator it2 = ((List) d4.getValue()).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (((C7571tR) obj2).a == c7571tR.a) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                C7571tR c7571tR2 = (C7571tR) obj2;
                to.b0(-1278381594);
                if (c7571tR2 == null) {
                    interfaceC1367Nd1.setValue(null);
                } else {
                    String str = c8683xt != null ? c8683xt.k : null;
                    String str2 = str == null ? "" : str;
                    to.b0(271778342);
                    Object Q4 = to.Q();
                    if (Q4 == c0767Hj0) {
                        Q4 = new ON0(interfaceC1367Nd1, 13);
                        to.l0(Q4);
                    }
                    to.r(false);
                    AS as = (AS) interfaceC7329sT;
                    C3572dS c3572dS4 = c3572dS;
                    a(c7571tR2, str2, (InterfaceC0439Ef0) Q4, new C8036vI0(as, c3572dS4, context, 3), new C1461Ob(as, c3572dS4, c7571tR2, context, interfaceC1367Nd1, 14), to, 392);
                }
                to.r(false);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 26);
        }
    }

    public static final void e(InterfaceC0439Ef0 interfaceC0439Ef0, P2 p2, TO to, int i) {
        int i2;
        to.d0(-574644804);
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
            to.b0(-1669196340);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = AbstractC6217o03.g("", C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-676329980, to, new A80(p2, interfaceC1367Nd1, 1)), null, AbstractC1416Np2.o(-1958502266, to, new C5476l3(interfaceC0439Ef0, 12)), null, AbstractC6806qN.i, AbstractC1416Np2.o(413206601, to, new C7225s3(interfaceC1367Nd1, 23)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6226o3(interfaceC0439Ef0, p2, i, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x013f, code lost:
    
        if (r2 == r23) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(C8683xt c8683xt, InterfaceC0439Ef0 interfaceC0439Ef0, C8036vI0 c8036vI0, TO to, int i) {
        C0767Hj0 c0767Hj0;
        long j;
        TO to2;
        Object obj;
        TO to3 = to;
        to3.d0(1260323323);
        to3.b0(1855072251);
        long j2 = c8683xt.a;
        boolean f = to3.f(j2);
        Object Q = to.Q();
        C0767Hj0 c0767Hj02 = OO.a;
        if (f || Q == c0767Hj02) {
            c0767Hj0 = c0767Hj02;
            j = j2;
            Q = TK.m(new C1727Qp1("name", c8683xt.b), new C1727Qp1("type", c8683xt.c), new C1727Qp1("location", c8683xt.d), new C1727Qp1("audience", c8683xt.e), new C1727Qp1("services", SK.R(c8683xt.f, ", ", null, null, null, 62)), new C1727Qp1("usps", SK.R(c8683xt.g, ", ", null, null, null, 62)), new C1727Qp1("tone", c8683xt.h), new C1727Qp1("offers", SK.R(c8683xt.i, "; ", null, null, null, 62)), new C1727Qp1("faqs", SK.R(c8683xt.j, "; ", null, null, null, 62)), new C1727Qp1("pillars", SK.R(c8683xt.m, ", ", null, null, null, 62)), new C1727Qp1("platforms", SK.R(c8683xt.l, ", ", null, null, null, 62)), new C1727Qp1("language", c8683xt.n), new C1727Qp1("handle", c8683xt.k), new C1727Qp1("phone", c8683xt.o), new C1727Qp1("website", c8683xt.p));
            TO to4 = to;
            to4.l0(Q);
            to2 = to4;
        } else {
            j = j2;
            c0767Hj0 = c0767Hj02;
            to2 = to3;
        }
        List list = (List) Q;
        to2.r(false);
        to2.b0(1855093848);
        boolean f2 = to2.f(j);
        Object Q2 = to.Q();
        if (!f2) {
            obj = Q2;
        }
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC6217o03.g(((C1727Qp1) it.next()).O, C7562tO2.d0));
        }
        to2.l0(arrayList);
        obj = arrayList;
        List list2 = (List) obj;
        to2.r(false);
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-1882594125, to2, new Q6(c8683xt, list, c8036vI0, list2, 8)), null, AbstractC1416Np2.o(276489969, to2, new C5476l3(interfaceC0439Ef0, 13)), null, AbstractC6806qN.m, AbstractC1416Np2.o(-779851186, to2, new DG0(list, list2, 1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 3) & 14) | 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c8683xt, interfaceC0439Ef0, (Object) c8036vI0, i, 29);
        }
    }

    public static final void g(String str, String str2, TO to, int i) {
        int i2;
        to.d0(812467393);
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
            String upperCase = str.toUpperCase(Locale.ROOT);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(upperCase, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i3 >> 3) & 14, 0, 65530);
            AbstractC8216w03.a(to, d.f(C9113zb1.b, X51.c));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new EG0(i, 2, str, str2);
        }
    }

    public static final void h(C7797uL c7797uL, C8683xt c8683xt, List list, C1221Lt c1221Lt, C3572dS c3572dS, TO to, int i) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        InterfaceC7329sT interfaceC7329sT;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        C9113zb1 c9113zb1;
        boolean z;
        C0767Hj0 c0767Hj02;
        boolean z2;
        C0767Hj0 c0767Hj03;
        InterfaceC1367Nd1 interfaceC1367Nd14;
        InterfaceC1367Nd1 interfaceC1367Nd15;
        to.d0(1659453515);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        C0767Hj0 c0767Hj04 = OO.a;
        if (Q == c0767Hj04) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT2 = ((C3810eP) Q).N;
        to.b0(590442702);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q2 == c0767Hj04) {
            Q2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) Q2;
        Object k = AbstractC2628Zg2.k(590444989, to, false);
        if (k == c0767Hj04) {
            k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(590446926, to, false);
        if (k2 == c0767Hj04) {
            k2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(590449114, to, false);
        if (k3 == c0767Hj04) {
            k3 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(590450820, to, false);
        if (k4 == c0767Hj04) {
            k4 = AbstractC6217o03.g(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("use_for_personal_social", false)), c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k4;
        to.r(false);
        AbstractC5106jZ2.a(p13.g(R.string.toolsui_mkt_ai_callout, to), null, EnumC2685Zv.N, to, 384, 2);
        C9113zb1 c9113zb12 = C9113zb1.b;
        float f = X51.d;
        AbstractC8216w03.a(to, d.f(c9113zb12, f));
        if (c8683xt == null) {
            to.b0(1124370947);
            c0767Hj0 = c0767Hj04;
            interfaceC1367Nd1 = interfaceC1367Nd18;
            interfaceC1367Nd12 = interfaceC1367Nd16;
            interfaceC7329sT = interfaceC7329sT2;
            HR2.b(d.d(c9113zb12, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(2043395926, to, new C1689Qg(interfaceC1367Nd17, 14)), to, 12582918, 126);
            to.r(false);
            z = false;
            c9113zb1 = c9113zb12;
            interfaceC1367Nd13 = interfaceC1367Nd17;
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd18;
            interfaceC1367Nd12 = interfaceC1367Nd16;
            interfaceC7329sT = interfaceC7329sT2;
            c0767Hj0 = c0767Hj04;
            to.b0(1125094580);
            interfaceC1367Nd13 = interfaceC1367Nd17;
            c9113zb1 = c9113zb12;
            HR2.b(d.d(c9113zb12, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1859046241, to, new C8131vg((Object) c8683xt, (Object) interfaceC1367Nd12, (Object) interfaceC1367Nd17, 14)), to, 12582918, 126);
            HR2.b(AbstractC4244g8.d(c9113zb1, f, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1500031786, to, new F4(3, interfaceC1367Nd19, context)), to, 12582918, 126);
            HR2.b(AbstractC4244g8.d(c9113zb1, f, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-776741353, to, new F4(4, interfaceC1367Nd110, context)), to, 12582918, 126);
            z = false;
            to.r(false);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C9113zb1 c9113zb13 = c9113zb1;
            if (!((c8683xt == null || ((C8683xt) obj).a != c8683xt.a) ? z : true)) {
                arrayList.add(obj);
            }
            c9113zb1 = c9113zb13;
        }
        C9113zb1 c9113zb14 = c9113zb1;
        to.b0(590646526);
        if (!arrayList.isEmpty()) {
            String h = IB0.h(c9113zb14, X51.d, to, R.string.toolsui_mkt_other_businesses, to);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph.a.a();
            c0767Hj02 = c0767Hj0;
            AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
            c9113zb14 = c9113zb14;
            AbstractC8216w03.a(to, d.f(c9113zb14, X51.b));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                HR2.b(a.q(d.d(c9113zb14, 1.0f), 0.0f, 0.0f, 0.0f, X51.b, 7), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1466217793, to, new C8225w3((C8683xt) it.next(), (AS) interfaceC7329sT, c1221Lt, interfaceC1367Nd1, 14)), to, 12582918, 126);
            }
            z2 = false;
        } else {
            c0767Hj02 = c0767Hj0;
            z2 = z;
        }
        to.r(z2);
        to.b0(590693677);
        if (c8683xt != null) {
            AbstractC8216w03.a(to, d.f(c9113zb14, X51.d));
            RX2.c(new CR0(c8683xt, interfaceC1367Nd1, 2), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(2039423259, to, new I4(c8683xt, 15)), to, 805306368, 510);
        }
        InterfaceC1367Nd1 interfaceC1367Nd111 = interfaceC1367Nd13;
        if (((Boolean) AT0.c(to, false, 590703225, interfaceC1367Nd111)).booleanValue()) {
            to.b0(590704303);
            Object Q3 = to.Q();
            c0767Hj03 = c0767Hj02;
            if (Q3 == c0767Hj03) {
                Q3 = new ON0(interfaceC1367Nd111, 11);
                to.l0(Q3);
            }
            to.r(false);
            e((InterfaceC0439Ef0) Q3, new P2((AS) interfaceC7329sT, interfaceC1367Nd111, c1221Lt, context, interfaceC1367Nd12, 9), to, 6);
        } else {
            c0767Hj03 = c0767Hj02;
        }
        to.r(false);
        C8683xt c8683xt2 = (C8683xt) interfaceC1367Nd12.getValue();
        to.b0(590730607);
        if (c8683xt2 != null) {
            to.b0(-2049388404);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj03) {
                interfaceC1367Nd14 = interfaceC1367Nd12;
                Q4 = new ON0(interfaceC1367Nd14, 7);
                to.l0(Q4);
            } else {
                interfaceC1367Nd14 = interfaceC1367Nd12;
            }
            to.r(false);
            f(c8683xt2, (InterfaceC0439Ef0) Q4, new C8036vI0((AS) interfaceC7329sT, interfaceC1367Nd14, c1221Lt, 2), to, 56);
        }
        to.r(false);
        C8683xt c8683xt3 = (C8683xt) interfaceC1367Nd1.getValue();
        if (c8683xt3 != null) {
            to.b0(-2049381614);
            Object Q5 = to.Q();
            if (Q5 == c0767Hj03) {
                interfaceC1367Nd15 = interfaceC1367Nd1;
                Q5 = new ON0(interfaceC1367Nd15, 8);
                to.l0(Q5);
            } else {
                interfaceC1367Nd15 = interfaceC1367Nd1;
            }
            to.r(false);
            AbstractC7578tS2.a((InterfaceC0439Ef0) Q5, AbstractC1416Np2.o(804529502, to, new C2089Uc((AS) interfaceC7329sT, interfaceC1367Nd15, c1221Lt, c8683xt3, c3572dS, context, 7)), null, AbstractC1416Np2.o(1891489052, to, new C7225s3(interfaceC1367Nd15, 22)), null, AbstractC1416Np2.o(-1316518694, to, new K(c8683xt3, 20)), AbstractC6806qN.f, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(c7797uL, c8683xt, list, c1221Lt, c3572dS, i, 10);
        }
    }

    public static final void i(C7797uL c7797uL, C8683xt c8683xt, List list, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        long j;
        boolean z;
        String str;
        char c2;
        Object obj;
        InterfaceC0216Cb1 a2;
        to.d0(1783319707);
        to.b0(1924156224);
        if (c8683xt == null) {
            R03.a(p13.g(R.string.toolsui_mkt_add_business_first, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 0);
                return;
            }
            return;
        }
        to.r(false);
        String g = p13.g(R.string.toolsui_mkt_due_header, to);
        to.b0(1924162034);
        boolean g2 = to.g(list) | to.g(g);
        Object Q = to.Q();
        if (g2 || Q == OO.a) {
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                j = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C7571tR c7571tR = (C7571tR) next;
                if (c7571tR.o > 0) {
                    if (c7571tR.n != UR.U) {
                        arrayList.add(next);
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C7571tR c7571tR2 = (C7571tR) next2;
                if (c7571tR2.n == UR.T) {
                    str = g;
                    long j2 = c7571tR2.o;
                    if (j2 > j) {
                        c2 = j2 > currentTimeMillis ? (char) 2 : c7571tR2.s >= j2 ? (char) 5 : currentTimeMillis - j2 > 7200000 ? (char) 4 : (char) 3;
                        if (c2 != 3 || c2 == 4 || c2 == 5) {
                            arrayList2.add(next2);
                        }
                        g = str;
                        j = 0;
                    }
                } else {
                    str = g;
                }
                c2 = 1;
                if (c2 != 3) {
                }
                arrayList2.add(next2);
                g = str;
                j = 0;
            }
            String str2 = g;
            List c0 = SK.c0(arrayList, SK.t0(arrayList2));
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : c0) {
                if (((C7571tR) obj2).o >= currentTimeMillis - 86400000) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            z = true;
            if (!arrayList2.isEmpty()) {
                arrayList4.add(new C3981f5(str2, "h:overdue", true));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(new C3730e5((C7571tR) it3.next()));
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object next3 = it4.next();
                String format = b.format(new Date(((C7571tR) next3).o));
                Object obj3 = linkedHashMap.get(format);
                if (obj3 == null) {
                    obj3 = new ArrayList();
                    linkedHashMap.put(format, obj3);
                }
                ((List) obj3).add(next3);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                arrayList4.add(new C3981f5(str3, "h:".concat(str3), false));
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(new C3730e5((C7571tR) it5.next()));
                }
            }
            to.l0(arrayList4);
            obj = arrayList4;
        } else {
            z = true;
            obj = Q;
        }
        List list3 = (List) obj;
        to.r(false);
        to.b0(1924164938);
        if (list3.isEmpty()) {
            R03.a(p13.g(R.string.toolsui_mkt_cal_empty, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 1);
                return;
            }
            return;
        }
        to.r(false);
        String g3 = p13.g(R.string.toolsui_mkt_cal_note, to);
        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        C1589Ph.a.a();
        AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
        C9113zb1 c9113zb1 = C9113zb1.b;
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
        a2 = c7797uL.a(c9113zb1, true);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        TY2.a(a2, null, null, false, AbstractC3385ci.g(X51.b), null, null, false, new C3148bl0(list3, interfaceC0543Ff0, 1), to, 24576, 238);
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 2);
        }
    }

    public static final void j(C7571tR c7571tR, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        to.d0(-498046402);
        HR2.b(d.d(C9113zb1.b, 1.0f), new B80(24, interfaceC0543Ff0, c7571tR), null, 0L, null, 0.0f, null, AbstractC1416Np2.o(1749750926, to, new I4(c7571tR, 17)), to, 12582918, 124);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c7571tR, interfaceC0543Ff0, i, 27);
        }
    }

    public static final void k(C7797uL c7797uL, C8683xt c8683xt, List list, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        InterfaceC0216Cb1 a2;
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        to.d0(960342106);
        to.b0(-1672924679);
        if (c8683xt == null) {
            R03.a(p13.g(R.string.toolsui_mkt_add_business_first, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 3);
                return;
            }
            return;
        }
        Object k = AbstractC2628Zg2.k(-1672920953, to, false);
        Object obj = OO.a;
        if (k == obj) {
            k = AbstractC6217o03.g(null, C7562tO2.d0);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        to.r(false);
        Object obj2 = (UR) interfaceC1367Nd12.getValue();
        to.b0(-1672918644);
        boolean g = to.g(obj2) | to.g(list);
        Object Q = to.Q();
        if (g || Q == obj) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                C7571tR c7571tR = (C7571tR) obj3;
                if (c7571tR.c()) {
                    if (((UR) interfaceC1367Nd12.getValue()) != null) {
                        if (c7571tR.n == ((UR) interfaceC1367Nd12.getValue())) {
                        }
                    }
                    arrayList.add(obj3);
                }
            }
            Q = SK.k0(arrayList, new C4528hG0(10));
            to.l0(Q);
        }
        List list2 = (List) Q;
        to.r(false);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC0216Cb1 b2 = FY2.b(c9113zb1, FY2.d(0, to, 0, 1));
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(X51.b), C7363sb1.X, to, 6);
        int i3 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, b2);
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
        YQ2.c(to, JO.f, b3);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
            AbstractC4244g8.n(i3, to, i3, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        boolean z = ((UR) interfaceC1367Nd12.getValue()) == null;
        to.b0(-181272058);
        Object Q2 = to.Q();
        if (Q2 == obj) {
            Q2 = new ON0(interfaceC1367Nd12, 12);
            to.l0(Q2);
        }
        to.r(false);
        InterfaceC1367Nd1 interfaceC1367Nd13 = interfaceC1367Nd12;
        AbstractC6028nG.d(z, (InterfaceC0439Ef0) Q2, AbstractC6806qN.n, null, false, null, null, null, null, null, null, null, to, 432, 0, 4088);
        to.b0(-181268139);
        Iterator it = UR.W.iterator();
        while (it.hasNext()) {
            UR ur = (UR) it.next();
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                Iterator it2 = list.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    C7571tR c7571tR2 = (C7571tR) it2.next();
                    if (c7571tR2.c() && c7571tR2.n == ur) {
                        i2++;
                        if (i2 < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
            }
            boolean z2 = ((UR) interfaceC1367Nd13.getValue()) == ur;
            to.b0(1239293154);
            boolean g2 = to.g(ur);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                interfaceC1367Nd1 = interfaceC1367Nd13;
                Q3 = new B80(25, ur, interfaceC1367Nd1);
                to.l0(Q3);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd13;
            }
            to.r(false);
            interfaceC1367Nd13 = interfaceC1367Nd1;
            AbstractC6028nG.d(z2, (InterfaceC0439Ef0) Q3, AbstractC1416Np2.o(-1785610847, to, new LR0(ur, i2, 0)), null, false, null, null, null, null, null, null, null, to, 384, 0, 4088);
        }
        to.r(false);
        to.r(true);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.c));
        to.b0(-1672891736);
        if (list2.isEmpty()) {
            R03.a(p13.g(R.string.toolsui_mkt_content_empty, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 4);
                return;
            }
            return;
        }
        to.r(false);
        a2 = c7797uL.a(c9113zb1, true);
        C7562tO2 c7562tO22 = AbstractC3385ci.a;
        TY2.a(a2, null, null, false, AbstractC3385ci.g(X51.b), null, null, false, new C3148bl0(list2, interfaceC0543Ff0, 2), to, 24576, 238);
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new FR0(c7797uL, c8683xt, list, interfaceC0543Ff0, i, 5);
        }
    }

    public static final void l(String str, String str2, TO to, int i) {
        int i2;
        to.d0(-293929999);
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
                    v.d = new EG0(i, 3, str, str2);
                    return;
                }
                return;
            }
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = a.o(c9113zb1, 0.0f, 2, 1);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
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
            YQ2.c(to, JO.f, b2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, d.p(c9113zb1, 84), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i3 & 14) | 48, 0, 65528);
            C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(str2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, (i3 >> 3) & 14, 0, 65530);
            to.r(true);
        }
        C5276kF1 v2 = to.v();
        if (v2 != null) {
            v2.d = new EG0(i, 4, str, str2);
        }
    }

    public static final void m(C7797uL c7797uL, C8683xt c8683xt, TO to, int i) {
        Context context;
        Object obj;
        float f;
        boolean z;
        to.d0(225939355);
        to.b0(486138339);
        if (c8683xt == null) {
            R03.a(p13.g(R.string.toolsui_mkt_add_business_first, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new JG0(c7797uL, c8683xt, i, 2);
                return;
            }
            return;
        }
        to.r(false);
        Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        Object Q = to.Q();
        Object obj2 = OO.a;
        if (Q == obj2) {
            Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
        }
        InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
        to.b0(486144742);
        Object Q2 = to.Q();
        if (Q2 == obj2) {
            Q2 = C5671lp2.g.y(context2);
            to.l0(Q2);
        }
        C5671lp2 c5671lp2 = (C5671lp2) Q2;
        to.r(false);
        AbstractC6793qJ2.e(to, new SR0(c5671lp2, null), C0589Fq2.a);
        InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(c5671lp2.f, to);
        Object obj3 = (List) d2.getValue();
        to.b0(486151506);
        boolean g = to.g(obj3);
        long j = c8683xt.a;
        boolean f2 = g | to.f(j);
        Object Q3 = to.Q();
        if (f2 || Q3 == obj2) {
            List list = (List) d2.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : list) {
                Context context3 = context2;
                if (((C4168fp2) obj4).b == j) {
                    arrayList.add(obj4);
                }
                context2 = context3;
            }
            context = context2;
            to.l0(arrayList);
            obj = arrayList;
        } else {
            context = context2;
            obj = Q3;
        }
        List list2 = (List) obj;
        to.r(false);
        to.b0(486154678);
        boolean f3 = to.f(j);
        Object Q4 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (f3 || Q4 == obj2) {
            Q4 = AbstractC6217o03.g(c8683xt.p, c7562tO2);
            to.l0(Q4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q4;
        to.r(false);
        to.b0(486157002);
        boolean f4 = to.f(j);
        Object Q5 = to.Q();
        if (f4 || Q5 == obj2) {
            Q5 = AbstractC6217o03.g("", c7562tO2);
            to.l0(Q5);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q5;
        Object k = AbstractC2628Zg2.k(486158944, to, false);
        if (k == obj2) {
            k = AbstractC6217o03.g(Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("trends_daily", false)), c7562tO2);
            to.l0(k);
        }
        to.r(false);
        AbstractC5106jZ2.a(p13.g(R.string.toolsui_mkt_research_callout, to), null, EnumC2685Zv.N, to, 384, 2);
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f5 = X51.d;
        Context context4 = context;
        HR2.b(AbstractC4244g8.d(c9113zb1, f5, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1201165493, to, new C8131vg((Object) interfaceC1367Nd1, (Object) context, (Object) c8683xt, 15, false)), to, 12582918, 126);
        HR2.b(AbstractC4244g8.d(c9113zb1, f5, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-935096702, to, new F4(5, interfaceC1367Nd12, context4)), to, 12582918, 126);
        HR2.b(AbstractC4244g8.d(c9113zb1, f5, to, c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(-1758778173, to, new F4(context4, (InterfaceC1367Nd1) k)), to, 12582918, 126);
        String h = IB0.h(c9113zb1, f5, to, R.string.toolsui_mkt_saved_ideas, to);
        C6655pl2 B = C1779Rc1.B();
        C1589Ph.a.a();
        AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65530);
        AbstractC8216w03.a(to, d.f(c9113zb1, X51.b));
        to.b0(486277346);
        if (list2.isEmpty()) {
            R03.a(p13.h(R.string.toolsui_mkt_ideas_empty, new Object[]{p13.g(R.string.toolsui_mkt_find_ideas, to)}, to), null, null, to, 0);
            to.r(false);
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new JG0(c7797uL, c8683xt, i, 3);
                return;
            }
            return;
        }
        to.r(false);
        long currentTimeMillis = System.currentTimeMillis();
        for (C4168fp2 c4168fp2 : SK.l0(list2, 30)) {
            to.Z(-1052787398, Long.valueOf(c4168fp2.a));
            int i2 = (int) ((currentTimeMillis - c4168fp2.h) / 86400000);
            if (i2 >= 7) {
                z = true;
                f = 1.0f;
            } else {
                f = 1.0f;
                z = false;
            }
            HR2.b(a.q(d.d(c9113zb1, f), 0.0f, 0.0f, 0.0f, X51.b, 7), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(340420951, to, new VR0(c4168fp2, z, i2, context4, (AS) interfaceC7329sT, c5671lp2)), to, 12582918, 126);
            to.r(false);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new JG0(c7797uL, c8683xt, i, 4);
        }
    }

    public static final void n(UR ur, TO to, int i) {
        int i2;
        long j;
        to.d0(1439435611);
        if ((i & 14) == 0) {
            i2 = (to.g(ur) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            int ordinal = ur.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                C1589Ph.a.a();
                j = C1589Ph.c().q;
            } else if (ordinal == 2) {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            } else if (ordinal == 3) {
                C1589Ph.a.a();
                j = C1589Ph.c().m;
            } else {
                if (ordinal != 4) {
                    throw new RuntimeException();
                }
                C1589Ph.a.a();
                j = C1589Ph.c().n;
            }
            AbstractC2020Tk2.b(p13.g(p(ur), to).toUpperCase(Locale.ROOT), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.B(), to, 0, 0, 65530);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new LR0(ur, i, 1);
        }
    }

    public static final int o(EnumC7821uR enumC7821uR) {
        int ordinal = enumC7821uR.ordinal();
        if (ordinal == 0) {
            return R.string.toolsui_mkt_kind_post;
        }
        if (ordinal == 1) {
            return R.string.toolsui_mkt_kind_reel;
        }
        if (ordinal == 2) {
            return R.string.toolsui_mkt_kind_carousel;
        }
        if (ordinal == 3) {
            return R.string.toolsui_mkt_kind_story;
        }
        if (ordinal == 4) {
            return R.string.toolsui_mkt_kind_blog;
        }
        if (ordinal == 5) {
            return R.string.toolsui_mkt_kind_email;
        }
        throw new RuntimeException();
    }

    public static final int p(UR ur) {
        int ordinal = ur.ordinal();
        if (ordinal == 0) {
            return R.string.toolsui_mkt_status_draft;
        }
        if (ordinal == 1) {
            return R.string.toolsui_mkt_status_review;
        }
        if (ordinal == 2) {
            return R.string.toolsui_mkt_status_approved;
        }
        if (ordinal == 3) {
            return R.string.toolsui_mkt_status_scheduled;
        }
        if (ordinal == 4) {
            return R.string.toolsui_mkt_status_published;
        }
        throw new RuntimeException();
    }

    public static final String q(DR dr, TO to) {
        int i;
        int i2;
        String f;
        to.b0(205496521);
        int ordinal = dr.ordinal();
        if (ordinal == 6) {
            i = -823176652;
            i2 = R.string.toolsui_mkt_p_website;
        } else {
            if (ordinal != 7) {
                to.b0(-823172341);
                to.r(false);
                f = dr.O;
                to.r(false);
                return f;
            }
            i = -823174219;
            i2 = R.string.toolsui_mkt_kind_email;
        }
        f = AT0.f(to, i, i2, to, false);
        to.r(false);
        return f;
    }
}
