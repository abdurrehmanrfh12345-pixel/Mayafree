package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: ji, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5139ji implements Collection {
    public final /* synthetic */ C5390ki N;

    public C5139ji(C5390ki c5390ki) {
        this.N = c5390ki;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.N.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.N.a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.N.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C4388gi(this.N, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C5390ki c5390ki = this.N;
        int a = c5390ki.a(obj);
        if (a < 0) {
            return false;
        }
        c5390ki.f(a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C5390ki c5390ki = this.N;
        int i = c5390ki.P;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (collection.contains(c5390ki.i(i2))) {
                c5390ki.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C5390ki c5390ki = this.N;
        int i = c5390ki.P;
        int i2 = 0;
        boolean z = false;
        while (i2 < i) {
            if (!collection.contains(c5390ki.i(i2))) {
                c5390ki.f(i2);
                i2--;
                i--;
                z = true;
            }
            i2++;
        }
        return z;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.N.P;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C5390ki c5390ki = this.N;
        int i = c5390ki.P;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c5390ki.i(i2);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C5390ki c5390ki = this.N;
        int i = c5390ki.P;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = c5390ki.i(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
