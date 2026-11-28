package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: eJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3789eJ2 implements Map, Serializable {
    public static final C3789eJ2 T = new C3789eJ2(0, null, new Object[0]);
    public transient UI2 N;
    public transient YI2 O;
    public transient C3038bJ2 P;
    public final transient Object Q;
    public final transient Object[] R;
    public final transient int S;

    public C3789eJ2(int i, Object obj, Object[] objArr) {
        this.Q = obj;
        this.R = objArr;
        this.S = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static C3789eJ2 a(int i, Object[] objArr, C3874ef c3874ef) {
        int i2;
        short[] sArr;
        char c;
        char c2;
        byte[] bArr;
        int i3 = i;
        Object[] objArr2 = objArr;
        if (i3 == 0) {
            return T;
        }
        int i4 = 1;
        Object obj = null;
        if (i3 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            return new C3789eJ2(1, null, objArr2);
        }
        AbstractC8848yX2.e(i3, objArr2.length >> 1);
        int max = Math.max(i3, 2);
        if (max < 751619276) {
            i2 = Integer.highestOneBit(max - 1);
            do {
                i2 += i2;
            } while (i2 * 0.7d < max);
        } else {
            i2 = 1073741824;
            if (max >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i3 == 1) {
            Objects.requireNonNull(objArr2[0]);
            Objects.requireNonNull(objArr2[1]);
            i3 = 1;
            c = 1;
            c2 = 2;
        } else {
            int i5 = i2 - 1;
            char c3 = 65535;
            if (i2 <= 128) {
                byte[] bArr2 = new byte[i2];
                Arrays.fill(bArr2, (byte) -1);
                int i6 = 0;
                int i7 = 0;
                while (i6 < i3) {
                    int i8 = i7 + i7;
                    int i9 = i6 + i6;
                    Object obj2 = objArr2[i9];
                    Objects.requireNonNull(obj2);
                    Object obj3 = objArr2[i9 ^ i4];
                    Objects.requireNonNull(obj3);
                    int e = AX2.e(obj2.hashCode());
                    while (true) {
                        int i10 = e & i5;
                        int i11 = bArr2[i10] & 255;
                        if (i11 == 255) {
                            bArr2[i10] = (byte) i8;
                            if (i7 < i6) {
                                objArr2[i8] = obj2;
                                objArr2[i8 ^ 1] = obj3;
                            }
                            i7++;
                        } else {
                            if (obj2.equals(objArr2[i11])) {
                                int i12 = i11 ^ 1;
                                Object obj4 = objArr2[i12];
                                Objects.requireNonNull(obj4);
                                obj = new C9038zI2(obj2, obj3, obj4);
                                objArr2[i12] = obj3;
                                break;
                            }
                            e = i10 + 1;
                        }
                    }
                    i6++;
                    i4 = 1;
                }
                if (i7 == i3) {
                    bArr = bArr2;
                } else {
                    bArr = new Object[]{bArr2, Integer.valueOf(i7), obj};
                    c2 = 2;
                    c = 1;
                    obj = bArr;
                }
            } else if (i2 <= 32768) {
                sArr = new short[i2];
                Arrays.fill(sArr, (short) -1);
                int i13 = 0;
                for (int i14 = 0; i14 < i3; i14++) {
                    int i15 = i13 + i13;
                    int i16 = i14 + i14;
                    Object obj5 = objArr2[i16];
                    Objects.requireNonNull(obj5);
                    Object obj6 = objArr2[i16 ^ 1];
                    Objects.requireNonNull(obj6);
                    int e2 = AX2.e(obj5.hashCode());
                    while (true) {
                        int i17 = e2 & i5;
                        char c4 = (char) sArr[i17];
                        if (c4 == 65535) {
                            sArr[i17] = (short) i15;
                            if (i13 < i14) {
                                objArr2[i15] = obj5;
                                objArr2[i15 ^ 1] = obj6;
                            }
                            i13++;
                        } else {
                            if (obj5.equals(objArr2[c4])) {
                                int i18 = c4 ^ 1;
                                Object obj7 = objArr2[i18];
                                Objects.requireNonNull(obj7);
                                C9038zI2 c9038zI2 = new C9038zI2(obj5, obj6, obj7);
                                objArr2[i18] = obj6;
                                obj = c9038zI2;
                                break;
                            }
                            e2 = i17 + 1;
                        }
                    }
                }
                if (i13 != i3) {
                    c2 = 2;
                    obj = new Object[]{sArr, Integer.valueOf(i13), obj};
                    c = 1;
                }
                bArr = sArr;
            } else {
                int i19 = 1;
                sArr = new int[i2];
                Arrays.fill((int[]) sArr, -1);
                int i20 = 0;
                int i21 = 0;
                while (i20 < i3) {
                    int i22 = i21 + i21;
                    int i23 = i20 + i20;
                    Object obj8 = objArr2[i23];
                    Objects.requireNonNull(obj8);
                    Object obj9 = objArr2[i23 ^ i19];
                    Objects.requireNonNull(obj9);
                    int e3 = AX2.e(obj8.hashCode());
                    while (true) {
                        int i24 = e3 & i5;
                        ?? r15 = sArr[i24];
                        if (r15 == c3) {
                            sArr[i24] = i22;
                            if (i21 < i20) {
                                objArr2[i22] = obj8;
                                objArr2[i22 ^ 1] = obj9;
                            }
                            i21++;
                        } else {
                            if (obj8.equals(objArr2[r15])) {
                                int i25 = r15 ^ 1;
                                Object obj10 = objArr2[i25];
                                Objects.requireNonNull(obj10);
                                C9038zI2 c9038zI22 = new C9038zI2(obj8, obj9, obj10);
                                objArr2[i25] = obj9;
                                obj = c9038zI22;
                                break;
                            }
                            e3 = i24 + 1;
                            c3 = 65535;
                        }
                    }
                    i20++;
                    c3 = 65535;
                    i19 = 1;
                }
                if (i21 != i3) {
                    c = 1;
                    c2 = 2;
                    obj = new Object[]{sArr, Integer.valueOf(i21), obj};
                }
                bArr = sArr;
            }
            c2 = 2;
            c = 1;
            obj = bArr;
        }
        boolean z = obj instanceof Object[];
        Object obj11 = obj;
        if (z) {
            Object[] objArr3 = (Object[]) obj;
            C9038zI2 c9038zI23 = (C9038zI2) objArr3[c2];
            if (c3874ef == null) {
                throw c9038zI23.a();
            }
            c3874ef.Q = c9038zI23;
            Object obj12 = objArr3[0];
            int intValue = ((Integer) objArr3[c]).intValue();
            objArr2 = Arrays.copyOf(objArr2, intValue + intValue);
            obj11 = obj12;
            i3 = intValue;
        }
        return new C3789eJ2(i3, obj11, objArr2);
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        C3038bJ2 c3038bJ2 = this.P;
        if (c3038bJ2 == null) {
            c3038bJ2 = new C3038bJ2(this.R, 1, this.S);
            this.P = c3038bJ2;
        }
        return c3038bJ2.contains(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        UI2 ui2 = this.N;
        if (ui2 != null) {
            return ui2;
        }
        UI2 ui22 = new UI2(this, this.R, this.S);
        this.N = ui22;
        return ui22;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        Object obj2;
        if (obj != null) {
            int i = this.S;
            Object[] objArr = this.R;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                }
            } else {
                Object obj4 = this.Q;
                if (obj4 != null) {
                    if (obj4 instanceof byte[]) {
                        byte[] bArr = (byte[]) obj4;
                        int length = bArr.length - 1;
                        int e = AX2.e(obj.hashCode());
                        while (true) {
                            int i2 = e & length;
                            int i3 = bArr[i2] & 255;
                            if (i3 == 255) {
                                break;
                            }
                            if (obj.equals(objArr[i3])) {
                                obj2 = objArr[i3 ^ 1];
                                break;
                            }
                            e = i2 + 1;
                        }
                    } else if (obj4 instanceof short[]) {
                        short[] sArr = (short[]) obj4;
                        int length2 = sArr.length - 1;
                        int e2 = AX2.e(obj.hashCode());
                        while (true) {
                            int i4 = e2 & length2;
                            char c = (char) sArr[i4];
                            if (c == 65535) {
                                break;
                            }
                            if (obj.equals(objArr[c])) {
                                obj2 = objArr[c ^ 1];
                                break;
                            }
                            e2 = i4 + 1;
                        }
                    } else {
                        int[] iArr = (int[]) obj4;
                        int length3 = iArr.length - 1;
                        int e3 = AX2.e(obj.hashCode());
                        while (true) {
                            int i5 = e3 & length3;
                            int i6 = iArr[i5];
                            if (i6 == -1) {
                                break;
                            }
                            if (obj.equals(objArr[i6])) {
                                obj2 = objArr[i6 ^ 1];
                                break;
                            }
                            e3 = i5 + 1;
                        }
                    }
                }
            }
            if (obj2 != null) {
                return null;
            }
            return obj2;
        }
        obj2 = null;
        if (obj2 != null) {
        }
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        UI2 ui2 = this.N;
        if (ui2 == null) {
            ui2 = new UI2(this, this.R, this.S);
            this.N = ui2;
        }
        Iterator it = ui2.iterator();
        int i = 0;
        while (true) {
            C6039nI2 c6039nI2 = (C6039nI2) it;
            if (!c6039nI2.hasNext()) {
                return i;
            }
            Object next = c6039nI2.next();
            i += next != null ? next.hashCode() : 0;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        YI2 yi2 = this.O;
        if (yi2 != null) {
            return yi2;
        }
        YI2 yi22 = new YI2(this, new C3038bJ2(this.R, 0, this.S));
        this.O = yi22;
        return yi22;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final int size() {
        return this.S;
    }

    public final String toString() {
        int size = size();
        if (size < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("size cannot be negative but was: ", size));
        }
        StringBuilder sb = new StringBuilder((int) Math.min(size * 8, 1073741824L));
        sb.append('{');
        boolean z = true;
        for (Map.Entry entry : entrySet()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
            z = false;
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        C3038bJ2 c3038bJ2 = this.P;
        if (c3038bJ2 != null) {
            return c3038bJ2;
        }
        C3038bJ2 c3038bJ22 = new C3038bJ2(this.R, 1, this.S);
        this.P = c3038bJ22;
        return c3038bJ22;
    }
}
