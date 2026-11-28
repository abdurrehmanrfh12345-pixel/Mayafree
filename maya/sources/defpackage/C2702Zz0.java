package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Zz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2702Zz0 implements InterfaceFutureC8790yJ0 {
    public final C8085vU1 N = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [vU1, java.lang.Object] */
    public C2702Zz0(C2494Xz0 c2494Xz0) {
        c2494Xz0.V(new C2893ak0(this, 9));
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        this.N.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.N.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.N.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.N.N instanceof Q;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.N.isDone();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.N.get(j, timeUnit);
    }
}
