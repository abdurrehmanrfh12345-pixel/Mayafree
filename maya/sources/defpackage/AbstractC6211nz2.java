package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* renamed from: nz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6211nz2 {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("WakeLocks");
    }

    public static final PowerManager.WakeLock a(Context context, String str) {
        PowerManager powerManager = (PowerManager) context.getApplicationContext().getSystemService("power");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, concat);
        synchronized (C6461oz2.a) {
        }
        return newWakeLock;
    }
}
