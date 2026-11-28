package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class XL2 extends AbstractC7550tL2 {
    public final transient C3050bM2 P;
    public final transient AbstractC6051nL2 Q;

    public XL2(C3050bM2 c3050bM2, ZL2 zl2) {
        this.P = c3050bM2;
        this.Q = zl2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.P.get(obj) != null;
    }

    @Override // defpackage.AbstractC3046bL2
    public final int d(Object[] objArr, int i) {
        return this.Q.d(objArr, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }
}
