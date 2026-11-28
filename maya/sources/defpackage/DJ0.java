package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* loaded from: classes.dex */
public abstract class DJ0 {
    public final Context N;
    public final WorkerParameters O;
    public volatile int P = -256;
    public boolean Q;

    public DJ0(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.N = context;
        this.O = workerParameters;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [vU1, java.lang.Object, yJ0] */
    public InterfaceFutureC8790yJ0 a() {
        ?? obj = new Object();
        obj.k(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return obj;
    }

    public void c() {
    }

    public abstract C8085vU1 d();

    public final void e(int i) {
        this.P = i;
        c();
    }
}
