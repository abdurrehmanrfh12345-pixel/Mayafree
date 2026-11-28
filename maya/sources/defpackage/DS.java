package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public abstract class DS extends AbstractC8163vo {
    public final InterfaceC5580lT O;
    public transient CS P;

    public DS(CS cs, InterfaceC5580lT interfaceC5580lT) {
        super(cs);
        this.O = interfaceC5580lT;
    }

    @Override // defpackage.CS
    public InterfaceC5580lT h() {
        return this.O;
    }

    @Override // defpackage.AbstractC8163vo
    public void w() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        CS cs = this.P;
        if (cs != null && cs != this) {
            C6350oY c6350oY = (C6350oY) cs;
            do {
                atomicReferenceFieldUpdater = C6350oY.U;
            } while (atomicReferenceFieldUpdater.get(c6350oY) == AbstractC5042jJ2.b);
            Object obj = atomicReferenceFieldUpdater.get(c6350oY);
            C1865Ry c1865Ry = obj instanceof C1865Ry ? (C1865Ry) obj : null;
            if (c1865Ry != null) {
                c1865Ry.q();
            }
        }
        this.P = QL.O;
    }

    public DS(CS cs) {
        this(cs, cs != null ? cs.h() : null);
    }
}
