package defpackage;

import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class LV extends V50 implements Executor {
    public static final LV O = new AbstractC5830mT();
    public static final AbstractC5830mT P;

    /* JADX WARN: Type inference failed for: r0v0, types: [mT, LV] */
    static {
        C0901Iq2 c0901Iq2 = C0901Iq2.O;
        int i = AbstractC2100Ue2.a;
        if (64 >= i) {
            i = 64;
        }
        P = c0901Iq2.v0(AbstractC3539dJ2.e(i, 0, 0, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        s0(F30.N, runnable);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        P.s0(interfaceC5580lT, runnable);
    }

    @Override // defpackage.AbstractC5830mT
    public final void t0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        P.t0(interfaceC5580lT, runnable);
    }

    @Override // defpackage.AbstractC5830mT
    public final String toString() {
        return "Dispatchers.IO";
    }
}
