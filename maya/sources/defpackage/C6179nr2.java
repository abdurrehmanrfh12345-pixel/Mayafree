package defpackage;

import java.util.ListIterator;

/* renamed from: nr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6179nr2 implements ListIterator {
    public final ListIterator N;

    public C6179nr2(C6679pr2 c6679pr2, int i) {
        this.N = c6679pr2.N.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.N.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.N.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        return (String) this.N.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.N.nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return (String) this.N.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.N.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
