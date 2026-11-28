package defpackage;

import java.util.NoSuchElementException;

/* renamed from: Vs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2257Vs extends AbstractC3959f0 {
    public final /* synthetic */ int P = 1;
    public final Object Q;

    public C2257Vs(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.Q = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = this.N;
                this.N = i + 1;
                return ((Object[]) this.Q)[i];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.N++;
                return this.Q;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.P) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i = this.N - 1;
                this.N = i;
                return ((Object[]) this.Q)[i];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.N--;
                return this.Q;
        }
    }

    public C2257Vs(Object obj, int i) {
        super(i, 1);
        this.Q = obj;
    }
}
