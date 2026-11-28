package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* renamed from: Lh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1177Lh2 {
    public static final M92 a;
    public static final M92 b;
    public static final M92 c;
    public static final M92 d;
    public static volatile boolean e;

    static {
        Boolean bool = Boolean.TRUE;
        M92 b2 = AbstractC8066vP2.b(bool);
        a = b2;
        M92 b3 = AbstractC8066vP2.b(bool);
        b = b3;
        c = b2;
        d = b3;
    }

    public static boolean a() {
        return ((Boolean) a.getValue()).booleanValue() && ((Boolean) b.getValue()).booleanValue();
    }

    public static void b(Context context) {
        Object rk1;
        Object rk12;
        if (e) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_terminal", 0);
        M92 m92 = a;
        try {
            rk1 = Boolean.valueOf(sharedPreferences.getBoolean("user_on", true));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Boolean bool = Boolean.TRUE;
        if (rk1 instanceof RK1) {
            rk1 = bool;
        }
        m92.getClass();
        m92.j(null, rk1);
        M92 m922 = b;
        try {
            rk12 = Boolean.valueOf(sharedPreferences.getBoolean("server_on", true));
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Boolean bool2 = Boolean.TRUE;
        if (rk12 instanceof RK1) {
            rk12 = bool2;
        }
        m922.getClass();
        m922.j(null, rk12);
        e = true;
    }

    public static void c(Context context, boolean z) {
        M92 m92 = a;
        if (((Boolean) m92.getValue()).booleanValue() == z) {
            return;
        }
        Boolean valueOf = Boolean.valueOf(z);
        m92.getClass();
        m92.j(null, valueOf);
        try {
            context.getApplicationContext().getSharedPreferences("maya_terminal", 0).edit().putBoolean("user_on", z).apply();
        } catch (Throwable unused) {
        }
        File file = W5.a;
        W5.c("TERMINAL switch user=".concat(z ? "on" : "off"));
        if (z) {
            return;
        }
        C6139nh2 c6139nh2 = C6139nh2.a;
        C6139nh2.s(context);
    }
}
