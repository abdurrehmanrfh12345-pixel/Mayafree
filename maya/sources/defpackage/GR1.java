package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes2.dex */
public abstract class GR1 extends AbstractC5314kP implements InterfaceC2003Tg1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater Q = AtomicIntegerFieldUpdater.newUpdater(GR1.class, "cleanedAndPointers$volatile");
    public final long P;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public GR1(long j, GR1 gr1, int i) {
        super(gr1);
        this.P = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // defpackage.AbstractC5314kP
    public final boolean d() {
        return Q.get(this) == g() && c() != null;
    }

    public final boolean f() {
        return Q.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, InterfaceC5580lT interfaceC5580lT);

    public final void i() {
        if (Q.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        do {
            atomicIntegerFieldUpdater = Q;
            i = atomicIntegerFieldUpdater.get(this);
            if (i == g() && c() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
