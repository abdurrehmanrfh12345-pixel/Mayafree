package defpackage;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class PE2 implements Runnable {
    public static final /* synthetic */ int T = 0;
    public final C8085vU1 N = new Object();
    public final Context O;
    public final C5777mF2 P;
    public final DJ0 Q;
    public final InterfaceC5625le0 R;
    public final C3773eF2 S;

    static {
        C7363sb1.t("WorkForegroundRunnable");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [vU1, java.lang.Object] */
    public PE2(Context context, C5777mF2 c5777mF2, DJ0 dj0, RE2 re2, C3773eF2 c3773eF2) {
        this.O = context;
        this.P = c5777mF2;
        this.Q = dj0;
        this.R = re2;
        this.S = c3773eF2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, Z] */
    @Override // java.lang.Runnable
    public final void run() {
        if (!this.P.q || Build.VERSION.SDK_INT >= 31) {
            this.N.j(null);
            return;
        }
        ?? obj = new Object();
        C3773eF2 c3773eF2 = this.S;
        c3773eF2.d.execute(new RunnableC3154bm2(7, this, obj));
        obj.a(new RunnableC2622Zf0((Object) this, (Object) obj, false, 15), c3773eF2.d);
    }
}
