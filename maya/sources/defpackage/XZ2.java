package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class XZ2 {
    public static final void a(int i, TO to) {
        List q0;
        int i2;
        to.d0(1030864383);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(MayaForegroundService.q6, to);
            to.b0(84601085);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC5717m03.i(0);
                to.l0(Q);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) Q;
            to.r(false);
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            to.b0(84603024);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new C3782eI(c2663Zp1, null);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC6793qJ2.e(to, (InterfaceC0959Jf0) Q2, c0589Fq2);
            int h = c2663Zp1.h();
            to.b0(84606271);
            boolean e = to.e(h);
            Object Q3 = to.Q();
            if (e || Q3 == c0767Hj0) {
                C7539tJ c7539tJ = C7539tJ.a;
                Q3 = C7539tJ.b;
                to.l0(Q3);
            }
            String str = (String) Q3;
            to.r(false);
            int h2 = c2663Zp1.h();
            to.b0(84608002);
            boolean e2 = to.e(h2);
            Object Q4 = to.Q();
            if (e2 || Q4 == c0767Hj0) {
                C7539tJ c7539tJ2 = C7539tJ.a;
                Q4 = Boolean.valueOf(C7539tJ.d());
                to.l0(Q4);
            }
            boolean booleanValue = ((Boolean) Q4).booleanValue();
            to.r(false);
            int h3 = c2663Zp1.h();
            to.b0(84609956);
            boolean e3 = to.e(h3);
            Object Q5 = to.Q();
            if (e3 || Q5 == c0767Hj0) {
                C7539tJ c7539tJ3 = C7539tJ.a;
                Q5 = C7539tJ.d;
                to.l0(Q5);
            }
            String str2 = (String) Q5;
            to.r(false);
            int h4 = c2663Zp1.h();
            to.b0(84611774);
            boolean e4 = to.e(h4);
            Object Q6 = to.Q();
            if (e4 || Q6 == c0767Hj0) {
                C7539tJ c7539tJ4 = C7539tJ.a;
                Q6 = C7539tJ.e;
                to.l0(Q6);
            }
            String str3 = (String) Q6;
            to.r(false);
            int h5 = c2663Zp1.h();
            to.b0(84613373);
            boolean e5 = to.e(h5);
            Object Q7 = to.Q();
            if (e5 || Q7 == c0767Hj0) {
                C7539tJ c7539tJ5 = C7539tJ.a;
                Q7 = Integer.valueOf(C7539tJ.h);
                to.l0(Q7);
            }
            int intValue = ((Number) Q7).intValue();
            to.r(false);
            int h6 = c2663Zp1.h();
            to.b0(84615073);
            boolean e6 = to.e(h6);
            Object Q8 = to.Q();
            if (e6 || Q8 == c0767Hj0) {
                C7539tJ c7539tJ6 = C7539tJ.a;
                Q8 = Integer.valueOf(C7539tJ.i);
                to.l0(Q8);
            }
            int intValue2 = ((Number) Q8).intValue();
            to.r(false);
            int h7 = c2663Zp1.h();
            to.b0(84616800);
            boolean e7 = to.e(h7);
            Object Q9 = to.Q();
            if (e7 || Q9 == c0767Hj0) {
                synchronized (C7539tJ.a) {
                    Q9 = SK.q0(C7539tJ.m);
                }
                to.l0(Q9);
            }
            List list = (List) Q9;
            to.r(false);
            int h8 = c2663Zp1.h();
            to.b0(84618626);
            boolean e8 = to.e(h8);
            Object Q10 = to.Q();
            if (e8 || Q10 == c0767Hj0) {
                C7539tJ c7539tJ7 = C7539tJ.a;
                Q10 = C7539tJ.o;
                to.l0(Q10);
            }
            String str4 = (String) Q10;
            to.r(false);
            int h9 = c2663Zp1.h();
            to.b0(84620514);
            boolean e9 = to.e(h9);
            Object Q11 = to.Q();
            if (e9 || Q11 == c0767Hj0) {
                C7539tJ c7539tJ8 = C7539tJ.a;
                Q11 = Long.valueOf(C7539tJ.j);
                to.l0(Q11);
            }
            long longValue = ((Number) Q11).longValue();
            to.r(false);
            int h10 = c2663Zp1.h();
            to.b0(84622237);
            boolean e10 = to.e(h10);
            Object Q12 = to.Q();
            if (e10 || Q12 == c0767Hj0) {
                C7539tJ c7539tJ9 = C7539tJ.a;
                Q12 = C7539tJ.k;
                to.l0(Q12);
            }
            CI ci = (CI) Q12;
            to.r(false);
            int h11 = c2663Zp1.h();
            to.b0(84624069);
            boolean e11 = to.e(h11);
            Object Q13 = to.Q();
            if (e11 || Q13 == c0767Hj0) {
                C7539tJ c7539tJ10 = C7539tJ.a;
                Q13 = Integer.valueOf(C7539tJ.l);
                to.l0(Q13);
            }
            int intValue3 = ((Number) Q13).intValue();
            to.r(false);
            int h12 = c2663Zp1.h();
            to.b0(84626052);
            boolean e12 = to.e(h12);
            Object Q14 = to.Q();
            if (e12 || Q14 == c0767Hj0) {
                synchronized (C7539tJ.a) {
                    q0 = SK.q0(C7539tJ.n);
                }
                to.l0(q0);
                Q14 = q0;
            }
            List list2 = (List) Q14;
            to.r(false);
            int h13 = c2663Zp1.h();
            to.b0(84627870);
            boolean e13 = to.e(h13);
            Object Q15 = to.Q();
            if (e13 || Q15 == c0767Hj0) {
                C7539tJ c7539tJ11 = C7539tJ.a;
                Q15 = C7539tJ.f;
                to.l0(Q15);
            }
            String str5 = (String) Q15;
            to.r(false);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h14 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h14);
            to.b0(49316217);
            if (((T5) d.getValue()) != null) {
                T5 t5 = (T5) d.getValue();
                C1589Ph.a.a();
                i2 = 12;
                AbstractC6028nG.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(16), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-764859196, to, new I4(t5, 8)), to, 196614);
                AbstractC8216w03.a(to, d.f(c9113zb1, 12));
            } else {
                i2 = 12;
            }
            to.r(false);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            float f = 16;
            AbstractC6028nG.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(f), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(-127500823, to, new C4284gI(str2, str, ci, booleanValue, str5, intValue2, intValue, longValue, context, str3, list, list2, str4, intValue3, c2663Zp1)), to, 196614);
            AbstractC8216w03.a(to, d.f(c9113zb1, i2));
            to.b0(49629735);
            Object Q16 = to.Q();
            if (Q16 == c0767Hj0) {
                Q16 = IW1.g.d(context);
                to.l0(Q16);
            }
            IW1 iw1 = (IW1) Q16;
            to.r(false);
            int h15 = c2663Zp1.h();
            to.b0(49631945);
            boolean e14 = to.e(h15);
            Object Q17 = to.Q();
            if (e14 || Q17 == c0767Hj0) {
                Q17 = Boolean.valueOf(iw1.q());
                to.l0(Q17);
            }
            boolean booleanValue2 = ((Boolean) Q17).booleanValue();
            to.r(false);
            int h16 = c2663Zp1.h();
            to.b0(49634218);
            boolean e15 = to.e(h16);
            Object Q18 = to.Q();
            if (e15 || Q18 == c0767Hj0) {
                Q18 = iw1.e();
                to.l0(Q18);
            }
            to.r(false);
            c1589Ph.a();
            AbstractC6028nG.f(d.d(c9113zb1, 1.0f), AbstractC6304oM1.b(f), HY2.a(C1589Ph.c().h, to), null, null, AbstractC1416Np2.o(1185037984, to, new C5115jc(booleanValue2, (List) Q18, 1)), to, 196614);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 15);
        }
    }

    public static final long b(int i) {
        int C = AbstractC8195vw.C(i);
        if (C == 3) {
            C1589Ph.a.a();
            return C1589Ph.c().n;
        }
        if (C == 4) {
            C1589Ph.a.a();
            return C1589Ph.c().k;
        }
        if (C != 5) {
            C1589Ph.a.a();
            return C1589Ph.c().k;
        }
        C1589Ph.a.a();
        return C1589Ph.c().q;
    }

    public static C7728u32 c(String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        C5057jN1 c5057jN1 = null;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || !jSONObject.has("v")) {
            return null;
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("stats");
        B42 b42 = new B42(optJSONObject != null ? optJSONObject.optInt("played", 0) : 0, optJSONObject != null ? optJSONObject.optInt("won", 0) : 0);
        JSONObject optJSONObject2 = jSONObject.optJSONObject("current");
        if (optJSONObject2 != null) {
            int optInt = optJSONObject2.optInt("players", 0);
            JSONArray optJSONArray = optJSONObject2.optJSONArray("rolls");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList(UK.t(v, 10));
            C8954yy0 it = v.iterator();
            while (it.P) {
                arrayList.add(Integer.valueOf(optJSONArray.optInt(it.a(), 0)));
            }
            if (2 <= optInt && optInt < 5 && C7363sb1.s(optInt, arrayList).c) {
                c5057jN1 = new C5057jN1(optInt, optJSONObject2.optLong("startedAt", 0L), arrayList);
            }
        }
        return new C7728u32(c5057jN1, b42);
    }

    public static String d(C7728u32 c7728u32) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", 1);
        JSONObject jSONObject2 = new JSONObject();
        B42 b42 = c7728u32.b;
        jSONObject.put("stats", jSONObject2.put("played", b42.a).put("won", b42.b));
        C5057jN1 c5057jN1 = c7728u32.a;
        if (c5057jN1 != null) {
            jSONObject.put("current", new JSONObject().put("players", c5057jN1.a).put("rolls", new JSONArray((Collection) c5057jN1.b)).put("startedAt", c5057jN1.c));
        }
        return jSONObject.toString();
    }

    public static String e(String str, XL0 xl0) {
        if (xl0 == XL0.REFUSED_UI) {
            C6909qm2 c6909qm2 = C6909qm2.a;
            String c = C6909qm2.c("appLockToolRefusedUi", new C1727Qp1("tool", str));
            return c == null ? "App locked hai: iske liye pehle app unlock karna hoga, kuch nahi hua." : c;
        }
        Set set = ZL0.a;
        if (str.equals("find_contact") || str.equals("find_email_address")) {
            C6909qm2 c6909qm22 = C6909qm2.a;
            String c2 = C6909qm2.c("appLockContactRefused", new C1727Qp1("tool", str));
            if (c2 != null) {
                return c2;
            }
        } else {
            C6909qm2 c6909qm23 = C6909qm2.a;
            String c3 = C6909qm2.c("appLockToolRefused", new C1727Qp1("tool", str));
            if (c3 != null) {
                return c3;
            }
        }
        return "App locked hai: ye private hai, kuch nahi padha ya kiya gaya.";
    }
}
