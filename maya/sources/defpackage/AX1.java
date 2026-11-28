package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AX1 {
    public static final List a = TK.m("user_name", "user_phone", "user_gender", "license_key");
    public static final List b = Collections.singletonList("license_last_verified");

    public static void a(Context context, String str, String str2) {
        try {
            SharedPreferences.Editor edit = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).edit();
            if (str2 != null && str2.length() != 0) {
                edit.putString(str, str2);
                edit.apply();
            }
            edit.remove(str);
            edit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context) {
        Object rk1;
        try {
            rk1 = context.getApplicationContext().getSharedPreferences("maya_settings_shadow", 0).getString("license_key", null);
            if (rk1 == null) {
                rk1 = "";
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? "" : rk1);
    }
}
