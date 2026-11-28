package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class KM2 extends AbstractC5551lL2 implements RandomAccess, TM2 {
    public static final KM2 Q = new KM2(0, new int[0], false);
    public int[] O;
    public int P;

    public KM2(int i, int[] iArr, boolean z) {
        super(z);
        this.O = iArr;
        this.P = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        d();
        if (i >= 0 && i <= (i2 = this.P)) {
            int i3 = i + 1;
            int[] iArr = this.O;
            if (i2 < iArr.length) {
                System.arraycopy(iArr, i, iArr, i3, i2 - i);
            } else {
                int[] iArr2 = new int[((i2 * 3) / 2) + 1];
                System.arraycopy(iArr, 0, iArr2, 0, i);
                System.arraycopy(this.O, i, iArr2, i3, this.P - i);
                this.O = iArr2;
            }
            this.O[i] = intValue;
            this.P++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, this.P, "Index:", ", Size:"));
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        Charset charset = XM2.a;
        collection.getClass();
        if (!(collection instanceof KM2)) {
            return super.addAll(collection);
        }
        KM2 km2 = (KM2) collection;
        int i = km2.P;
        if (i == 0) {
            return false;
        }
        int i2 = this.P;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.O;
        if (i3 > iArr.length) {
            this.O = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(km2.O, 0, this.O, this.P, km2.P);
        this.P = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.VM2
    public final /* bridge */ /* synthetic */ VM2 b(int i) {
        if (i < this.P) {
            throw new IllegalArgumentException();
        }
        return new KM2(this.P, Arrays.copyOf(this.O, i), true);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KM2)) {
            return super.equals(obj);
        }
        KM2 km2 = (KM2) obj;
        if (this.P != km2.P) {
            return false;
        }
        int[] iArr = km2.O;
        for (int i = 0; i < this.P; i++) {
            if (this.O[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int g(int i) {
        i(i);
        return this.O[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Integer.valueOf(this.O[i]);
    }

    public final void h(int i) {
        d();
        int i2 = this.P;
        int[] iArr = this.O;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.O = iArr2;
        }
        int[] iArr3 = this.O;
        int i3 = this.P;
        this.P = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.P; i2++) {
            i = (i * 31) + this.O[i2];
        }
        return i;
    }

    public final void i(int i) {
        if (i < 0 || i >= this.P) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, this.P, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.P;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.O[i2] == intValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        i(i);
        int[] iArr = this.O;
        int i2 = iArr[i];
        if (i < this.P - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.P--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.O;
        System.arraycopy(iArr, i2, iArr, i, this.P - i2);
        this.P -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        d();
        i(i);
        int[] iArr = this.O;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Integer) obj).intValue());
        return true;
    }
}
