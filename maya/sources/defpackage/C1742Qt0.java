package defpackage;

import android.content.Context;
import android.util.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Qt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1742Qt0 {
    public static final C5744m71 d;
    public static final ConcurrentHashMap e;
    public static final C0868Ii1 f;
    public final List a;
    public final String b;
    public final Context c;

    static {
        Pattern pattern = C5744m71.d;
        d = AbstractC7583tU.c("application/json; charset=utf-8");
        e = new ConcurrentHashMap();
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(20L, timeUnit);
        c0764Hi1.d(180L, timeUnit);
        c0764Hi1.a(210L, timeUnit);
        f = new C0868Ii1(c0764Hi1);
    }

    public C1742Qt0(Context context, ArrayList arrayList, String str) {
        this.a = arrayList;
        this.b = str;
        this.c = context.getApplicationContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:197:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x06b2  */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String, long] */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.lang.String, long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C1742Qt0 c1742Qt0, C5188ju0 c5188ju0, String str, C6216o02 c6216o02, int i, CS cs) {
        String str2;
        Integer num;
        C5744m71 c5744m71;
        JSONObject jSONObject;
        String str3;
        String str4;
        String str5;
        String str6;
        Object next;
        String str7;
        String str8;
        C5744m71 c5744m712;
        C1727Qp1 e2;
        AbstractC1015Jt0 c0807Ht0;
        Object rk1;
        StringBuilder sb;
        double d2;
        C5744m71 c5744m713;
        double d3;
        C1727Qp1 c1727Qp1;
        C0807Ht0 c0807Ht02;
        Object rk12;
        JSONObject optJSONObject;
        Object rk13;
        JSONObject optJSONObject2;
        c1742Qt0.getClass();
        String str9 = c5188ju0.c;
        if (TX2.b(str9, "pollinations")) {
            return c1742Qt0.n(c5188ju0, str, c6216o02, i, cs);
        }
        boolean b = TX2.b(str9, "gemini");
        String str10 = "; charset=utf-8";
        C5744m71 c5744m714 = d;
        String str11 = "application/json";
        if (b && TX2.b(str9, "gemini")) {
            str2 = "";
            if (AbstractC2396Xa2.u(c5188ju0.a(), "imagen", false)) {
                C1727Qp1 h = c1742Qt0.h(c5188ju0);
                String str12 = (String) h.N;
                AbstractC1015Jt0 abstractC1015Jt0 = (AbstractC1015Jt0) h.O;
                if (str12 == null) {
                    return abstractC1015Jt0;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("instances", new JSONArray().put(new JSONObject().put("prompt", str)));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sampleCount", 1);
                C6216o02 c6216o022 = C1642Pu0.a;
                jSONObject3.put("aspectRatio", C1642Pu0.b(c6216o02));
                jSONObject2.put("parameters", jSONObject3);
                OJ1 oj1 = new OJ1();
                oj1.f(f(c5188ju0) + "/v1beta/models/" + c5188ju0.a() + ":predict");
                oj1.c.p("x-goog-api-key", str12);
                oj1.c.p("Content-Type", "application/json");
                String jSONObject4 = jSONObject2.toString();
                Charset charset = GC.a;
                if (c5744m714 != null) {
                    Charset a = c5744m714.a(null);
                    if (a == null) {
                        Pattern pattern = C5744m71.d;
                        c5744m714 = AbstractC8195vw.c(c5744m714, "; charset=utf-8");
                    } else {
                        charset = a;
                    }
                }
                byte[] bytes = jSONObject4.getBytes(charset);
                int length = bytes.length;
                AbstractC1013Js2.c(bytes.length, 0, length);
                oj1.d("POST", new RJ1(c5744m714, length, bytes, 0));
                C1727Qp1 e3 = e(oj1.a());
                if (e3 == null) {
                    return new C0807Ht0("network", false);
                }
                int intValue = ((Number) e3.N).intValue();
                String str13 = (String) e3.O;
                if (200 > intValue || intValue >= 300) {
                    c0807Ht02 = new C0807Ht0(AbstractC3086bV2.a(intValue, str13), intValue == 429);
                    return c0807Ht02;
                }
                try {
                    rk13 = new JSONObject(str13);
                } catch (Throwable th) {
                    rk13 = new RK1(th);
                }
                if (rk13 instanceof RK1) {
                    rk13 = null;
                }
                JSONObject jSONObject5 = (JSONObject) rk13;
                if (jSONObject5 == null) {
                    return new C0807Ht0("bad JSON", false);
                }
                JSONArray optJSONArray = jSONObject5.optJSONArray("predictions");
                String optString = (optJSONArray == null || (optJSONObject2 = optJSONArray.optJSONObject(0)) == null) ? null : optJSONObject2.optString("bytesBase64Encoded");
                String str14 = optString == null ? str2 : optString;
                if (!AbstractC2396Xa2.p(str14)) {
                    return c(str14);
                }
                String e4 = ZU2.e(jSONObject5);
                if (e4 == null) {
                    e4 = "no prediction";
                }
                return new C0807Ht0(e4, false);
            }
        } else {
            str2 = "";
        }
        if (TX2.b(str9, "gemini")) {
            C6216o02 c6216o023 = C1642Pu0.a;
            c0807Ht0 = c1742Qt0.g(c5188ju0, str, C1642Pu0.b(c6216o02), null);
            if (!(c0807Ht0 instanceof C0911It0) && AbstractC2396Xa2.u(((C0807Ht0) c0807Ht0).a, "HTTP 400", false)) {
                c0807Ht0 = c1742Qt0.g(c5188ju0, str, null, null);
            }
        } else {
            boolean b2 = TX2.b(str9, "nvidia");
            String str15 = c5188ju0.d;
            String str16 = c5188ju0.e;
            if (b2) {
                if (AbstractC2396Xa2.p(str16)) {
                    return new C0807Ht0("NVIDIA key nahi hai", false);
                }
                String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str15).toString(), '/');
                if (AbstractC2396Xa2.p(v0)) {
                    v0 = "https://ai.api.nvidia.com/v1/genai";
                }
                C6216o02 c6216o024 = C1642Pu0.a;
                C1727Qp1 a2 = C1642Pu0.a(c6216o02);
                int intValue2 = ((Number) a2.N).intValue();
                int intValue3 = ((Number) a2.O).intValue();
                JSONObject k = AT0.k("prompt", str);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("text", str);
                jSONObject6.put("weight", 1);
                k.put("text_prompts", jSONArray.put(jSONObject6));
                k.put("width", intValue2);
                k.put("height", intValue3);
                k.put("seed", i);
                k.put("steps", 40);
                k.put("cfg_scale", 3.5d);
                k.put("mode", "base");
                OJ1 oj12 = new OJ1();
                oj12.f(v0 + "/" + c5188ju0.a());
                oj12.c.p("Authorization", "Bearer ".concat(str16));
                oj12.c.p("Accept", "application/json");
                oj12.c.p("Content-Type", "application/json");
                String jSONObject7 = k.toString();
                Charset charset2 = GC.a;
                if (c5744m714 != null) {
                    Charset a3 = c5744m714.a(null);
                    if (a3 == null) {
                        Pattern pattern2 = C5744m71.d;
                        c5744m714 = AbstractC8195vw.c(c5744m714, "; charset=utf-8");
                    } else {
                        charset2 = a3;
                    }
                }
                byte[] bytes2 = jSONObject7.getBytes(charset2);
                int length2 = bytes2.length;
                ?? r7 = 0;
                AbstractC1013Js2.c(bytes2.length, r7, length2);
                oj12.d("POST", new RJ1(c5744m714, length2, bytes2, 0));
                C1727Qp1 e5 = e(oj12.a());
                if (e5 == null) {
                    return new C0807Ht0(1, false);
                }
                int intValue4 = ((Number) e5.N).intValue();
                String str17 = (String) e5.O;
                if (200 > intValue4 || intValue4 >= 300) {
                    c0807Ht02 = new C0807Ht0(AbstractC3086bV2.a(intValue4, str17), intValue4 == 429);
                    return c0807Ht02;
                }
                try {
                    rk12 = new JSONObject(str17);
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj = rk12;
                if (obj instanceof RK1) {
                    obj = null;
                }
                JSONObject jSONObject8 = (JSONObject) obj;
                if (jSONObject8 == 0) {
                    return new C0807Ht0(4615063718147915776, false);
                }
                JSONArray optJSONArray2 = jSONObject8.optJSONArray("artifacts");
                String optString2 = (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null) ? null : optJSONObject.optString("base64");
                String str18 = optString2 == null ? str2 : optString2;
                if (AbstractC2396Xa2.p(str18)) {
                    str18 = jSONObject8.optString("image");
                }
                if (AbstractC2396Xa2.p(str18)) {
                    str18 = jSONObject8.optString(r7);
                }
                if (!AbstractC2396Xa2.p(str18)) {
                    return c(str18);
                }
                String e6 = ZU2.e(jSONObject8);
                if (e6 == null) {
                    e6 = "no artifact in response";
                }
                return new C0807Ht0(e6, false);
            }
            String v02 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str15).toString(), '/');
            if (AbstractC2396Xa2.p(v02)) {
                return new C0807Ht0("base URL khaali hai", false);
            }
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("model", c5188ju0.a());
            jSONObject9.put("prompt", str);
            jSONObject9.put("n", 1);
            C6216o02 c6216o025 = C1642Pu0.a;
            String lowerCase = c5188ju0.a().toLowerCase(Locale.ROOT);
            if (AbstractC1564Pa2.x(lowerCase, "gpt-image-2", false)) {
                num = 0;
                double d4 = c6216o02.c;
                str5 = "POST";
                double d5 = c6216o02.d;
                double max = Math.max(d4, d5);
                jSONObject = jSONObject9;
                str3 = "Authorization";
                str4 = str16;
                double d6 = 2048;
                if (max > d6) {
                    double d7 = d6 / max;
                    d4 *= d7;
                    d5 *= d7;
                }
                boolean z = d4 <= d5;
                double min = Math.min(d4, d5);
                double max2 = Math.max(d4, d5) / min;
                C1727Qp1 c1727Qp12 = new C1727Qp1(0, 0);
                int i2 = -2;
                double d8 = Double.MAX_VALUE;
                while (i2 < 3) {
                    boolean z2 = z;
                    double d9 = 16;
                    String str19 = str10;
                    int round = (i2 * 16) + (((int) Math.round(min / d9)) * 16);
                    if (round < 512 || round > 2048) {
                        d2 = max2;
                        c5744m713 = c5744m714;
                    } else {
                        double d10 = round;
                        double d11 = (d10 * max2) / d9;
                        c5744m713 = c5744m714;
                        Iterator it = TK.m(Integer.valueOf(((int) d11) * 16), Integer.valueOf(((int) Math.ceil(d11)) * 16)).iterator();
                        while (it.hasNext()) {
                            int intValue5 = ((Number) it.next()).intValue();
                            if (intValue5 < 512 || intValue5 > 2048) {
                                d3 = max2;
                                c1727Qp1 = c1727Qp12;
                            } else {
                                c1727Qp1 = c1727Qp12;
                                double c = C1642Pu0.c(intValue5 / d10, max2);
                                if (c < d8) {
                                    d8 = c;
                                    max2 = max2;
                                    c1727Qp12 = new C1727Qp1(Integer.valueOf(round), Integer.valueOf(intValue5));
                                } else {
                                    d3 = max2;
                                }
                            }
                            c1727Qp12 = c1727Qp1;
                            max2 = d3;
                        }
                        d2 = max2;
                    }
                    i2++;
                    z = z2;
                    c5744m714 = c5744m713;
                    str10 = str19;
                    max2 = d2;
                }
                c5744m71 = c5744m714;
                boolean z3 = z;
                str6 = str10;
                if (d8 == Double.MAX_VALUE) {
                    int l = BU2.l(((int) Math.round(min / 16)) * 16, 512, 2048);
                    str8 = l + "x" + l;
                } else {
                    int intValue6 = ((Number) c1727Qp12.N).intValue();
                    int intValue7 = ((Number) c1727Qp12.O).intValue();
                    if (z3) {
                        sb = new StringBuilder();
                        sb.append(intValue6);
                        sb.append("x");
                        sb.append(intValue7);
                    } else {
                        sb = new StringBuilder();
                        sb.append(intValue7);
                        sb.append("x");
                        sb.append(intValue6);
                    }
                    str8 = sb.toString();
                }
                str7 = "application/json";
            } else {
                num = 0;
                c5744m71 = c5744m714;
                jSONObject = jSONObject9;
                str3 = "Authorization";
                str4 = str16;
                str5 = "POST";
                str6 = "; charset=utf-8";
                Iterator it2 = ((AbstractC1564Pa2.x(lowerCase, "dall-e-2", false) || AbstractC1564Pa2.x(lowerCase, "dalle-2", false)) ? Collections.singletonList(new C1727Qp1(1024, 1024)) : (AbstractC1564Pa2.x(lowerCase, "dall-e-3", false) || AbstractC1564Pa2.x(lowerCase, "dalle-3", false)) ? TK.m(new C1727Qp1(1024, 1024), new C1727Qp1(1792, 1024), new C1727Qp1(1024, 1792)) : TK.m(new C1727Qp1(1024, 1024), new C1727Qp1(1024, 1536), new C1727Qp1(1536, 1024))).iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        C1727Qp1 c1727Qp13 = (C1727Qp1) next;
                        double c2 = C1642Pu0.c(((Number) c1727Qp13.N).intValue() / ((Number) c1727Qp13.O).intValue(), c6216o02.b());
                        while (true) {
                            Object next2 = it2.next();
                            C1727Qp1 c1727Qp14 = (C1727Qp1) next2;
                            str7 = str11;
                            double c3 = C1642Pu0.c(((Number) c1727Qp14.N).intValue() / ((Number) c1727Qp14.O).intValue(), c6216o02.b());
                            if (Double.compare(c2, c3) > 0) {
                                next = next2;
                                c2 = c3;
                            }
                            if (!it2.hasNext()) {
                                break;
                            }
                            str11 = 1;
                            jSONObject = jSONObject;
                        }
                    } else {
                        str7 = "application/json";
                    }
                } else {
                    str7 = "application/json";
                    next = null;
                }
                C1727Qp1 c1727Qp15 = (C1727Qp1) next;
                str8 = c1727Qp15.N + "x" + c1727Qp15.O;
            }
            jSONObject9.put("size", str8);
            OJ1 oj13 = new OJ1();
            oj13.f(v02.concat("/images/generations"));
            oj13.c.p(str3, "Bearer " + str4);
            oj13.c.p("Content-Type", str7);
            String jSONObject10 = jSONObject9.toString();
            Charset charset3 = GC.a;
            C5744m71 c5744m715 = c5744m71;
            if (c5744m71 != null) {
                Charset a4 = c5744m715.a(null);
                if (a4 == null) {
                    Pattern pattern3 = C5744m71.d;
                    c5744m712 = AbstractC8195vw.c(c5744m715, str6);
                    byte[] bytes3 = jSONObject10.getBytes(charset3);
                    int length3 = bytes3.length;
                    ?? r72 = 0;
                    AbstractC1013Js2.c(bytes3.length, r72, length3);
                    oj13.d(str5, new RJ1(c5744m712, length3, bytes3, 0));
                    e2 = e(oj13.a());
                    if (e2 != null) {
                        return new C0807Ht0(num, false);
                    }
                    int intValue8 = ((Number) e2.N).intValue();
                    String str20 = (String) e2.O;
                    if (200 <= intValue8 && intValue8 < 300) {
                        try {
                            rk1 = new JSONObject(str20);
                        } catch (Throwable th3) {
                            rk1 = new RK1(th3);
                        }
                        Object obj2 = rk1;
                        if (obj2 instanceof RK1) {
                            obj2 = null;
                        }
                        JSONObject jSONObject11 = (JSONObject) obj2;
                        if (jSONObject11 == null) {
                            return new C0807Ht0(jSONObject, false);
                        }
                        JSONArray optJSONArray3 = jSONObject11.optJSONArray("data");
                        JSONObject optJSONObject3 = optJSONArray3 != null ? optJSONArray3.optJSONObject(0) : 0;
                        if (optJSONObject3 == 0) {
                            String e7 = ZU2.e(jSONObject11);
                            if (e7 == null) {
                                e7 = "no data";
                            }
                            return new C0807Ht0(e7, false);
                        }
                        String optString3 = optJSONObject3.optString(r72);
                        if (!(!AbstractC2396Xa2.p(optString3))) {
                            optString3 = null;
                        }
                        if (optString3 != null) {
                            return c(optString3);
                        }
                        String optString4 = optJSONObject3.optString("url");
                        String str21 = AbstractC2396Xa2.p(optString4) ^ true ? optString4 : null;
                        return str21 != null ? d(str21) : new C0807Ht0("response me na b64 tha na url", false);
                    }
                    c0807Ht0 = new C0807Ht0(AbstractC3086bV2.a(intValue8, str20), intValue8 == 429);
                } else {
                    charset3 = a4;
                }
            }
            c5744m712 = c5744m715;
            byte[] bytes32 = jSONObject10.getBytes(charset3);
            int length32 = bytes32.length;
            ?? r722 = 0;
            AbstractC1013Js2.c(bytes32.length, r722, length32);
            oj13.d(str5, new RJ1(c5744m712, length32, bytes32, 0));
            e2 = e(oj13.a());
            if (e2 != null) {
            }
        }
        return c0807Ht0;
    }

    public static long b(String str) {
        ConcurrentHashMap concurrentHashMap = e;
        Long l = (Long) concurrentHashMap.get(str);
        if (l == null) {
            return 0L;
        }
        long longValue = l.longValue() - System.currentTimeMillis();
        if (longValue > 0) {
            return longValue;
        }
        concurrentHashMap.remove(str);
        return 0L;
    }

    public static AbstractC1015Jt0 c(String str) {
        AbstractC1015Jt0 c0807Ht0;
        try {
            byte[] decode = Base64.decode(str, 0);
            if (decode.length > 2048) {
                c0807Ht0 = new C0911It0(decode);
            } else {
                c0807Ht0 = new C0807Ht0("empty image (" + decode.length + " bytes)", false);
            }
            return c0807Ht0;
        } catch (Exception unused) {
            return new C0807Ht0("base64 decode failed", false);
        }
    }

    public static AbstractC1015Jt0 d(String str) {
        AbstractC1015Jt0 c0807Ht0;
        try {
            C0868Ii1 c0868Ii1 = f;
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            JK1 f2 = c0868Ii1.b(oj1.a()).f();
            try {
                YE1 ye1 = f2.T;
                byte[] d2 = ye1 != null ? ye1.d() : null;
                if (!f2.c() || d2 == null || d2.length <= 2048) {
                    c0807Ht0 = new C0807Ht0("image URL fetch failed (HTTP " + f2.Q + ")", false);
                } else {
                    c0807Ht0 = new C0911It0(d2);
                }
                PZ2.s(f2, null);
                return c0807Ht0;
            } finally {
            }
        } catch (Exception e2) {
            return new C0807Ht0(AbstractC5894mj.s("image URL fetch failed: ", e2.getMessage()), false);
        }
    }

    public static C1727Qp1 e(PJ1 pj1) {
        try {
            JK1 f2 = f.b(pj1).f();
            try {
                Integer valueOf = Integer.valueOf(f2.Q);
                YE1 ye1 = f2.T;
                String y = ye1 != null ? ye1.y() : null;
                if (y == null) {
                    y = "";
                }
                C1727Qp1 c1727Qp1 = new C1727Qp1(valueOf, y);
                PZ2.s(f2, null);
                return c1727Qp1;
            } finally {
            }
        } catch (Exception e2) {
            e2.getMessage();
            return null;
        }
    }

    public static String f(C5188ju0 c5188ju0) {
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(c5188ju0.d).toString(), '/');
        return AbstractC2396Xa2.p(v0) ? "https://generativelanguage.googleapis.com" : v0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [zy0, xy0] */
    public static Object i(C1742Qt0 c1742Qt0, String str, C6216o02 c6216o02, CS cs) {
        int s = BU2.s(new C8704xy0(0, 999999, 1), DE1.N);
        c1742Qt0.getClass();
        return KX2.h(AbstractC7349sY.b, new C1534Ot0(str, c1742Qt0, c6216o02, s, null), cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0304  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1015Jt0 g(C5188ju0 c5188ju0, String str, String str2, C6527pF2 c6527pF2) {
        String str3;
        String str4;
        C1727Qp1 e2;
        int intValue;
        String str5;
        Object rk1;
        XU2 c6685pt0;
        C0807Ht0 c0807Ht0;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        C1727Qp1 h = h(c5188ju0);
        String str6 = (String) h.N;
        AbstractC1015Jt0 abstractC1015Jt0 = (AbstractC1015Jt0) h.O;
        if (str6 == null) {
            return abstractC1015Jt0;
        }
        String str7 = c6527pF2 != null ? (String) c6527pF2.O : null;
        if (c6527pF2 == null || (str3 = (String) c6527pF2.P) == null) {
            str3 = "image/jpeg";
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(new JSONObject().put("text", str));
        if (str7 != null && str7.length() != 0) {
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mimeType", AbstractC2396Xa2.p(str3) ? "image/jpeg" : str3);
            jSONObject4.put("data", str7);
            jSONArray2.put(jSONObject3.put("inlineData", jSONObject4));
        }
        jSONObject2.put("parts", jSONArray2);
        jSONObject.put("contents", jSONArray.put(jSONObject2));
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("responseModalities", new JSONArray().put("TEXT").put("IMAGE"));
        if (str2 != null) {
            jSONObject5.put("imageConfig", new JSONObject().put("aspectRatio", str2));
        }
        jSONObject.put("generationConfig", jSONObject5);
        boolean p = AbstractC2396Xa2.p(c5188ju0.e);
        EnumC1430Nt0 enumC1430Nt0 = EnumC1430Nt0.P;
        if (p && f(c5188ju0).equals("https://generativelanguage.googleapis.com")) {
            C5744m71 c5744m71 = C2586Yw0.a;
            if (C2586Yw0.a()) {
                AbstractC6829qS2 b = C9136zh0.a.b(c5188ju0.a(), jSONObject.toString(), str6, f);
                if (b instanceof C8386wh0) {
                    C8386wh0 c8386wh0 = (C8386wh0) b;
                    return new C0807Ht0(AbstractC8848yX2.c(c8386wh0.a, c8386wh0.b), false);
                }
                if (b instanceof C8636xh0) {
                    return new C0807Ht0("network", false, enumC1430Nt0);
                }
                if (!(b instanceof C8886yh0)) {
                    throw new RuntimeException();
                }
                C8886yh0 c8886yh0 = (C8886yh0) b;
                e2 = new C1727Qp1(Integer.valueOf(c8886yh0.a), c8886yh0.b);
                str4 = "inlineData";
                intValue = ((Number) e2.N).intValue();
                str5 = (String) e2.O;
                if (200 <= intValue || intValue >= 300) {
                    return new C0807Ht0(AbstractC3086bV2.a(intValue, str5), intValue == 429);
                }
                try {
                    rk1 = new JSONObject(str5);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                JSONObject jSONObject6 = (JSONObject) rk1;
                if (jSONObject6 == null) {
                    return new C0807Ht0("bad JSON", false);
                }
                JSONArray optJSONArray = jSONObject6.optJSONArray("candidates");
                JSONArray optJSONArray2 = (optJSONArray == null || (optJSONObject2 = optJSONArray.optJSONObject(0)) == null || (optJSONObject3 = optJSONObject2.optJSONObject("content")) == null) ? null : optJSONObject3.optJSONArray("parts");
                if (optJSONArray2 != null) {
                    int length = optJSONArray2.length();
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i);
                            String str8 = str4;
                            if (optJSONObject4 == null || (optJSONObject = optJSONObject4.optJSONObject(str8)) == null) {
                                JSONObject optJSONObject5 = optJSONArray2.optJSONObject(i);
                                optJSONObject = optJSONObject5 != null ? optJSONObject5.optJSONObject("inline_data") : null;
                            }
                            String j = optJSONObject != null ? ZU2.j("data", optJSONObject) : null;
                            if (j == null) {
                                j = "";
                            }
                            if (!AbstractC2396Xa2.p(j)) {
                                c6685pt0 = new C7184rt0(j);
                                break;
                            }
                            i++;
                            str4 = str8;
                        } else {
                            int length2 = optJSONArray2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                JSONObject optJSONObject6 = optJSONArray2.optJSONObject(i2);
                                String j2 = optJSONObject6 != null ? ZU2.j("text", optJSONObject6) : null;
                                if (j2 == null) {
                                    j2 = "";
                                }
                                if (!AbstractC2396Xa2.p(j2)) {
                                    c6685pt0 = new C7684tt0(j2);
                                    break;
                                }
                            }
                        }
                    }
                }
                JSONObject optJSONObject7 = jSONObject6.optJSONObject("promptFeedback");
                String j3 = optJSONObject7 != null ? ZU2.j("blockReason", optJSONObject7) : null;
                String str9 = j3 != null ? j3 : "";
                c6685pt0 = AbstractC2396Xa2.p(str9) ^ true ? new C6685pt0(str9) : new C6935qt0(ZU2.e(jSONObject6));
                if (c6685pt0 instanceof C7184rt0) {
                    return c(((C7184rt0) c6685pt0).a);
                }
                if (c6685pt0 instanceof C7434st0) {
                    return d(((C7434st0) c6685pt0).a);
                }
                boolean z = c6685pt0 instanceof C7684tt0;
                EnumC1430Nt0 enumC1430Nt02 = EnumC1430Nt0.N;
                if (z) {
                    c0807Ht0 = new C0807Ht0("model ne kaha: ".concat(AbstractC1564Pa2.p0(120, ((C7684tt0) c6685pt0).a)), false, enumC1430Nt02);
                } else if (c6685pt0 instanceof C6685pt0) {
                    c0807Ht0 = new C0807Ht0("blocked: " + ((C6685pt0) c6685pt0).a, false, enumC1430Nt02);
                } else {
                    if (!(c6685pt0 instanceof C6935qt0)) {
                        throw new RuntimeException();
                    }
                    String str10 = ((C6935qt0) c6685pt0).a;
                    if (str10 == null) {
                        str10 = "no image in response";
                    }
                    c0807Ht0 = new C0807Ht0(str10, false);
                }
                return c0807Ht0;
            }
        }
        OJ1 oj1 = new OJ1();
        oj1.f(f(c5188ju0) + "/v1beta/models/" + c5188ju0.a() + ":generateContent");
        oj1.c.p("x-goog-api-key", str6);
        oj1.c.p("Content-Type", "application/json");
        String jSONObject7 = jSONObject.toString();
        Charset charset = GC.a;
        C5744m71 c5744m712 = d;
        if (c5744m712 != null) {
            Charset a = c5744m712.a(null);
            if (a == null) {
                Pattern pattern = C5744m71.d;
                c5744m712 = AbstractC8195vw.c(c5744m712, "; charset=utf-8");
            } else {
                charset = a;
            }
        }
        byte[] bytes = jSONObject7.getBytes(charset);
        int length3 = bytes.length;
        str4 = "inlineData";
        AbstractC1013Js2.c(bytes.length, 0, length3);
        oj1.d("POST", new RJ1(c5744m712, length3, bytes, 0));
        e2 = e(oj1.a());
        if (e2 == null) {
            return new C0807Ht0("network", false, enumC1430Nt0);
        }
        intValue = ((Number) e2.N).intValue();
        str5 = (String) e2.O;
        if (200 <= intValue) {
        }
        return new C0807Ht0(AbstractC3086bV2.a(intValue, str5), intValue == 429);
    }

    public final C1727Qp1 h(C5188ju0 c5188ju0) {
        String str = c5188ju0.e;
        if (AbstractC2396Xa2.p(str)) {
            str = this.b;
        }
        if (AbstractC2396Xa2.p(str)) {
            C5744m71 c5744m71 = C2586Yw0.a;
            if (C2586Yw0.a()) {
                return new C1727Qp1("", null);
            }
        }
        if (AbstractC2396Xa2.p(str)) {
            return new C1727Qp1(null, new C0807Ht0("Gemini key nahi hai", false));
        }
        IW1.g.getClass();
        return !UU1.f(str) ? new C1727Qp1(null, new C0807Ht0("Gemini key galat hai — usme space ya line break hai. Settings me sirf key paste karo (AIza… ya AQ.… se shuru hoti hai).", false)) : new C1727Qp1(str, null);
    }

    public final ArrayList j() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            C5188ju0 c5188ju0 = (C5188ju0) obj;
            if (c5188ju0.g && c5188ju0.b() && !TX2.b(c5188ju0.c, "pollinations")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.a) {
            C5188ju0 c5188ju0 = (C5188ju0) obj;
            if (c5188ju0.g && c5188ju0.b()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final ArrayList l() {
        ArrayList k = k();
        ArrayList arrayList = new ArrayList();
        Iterator it = k.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C5188ju0 c5188ju0 = (C5188ju0) next;
            if (TX2.b(c5188ju0.c, "gemini") && (!TX2.b(c5188ju0.c, "gemini") || !AbstractC2396Xa2.u(c5188ju0.a(), "imagen", false))) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public final boolean m() {
        List<C5188ju0> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C5188ju0 c5188ju0 : list) {
            if (c5188ju0.g && c5188ju0.b() && !TX2.b(c5188ju0.c, "pollinations")) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(C5188ju0 c5188ju0, String str, C6216o02 c6216o02, int i, CS cs) {
        C1638Pt0 c1638Pt0;
        int i2;
        VA1 va1;
        byte[] bArr;
        if (cs instanceof C1638Pt0) {
            c1638Pt0 = (C1638Pt0) cs;
            int i3 = c1638Pt0.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1638Pt0.T = i3 - Integer.MIN_VALUE;
                Object obj = c1638Pt0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1638Pt0.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    C6216o02 c6216o022 = C1642Pu0.a;
                    C1727Qp1 a = C1642Pu0.a(c6216o02);
                    int intValue = ((Number) a.N).intValue();
                    int intValue2 = ((Number) a.O).intValue();
                    VA1 va12 = new VA1(this.c, c5188ju0.e);
                    c1638Pt0.Q = va12;
                    c1638Pt0.T = 1;
                    Object h = KX2.h(AbstractC7349sY.b, new UA1(str, va12, intValue, intValue2, i, null), c1638Pt0);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    va1 = va12;
                    obj = h;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    va1 = c1638Pt0.Q;
                    LX2.c(obj);
                }
                bArr = (byte[]) obj;
                if (bArr == null) {
                    return new C0911It0(bArr);
                }
                String str2 = va1.e;
                if (str2 == null) {
                    str2 = "no image";
                }
                return new C0807Ht0(str2, AbstractC1564Pa2.x(str2, "429", false));
            }
        }
        c1638Pt0 = new C1638Pt0(this, cs);
        Object obj2 = c1638Pt0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1638Pt0.T;
        if (i2 != 0) {
        }
        bArr = (byte[]) obj2;
        if (bArr == null) {
        }
    }
}
