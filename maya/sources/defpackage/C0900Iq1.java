package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Iq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0900Iq1 {
    public static final C0900Iq1 a = new Object();
    public static volatile SharedPreferences b;
    public static volatile boolean c;

    public static boolean c(Context context) {
        Object rk1;
        try {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_lock", 0);
            long epochDay = LocalDate.now().toEpochDay();
            if (sharedPreferences.getLong("enrol_note_day", -1L) != epochDay) {
                sharedPreferences.edit().putLong("enrol_note_day", epochDay).apply();
                z = true;
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static boolean i(Context context) {
        try {
            return context.getApplicationContext().getSharedPreferences("maya_lock", 0).getBoolean("pattern_configured", false);
        } catch (Exception unused) {
            return false;
        }
    }

    public static void t(Context context, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_lock", 0).edit().putBoolean("pattern_configured", z).apply();
        } catch (Throwable unused) {
        }
    }

    public final boolean a(Context context) {
        return r(context) != null;
    }

    public final boolean b(Context context) {
        return h(context) && !j(context);
    }

    public final int d(Context context) {
        int i;
        SharedPreferences r = r(context);
        if (r == null || (i = r.getInt("fails", 0)) <= 0) {
            return 0;
        }
        long j = r.getLong("last_fail_at", 0L);
        if (j <= 0 || System.currentTimeMillis() - j <= 600000) {
            return i;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0029 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0692Gq1 e(Context context) {
        String string;
        C0692Gq1 c0692Gq1;
        Float f;
        SharedPreferences r = r(context);
        C0692Gq1 c0692Gq12 = AbstractC8312wO2.a;
        if (r == null || (string = r.getString("grid", null)) == null) {
            return c0692Gq12;
        }
        List d0 = AbstractC1564Pa2.d0(string, new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (WO1.a.e(obj)) {
                f = Float.valueOf(Float.parseFloat(obj));
                if (f == null) {
                    arrayList.add(f);
                }
            }
            f = null;
            if (f == null) {
            }
        }
        if (arrayList.size() != 4) {
            return c0692Gq12;
        }
        float floatValue = ((Number) arrayList.get(0)).floatValue();
        float floatValue2 = ((Number) arrayList.get(1)).floatValue();
        float floatValue3 = ((Number) arrayList.get(2)).floatValue();
        float floatValue4 = ((Number) arrayList.get(3)).floatValue();
        C0692Gq1 c0692Gq13 = new C0692Gq1(floatValue, floatValue2, floatValue3, floatValue4);
        if (!c0692Gq13.c()) {
            return c0692Gq12;
        }
        if (r.getBoolean("grid_real_screen", false)) {
            return c0692Gq13;
        }
        int i = context.getResources().getDisplayMetrics().heightPixels;
        int i2 = FU2.p(context).y;
        if (i <= 0 || i2 <= 0 || i >= i2) {
            c0692Gq1 = c0692Gq13;
        } else {
            float f2 = i / i2;
            c0692Gq1 = new C0692Gq1(floatValue, floatValue2 * f2, floatValue3, floatValue4 * f2);
        }
        if (!c0692Gq1.c()) {
            c0692Gq1 = c0692Gq13;
        }
        r.edit().putString("grid", c0692Gq1.a + "," + c0692Gq1.b + "," + c0692Gq1.c + "," + c0692Gq1.d).putBoolean("grid_real_screen", true).apply();
        File file = W5.a;
        StringBuilder sb = new StringBuilder("PATTERN calibration moved to the real screen: ");
        sb.append(c0692Gq13);
        sb.append(" -> ");
        sb.append(c0692Gq1);
        W5.c(sb.toString());
        return c0692Gq1;
    }

    public final boolean f(Context context) {
        return o(context).size() >= 4;
    }

    public final boolean g(Context context) {
        return q(context).length() > 0;
    }

    public final boolean h(Context context) {
        return i(context) && a(context) && k(context) && (f(context) || g(context));
    }

    public final boolean j(Context context) {
        return d(context) >= 3;
    }

    public final boolean k(Context context) {
        SharedPreferences r = r(context);
        return r != null && r.getBoolean("enabled", false);
    }

    public final long l(Context context) {
        SharedPreferences r;
        long j = 0;
        if (j(context) && (r = r(context)) != null) {
            j = BU2.f((r.getLong("last_fail_at", 0L) + 600000) - System.currentTimeMillis(), 0L);
        }
        return BU2.f((j + 59999) / 60000, 1L);
    }

    public final void m(Context context) {
        SharedPreferences r = r(context);
        if (r == null) {
            return;
        }
        int d = d(context) + 1;
        r.edit().putInt("fails", d).putLong("last_fail_at", System.currentTimeMillis()).apply();
        File file = W5.a;
        AbstractC8195vw.u("PATTERN failed (", d, "/3 consecutive)");
    }

    public final void n(Context context) {
        SharedPreferences r = r(context);
        if (r == null || r.getInt("fails", 0) == 0) {
            return;
        }
        s(context);
    }

    public final List o(Context context) {
        SharedPreferences r = r(context);
        String string = r != null ? r.getString("pattern", null) : null;
        H30 h30 = H30.N;
        if (string == null || AbstractC2396Xa2.p(string)) {
            return h30;
        }
        List d0 = AbstractC1564Pa2.d0(string, new char[]{'-', ',', ' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0((String) it.next()).toString());
            if (k != null) {
                arrayList.add(k);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) it2.next()).intValue() - 1));
        }
        if (!(!arrayList2.isEmpty())) {
            return h30;
        }
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                int intValue = ((Number) it3.next()).intValue();
                if (intValue < 0 || intValue >= 9) {
                    return h30;
                }
            }
        }
        return arrayList2.size() == SK.t0(arrayList2).size() ? arrayList2 : h30;
    }

    public final String p(Context context) {
        if (!a(context)) {
            return "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
        }
        if (!j(context)) {
            return null;
        }
        long l = l(context);
        StringBuilder m = AbstractC8195vw.m("Paused after 3 failed attempts. It resumes by itself in ", l, " minute", l == 1 ? "" : "s");
        m.append(" — the feature is still on. Either the phone's pattern or PIN changed, or the grid is in the wrong place. Test below to check now.");
        return m.toString();
    }

    public final String q(Context context) {
        List list = AbstractC2059Tu1.a;
        SharedPreferences r = r(context);
        String string = r != null ? r.getString("pin", null) : null;
        String obj = string != null ? AbstractC1564Pa2.s0(string).toString() : null;
        if (obj == null) {
            obj = "";
        }
        return AbstractC2059Tu1.a(obj) == null ? obj : "";
    }

    public final SharedPreferences r(Context context) {
        Object rk1;
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Object obj = null;
        if (c) {
            return null;
        }
        synchronized (this) {
            SharedPreferences sharedPreferences2 = b;
            if (sharedPreferences2 != null) {
                return sharedPreferences2;
            }
            if (c) {
                return null;
            }
            c = true;
            Context applicationContext = context.getApplicationContext();
            try {
                rk1 = EncryptedSharedPreferences.create(applicationContext, "maya_pattern_secure", new MasterKey.Builder(applicationContext).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Throwable a2 = SK1.a(rk1);
            if (a2 == null) {
                obj = rk1;
            } else {
                File file = W5.a;
                W5.c("PATTERN store unavailable: " + a2.getMessage());
            }
            b = (SharedPreferences) obj;
            return b;
        }
    }

    public final void s(Context context) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putInt;
        SharedPreferences.Editor putLong;
        SharedPreferences r = r(context);
        if (r == null || (edit = r.edit()) == null || (putInt = edit.putInt("fails", 0)) == null || (putLong = putInt.putLong("last_fail_at", 0L)) == null) {
            return;
        }
        putLong.apply();
    }

    public final void u(Context context, C0692Gq1 c0692Gq1) {
        SharedPreferences r;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        if (!c0692Gq1.c() || (r = r(context)) == null || (edit = r.edit()) == null) {
            return;
        }
        SharedPreferences.Editor putString = edit.putString("grid", c0692Gq1.a + "," + c0692Gq1.b + "," + c0692Gq1.c + "," + c0692Gq1.d);
        if (putString == null || (putBoolean = putString.putBoolean("grid_real_screen", true)) == null) {
            return;
        }
        putBoolean.apply();
    }

    public final EnumC0537Fd2 v(Context context) {
        SharedPreferences r = r(context);
        EnumC0537Fd2 enumC0537Fd2 = null;
        String string = r != null ? r.getString("swipe_length", null) : null;
        EnumC0537Fd2[] values = EnumC0537Fd2.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            EnumC0537Fd2 enumC0537Fd22 = values[i];
            if (TX2.b(enumC0537Fd22.N, string)) {
                enumC0537Fd2 = enumC0537Fd22;
                break;
            }
            i++;
        }
        return enumC0537Fd2 == null ? EnumC0537Fd2.LONG : enumC0537Fd2;
    }
}
