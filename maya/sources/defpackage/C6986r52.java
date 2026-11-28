package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: r52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6986r52 implements S92, List, RandomAccess, RA0 {
    public C6737q52 N;

    public C6986r52() {
        C7220s12 c7220s12 = C7220s12.O;
        C6737q52 c6737q52 = new C6737q52(c7220s12);
        if (AbstractC2731a52.a.g() != null) {
            C6737q52 c6737q522 = new C6737q52(c7220s12);
            c6737q522.a = 1;
            c6737q52.b = c6737q522;
        }
        this.N = c6737q52;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        boolean z;
        V42 k;
        do {
            Object obj2 = AbstractC5567lP2.a;
            synchronized (obj2) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 f = abstractC5463l0.f(obj);
            z = false;
            if (f.equals(abstractC5463l0)) {
                return false;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj2) {
                    int i2 = c6737q523.d;
                    if (i2 == i) {
                        c6737q523.c = f;
                        c6737q523.e++;
                        c6737q523.d = i2 + 1;
                        z = true;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return j(new V6(i, collection));
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        V42 k;
        C6737q52 c6737q52 = this.N;
        synchronized (AbstractC2731a52.b) {
            k = AbstractC2731a52.k();
            C6737q52 c6737q522 = (C6737q52) AbstractC2731a52.w(c6737q52, this, k);
            synchronized (AbstractC5567lP2.a) {
                c6737q522.c = C7220s12.O;
                c6737q522.d++;
                c6737q522.e++;
            }
        }
        AbstractC2731a52.n(k, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return h().c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return h().c.containsAll(collection);
    }

    @Override // defpackage.S92
    public final V92 d() {
        return this.N;
    }

    @Override // defpackage.S92
    public final void f(V92 v92) {
        v92.b = this.N;
        this.N = (C6737q52) v92;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return h().c.get(i);
    }

    public final C6737q52 h() {
        return (C6737q52) AbstractC2731a52.t(this.N, this);
    }

    public final int i() {
        return ((C6737q52) AbstractC2731a52.i(this.N)).e;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return h().c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return h().c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    public final boolean j(InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        Object l;
        V42 k;
        boolean z;
        do {
            Object obj = AbstractC5567lP2.a;
            synchronized (obj) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            C7185rt1 i2 = abstractC5463l0.i();
            l = interfaceC0543Ff0.l(i2);
            AbstractC5463l0 f = i2.f();
            if (TX2.b(f, abstractC5463l0)) {
                break;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj) {
                    int i3 = c6737q523.d;
                    if (i3 == i) {
                        c6737q523.c = f;
                        c6737q523.d = i3 + 1;
                        z = true;
                        c6737q523.e++;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return ((Boolean) l).booleanValue();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return h().c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C7910un0(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        AbstractC5463l0 abstractC5463l0;
        V42 k;
        boolean z;
        Object obj = get(i);
        do {
            Object obj2 = AbstractC5567lP2.a;
            synchronized (obj2) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i2 = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 k2 = abstractC5463l0.k(i);
            if (TX2.b(k2, abstractC5463l0)) {
                break;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj2) {
                    int i3 = c6737q523.d;
                    if (i3 == i2) {
                        c6737q523.c = k2;
                        z = true;
                        c6737q523.e++;
                        c6737q523.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        boolean z;
        V42 k;
        do {
            Object obj = AbstractC5567lP2.a;
            synchronized (obj) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 j = abstractC5463l0.j(new C5212k0(0, collection));
            z = false;
            if (TX2.b(j, abstractC5463l0)) {
                return false;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj) {
                    int i2 = c6737q523.d;
                    if (i2 == i) {
                        c6737q523.c = j;
                        c6737q523.e++;
                        c6737q523.d = i2 + 1;
                        z = true;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return j(new C5212k0(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        AbstractC5463l0 abstractC5463l0;
        V42 k;
        boolean z;
        Object obj2 = get(i);
        do {
            Object obj3 = AbstractC5567lP2.a;
            synchronized (obj3) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i2 = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 l = abstractC5463l0.l(i, obj);
            if (l.equals(abstractC5463l0)) {
                break;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj3) {
                    int i3 = c6737q523.d;
                    if (i3 == i2) {
                        c6737q523.c = l;
                        c6737q523.d = i3 + 1;
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return h().c.d();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i >= 0 && i <= i2 && i2 <= size()) {
            return new C0529Fb2(this, i, i2);
        }
        BT2.f("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    public final String toString() {
        return "SnapshotStateList(value=" + ((C6737q52) AbstractC2731a52.i(this.N)).c + ")@" + hashCode();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        boolean z;
        V42 k;
        do {
            Object obj = AbstractC5567lP2.a;
            synchronized (obj) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 h = abstractC5463l0.h(collection);
            z = false;
            if (TX2.b(h, abstractC5463l0)) {
                return false;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj) {
                    int i2 = c6737q523.d;
                    if (i2 == i) {
                        c6737q523.c = h;
                        c6737q523.e++;
                        c6737q523.d = i2 + 1;
                        z = true;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C7910un0(this, i);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        AbstractC5463l0 abstractC5463l0;
        V42 k;
        boolean z;
        do {
            Object obj2 = AbstractC5567lP2.a;
            synchronized (obj2) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i2 = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            AbstractC5463l0 e = abstractC5463l0.e(i, obj);
            if (e.equals(abstractC5463l0)) {
                return;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj2) {
                    int i3 = c6737q523.d;
                    if (i3 == i2) {
                        c6737q523.c = e;
                        z = true;
                        c6737q523.e++;
                        c6737q523.d = i3 + 1;
                    } else {
                        z = false;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        AbstractC5463l0 abstractC5463l0;
        boolean z;
        V42 k;
        do {
            Object obj2 = AbstractC5567lP2.a;
            synchronized (obj2) {
                C6737q52 c6737q52 = (C6737q52) AbstractC2731a52.i(this.N);
                i = c6737q52.d;
                abstractC5463l0 = c6737q52.c;
            }
            int indexOf = abstractC5463l0.indexOf(obj);
            AbstractC5463l0 k2 = indexOf != -1 ? abstractC5463l0.k(indexOf) : abstractC5463l0;
            z = false;
            if (TX2.b(k2, abstractC5463l0)) {
                return false;
            }
            C6737q52 c6737q522 = this.N;
            synchronized (AbstractC2731a52.b) {
                k = AbstractC2731a52.k();
                C6737q52 c6737q523 = (C6737q52) AbstractC2731a52.w(c6737q522, this, k);
                synchronized (obj2) {
                    int i2 = c6737q523.d;
                    if (i2 == i) {
                        c6737q523.c = k2;
                        c6737q523.e++;
                        c6737q523.d = i2 + 1;
                        z = true;
                    }
                }
            }
            AbstractC2731a52.n(k, this);
        } while (!z);
        return true;
    }
}
