package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* renamed from: eF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3773eF2 {
    public final ExecutorC3331cU1 a;
    public final W50 b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final ExecutorC1143Kz0 d = new ExecutorC1143Kz0(this);

    public C3773eF2(ExecutorService executorService) {
        ExecutorC3331cU1 executorC3331cU1 = new ExecutorC3331cU1(executorService);
        this.a = executorC3331cU1;
        this.b = new W50(executorC3331cU1);
    }

    public final void a(Runnable runnable) {
        this.a.execute(runnable);
    }
}
