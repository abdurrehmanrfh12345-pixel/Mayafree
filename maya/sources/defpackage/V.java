package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class V extends AbstractC8320wQ2 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public V(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.AbstractC8320wQ2
    public final boolean b(Z z, U u, U u2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(z, u, u2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z) == u);
        return false;
    }

    @Override // defpackage.AbstractC8320wQ2
    public final boolean c(Z z, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(z, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z) == obj);
        return false;
    }

    @Override // defpackage.AbstractC8320wQ2
    public final boolean d(Z z, Y y, Y y2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(z, y, y2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(z) == y);
        return false;
    }

    @Override // defpackage.AbstractC8320wQ2
    public final void e(Y y, Y y2) {
        this.b.lazySet(y, y2);
    }

    @Override // defpackage.AbstractC8320wQ2
    public final void f(Y y, Thread thread) {
        this.a.lazySet(y, thread);
    }
}
