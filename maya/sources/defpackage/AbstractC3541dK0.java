package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: dK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3541dK0 {
    public static volatile C3290cK0 a = new C3290cK0(2, 2, 900000, YJ0.LIVE_38, null, I30.N);
    public static final ConcurrentHashMap.KeySetView b = ConcurrentHashMap.newKeySet();
    public static final C6534pH1 c = new C6534pH1("^models/[a-z0-9][a-z0-9.\\-]{2,79}$");

    public static void a(Context context, JSONObject jSONObject) {
        Object rk1;
        String str;
        if (jSONObject == null) {
            return;
        }
        try {
            rk1 = c(jSONObject);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        C3290cK0 c3290cK0 = (C3290cK0) rk1;
        if (c3290cK0 == null) {
            return;
        }
        boolean z = !c3290cK0.equals(a);
        a = c3290cK0;
        try {
            context.getApplicationContext().getSharedPreferences("maya_live_remote", 0).edit().putString("config", jSONObject.toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = W5.a;
                int i = c3290cK0.a;
                int i2 = c3290cK0.b;
                long j = c3290cK0.c / 60000;
                String name = c3290cK0.d.name();
                YJ0 yj0 = c3290cK0.e;
                if (yj0 == null || (str = yj0.name()) == null) {
                    str = "-";
                }
                W5.c("LIVE remote fallback=" + IB0.s(i) + " after=" + i2 + " hold_min=" + j + " backup=" + name + " primary=" + str + " models=" + c3290cK0.f.size());
            } catch (Throwable unused2) {
            }
        }
    }

    public static C1727Qp1 b(Context context) {
        Object rk1;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_live_remote", 0);
            rk1 = new C1727Qp1(Long.valueOf(sharedPreferences.getLong("hold_until", 0L)), Long.valueOf(sharedPreferences.getLong("accepted_at", 0L)));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object c1727Qp1 = new C1727Qp1(0L, 0L);
        if (rk1 instanceof RK1) {
            rk1 = c1727Qp1;
        }
        return (C1727Qp1) rk1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0073, code lost:
    
        if ((!(r3 == defpackage.YJ0.CONVERSATION)) != false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3290cK0 c(JSONObject jSONObject) {
        int i;
        YJ0 d;
        YJ0 d2;
        YJ0 yj0;
        JSONObject optJSONObject;
        YJ0 yj02 = YJ0.LIVE_38;
        String lowerCase = AbstractC8195vw.k("fallback", jSONObject).toLowerCase(Locale.ROOT);
        int hashCode = lowerCase.hashCode();
        if (hashCode != 96889) {
            if (hashCode != 109935) {
                if (hashCode == 3005871 && lowerCase.equals("auto")) {
                    i = 3;
                }
            } else if (lowerCase.equals("off")) {
                i = 1;
            }
            int l = BU2.l(jSONObject.optInt("after", 2), 2, 10);
            long m = BU2.m(jSONObject.optLong("holdMin", 15L), 1L, 240L);
            d = d(jSONObject.optString("backup"));
            if (d != null) {
            }
            d = null;
            YJ0 yj03 = d != null ? yj02 : d;
            d2 = d(jSONObject.optString("primary"));
            if (d2 != null) {
                if (!(d2 == YJ0.CONVERSATION)) {
                    yj0 = d2;
                    HashMap hashMap = new HashMap();
                    optJSONObject = jSONObject.optJSONObject("models");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            YJ0 d3 = d(next);
                            if (d3 != null) {
                                String k = AbstractC8195vw.k(next, optJSONObject);
                                if (c.e(k)) {
                                    hashMap.put(d3, k);
                                }
                            }
                        }
                    }
                    return new C3290cK0(i, l, m * 60000, yj03, yj0, hashMap);
                }
            }
            yj0 = null;
            HashMap hashMap2 = new HashMap();
            optJSONObject = jSONObject.optJSONObject("models");
            if (optJSONObject != null) {
            }
            return new C3290cK0(i, l, m * 60000, yj03, yj0, hashMap2);
        }
        lowerCase.equals("ask");
        i = 2;
        int l2 = BU2.l(jSONObject.optInt("after", 2), 2, 10);
        long m2 = BU2.m(jSONObject.optLong("holdMin", 15L), 1L, 240L);
        d = d(jSONObject.optString("backup"));
        if (d != null) {
        }
        d = null;
        if (d != null) {
        }
        d2 = d(jSONObject.optString("primary"));
        if (d2 != null) {
        }
        yj0 = null;
        HashMap hashMap22 = new HashMap();
        optJSONObject = jSONObject.optJSONObject("models");
        if (optJSONObject != null) {
        }
        return new C3290cK0(i, l2, m2 * 60000, yj03, yj0, hashMap22);
    }

    public static YJ0 d(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int hashCode = lowerCase.hashCode();
        if (hashCode != -1102435247) {
            if (hashCode != 3135580) {
                if (hashCode == 740154499 && lowerCase.equals("conversation")) {
                    return YJ0.CONVERSATION;
                }
            } else if (lowerCase.equals("fast")) {
                return YJ0.FAST;
            }
        } else if (lowerCase.equals("live38")) {
            return YJ0.LIVE_38;
        }
        return null;
    }
}
