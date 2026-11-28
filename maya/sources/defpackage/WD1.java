package defpackage;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: classes.dex */
public final class WD1 {
    public final Context a;
    public PowerManager.WakeLock b;

    public WD1(Context context) {
        this.a = context;
    }

    public final void a() {
        Object rk1;
        PowerManager.WakeLock wakeLock = this.b;
        this.b = null;
        if (wakeLock != null) {
            try {
                if (wakeLock.isHeld()) {
                    wakeLock.release();
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
        }
        rk1 = C0589Fq2.a;
        SK1.a(rk1);
    }
}
