package com.getmaya.android.applock.voice;

import android.app.Activity;
import android.content.DialogInterface;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import com.getmaya.android.R;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import defpackage.AbstractC8320wQ2;
import defpackage.C0589Fq2;
import defpackage.C2566Yr0;
import defpackage.CX;
import defpackage.EnumC2555Yo1;
import defpackage.ML;
import defpackage.NL;
import defpackage.R0;
import defpackage.RK1;
import defpackage.SK1;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/getmaya/android/applock/voice/OwnerFingerprintActivity;", "Landroid/app/Activity;", "<init>", "()V", "Yr0", "Yo1", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class OwnerFingerprintActivity extends Activity {
    public static final C2566Yr0 O = new Object();
    public static volatile ML P;
    public static volatile ML Q;
    public static volatile WeakReference R;
    public CancellationSignal N;

    public final void a(EnumC2555Yo1 enumC2555Yo1) {
        ML ml = P;
        if (ml != null) {
            ((NL) ml).h0(enumC2555Yo1);
        }
        if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [Uo1] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object rk1;
        BiometricPrompt.Builder title;
        BiometricPrompt.Builder subtitle;
        Executor mainExecutor;
        BiometricPrompt.Builder negativeButton;
        BiometricPrompt.Builder confirmationRequired;
        BiometricPrompt build;
        Executor mainExecutor2;
        super.onCreate(bundle);
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            setShowWhenLocked(true);
        }
        R = new WeakReference(this);
        EnumC2555Yo1 enumC2555Yo1 = EnumC2555Yo1.UNAVAILABLE;
        if (i < 29) {
            a(enumC2555Yo1);
            return;
        }
        try {
            R0.s();
            title = R0.g(this).setTitle(AbstractC8320wQ2.h(this, R.string.system_lockvoice_finger_title, new Object[0]));
            subtitle = title.setSubtitle(AbstractC8320wQ2.h(this, R.string.system_lockvoice_finger_subtitle, new Object[0]));
            String h = AbstractC8320wQ2.h(this, R.string.system_lockvoice_finger_cancel, new Object[0]);
            mainExecutor = getMainExecutor();
            negativeButton = subtitle.setNegativeButton(h, mainExecutor, new DialogInterface.OnClickListener() { // from class: Uo1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    C2566Yr0 c2566Yr0 = OwnerFingerprintActivity.O;
                    OwnerFingerprintActivity.this.a(EnumC2555Yo1.CANCELLED);
                }
            });
            confirmationRequired = negativeButton.setConfirmationRequired(false);
            if (i >= 30) {
                confirmationRequired.setAllowedAuthenticators(15);
            }
            CancellationSignal cancellationSignal = new CancellationSignal();
            this.N = cancellationSignal;
            build = confirmationRequired.build();
            mainExecutor2 = getMainExecutor();
            build.authenticate(cancellationSignal, mainExecutor2, new CX(this, 1));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            a(enumC2555Yo1);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            CancellationSignal cancellationSignal = this.N;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
            }
        } catch (Throwable unused) {
        }
        ML ml = P;
        if (ml != null) {
            ((NL) ml).h0(EnumC2555Yo1.CANCELLED);
        }
        WeakReference weakReference = R;
        if ((weakReference != null ? (OwnerFingerprintActivity) weakReference.get() : null) == this) {
            R = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        ML ml = Q;
        if (ml != null) {
            ((NL) ml).h0(C0589Fq2.a);
        }
    }
}
