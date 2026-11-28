package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: nI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6039nI2 extends AbstractC4789iI2 implements ListIterator {
    public final int O;
    public int P;
    public final AbstractC8288wI2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6039nI2(AbstractC8288wI2 abstractC8288wI2, int i) {
        super(1);
        int size = abstractC8288wI2.size();
        AbstractC8848yX2.e(i, size);
        this.O = size;
        this.P = i;
        this.Q = abstractC8288wI2;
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
