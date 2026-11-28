package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: tt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7685tt1 extends AbstractC3959f0 {
    public final C7185rt1 P;
    public int Q;
    public C6171np2 R;
    public int S;

    public C7685tt1(C7185rt1 c7185rt1, int i) {
        super(i, c7185rt1.d());
        this.P = c7185rt1;
        this.Q = c7185rt1.i();
        this.S = -1;
        b();
    }

    public final void a() {
        if (this.Q != this.P.i()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // defpackage.AbstractC3959f0, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.N;
        C7185rt1 c7185rt1 = this.P;
        c7185rt1.add(i, obj);
        this.N++;
        this.O = c7185rt1.d();
        this.Q = c7185rt1.i();
        this.S = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void b() {
        C7185rt1 c7185rt1 = this.P;
        Object[] objArr = c7185rt1.S;
        if (objArr == null) {
            this.R = null;
            return;
        }
        int i = (c7185rt1.U - 1) & (-32);
        int i2 = this.N;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (c7185rt1.Q / 5) + 1;
        C6171np2 c6171np2 = this.R;
        if (c6171np2 == null) {
            this.R = new C6171np2(objArr, i2, i, i3);
            return;
        }
        c6171np2.N = i2;
        c6171np2.O = i;
        c6171np2.P = i3;
        if (c6171np2.Q.length < i3) {
            c6171np2.Q = new Object[i3];
        }
        c6171np2.Q[0] = objArr;
        ?? r6 = i2 == i ? 1 : 0;
        c6171np2.R = r6;
        c6171np2.b(i2 - r6, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.N;
        this.S = i;
        C6171np2 c6171np2 = this.R;
        C7185rt1 c7185rt1 = this.P;
        if (c6171np2 == null) {
            Object[] objArr = c7185rt1.T;
            this.N = i + 1;
            return objArr[i];
        }
        if (c6171np2.hasNext()) {
            this.N++;
            return c6171np2.next();
        }
        Object[] objArr2 = c7185rt1.T;
        int i2 = this.N;
        this.N = i2 + 1;
        return objArr2[i2 - c6171np2.O];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.N;
        this.S = i - 1;
        C6171np2 c6171np2 = this.R;
        C7185rt1 c7185rt1 = this.P;
        if (c6171np2 == null) {
            Object[] objArr = c7185rt1.T;
            int i2 = i - 1;
            this.N = i2;
            return objArr[i2];
        }
        int i3 = c6171np2.O;
        if (i <= i3) {
            this.N = i - 1;
            return c6171np2.previous();
        }
        Object[] objArr2 = c7185rt1.T;
        int i4 = i - 1;
        this.N = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.AbstractC3959f0, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.S;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C7185rt1 c7185rt1 = this.P;
        c7185rt1.e(i);
        int i2 = this.S;
        if (i2 < this.N) {
            this.N = i2;
        }
        this.O = c7185rt1.d();
        this.Q = c7185rt1.i();
        this.S = -1;
        b();
    }

    @Override // defpackage.AbstractC3959f0, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.S;
        if (i == -1) {
            throw new IllegalStateException();
        }
        C7185rt1 c7185rt1 = this.P;
        c7185rt1.set(i, obj);
        this.Q = c7185rt1.i();
        b();
    }
}
