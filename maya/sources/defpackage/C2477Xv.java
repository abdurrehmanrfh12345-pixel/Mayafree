package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Xv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2477Xv implements InterfaceFutureC8790yJ0 {
    public final WeakReference N;
    public final C2373Wv O = new C2373Wv(this);

    public C2477Xv(C2165Uv c2165Uv) {
        this.N = new WeakReference(c2165Uv);
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        this.O.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C2165Uv c2165Uv = (C2165Uv) this.N.get();
        boolean cancel = this.O.cancel(z);
        if (cancel && c2165Uv != null) {
            c2165Uv.a = null;
            c2165Uv.b = null;
            c2165Uv.c.i(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.O.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.O.N instanceof C6213o0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.O.isDone();
    }

    public final String toString() {
        return this.O.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.O.get(j, timeUnit);
    }
}
