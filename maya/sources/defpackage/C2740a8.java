package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.security.keystore.KeyGenParameterSpec;
import androidx.security.crypto.MasterKey;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.KeyStore;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONObject;

/* renamed from: a8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2740a8 implements InterfaceC4176fr2 {
    public static volatile long b;
    public static final ExecutorService c = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(2));
    public static final byte[] d;
    public final SharedPreferences a;

    static {
        Charset charset = GC.b;
        "maya-agentic-unlock:grant:v1".getBytes(charset);
        d = "maya-agentic-unlock:clock:v1".getBytes(charset);
    }

    public C2740a8(Context context) {
        this.a = context.getApplicationContext().getSharedPreferences("maya_agentic_unlock", 0);
    }

    public static final SecretKey a(C2740a8 c2740a8) {
        c2740a8.getClass();
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("maya.agentic.unlock.v1", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("maya.agentic.unlock.v1", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE).build());
        return keyGenerator.generateKey();
    }

    public final void b() {
        try {
            this.a.edit().remove("sealed_grant").remove("sealed_clock").commit();
        } catch (Throwable unused) {
        }
    }

    public final void c(C2148Uq2 c2148Uq2) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("f", 1);
        jSONObject.put("a", c2148Uq2.a);
        jSONObject.put("w", c2148Uq2.b);
        jSONObject.put("e", c2148Uq2.c);
        jSONObject.put("b", c2148Uq2.d);
        C4224g3 c4224g3 = new C4224g3(this, d, jSONObject.toString(), 1);
        Object obj = null;
        if (SystemClock.elapsedRealtime() >= b) {
            try {
                try {
                    obj = c.submit(new Z7(c4224g3, 0)).get(4000L, TimeUnit.MILLISECONDS);
                } catch (TimeoutException unused) {
                    b = SystemClock.elapsedRealtime() + 600000;
                    W5.c("AGENTIC unlock vault: the keystore did not answer in 4s - vault treated as unavailable for 10 min, nothing deleted");
                }
            } catch (Exception unused2) {
            }
        }
        String str = (String) obj;
        if (str == null) {
            return;
        }
        try {
            this.a.edit().putString("sealed_clock", str).commit();
        } catch (Throwable unused3) {
        }
    }
}
