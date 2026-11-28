package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: on0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC6411on0 implements Executor {
    public static volatile ExecutorC6411on0 P;
    public final /* synthetic */ int N;
    public final Object O;

    public ExecutorC6411on0(ExecutorService executorService) {
        this.N = 1;
        this.O = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                ((ExecutorService) this.O).execute(runnable);
                return;
            case 1:
                ((Executor) this.O).execute(new YM1(runnable, 0));
                return;
            default:
                ((ZH2) this.O).post(runnable);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public ExecutorC6411on0(int i) {
        this.N = i;
        switch (i) {
            case 2:
                Handler handler = new Handler(Looper.getMainLooper());
                Looper.getMainLooper();
                this.O = handler;
                return;
            default:
                this.O = Executors.newSingleThreadExecutor(new Object());
                return;
        }
    }
}
