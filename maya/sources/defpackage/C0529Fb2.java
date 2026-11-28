package defpackage;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* renamed from: Fb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0529Fb2 implements List, RA0 {
    public final C6986r52 N;
    public final int O;
    public int P;
    public int Q;

    public C0529Fb2(C6986r52 c6986r52, int i, int i2) {
        this.N = c6986r52;
        this.O = i;
        this.P = c6986r52.i();
        this.Q = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        d();
        int i = this.O + this.Q;
        C6986r52 c6986r52 = this.N;
        c6986r52.add(i, obj);
        this.Q++;
        this.P = c6986r52.i();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.Q, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        AbstractC5463l0 abstractC5463l0;
        V42 k;
        boolean z;
        if (this.Q > 0) {
            d();
            C6986r52 c6986r52 = this.N;
            int i2 = this.O;
            int i3 = this.Q + i2;
            c6986r52.getClass();
            do {
                Object obj = AbstractC5567lP2.a;
                synchronized (obj) {
                    C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(c6986r52.N);
                    i = c6737q52.d;
                    abstractC5463l0 = c6737q52.c;
                }
                C7185rt1 i4 = abstractC5463l0.i();
                i4.subList(i2, i3).clear();
                AbstractC5463l0 f = i4.f();
                if (TX2.b(f, abstractC5463l0)) {
                    break;
                }
                C6737q52 c6737q522 = c6986r52.N;
                synchronized (AbstractC2731a52.b) {
                    k = AbstractC2731a52.k();
                    C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, c6986r52, k);
                    synchronized (obj) {
                        int i5 = c6737q523.d;
                        if (i5 == i) {
                            c6737q523.c = f;
                            c6737q523.d = i5 + 1;
                            z = true;
                            c6737q523.e++;
                        } else {
                            z = false;
                        }
                    }
                }
                AbstractC2731a52.n(k, c6986r52);
            } while (!z);
            this.Q = 0;
            this.P = this.N.i();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void d() {
        if (this.N.i() != this.P) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        d();
        AbstractC5567lP2.a(i, this.Q);
        return this.N.get(this.O + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d();
        int i = this.Q;
        int i2 = this.O;
        Iterator it = BU2.v(i2, i + i2).iterator();
        while (it.hasNext()) {
            int a = ((AbstractC7704ty0) it).a();
            if (TX2.b(obj, this.N.get(a))) {
                return a - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.Q == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d();
        int i = this.Q;
        int i2 = this.O;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (TX2.b(obj, this.N.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        V42 k;
        boolean z;
        d();
        C6986r52 c6986r52 = this.N;
        int i2 = this.O;
        int i3 = this.Q + i2;
        int size = c6986r52.size();
        do {
            Object obj = AbstractC5567lP2.a;
            synchronized (obj) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(c6986r52.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            C7185rt1 i4 = abstractC5463l0.i();
            i4.subList(i2, i3).retainAll(collection);
            AbstractC5463l0 f = i4.f();
            if (TX2.b(f, abstractC5463l0)) {
                break;
            }
            C6737q52 c6737q522 = c6986r52.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, c6986r52, k);
                synchronized (obj) {
                    int i5 = c6737q523.d;
                    if (i5 == i) {
                        c6737q523.c = f;
                        c6737q523.d = i5 + 1;
                        c6737q523.e++;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, c6986r52);
        } while (!z);
        int size2 = size - c6986r52.size();
        if (size2 > 0) {
            this.P = this.N.i();
            this.Q -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        AbstractC5567lP2.a(i, this.Q);
        d();
        int i2 = i + this.O;
        C6986r52 c6986r52 = this.N;
        Object obj2 = c6986r52.set(i2, obj);
        this.P = c6986r52.i();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.Q;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= this.Q)) {
            BT2.f("fromIndex or toIndex are out of bounds");
            throw null;
        }
        d();
        int i3 = this.O;
        return new C0529Fb2(this.N, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, SG1] */
    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        d();
        ?? obj = new Object();
        obj.N = i - 1;
        return new WK1((SG1) obj, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        d();
        int i2 = i + this.O;
        C6986r52 c6986r52 = this.N;
        boolean addAll = c6986r52.addAll(i2, collection);
        if (addAll) {
            this.Q = collection.size() + this.Q;
            this.P = c6986r52.i();
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i) {
        d();
        int i2 = this.O + i;
        C6986r52 c6986r52 = this.N;
        Object remove = c6986r52.remove(i2);
        this.Q--;
        this.P = c6986r52.i();
        return remove;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        d();
        int i2 = this.O + i;
        C6986r52 c6986r52 = this.N;
        c6986r52.add(i2, obj);
        this.Q++;
        this.P = c6986r52.i();
    }
}
