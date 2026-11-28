package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: fO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4060fO2 extends AbstractC5551lL2 implements RandomAccess {
    public static final C4060fO2 Q = new C4060fO2(new Object[0], 0, false);
    public Object[] O;
    public int P;

    public C4060fO2(Object[] objArr, int i, boolean z) {
        super(z);
        this.O = objArr;
        this.P = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i >= 0 && i <= (i2 = this.P)) {
            int i3 = i + 1;
            Object[] objArr = this.O;
            if (i2 < objArr.length) {
                System.arraycopy(objArr, i, objArr, i3, i2 - i);
            } else {
                Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i);
                System.arraycopy(this.O, i, objArr2, i3, this.P - i);
                this.O = objArr2;
            }
            this.O[i] = obj;
            this.P++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, this.P, "Index:", ", Size:"));
    }

    @Override // defpackage.VM2
    public final /* bridge */ /* synthetic */ VM2 b(int i) {
        if (i >= this.P) {
            return new C4060fO2(Arrays.copyOf(this.O, i), this.P, true);
        }
        throw new IllegalArgumentException();
    }

    public final void g(int i) {
        if (i < 0 || i >= this.P) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, this.P, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        g(i);
        return this.O[i];
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        g(i);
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
        g(i);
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

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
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
}
