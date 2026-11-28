package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: qU1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6836qU1 extends AbstractC4961j0 implements Serializable {
    public static final C6836qU1 O;
    public final C7314sP0 N;

    static {
        C7314sP0 c7314sP0 = C7314sP0.a0;
        O = new C6836qU1(C7314sP0.a0);
    }

    public C6836qU1(C7314sP0 c7314sP0) {
        this.N = c7314sP0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.N.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        this.N.c();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.N.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.N.containsKey(obj);
    }

    @Override // defpackage.AbstractC4961j0
    public final int d() {
        return this.N.V;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.N.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C7314sP0 c7314sP0 = this.N;
        c7314sP0.getClass();
        return new C6815qP0(c7314sP0, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C7314sP0 c7314sP0 = this.N;
        c7314sP0.c();
        int f = c7314sP0.f(obj);
        if (f < 0) {
            f = -1;
        } else {
            c7314sP0.j(f);
        }
        return f >= 0;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        this.N.c();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        this.N.c();
        return super.retainAll(collection);
    }

    public C6836qU1() {
        this(new C7314sP0());
    }
}
