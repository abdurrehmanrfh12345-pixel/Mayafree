package defpackage;

import org.json.JSONObject;

/* renamed from: bV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3086bV2 {
    public static C1854Rv0 a;

    public static String a(int i, String str) {
        Object rk1;
        String str2;
        String i2;
        try {
            rk1 = ZU2.e(new JSONObject(str));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str3 = (String) rk1;
        String concat = str3 != null ? " — ".concat(AbstractC1564Pa2.p0(140, str3)) : null;
        if (concat == null) {
            concat = "";
        }
        if (i != 401 && i != 403) {
            if (i == 404) {
                i2 = "HTTP 404 (model ya endpoint nahi mila)";
            } else if (i == 429) {
                i2 = "HTTP 429 (rate limit)";
            } else if (500 > i || i >= 600) {
                i2 = AbstractC4244g8.j("HTTP ", i);
            } else {
                str2 = " (server side)";
            }
            return AbstractC5894mj.j(i2, concat);
        }
        str2 = " (key ya access ka masla)";
        i2 = AbstractC5894mj.i("HTTP ", i, str2);
        return AbstractC5894mj.j(i2, concat);
    }

    public static int b(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long c(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }
}
