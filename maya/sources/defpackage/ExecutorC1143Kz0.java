package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: Kz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC1143Kz0 implements Executor {
    public static volatile ExecutorC1143Kz0 P;
    public final /* synthetic */ int N;
    public final Object O;

    public ExecutorC1143Kz0() {
        this.N = 0;
        this.O = Executors.newFixedThreadPool(2, new ThreadFactoryC2321Wi(3));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                ((ExecutorService) this.O).execute(runnable);
                return;
            default:
                ((C3773eF2) this.O).c.post(runnable);
                return;
        }
    }

    public ExecutorC1143Kz0(C3773eF2 c3773eF2) {
        this.N = 1;
        this.O = c3773eF2;
    }
}
