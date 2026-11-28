package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import org.json.JSONObject;

/* renamed from: Bp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0169Bp2 {
    public static volatile C0481Ep2 a = new C0481Ep2();
    public static volatile EnumC0585Fp2 b = EnumC0585Fp2.SERVER;

    public static void a(Context context, JSONObject jSONObject) {
        String str = "server";
        if (jSONObject == null) {
            return;
        }
        C0481Ep2 c = AbstractC4570hQ2.c(jSONObject);
        boolean z = !c.equals(a);
        a = c;
        try {
            context.getApplicationContext().getSharedPreferences("maya_turn_remote", 0).edit().putString("server", AbstractC4570hQ2.b(c).toString()).apply();
        } catch (Throwable unused) {
        }
        if (z) {
            try {
                File file = W5.a;
                C0481Ep2 b2 = b();
                if (b != EnumC0585Fp2.SERVER) {
                    str = "local_" + b.N;
                }
                W5.c("TURN remote " + AbstractC4570hQ2.a(b2, str));
            } catch (Throwable unused2) {
            }
        }
    }

    public static C0481Ep2 b() {
        return (C0481Ep2) b.O.l(a);
    }

    public static void c(Context context) {
        Object rk1;
        int i = 0;
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_turn_remote", 0);
        EnumC0585Fp2 enumC0585Fp2 = null;
        try {
            String string = sharedPreferences.getString("server", null);
            if (string != null) {
                a = AbstractC4570hQ2.c(new JSONObject(string));
            }
        } catch (Throwable unused) {
        }
        EnumC0585Fp2 enumC0585Fp22 = EnumC0585Fp2.SERVER;
        try {
            rk1 = sharedPreferences.getString("local", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        EnumC0585Fp2[] values = EnumC0585Fp2.values();
        int length = values.length;
        while (true) {
            if (i >= length) {
                break;
            }
            EnumC0585Fp2 enumC0585Fp23 = values[i];
            if (TX2.b(enumC0585Fp23.N, str)) {
                enumC0585Fp2 = enumC0585Fp23;
                break;
            }
            i++;
        }
        if (enumC0585Fp2 == null) {
            enumC0585Fp2 = EnumC0585Fp2.SERVER;
        }
        b = enumC0585Fp2;
    }
}
