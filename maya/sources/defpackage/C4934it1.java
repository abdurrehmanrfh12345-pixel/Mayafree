package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: it1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4934it1 implements Iterator, PA0 {
    public final /* synthetic */ int N = 0;
    public final Iterator O;

    public C4934it1(C4183ft1 c4183ft1) {
        AbstractC6671pp2[] abstractC6671pp2Arr = new AbstractC6671pp2[8];
        for (int i = 0; i < 8; i++) {
            abstractC6671pp2Arr[i] = new C7170rp2(this);
        }
        this.O = new C4434gt1(c4183ft1, abstractC6671pp2Arr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.N) {
            case 0:
                return ((C4434gt1) this.O).P;
            default:
                return this.O.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.N) {
            case 0:
                return (Map.Entry) ((C4434gt1) this.O).next();
            default:
                return (AbstractC0081At2) this.O.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.N) {
            case 0:
                ((C4434gt1) this.O).remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C4934it1(C8686xt2 c8686xt2) {
        this.O = c8686xt2.W.iterator();
    }
}
