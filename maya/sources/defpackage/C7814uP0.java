package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: uP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7814uP0 extends AbstractCollection implements Collection, QA0 {
    public final /* synthetic */ int N;
    public final Object O;

    public /* synthetic */ C7814uP0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.N) {
            case 0:
                ((C7314sP0) this.O).clear();
                return;
            default:
                ((C4183ft1) this.O).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                return ((C7314sP0) this.O).containsValue(obj);
            default:
                return ((C4183ft1) this.O).containsValue(obj);
        }
    }

    public final int d() {
        switch (this.N) {
            case 0:
                return ((C7314sP0) this.O).V;
            default:
                C4183ft1 c4183ft1 = (C4183ft1) this.O;
                c4183ft1.getClass();
                return c4183ft1.S;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.N) {
            case 0:
                return ((C7314sP0) this.O).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                C7314sP0 c7314sP0 = (C7314sP0) this.O;
                c7314sP0.getClass();
                return new C6815qP0(c7314sP0, 2);
            default:
                AbstractC6671pp2[] abstractC6671pp2Arr = new AbstractC6671pp2[8];
                for (int i = 0; i < 8; i++) {
                    abstractC6671pp2Arr[i] = new C6921qp2(2);
                }
                return new C4434gt1((C4183ft1) this.O, abstractC6671pp2Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        int i;
        switch (this.N) {
            case 0:
                C7314sP0 c7314sP0 = (C7314sP0) this.O;
                c7314sP0.c();
                int i2 = c7314sP0.S;
                while (true) {
                    i = -1;
                    i2--;
                    if (i2 >= 0) {
                        if (c7314sP0.P[i2] >= 0 && TX2.b(c7314sP0.O[i2], obj)) {
                            i = i2;
                        }
                    }
                }
                if (i < 0) {
                    return false;
                }
                c7314sP0.j(i);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.N) {
            case 0:
                ((C7314sP0) this.O).c();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.N) {
            case 0:
                ((C7314sP0) this.O).c();
                return super.retainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }
}
