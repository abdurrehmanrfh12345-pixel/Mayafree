package defpackage;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* renamed from: gt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4434gt1 extends AbstractC3932et1 {
    public final C4183ft1 Q;
    public Object R;
    public boolean S;
    public int T;

    public C4434gt1(C4183ft1 c4183ft1, AbstractC6671pp2[] abstractC6671pp2Arr) {
        super(c4183ft1.P, abstractC6671pp2Arr);
        this.Q = c4183ft1;
        this.T = c4183ft1.R;
    }

    public final void c(int i, C6421op2 c6421op2, Object obj, int i2) {
        int i3 = i2 * 5;
        AbstractC6671pp2[] abstractC6671pp2Arr = this.N;
        if (i3 <= 30) {
            int g = 1 << AbstractC3066bQ2.g(i, i3);
            if (c6421op2.h(g)) {
                abstractC6671pp2Arr[i2].a(c6421op2.d, Integer.bitCount(c6421op2.a) * 2, c6421op2.f(g));
                this.O = i2;
                return;
            } else {
                int t = c6421op2.t(g);
                C6421op2 s = c6421op2.s(t);
                abstractC6671pp2Arr[i2].a(c6421op2.d, Integer.bitCount(c6421op2.a) * 2, t);
                c(i, s, obj, i2 + 1);
                return;
            }
        }
        AbstractC6671pp2 abstractC6671pp2 = abstractC6671pp2Arr[i2];
        Object[] objArr = c6421op2.d;
        abstractC6671pp2.a(objArr, objArr.length, 0);
        while (true) {
            AbstractC6671pp2 abstractC6671pp22 = abstractC6671pp2Arr[i2];
            if (TX2.b(abstractC6671pp22.N[abstractC6671pp22.P], obj)) {
                this.O = i2;
                return;
            } else {
                abstractC6671pp2Arr[i2].P += 2;
            }
        }
    }

    @Override // defpackage.AbstractC3932et1, java.util.Iterator
    public final Object next() {
        if (this.Q.R != this.T) {
            throw new ConcurrentModificationException();
        }
        if (!this.P) {
            throw new NoSuchElementException();
        }
        AbstractC6671pp2 abstractC6671pp2 = this.N[this.O];
        this.R = abstractC6671pp2.N[abstractC6671pp2.P];
        this.S = true;
        return super.next();
    }

    @Override // defpackage.AbstractC3932et1, java.util.Iterator
    public final void remove() {
        if (!this.S) {
            throw new IllegalStateException();
        }
        boolean z = this.P;
        C4183ft1 c4183ft1 = this.Q;
        if (!z) {
            AbstractC1416Np2.g(c4183ft1).remove(this.R);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            AbstractC6671pp2 abstractC6671pp2 = this.N[this.O];
            Object obj = abstractC6671pp2.N[abstractC6671pp2.P];
            AbstractC1416Np2.g(c4183ft1).remove(this.R);
            c(obj != null ? obj.hashCode() : 0, c4183ft1.P, obj, 0);
        }
        this.R = null;
        this.S = false;
        this.T = c4183ft1.R;
    }
}
