package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: et1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3932et1 implements Iterator, PA0 {
    public final AbstractC6671pp2[] N;
    public int O;
    public boolean P = true;

    public AbstractC3932et1(C6421op2 c6421op2, AbstractC6671pp2[] abstractC6671pp2Arr) {
        this.N = abstractC6671pp2Arr;
        abstractC6671pp2Arr[0].a(c6421op2.d, Integer.bitCount(c6421op2.a) * 2, 0);
        this.O = 0;
        a();
    }

    public final void a() {
        int i = this.O;
        AbstractC6671pp2[] abstractC6671pp2Arr = this.N;
        AbstractC6671pp2 abstractC6671pp2 = abstractC6671pp2Arr[i];
        if (abstractC6671pp2.P < abstractC6671pp2.O) {
            return;
        }
        while (-1 < i) {
            int b = b(i);
            if (b == -1) {
                AbstractC6671pp2 abstractC6671pp22 = abstractC6671pp2Arr[i];
                int i2 = abstractC6671pp22.P;
                Object[] objArr = abstractC6671pp22.N;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    abstractC6671pp22.P = i2 + 1;
                    b = b(i);
                }
            }
            if (b != -1) {
                this.O = b;
                return;
            }
            if (i > 0) {
                AbstractC6671pp2 abstractC6671pp23 = abstractC6671pp2Arr[i - 1];
                int i3 = abstractC6671pp23.P;
                int length2 = abstractC6671pp23.N.length;
                abstractC6671pp23.P = i3 + 1;
            }
            abstractC6671pp2Arr[i].a(C6421op2.e.d, 0, 0);
            i--;
        }
        this.P = false;
    }

    public final int b(int i) {
        AbstractC6671pp2[] abstractC6671pp2Arr = this.N;
        AbstractC6671pp2 abstractC6671pp2 = abstractC6671pp2Arr[i];
        int i2 = abstractC6671pp2.P;
        if (i2 < abstractC6671pp2.O) {
            return i;
        }
        Object[] objArr = abstractC6671pp2.N;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        C6421op2 c6421op2 = (C6421op2) objArr[i2];
        if (i == 6) {
            AbstractC6671pp2 abstractC6671pp22 = abstractC6671pp2Arr[i + 1];
            Object[] objArr2 = c6421op2.d;
            abstractC6671pp22.a(objArr2, objArr2.length, 0);
        } else {
            abstractC6671pp2Arr[i + 1].a(c6421op2.d, Integer.bitCount(c6421op2.a) * 2, 0);
        }
        return b(i + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.P) {
            throw new NoSuchElementException();
        }
        Object next = this.N[this.O].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
