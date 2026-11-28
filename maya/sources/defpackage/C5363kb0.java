package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import java.security.SecureRandom;
import javax.crypto.Mac;

/* renamed from: kb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5363kb0 extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ QG1 a;
    public final /* synthetic */ InterfaceC0543Ff0 b;

    public C5363kb0(QG1 qg1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = qg1;
        this.b = interfaceC0543Ff0;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        EnumC5112jb0 enumC5112jb0;
        QG1 qg1 = this.a;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
        if (i != 5) {
            if (i == 7 || i == 9) {
                enumC5112jb0 = EnumC5112jb0.P;
            } else if (i != 10) {
                enumC5112jb0 = EnumC5112jb0.R;
            }
            AbstractC4068fQ2.b(qg1, interfaceC0543Ff0, enumC5112jb0);
        }
        enumC5112jb0 = EnumC5112jb0.O;
        AbstractC4068fQ2.b(qg1, interfaceC0543Ff0, enumC5112jb0);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0014 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:25:0x0002, B:27:0x0008, B:6:0x002a, B:21:0x0014), top: B:24:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        Mac mac;
        Object rk1;
        if (authenticationResult != null) {
            try {
                cryptoObject = authenticationResult.getCryptoObject();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (cryptoObject != null) {
                mac = cryptoObject.getMac();
                boolean z = false;
                if (mac == null) {
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    if (mac.doFinal(bArr).length == 32) {
                        z = true;
                    }
                }
                rk1 = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                AbstractC4068fQ2.b(this.a, this.b, !((Boolean) rk1).booleanValue() ? EnumC5112jb0.N : EnumC5112jb0.R);
            }
        }
        mac = null;
        boolean z2 = false;
        if (mac == null) {
        }
        rk1 = Boolean.valueOf(z2);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        AbstractC4068fQ2.b(this.a, this.b, !((Boolean) rk1).booleanValue() ? EnumC5112jb0.N : EnumC5112jb0.R);
    }
}
