package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class IF extends AbstractC2286Vz0 {
    public final C1865Ry R;

    public IF(C1865Ry c1865Ry) {
        this.R = c1865Ry;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        C5004jA0 c5004jA0 = this.Q;
        if (c5004jA0 == null) {
            c5004jA0 = null;
        }
        C1865Ry c1865Ry = this.R;
        Throwable s = c1865Ry.s(c5004jA0);
        if (c1865Ry.A()) {
            C6350oY c6350oY = (C6350oY) c1865Ry.Q;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6350oY.U;
                Object obj = atomicReferenceFieldUpdater.get(c6350oY);
                R50 r50 = AbstractC5042jJ2.b;
                if (!TX2.b(obj, r50)) {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c6350oY, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c6350oY) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c6350oY, r50, s)) {
                    if (atomicReferenceFieldUpdater.get(c6350oY) != r50) {
                        break;
                    }
                }
                return;
            }
        }
        c1865Ry.p(s);
        if (c1865Ry.A()) {
            return;
        }
        c1865Ry.q();
    }
}
