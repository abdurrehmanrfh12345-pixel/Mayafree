package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: aA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2749aA0 extends ML0 implements InterfaceC2074Ty0, BY, InterfaceC7446sw0 {
    public C5004jA0 Q;

    @Override // defpackage.BY
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 == null) {
            c5004jA0 = null;
        }
        while (true) {
            Object X = c5004jA0.X();
            if (!(X instanceof AbstractC2749aA0)) {
                if (!(X instanceof InterfaceC7446sw0) || ((InterfaceC7446sw0) X).e() == null) {
                    return;
                }
                while (true) {
                    Object h = h();
                    if (h instanceof TI1) {
                        ML0 ml0 = ((TI1) h).a;
                        return;
                    }
                    if (h == this) {
                        return;
                    }
                    ML0 ml02 = (ML0) h;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = ML0.P;
                    TI1 ti1 = (TI1) atomicReferenceFieldUpdater3.get(ml02);
                    if (ti1 == null) {
                        ti1 = new TI1(ml02);
                        atomicReferenceFieldUpdater3.set(ml02, ti1);
                    }
                    do {
                        atomicReferenceFieldUpdater = ML0.N;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, h, ti1)) {
                            ml02.f();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == h);
                }
            } else {
                if (X != this) {
                    return;
                }
                C30 c30 = WJ2.g;
                do {
                    atomicReferenceFieldUpdater2 = C5004jA0.N;
                    if (atomicReferenceFieldUpdater2.compareAndSet(c5004jA0, X, c30)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(c5004jA0) == X);
            }
        }
    }

    @Override // defpackage.InterfaceC7446sw0
    public final boolean c() {
        return true;
    }

    @Override // defpackage.InterfaceC7446sw0
    public final C0028Ag1 e() {
        return null;
    }

    @Override // defpackage.ML0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC6588pV.b(this));
        sb.append("[job@");
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 == null) {
            c5004jA0 = null;
        }
        sb.append(AbstractC6588pV.b(c5004jA0));
        sb.append(']');
        return sb.toString();
    }
}
