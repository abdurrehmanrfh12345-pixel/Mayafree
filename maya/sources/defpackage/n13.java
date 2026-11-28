package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class n13 extends XY2 {
    public final transient C3050bM2 P;
    public final transient AbstractC8098vX2 Q;

    public n13(C3050bM2 c3050bM2, C13 c13) {
        this.P = c3050bM2;
        this.Q = c13;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.P.get(obj) != null;
    }

    @Override // defpackage.AbstractC7586tU2
    public final int d(Object[] objArr) {
        return this.Q.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.P.getClass();
        return 1;
    }
}
