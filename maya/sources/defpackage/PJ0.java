package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class PJ0 implements InterfaceC4139fi1 {
    public final AtomicBoolean N = new AtomicBoolean(true);
    public final InterfaceC3638di1 O;
    public final Executor P;

    public PJ0(Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        this.P = executor;
        this.O = interfaceC3638di1;
    }

    @Override // defpackage.InterfaceC4139fi1
    public final void n(Object obj) {
        this.P.execute(new RunnableC4731i40(10, this, (QJ0) obj));
    }
}
