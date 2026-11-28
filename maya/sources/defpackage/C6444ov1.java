package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyStore;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* renamed from: ov1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6444ov1 {
    public static final C4625he1 a = SN2.a();

    public static final N2 a() {
        SecretKey c;
        Object rk1;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("maya_applock_pepper_v1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        SecretKey secretKey = secretKeyEntry != null ? secretKeyEntry.getSecretKey() : null;
        if (secretKey == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                try {
                    rk1 = c(true);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (SK1.a(rk1) != null) {
                    rk1 = c(false);
                }
                c = (SecretKey) rk1;
            } else {
                c = c(false);
            }
            secretKey = c;
        }
        return new N2(secretKey, 19);
    }

    public static long b(Context context) {
        Object rk1;
        try {
            rk1 = Long.valueOf(Settings.Global.getInt(context.getContentResolver(), "boot_count"));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = -1L;
        }
        return ((Number) rk1).longValue();
    }

    public static final SecretKey c(boolean z) {
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("maya_applock_pepper_v1", 4);
        if (z && Build.VERSION.SDK_INT >= 28) {
            builder.setIsStrongBoxBacked(true);
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
        keyGenerator.init(builder.build());
        return keyGenerator.generateKey();
    }

    public static SharedPreferences d(Context context) {
        return C2313Wg.b.s(context).a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r12.length == 32) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2371Wu1 e(Context context) {
        Object rk1;
        Object obj;
        String string = d(context).getString("pin_record", null);
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (string == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(string);
        int i = jSONObject.getInt("v");
        byte[] decode = Base64.getDecoder().decode(jSONObject.getString("salt"));
        int i2 = jSONObject.getInt("it");
        byte[] decode2 = Base64.getDecoder().decode(jSONObject.getString("ver"));
        C3160bo0 c3160bo0 = EnumC2163Uu1.O;
        String optString = jSONObject.optString("kind");
        c3160bo0.getClass();
        Iterator it = EnumC2163Uu1.S.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((EnumC2163Uu1) obj).N, optString)) {
                break;
            }
        }
        EnumC2163Uu1 enumC2163Uu1 = (EnumC2163Uu1) obj;
        rk1 = new C2371Wu1(i, decode, i2, decode2, enumC2163Uu1 == null ? EnumC2163Uu1.P : enumC2163Uu1, jSONObject.optInt("len"));
        if (i == 1 && decode.length == 16 && i2 >= 100000) {
        }
        rk1 = null;
        return (C2371Wu1) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7693tv1 f(Context context) {
        Object rk1;
        C7693tv1 c7693tv1;
        C7693tv1 c7693tv12;
        String string = d(context).getString("pin_waits", null);
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (string == null) {
            c7693tv1 = new C7693tv1();
            List list = AbstractC7943uv1.a;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long b = b(context);
            long j = c7693tv1.b;
            c7693tv12 = (j > 0 || (c7693tv1.e == b && elapsedRealtime >= c7693tv1.d)) ? c7693tv1 : new C7693tv1(c7693tv1.a, j, c7693tv1.c, elapsedRealtime, b);
            if (!c7693tv12.equals(c7693tv1)) {
                d(context).edit().putString("pin_waits", c7693tv12.a()).commit();
            }
            return c7693tv12;
        }
        JSONObject jSONObject = new JSONObject(string);
        rk1 = new C7693tv1(jSONObject.optInt("f"), jSONObject.optLong("w"), jSONObject.optLong("sw"), jSONObject.optLong("se"), jSONObject.optLong("b"));
        Object c7693tv13 = new C7693tv1();
        if (rk1 instanceof RK1) {
            rk1 = c7693tv13;
        }
        c7693tv1 = (C7693tv1) rk1;
        List list2 = AbstractC7943uv1.a;
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        long b2 = b(context);
        long j2 = c7693tv1.b;
        if (j2 > 0) {
        }
        if (!c7693tv12.equals(c7693tv1)) {
        }
        return c7693tv12;
    }
}
