package defpackage;

import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import javax.crypto.Mac;

/* loaded from: classes.dex */
public abstract /* synthetic */ class R0 {
    public static /* synthetic */ void C() {
    }

    public static /* synthetic */ BiometricPrompt.Builder g(Context context) {
        return new BiometricPrompt.Builder(context);
    }

    public static /* synthetic */ BiometricPrompt.CryptoObject k(Mac mac) {
        return new BiometricPrompt.CryptoObject(mac);
    }

    public static /* synthetic */ void s() {
    }
}
