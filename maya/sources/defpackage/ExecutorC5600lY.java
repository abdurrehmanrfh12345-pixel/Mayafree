package defpackage;

import java.util.concurrent.Executor;

/* renamed from: lY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC5600lY implements Executor {
    public static volatile ExecutorC5600lY O;
    public final /* synthetic */ int N;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
