package defpackage;

import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UQ0 implements InterfaceC6659pm2 {
    public final QP0 a = new Object();
    public final List b = TK.m("search_stock", "get_stock_quote", "get_stock_history", "get_market_snapshot", "get_crypto_price", "get_forex_rate", "get_stock_indicators", "compare_stocks", "get_market_news", "get_trending_stocks");

    public static JSONObject j(String str) {
        return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ka data nahi mila. Naam thoda alag likh ke ya `search_stock` se sahi symbol nikaal ke dobara try karo — ya internet check karo."), false);
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        return this.b;
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        return TK.m(C0573Fm2.a("search_stock"), C0573Fm2.a("get_stock_quote"), C0573Fm2.a("get_stock_history"), C0573Fm2.a("get_market_snapshot"), C0573Fm2.a("get_crypto_price"), C0573Fm2.a("get_forex_rate"), C0573Fm2.a("get_stock_indicators"), C0573Fm2.a("compare_stocks"), C0573Fm2.a("get_market_news"), C0573Fm2.a("get_trending_stocks"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        if (r6 == null) goto L17;
     */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        String str2;
        String obj;
        switch (str.hashCode()) {
            case -1943672434:
                if (str.equals("get_trending_stocks")) {
                    String optString = jSONObject.optString("region");
                    if (AbstractC2396Xa2.p(optString)) {
                        optString = "IN";
                    }
                    return o(optString, cs);
                }
                break;
            case -473373994:
                if (str.equals("get_stock_indicators")) {
                    return h(jSONObject.optString("symbol"), cs);
                }
                break;
            case 10357930:
                if (str.equals("get_stock_quote")) {
                    return k(jSONObject.optString("symbol"), cs);
                }
                break;
            case 463004095:
                if (str.equals("search_stock")) {
                    return m(jSONObject.optString("query"), cs);
                }
                break;
            case 749621431:
                if (str.equals("compare_stocks")) {
                    return d(jSONObject.optString("symbols"), cs);
                }
                break;
            case 1125421453:
                if (str.equals("get_market_news")) {
                    return i(jSONObject.optString("query"), cs);
                }
                break;
            case 1233851532:
                if (str.equals("get_forex_rate")) {
                    return f(jSONObject.optString("pair"), cs);
                }
                break;
            case 1458153108:
                if (str.equals("get_crypto_price")) {
                    return e(cs, jSONObject.optString("coin"), jSONObject.optBoolean("in_inr", false));
                }
                break;
            case 1512435582:
                if (str.equals("get_market_snapshot")) {
                    return n(cs);
                }
                break;
            case 1626595138:
                if (str.equals("get_stock_history")) {
                    String optString2 = jSONObject.optString("symbol");
                    C0868Ii1 c0868Ii1 = QP0.a;
                    String optString3 = jSONObject.optString("range");
                    if (optString3 != null && (obj = AbstractC1564Pa2.s0(optString3).toString()) != null) {
                        str2 = obj.toLowerCase(Locale.ROOT);
                        if (!QP0.f.contains(str2)) {
                            str2 = null;
                            break;
                        }
                    }
                    str2 = "3mo";
                    return g(optString2, str2, cs);
                }
                break;
        }
        return AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x00dc -> B:47:0x00df). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        JQ0 jq0;
        UQ0 uq0;
        int i;
        UQ0 uq02;
        Collection arrayList;
        Iterator it;
        List<String> list;
        Map map;
        String sb;
        Double d;
        if (cs instanceof JQ0) {
            jq0 = (JQ0) cs;
            int i2 = jq0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jq0.V = i2 - Integer.MIN_VALUE;
                uq0 = this;
                Object obj = jq0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jq0.V;
                if (i != 0) {
                    LX2.c(obj);
                    List d0 = AbstractC1564Pa2.d0(str, new char[]{',', ';'}, 0, 6);
                    ArrayList arrayList2 = new ArrayList(UK.t(d0, 10));
                    Iterator it2 = d0.iterator();
                    while (it2.hasNext()) {
                        AbstractC8195vw.w((String) it2.next(), arrayList2);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Object next = it3.next();
                        if (!AbstractC2396Xa2.p((String) next)) {
                            arrayList3.add(next);
                        }
                    }
                    List l0 = SK.l0(arrayList3, 5);
                    if (l0.size() < 2) {
                        return AbstractC8195vw.s("success", "message", "Compare karne ke liye kam se kam 2 symbol do.", false);
                    }
                    uq02 = uq0;
                    arrayList = new ArrayList();
                    it = l0.iterator();
                    if (it.hasNext()) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list = (List) jq0.Q;
                        LX2.c(obj);
                        map = (Map) obj;
                        if (!map.isEmpty()) {
                            return AbstractC8195vw.s("success", "message", "Data nahi aaya — internet check karo.", false);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (String str2 : list) {
                            U42 u42 = (U42) map.get(str2);
                            if (u42 == null) {
                                sb = null;
                            } else {
                                Double a = u42.a();
                                double d2 = u42.d;
                                Double d3 = u42.f;
                                Double d4 = (d3 == null || (d = u42.g) == null || d3.doubleValue() <= d.doubleValue()) ? null : new Double(BU2.j(((d2 - d.doubleValue()) / (d3.doubleValue() - d.doubleValue())) * 100, 0.0d, 100.0d));
                                StringBuilder i3 = AbstractC1815Rl1.i(str2, " (");
                                i3.append(u42.b);
                                i3.append("): ");
                                i3.append(AbstractC7098rX2.d(d2));
                                if (a != null) {
                                    double doubleValue = a.doubleValue();
                                    String str3 = doubleValue >= 0.0d ? "+" : "";
                                    i3.append(", day " + str3 + AbstractC7098rX2.d(doubleValue) + "%");
                                }
                                if (d4 != null) {
                                    AbstractC1815Rl1.k(", ", AbstractC7098rX2.d(d4.doubleValue()), "% of 52wk range", i3);
                                }
                                sb = i3.toString();
                            }
                            if (sb != null) {
                                arrayList4.add(sb);
                            }
                        }
                        return AbstractC8195vw.s("success", "message", SK.R(arrayList4, "\n", null, null, null, 62).concat("\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
                    }
                    it = jq0.S;
                    arrayList = jq0.R;
                    uq02 = (UQ0) jq0.Q;
                    LX2.c(obj);
                    String str4 = (String) obj;
                    if (str4 != null) {
                        arrayList.add(str4);
                    }
                    if (it.hasNext()) {
                        String str5 = (String) it.next();
                        QP0 qp0 = uq02.a;
                        jq0.Q = uq02;
                        jq0.R = arrayList;
                        jq0.S = it;
                        jq0.V = 1;
                        obj = qp0.h(str5, jq0);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        String str42 = (String) obj;
                        if (str42 != null) {
                        }
                        if (it.hasNext()) {
                            List E = SK.E((List) arrayList);
                            if (E.isEmpty()) {
                                return AbstractC8195vw.s("success", "message", "In naamon ka koi symbol nahi mila.", false);
                            }
                            QP0 qp02 = uq02.a;
                            jq0.Q = E;
                            jq0.R = null;
                            jq0.S = null;
                            jq0.V = 2;
                            Object b = qp02.b(E, jq0);
                            if (b == enumC7579tT) {
                                return enumC7579tT;
                            }
                            list = E;
                            obj = b;
                            map = (Map) obj;
                            if (!map.isEmpty()) {
                            }
                        }
                    }
                }
            }
        }
        uq0 = this;
        jq0 = new JQ0(uq0, cs);
        Object obj2 = jq0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jq0.V;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(CS cs, String str, boolean z) {
        KQ0 kq0;
        int i;
        if (cs instanceof KQ0) {
            kq0 = (KQ0) cs;
            int i2 = kq0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kq0.T = i2 - Integer.MIN_VALUE;
                Object obj = kq0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = kq0.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis coin ka rate chahiye?", false);
                    }
                    C0868Ii1 c0868Ii1 = QP0.a;
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    Map map = QP0.e;
                    Locale locale = Locale.ROOT;
                    String str2 = (String) map.get(obj2.toLowerCase(locale));
                    if (str2 == null) {
                        String upperCase = obj2.toUpperCase(locale);
                        str2 = AbstractC1564Pa2.l0(upperCase, '-', upperCase);
                    }
                    String j = AbstractC3830eU.j(str2, "-", z ? "INR" : "USD");
                    kq0.Q = str;
                    kq0.T = 1;
                    obj = this.a.g(j, kq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = kq0.Q;
                    LX2.c(obj);
                }
                U42 u42 = (U42) obj;
                return u42 != null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ka data nahi mila — coin ka naam ya ticker theek se batao (bitcoin, ETH, solana)."), false) : AbstractC8195vw.s("success", "message", AbstractC5894mj.j(u42.b(), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
            }
        }
        kq0 = new KQ0(this, cs);
        Object obj3 = kq0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = kq0.T;
        if (i != 0) {
        }
        U42 u422 = (U42) obj3;
        if (u422 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, CS cs) {
        LQ0 lq0;
        int i;
        if (cs instanceof LQ0) {
            lq0 = (LQ0) cs;
            int i2 = lq0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lq0.T = i2 - Integer.MIN_VALUE;
                Object obj = lq0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = lq0.T;
                if (i != 0) {
                    LX2.c(obj);
                    String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT), "/", "", false), "-", "", false);
                    if (s.length() < 6) {
                        return AbstractC8195vw.s("success", "message", "Pair aise do: USDINR ya EURUSD.", false);
                    }
                    if (AbstractC2396Xa2.u(s, "USD", false)) {
                        s = AbstractC1564Pa2.A(3, s);
                    }
                    String concat = s.concat("=X");
                    lq0.Q = str;
                    lq0.T = 1;
                    obj = this.a.g(concat, lq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = lq0.Q;
                    LX2.c(obj);
                }
                U42 u42 = (U42) obj;
                return u42 != null ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' ka rate nahi mila — currency codes check karo."), false) : AbstractC8195vw.s("success", "message", u42.b(), true);
            }
        }
        lq0 = new LQ0(this, cs);
        Object obj2 = lq0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = lq0.T;
        if (i != 0) {
        }
        U42 u422 = (U42) obj2;
        if (u422 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(String str, String str2, CS cs) {
        MQ0 mq0;
        int i;
        String str3;
        Object h;
        UQ0 uq0;
        String str4;
        String str5;
        UQ0 uq02;
        String str6;
        String str7;
        U42 u42;
        String str8 = str;
        if (cs instanceof MQ0) {
            mq0 = (MQ0) cs;
            int i2 = mq0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mq0.W = i2 - Integer.MIN_VALUE;
                Object obj = mq0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = mq0.W;
                int i3 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock ki history chahiye?", false);
                    }
                    mq0.Q = this;
                    mq0.R = str8;
                    str3 = str2;
                    mq0.S = str3;
                    mq0.W = 1;
                    h = this.a.h(str8, mq0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uq0 = this;
                } else if (i == 1) {
                    String str9 = mq0.S;
                    String str10 = mq0.R;
                    uq0 = mq0.Q;
                    LX2.c(obj);
                    str3 = str9;
                    str8 = str10;
                    h = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str7 = mq0.T;
                    str5 = mq0.S;
                    str6 = mq0.R;
                    uq02 = mq0.Q;
                    LX2.c(obj);
                    u42 = (U42) obj;
                    if (u42 != null) {
                        uq02.getClass();
                        return j(str6);
                    }
                    List list = u42.j;
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new Double(((C2281Vy) it.next()).e));
                    }
                    if (arrayList.isEmpty()) {
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str7, " ka price history nahi mila."), false);
                    }
                    int max = Math.max(1, list.size() / 24);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            String str11 = (TX2.b(str5, "1d") || TX2.b(str5, "5d")) ? "dd MMM HH:mm" : "dd MMM yy";
                            Locale locale = Locale.US;
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str11, locale);
                            double doubleValue = ((Number) SK.K(arrayList)).doubleValue();
                            Double valueOf = doubleValue != 0.0d ? Double.valueOf(((((Number) SK.S(arrayList)).doubleValue() - doubleValue) / doubleValue) * 100.0d) : null;
                            StringBuilder sb = new StringBuilder();
                            StringBuilder i4 = AbstractC1815Rl1.i(str7, " (");
                            i4.append(u42.b);
                            i4.append(") — ");
                            i4.append(str5);
                            sb.append(i4.toString());
                            if (valueOf != null) {
                                double doubleValue2 = valueOf.doubleValue();
                                sb.append(", overall " + (doubleValue2 >= 0.0d ? "+" : "") + ((Double.isNaN(doubleValue2) || Double.isInfinite(doubleValue2)) ? "?" : String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue2)}, 1))) + "%");
                            }
                            sb.append(":\n");
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                C2281Vy c2281Vy = (C2281Vy) it3.next();
                                sb.append(simpleDateFormat.format(new Date(c2281Vy.a * 1000)));
                                sb.append(": ");
                                double d = c2281Vy.e;
                                sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
                                sb.append('\n');
                            }
                            sb.append("(Sirf information — investment advice nahi; market me risk hota hai.)");
                            return AbstractC8195vw.s("success", "message", sb.toString(), true);
                        }
                        Object next = it2.next();
                        int i5 = i3 + 1;
                        if (i3 < 0) {
                            TK.s();
                            throw null;
                        }
                        if (i3 % max == 0 || i3 == TK.l(list)) {
                            arrayList2.add(next);
                        }
                        i3 = i5;
                    }
                }
                str4 = (String) h;
                if (str4 != null) {
                    uq0.getClass();
                    return j(str8);
                }
                QP0 qp0 = uq0.a;
                mq0.Q = uq0;
                mq0.R = str8;
                mq0.S = str3;
                mq0.T = str4;
                mq0.W = 2;
                Object e = qp0.e(str4, str3, mq0);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                str5 = str3;
                obj = e;
                uq02 = uq0;
                str6 = str8;
                str7 = str4;
                u42 = (U42) obj;
                if (u42 != null) {
                }
            }
        }
        mq0 = new MQ0(this, cs);
        Object obj2 = mq0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = mq0.W;
        int i32 = 0;
        if (i != 0) {
        }
        str4 = (String) h;
        if (str4 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        NQ0 nq0;
        int i;
        UQ0 uq0;
        String str2;
        String str3;
        String str4;
        UQ0 uq02;
        U42 u42;
        String str5;
        U42 u422;
        U42 u423;
        C7634tg2 e;
        if (cs instanceof NQ0) {
            nq0 = (NQ0) cs;
            int i2 = nq0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nq0.V = i2 - Integer.MIN_VALUE;
                Object obj = nq0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = nq0.V;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock ka chart dekhna hai?", false);
                    }
                    nq0.Q = this;
                    nq0.R = str;
                    nq0.V = 1;
                    obj = this.a.h(str, nq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uq0 = this;
                } else if (i == 1) {
                    str = (String) nq0.R;
                    uq0 = (UQ0) nq0.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        u422 = (U42) nq0.R;
                        str5 = (String) nq0.Q;
                        LX2.c(obj);
                        u423 = (U42) obj;
                        if (u423 == null) {
                            u423 = u422;
                        }
                        e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                        if (e != null) {
                            return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str5, " ke liye itne bars nahi mile ki indicators nikal sakein."), false);
                        }
                        ZoneId zoneId = RP0.a;
                        String d = RP0.d(str5, u423.i);
                        String c = e.c();
                        StringBuilder sb = new StringBuilder();
                        AbstractC3637di0.o(sb, u423.b, " (", str5, ") — technical read (");
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(sb, d, "):\n", c, "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
                    }
                    str4 = nq0.S;
                    str3 = (String) nq0.R;
                    uq02 = (UQ0) nq0.Q;
                    LX2.c(obj);
                    u42 = (U42) obj;
                    if (u42 != null) {
                        uq02.getClass();
                        return j(str3);
                    }
                    QP0 qp0 = uq02.a;
                    nq0.Q = str4;
                    nq0.R = u42;
                    nq0.S = null;
                    nq0.V = 3;
                    Object g = qp0.g(str4, nq0);
                    if (g == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = str4;
                    u422 = u42;
                    obj = g;
                    u423 = (U42) obj;
                    if (u423 == null) {
                    }
                    e = AbstractC7098rX2.e((C5040jJ0) u422.j, u423.f, u423.g);
                    if (e != null) {
                    }
                }
                str2 = (String) obj;
                if (str2 != null) {
                    uq0.getClass();
                    return j(str);
                }
                QP0 qp02 = uq0.a;
                nq0.Q = uq0;
                nq0.R = str;
                nq0.S = str2;
                nq0.V = 2;
                Object d2 = qp02.d(str2, "1y", nq0);
                if (d2 == enumC7579tT) {
                    return enumC7579tT;
                }
                UQ0 uq03 = uq0;
                str3 = str;
                str4 = str2;
                obj = d2;
                uq02 = uq03;
                u42 = (U42) obj;
                if (u42 != null) {
                }
            }
        }
        nq0 = new NQ0(this, cs);
        Object obj2 = nq0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = nq0.V;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(String str, CS cs) {
        OQ0 oq0;
        int i;
        if (cs instanceof OQ0) {
            oq0 = (OQ0) cs;
            int i2 = oq0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oq0.T = i2 - Integer.MIN_VALUE;
                Object obj = oq0.R;
                Object obj2 = EnumC7579tT.N;
                i = oq0.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis cheez ki market khabar chahiye?", false);
                    }
                    oq0.Q = str;
                    oq0.T = 1;
                    C0868Ii1 c0868Ii1 = QP0.a;
                    obj = this.a.f(8, oq0, str);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = oq0.Q;
                    LX2.c(obj);
                }
                List list = (List) obj;
                return !list.isEmpty() ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' pe koi market headline nahi mili — search_web se general khabar dekh lo."), false) : AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Headlines for '", str, "':\n", SK.R(list, "\n", null, null, YG0.m0, 30)), true);
            }
        }
        oq0 = new OQ0(this, cs);
        Object obj3 = oq0.R;
        Object obj22 = EnumC7579tT.N;
        i = oq0.T;
        if (i != 0) {
        }
        List list2 = (List) obj3;
        if (!list2.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(String str, CS cs) {
        PQ0 pq0;
        int i;
        UQ0 uq0;
        U42 u42;
        if (cs instanceof PQ0) {
            pq0 = (PQ0) cs;
            int i2 = pq0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pq0.U = i2 - Integer.MIN_VALUE;
                Object obj = pq0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = pq0.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis stock ka bhav chahiye?", false);
                    }
                    pq0.Q = this;
                    pq0.R = str;
                    pq0.U = 1;
                    obj = l(str, pq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uq0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = pq0.R;
                    uq0 = pq0.Q;
                    LX2.c(obj);
                }
                u42 = (U42) obj;
                if (u42 == null) {
                    return AbstractC8195vw.s("success", "message", AbstractC5894mj.j(u42.b(), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
                }
                uq0.getClass();
                return j(str);
            }
        }
        pq0 = new PQ0(this, cs);
        Object obj2 = pq0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = pq0.U;
        if (i != 0) {
        }
        u42 = (U42) obj2;
        if (u42 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, CS cs) {
        QQ0 qq0;
        int i;
        UQ0 uq0;
        String str2;
        if (cs instanceof QQ0) {
            qq0 = (QQ0) cs;
            int i2 = qq0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qq0.T = i2 - Integer.MIN_VALUE;
                Object obj = qq0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = qq0.T;
                if (i != 0) {
                    LX2.c(obj);
                    qq0.Q = this;
                    qq0.T = 1;
                    obj = this.a.h(str, qq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uq0 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    uq0 = qq0.Q;
                    LX2.c(obj);
                }
                str2 = (String) obj;
                if (str2 != null) {
                    return null;
                }
                QP0 qp0 = uq0.a;
                qq0.Q = null;
                qq0.T = 2;
                obj = qp0.g(str2, qq0);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        qq0 = new QQ0(this, cs);
        Object obj2 = qq0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = qq0.T;
        if (i != 0) {
        }
        str2 = (String) obj2;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, CS cs) {
        RQ0 rq0;
        int i;
        if (cs instanceof RQ0) {
            rq0 = (RQ0) cs;
            int i2 = rq0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rq0.T = i2 - Integer.MIN_VALUE;
                Object obj = rq0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = rq0.T;
                if (i != 0) {
                    LX2.c(obj);
                    if (AbstractC2396Xa2.p(str)) {
                        return AbstractC8195vw.s("success", "message", "Kis company ka symbol dhoondhna hai?", false);
                    }
                    rq0.Q = str;
                    rq0.T = 1;
                    C0868Ii1 c0868Ii1 = QP0.a;
                    obj = this.a.i(6, rq0, str);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = rq0.Q;
                    LX2.c(obj);
                }
                List list = (List) obj;
                return !list.isEmpty() ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' se matching koi stock nahi mila."), false) : AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Matches for '", str, "':\n", SK.R(list, "\n", null, null, YG0.n0, 30)), true);
            }
        }
        rq0 = new RQ0(this, cs);
        Object obj2 = rq0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = rq0.T;
        if (i != 0) {
        }
        List list2 = (List) obj2;
        if (!list2.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(CS cs) {
        SQ0 sq0;
        int i;
        Map map;
        String l;
        if (cs instanceof SQ0) {
            sq0 = (SQ0) cs;
            int i2 = sq0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sq0.S = i2 - Integer.MIN_VALUE;
                Object obj = sq0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = sq0.S;
                if (i != 0) {
                    LX2.c(obj);
                    List list = QP0.c;
                    sq0.S = 1;
                    obj = this.a.b(list, sq0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                map = (Map) obj;
                if (!map.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "Market data nahi aaya — internet check karo, ya thodi der baad poocho.", false);
                }
                List<String> list2 = QP0.c;
                ArrayList arrayList = new ArrayList();
                for (String str : list2) {
                    U42 u42 = (U42) map.get(str);
                    if (u42 == null) {
                        l = null;
                    } else {
                        String str2 = (String) QP0.d.get(str);
                        if (str2 != null) {
                            str = str2;
                        }
                        Double a = u42.a();
                        double d = u42.d;
                        String str3 = "?";
                        String format = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                        String str4 = "";
                        if (a != null) {
                            double doubleValue = a.doubleValue();
                            String str5 = doubleValue >= 0.0d ? "+" : "";
                            if (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue)) {
                                str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1));
                            }
                            String k = AbstractC3830eU.k(" (", str5, str3, "%)");
                            if (k != null) {
                                str4 = k;
                            }
                        }
                        l = AbstractC2628Zg2.l(str, ": ", format, str4);
                    }
                    if (l != null) {
                        arrayList.add(l);
                    }
                }
                ZoneId zoneId = RP0.a;
                return AbstractC8195vw.s("success", "message", AbstractC3830eU.j(RP0.c(System.currentTimeMillis(), "^NSEI") ? "Indian market OPEN hai.\n" : "Indian market abhi BAND hai — ye last close hai.\n", SK.R(arrayList, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
            }
        }
        sq0 = new SQ0(this, cs);
        Object obj2 = sq0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = sq0.S;
        if (i != 0) {
        }
        map = (Map) obj2;
        if (!map.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(String str, CS cs) {
        TQ0 tq0;
        int i;
        UQ0 uq0;
        List list;
        String str2;
        List list2;
        String str3 = str;
        if (cs instanceof TQ0) {
            tq0 = (TQ0) cs;
            int i2 = tq0.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tq0.U = i2 - Integer.MIN_VALUE;
                Object obj = tq0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = tq0.U;
                if (i != 0) {
                    LX2.c(obj);
                    String upperCase = AbstractC1564Pa2.p0(2, str3).toUpperCase(Locale.ROOT);
                    tq0.Q = this;
                    tq0.R = str3;
                    tq0.U = 1;
                    C0868Ii1 c0868Ii1 = QP0.a;
                    obj = this.a.j(10, tq0, upperCase);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    uq0 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list2 = (List) tq0.R;
                        str2 = (String) tq0.Q;
                        LX2.c(obj);
                        Map map = (Map) obj;
                        List<String> l0 = SK.l0(list2, 8);
                        ArrayList arrayList = new ArrayList(UK.t(l0, 10));
                        for (String str4 : l0) {
                            U42 u42 = (U42) map.get(str4);
                            if (u42 != null) {
                                double d = u42.d;
                                String str5 = "?";
                                String format = (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
                                Double a = u42.a();
                                String str6 = "";
                                if (a != null) {
                                    double doubleValue = a.doubleValue();
                                    String str7 = doubleValue >= 0.0d ? "+" : "";
                                    if (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue)) {
                                        str5 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1));
                                    }
                                    String k = AbstractC3830eU.k(" ", str7, str5, "%");
                                    if (k != null) {
                                        str6 = k;
                                    }
                                }
                                str4 = AbstractC5894mj.n(AbstractC1815Rl1.i(str4, " ("), u42.b, "): ", format, str6);
                            }
                            arrayList.add(str4);
                        }
                        return AbstractC8195vw.s("success", "message", AT0.i("Aaj ", str2, " me sabse zyada dekhe ja rahe tickers (popularity, performance nahi):\n", SK.R(arrayList, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
                    }
                    str3 = (String) tq0.R;
                    uq0 = (UQ0) tq0.Q;
                    LX2.c(obj);
                }
                list = (List) obj;
                if (!list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "Trending list nahi aayi — thodi der baad try karo.", false);
                }
                QP0 qp0 = uq0.a;
                List l02 = SK.l0(list, 8);
                tq0.Q = str3;
                tq0.R = list;
                tq0.U = 2;
                Object b = qp0.b(l02, tq0);
                if (b == enumC7579tT) {
                    return enumC7579tT;
                }
                str2 = str3;
                list2 = list;
                obj = b;
                Map map2 = (Map) obj;
                List<String> l03 = SK.l0(list2, 8);
                ArrayList arrayList2 = new ArrayList(UK.t(l03, 10));
                while (r1.hasNext()) {
                }
                return AbstractC8195vw.s("success", "message", AT0.i("Aaj ", str2, " me sabse zyada dekhe ja rahe tickers (popularity, performance nahi):\n", SK.R(arrayList2, "\n", null, null, null, 62), "\n(Sirf information — investment advice nahi; market me risk hota hai.)"), true);
            }
        }
        tq0 = new TQ0(this, cs);
        Object obj2 = tq0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = tq0.U;
        if (i != 0) {
        }
        list = (List) obj2;
        if (!list.isEmpty()) {
        }
    }
}
