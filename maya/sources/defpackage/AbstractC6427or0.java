package defpackage;

import java.time.Instant;
import java.util.List;
import org.json.JSONObject;

/* renamed from: or0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6427or0 {
    public static final C6534pH1 a = new C6534pH1("\\[[A-Za-z_]+\\]");
    public static final C6534pH1 b = new C6534pH1("[A-Za-z][A-Za-z']*");
    public static final C6534pH1 c = new C6534pH1("[ \\t]+");

    public static String a(String str, String str2) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (str2.length() == 0 || obj.length() == 0) {
            return obj;
        }
        C3577dT0 b2 = C6534pH1.b(a, obj);
        return (b2 == null || b2.b().N != 0) ? AbstractC3830eU.j(str2, " ", obj) : obj;
    }

    public static boolean b(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (2304 <= charAt && charAt < 2432) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String str) {
        return b.a(a.g(str, " "));
    }

    public static C1548Ow2 d(long j, int i, String str) {
        Object rk1;
        String optString;
        Object rk12;
        try {
            rk1 = new JSONObject(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject = (JSONObject) rk1;
        String optString2 = jSONObject != null ? jSONObject.optString("error") : null;
        if (optString2 == null) {
            optString2 = "";
        }
        if (optString2.length() == 0) {
            optString2 = AbstractC4244g8.j("http_", i);
        }
        String optString3 = jSONObject != null ? jSONObject.optString("message") : null;
        String str2 = optString3 != null ? optString3 : "";
        if (TX2.b(optString2, "unauthorized") || TX2.b(optString2, "key_disabled") || i == 401 || i == 403) {
            return new C1548Ow2(600000L, 1, optString2);
        }
        if (TX2.b(optString2, "quota_exceeded")) {
            if (jSONObject != null) {
                try {
                    optString = jSONObject.optString("resets_at");
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
            } else {
                optString = null;
            }
            rk12 = Long.valueOf(Instant.parse(optString).toEpochMilli());
            Long l = (Long) (rk12 instanceof RK1 ? null : rk12);
            return new C1548Ow2(l != null ? BU2.f(l.longValue() - j, 30000L) : 600000L, 2, optString2);
        }
        if (TX2.b(optString2, "busy") || TX2.b(optString2, "too_many_streams") || i == 503) {
            return new C1548Ow2(3, optString2);
        }
        if (TX2.b(optString2, "needs_devanagari") || i == 422) {
            String p0 = AbstractC1564Pa2.p0(160, str2);
            if (p0.length() != 0) {
                optString2 = p0;
            }
            return new C1548Ow2(4, optString2);
        }
        if (i == 429) {
            return new C1548Ow2(600000L, 2, optString2);
        }
        if (i >= 500) {
            return new C1548Ow2(60000L, 6, optString2);
        }
        return new C1548Ow2(5, AbstractC1564Pa2.s0(optString2 + " " + AbstractC1564Pa2.p0(120, str2)).toString());
    }

    public static List e(String str) {
        return XT1.m(new C0893Io2(C6534pH1.c(b, a.g(str, " ")), C7652tl0.k0));
    }

    public static String f(String str) {
        return AbstractC1564Pa2.s0(c.g(a.g(str, " "), " ")).toString();
    }
}
