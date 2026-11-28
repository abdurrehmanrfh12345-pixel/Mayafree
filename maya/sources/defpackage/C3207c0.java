package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* renamed from: c0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3207c0 extends C2957b0 implements ListIterator {
    public final /* synthetic */ AbstractC3708e0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3207c0(AbstractC3708e0 abstractC3708e0, int i) {
        super(abstractC3708e0, 0);
        this.Q = abstractC3708e0;
        int d = abstractC3708e0.d();
        if (i < 0 || i > d) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, d, "index: ", ", size: "));
        }
        this.O = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.O > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.O;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.O - 1;
        this.O = i;
        return this.Q.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.O - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
