package defpackage;

import java.util.concurrent.Executor;

/* renamed from: Uh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ExecutorC2109Uh implements Executor {
    public final /* synthetic */ int N;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.N) {
            case 0:
                C2213Vh.m().b.c.execute(runnable);
                return;
            default:
                runnable.run();
                return;
        }
    }
}
