package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: ei, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3886ei extends AbstractC4712i0 {
    public static final Object[] Q = new Object[0];
    public int N;
    public Object[] O;
    public int P;

    public C3886ei(int i) {
        Object[] objArr;
        if (i == 0) {
            objArr = Q;
        } else if (i > 0) {
            objArr = new Object[i];
        } else {
            throw new IllegalArgumentException(AbstractC4244g8.j("Illegal Capacity: ", i));
        }
        this.O = objArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2 = this.P;
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        if (i == i2) {
            h(obj);
            return;
        }
        if (i == 0) {
            f(obj);
            return;
        }
        j(i2 + 1);
        int n = n(this.N + i);
        int i3 = this.P;
        if (i < ((i3 + 1) >> 1)) {
            int length = n == 0 ? this.O.length - 1 : n - 1;
            int i4 = this.N;
            int length2 = i4 == 0 ? this.O.length - 1 : i4 - 1;
            if (length >= i4) {
                Object[] objArr = this.O;
                objArr[length2] = objArr[i4];
                AbstractC6140ni.i(objArr, objArr, i4, i4 + 1, length + 1);
            } else {
                Object[] objArr2 = this.O;
                AbstractC6140ni.i(objArr2, objArr2, i4 - 1, i4, objArr2.length);
                Object[] objArr3 = this.O;
                objArr3[objArr3.length - 1] = objArr3[0];
                AbstractC6140ni.i(objArr3, objArr3, 0, 1, length + 1);
            }
            this.O[length] = obj;
            this.N = length2;
        } else {
            int n2 = n(i3 + this.N);
            if (n < n2) {
                Object[] objArr4 = this.O;
                AbstractC6140ni.i(objArr4, objArr4, n + 1, n, n2);
            } else {
                Object[] objArr5 = this.O;
                AbstractC6140ni.i(objArr5, objArr5, 1, 0, n2);
                Object[] objArr6 = this.O;
                objArr6[0] = objArr6[objArr6.length - 1];
                AbstractC6140ni.i(objArr6, objArr6, n + 1, n, objArr6.length - 1);
            }
            this.O[n] = obj;
        }
        this.P++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        int i2 = this.P;
        if (i >= 0 && i <= i2) {
            if (collection.isEmpty()) {
                return false;
            }
            int i3 = this.P;
            if (i == i3) {
                return addAll(collection);
            }
            j(collection.size() + i3);
            int n = n(this.P + this.N);
            int n2 = n(this.N + i);
            int size = collection.size();
            if (i < ((this.P + 1) >> 1)) {
                int i4 = this.N;
                int i5 = i4 - size;
                if (n2 < i4) {
                    Object[] objArr = this.O;
                    AbstractC6140ni.i(objArr, objArr, i5, i4, objArr.length);
                    if (size >= n2) {
                        Object[] objArr2 = this.O;
                        AbstractC6140ni.i(objArr2, objArr2, objArr2.length - size, 0, n2);
                    } else {
                        Object[] objArr3 = this.O;
                        AbstractC6140ni.i(objArr3, objArr3, objArr3.length - size, 0, size);
                        Object[] objArr4 = this.O;
                        AbstractC6140ni.i(objArr4, objArr4, 0, size, n2);
                    }
                } else if (i5 >= 0) {
                    Object[] objArr5 = this.O;
                    AbstractC6140ni.i(objArr5, objArr5, i5, i4, n2);
                } else {
                    Object[] objArr6 = this.O;
                    i5 += objArr6.length;
                    int i6 = n2 - i4;
                    int length = objArr6.length - i5;
                    if (length >= i6) {
                        AbstractC6140ni.i(objArr6, objArr6, i5, i4, n2);
                    } else {
                        AbstractC6140ni.i(objArr6, objArr6, i5, i4, i4 + length);
                        Object[] objArr7 = this.O;
                        AbstractC6140ni.i(objArr7, objArr7, 0, this.N + length, n2);
                    }
                }
                this.N = i5;
                int i7 = n2 - size;
                if (i7 < 0) {
                    i7 += this.O.length;
                }
                i(i7, collection);
            } else {
                int i8 = n2 + size;
                if (n2 < n) {
                    int i9 = size + n;
                    Object[] objArr8 = this.O;
                    if (i9 <= objArr8.length) {
                        AbstractC6140ni.i(objArr8, objArr8, i8, n2, n);
                    } else if (i8 >= objArr8.length) {
                        AbstractC6140ni.i(objArr8, objArr8, i8 - objArr8.length, n2, n);
                    } else {
                        int length2 = n - (i9 - objArr8.length);
                        AbstractC6140ni.i(objArr8, objArr8, 0, length2, n);
                        Object[] objArr9 = this.O;
                        AbstractC6140ni.i(objArr9, objArr9, i8, n2, length2);
                    }
                } else {
                    Object[] objArr10 = this.O;
                    AbstractC6140ni.i(objArr10, objArr10, size, 0, n);
                    Object[] objArr11 = this.O;
                    if (i8 >= objArr11.length) {
                        AbstractC6140ni.i(objArr11, objArr11, i8 - objArr11.length, n2, objArr11.length);
                    } else {
                        AbstractC6140ni.i(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                        Object[] objArr12 = this.O;
                        AbstractC6140ni.i(objArr12, objArr12, i8, n2, objArr12.length - size);
                    }
                }
                i(n2, collection);
            }
            return true;
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int n = n(d() + this.N);
        int i = this.N;
        if (i < n) {
            Arrays.fill(this.O, i, n, (Object) null);
        } else if (!isEmpty()) {
            Object[] objArr = this.O;
            Arrays.fill(objArr, this.N, objArr.length, (Object) null);
            Arrays.fill(this.O, 0, n, (Object) null);
        }
        this.N = 0;
        this.P = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.AbstractC4712i0
    public final int d() {
        return this.P;
    }

    @Override // defpackage.AbstractC4712i0
    public final Object e(int i) {
        int i2 = this.P;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "index: ", ", size: "));
        }
        if (i == TK.l(this)) {
            return p();
        }
        if (i == 0) {
            return o();
        }
        int n = n(this.N + i);
        Object[] objArr = this.O;
        Object obj = objArr[n];
        if (i < (this.P >> 1)) {
            int i3 = this.N;
            if (n >= i3) {
                AbstractC6140ni.i(objArr, objArr, i3 + 1, i3, n);
            } else {
                AbstractC6140ni.i(objArr, objArr, 1, 0, n);
                Object[] objArr2 = this.O;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.N;
                AbstractC6140ni.i(objArr2, objArr2, i4 + 1, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.O;
            int i5 = this.N;
            objArr3[i5] = null;
            this.N = l(i5);
        } else {
            int n2 = n(TK.l(this) + this.N);
            if (n <= n2) {
                Object[] objArr4 = this.O;
                AbstractC6140ni.i(objArr4, objArr4, n, n + 1, n2 + 1);
            } else {
                Object[] objArr5 = this.O;
                AbstractC6140ni.i(objArr5, objArr5, n, n + 1, objArr5.length);
                Object[] objArr6 = this.O;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC6140ni.i(objArr6, objArr6, 0, 1, n2 + 1);
            }
            this.O[n2] = null;
        }
        this.P--;
        return obj;
    }

    public final void f(Object obj) {
        j(this.P + 1);
        int i = this.N;
        if (i == 0) {
            i = this.O.length;
        }
        int i2 = i - 1;
        this.N = i2;
        this.O[i2] = obj;
        this.P++;
    }

    public final Object first() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.O[this.N];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int d = d();
        if (i < 0 || i >= d) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, d, "index: ", ", size: "));
        }
        return this.O[n(this.N + i)];
    }

    public final void h(Object obj) {
        j(d() + 1);
        this.O[n(d() + this.N)] = obj;
        this.P = d() + 1;
    }

    public final void i(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.O.length;
        while (i < length && it.hasNext()) {
            this.O[i] = it.next();
            i++;
        }
        int i2 = this.N;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.O[i3] = it.next();
        }
        this.P = collection.size() + d();
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int n = n(d() + this.N);
        int i2 = this.N;
        if (i2 < n) {
            while (i2 < n) {
                if (TX2.b(obj, this.O[i2])) {
                    i = this.N;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < n) {
            return -1;
        }
        int length = this.O.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < n; i3++) {
                    if (TX2.b(obj, this.O[i3])) {
                        i2 = i3 + this.O.length;
                        i = this.N;
                    }
                }
                return -1;
            }
            if (TX2.b(obj, this.O[i2])) {
                i = this.N;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return d() == 0;
    }

    public final void j(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.O;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == Q) {
            if (i < 10) {
                i = 10;
            }
            this.O = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        AbstractC6140ni.i(objArr, objArr2, 0, this.N, objArr.length);
        Object[] objArr3 = this.O;
        int length2 = objArr3.length;
        int i3 = this.N;
        AbstractC6140ni.i(objArr3, objArr2, length2 - i3, 0, i3);
        this.N = 0;
        this.O = objArr2;
    }

    public final Object k() {
        if (isEmpty()) {
            return null;
        }
        return this.O[this.N];
    }

    public final int l(int i) {
        if (i == this.O.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.O[n(TK.l(this) + this.N)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int n = n(d() + this.N);
        int i2 = this.N;
        if (i2 < n) {
            length = n - 1;
            if (i2 <= length) {
                while (!TX2.b(obj, this.O[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.N;
                return length - i;
            }
            return -1;
        }
        if (i2 > n) {
            int i3 = n - 1;
            while (true) {
                if (-1 >= i3) {
                    length = this.O.length - 1;
                    int i4 = this.N;
                    if (i4 <= length) {
                        while (!TX2.b(obj, this.O[length])) {
                            if (length != i4) {
                                length--;
                            }
                        }
                        i = this.N;
                    }
                } else {
                    if (TX2.b(obj, this.O[i3])) {
                        length = i3 + this.O.length;
                        i = this.N;
                        break;
                    }
                    i3--;
                }
            }
        }
        return -1;
    }

    public final Object m() {
        if (isEmpty()) {
            return null;
        }
        return this.O[n(TK.l(this) + this.N)];
    }

    public final int n(int i) {
        Object[] objArr = this.O;
        return i >= objArr.length ? i - objArr.length : i;
    }

    public final Object o() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.O;
        int i = this.N;
        Object obj = objArr[i];
        objArr[i] = null;
        this.N = l(i);
        this.P = d() - 1;
        return obj;
    }

    public final Object p() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int n = n(TK.l(this) + this.N);
        Object[] objArr = this.O;
        Object obj = objArr[n];
        objArr[n] = null;
        this.P = d() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        e(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int n;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.O.length != 0) {
            int n2 = n(this.P + this.N);
            int i = this.N;
            if (i < n2) {
                n = i;
                while (i < n2) {
                    Object obj = this.O[i];
                    if (!collection.contains(obj)) {
                        this.O[n] = obj;
                        n++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.O, n, n2, (Object) null);
            } else {
                int length = this.O.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.O;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (!collection.contains(obj2)) {
                        this.O[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                n = n(i2);
                for (int i3 = 0; i3 < n2; i3++) {
                    Object[] objArr2 = this.O;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (!collection.contains(obj3)) {
                        this.O[n] = obj3;
                        n = l(n);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int i4 = n - this.N;
                if (i4 < 0) {
                    i4 += this.O.length;
                }
                this.P = i4;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int n;
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.O.length != 0) {
            int n2 = n(this.P + this.N);
            int i = this.N;
            if (i < n2) {
                n = i;
                while (i < n2) {
                    Object obj = this.O[i];
                    if (collection.contains(obj)) {
                        this.O[n] = obj;
                        n++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                Arrays.fill(this.O, n, n2, (Object) null);
            } else {
                int length = this.O.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr = this.O;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (collection.contains(obj2)) {
                        this.O[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                n = n(i2);
                for (int i3 = 0; i3 < n2; i3++) {
                    Object[] objArr2 = this.O;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (collection.contains(obj3)) {
                        this.O[n] = obj3;
                        n = l(n);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int i4 = n - this.N;
                if (i4 < 0) {
                    i4 += this.O.length;
                }
                this.P = i4;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int d = d();
        if (i < 0 || i >= d) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, d, "index: ", ", size: "));
        }
        int n = n(this.N + i);
        Object[] objArr = this.O;
        Object obj2 = objArr[n];
        objArr[n] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.P;
        if (length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        int n = n(this.P + this.N);
        int i2 = this.N;
        if (i2 < n) {
            AbstractC6140ni.l(this.O, objArr, i2, n, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.O;
            AbstractC6140ni.i(objArr2, objArr, 0, this.N, objArr2.length);
            Object[] objArr3 = this.O;
            AbstractC6140ni.i(objArr3, objArr, objArr3.length - this.N, 0, n);
        }
        int i3 = this.P;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    public C3886ei() {
        this.O = Q;
    }

    public C3886ei(List list) {
        Object[] array = list.toArray(new Object[0]);
        this.O = array;
        this.P = array.length;
        if (array.length == 0) {
            this.O = Q;
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        j(collection.size() + d());
        i(n(d() + this.N), collection);
        return true;
    }
}
