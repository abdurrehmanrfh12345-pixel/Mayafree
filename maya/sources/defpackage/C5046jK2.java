package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: jK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5046jK2 extends AbstractCollection implements List {
    public final Object N;
    public Collection O;
    public final C5046jK2 P;
    public final Collection Q;
    public final /* synthetic */ C8046vK2 R;
    public final /* synthetic */ C8046vK2 S;

    public C5046jK2(C8046vK2 c8046vK2, Object obj, List list, C5046jK2 c5046jK2) {
        this.S = c8046vK2;
        this.R = c8046vK2;
        this.N = obj;
        this.O = list;
        this.P = c5046jK2;
        this.Q = c5046jK2 == null ? null : c5046jK2.O;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        e();
        boolean isEmpty = this.O.isEmpty();
        ((List) this.O).add(i, obj);
        this.S.Q++;
        if (isEmpty) {
            d();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = ((List) this.O).addAll(i, collection);
        if (!addAll) {
            return addAll;
        }
        this.S.Q += this.O.size() - size;
        if (size != 0) {
            return addAll;
        }
        d();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.O.clear();
        this.R.Q -= size;
        f();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        e();
        return this.O.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean containsAll(Collection collection) {
        e();
        return this.O.containsAll(collection);
    }

    public final void d() {
        C5046jK2 c5046jK2 = this.P;
        if (c5046jK2 != null) {
            c5046jK2.d();
            return;
        }
        this.R.P.put(this.N, this.O);
    }

    public final void e() {
        Collection collection;
        C5046jK2 c5046jK2 = this.P;
        if (c5046jK2 != null) {
            c5046jK2.e();
            if (c5046jK2.O != this.Q) {
                throw new ConcurrentModificationException();
            }
        } else {
            if (!this.O.isEmpty() || (collection = (Collection) this.R.P.get(this.N)) == null) {
                return;
            }
            this.O = collection;
        }
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        e();
        return this.O.equals(obj);
    }

    public final void f() {
        C5046jK2 c5046jK2 = this.P;
        if (c5046jK2 != null) {
            c5046jK2.f();
        } else if (this.O.isEmpty()) {
            this.R.P.remove(this.N);
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        e();
        return ((List) this.O).get(i);
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        e();
        return this.O.hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        e();
        return ((List) this.O).indexOf(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        e();
        return new RJ2(this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        e();
        return ((List) this.O).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        e();
        return new C4295gK2(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        e();
        Object remove = ((List) this.O).remove(i);
        C8046vK2 c8046vK2 = this.S;
        c8046vK2.Q--;
        f();
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean removeAll = this.O.removeAll(collection);
        if (removeAll) {
            this.R.Q += this.O.size() - size;
            f();
        }
        return removeAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean retainAll = this.O.retainAll(collection);
        if (retainAll) {
            this.R.Q += this.O.size() - size;
            f();
        }
        return retainAll;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        e();
        return ((List) this.O).set(i, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        e();
        return this.O.size();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        e();
        List subList = ((List) this.O).subList(i, i2);
        C5046jK2 c5046jK2 = this.P;
        if (c5046jK2 == null) {
            c5046jK2 = this;
        }
        C8046vK2 c8046vK2 = this.S;
        c8046vK2.getClass();
        boolean z = subList instanceof RandomAccess;
        Object obj = this.N;
        return z ? new C5046jK2(c8046vK2, obj, subList, c5046jK2) : new C5046jK2(c8046vK2, obj, subList, c5046jK2);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        e();
        return this.O.toString();
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        e();
        return new C4295gK2(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        e();
        boolean remove = this.O.remove(obj);
        if (remove) {
            C8046vK2 c8046vK2 = this.R;
            c8046vK2.Q--;
            f();
        }
        return remove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        e();
        boolean isEmpty = this.O.isEmpty();
        boolean add = this.O.add(obj);
        if (add) {
            this.R.Q++;
            if (isEmpty) {
                d();
                return true;
            }
        }
        return add;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean addAll = this.O.addAll(collection);
        if (!addAll) {
            return addAll;
        }
        this.R.Q += this.O.size() - size;
        if (size != 0) {
            return addAll;
        }
        d();
        return true;
    }
}
