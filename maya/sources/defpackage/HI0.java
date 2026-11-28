package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public final class HI0 extends AbstractC5830mT implements InterfaceC6842qW {
    public static final /* synthetic */ AtomicIntegerFieldUpdater T = AtomicIntegerFieldUpdater.newUpdater(HI0.class, "runningWorkers$volatile");
    public final AbstractC5830mT O;
    public final int P;
    public final /* synthetic */ InterfaceC6842qW Q;
    public final NL0 R;
    public final Object S;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public HI0(AbstractC5830mT abstractC5830mT, int i) {
        this.O = abstractC5830mT;
        this.P = i;
        InterfaceC6842qW interfaceC6842qW = abstractC5830mT instanceof InterfaceC6842qW ? (InterfaceC6842qW) abstractC5830mT : null;
        this.Q = interfaceC6842qW == null ? EV.a : interfaceC6842qW;
        this.R = new NL0();
        this.S = new Object();
    }

    @Override // defpackage.InterfaceC6842qW
    public final BY c0(long j, Runnable runnable, InterfaceC5580lT interfaceC5580lT) {
        return this.Q.c0(j, runnable, interfaceC5580lT);
    }

    @Override // defpackage.AbstractC5830mT
    public final void s0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        Runnable v0;
        this.R.a(runnable);
        if (T.get(this) >= this.P || !w0() || (v0 = v0()) == null) {
            return;
        }
        this.O.s0(this, new RunnableC2622Zf0((Object) this, (Object) v0, false, 9));
    }

    @Override // defpackage.AbstractC5830mT
    public final void t0(InterfaceC5580lT interfaceC5580lT, Runnable runnable) {
        Runnable v0;
        this.R.a(runnable);
        if (T.get(this) >= this.P || !w0() || (v0 = v0()) == null) {
            return;
        }
        this.O.t0(this, new RunnableC2622Zf0((Object) this, (Object) v0, false, 9));
    }

    public final Runnable v0() {
        while (true) {
            Runnable runnable = (Runnable) this.R.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.S) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = T;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.R.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.InterfaceC6842qW
    public final void w(long j, C1865Ry c1865Ry) {
        this.Q.w(j, c1865Ry);
    }

    public final boolean w0() {
        synchronized (this.S) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = T;
            if (atomicIntegerFieldUpdater.get(this) >= this.P) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
