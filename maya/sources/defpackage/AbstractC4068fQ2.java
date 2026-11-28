package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.security.KeyStore;
import java.util.concurrent.Executor;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

/* renamed from: fQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4068fQ2 {
    public static final Object a = new Object();
    public static boolean b;
    public static int c;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r3v5, types: [eb0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, String str, String str2, String str3, final InterfaceC0543Ff0 interfaceC0543Ff0) {
        Object obj;
        Object rk1;
        BiometricPrompt.Builder title;
        BiometricPrompt.Builder subtitle;
        Executor mainExecutor;
        BiometricPrompt.Builder negativeButton;
        BiometricPrompt build;
        Executor mainExecutor2;
        SecretKey g;
        C4361gb0 c4361gb0 = C4361gb0.a;
        int i = Build.VERSION.SDK_INT;
        EnumC5112jb0 enumC5112jb0 = EnumC5112jb0.R;
        if (i < 28) {
            interfaceC0543Ff0.l(enumC5112jb0);
            return;
        }
        C4612hb0 c4612hb0 = C4612hb0.a;
        try {
            g = g();
        } catch (KeyPermanentlyInvalidatedException unused) {
            obj = c4361gb0;
        } catch (Exception unused2) {
        }
        if (g != null) {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(g);
            obj = new C4863ib0(mac);
            if (obj instanceof C4863ib0) {
                if (obj.equals(c4361gb0)) {
                    interfaceC0543Ff0.l(EnumC5112jb0.Q);
                    return;
                } else {
                    if (!obj.equals(c4612hb0)) {
                        throw new RuntimeException();
                    }
                    interfaceC0543Ff0.l(enumC5112jb0);
                    return;
                }
            }
            Mac mac2 = ((C4863ib0) obj).a;
            final ?? obj2 = new Object();
            try {
                R0.s();
                title = R0.g(context).setTitle(str);
                subtitle = title.setSubtitle(str2);
                mainExecutor = context.getMainExecutor();
                negativeButton = subtitle.setNegativeButton(str3, mainExecutor, new DialogInterface.OnClickListener() { // from class: eb0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        AbstractC4068fQ2.b(QG1.this, interfaceC0543Ff0, EnumC5112jb0.O);
                    }
                });
                if (Build.VERSION.SDK_INT >= 30) {
                    negativeButton.setAllowedAuthenticators(15);
                }
                build = negativeButton.build();
                R0.C();
                BiometricPrompt.CryptoObject k = R0.k(mac2);
                CancellationSignal cancellationSignal = new CancellationSignal();
                mainExecutor2 = context.getMainExecutor();
                build.authenticate(k, cancellationSignal, mainExecutor2, new C5363kb0(obj2, interfaceC0543Ff0));
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (SK1.a(rk1) != null) {
                b(obj2, interfaceC0543Ff0, enumC5112jb0);
                return;
            }
            return;
        }
        obj = c4612hb0;
        if (obj instanceof C4863ib0) {
        }
    }

    public static final void b(QG1 qg1, InterfaceC0543Ff0 interfaceC0543Ff0, EnumC5112jb0 enumC5112jb0) {
        if (qg1.N) {
            return;
        }
        qg1.N = true;
        interfaceC0543Ff0.l(enumC5112jb0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Type inference failed for: r2v2, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC4110fb0 c(Context context) {
        EnumC4110fb0 enumC4110fb0;
        FingerprintManager fingerprintManager;
        int canAuthenticate;
        int canAuthenticate2;
        int i = Build.VERSION.SDK_INT;
        EnumC4110fb0 enumC4110fb02 = EnumC4110fb0.P;
        if (i < 28) {
            return enumC4110fb02;
        }
        EnumC4110fb0 enumC4110fb03 = EnumC4110fb0.N;
        EnumC4110fb0 enumC4110fb04 = EnumC4110fb0.O;
        if (i >= 30) {
            BiometricManager e = AbstractC2963b10.e(context.getSystemService(AbstractC2963b10.f()));
            if (e == null) {
                return enumC4110fb02;
            }
            canAuthenticate2 = e.canAuthenticate(15);
            return canAuthenticate2 != 0 ? canAuthenticate2 != 11 ? enumC4110fb02 : enumC4110fb04 : enumC4110fb03;
        }
        if (i >= 29) {
            BiometricManager e2 = AbstractC2963b10.e(context.getSystemService(AbstractC2963b10.f()));
            if (e2 == null) {
                return enumC4110fb02;
            }
            canAuthenticate = e2.canAuthenticate();
            return canAuthenticate != 0 ? canAuthenticate != 11 ? enumC4110fb02 : enumC4110fb04 : enumC4110fb03;
        }
        try {
            fingerprintManager = (FingerprintManager) context.getSystemService(FingerprintManager.class);
        } catch (Throwable th) {
            enumC4110fb0 = new RK1(th);
        }
        if (fingerprintManager != null && fingerprintManager.isHardwareDetected()) {
            enumC4110fb0 = enumC4110fb03;
            if (!fingerprintManager.hasEnrolledFingerprints()) {
                enumC4110fb0 = enumC4110fb04;
            }
            if (!(enumC4110fb0 instanceof RK1)) {
                enumC4110fb02 = enumC4110fb0;
            }
            return enumC4110fb02;
        }
        enumC4110fb0 = enumC4110fb02;
        if (!(enumC4110fb0 instanceof RK1)) {
        }
        return enumC4110fb02;
    }

    public static boolean d() {
        Object rk1;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry("maya_applock_finger_v1");
        } catch (Throwable unused) {
        }
        try {
            KeyGenParameterSpec.Builder invalidatedByBiometricEnrollment = new KeyGenParameterSpec.Builder("maya_applock_finger_v1", 4).setUserAuthenticationRequired(true).setInvalidatedByBiometricEnrollment(true);
            if (Build.VERSION.SDK_INT >= 30) {
                invalidatedByBiometricEnrollment.setUserAuthenticationParameters(0, 2);
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore");
            keyGenerator.init(invalidatedByBiometricEnrollment.build());
            keyGenerator.generateKey();
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a2 = SK1.a(rk1);
        if (a2 != null) {
            File file = W5.a;
            W5.c("APPLOCK finger key failed ".concat(a2.getClass().getSimpleName()));
        }
        Boolean bool = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = bool;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static void e(float[] fArr, int i) {
        float sqrt = (3.0f - ((float) Math.sqrt(5.0f))) * 3.1415927f;
        for (int i2 = 0; i2 < i; i2++) {
            float f = i2;
            float sqrt2 = (float) Math.sqrt(BU2.e(1.0f - (r3 * r3), 0.0f));
            int i3 = i2 * 3;
            double d = f * sqrt;
            fArr[i3] = ((float) Math.cos(d)) * sqrt2;
            fArr[i3 + 1] = 1.0f - ((f / (i - 1.0f)) * 2.0f);
            fArr[i3 + 2] = ((float) Math.sin(d)) * sqrt2;
        }
    }

    public static float f(int i, int i2) {
        int i3 = (i2 * 668265263) + (i * 374761393);
        int i4 = ((i3 >>> 13) ^ i3) * 1274126177;
        return ((i4 ^ (i4 >>> 16)) & Reader.READ_DONE) / 2.1474836E9f;
    }

    public static SecretKey g() {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry("maya_applock_finger_v1", null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry.getSecretKey();
        }
        return null;
    }

    public static float h(float f, float f2, float f3, float f4, float f5, float f6, float f7, float[] fArr) {
        float f8 = (f3 * f4) + (f * f5);
        float f9 = (f3 * f5) + ((-f) * f4);
        float f10 = (f2 * f7) - (f9 * f6);
        float f11 = (f9 * f7) + (f2 * f6);
        fArr[0] = f8;
        fArr[1] = f10;
        return f11;
    }

    public static final C1727Qp1 i(Object obj, Object obj2) {
        return new C1727Qp1(obj, obj2);
    }
}
