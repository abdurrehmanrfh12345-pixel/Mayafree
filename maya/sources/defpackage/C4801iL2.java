package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: iL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4801iL2 extends AbstractC4789iI2 implements ListIterator {
    public final int O;
    public int P;
    public final AbstractC6051nL2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4801iL2(AbstractC6051nL2 abstractC6051nL2, int i) {
        super(3);
        int size = abstractC6051nL2.size();
        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException(RU2.j(i, "index", size));
        }
        this.O = size;
        this.P = i;
        this.Q = abstractC6051nL2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object b(int i) {
        return this.Q.get(i);
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.P < this.O;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.P > 0;
    }

    @Override // defpackage.AbstractC4789iI2, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.P;
        this.P = i + 1;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.P;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.P - 1;
        this.P = i;
        return b(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.P - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
