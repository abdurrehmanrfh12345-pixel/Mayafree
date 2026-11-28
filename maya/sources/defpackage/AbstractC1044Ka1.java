package defpackage;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ka1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1044Ka1 implements Closeable, InterfaceC8786yI0 {
    public static final C4275gF2 R = new C4275gF2("MobileVisionBase", "");
    public final AtomicBoolean N = new AtomicBoolean(false);
    public final C7836uU2 O;
    public final C4804iM1 P;
    public final Executor Q;

    public AbstractC1044Ka1(C7836uU2 c7836uU2, Executor executor) {
        this.O = c7836uU2;
        C4804iM1 c4804iM1 = new C4804iM1(15);
        this.P = c4804iM1;
        this.Q = executor;
        c7836uU2.b.incrementAndGet();
        C2966b13 a = c7836uU2.a(executor, CallableC8792yJ2.a, (C9126ze2) c4804iM1.O);
        C1779Rc1 c1779Rc1 = C1779Rc1.d0;
        a.getClass();
        a.a(AbstractC6135ng2.a, c1779Rc1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @InterfaceC0360Dl1(EnumC5787mI0.ON_DESTROY)
    public synchronized void close() {
        if (this.N.getAndSet(true)) {
            return;
        }
        this.P.v();
        C7836uU2 c7836uU2 = this.O;
        Executor executor = this.Q;
        if (c7836uU2.b.get() <= 0) {
            throw new IllegalStateException();
        }
        c7836uU2.a.j(new RunnableC2622Zf0(24, c7836uU2, new C5885mg2()), executor);
    }
}
