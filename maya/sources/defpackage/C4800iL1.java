package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* renamed from: iL1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4800iL1 extends AbstractC3708e0 implements RandomAccess {
    public final Object[] N;
    public final int O;
    public int P;
    public int Q;

    public C4800iL1(Object[] objArr, int i) {
        this.N = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("ring buffer filled size should not be negative but it is ", i).toString());
        }
        if (i <= objArr.length) {
            this.O = objArr.length;
            this.Q = i;
        } else {
            StringBuilder h = AbstractC1815Rl1.h("ring buffer filled size: ", i, " cannot be larger than the buffer size: ");
            h.append(objArr.length);
            throw new IllegalArgumentException(h.toString().toString());
        }
    }

    @Override // defpackage.J
    public final int d() {
        return this.Q;
    }

    public final void e(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("n shouldn't be negative but it is ", i).toString());
        }
        if (i > this.Q) {
            StringBuilder h = AbstractC1815Rl1.h("n shouldn't be greater than the buffer size: n = ", i, ", size = ");
            h.append(this.Q);
            throw new IllegalArgumentException(h.toString().toString());
        }
        if (i > 0) {
            int i2 = this.P;
            int i3 = this.O;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.N;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.P = i4;
            this.Q -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int d = d();
        if (i < 0 || i >= d) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, d, "index: ", ", size: "));
        }
        return this.N[(this.P + i) % this.O];
    }

    @Override // defpackage.AbstractC3708e0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C4549hL1(this);
    }

    @Override // defpackage.J, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // defpackage.J, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        int length = objArr.length;
        int i = this.Q;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.Q;
        int i3 = this.P;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.N;
            if (i5 >= i2 || i3 >= this.O) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }
}
