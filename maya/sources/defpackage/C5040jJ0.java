package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: jJ0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5040jJ0 extends AbstractC4712i0 implements RandomAccess, Serializable {
    public static final C5040jJ0 T;
    public Object[] N;
    public final int O;
    public int P;
    public boolean Q;
    public final C5040jJ0 R;
    public final C5040jJ0 S;

    static {
        C5040jJ0 c5040jJ0 = new C5040jJ0(0);
        c5040jJ0.Q = true;
        T = c5040jJ0;
    }

    public C5040jJ0(Object[] objArr, int i, int i2, boolean z, C5040jJ0 c5040jJ0, C5040jJ0 c5040jJ02) {
        this.N = objArr;
        this.O = i;
        this.P = i2;
        this.Q = z;
        this.R = c5040jJ0;
        this.S = c5040jJ02;
        if (c5040jJ0 != null) {
            ((AbstractList) this).modCount = ((AbstractList) c5040jJ0).modCount;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        j();
        i(this.O + this.P, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        k();
        j();
        int size = collection.size();
        h(this.O + this.P, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        j();
        n(this.O, this.P);
    }

    @Override // defpackage.AbstractC4712i0
    public final int d() {
        j();
        return this.P;
    }

    @Override // defpackage.AbstractC4712i0
    public final Object e(int i) {
        k();
        j();
        int i2 = this.P;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        return m(this.O + i);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        j();
        if (obj != this) {
            if (!(obj instanceof List)) {
                return false;
            }
            List list = (List) obj;
            Object[] objArr = this.N;
            int i = this.P;
            if (i != list.size()) {
                return false;
            }
            for (int i2 = 0; i2 < i; i2++) {
                if (!TX2.b(objArr[this.O + i2], list.get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        j();
        int i2 = this.P;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        return this.N[this.O + i];
    }

    public final void h(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        C5040jJ0 c5040jJ0 = this.R;
        if (c5040jJ0 != null) {
            c5040jJ0.h(i, collection, i2);
            this.N = c5040jJ0.N;
            this.P += i2;
        } else {
            l(i, i2);
            Iterator it = collection.iterator();
            for (int i3 = 0; i3 < i2; i3++) {
                this.N[i + i3] = it.next();
            }
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        j();
        Object[] objArr = this.N;
        int i = this.P;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.O + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    public final void i(int i, Object obj) {
        ((AbstractList) this).modCount++;
        C5040jJ0 c5040jJ0 = this.R;
        if (c5040jJ0 == null) {
            l(i, 1);
            this.N[i] = obj;
        } else {
            c5040jJ0.i(i, obj);
            this.N = c5040jJ0.N;
            this.P++;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        j();
        for (int i = 0; i < this.P; i++) {
            if (TX2.b(this.N[this.O + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        j();
        return this.P == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void j() {
        C5040jJ0 c5040jJ0 = this.S;
        if (c5040jJ0 != null && ((AbstractList) c5040jJ0).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void k() {
        C5040jJ0 c5040jJ0;
        if (this.Q || ((c5040jJ0 = this.S) != null && c5040jJ0.Q)) {
            throw new UnsupportedOperationException();
        }
    }

    public final void l(int i, int i2) {
        int i3 = this.P + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.N;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.N = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.N;
        AbstractC6140ni.i(objArr2, objArr2, i + i2, i, this.O + this.P);
        this.P += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        j();
        for (int i = this.P - 1; i >= 0; i--) {
            if (TX2.b(this.N[this.O + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public final Object m(int i) {
        ((AbstractList) this).modCount++;
        C5040jJ0 c5040jJ0 = this.R;
        if (c5040jJ0 != null) {
            this.P--;
            return c5040jJ0.m(i);
        }
        Object[] objArr = this.N;
        Object obj = objArr[i];
        AbstractC6140ni.i(objArr, objArr, i, i + 1, this.P + this.O);
        Object[] objArr2 = this.N;
        int i2 = this.P;
        objArr2[(r4 + i2) - 1] = null;
        this.P = i2 - 1;
        return obj;
    }

    public final void n(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        C5040jJ0 c5040jJ0 = this.R;
        if (c5040jJ0 != null) {
            c5040jJ0.n(i, i2);
        } else {
            Object[] objArr = this.N;
            AbstractC6140ni.i(objArr, objArr, i, i + i2, this.P);
            Object[] objArr2 = this.N;
            int i3 = this.P;
            AZ2.b(objArr2, i3 - i2, i3);
        }
        this.P -= i2;
    }

    public final int o(int i, int i2, Collection collection, boolean z) {
        int i3;
        C5040jJ0 c5040jJ0 = this.R;
        if (c5040jJ0 != null) {
            i3 = c5040jJ0.o(i, i2, collection, z);
        } else {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i2) {
                int i6 = i + i4;
                if (collection.contains(this.N[i6]) == z) {
                    Object[] objArr = this.N;
                    i4++;
                    objArr[i5 + i] = objArr[i6];
                    i5++;
                } else {
                    i4++;
                }
            }
            int i7 = i2 - i5;
            Object[] objArr2 = this.N;
            AbstractC6140ni.i(objArr2, objArr2, i + i5, i2 + i, this.P);
            Object[] objArr3 = this.N;
            int i8 = this.P;
            AZ2.b(objArr3, i8 - i7, i8);
            i3 = i7;
        }
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.P -= i3;
        return i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        j();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            e(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        k();
        j();
        return o(this.O, this.P, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        k();
        j();
        return o(this.O, this.P, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        k();
        j();
        int i2 = this.P;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        Object[] objArr = this.N;
        int i3 = this.O;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        AbstractC9070zQ2.c(i, i2, this.P);
        Object[] objArr = this.N;
        int i3 = this.O + i;
        int i4 = i2 - i;
        boolean z = this.Q;
        C5040jJ0 c5040jJ0 = this.S;
        return new C5040jJ0(objArr, i3, i4, z, this, c5040jJ0 == null ? this : c5040jJ0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j();
        int length = objArr.length;
        int i = this.P;
        int i2 = this.O;
        if (length < i) {
            return Arrays.copyOfRange(this.N, i2, i + i2, objArr.getClass());
        }
        AbstractC6140ni.i(this.N, objArr, 0, i2, i + i2);
        int i3 = this.P;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        j();
        Object[] objArr = this.N;
        int i = this.P;
        StringBuilder sb = new StringBuilder((i * 3) + 2);
        sb.append("[");
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.O + i2];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        j();
        int i2 = this.P;
        if (i >= 0 && i <= i2) {
            return new C7910un0(this, i);
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        k();
        j();
        int i2 = this.P;
        if (i >= 0 && i <= i2) {
            i(this.O + i, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        k();
        j();
        int i2 = this.P;
        if (i >= 0 && i <= i2) {
            int size = collection.size();
            h(this.O + i, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        j();
        Object[] objArr = this.N;
        int i = this.P;
        int i2 = this.O;
        int i3 = i + i2;
        PT2.a(i3, objArr.length);
        return Arrays.copyOfRange(objArr, i2, i3);
    }

    public C5040jJ0() {
        this(10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C5040jJ0(int i) {
        this(new Object[i], 0, 0, false, null, null);
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }
}
