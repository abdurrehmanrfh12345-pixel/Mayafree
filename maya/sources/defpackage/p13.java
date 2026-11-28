package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class p13 {
    public static WV2 a;

    public static Context a(Context context) {
        String b;
        Context applicationContext = context.getApplicationContext();
        return (Build.VERSION.SDK_INT < 30 || (b = BS.b(context)) == null) ? applicationContext : BS.a(applicationContext, b);
    }

    public static Application b(Context context) {
        String b;
        Context a2 = a(context);
        while (a2 instanceof ContextWrapper) {
            if (a2 instanceof Application) {
                return (Application) a2;
            }
            ContextWrapper contextWrapper = (ContextWrapper) a2;
            Context baseContext = contextWrapper.getBaseContext();
            a2 = (Build.VERSION.SDK_INT < 30 || (b = BS.b(contextWrapper)) == null) ? baseContext : BS.a(baseContext, b);
        }
        return null;
    }

    public static boolean c(Context context) {
        Object rk1;
        try {
            rk1 = Settings.Secure.getString(context.getContentResolver(), "voice_interaction_service");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str == null) {
            return false;
        }
        return AbstractC1564Pa2.l0(str, '/', str).equals(context.getPackageName());
    }

    public static boolean d(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "assistant");
        if (string == null) {
            return false;
        }
        return AbstractC1564Pa2.l0(string, '/', string).equals(context.getPackageName());
    }

    public static void e(Context context) {
        Iterator it = TK.m(new Intent("android.settings.VOICE_INPUT_SETTINGS"), new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"), new Intent("android.settings.SETTINGS")).iterator();
        while (it.hasNext()) {
            try {
                context.startActivity(((Intent) it.next()).addFlags(268435456));
                return;
            } catch (Exception unused) {
            }
        }
    }

    public static final String f(int i, int i2, Object[] objArr, TO to) {
        return IX2.a(to).getQuantityString(i, i2, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String g(int i, TO to) {
        return IX2.a(to).getString(i);
    }

    public static final String h(int i, Object[] objArr, TO to) {
        return IX2.a(to).getString(i, Arrays.copyOf(objArr, objArr.length));
    }

    public static synchronized C5221k13 i(String str) {
        C5221k13 c5221k13;
        synchronized (p13.class) {
            byte b = (byte) (((byte) (0 | 1)) | 2);
            if (b != 3) {
                StringBuilder sb = new StringBuilder();
                if ((b & 1) == 0) {
                    sb.append(" enableFirelog");
                }
                if ((b & 2) == 0) {
                    sb.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            C3968f13 c3968f13 = new C3968f13(str, 1, true);
            synchronized (p13.class) {
                try {
                    if (a == null) {
                        a = new WV2(2);
                    }
                    c5221k13 = (C5221k13) a.q(c3968f13);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c5221k13;
        }
        return c5221k13;
    }
}
