package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: fA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4002fA0 extends AbstractC1178Li {
    public final ML0 b;
    public ML0 c;
    public final /* synthetic */ C5004jA0 d;
    public final /* synthetic */ Object e;

    public C4002fA0(ML0 ml0, C5004jA0 c5004jA0, InterfaceC7446sw0 interfaceC7446sw0) {
        this.d = c5004jA0;
        this.e = interfaceC7446sw0;
        this.b = ml0;
    }

    @Override // defpackage.AbstractC1178Li
    public final void b(Object obj, Object obj2) {
        ML0 ml0 = (ML0) obj;
        boolean z = obj2 == null;
        ML0 ml02 = this.b;
        ML0 ml03 = z ? ml02 : this.c;
        if (ml03 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ML0.N;
            while (!atomicReferenceFieldUpdater.compareAndSet(ml0, this, ml03)) {
                if (atomicReferenceFieldUpdater.get(ml0) != this) {
                    return;
                }
            }
            if (z) {
                ml02.g(this.c);
            }
        }
    }

    @Override // defpackage.AbstractC1178Li
    public final R50 c(Object obj) {
        if (this.d.X() == this.e) {
            return null;
        }
        return AbstractC4797iK2.a;
    }
}
