package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* renamed from: tF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7526tF2 {
    static {
        C7363sb1.t("WorkerFactory");
    }

    public static DJ0 a(Context context, String str, WorkerParameters workerParameters) {
        Class cls;
        DJ0 dj0 = null;
        try {
            cls = Class.forName(str).asSubclass(DJ0.class);
        } catch (Throwable unused) {
            C7363sb1.m().getClass();
            cls = null;
        }
        if (cls != null) {
            try {
                dj0 = (DJ0) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
            } catch (Throwable unused2) {
                C7363sb1.m().getClass();
            }
        }
        if (dj0 == null || !dj0.Q) {
            return dj0;
        }
        throw new IllegalStateException(AT0.i("WorkerFactory (", C7526tF2.class.getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
