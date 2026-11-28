package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: Td1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1991Td1 implements List, RA0 {
    public final List N;
    public final int O;
    public int P;

    public C1991Td1(List list, int i, int i2) {
        this.N = list;
        this.O = i;
        this.P = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i = this.P;
        this.P = i + 1;
        this.N.add(i, obj);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        this.N.addAll(i + this.O, collection);
        this.P = collection.size() + this.P;
        return collection.size() > 0;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i = this.P - 1;
        int i2 = this.O;
        if (i2 <= i) {
            while (true) {
                this.N.remove(i);
                if (i == i2) {
                    break;
                } else {
                    i--;
                }
            }
        }
        this.P = i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i = this.P;
        for (int i2 = this.O; i2 < i; i2++) {
            if (TX2.b(this.N.get(i2), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        NJ2.b(i, this);
        return this.N.get(i + this.O);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i = this.P;
        int i2 = this.O;
        for (int i3 = i2; i3 < i; i3++) {
            if (TX2.b(this.N.get(i3), obj)) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.P == this.O;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C2095Ud1(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i = this.P - 1;
        int i2 = this.O;
        if (i2 > i) {
            return -1;
        }
        while (!TX2.b(this.N.get(i), obj)) {
            if (i == i2) {
                return -1;
            }
            i--;
        }
        return i - i2;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C2095Ud1(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i = this.P;
        for (int i2 = this.O; i2 < i; i2++) {
            List list = this.N;
            if (TX2.b(list.get(i2), obj)) {
                list.remove(i2);
                this.P--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i = this.P;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i != this.P;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i = this.P;
        int i2 = i - 1;
        int i3 = this.O;
        if (i3 <= i2) {
            while (true) {
                List list = this.N;
                if (!collection.contains(list.get(i2))) {
                    list.remove(i2);
                    this.P--;
                }
                if (i2 == i3) {
                    break;
                }
                i2--;
            }
        }
        return i != this.P;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        NJ2.b(i, this);
        return this.N.set(i + this.O, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.P - this.O;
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
        this.N.add(i + this.O, obj);
        this.P++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C2095Ud1(i, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.N.addAll(this.P, collection);
        this.P = collection.size() + this.P;
        return collection.size() > 0;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        NJ2.b(i, this);
        this.P--;
        return this.N.remove(i + this.O);
    }
}
