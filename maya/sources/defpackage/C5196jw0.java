package defpackage;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: jw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5196jw0 implements InterfaceFutureC8790yJ0 {
    public static final C5196jw0 P = new C5196jw0(null, 0);
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C5196jw0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException unused) {
            runnable.toString();
            executor.toString();
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        switch (this.N) {
            case 0:
                return this.O;
            default:
                throw new ExecutionException((Throwable) this.O);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        switch (this.N) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.O + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.O) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
