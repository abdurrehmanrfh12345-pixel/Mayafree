package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: mi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5890mi implements Collection, Set, QA0, UA0 {
    public int[] N;
    public Object[] O;
    public int P;

    public C5890mi(int i) {
        this.N = AbstractC3539dJ2.a;
        this.O = AbstractC3539dJ2.c;
        if (i > 0) {
            this.N = new int[i];
            this.O = new Object[i];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int d;
        int i2 = this.P;
        if (obj == null) {
            d = NT2.d(this, null, 0);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            d = NT2.d(this, obj, hashCode);
        }
        if (d >= 0) {
            return false;
        }
        int i3 = ~d;
        int[] iArr = this.N;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.O;
            int[] iArr2 = new int[i4];
            this.N = iArr2;
            this.O = new Object[i4];
            if (i2 != this.P) {
                throw new ConcurrentModificationException();
            }
            if (!(iArr2.length == 0)) {
                AbstractC6140ni.j(0, iArr.length, 6, iArr, iArr2);
                AbstractC6140ni.l(objArr, this.O, 0, objArr.length, 6);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.N;
            int i5 = i3 + 1;
            AbstractC6140ni.g(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.O;
            AbstractC6140ni.i(objArr2, objArr2, i5, i3, i2);
        }
        int i6 = this.P;
        if (i2 == i6) {
            int[] iArr4 = this.N;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.O[i3] = obj;
                this.P = i6 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.P;
        int i = this.P;
        int[] iArr = this.N;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.O;
            int[] iArr2 = new int[size];
            this.N = iArr2;
            this.O = new Object[size];
            if (i > 0) {
                AbstractC6140ni.j(0, i, 6, iArr, iArr2);
                AbstractC6140ni.l(objArr, this.O, 0, this.P, 6);
            }
        }
        if (this.P != i) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.P != 0) {
            this.N = AbstractC3539dJ2.a;
            this.O = AbstractC3539dJ2.c;
            this.P = 0;
        }
        if (this.P != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? NT2.d(this, null, 0) : NT2.d(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object d(int i) {
        int i2 = this.P;
        Object[] objArr = this.O;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
        } else {
            int i3 = i2 - 1;
            int[] iArr = this.N;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i3) {
                    int i4 = i + 1;
                    AbstractC6140ni.g(i, i4, i2, iArr, iArr);
                    Object[] objArr2 = this.O;
                    AbstractC6140ni.i(objArr2, objArr2, i, i4, i2);
                }
                this.O[i3] = null;
            } else {
                int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
                int[] iArr2 = new int[i5];
                this.N = iArr2;
                this.O = new Object[i5];
                if (i > 0) {
                    AbstractC6140ni.j(0, i, 6, iArr, iArr2);
                    AbstractC6140ni.l(objArr, this.O, 0, i, 6);
                }
                if (i < i3) {
                    int i6 = i + 1;
                    AbstractC6140ni.g(i, i6, i2, iArr, this.N);
                    AbstractC6140ni.i(objArr, this.O, i, i6, i2);
                }
            }
            if (i2 != this.P) {
                throw new ConcurrentModificationException();
            }
            this.P = i3;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.P == ((Set) obj).size()) {
            try {
                int i = this.P;
                for (int i2 = 0; i2 < i; i2++) {
                    if (((Set) obj).contains(this.O[i2])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.N;
        int i = this.P;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.P <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C4388gi(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int d = obj == null ? NT2.d(this, null, 0) : NT2.d(this, obj, obj.hashCode());
        if (d < 0) {
            return false;
        }
        d(d);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.P - 1; -1 < i; i--) {
            if (!SK.D(collection, this.O[i])) {
                d(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.P;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.O;
        int i = this.P;
        PT2.a(i, objArr.length);
        return Arrays.copyOfRange(objArr, 0, i);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.P * 14);
        sb.append('{');
        int i = this.P;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.O[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        int i = this.P;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        AbstractC6140ni.i(this.O, objArr, 0, 0, this.P);
        return objArr;
    }

    public C5890mi() {
        this(0);
    }
}
