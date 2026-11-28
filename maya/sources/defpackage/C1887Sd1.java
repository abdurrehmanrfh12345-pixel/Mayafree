package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: Sd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1887Sd1 implements List, RA0 {
    public final C2199Vd1 N;

    public C1887Sd1(C2199Vd1 c2199Vd1) {
        this.N = c2199Vd1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.N.c(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C2199Vd1 c2199Vd1 = this.N;
        return c2199Vd1.f(c2199Vd1.P, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.N.h();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.N.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C2199Vd1 c2199Vd1 = this.N;
        c2199Vd1.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c2199Vd1.i(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NJ2.b(i, this);
        return this.N.N[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.N.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.N.l();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2095Ud1(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C2199Vd1 c2199Vd1 = this.N;
        int i = c2199Vd1.P;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c2199Vd1.N;
            while (!TX2.b(obj, objArr[i2])) {
                i2--;
                if (i2 < 0) {
                }
            }
            return i2;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C2095Ud1(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.N.n(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        C2199Vd1 c2199Vd1 = this.N;
        c2199Vd1.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i = c2199Vd1.P;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c2199Vd1.n(it.next());
        }
        return i != c2199Vd1.P;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C2199Vd1 c2199Vd1 = this.N;
        int i = c2199Vd1.P;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(c2199Vd1.N[i2])) {
                c2199Vd1.o(i2);
            }
        }
        return i != c2199Vd1.P;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        NJ2.b(i, this);
        Object[] objArr = this.N.N;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.N.P;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        NJ2.c(this, i, i2);
        return new C1991Td1(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.N.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C2095Ud1(i, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        NJ2.b(i, this);
        return this.N.o(i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.N.f(i, collection);
    }
}
