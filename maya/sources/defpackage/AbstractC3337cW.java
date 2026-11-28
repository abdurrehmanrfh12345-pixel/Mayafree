package defpackage;

import android.os.Handler;
import android.os.Looper;

/* renamed from: cW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3337cW {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static boolean c(Handler handler, RunnableC0618Fy runnableC0618Fy) {
        return handler.postDelayed(runnableC0618Fy, "retry_token", 500L);
    }
}
