package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6962r0 extends BQ2 {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public C6962r0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.BQ2
    public final boolean a(AbstractC7712u0 abstractC7712u0, C6713q0 c6713q0, C6713q0 c6713q02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.d;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7712u0, c6713q0, c6713q02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7712u0) == c6713q0);
        return false;
    }

    @Override // defpackage.BQ2
    public final boolean b(AbstractC7712u0 abstractC7712u0, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.e;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7712u0, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7712u0) == obj);
        return false;
    }

    @Override // defpackage.BQ2
    public final boolean c(AbstractC7712u0 abstractC7712u0, C7462t0 c7462t0, C7462t0 c7462t02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.c;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractC7712u0, c7462t0, c7462t02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractC7712u0) == c7462t0);
        return false;
    }

    @Override // defpackage.BQ2
    public final void f(C7462t0 c7462t0, C7462t0 c7462t02) {
        this.b.lazySet(c7462t0, c7462t02);
    }

    @Override // defpackage.BQ2
    public final void g(C7462t0 c7462t0, Thread thread) {
        this.a.lazySet(c7462t0, thread);
    }
}
