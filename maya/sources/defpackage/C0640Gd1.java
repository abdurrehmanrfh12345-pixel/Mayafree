package defpackage;

import java.util.Arrays;

/* renamed from: Gd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0640Gd1 {
    public long[] a;
    public Object[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public C0640Gd1(int i) {
        this.a = VN1.a;
        Object[] objArr = AbstractC3539dJ2.c;
        this.b = objArr;
        this.c = objArr;
        if (i >= 0) {
            f(VN1.f(i));
        } else {
            VX2.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.a;
        if (jArr != VN1.a) {
            AbstractC6140ni.s(jArr, -9187201950435737472L);
            long[] jArr2 = this.a;
            int i = this.d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        Arrays.fill(this.c, 0, this.d, (Object) null);
        Arrays.fill(this.b, 0, this.d, (Object) null);
        this.f = VN1.c(this.d) - this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i4;
                if (TX2.b(this.b[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    public final int c(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final int d(Object obj) {
        long j;
        int i;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i2;
        int i3 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = hashCode ^ (hashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr2 = this.a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j3 = ((jArr2[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr2[i10] >>> i11);
            long j4 = i6;
            int i12 = i6;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                if (TX2.b(this.b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i13 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int c = c(i5);
                long j7 = 128;
                long j8 = 255;
                if (this.f != 0 || ((this.a[c >> 3] >> ((c & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i14 = this.d;
                    if (i14 <= 8 || Long.compareUnsigned(this.e * 32, i14 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int d = VN1.d(this.d);
                        long[] jArr3 = this.a;
                        Object[] objArr2 = this.b;
                        Object[] objArr3 = this.c;
                        int i15 = this.d;
                        f(d);
                        long[] jArr4 = this.a;
                        Object[] objArr4 = this.b;
                        Object[] objArr5 = this.c;
                        int i16 = this.d;
                        int i17 = 0;
                        while (i17 < i15) {
                            if (((jArr3[i17 >> 3] >> ((i17 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr2[i17];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i18 = hashCode2 ^ (hashCode2 << 16);
                                int c2 = c(i18 >>> 7);
                                long j9 = i18 & 127;
                                int i19 = c2 >> 3;
                                int i20 = (c2 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j10 = (jArr4[i19] & (~(255 << i20))) | (j9 << i20);
                                jArr4[i19] = j10;
                                jArr4[(((c2 - 7) & i16) + (i16 & 7)) >> 3] = j10;
                                objArr4[c2] = obj2;
                                objArr5[c2] = objArr3[i17];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i17++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr5 = this.a;
                        int i21 = this.d;
                        Object[] objArr6 = this.b;
                        Object[] objArr7 = this.c;
                        VN1.a(jArr5, i21);
                        int i22 = 0;
                        int i23 = -1;
                        while (i22 != i21) {
                            int i24 = i22 >> 3;
                            int i25 = (i22 & 7) << 3;
                            long j11 = (jArr5[i24] >> i25) & 255;
                            if (j11 == j7) {
                                i23 = i22;
                                i22++;
                            } else if (j11 != 254) {
                                i22++;
                            } else {
                                Object obj3 = objArr6[i22];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i3;
                                int i26 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int c3 = c(i26);
                                int i27 = i26 & i21;
                                if (((c3 - i27) & i21) / 8 == ((i22 - i27) & i21) / i13) {
                                    jArr5[i24] = ((r21 & 127) << i25) | (jArr5[i24] & (~(255 << i25)));
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i22++;
                                    i13 = 8;
                                    i3 = -862048943;
                                } else {
                                    int i28 = i22;
                                    int i29 = c3 >> 3;
                                    long j12 = jArr5[i29];
                                    int i30 = (c3 & 7) << 3;
                                    if (((j12 >> i30) & 255) == j7) {
                                        j2 = j4;
                                        jArr5[i29] = ((r21 & 127) << i30) | (j12 & (~(255 << i30)));
                                        jArr5[i24] = (jArr5[i24] & (~(255 << i25))) | (128 << i25);
                                        objArr6[c3] = objArr6[i28];
                                        objArr6[i28] = null;
                                        objArr7[c3] = objArr7[i28];
                                        objArr7[i28] = null;
                                        i2 = i28;
                                        i23 = i2;
                                    } else {
                                        j2 = j4;
                                        jArr5[i29] = ((r21 & 127) << i30) | (j12 & (~(255 << i30)));
                                        int i31 = i23;
                                        i23 = i31 == -1 ? VN1.b(jArr5, i28 + 1, i21) : i31;
                                        objArr6[i23] = objArr6[c3];
                                        objArr6[c3] = objArr6[i28];
                                        objArr6[i28] = objArr6[i23];
                                        objArr7[i23] = objArr7[c3];
                                        objArr7[c3] = objArr7[i28];
                                        objArr7[i28] = objArr7[i23];
                                        i2 = i28 - 1;
                                    }
                                    jArr5[jArr5.length - 1] = jArr5[0];
                                    i22 = i2 + 1;
                                    j4 = j2;
                                    i13 = 8;
                                    i3 = -862048943;
                                    j7 = 128;
                                }
                            }
                        }
                        j = j4;
                        i = 0;
                        this.f = VN1.c(this.d) - this.e;
                    }
                    c = c(i5);
                }
                this.e++;
                int i32 = this.f;
                long[] jArr6 = this.a;
                int i33 = c >> 3;
                long j13 = jArr6[i33];
                int i34 = (c & 7) << 3;
                this.f = i32 - (((j13 >> i34) & 255) != 128 ? i : 1);
                int i35 = this.d;
                long j14 = (j13 & (~(255 << i34))) | (j << i34);
                jArr6[i33] = j14;
                jArr6[(((c - 7) & i35) + (i35 & 7)) >> 3] = j14;
                return ~c;
            }
            i9 += 8;
            i8 = (i8 + i9) & i7;
            i6 = i12;
            i3 = -862048943;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.a;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (TX2.b(this.b[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return this.c[i];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0640Gd1)) {
            return false;
        }
        C0640Gd1 c0640Gd1 = (C0640Gd1) obj;
        if (c0640Gd1.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            Object obj3 = objArr2[i4];
                            if (obj3 == null) {
                                if (c0640Gd1.e(obj2) != null || !c0640Gd1.b(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(c0640Gd1.e(obj2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
            return false;
        }
        return true;
    }

    public final void f(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, VN1.e(i)) : 0;
        this.d = max;
        if (max == 0) {
            jArr = VN1.a;
        } else {
            int i2 = ((max + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.a = jArr;
        int i3 = max >> 3;
        long j = 255 << ((max & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.f = VN1.c(this.d) - this.e;
        this.b = new Object[max];
        this.c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Object obj) {
        int i;
        int i2 = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = i3 >>> 7;
        loop0: while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.a;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (TX2.b(this.b[i], obj)) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i2 += 8;
            i6 = i7 + i2;
        }
        if (i >= 0) {
            return h(i);
        }
        return null;
    }

    public final Object h(int i) {
        this.e--;
        long[] jArr = this.a;
        int i2 = this.d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
        Object[] objArr = this.c;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            Object obj = objArr[i6];
                            Object obj2 = objArr2[i6];
                            i3 += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        return i3;
                    }
                }
                if (i2 == length) {
                    i = i3;
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public final void i(Object obj, Object obj2) {
        int d = d(obj);
        if (d < 0) {
            d = ~d;
        }
        this.b[d] = obj;
        this.c[d] = obj2;
    }

    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.b;
        Object[] objArr2 = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb.append(obj2);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ C0640Gd1() {
        this(6);
    }
}
