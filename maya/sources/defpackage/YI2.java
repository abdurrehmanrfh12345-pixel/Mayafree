package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class YI2 extends GI2 {
    public final transient C3789eJ2 P;
    public final transient AbstractC8288wI2 Q;

    public YI2(C3789eJ2 c3789eJ2, C3038bJ2 c3038bJ2) {
        this.P = c3789eJ2;
        this.Q = c3038bJ2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.P.get(obj) != null;
    }

    @Override // defpackage.AbstractC5289kI2
    public final int d(Object[] objArr) {
        return this.Q.d(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.Q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.P.S;
    }
}
