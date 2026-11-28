package defpackage;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* loaded from: classes.dex */
public class ZY1 {
    public int[] N;
    public Object[] O;
    public int P;

    public ZY1(int i) {
        this.N = i == 0 ? AbstractC3539dJ2.a : new int[i];
        this.O = i == 0 ? AbstractC3539dJ2.c : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.P * 2;
        Object[] objArr = this.O;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.P;
        if (i2 == 0) {
            return -1;
        }
        int a = AbstractC3539dJ2.a(i2, i, this.N);
        if (a < 0 || TX2.b(obj, this.O[a << 1])) {
            return a;
        }
        int i3 = a + 1;
        while (i3 < i2 && this.N[i3] == i) {
            if (TX2.b(obj, this.O[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = a - 1; i4 >= 0 && this.N[i4] == i; i4--) {
            if (TX2.b(obj, this.O[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.P > 0) {
            this.N = AbstractC3539dJ2.a;
            this.O = AbstractC3539dJ2.c;
            this.P = 0;
        }
        if (this.P > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.P;
        if (i == 0) {
            return -1;
        }
        int a = AbstractC3539dJ2.a(i, 0, this.N);
        if (a < 0 || this.O[a << 1] == null) {
            return a;
        }
        int i2 = a + 1;
        while (i2 < i && this.N[i2] == 0) {
            if (this.O[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = a - 1; i3 >= 0 && this.N[i3] == 0; i3--) {
            if (this.O[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final Object e(int i) {
        boolean z = false;
        if (i >= 0 && i < this.P) {
            z = true;
        }
        if (z) {
            return this.O[i << 1];
        }
        VX2.c("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof ZY1) {
                int i = this.P;
                if (i != ((ZY1) obj).P) {
                    return false;
                }
                ZY1 zy1 = (ZY1) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object e = e(i2);
                    Object i3 = i(i2);
                    Object obj2 = zy1.get(e);
                    if (i3 == null) {
                        if (obj2 != null || !zy1.containsKey(e)) {
                            return false;
                        }
                    } else if (!i3.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.P != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.P;
            for (int i5 = 0; i5 < i4; i5++) {
                Object e2 = e(i5);
                Object i6 = i(i5);
                Object obj3 = ((Map) obj).get(e2);
                if (i6 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(e2)) {
                        return false;
                    }
                } else if (!i6.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        if (!(i >= 0 && i < this.P)) {
            VX2.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.O;
        int i2 = i << 1;
        Object obj = objArr[i2 + 1];
        int i3 = this.P;
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.N;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i < i4) {
                    int i5 = i + 1;
                    AbstractC6140ni.g(i, i5, i3, iArr, iArr);
                    Object[] objArr2 = this.O;
                    AbstractC6140ni.i(objArr2, objArr2, i2, i5 << 1, i3 << 1);
                }
                Object[] objArr3 = this.O;
                int i6 = i4 << 1;
                objArr3[i6] = null;
                objArr3[i6 + 1] = null;
            } else {
                int i7 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                this.N = Arrays.copyOf(iArr, i7);
                this.O = Arrays.copyOf(this.O, i7 << 1);
                if (i3 != this.P) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    AbstractC6140ni.g(0, 0, i, iArr, this.N);
                    AbstractC6140ni.i(objArr, this.O, 0, 0, i2);
                }
                if (i < i4) {
                    int i8 = i + 1;
                    AbstractC6140ni.g(i, i8, i3, iArr, this.N);
                    AbstractC6140ni.i(objArr, this.O, i2, i8 << 1, i3 << 1);
                }
            }
            if (i3 != this.P) {
                throw new ConcurrentModificationException();
            }
            this.P = i4;
        }
        return obj;
    }

    public Object get(Object obj) {
        int c = c(obj);
        if (c >= 0) {
            return this.O[(c << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int c = c(obj);
        return c >= 0 ? this.O[(c << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.P) {
            z = true;
        }
        if (!z) {
            VX2.c("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.O;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.N;
        Object[] objArr = this.O;
        int i = this.P;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final Object i(int i) {
        boolean z = false;
        if (i >= 0 && i < this.P) {
            z = true;
        }
        if (z) {
            return this.O[(i << 1) + 1];
        }
        VX2.c("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final boolean isEmpty() {
        return this.P <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.P;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int b = obj != null ? b(hashCode, obj) : d();
        if (b >= 0) {
            int i2 = (b << 1) + 1;
            Object[] objArr = this.O;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~b;
        int[] iArr = this.N;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.N = Arrays.copyOf(iArr, i4);
            this.O = Arrays.copyOf(this.O, i4 << 1);
            if (i != this.P) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.N;
            int i5 = i3 + 1;
            AbstractC6140ni.g(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.O;
            AbstractC6140ni.i(objArr2, objArr2, i5 << 1, i3 << 1, this.P << 1);
        }
        int i6 = this.P;
        if (i == i6) {
            int[] iArr3 = this.N;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.O;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.P = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int c = c(obj);
        if (c >= 0) {
            return f(c);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int c = c(obj);
        if (c >= 0) {
            return h(c, obj2);
        }
        return null;
    }

    public final int size() {
        return this.P;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.P * 28);
        sb.append('{');
        int i = this.P;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object e = e(i2);
            if (e != sb) {
                sb.append(e);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object i3 = i(i2);
            if (i3 != sb) {
                sb.append(i3);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean remove(Object obj, Object obj2) {
        int c = c(obj);
        if (c < 0 || !TX2.b(obj2, i(c))) {
            return false;
        }
        f(c);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int c = c(obj);
        if (c < 0 || !TX2.b(obj2, i(c))) {
            return false;
        }
        h(c, obj3);
        return true;
    }
}
