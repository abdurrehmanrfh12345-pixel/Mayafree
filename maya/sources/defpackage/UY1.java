package defpackage;

import java.io.File;
import java.security.SecureRandom;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UY1 {
    public static final C0868Ii1 a;
    public static final E7 b;
    public static final ConcurrentHashMap c;

    static {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(60L, timeUnit);
        c0764Hi1.d(90L, timeUnit);
        c0764Hi1.e(120L, timeUnit);
        c0764Hi1.h = false;
        c0764Hi1.i = false;
        C2756aC b2 = AbstractC5078jS2.b();
        if (!b2.equals(c0764Hi1.u)) {
            c0764Hi1.C = null;
        }
        c0764Hi1.u = b2;
        a = new C0868Ii1(c0764Hi1);
        b = new E7(1800000L);
        c = new ConcurrentHashMap();
    }

    public static final AbstractC1054Kd a(JSONObject jSONObject, String str, String str2, String str3, List list) {
        Object rk1;
        char c2;
        String optString = jSONObject.optString("payload");
        String optString2 = jSONObject.optString("sig");
        if (optString.length() == 0 || optString2.length() == 0) {
            return new C0950Jd(1);
        }
        byte[] b2 = AbstractC5036jI0.b(optString, optString2, list);
        if (b2 == null) {
            return new C0950Jd(1);
        }
        try {
            rk1 = new JSONObject(new String(b2, GC.a));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONObject jSONObject2 = (JSONObject) rk1;
        if (jSONObject2 == null) {
            return new C0950Jd(1);
        }
        SecureRandom secureRandom = AbstractC5036jI0.a;
        int optInt = jSONObject2.optInt("v", -1);
        String optString3 = jSONObject2.optString("nonce");
        String optString4 = jSONObject2.optString("device_id");
        long optLong = jSONObject2.optLong("iat", 0L);
        long optLong2 = jSONObject2.optLong("exp", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (optInt != 1) {
            c2 = 2;
        } else {
            if (str2.length() != 0 && optString3.length() == str2.length()) {
                int length = optString3.length();
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    i |= optString3.charAt(i2) ^ str2.charAt(i2);
                }
                if (i == 0) {
                    c2 = (str3.length() != 0 && optString4.equals(str3)) ? optLong2 <= 0 ? (char) 5 : currentTimeMillis >= optLong2 + 600000 ? (char) 6 : optLong > currentTimeMillis + 600000 ? (char) 7 : (char) 1 : (char) 4;
                }
            }
            c2 = 3;
        }
        return c2 == 1 ? new C0742Hd(str, jSONObject2) : (c2 == 6 || c2 == 7) ? new C0950Jd(2) : new C0950Jd(1);
    }

    public static final void b(String str) {
        int intValue;
        Integer num = (Integer) c.remove(str);
        if (num != null && (intValue = num.intValue()) > 0) {
            File file = W5.a;
            W5.c("NET ok path=" + str + " after_fails=" + intValue);
        }
    }

    public static final C0846Id c(int i, long j, String str, String str2) {
        long nanoTime = (System.nanoTime() - j) / 1000000;
        c.merge(str, 1, new C3423cr1(1));
        StringBuilder o = AbstractC8195vw.o("NET fail path=", str, " kind=", str2, " ms=");
        o.append(nanoTime);
        String a2 = b.a(str + " " + str2, o.toString());
        if (a2 != null) {
            W5.c(a2);
        }
        return new C0846Id(i, str2);
    }

    public static Object d(String str, JSONObject jSONObject, String str2, long j, DS ds, int i) {
        return KX2.h(AbstractC7349sY.b, new TY1(C4536hI0.x, str, true, jSONObject, (i & 128) != 0 ? 0L : j, null, str2, AbstractC3292cK2.c(), null), ds);
    }

    public static JSONObject e(String str, String str2) {
        Object rk1;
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
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("payload");
        String optString2 = jSONObject.optString("sig");
        if (optString.length() == 0 || optString2.length() == 0) {
            return null;
        }
        SecureRandom secureRandom = AbstractC5036jI0.a;
        byte[] b2 = AbstractC5036jI0.b(optString, optString2, AbstractC3292cK2.c());
        if (b2 == null) {
            return null;
        }
        try {
            rk12 = new JSONObject(new String(b2, GC.a));
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        JSONObject jSONObject2 = (JSONObject) rk12;
        if (jSONObject2 != null && jSONObject2.optInt("v", -1) == 1 && TX2.b(jSONObject2.optString("device_id"), str2) && str2.length() != 0) {
            return jSONObject2;
        }
        return null;
    }
}
