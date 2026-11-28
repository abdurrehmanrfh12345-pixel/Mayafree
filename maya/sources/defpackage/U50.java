package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class U50 implements Executor {
    public static volatile U50 P;
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ U50(Handler handler, int i) {
        this.N = i;
        this.O = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                runnable.getClass();
                Handler handler = (Handler) this.O;
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
            case 1:
                ((Handler) this.O).post(runnable);
                return;
            default:
                ((ExecutorService) this.O).execute(runnable);
                return;
        }
    }

    public U50() {
        this.N = 2;
        this.O = Executors.newFixedThreadPool(2, new ThreadFactoryC2321Wi(0));
    }
}
