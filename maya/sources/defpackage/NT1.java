package defpackage;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class NT1 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static volatile MT1 b;

    public static void a(JSONObject jSONObject, MT1 mt1) {
        long j;
        long j2;
        synchronized (mt1) {
            j = mt1.S;
        }
        if (j == 0) {
            return;
        }
        String optString = jSONObject.optString("message");
        int C = AbstractC8195vw.C(mt1.t0());
        if (C == 0 || C == 1) {
            jSONObject.put("cancelled", false);
            if (!jSONObject.optBoolean("success")) {
                jSONObject.put("message", d(optString, "User ne rokne ko kaha tha; ye kaam waise bhi poora nahi hua (upar dekho). 'Maine rok diya' mat bolna, bas batao ki nahi hua."));
                return;
            } else {
                jSONObject.put("stop_too_late", true);
                jSONObject.put("message", d(optString, "User ne rokne ko kaha tha, par ye kaam beech me roka nahi ja saka aur POORA ho gaya. 'Rok diya' mat bolna: sach batao ki ho gaya."));
                return;
            }
        }
        if (C == 2) {
            jSONObject.put("success", false);
            jSONObject.put("cancelled", true);
            jSONObject.put("message", "User ke kehne pe ROK diya: Send dabane se pehle hi ruk gaya, kuch bheja NAHI gaya. User ko seedha batao ki rok diya, nahi gaya. (Likha hua text app ke box me pada reh sakta hai.)");
        } else {
            if (C != 3) {
                return;
            }
            synchronized (mt1) {
                j2 = mt1.R;
            }
            String b2 = b(j2);
            jSONObject.put("cancelled", false);
            jSONObject.put("stop_too_late", true);
            jSONObject.put("sent_at", b2);
            jSONObject.put("message", d(optString, "User ne rokne ko kaha tha, par Send " + b2 + " pe pehle hi dab chuka tha, isliye ye ROKA NAHI ja saka. Upar wala nateeja hi sach hai. 'Rok diya' bilkul mat bolna: user ko sach batao."));
        }
    }

    public static String b(long j) {
        return AbstractC3830eU.i(j, new SimpleDateFormat("HH:mm:ss", Locale.US));
    }

    public static void c(MT1 mt1, Boolean bool) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (mt1) {
            try {
                if (mt1.U == 0) {
                    mt1.U = currentTimeMillis;
                }
                mt1.V = bool;
            } catch (Throwable th) {
                throw th;
            }
        }
        a.remove(mt1.O, mt1);
    }

    public static String d(String str, String str2) {
        return AbstractC2396Xa2.p(str) ? str2 : AbstractC3830eU.j(str, " | ", str2);
    }

    public static Boolean e(DS ds) {
        long currentTimeMillis = System.currentTimeMillis();
        MT1 mt1 = (MT1) ds.h().P(MT1.X);
        boolean z = true;
        if (mt1 != null) {
            synchronized (mt1) {
                if (!mt1.T) {
                    long j = mt1.R;
                    if (j == 0 && mt1.S > 0) {
                        mt1.T = true;
                    } else if (j == 0) {
                        mt1.R = currentTimeMillis;
                    }
                }
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    public static Boolean f(DS ds) {
        MT1 mt1 = (MT1) ds.h().P(MT1.X);
        return Boolean.valueOf((mt1 != null ? mt1.t0() : 0) == 3);
    }
}
