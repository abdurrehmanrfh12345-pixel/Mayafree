package defpackage;

import org.json.JSONObject;

/* renamed from: cA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3249cA implements InterfaceC0532Fc1 {
    public static final C3249cA b = new C3249cA(0);
    public static final C3249cA c = new C3249cA(1);
    public static final C3249cA d = new C3249cA(2);
    public static final C3249cA e = new C3249cA(3);
    public final /* synthetic */ int a;

    public /* synthetic */ C3249cA(int i) {
        this.a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x026b, code lost:
    
        if (r2.a() != false) goto L174;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0070  */
    @Override // defpackage.InterfaceC0532Fc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(C3299cM1 c3299cM1, OL1 ol1) {
        Object rk1;
        KY1 ky1;
        Integer c2;
        int intValue;
        Integer b2;
        String e2;
        C0740Hc1 d2;
        C5307kN0 e3;
        C1727Qp1 a;
        String str;
        String obj;
        Integer c3;
        Integer num;
        C7732u42 c7732u42;
        Integer d3;
        switch (this.a) {
            case 0:
                if (ZY2.d(c3299cM1) != 0) {
                    return false;
                }
                WA e4 = ZY2.e(c3299cM1.a, c3299cM1.g);
                if (!e4.b) {
                    return false;
                }
                C6758qB c6758qB = e4.a;
                if (c6758qB.b()) {
                    return false;
                }
                try {
                    rk1 = new JSONObject(ol1.c);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                C0740Hc1 c0740Hc1 = null;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject = (JSONObject) rk1;
                if (jSONObject != null && (c2 = EZ2.c("x", jSONObject)) != null) {
                    int intValue2 = c2.intValue();
                    Integer c4 = EZ2.c("angle", jSONObject);
                    if (c4 != null) {
                        int intValue3 = c4.intValue();
                        Integer c5 = EZ2.c("power", jSONObject);
                        if (c5 != null) {
                            ky1 = new KY1(intValue2, intValue3, c5.intValue());
                            break;
                        }
                    }
                }
                ky1 = null;
                if (ky1 == null) {
                    return false;
                }
                String str2 = ol1.b;
                if (str2.length() == 0) {
                    str2 = c3299cM1.e;
                }
                Integer b3 = AbstractC3603dZ2.b(str2);
                if (b3 == null || (intValue = b3.intValue()) != c6758qB.f) {
                    return false;
                }
                AbstractC3253cB a2 = C3504dB.a(c6758qB, intValue, ky1, false);
                C2752aB c2752aB = a2 instanceof C2752aB ? (C2752aB) a2 : null;
                if (c2752aB == null) {
                    return false;
                }
                C6758qB c6758qB2 = c2752aB.a;
                if (!c6758qB2.c().equalsIgnoreCase(AbstractC1564Pa2.s0(ol1.d).toString())) {
                    return false;
                }
                String str3 = ol1.g;
                if (str3 != null && ((b2 = AbstractC3603dZ2.b(str3)) == null || b2.intValue() != c6758qB2.f)) {
                    return false;
                }
                C0740Hc1 c0740Hc12 = ol1.f;
                if (c0740Hc12 != null) {
                    int i = c6758qB2.g;
                    if (i >= 0) {
                        c0740Hc1 = new C0740Hc1(i == 1 ? "1" : "0", "pocketed");
                    }
                    if (c0740Hc1 == null || !TX2.b(c0740Hc12.a, c0740Hc1.a) || !TX2.b(c0740Hc12.b, c0740Hc1.b)) {
                        return false;
                    }
                }
                return true;
            case 1:
                NE f = DZ2.f(c3299cM1.g);
                if (!f.b) {
                    return false;
                }
                C6633pg0 c6633pg0 = f.a;
                if (AbstractC3830eU.b(c6633pg0.f()) || (e2 = HZ2.e(ol1.c)) == null) {
                    return false;
                }
                String str4 = ol1.b;
                if (str4.length() == 0) {
                    str4 = c3299cM1.e;
                }
                Integer c6 = HZ2.c(str4);
                if (c6 == null) {
                    return false;
                }
                int intValue4 = c6.intValue();
                C4007fB1 c4007fB1 = c6633pg0.b;
                if (intValue4 != c4007fB1.b || c6633pg0.c(e2) == null || !HZ2.d(c4007fB1).equalsIgnoreCase(AbstractC1564Pa2.s0(ol1.d).toString())) {
                    return false;
                }
                C0740Hc1 c0740Hc13 = ol1.f;
                return c0740Hc13 == null || ((d2 = DZ2.d(c6633pg0, str4)) != null && TX2.b(c0740Hc13.b, d2.b) && TX2.b(c0740Hc13.a, d2.a));
            case 2:
                C2805aO0 f2 = AbstractC5467l03.f(c3299cM1);
                if (!f2.b) {
                    return false;
                }
                C8060vO0 c8060vO0 = f2.a;
                if (c8060vO0.e() || (e3 = AbstractC6467p03.e(ol1.c)) == null) {
                    return false;
                }
                String str5 = ol1.b;
                if (str5.length() == 0) {
                    str5 = c3299cM1.e;
                }
                Integer f3 = AbstractC6467p03.f(str5);
                if (f3 == null || f3.intValue() != c8060vO0.c || (a = c8060vO0.a(e3)) == null) {
                    return false;
                }
                C8060vO0 c8060vO02 = (C8060vO0) a.N;
                C5807mN0 c5807mN0 = (C5807mN0) a.O;
                if (!c8060vO02.f().equalsIgnoreCase(AbstractC1564Pa2.s0(ol1.d).toString()) || (str = ol1.g) == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) {
                    return false;
                }
                Integer f4 = AbstractC6467p03.f(obj);
                int i2 = c5807mN0.f;
                if (f4 == null || f4.intValue() != i2) {
                    return false;
                }
                C0740Hc1 c0740Hc14 = ol1.f;
                if (c0740Hc14 != null) {
                    C0740Hc1 c0740Hc15 = c8060vO02.e() ? new C0740Hc1(String.valueOf(c8060vO02.e), "home") : null;
                    if (c0740Hc15 == null || !TX2.b(c0740Hc14.b, c0740Hc15.b) || !TX2.b(c0740Hc14.a, c0740Hc15.a)) {
                        return false;
                    }
                }
                return true;
            default:
                Integer b4 = Q42.b(c3299cM1);
                if (b4 == null) {
                    return false;
                }
                C6982r42 e5 = AbstractC3211c03.e(b4.intValue(), c3299cM1.g, AbstractC3211c03.b(c3299cM1));
                if (!e5.d) {
                    return false;
                }
                A42 a42 = e5.a;
                if (a42.b() || (c3 = Q42.c(ol1.c)) == null) {
                    return false;
                }
                int intValue5 = c3.intValue();
                String str6 = ol1.b;
                if (str6.length() == 0) {
                    str6 = c3299cM1.e;
                }
                Integer d4 = Q42.d(str6);
                if (d4 == null) {
                    return false;
                }
                C1427Ns1 c1427Ns1 = c3299cM1.y;
                if (c1427Ns1 != null) {
                    if (c1427Ns1.a != ol1.a) {
                        c1427Ns1 = null;
                    }
                    if (c1427Ns1 != null) {
                        num = Integer.valueOf(c1427Ns1.c);
                        if (num == null && num.intValue() != intValue5) {
                            return false;
                        }
                        AbstractC4465h03 f5 = C7363sb1.f(a42, intValue5, d4);
                        c7732u42 = !(f5 instanceof C7732u42) ? (C7732u42) f5 : null;
                        if (c7732u42 != null) {
                            return false;
                        }
                        C3857ea2 c3857ea2 = c7732u42.a;
                        A42 a422 = c3857ea2.j;
                        if (!a422.c().equalsIgnoreCase(AbstractC1564Pa2.s0(ol1.d).toString())) {
                            return false;
                        }
                        String str7 = ol1.g;
                        if (str7 != null && ((d3 = Q42.d(str7)) == null || d3.intValue() != a422.c)) {
                            return false;
                        }
                        C0740Hc1 c0740Hc16 = ol1.f;
                        if (c0740Hc16 != null) {
                            C0740Hc1 c0740Hc17 = c3857ea2.i ? new C0740Hc1(String.valueOf(c3857ea2.a), "hundred") : null;
                            if (c0740Hc17 == null || !TX2.b(c0740Hc16.b, c0740Hc17.b) || !TX2.b(c0740Hc16.a, c0740Hc17.a)) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
                num = null;
                if (num == null) {
                }
                AbstractC4465h03 f52 = C7363sb1.f(a42, intValue5, d4);
                if (!(f52 instanceof C7732u42)) {
                }
                if (c7732u42 != null) {
                }
                break;
        }
    }
}
