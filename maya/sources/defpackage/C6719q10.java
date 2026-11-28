package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: q10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6719q10 {
    public static final C0767Hj0 c = new C0767Hj0(26);
    public static volatile C6719q10 d;
    public final Context a;
    public final SharedPreferences b;

    public C6719q10(Context context) {
        this.a = context;
        this.b = context.getSharedPreferences("maya_driving_mode", 0);
    }

    public final boolean a() {
        SharedPreferences sharedPreferences = this.b;
        boolean z = sharedPreferences.getBoolean("on", false);
        long j = sharedPreferences.getLong("since", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        int C = AbstractC8195vw.C(!z ? 1 : (j <= 0 || j > currentTimeMillis) ? 3 : currentTimeMillis - j >= 3600000 ? 4 : 2);
        if (C == 0) {
            return false;
        }
        if (C != 1) {
            if (C != 2) {
                if (C != 3) {
                    throw new RuntimeException();
                }
                b(false);
                File file = W5.a;
                W5.c("DRIVING switched itself off after " + ((currentTimeMillis - j) / 60000) + " min (limit 60)");
                try {
                    AbstractC5297kK2.c(this.a);
                    return false;
                } catch (Throwable unused) {
                    return false;
                }
            }
            sharedPreferences.edit().putLong("since", currentTimeMillis).apply();
        }
        return true;
    }

    public final void b(boolean z) {
        SharedPreferences sharedPreferences = this.b;
        SharedPreferences.Editor putBoolean = sharedPreferences.edit().putBoolean("on", z);
        if (z) {
            putBoolean.putLong("since", System.currentTimeMillis());
            Set<String> keySet = sharedPreferences.getAll().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (AbstractC2396Xa2.u((String) obj, "sms_", false)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                putBoolean.remove((String) it.next());
            }
        } else {
            putBoolean.remove("since");
        }
        putBoolean.apply();
    }

    public final void c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() > 320) {
            obj = AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(320, obj)).toString();
        }
        int length = obj.length();
        SharedPreferences sharedPreferences = this.b;
        if (length == 0) {
            sharedPreferences.edit().remove("template").apply();
        } else {
            sharedPreferences.edit().putString("template", obj).apply();
        }
    }

    public final String d() {
        String str = null;
        String string = this.b.getString("template", null);
        if (string != null && (!AbstractC2396Xa2.p(string))) {
            str = string;
        }
        return str == null ? "{name} abhi drive kar rahe hain, isliye call nahi utha paye. Free hote hi call back karenge. - Maya (auto reply)" : str;
    }
}
