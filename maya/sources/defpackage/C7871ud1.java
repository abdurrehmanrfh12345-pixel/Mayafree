package defpackage;

import java.util.Arrays;

/* renamed from: ud1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7871ud1 {
    public long[] a;
    public long[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public C7871ud1(int i) {
        this.a = VN1.a;
        this.b = AbstractC6303oM0.a;
        this.c = AbstractC3539dJ2.c;
        if (i >= 0) {
            f(VN1.f(i));
        } else {
            VX2.c("Capacity must be a positive value.");
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.b[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.b[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return i >= 0;
    }

    public final int c(long j) {
        long j2;
        int i;
        int i2;
        long[] jArr;
        long[] jArr2;
        long j3;
        char c = 11601;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = ((jArr3[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr3[i9] >>> i10);
            long j5 = i5;
            int i11 = i8;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
                if (this.b[numberOfTrailingZeros] == j) {
                    return numberOfTrailingZeros;
                }
            }
            int i12 = 8;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int d = d(i4);
                long j8 = 128;
                long j9 = 255;
                if (this.f != 0 || ((this.a[d >> 3] >> ((d & 7) << 3)) & 255) == 254) {
                    j2 = j5;
                    i = 0;
                } else {
                    int i13 = this.d;
                    if (i13 > 8) {
                        i2 = i4;
                        if (Long.compareUnsigned(this.e * 32, i13 * 25) <= 0) {
                            long[] jArr4 = this.a;
                            int i14 = this.d;
                            long[] jArr5 = this.b;
                            Object[] objArr = this.c;
                            VN1.a(jArr4, i14);
                            int i15 = -1;
                            int i16 = 0;
                            while (i16 != i14) {
                                int i17 = i16 >> 3;
                                int i18 = (i16 & 7) << 3;
                                long j10 = (jArr4[i17] >> i18) & 255;
                                if (j10 == j8) {
                                    int i19 = i16;
                                    i16++;
                                    i15 = i19;
                                } else if (j10 != 254) {
                                    i16++;
                                } else {
                                    int hashCode2 = Long.hashCode(jArr5[i16]) * (-862048943);
                                    int i20 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int d2 = d(i20);
                                    int i21 = i20 & i14;
                                    if (((d2 - i21) & i14) / 8 == ((i16 - i21) & i14) / i12) {
                                        jArr4[i17] = ((r24 & 127) << i18) | (jArr4[i17] & (~(255 << i18)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                    } else {
                                        int i22 = i15;
                                        int i23 = d2 >> 3;
                                        long j11 = jArr4[i23];
                                        int i24 = (d2 & 7) << 3;
                                        if (((j11 >> i24) & 255) == 128) {
                                            jArr4[i23] = (j11 & (~(255 << i24))) | ((r24 & 127) << i24);
                                            jArr4[i17] = (jArr4[i17] & (~(255 << i18))) | (128 << i18);
                                            jArr5[d2] = jArr5[i16];
                                            jArr5[i16] = 0;
                                            objArr[d2] = objArr[i16];
                                            objArr[i16] = null;
                                            i15 = i16;
                                        } else {
                                            int i25 = i16;
                                            jArr4[i23] = ((r24 & 127) << i24) | (j11 & (~(255 << i24)));
                                            i15 = i22 == -1 ? VN1.b(jArr4, i25 + 1, i14) : i22;
                                            jArr5[i15] = jArr5[d2];
                                            jArr5[d2] = jArr5[i25];
                                            jArr5[i25] = jArr5[i15];
                                            objArr[i15] = objArr[d2];
                                            objArr[d2] = objArr[i25];
                                            objArr[i25] = objArr[i15];
                                            i16 = i25 - 1;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                        i12 = 8;
                                    }
                                }
                            }
                            i = 0;
                            this.f = VN1.c(this.d) - this.e;
                            j2 = j5;
                            d = d(i2);
                        }
                    } else {
                        i2 = i4;
                    }
                    i = 0;
                    int d3 = VN1.d(this.d);
                    long[] jArr6 = this.a;
                    long[] jArr7 = this.b;
                    Object[] objArr2 = this.c;
                    int i26 = this.d;
                    f(d3);
                    long[] jArr8 = this.a;
                    long[] jArr9 = this.b;
                    Object[] objArr3 = this.c;
                    int i27 = this.d;
                    int i28 = 0;
                    while (i28 < i26) {
                        if (((jArr6[i28 >> 3] >> ((i28 & 7) << 3)) & j9) < 128) {
                            long j12 = jArr7[i28];
                            int hashCode3 = Long.hashCode(j12) * (-862048943);
                            int i29 = hashCode3 ^ (hashCode3 << 16);
                            int d4 = d(i29 >>> 7);
                            int i30 = i29 & 127;
                            jArr = jArr6;
                            jArr2 = jArr7;
                            long j13 = i30;
                            int i31 = d4 >> 3;
                            int i32 = (d4 & 7) << 3;
                            j3 = j5;
                            long j14 = (j13 << i32) | (jArr8[i31] & (~(255 << i32)));
                            jArr8[i31] = j14;
                            jArr8[(((d4 - 7) & i27) + (i27 & 7)) >> 3] = j14;
                            jArr9[d4] = j12;
                            objArr3[d4] = objArr2[i28];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr7;
                            j3 = j5;
                        }
                        i28++;
                        jArr6 = jArr;
                        jArr7 = jArr2;
                        j5 = j3;
                        j9 = 255;
                    }
                    j2 = j5;
                    d = d(i2);
                }
                this.e++;
                int i33 = this.f;
                long[] jArr10 = this.a;
                int i34 = d >> 3;
                long j15 = jArr10[i34];
                int i35 = (d & 7) << 3;
                this.f = i33 - (((j15 >> i35) & 255) != 128 ? i : 1);
                int i36 = this.d;
                long j16 = (j15 & (~(255 << i35))) | (j2 << i35);
                jArr10[i34] = j16;
                jArr10[(((d - 7) & i36) + (i36 & 7)) >> 3] = j16;
                return d;
            }
            i8 = i11 + 8;
            i7 = (i7 + i8) & i6;
            i4 = i4;
            c = c;
        }
    }

    public final int d(int i) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j) {
        int i;
        int hashCode = Long.hashCode(j) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j3 = (i3 * 72340172838076673L) ^ j2;
            long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                i = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.b[i] == j) {
                    break loop0;
                }
                j4 &= j4 - 1;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (i >= 0) {
            return this.c[i];
        }
        return null;
    }

    public final boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7871ud1)) {
            return false;
        }
        C7871ud1 c7871ud1 = (C7871ud1) obj;
        if (c7871ud1.e != this.e) {
            return false;
        }
        long[] jArr = this.b;
        Object[] objArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            loop0: while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            i = i5;
                            long j2 = jArr[i6];
                            Object obj2 = objArr[i6];
                            if (obj2 == null) {
                                if (c7871ud1.e(j2) != null || !c7871ud1.b(j2)) {
                                    break loop0;
                                }
                            } else if (!obj2.equals(c7871ud1.e(j2))) {
                                return false;
                            }
                            i3 = 8;
                        } else {
                            i = i5;
                        }
                        j >>= i3;
                        i5 = i + 1;
                    }
                    if (i4 != i3) {
                        break;
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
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
        this.b = new long[max];
        this.c = new Object[max];
    }

    public final int hashCode() {
        long[] jArr = this.b;
        Object[] objArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            int i6 = (i2 << 3) + i5;
                            long j2 = jArr[i6];
                            Object obj = objArr[i6];
                            i3 += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j2);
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

    public final String toString() {
        int i;
        int i2;
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.b;
        Object[] objArr = this.c;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            i2 = i3;
                            long j2 = jArr[i7];
                            Object obj = objArr[i7];
                            sb.append(j2);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i4++;
                            if (i4 < this.e) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i8 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i8;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ C7871ud1() {
        this(6);
    }
}
