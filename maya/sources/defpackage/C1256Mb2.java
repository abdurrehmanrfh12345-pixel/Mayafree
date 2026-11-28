package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/* renamed from: Mb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1256Mb2 implements Collection, PA0 {
    public final Set N = new LinkedHashSet();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.N.add(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.N.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.N.contains(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.N.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.N.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.N.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.N.remove(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.N.remove(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.N.retainAll(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.N.size();
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }
}
