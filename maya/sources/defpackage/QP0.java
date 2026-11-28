package defpackage;

import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class QP0 {
    public static final C0868Ii1 a;
    public static final LinkedHashMap b;
    public static final List c;
    public static final Map d;
    public static final Map e;
    public static final List f;

    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(12L, timeUnit);
        a = AbstractC8195vw.d(c0764Hi1, 20L, timeUnit, c0764Hi1);
        b = new LinkedHashMap(64);
        c = TK.m("^NSEI", "^BSESN", "^NSEBANK", "^INDIAVIX", "INR=X", "^GSPC");
        d = CP0.f(new C1727Qp1("^NSEI", "NIFTY 50"), new C1727Qp1("^BSESN", "SENSEX"), new C1727Qp1("^NSEBANK", "BANK NIFTY"), new C1727Qp1("^INDIAVIX", "INDIA VIX"), new C1727Qp1("INR=X", "USD/INR"), new C1727Qp1("^GSPC", "S&P 500"), new C1727Qp1("^IXIC", "NASDAQ"), new C1727Qp1("GC=F", "GOLD"));
        e = CP0.f(new C1727Qp1("btc", "BTC"), new C1727Qp1("bitcoin", "BTC"), new C1727Qp1("eth", "ETH"), new C1727Qp1("ether", "ETH"), new C1727Qp1("ethereum", "ETH"), new C1727Qp1("sol", "SOL"), new C1727Qp1("solana", "SOL"), new C1727Qp1("doge", "DOGE"), new C1727Qp1("dogecoin", "DOGE"), new C1727Qp1("xrp", "XRP"), new C1727Qp1("ripple", "XRP"), new C1727Qp1("ada", "ADA"), new C1727Qp1("cardano", "ADA"), new C1727Qp1("bnb", "BNB"), new C1727Qp1("matic", "MATIC"), new C1727Qp1("polygon", "MATIC"), new C1727Qp1("usdt", "USDT"), new C1727Qp1("tether", "USDT"), new C1727Qp1("ltc", "LTC"), new C1727Qp1("litecoin", "LTC"), new C1727Qp1("trx", "TRX"), new C1727Qp1("tron", "TRX"), new C1727Qp1("shib", "SHIB"), new C1727Qp1("pepe", "PEPE"));
        f = TK.m("1d", "5d", "1mo", "3mo", "6mo", "1y", "5y");
    }

    public static final int a(QP0 qp0, C5377ke2 c5377ke2) {
        qp0.getClass();
        String upperCase = c5377ke2.c.toUpperCase(Locale.ROOT);
        String str = c5377ke2.d;
        int i = 0;
        int i2 = (TX2.b(str, "equity") || TX2.b(str, "index") || TX2.b(str, "cryptocurrency")) ? 0 : 1;
        if (!AbstractC1564Pa2.x(upperCase, "NSE", false) && !upperCase.equals("NSI")) {
            i = (AbstractC1564Pa2.x(upperCase, "BSE", false) || upperCase.equals("BOM")) ? 1 : (AbstractC1564Pa2.x(upperCase, "NASDAQ", false) || AbstractC1564Pa2.x(upperCase, "NYSE", false) || upperCase.equals("NMS") || upperCase.equals("NYQ")) ? 2 : 3;
        }
        return (i2 * 10) + i;
    }

    public final Object b(List list, CS cs) {
        return list.isEmpty() ? I30.N : AbstractC5565lP0.d(new JP0(list, FT1.a(4), this, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00cb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x035c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, String str3, CS cs) {
        KP0 kp0;
        int i;
        U42 u42;
        Object obj;
        QP0 qp0;
        String str4;
        String str5;
        JSONObject jSONObject;
        Double d2;
        LinkedHashMap linkedHashMap;
        JSONArray jSONArray;
        C5040jJ0 c5040jJ0;
        int i2;
        double d3;
        C5040jJ0 c5040jJ02;
        double max;
        double min;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        String optString;
        JSONArray optJSONArray2;
        if (cs instanceof KP0) {
            kp0 = (KP0) cs;
            int i3 = kp0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kp0.V = i3 - Integer.MIN_VALUE;
                Object obj2 = kp0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = kp0.V;
                int i4 = 0;
                if (i != 0) {
                    LX2.c(obj2);
                    String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
                    if (upperCase.length() == 0) {
                        return null;
                    }
                    String l = AbstractC3830eU.l(upperCase, "|", str2, "|", str3);
                    long j = AbstractC2396Xa2.m(str3, "m", false) ? 30000L : 900000L;
                    LinkedHashMap linkedHashMap2 = b;
                    synchronized (linkedHashMap2) {
                        u42 = (U42) linkedHashMap2.get(l);
                        if (u42 == null) {
                            u42 = null;
                        } else if (System.currentTimeMillis() - u42.k > j) {
                            linkedHashMap2.remove(l);
                            u42 = null;
                        }
                    }
                    if (u42 != null) {
                        return u42;
                    }
                    StringBuilder o = AbstractC8195vw.o("https://query1.finance.yahoo.com/v8/finance/chart/", URLEncoder.encode(upperCase, "UTF-8"), "?range=", str2, "&interval=");
                    o.append(str3);
                    String sb = o.toString();
                    kp0.Q = this;
                    kp0.R = upperCase;
                    kp0.S = l;
                    kp0.V = 1;
                    obj = null;
                    Object h = KX2.h(AbstractC7349sY.b, new LP0(sb, this, null), kp0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qp0 = this;
                    str4 = upperCase;
                    obj2 = h;
                    str5 = l;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = kp0.S;
                    str4 = kp0.R;
                    qp0 = kp0.Q;
                    LX2.c(obj2);
                    obj = null;
                }
                jSONObject = (JSONObject) obj2;
                if (jSONObject != null) {
                    return obj;
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("chart");
                JSONObject optJSONObject3 = (optJSONObject2 == null || (optJSONArray2 = optJSONObject2.optJSONArray("result")) == null) ? null : optJSONArray2.optJSONObject(0);
                if (optJSONObject3 == null) {
                    JSONObject optJSONObject4 = jSONObject.optJSONObject("chart");
                    if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("error")) != null && (optString = optJSONObject.optString("description")) != null && AbstractC2396Xa2.p(optString)) {
                    }
                    qp0.getClass();
                    return null;
                }
                JSONObject optJSONObject5 = optJSONObject3.optJSONObject("meta");
                if (optJSONObject5 == null) {
                    return null;
                }
                JSONObject optJSONObject6 = optJSONObject3.optJSONObject("indicators");
                JSONObject optJSONObject7 = (optJSONObject6 == null || (optJSONArray = optJSONObject6.optJSONArray("quote")) == null) ? null : optJSONArray.optJSONObject(0);
                JSONArray optJSONArray3 = optJSONObject3.optJSONArray("timestamp");
                JSONArray optJSONArray4 = optJSONObject7 != null ? optJSONObject7.optJSONArray("close") : null;
                JSONArray optJSONArray5 = optJSONObject7 != null ? optJSONObject7.optJSONArray("open") : null;
                JSONArray optJSONArray6 = optJSONObject7 != null ? optJSONObject7.optJSONArray("high") : null;
                JSONArray optJSONArray7 = optJSONObject7 != null ? optJSONObject7.optJSONArray("low") : null;
                JSONArray optJSONArray8 = optJSONObject7 != null ? optJSONObject7.optJSONArray("volume") : null;
                C5040jJ0 c5040jJ03 = new C5040jJ0();
                int min2 = Math.min(optJSONArray3 != null ? optJSONArray3.length() : 0, optJSONArray4 != null ? optJSONArray4.length() : 0);
                while (i4 < min2) {
                    double optDouble = optJSONArray4.optDouble(i4);
                    String str6 = str4;
                    if (Double.isNaN(optDouble)) {
                        jSONArray = optJSONArray5;
                        c5040jJ0 = c5040jJ03;
                        i2 = min2;
                    } else {
                        if (optJSONArray5 != null) {
                            Double d4 = new Double(optJSONArray5.optDouble(i4));
                            if (!(!Double.isNaN(d4.doubleValue()))) {
                                d4 = null;
                            }
                            if (d4 != null) {
                                d3 = d4.doubleValue();
                                if (optJSONArray6 == null) {
                                    c5040jJ02 = c5040jJ03;
                                    i2 = min2;
                                    jSONArray = optJSONArray5;
                                    Double d5 = new Double(optJSONArray6.optDouble(i4));
                                    if (!(!Double.isNaN(d5.doubleValue()))) {
                                        d5 = null;
                                    }
                                    if (d5 != null) {
                                        max = d5.doubleValue();
                                        double d6 = max;
                                        if (optJSONArray7 != null) {
                                            Double d7 = new Double(optJSONArray7.optDouble(i4));
                                            if (!(!Double.isNaN(d7.doubleValue()))) {
                                                d7 = null;
                                            }
                                            if (d7 != null) {
                                                min = d7.doubleValue();
                                                C2281Vy c2281Vy = new C2281Vy(optJSONArray3.optLong(i4), d3, d6, min, optDouble, optJSONArray8 == null ? optJSONArray8.optLong(i4, 0L) : 0L);
                                                c5040jJ0 = c5040jJ02;
                                                c5040jJ0.add(c2281Vy);
                                            }
                                        }
                                        min = Math.min(d3, optDouble);
                                        C2281Vy c2281Vy2 = new C2281Vy(optJSONArray3.optLong(i4), d3, d6, min, optDouble, optJSONArray8 == null ? optJSONArray8.optLong(i4, 0L) : 0L);
                                        c5040jJ0 = c5040jJ02;
                                        c5040jJ0.add(c2281Vy2);
                                    }
                                } else {
                                    jSONArray = optJSONArray5;
                                    c5040jJ02 = c5040jJ03;
                                    i2 = min2;
                                }
                                max = Math.max(d3, optDouble);
                                double d62 = max;
                                if (optJSONArray7 != null) {
                                }
                                min = Math.min(d3, optDouble);
                                C2281Vy c2281Vy22 = new C2281Vy(optJSONArray3.optLong(i4), d3, d62, min, optDouble, optJSONArray8 == null ? optJSONArray8.optLong(i4, 0L) : 0L);
                                c5040jJ0 = c5040jJ02;
                                c5040jJ0.add(c2281Vy22);
                            }
                        }
                        d3 = optDouble;
                        if (optJSONArray6 == null) {
                        }
                        max = Math.max(d3, optDouble);
                        double d622 = max;
                        if (optJSONArray7 != null) {
                        }
                        min = Math.min(d3, optDouble);
                        C2281Vy c2281Vy222 = new C2281Vy(optJSONArray3.optLong(i4), d3, d622, min, optDouble, optJSONArray8 == null ? optJSONArray8.optLong(i4, 0L) : 0L);
                        c5040jJ0 = c5040jJ02;
                        c5040jJ0.add(c2281Vy222);
                    }
                    i4++;
                    str4 = str6;
                    c5040jJ03 = c5040jJ0;
                    min2 = i2;
                    optJSONArray5 = jSONArray;
                }
                String str7 = str4;
                C5040jJ0 e2 = AbstractC4716i03.e(c5040jJ03);
                Double d8 = new Double(optJSONObject5.optDouble("regularMarketPrice"));
                if (!(!Double.isNaN(d8.doubleValue()))) {
                    d8 = null;
                }
                if (d8 == null) {
                    C2281Vy c2281Vy3 = (C2281Vy) SK.T(e2);
                    d8 = c2281Vy3 != null ? new Double(c2281Vy3.e) : null;
                    if (d8 == null) {
                        return null;
                    }
                }
                double doubleValue = d8.doubleValue();
                String optString2 = optJSONObject5.optString("symbol");
                String str8 = AbstractC2396Xa2.p(optString2) ? str7 : optString2;
                String optString3 = optJSONObject5.optString("longName");
                if (AbstractC2396Xa2.p(optString3)) {
                    optString3 = optJSONObject5.optString("shortName");
                }
                String str9 = AbstractC2396Xa2.p(optString3) ? str7 : optString3;
                String optString4 = optJSONObject5.optString("currency");
                Double d9 = new Double(optJSONObject5.optDouble("chartPreviousClose"));
                double doubleValue2 = d9.doubleValue();
                if (Double.isNaN(doubleValue2) || doubleValue2 == 0.0d) {
                    d9 = null;
                }
                if (d9 == null) {
                    d9 = new Double(optJSONObject5.optDouble("previousClose"));
                    double doubleValue3 = d9.doubleValue();
                    if (Double.isNaN(doubleValue3) || doubleValue3 == 0.0d) {
                        d2 = null;
                        Double d10 = new Double(optJSONObject5.optDouble("fiftyTwoWeekHigh"));
                        Double d11 = !(Double.isNaN(d10.doubleValue()) ^ true) ? d10 : null;
                        Double d12 = new Double(optJSONObject5.optDouble("fiftyTwoWeekLow"));
                        Double d13 = !(Double.isNaN(d12.doubleValue()) ^ true) ? d12 : null;
                        Long l2 = new Long(optJSONObject5.optLong("regularMarketVolume", -1L));
                        Long l3 = l2.longValue() <= 0 ? l2 : null;
                        Long l4 = new Long(optJSONObject5.optLong("regularMarketTime", 0L));
                        U42 u422 = new U42(str8, str9, optString4, doubleValue, d2, d11, d13, l3, l4.longValue() <= 0 ? l4 : null, e2, System.currentTimeMillis());
                        linkedHashMap = b;
                        synchronized (linkedHashMap) {
                            linkedHashMap.put(str5, u422);
                            while (true) {
                                LinkedHashMap linkedHashMap3 = b;
                                if (linkedHashMap3.size() > 200) {
                                    linkedHashMap3.remove(SK.J(linkedHashMap3.keySet()));
                                }
                            }
                        }
                        return u422;
                    }
                }
                d2 = d9;
                Double d102 = new Double(optJSONObject5.optDouble("fiftyTwoWeekHigh"));
                if (!(Double.isNaN(d102.doubleValue()) ^ true)) {
                }
                Double d122 = new Double(optJSONObject5.optDouble("fiftyTwoWeekLow"));
                if (!(Double.isNaN(d122.doubleValue()) ^ true)) {
                }
                Long l22 = new Long(optJSONObject5.optLong("regularMarketVolume", -1L));
                if (l22.longValue() <= 0) {
                }
                Long l42 = new Long(optJSONObject5.optLong("regularMarketTime", 0L));
                U42 u4222 = new U42(str8, str9, optString4, doubleValue, d2, d11, d13, l3, l42.longValue() <= 0 ? l42 : null, e2, System.currentTimeMillis());
                linkedHashMap = b;
                synchronized (linkedHashMap) {
                }
            }
        }
        kp0 = new KP0(this, cs);
        Object obj22 = kp0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = kp0.V;
        int i42 = 0;
        if (i != 0) {
        }
        jSONObject = (JSONObject) obj22;
        if (jSONObject != null) {
        }
    }

    public final Object d(String str, String str2, CS cs) {
        return c(str, str2, (str2.equals("5y") || str2.equals("max")) ? "1wk" : "1d", cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r5.equals("1y") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, String str2, CS cs) {
        int hashCode = str2.hashCode();
        String str3 = "1d";
        if (hashCode == 1619) {
            if (str2.equals("1d")) {
                str3 = "5m";
            }
            str3 = "1wk";
        } else if (hashCode != 1640) {
            if (hashCode == 1743) {
                if (str2.equals("5d")) {
                    str3 = "30m";
                }
                str3 = "1wk";
            } else if (hashCode != 50579) {
            }
        }
        return c(str, str2, str3, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable f(int i, CS cs, String str) {
        MP0 mp0;
        int i2;
        JSONObject jSONObject;
        H30 h30;
        JSONArray optJSONArray;
        C8954yy0 it;
        C6384og1 c6384og1;
        if (cs instanceof MP0) {
            mp0 = (MP0) cs;
            int i3 = mp0.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mp0.S = i3 - Integer.MIN_VALUE;
                Object obj = mp0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = mp0.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    String str2 = "https://query1.finance.yahoo.com/v1/finance/search?q=" + URLEncoder.encode(str, "UTF-8") + "&quotesCount=0&newsCount=" + BU2.l(i, 1, 20);
                    mp0.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new LP0(str2, this, null), mp0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                h30 = H30.N;
                if (jSONObject != null || (optJSONArray = jSONObject.optJSONArray("news")) == null) {
                    return h30;
                }
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    if (optJSONObject != null) {
                        String k = AbstractC8195vw.k("title", optJSONObject);
                        if (k.length() != 0) {
                            c6384og1 = new C6384og1(k, optJSONObject.optLong("providerPublishTime"), optJSONObject.optString("publisher"), optJSONObject.optString("link"));
                            if (c6384og1 == null) {
                                arrayList.add(c6384og1);
                            }
                        }
                    }
                    c6384og1 = null;
                    if (c6384og1 == null) {
                    }
                }
                return arrayList;
            }
        }
        mp0 = new MP0(this, cs);
        Object obj2 = mp0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = mp0.S;
        if (i2 != 0) {
        }
        jSONObject = (JSONObject) obj2;
        h30 = H30.N;
        if (jSONObject != null) {
            return h30;
        }
        C9204zy0 v2 = BU2.v(0, optJSONArray.length());
        ArrayList arrayList2 = new ArrayList();
        it = v2.iterator();
        while (it.P) {
        }
        return arrayList2;
    }

    public final Object g(String str, CS cs) {
        return c(str, "1d", "5m", cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(String str, CS cs) {
        NP0 np0;
        Object obj;
        int i;
        QP0 qp0;
        String str2;
        String str3;
        int length;
        C5377ke2 c5377ke2;
        if (cs instanceof NP0) {
            np0 = (NP0) cs;
            int i2 = np0.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                np0.V = i2 - Integer.MIN_VALUE;
                obj = np0.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = np0.V;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (obj2.length() == 0) {
                        return null;
                    }
                    String upperCase = obj2.toUpperCase(Locale.ROOT);
                    np0.Q = this;
                    np0.R = obj2;
                    np0.S = upperCase;
                    np0.V = 1;
                    Object g = g(upperCase, np0);
                    if (g == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qp0 = this;
                    str2 = obj2;
                    str3 = upperCase;
                    obj = g;
                } else if (i == 1) {
                    str3 = np0.S;
                    str2 = np0.R;
                    qp0 = np0.Q;
                    LX2.c(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        c5377ke2 = (C5377ke2) SK.M((List) obj);
                        if (c5377ke2 != null) {
                            return c5377ke2.a;
                        }
                        return null;
                    }
                    str3 = np0.S;
                    str2 = np0.R;
                    qp0 = np0.Q;
                    LX2.c(obj);
                    if (obj != null) {
                        return AbstractC5894mj.j(str3, ".NS");
                    }
                    np0.Q = null;
                    np0.R = null;
                    np0.S = null;
                    np0.V = 3;
                    obj = qp0.i(6, np0, str2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c5377ke2 = (C5377ke2) SK.M((List) obj);
                    if (c5377ke2 != null) {
                    }
                }
                if (obj == null) {
                    return str3;
                }
                if (!AbstractC1564Pa2.y(str3, '.') && !AbstractC1564Pa2.y(str3, '-') && !AbstractC1564Pa2.y(str3, '=') && !AbstractC2396Xa2.u(str3, "^", false) && 2 <= (length = str3.length()) && length < 13) {
                    String concat = str3.concat(".NS");
                    np0.Q = qp0;
                    np0.R = str2;
                    np0.S = str3;
                    np0.V = 2;
                    obj = qp0.g(concat, np0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (obj != null) {
                    }
                }
                np0.Q = null;
                np0.R = null;
                np0.S = null;
                np0.V = 3;
                obj = qp0.i(6, np0, str2);
                if (obj == enumC7579tT) {
                }
                c5377ke2 = (C5377ke2) SK.M((List) obj);
                if (c5377ke2 != null) {
                }
            }
        }
        np0 = new NP0(this, cs);
        obj = np0.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = np0.V;
        if (i != 0) {
        }
        if (obj == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, CS cs, String str) {
        OP0 op0;
        int i2;
        QP0 qp0;
        JSONObject jSONObject;
        H30 h30;
        JSONArray optJSONArray;
        C8954yy0 it;
        C5377ke2 c5377ke2;
        if (cs instanceof OP0) {
            op0 = (OP0) cs;
            int i3 = op0.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                op0.T = i3 - Integer.MIN_VALUE;
                Object obj = op0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = op0.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    String j = AbstractC8195vw.j("https://query1.finance.yahoo.com/v1/finance/search?q=", URLEncoder.encode(str, "UTF-8"), "&quotesCount=", BU2.l(i, 1, 15), "&newsCount=0");
                    op0.Q = this;
                    op0.T = 1;
                    obj = KX2.h(AbstractC7349sY.b, new LP0(j, this, null), op0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    qp0 = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qp0 = op0.Q;
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                h30 = H30.N;
                if (jSONObject != null || (optJSONArray = jSONObject.optJSONArray("quotes")) == null) {
                    return h30;
                }
                C9204zy0 v = BU2.v(0, optJSONArray.length());
                ArrayList arrayList = new ArrayList();
                it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(it.a());
                    if (optJSONObject != null) {
                        String k = AbstractC8195vw.k("symbol", optJSONObject);
                        if (k.length() != 0) {
                            String optString = optJSONObject.optString("shortname");
                            if (AbstractC2396Xa2.p(optString)) {
                                optString = optJSONObject.optString("longname");
                            }
                            if (AbstractC2396Xa2.p(optString)) {
                                optString = k;
                            }
                            String optString2 = optJSONObject.optString("exchDisp");
                            if (AbstractC2396Xa2.p(optString2)) {
                                optString2 = optJSONObject.optString("exchange");
                            }
                            c5377ke2 = new C5377ke2(k, optString, optString2, optJSONObject.optString("quoteType").toLowerCase(Locale.ROOT));
                            if (c5377ke2 == null) {
                                arrayList.add(c5377ke2);
                            }
                        }
                    }
                    c5377ke2 = null;
                    if (c5377ke2 == null) {
                    }
                }
                return SK.k0(arrayList, new F10(qp0, 3));
            }
        }
        op0 = new OP0(this, cs);
        Object obj2 = op0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = op0.T;
        if (i2 != 0) {
        }
        jSONObject = (JSONObject) obj2;
        h30 = H30.N;
        if (jSONObject != null) {
            return h30;
        }
        C9204zy0 v2 = BU2.v(0, optJSONArray.length());
        ArrayList arrayList2 = new ArrayList();
        it = v2.iterator();
        while (it.P) {
        }
        return SK.k0(arrayList2, new F10(qp0, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable j(int i, CS cs, String str) {
        PP0 pp0;
        int i2;
        JSONObject jSONObject;
        String str2;
        JSONArray optJSONArray;
        JSONObject optJSONObject;
        if (cs instanceof PP0) {
            pp0 = (PP0) cs;
            int i3 = pp0.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                pp0.S = i3 - Integer.MIN_VALUE;
                Object obj = pp0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = pp0.S;
                if (i2 != 0) {
                    LX2.c(obj);
                    String str3 = "https://query1.finance.yahoo.com/v1/finance/trending/" + URLEncoder.encode(str, "UTF-8") + "?count=" + BU2.l(i, 1, 20);
                    pp0.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new LP0(str3, this, null), pp0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                jSONObject = (JSONObject) obj;
                H30 h30 = H30.N;
                if (jSONObject != null) {
                    return h30;
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("finance");
                JSONArray optJSONArray2 = (optJSONObject2 == null || (optJSONArray = optJSONObject2.optJSONArray("result")) == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject.optJSONArray("quotes");
                if (optJSONArray2 == null) {
                    return h30;
                }
                C9204zy0 v = BU2.v(0, optJSONArray2.length());
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject3 = optJSONArray2.optJSONObject(it.a());
                    if (optJSONObject3 == null || (str2 = optJSONObject3.optString("symbol")) == null || !(!AbstractC2396Xa2.p(str2))) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                return arrayList;
            }
        }
        pp0 = new PP0(this, cs);
        Object obj2 = pp0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = pp0.S;
        if (i2 != 0) {
        }
        jSONObject = (JSONObject) obj2;
        H30 h302 = H30.N;
        if (jSONObject != null) {
        }
    }
}
