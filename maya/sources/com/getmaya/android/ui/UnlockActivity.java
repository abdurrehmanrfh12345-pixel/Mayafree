package com.getmaya.android.ui;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import defpackage.C4625he1;
import defpackage.C5435kt0;
import defpackage.C6425oq2;
import defpackage.KeyguardManagerKeyguardDismissCallbackC1732Qq2;
import defpackage.ML;
import defpackage.NL;
import defpackage.SN2;
import defpackage.W5;
import defpackage.WB1;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/getmaya/android/ui/UnlockActivity;", "Landroid/app/Activity;", "<init>", "()V", "kt0", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class UnlockActivity extends Activity {
    public static volatile ML P;
    public static volatile boolean R;
    public ML N;
    public static final C5435kt0 O = new C5435kt0(17);
    public static final C4625he1 Q = SN2.a();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str) {
        boolean z;
        ML ml;
        KeyguardManager keyguardManager;
        if (isFinishing()) {
            return;
        }
        try {
            Object systemService = getSystemService("keyguard");
            keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        } catch (Exception unused) {
        }
        if (keyguardManager != null) {
            if (keyguardManager.isKeyguardLocked()) {
                z = true;
                boolean z2 = true ^ z;
                File file = W5.a;
                W5.c("UNLOCK result=" + z2 + " (" + str + ")");
                ml = this.N;
                if (ml != null) {
                    ((NL) ml).h0(Boolean.valueOf(z2));
                }
                if (P == this.N) {
                    P = null;
                }
                finish();
                overridePendingTransition(0, 0);
            }
        }
        z = false;
        boolean z22 = true ^ z;
        File file2 = W5.a;
        W5.c("UNLOCK result=" + z22 + " (" + str + ")");
        ml = this.N;
        if (ml != null) {
        }
        if (P == this.N) {
        }
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(C6425oq2.i(context));
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.N = P;
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        }
        getWindow().addFlags(2621568);
        try {
            PowerManager powerManager = (PowerManager) getSystemService("power");
            if (!powerManager.isInteractive()) {
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(805306394, "maya:unlock");
                newWakeLock.acquire(10000L);
                newWakeLock.release();
            }
        } catch (Throwable unused) {
        }
        Object systemService = getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager == null || !keyguardManager.isKeyguardLocked()) {
            a("already unlocked");
            return;
        }
        boolean z = R;
        File file = W5.a;
        W5.c("UNLOCK requested (secure=" + keyguardManager.isDeviceSecure() + ", standAside=" + z + ")");
        keyguardManager.requestDismissKeyguard(this, new KeyguardManagerKeyguardDismissCallbackC1732Qq2(this));
        if (z) {
            getWindow().getDecorView().postDelayed(new WB1(this, 16), 600L);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        boolean z = false;
        try {
            Object systemService = getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager != null) {
                if (keyguardManager.isKeyguardLocked()) {
                    z = true;
                }
            }
        } catch (Exception unused) {
        }
        boolean z2 = true ^ z;
        ML ml = this.N;
        if (ml != null) {
            ((NL) ml).h0(Boolean.valueOf(z2));
        }
        if (P == this.N) {
            P = null;
        }
        super.onDestroy();
    }
}
