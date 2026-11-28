package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: tP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7564tP0 extends AbstractC4961j0 {
    public final /* synthetic */ int N;
    public final C7314sP0 O;

    public /* synthetic */ C7564tP0(C7314sP0 c7314sP0, int i) {
        this.N = i;
        this.O = c7314sP0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.N) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.N) {
            case 0:
                this.O.clear();
                return;
            default:
                this.O.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C7314sP0 c7314sP0 = this.O;
                c7314sP0.getClass();
                int f = c7314sP0.f(entry.getKey());
                if (f < 0) {
                    return false;
                }
                return TX2.b(c7314sP0.O[f], entry.getValue());
            default:
                return this.O.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.N) {
            case 0:
                return this.O.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // defpackage.AbstractC4961j0
    public final int d() {
        switch (this.N) {
            case 0:
                return this.O.V;
            default:
                return this.O.V;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.N) {
            case 0:
                return this.O.isEmpty();
            default:
                return this.O.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.N) {
            case 0:
                C7314sP0 c7314sP0 = this.O;
                c7314sP0.getClass();
                return new C6815qP0(c7314sP0, 0);
            default:
                C7314sP0 c7314sP02 = this.O;
                c7314sP02.getClass();
                return new C6815qP0(c7314sP02, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.N) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                C7314sP0 c7314sP0 = this.O;
                c7314sP0.c();
                int f = c7314sP0.f(entry.getKey());
                if (f < 0 || !TX2.b(c7314sP0.O[f], entry.getValue())) {
                    return false;
                }
                c7314sP0.j(f);
                return true;
            default:
                C7314sP0 c7314sP02 = this.O;
                c7314sP02.c();
                int f2 = c7314sP02.f(obj);
                if (f2 < 0) {
                    f2 = -1;
                } else {
                    c7314sP02.j(f2);
                }
                return f2 >= 0;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.N) {
            case 0:
                this.O.c();
                return super.removeAll(collection);
            default:
                this.O.c();
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.N) {
            case 0:
                this.O.c();
                return super.retainAll(collection);
            default:
                this.O.c();
                return super.retainAll(collection);
        }
    }
}
