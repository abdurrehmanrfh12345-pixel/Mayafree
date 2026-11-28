package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class N92 extends AbstractC8712y0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.AbstractC8712y0
    public final boolean a(AbstractC8462x0 abstractC8462x0) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(AbstractC8066vP2.a);
        return true;
    }

    @Override // defpackage.AbstractC8712y0
    public final CS[] b(AbstractC8462x0 abstractC8462x0) {
        this.a.set(null);
        return AbstractC7583tU.a;
    }
}
