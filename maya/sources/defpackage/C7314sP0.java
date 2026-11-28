package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: sP0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7314sP0 implements Map, Serializable, TA0 {
    public static final C7314sP0 a0;
    public Object[] N;
    public Object[] O;
    public int[] P;
    public int[] Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public C7564tP0 W;
    public C7814uP0 X;
    public C7564tP0 Y;
    public boolean Z;

    static {
        C7314sP0 c7314sP0 = new C7314sP0(0);
        c7314sP0.Z = true;
        a0 = c7314sP0;
    }

    public C7314sP0() {
        this(8);
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int h = h(obj);
            int i = this.R * 2;
            int length = this.Q.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.Q;
                int i3 = iArr[h];
                if (i3 <= 0) {
                    int i4 = this.S;
                    Object[] objArr = this.N;
                    if (i4 < objArr.length) {
                        int i5 = i4 + 1;
                        this.S = i5;
                        objArr[i4] = obj;
                        this.P[i4] = h;
                        iArr[h] = i5;
                        this.V++;
                        this.U++;
                        if (i2 > this.R) {
                            this.R = i2;
                        }
                        return i4;
                    }
                    e(1);
                } else {
                    if (TX2.b(this.N[i3 - 1], obj)) {
                        return -i3;
                    }
                    i2++;
                    if (i2 > i) {
                        i(this.Q.length * 2);
                        break;
                    }
                    h = h == 0 ? this.Q.length - 1 : h - 1;
                }
            }
        }
    }

    public final C7314sP0 b() {
        c();
        this.Z = true;
        return this.V > 0 ? this : a0;
    }

    public final void c() {
        if (this.Z) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        C8954yy0 it = new C8704xy0(0, this.S - 1, 1).iterator();
        while (it.P) {
            int a = it.a();
            int[] iArr = this.P;
            int i = iArr[a];
            if (i >= 0) {
                this.Q[i] = 0;
                iArr[a] = -1;
            }
        }
        AZ2.b(this.N, 0, this.S);
        Object[] objArr = this.O;
        if (objArr != null) {
            AZ2.b(objArr, 0, this.S);
        }
        this.V = 0;
        this.S = 0;
        this.U++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return f(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        int i;
        int i2 = this.S;
        while (true) {
            i = -1;
            i2--;
            if (i2 >= 0) {
                if (this.P[i2] >= 0 && TX2.b(this.O[i2], obj)) {
                    i = i2;
                    break;
                }
            } else {
                break;
            }
        }
        return i >= 0;
    }

    public final boolean d(Collection collection) {
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int f = f(entry.getKey());
                    if (!(f < 0 ? false : TX2.b(this.O[f], entry.getValue()))) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void e(int i) {
        Object[] objArr = this.N;
        int length = objArr.length;
        int i2 = this.S;
        int i3 = length - i2;
        int i4 = i2 - this.V;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            i(this.Q.length);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Reader.READ_DONE : 2147483639;
            }
            this.N = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.O;
            this.O = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.P = Arrays.copyOf(this.P, i6);
            if (i6 < 1) {
                i6 = 1;
            }
            int highestOneBit = Integer.highestOneBit(i6 * 3);
            if (highestOneBit > this.Q.length) {
                i(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C7564tP0 c7564tP0 = this.Y;
        if (c7564tP0 != null) {
            return c7564tP0;
        }
        C7564tP0 c7564tP02 = new C7564tP0(this, 0);
        this.Y = c7564tP02;
        return c7564tP02;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.V != map.size() || !d(map.entrySet())) {
                }
            }
            return false;
        }
        return true;
    }

    public final int f(Object obj) {
        int h = h(obj);
        int i = this.R;
        while (true) {
            int i2 = this.Q[h];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (TX2.b(this.N[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            h = h == 0 ? this.Q.length - 1 : h - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int f = f(obj);
        if (f < 0) {
            return null;
        }
        return this.O[f];
    }

    public final int h(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.T;
    }

    @Override // java.util.Map
    public final int hashCode() {
        C6815qP0 c6815qP0 = new C6815qP0(this, 0);
        int i = 0;
        while (c6815qP0.hasNext()) {
            int i2 = c6815qP0.N;
            C7314sP0 c7314sP0 = (C7314sP0) c6815qP0.Q;
            if (i2 >= c7314sP0.S) {
                throw new NoSuchElementException();
            }
            c6815qP0.N = i2 + 1;
            c6815qP0.O = i2;
            Object obj = c7314sP0.N[i2];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object obj2 = c7314sP0.O[c6815qP0.O];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            c6815qP0.e();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0066, code lost:
    
        r3[r0] = r7;
        r6.P[r2] = r0;
        r2 = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i) {
        int i2;
        this.U++;
        int i3 = 0;
        if (this.S > this.V) {
            Object[] objArr = this.O;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i2 = this.S;
                if (i4 >= i2) {
                    break;
                }
                if (this.P[i4] >= 0) {
                    Object[] objArr2 = this.N;
                    objArr2[i5] = objArr2[i4];
                    if (objArr != null) {
                        objArr[i5] = objArr[i4];
                    }
                    i5++;
                }
                i4++;
            }
            AZ2.b(this.N, i5, i2);
            if (objArr != null) {
                AZ2.b(objArr, i5, this.S);
            }
            this.S = i5;
        }
        int[] iArr = this.Q;
        if (i != iArr.length) {
            this.Q = new int[i];
            this.T = Integer.numberOfLeadingZeros(i) + 1;
        } else {
            Arrays.fill(iArr, 0, iArr.length, 0);
        }
        while (i3 < this.S) {
            int i6 = i3 + 1;
            int h = h(this.N[i3]);
            int i7 = this.R;
            while (true) {
                int[] iArr2 = this.Q;
                if (iArr2[h] == 0) {
                    break;
                }
                i7--;
                if (i7 < 0) {
                    throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                }
                h = h == 0 ? iArr2.length - 1 : h - 1;
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.V == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[LOOP:0: B:5:0x0019->B:22:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i) {
        this.N[i] = null;
        int i2 = this.P[i];
        int i3 = this.R * 2;
        int length = this.Q.length / 2;
        if (i3 > length) {
            i3 = length;
        }
        int i4 = i3;
        int i5 = 0;
        int i6 = i2;
        while (true) {
            i2 = i2 == 0 ? this.Q.length - 1 : i2 - 1;
            i5++;
            if (i5 > this.R) {
                this.Q[i6] = 0;
                break;
            }
            int[] iArr = this.Q;
            int i7 = iArr[i2];
            if (i7 == 0) {
                iArr[i6] = 0;
                break;
            }
            if (i7 < 0) {
                iArr[i6] = -1;
            } else {
                int i8 = i7 - 1;
                int h = h(this.N[i8]) - i2;
                int[] iArr2 = this.Q;
                if ((h & (iArr2.length - 1)) >= i5) {
                    iArr2[i6] = i7;
                    this.P[i8] = i6;
                }
                i4--;
                if (i4 >= 0) {
                    this.Q[i6] = -1;
                    break;
                }
            }
            i6 = i2;
            i5 = 0;
            i4--;
            if (i4 >= 0) {
            }
        }
        this.P[i] = -1;
        this.V--;
        this.U++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C7564tP0 c7564tP0 = this.W;
        if (c7564tP0 != null) {
            return c7564tP0;
        }
        C7564tP0 c7564tP02 = new C7564tP0(this, 1);
        this.W = c7564tP02;
        return c7564tP02;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a = a(obj);
        Object[] objArr = this.O;
        if (objArr == null) {
            int length = this.N.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.".toString());
            }
            objArr = new Object[length];
            this.O = objArr;
        }
        if (a >= 0) {
            objArr[a] = obj2;
            return null;
        }
        int i = (-a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        e(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a = a(entry.getKey());
            Object[] objArr = this.O;
            if (objArr == null) {
                int length = this.N.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.".toString());
                }
                objArr = new Object[length];
                this.O = objArr;
            }
            if (a >= 0) {
                objArr[a] = entry.getValue();
            } else {
                int i = (-a) - 1;
                if (!TX2.b(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int f = f(obj);
        if (f < 0) {
            f = -1;
        } else {
            j(f);
        }
        if (f < 0) {
            return null;
        }
        Object[] objArr = this.O;
        Object obj2 = objArr[f];
        objArr[f] = null;
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.V;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.V * 3) + 2);
        sb.append("{");
        C6815qP0 c6815qP0 = new C6815qP0(this, 0);
        int i = 0;
        while (c6815qP0.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = c6815qP0.N;
            C7314sP0 c7314sP0 = (C7314sP0) c6815qP0.Q;
            if (i2 >= c7314sP0.S) {
                throw new NoSuchElementException();
            }
            c6815qP0.N = i2 + 1;
            c6815qP0.O = i2;
            Object obj = c7314sP0.N[i2];
            if (obj == c7314sP0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object obj2 = c7314sP0.O[c6815qP0.O];
            if (obj2 == c7314sP0) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            c6815qP0.e();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C7814uP0 c7814uP0 = this.X;
        if (c7814uP0 != null) {
            return c7814uP0;
        }
        C7814uP0 c7814uP02 = new C7814uP0(this, 0);
        this.X = c7814uP02;
        return c7814uP02;
    }

    public C7314sP0(int i) {
        if (i >= 0) {
            Object[] objArr = new Object[i];
            int[] iArr = new int[i];
            int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
            this.N = objArr;
            this.O = null;
            this.P = iArr;
            this.Q = new int[highestOneBit];
            this.R = 2;
            this.S = 0;
            this.T = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }
}
