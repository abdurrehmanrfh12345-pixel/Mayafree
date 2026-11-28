package defpackage;

import java.util.concurrent.locks.LockSupport;

/* renamed from: Yp, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2557Yp extends M {
    public final Thread Q;
    public final AbstractC8234w50 R;

    public C2557Yp(InterfaceC5580lT interfaceC5580lT, Thread thread, AbstractC8234w50 abstractC8234w50) {
        super(interfaceC5580lT, true);
        this.Q = thread;
        this.R = abstractC8234w50;
    }

    @Override // defpackage.C5004jA0
    public final void u(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.Q;
        if (TX2.b(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
