package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class UK2 extends AbstractMap implements Serializable {
    public static final Object W = new Object();
    public transient Object N;
    public transient int[] O;
    public transient Object[] P;
    public transient Object[] Q;
    public transient int R = Math.min(Math.max(12, 1), 1073741823);
    public transient int S;
    public transient KK2 T;
    public transient KK2 U;
    public transient RK2 V;

    public final int[] a() {
        int[] iArr = this.O;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] b() {
        Object[] objArr = this.P;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] c() {
        Object[] objArr = this.Q;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (f()) {
            return;
        }
        this.R += 32;
        Map d = d();
        if (d != null) {
            this.R = Math.min(Math.max(size(), 3), 1073741823);
            d.clear();
            this.N = null;
            this.S = 0;
            return;
        }
        Arrays.fill(b(), 0, this.S, (Object) null);
        Arrays.fill(c(), 0, this.S, (Object) null);
        Object obj = this.N;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.S, 0);
        this.S = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map d = d();
        return d != null ? d.containsKey(obj) : i(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map d = d();
        if (d != null) {
            return d.containsValue(obj);
        }
        for (int i = 0; i < this.S; i++) {
            if (PU2.d(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.N;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i, int i2) {
        Object obj = this.N;
        Objects.requireNonNull(obj);
        int[] a = a();
        Object[] b = b();
        Object[] c = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            b[i] = null;
            c[i] = null;
            a[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = b[i3];
        b[i] = obj2;
        c[i] = c[i3];
        b[i3] = null;
        c[i3] = null;
        a[i] = a[i3];
        a[i3] = 0;
        int k = XU2.k(obj2) & i2;
        int k2 = VU2.k(k, obj);
        if (k2 == size) {
            VU2.n(obj, k, i4);
            return;
        }
        while (true) {
            int i5 = k2 - 1;
            int i6 = a[i5];
            int i7 = i6 & i2;
            if (i7 == size) {
                a[i5] = (i6 & (~i2)) | (i2 & i4);
                return;
            }
            k2 = i7;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        KK2 kk2 = this.U;
        if (kk2 != null) {
            return kk2;
        }
        KK2 kk22 = new KK2(this, 0);
        this.U = kk22;
        return kk22;
    }

    public final boolean f() {
        return this.N == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map d = d();
        if (d != null) {
            return d.get(obj);
        }
        int i = i(obj);
        if (i == -1) {
            return null;
        }
        return c()[i];
    }

    public final int h() {
        return (1 << (this.R & 31)) - 1;
    }

    public final int i(Object obj) {
        if (f()) {
            return -1;
        }
        int k = XU2.k(obj);
        int h = h();
        Object obj2 = this.N;
        Objects.requireNonNull(obj2);
        int k2 = VU2.k(k & h, obj2);
        if (k2 != 0) {
            int i = ~h;
            int i2 = k & i;
            do {
                int i3 = k2 - 1;
                int i4 = a()[i3];
                if ((i4 & i) == i2 && PU2.d(obj, b()[i3])) {
                    return i3;
                }
                k2 = i4 & h;
            } while (k2 != 0);
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int j(int i, int i2, int i3, int i4) {
        int i5 = i2 - 1;
        Object m = VU2.m(i2);
        if (i4 != 0) {
            VU2.n(m, i3 & i5, i4 + 1);
        }
        Object obj = this.N;
        Objects.requireNonNull(obj);
        int[] a = a();
        for (int i6 = 0; i6 <= i; i6++) {
            int k = VU2.k(i6, obj);
            while (k != 0) {
                int i7 = k - 1;
                int i8 = a[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int k2 = VU2.k(i10, m);
                VU2.n(m, i10, k);
                a[i7] = ((~i5) & i9) | (k2 & i5);
                k = i8 & i;
            }
        }
        this.N = m;
        this.R = ((32 - Integer.numberOfLeadingZeros(i5)) & 31) | (this.R & (-32));
        return i5;
    }

    public final Object k(Object obj) {
        if (!f()) {
            int h = h();
            Object obj2 = this.N;
            Objects.requireNonNull(obj2);
            int j = VU2.j(obj, null, h, obj2, a(), b(), null);
            if (j != -1) {
                Object obj3 = c()[j];
                e(j, h);
                this.S--;
                this.R += 32;
                return obj3;
            }
        }
        return W;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        KK2 kk2 = this.T;
        if (kk2 != null) {
            return kk2;
        }
        KK2 kk22 = new KK2(this, 1);
        this.T = kk22;
        return kk22;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int min;
        int i = -1;
        if (f()) {
            RU2.i("Arrays already allocated", f());
            int i2 = this.R;
            int max = Math.max(i2 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.N = VU2.m(max2);
            this.R = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.R & (-32));
            this.O = new int[i2];
            this.P = new Object[i2];
            this.Q = new Object[i2];
        }
        Map d = d();
        if (d != null) {
            return d.put(obj, obj2);
        }
        int[] a = a();
        Object[] b = b();
        Object[] c = c();
        int i3 = this.S;
        int i4 = i3 + 1;
        int k = XU2.k(obj);
        int h = h();
        int i5 = k & h;
        Object obj3 = this.N;
        Objects.requireNonNull(obj3);
        int k2 = VU2.k(i5, obj3);
        if (k2 != 0) {
            int i6 = ~h;
            int i7 = k & i6;
            int i8 = 0;
            while (true) {
                int i9 = k2 + i;
                int i10 = a[i9];
                int i11 = i10 & i6;
                if (i11 == i7 && PU2.d(obj, b[i9])) {
                    Object obj4 = c[i9];
                    c[i9] = obj2;
                    return obj4;
                }
                int i12 = i10 & h;
                int i13 = i7;
                int i14 = i8 + 1;
                if (i12 != 0) {
                    k2 = i12;
                    i8 = i14;
                    i7 = i13;
                    i = -1;
                } else {
                    if (i14 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(h() + 1, 1.0f);
                        int i15 = isEmpty() ? -1 : 0;
                        while (i15 >= 0) {
                            linkedHashMap.put(b()[i15], c()[i15]);
                            int i16 = i15 + 1;
                            i15 = i16 < this.S ? i16 : -1;
                        }
                        this.N = linkedHashMap;
                        this.O = null;
                        this.P = null;
                        this.Q = null;
                        this.R += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i4 > h) {
                        h = j(h, (h + 1) * (h < 32 ? 4 : 2), k, i3);
                    } else {
                        a[i9] = (i4 & h) | i11;
                    }
                }
            }
        } else if (i4 > h) {
            h = j(h, (h + 1) * (h < 32 ? 4 : 2), k, i3);
        } else {
            Object obj5 = this.N;
            Objects.requireNonNull(obj5);
            VU2.n(obj5, i5, i4);
        }
        int length = a().length;
        if (i4 > length && (min = Math.min(1073741823, 1 | (Math.max(1, length >>> 1) + length))) != length) {
            this.O = Arrays.copyOf(a(), min);
            this.P = Arrays.copyOf(b(), min);
            this.Q = Arrays.copyOf(c(), min);
        }
        a()[i3] = (~h) & k;
        b()[i3] = obj;
        c()[i3] = obj2;
        this.S = i4;
        this.R += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map d = d();
        if (d != null) {
            return d.remove(obj);
        }
        Object k = k(obj);
        if (k == W) {
            return null;
        }
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map d = d();
        return d != null ? d.size() : this.S;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        RK2 rk2 = this.V;
        if (rk2 != null) {
            return rk2;
        }
        RK2 rk22 = new RK2(this);
        this.V = rk22;
        return rk22;
    }
}
