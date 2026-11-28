package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: yQ, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8817yQ implements VT1 {
    public final AtomicReference a;

    public C8817yQ(VT1 vt1) {
        this.a = new AtomicReference(vt1);
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        VT1 vt1 = (VT1) this.a.getAndSet(null);
        if (vt1 != null) {
            return vt1.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
