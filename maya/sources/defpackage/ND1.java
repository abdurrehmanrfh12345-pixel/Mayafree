package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class ND1 extends AbstractC5963n0 implements RandomAccess {
    public static final ND1 Q;
    public Object[] O;
    public int P;

    static {
        ND1 nd1 = new ND1(new Object[0], 0);
        Q = nd1;
        nd1.N = false;
    }

    public ND1(Object[] objArr, int i) {
        this.O = objArr;
        this.P = i;
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i = this.P;
        Object[] objArr = this.O;
        if (i == objArr.length) {
            this.O = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.O;
        int i2 = this.P;
        this.P = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.P) {
            StringBuilder h = AbstractC1815Rl1.h("Index:", i, ", Size:");
            h.append(this.P);
            throw new IndexOutOfBoundsException(h.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        e(i);
        return this.O[i];
    }

    @Override // defpackage.InterfaceC1762Qy0
    public final InterfaceC1762Qy0 mutableCopyWithCapacity(int i) {
        if (i >= this.P) {
            return new ND1(Arrays.copyOf(this.O, i), this.P);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.AbstractC5963n0, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        e(i);
        Object[] objArr = this.O;
        Object obj = objArr[i];
        if (i < this.P - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.P--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        e(i);
        Object[] objArr = this.O;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i >= 0 && i <= (i2 = this.P)) {
            Object[] objArr = this.O;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
            } else {
                Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.O, i, objArr2, i + 1, this.P - i);
                this.O = objArr2;
            }
            this.O[i] = obj;
            this.P++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder h = AbstractC1815Rl1.h("Index:", i, ", Size:");
        h.append(this.P);
        throw new IndexOutOfBoundsException(h.toString());
    }
}
