package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* renamed from: wn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8410wn0 implements List, PA0 {
    public int Q;
    public Object[] N = new Object[16];
    public long[] O = new long[16];
    public int P = -1;
    public boolean R = true;

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.P = -1;
        f();
        this.R = true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC0112Bb1) && indexOf((AbstractC0112Bb1) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC0112Bb1) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final long d() {
        long c = ZT2.c(Float.POSITIVE_INFINITY, false);
        int i = this.P + 1;
        int l = TK.l(this);
        if (i <= l) {
            while (true) {
                long j = this.O[i];
                if (KJ2.a(j, c) < 0) {
                    c = j;
                }
                if (Float.intBitsToFloat((int) (c >> 32)) < 0.0f && ((int) (4294967295L & c)) != 0) {
                    return c;
                }
                if (i == l) {
                    break;
                }
                i++;
            }
        }
        return c;
    }

    public final void e(AbstractC0112Bb1 abstractC0112Bb1, float f, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int i = this.P;
        int i2 = i + 1;
        this.P = i2;
        Object[] objArr = this.N;
        if (i2 >= objArr.length) {
            int length = objArr.length + 16;
            this.N = Arrays.copyOf(objArr, length);
            this.O = Arrays.copyOf(this.O, length);
        }
        Object[] objArr2 = this.N;
        int i3 = this.P;
        objArr2[i3] = abstractC0112Bb1;
        this.O[i3] = ZT2.c(f, z);
        f();
        interfaceC0439Ef0.a();
        this.P = i;
    }

    public final void f() {
        int i = this.P + 1;
        int l = TK.l(this);
        if (i <= l) {
            while (true) {
                this.N[i] = null;
                if (i == l) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.Q = this.P + 1;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (AbstractC0112Bb1) this.N[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC0112Bb1)) {
            return -1;
        }
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) obj;
        int l = TK.l(this);
        if (l < 0) {
            return -1;
        }
        int i = 0;
        while (!TX2.b(this.N[i], abstractC0112Bb1)) {
            if (i == l) {
                return -1;
            }
            i++;
        }
        return i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.Q == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C7910un0(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC0112Bb1)) {
            return -1;
        }
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) obj;
        for (int l = TK.l(this); -1 < l; l--) {
            if (TX2.b(this.N[l], abstractC0112Bb1)) {
                return l;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C7910un0(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.Q;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return new C8160vn0(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return HE1.d(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new C7910un0(this, i, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return HE1.e(this, objArr);
    }
}
