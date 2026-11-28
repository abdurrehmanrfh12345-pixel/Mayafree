package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class ZM1 implements InterfaceC6021nE0, Serializable {
    public static final AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(ZM1.class, Object.class, "O");
    public volatile InterfaceC0439Ef0 N;
    public volatile Object O;

    @Override // defpackage.InterfaceC6021nE0
    public final Object getValue() {
        Object obj = this.O;
        q13 q13Var = q13.c0;
        if (obj != q13Var) {
            return obj;
        }
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.N;
        if (interfaceC0439Ef0 != null) {
            Object a = interfaceC0439Ef0.a();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, q13Var, a)) {
                if (atomicReferenceFieldUpdater.get(this) != q13Var) {
                }
            }
            this.N = null;
            return a;
        }
        return this.O;
    }

    public final String toString() {
        return this.O != q13.c0 ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
