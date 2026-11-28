package defpackage;

import java.time.Instant;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class DI1 {
    public static final List a = TK.m(new C1727Qp1("1:1", Double.valueOf(1.0d)), new C1727Qp1("4:5", Double.valueOf(0.8d)), new C1727Qp1("5:4", Double.valueOf(1.25d)), new C1727Qp1("3:4", Double.valueOf(0.75d)), new C1727Qp1("4:3", Double.valueOf(1.3333333333333333d)), new C1727Qp1("2:3", Double.valueOf(0.6666666666666666d)), new C1727Qp1("3:2", Double.valueOf(1.5d)), new C1727Qp1("9:16", Double.valueOf(0.5625d)), new C1727Qp1("16:9", Double.valueOf(1.7777777777777777d)), new C1727Qp1("21:9", Double.valueOf(2.3333333333333335d)));
    public static final C6534pH1 b = new C6534pH1("^[0-9a-f]{16}$");
    public static final C6534pH1 c = new C6534pH1("^[a-z0-9]{8,40}$");

    public static String a(C6216o02 c6216o02) {
        Object obj;
        Iterator it = a.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                double abs = Math.abs(Math.log(((Number) ((C1727Qp1) next).O).doubleValue()) - Math.log(c6216o02.b()));
                do {
                    Object next2 = it.next();
                    double abs2 = Math.abs(Math.log(((Number) ((C1727Qp1) next2).O).doubleValue()) - Math.log(c6216o02.b()));
                    if (Double.compare(abs, abs2) > 0) {
                        next = next2;
                        abs = abs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (String) ((C1727Qp1) obj).N;
    }

    public static String b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() <= 2000) {
            return obj;
        }
        return AbstractC1564Pa2.u0(obj.substring(0, Character.isHighSurrogate(obj.charAt(1999)) ? 1999 : 2000)).toString();
    }

    public static int c(String str, JSONObject jSONObject) {
        Integer k;
        Object opt = jSONObject != null ? jSONObject.opt(str) : null;
        int intValue = opt instanceof Number ? ((Number) opt).intValue() : (!(opt instanceof String) || (k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) opt).toString())) == null) ? 0 : k.intValue();
        if (intValue < 0) {
            return 0;
        }
        return intValue;
    }

    public static String d(JSONObject jSONObject) {
        String optString = jSONObject != null ? jSONObject.optString("more_url") : null;
        if (optString == null) {
            optString = "";
        }
        String obj = AbstractC1564Pa2.s0(optString).toString();
        if (!AbstractC2396Xa2.u(obj, "https://", false) || obj.length() > 208 || obj.length() < 12) {
            return "";
        }
        for (int i = 0; i < obj.length(); i++) {
            char charAt = obj.charAt(i);
            if (AbstractC5857mZ2.c(charAt) || charAt == '\"' || charAt == '\'' || charAt == '<' || charAt == '>') {
                return "";
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.CharSequence] */
    public static AI1 e(int i, String str) {
        Object rk1;
        Object optString;
        String str2;
        BI1 bi1;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        int i2 = 0;
        if (200 <= i && i < 300) {
            if (jSONObject == null) {
                return new C6788qI1("reply not JSON");
            }
            if (jSONObject.has("ok") && !jSONObject.optBoolean("ok")) {
                return new C6788qI1("ok=false");
            }
            JSONObject optJSONObject = jSONObject.optJSONObject("image");
            if (optJSONObject == null) {
                return new C6788qI1("no image in reply");
            }
            String k = AbstractC8195vw.k("b64", optJSONObject);
            if (k.length() == 0) {
                return new C6788qI1("empty image");
            }
            if (AbstractC2396Xa2.u(k, "data:", false)) {
                k = AbstractC1564Pa2.i0(k, "base64,", "");
            }
            try {
                byte[] decode = Base64.getMimeDecoder().decode(k);
                if (decode.length < 2048) {
                    return new C6788qI1(AbstractC5894mj.i("image too small (", decode.length, " bytes)"));
                }
                List m = TK.m("day_used", "day_limit", "week_used", "week_limit");
                if (!m.isEmpty()) {
                    Iterator it = m.iterator();
                    while (it.hasNext()) {
                        if (jSONObject.has((String) it.next())) {
                            bi1 = new BI1(c("day_used", jSONObject), c("day_limit", jSONObject), c("week_used", jSONObject), c("week_limit", jSONObject));
                            break;
                        }
                    }
                }
                bi1 = null;
                AbstractC2396Xa2.p(optJSONObject.optString("mime"));
                String optString2 = jSONObject.optString("aspect");
                String k2 = AbstractC8195vw.k("id", jSONObject);
                optString = b.e(k2) ? k2 : null;
                ?? r15 = optString == null ? "" : optString;
                long f = f(jSONObject.opt("expires_at"));
                boolean optBoolean = jSONObject.optBoolean("again", false);
                jSONObject.optBoolean("premium", false);
                return new C8037vI1(decode, optString2, bi1, r15, f, optBoolean);
            } catch (IllegalArgumentException unused) {
                return new C6788qI1("bad base64");
            }
        }
        String optString3 = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString3 == null) {
            optString3 = "";
        }
        String obj = AbstractC1564Pa2.s0(optString3).toString();
        int hashCode = obj.hashCode();
        C6538pI1 c6538pI1 = C6538pI1.a;
        switch (hashCode) {
            case -1340012196:
                if (obj.equals("tier_required")) {
                    String optString4 = jSONObject != null ? jSONObject.optString("tier") : null;
                    if (optString4 == null) {
                        optString4 = "";
                    }
                    optString = jSONObject != null ? jSONObject.optString("need") : null;
                    return new C8787yI1(optString4, optString != null ? optString : "", d(jSONObject));
                }
                break;
            case -1138122189:
                if (obj.equals("body_too_large")) {
                    return new C6038nI1("too_large");
                }
                break;
            case -877830005:
                if (obj.equals("image_off")) {
                    return C7787uI1.a;
                }
                break;
            case -550263319:
                if (obj.equals("image_limit_weekly")) {
                    return new C7287sI1(c("week_used", jSONObject), c("week_limit", jSONObject), f(jSONObject != null ? jSONObject.opt("resets_at") : null), d(jSONObject));
                }
                break;
            case 0:
                if (obj.equals("")) {
                    return i != 413 ? i != 429 ? new C9037zI1(AbstractC4244g8.j("http ", i), i) : c6538pI1 : new C6038nI1("too_large");
                }
                break;
            case 3035641:
                if (obj.equals("busy")) {
                    return c6538pI1;
                }
                break;
            case 263902889:
                if (obj.equals("image_budget")) {
                    return C6288oI1.a;
                }
                break;
            case 360102817:
                if (obj.equals("image_failed")) {
                    return new C6788qI1("image_failed");
                }
                break;
            case 450422764:
                if (obj.equals("image_refused")) {
                    optString = jSONObject != null ? jSONObject.optString("why") : null;
                    str2 = optString != null ? optString : "";
                    boolean p = AbstractC2396Xa2.p(str2);
                    String str3 = str2;
                    if (p) {
                        str3 = "provider";
                    }
                    if (jSONObject != null && jSONObject.optBoolean("premium_ok", false)) {
                        i2 = c("premium_left", jSONObject);
                    }
                    return new C8287wI1(str3, i2, c("premium_week_limit", jSONObject));
                }
                break;
            case 1615526678:
                if (obj.equals("not_found")) {
                    return new C7537tI1("no_route");
                }
                break;
            case 1627155377:
                if (obj.equals("image_limit_daily")) {
                    return new C7037rI1(c("day_used", jSONObject), c("day_limit", jSONObject), f(jSONObject != null ? jSONObject.opt("resets_at") : null), d(jSONObject));
                }
                break;
            case 1888137377:
                if (obj.equals("bad_image")) {
                    optString = jSONObject != null ? jSONObject.optString("why") : null;
                    str2 = optString != null ? optString : "";
                    boolean p2 = AbstractC2396Xa2.p(str2);
                    String str4 = str2;
                    if (p2) {
                        str4 = "not_image";
                    }
                    return new C6038nI1(str4);
                }
                break;
        }
        return new C8537xI1(AbstractC1564Pa2.p0(40, obj), i);
    }

    public static long f(Object obj) {
        Object rk1;
        long longValue;
        if (obj instanceof Number) {
            return BU2.f(((Number) obj).longValue(), 0L);
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        String obj2 = AbstractC1564Pa2.s0((String) obj).toString();
        Long l = AbstractC2292Wa2.l(obj2);
        if (l != null) {
            longValue = BU2.f(l.longValue(), 0L);
        } else {
            try {
                rk1 = Long.valueOf(Instant.parse(obj2).toEpochMilli());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = 0L;
            }
            longValue = ((Number) rk1).longValue();
        }
        return longValue;
    }
}
