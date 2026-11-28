package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class WN1 implements Set, PA0 {
    public final /* synthetic */ C1056Kd1 N;

    public WN1(C1056Kd1 c1056Kd1) {
        this.N = c1056Kd1;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.N.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.N.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.N.g();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.N.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }
}
