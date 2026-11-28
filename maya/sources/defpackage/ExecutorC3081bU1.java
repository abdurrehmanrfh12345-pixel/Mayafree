package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: bU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC3081bU1 implements Executor {
    public final Executor O;
    public final ArrayDeque N = new ArrayDeque();
    public final RunnableC3353ca P = new RunnableC3353ca(this, 11);
    public int Q = 1;
    public long R = 0;

    public ExecutorC3081bU1(Executor executor) {
        executor.getClass();
        this.O = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.N) {
            int i = this.Q;
            if (i != 4 && i != 3) {
                long j = this.R;
                YM1 ym1 = new YM1(runnable, 1);
                this.N.add(ym1);
                this.Q = 2;
                try {
                    this.O.execute(this.P);
                    if (this.Q != 2) {
                        return;
                    }
                    synchronized (this.N) {
                        try {
                            if (this.R == j && this.Q == 2) {
                                this.Q = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.N) {
                        try {
                            int i2 = this.Q;
                            boolean z = true;
                            if ((i2 != 1 && i2 != 2) || !this.N.removeLastOccurrence(ym1)) {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.N.add(runnable);
        }
    }
}
