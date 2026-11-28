package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: sM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7304sM2 extends AbstractC5551lL2 implements RandomAccess, RM2 {
    public static final C7304sM2 Q = new C7304sM2(new float[0], 0, false);
    public float[] O;
    public int P;

    public C7304sM2(float[] fArr, int i, boolean z) {
        super(z);
        this.O = fArr;
        this.P = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        d();
        if (i >= 0 && i <= (i2 = this.P)) {
            int i3 = i + 1;
            float[] fArr = this.O;
            if (i2 < fArr.length) {
                System.arraycopy(fArr, i, fArr, i3, i2 - i);
            } else {
                float[] fArr2 = new float[((i2 * 3) / 2) + 1];
                System.arraycopy(fArr, 0, fArr2, 0, i);
                System.arraycopy(this.O, i, fArr2, i3, this.P - i);
                this.O = fArr2;
            }
            this.O[i] = floatValue;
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
        if (!(collection instanceof C7304sM2)) {
            return super.addAll(collection);
        }
        C7304sM2 c7304sM2 = (C7304sM2) collection;
        int i = c7304sM2.P;
        if (i == 0) {
            return false;
        }
        int i2 = this.P;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.O;
        if (i3 > fArr.length) {
            this.O = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(c7304sM2.O, 0, this.O, this.P, c7304sM2.P);
        this.P = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.VM2
    public final VM2 b(int i) {
        if (i >= this.P) {
            return new C7304sM2(Arrays.copyOf(this.O, i), this.P, true);
        }
        throw new IllegalArgumentException();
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
        if (!(obj instanceof C7304sM2)) {
            return super.equals(obj);
        }
        C7304sM2 c7304sM2 = (C7304sM2) obj;
        if (this.P != c7304sM2.P) {
            return false;
        }
        float[] fArr = c7304sM2.O;
        for (int i = 0; i < this.P; i++) {
            if (Float.floatToIntBits(this.O[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final void g(float f) {
        d();
        int i = this.P;
        float[] fArr = this.O;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.O = fArr2;
        }
        float[] fArr3 = this.O;
        int i2 = this.P;
        this.P = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        h(i);
        return Float.valueOf(this.O[i]);
    }

    public final void h(int i) {
        if (i < 0 || i >= this.P) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, this.P, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.P; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.O[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i = this.P;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.O[i2] == floatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.AbstractC5551lL2, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        d();
        h(i);
        float[] fArr = this.O;
        float f = fArr[i];
        if (i < this.P - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.P--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        d();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.O;
        System.arraycopy(fArr, i2, fArr, i, this.P - i2);
        this.P -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        d();
        h(i);
        float[] fArr = this.O;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.P;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        g(((Float) obj).floatValue());
        return true;
    }
}
