package defpackage;

import java.util.NoSuchElementException;

/* renamed from: st1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7435st1 extends AbstractC3959f0 {
    public final Object[] P;
    public final C6171np2 Q;

    public C7435st1(Object[] objArr, Object[] objArr2, int i, int i2, int i3) {
        super(i, i2);
        this.P = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.Q = new C6171np2(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        C6171np2 c6171np2 = this.Q;
        if (c6171np2.hasNext()) {
            this.N++;
            return c6171np2.next();
        }
        int i = this.N;
        this.N = i + 1;
        return this.P[i - c6171np2.O];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.N;
        C6171np2 c6171np2 = this.Q;
        int i2 = c6171np2.O;
        if (i <= i2) {
            this.N = i - 1;
            return c6171np2.previous();
        }
        int i3 = i - 1;
        this.N = i3;
        return this.P[i3 - i2];
    }
}
