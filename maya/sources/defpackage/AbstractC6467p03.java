package defpackage;

import java.util.Locale;
import org.json.JSONObject;

/* renamed from: p03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6467p03 {
    public static KL a(InterfaceC0543Ff0... interfaceC0543Ff0Arr) {
        if (interfaceC0543Ff0Arr.length > 0) {
            return new KL(interfaceC0543Ff0Arr, 0);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public static int b(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static Integer c(String str, JSONObject jSONObject) {
        if (!jSONObject.has(str)) {
            return null;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Integer) {
            return (Integer) opt;
        }
        if (opt instanceof Long) {
            Number number = (Number) opt;
            int longValue = (int) number.longValue();
            Integer valueOf = Integer.valueOf(longValue);
            long j = longValue;
            if ((opt instanceof Long) && j == number.longValue()) {
                return valueOf;
            }
            return null;
        }
        if (!(opt instanceof Double)) {
            return null;
        }
        int doubleValue = (int) ((Number) opt).doubleValue();
        Integer valueOf2 = Integer.valueOf(doubleValue);
        double d = doubleValue;
        Double d2 = (Double) opt;
        if (d2 == null || d != d2.doubleValue()) {
            return null;
        }
        return valueOf2;
    }

    public static String d(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return (((AbstractC1564Pa2.x(lowerCase, "insta", false) || "ig".equals(AbstractC1564Pa2.s0(lowerCase).toString())) && (AbstractC1564Pa2.x(lowerCase, "fb", false) || AbstractC1564Pa2.x(lowerCase, "face", false) || AbstractC1564Pa2.x(lowerCase, "dono", false) || AbstractC1564Pa2.x(lowerCase, "both", false))) || AbstractC1564Pa2.x(lowerCase, "both", false) || AbstractC1564Pa2.x(lowerCase, "dono", false)) ? "both" : (AbstractC1564Pa2.x(lowerCase, "face", false) || AbstractC1564Pa2.x(lowerCase, "fb", false)) ? "facebook" : "instagram";
    }

    public static C5307kN0 e(String str) {
        Object rk1;
        Integer c;
        int intValue;
        int intValue2;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        if (jSONObject == null || (c = c("roll", jSONObject)) == null || 1 > (intValue = c.intValue()) || intValue >= 7) {
            return null;
        }
        if (jSONObject.has("pass") && jSONObject.optBoolean("pass", false)) {
            if (jSONObject.has("token")) {
                return null;
            }
            return new C5307kN0(intValue, -1, true);
        }
        Integer c2 = c("token", jSONObject);
        if (c2 == null || (intValue2 = c2.intValue()) < 0 || intValue2 >= 4) {
            return null;
        }
        return new C5307kN0(intValue, intValue2, false);
    }

    public static Integer f(String str) {
        int intValue;
        Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(str).toString());
        if (k == null || (intValue = k.intValue()) < 0 || intValue >= 4) {
            return null;
        }
        return k;
    }
}
