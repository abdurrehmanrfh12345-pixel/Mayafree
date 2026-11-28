package defpackage;

import java.util.NoSuchElementException;

/* renamed from: np2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6171np2 extends AbstractC3959f0 {
    public int P;
    public Object[] Q;
    public boolean R;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public C6171np2(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.P = i3;
        Object[] objArr2 = new Object[i3];
        this.Q = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.R = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        return ((Object[]) this.Q[this.P - 1])[this.N & 31];
    }

    public final void b(int i, int i2) {
        int i3 = (this.P - i2) * 5;
        while (i2 < this.P) {
            Object[] objArr = this.Q;
            objArr[i2] = ((Object[]) objArr[i2 - 1])[AbstractC5325kR2.i(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (AbstractC5325kR2.i(this.N, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.N, ((this.P - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object a = a();
        int i = this.N + 1;
        this.N = i;
        if (i == this.O) {
            this.R = true;
            return a;
        }
        c(0);
        return a;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.N--;
        if (this.R) {
            this.R = false;
            return a();
        }
        c(31);
        return a();
    }
}
