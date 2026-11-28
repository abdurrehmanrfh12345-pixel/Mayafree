package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: Gx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0718Gx implements Executor {
    public static final ThreadFactoryC2321Wi P = new ThreadFactoryC2321Wi(1);
    public final Object N = new Object();
    public ThreadPoolExecutor O;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public ExecutorC0718Gx() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), P);
        threadPoolExecutor.setRejectedExecutionHandler(new Object());
        this.O = threadPoolExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public final void a(C6402ol c6402ol) {
        ThreadPoolExecutor threadPoolExecutor;
        c6402ol.getClass();
        synchronized (this.N) {
            try {
                if (this.O.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), P);
                    threadPoolExecutor2.setRejectedExecutionHandler(new Object());
                    this.O = threadPoolExecutor2;
                }
                threadPoolExecutor = this.O;
            } catch (Throwable th) {
                throw th;
            }
        }
        int max = Math.max(1, new LinkedHashSet((ArrayList) c6402ol.R).size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.N) {
            this.O.execute(runnable);
        }
    }
}
