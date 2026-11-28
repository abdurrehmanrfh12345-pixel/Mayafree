package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
public abstract class WZ2 {
    public static C1854Rv0 a;

    public static boolean a(Context context) {
        return d(context) && !c(context);
    }

    public static C1727Qp1 b(int i) {
        if (1 > i || i >= 101) {
            return null;
        }
        int i2 = i - 1;
        int i3 = i2 / 10;
        int i4 = i2 % 10;
        if (i3 % 2 != 0) {
            i4 = 9 - i4;
        }
        return new C1727Qp1(Integer.valueOf(i4), Integer.valueOf(i3));
    }

    public static boolean c(Context context) {
        try {
            Object systemService = context.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager != null) {
                return keyguardManager.isKeyguardLocked();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean d(Context context) {
        try {
            Object systemService = context.getSystemService("power");
            PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
            if (powerManager != null) {
                if (powerManager.isInteractive()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean e(Context context) {
        try {
            Object systemService = context.getSystemService("keyguard");
            KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
            if (keyguardManager != null) {
                return keyguardManager.isDeviceSecure();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
