package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public class NL0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(NL0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new PL0(8, false);

    public final boolean a(Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            PL0 pl0 = (PL0) atomicReferenceFieldUpdater.get(this);
            int a2 = pl0.a(obj);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                PL0 c = pl0.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, pl0, c) && atomicReferenceFieldUpdater.get(this) == pl0) {
                }
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            PL0 pl0 = (PL0) atomicReferenceFieldUpdater.get(this);
            if (pl0.b()) {
                return;
            }
            PL0 c = pl0.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pl0, c) && atomicReferenceFieldUpdater.get(this) == pl0) {
            }
        }
    }

    public final int c() {
        PL0 pl0 = (PL0) a.get(this);
        pl0.getClass();
        long j = PL0.f.get(pl0);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            PL0 pl0 = (PL0) atomicReferenceFieldUpdater.get(this);
            Object d = pl0.d();
            if (d != PL0.g) {
                return d;
            }
            PL0 c = pl0.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, pl0, c) && atomicReferenceFieldUpdater.get(this) == pl0) {
            }
        }
    }
}
