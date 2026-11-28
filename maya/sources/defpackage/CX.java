package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;

/* loaded from: classes.dex */
public final class CX extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ CX(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public final void onAuthenticationError(int i, CharSequence charSequence) {
        BX bx;
        EnumC2555Yo1 enumC2555Yo1;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) ((J92) obj).getValue();
                if (i != 5) {
                    if (i == 7 || i == 9) {
                        bx = BX.P;
                    } else if (i != 10) {
                        bx = BX.Q;
                    }
                    interfaceC0543Ff0.l(bx);
                    return;
                }
                bx = BX.O;
                interfaceC0543Ff0.l(bx);
                return;
            default:
                OwnerFingerprintActivity ownerFingerprintActivity = (OwnerFingerprintActivity) obj;
                if (i != 5) {
                    if (i == 7 || i == 9) {
                        enumC2555Yo1 = EnumC2555Yo1.FAILED;
                    } else if (i != 10) {
                        enumC2555Yo1 = EnumC2555Yo1.UNAVAILABLE;
                    }
                    C2566Yr0 c2566Yr0 = OwnerFingerprintActivity.O;
                    ownerFingerprintActivity.a(enumC2555Yo1);
                    return;
                }
                enumC2555Yo1 = EnumC2555Yo1.CANCELLED;
                C2566Yr0 c2566Yr02 = OwnerFingerprintActivity.O;
                ownerFingerprintActivity.a(enumC2555Yo1);
                return;
        }
    }

    public final void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((InterfaceC0543Ff0) ((J92) obj).getValue()).l(BX.N);
                return;
            default:
                EnumC2555Yo1 enumC2555Yo1 = EnumC2555Yo1.PASSED;
                C2566Yr0 c2566Yr0 = OwnerFingerprintActivity.O;
                ((OwnerFingerprintActivity) obj).a(enumC2555Yo1);
                return;
        }
    }
}
