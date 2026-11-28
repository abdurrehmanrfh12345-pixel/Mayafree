package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: cU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC3331cU1 implements Executor {
    public final /* synthetic */ int N;
    public final Executor O;
    public final Object P;
    public Object Q;
    public final Object R;

    public /* synthetic */ ExecutorC3331cU1(Executor executor, C9126ze2 c9126ze2, C4804iM1 c4804iM1, C5885mg2 c5885mg2) {
        this.N = 1;
        this.O = executor;
        this.P = c9126ze2;
        this.Q = c4804iM1;
        this.R = c5885mg2;
    }

    public void a() {
        Runnable runnable = (Runnable) ((ArrayDeque) this.P).poll();
        this.Q = runnable;
        if (runnable != null) {
            this.O.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                synchronized (this.R) {
                    try {
                        ((ArrayDeque) this.P).add(new RunnableC2622Zf0(12, this, runnable));
                        if (((Runnable) this.Q) == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                try {
                    this.O.execute(runnable);
                    return;
                } catch (RuntimeException e) {
                    if (((C2966b13) ((C9126ze2) this.P).O).e()) {
                        ((C4804iM1) this.Q).v();
                    } else {
                        ((C5885mg2) this.R).a.g(e);
                    }
                    throw e;
                }
        }
    }

    public ExecutorC3331cU1(ExecutorService executorService) {
        this.N = 0;
        this.O = executorService;
        this.P = new ArrayDeque();
        this.R = new Object();
    }
}
