package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: Xf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2414Xf0 implements InterfaceFutureC8790yJ0 {
    public final InterfaceFutureC8790yJ0 N;
    public C2165Uv O;

    public C2414Xf0(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        interfaceFutureC8790yJ0.getClass();
        this.N = interfaceFutureC8790yJ0;
    }

    public static C2414Xf0 b(InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0) {
        return interfaceFutureC8790yJ0 instanceof C2414Xf0 ? (C2414Xf0) interfaceFutureC8790yJ0 : new C2414Xf0(interfaceFutureC8790yJ0);
    }

    @Override // defpackage.InterfaceFutureC8790yJ0
    public final void a(Runnable runnable, Executor executor) {
        this.N.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.N.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.N.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.N.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.N.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return this.N.get(j, timeUnit);
    }

    public C2414Xf0() {
        this.N = AbstractC4853iY2.b(new C4804iM1(this, 27));
    }
}
