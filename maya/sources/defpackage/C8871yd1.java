package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;

/* renamed from: yd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8871yd1 {
    public long[] a;
    public Object[] b;
    public int[] c;
    public int d;
    public int e;
    public int f;

    public C8871yd1(int i) {
        this.a = VN1.a;
        this.b = AbstractC3539dJ2.c;
        this.c = AbstractC0307Cy0.a;
        if (i >= 0) {
            d(VN1.f(i));
        } else {
            VX2.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i) {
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

    public final int b(Object obj) {
        long j;
        int i;
        long[] jArr;
        Object[] objArr;
        long j2;
        int i2 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.d;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i7 + (Long.numberOfTrailingZeros(j6) >> 3)) & i6;
                if (TX2.b(this.b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i12 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int a = a(i4);
                long j7 = 128;
                long j8 = 255;
                if (this.f != 0 || ((this.a[a >> 3] >> ((a & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i13 = this.d;
                    if (i13 <= 8 || Long.compareUnsigned(this.e * 32, i13 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int d = VN1.d(this.d);
                        long[] jArr3 = this.a;
                        Object[] objArr2 = this.b;
                        int[] iArr = this.c;
                        int i14 = this.d;
                        d(d);
                        long[] jArr4 = this.a;
                        Object[] objArr3 = this.b;
                        int[] iArr2 = this.c;
                        int i15 = this.d;
                        int i16 = 0;
                        while (i16 < i14) {
                            if (((jArr3[i16 >> 3] >> ((i16 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr2[i16];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i17 = hashCode2 ^ (hashCode2 << 16);
                                int a2 = a(i17 >>> 7);
                                long j9 = i17 & 127;
                                int i18 = a2 >> 3;
                                int i19 = (a2 & 7) << 3;
                                jArr = jArr3;
                                objArr = objArr2;
                                long j10 = (jArr4[i18] & (~(255 << i19))) | (j9 << i19);
                                jArr4[i18] = j10;
                                jArr4[(((a2 - 7) & i15) + (i15 & 7)) >> 3] = j10;
                                objArr3[a2] = obj2;
                                iArr2[a2] = iArr[i16];
                            } else {
                                jArr = jArr3;
                                objArr = objArr2;
                            }
                            i16++;
                            jArr3 = jArr;
                            objArr2 = objArr;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr5 = this.a;
                        int i20 = this.d;
                        Object[] objArr4 = this.b;
                        int[] iArr3 = this.c;
                        VN1.a(jArr5, i20);
                        int i21 = 0;
                        int i22 = -1;
                        while (i21 != i20) {
                            int i23 = i21 >> 3;
                            int i24 = (i21 & 7) << 3;
                            long j11 = (jArr5[i23] >> i24) & 255;
                            if (j11 == j7) {
                                i22 = i21;
                                i21++;
                            } else if (j11 != 254) {
                                i21++;
                            } else {
                                Object obj3 = objArr4[i21];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i2;
                                int i25 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int a3 = a(i25);
                                int i26 = i25 & i20;
                                if (((a3 - i26) & i20) / 8 == ((i21 - i26) & i20) / i12) {
                                    jArr5[i23] = ((r21 & 127) << i24) | (jArr5[i23] & (~(255 << i24)));
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21++;
                                    i12 = 8;
                                    i2 = -862048943;
                                } else {
                                    int i27 = i21;
                                    int i28 = a3 >> 3;
                                    long j12 = jArr5[i28];
                                    int i29 = (a3 & 7) << 3;
                                    if (((j12 >> i29) & 255) == j7) {
                                        j2 = j4;
                                        jArr5[i28] = ((r21 & 127) << i29) | (j12 & (~(255 << i29)));
                                        jArr5[i23] = (jArr5[i23] & (~(255 << i24))) | (128 << i24);
                                        objArr4[a3] = objArr4[i27];
                                        objArr4[i27] = null;
                                        iArr3[a3] = iArr3[i27];
                                        iArr3[i27] = 0;
                                        i22 = i27;
                                    } else {
                                        j2 = j4;
                                        jArr5[i28] = ((r21 & 127) << i29) | (j12 & (~(255 << i29)));
                                        int i30 = i22;
                                        i22 = i30 == -1 ? VN1.b(jArr5, i27 + 1, i20) : i30;
                                        objArr4[i22] = objArr4[a3];
                                        objArr4[a3] = objArr4[i27];
                                        objArr4[i27] = objArr4[i22];
                                        iArr3[i22] = iArr3[a3];
                                        iArr3[a3] = iArr3[i27];
                                        iArr3[i27] = iArr3[i22];
                                        i27--;
                                    }
                                    jArr5[jArr5.length - 1] = (jArr5[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i21 = i27 + 1;
                                    j4 = j2;
                                    i12 = 8;
                                    i2 = -862048943;
                                    j7 = 128;
                                }
                            }
                        }
                        j = j4;
                        i = 0;
                        this.f = VN1.c(this.d) - this.e;
                    }
                    a = a(i4);
                }
                this.e++;
                int i31 = this.f;
                long[] jArr6 = this.a;
                int i32 = a >> 3;
                long j13 = jArr6[i32];
                int i33 = (a & 7) << 3;
                this.f = i31 - (((j13 >> i33) & 255) != 128 ? i : 1);
                int i34 = this.d;
                long j14 = (j13 & (~(255 << i33))) | (j << i33);
                jArr6[i32] = j14;
                jArr6[(((a - 7) & i34) + (i34 & 7)) >> 3] = j14;
                return ~a;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i5 = i11;
            i2 = -862048943;
        }
    }

    public final int c(Object obj) {
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.d;
        int i5 = i2 >>> 7;
        while (true) {
            int i6 = i5 & i4;
            long[] jArr = this.a;
            int i7 = i6 >> 3;
            int i8 = (i6 & 7) << 3;
            long j = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j2 = (i3 * 72340172838076673L) ^ j;
            for (long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i4;
                if (TX2.b(this.b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i5 = i6 + i;
        }
    }

    public final void d(int i) {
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
        this.c = new int[max];
    }

    public final void e(int i) {
        this.e--;
        long[] jArr = this.a;
        int i2 = this.d;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8871yd1)) {
            return false;
        }
        C8871yd1 c8871yd1 = (C8871yd1) obj;
        if (c8871yd1.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        int[] iArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            int c = c8871yd1.c(obj2);
                            if (c < 0) {
                                throw new NoSuchElementException("There is no key " + obj2 + " in the map");
                            }
                            if (i5 != c8871yd1.c[c]) {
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
        }
        return true;
    }

    public final void f(int i, Object obj) {
        int b = b(obj);
        if (b < 0) {
            b = ~b;
        }
        this.b[b] = obj;
        this.c[b] = i;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        int[] iArr = this.c;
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
                            i3 += Integer.hashCode(iArr[i6]) ^ (obj != null ? obj.hashCode() : 0);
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
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.b;
        int[] iArr = this.c;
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
                            int i6 = iArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(i6);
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

    public /* synthetic */ C8871yd1() {
        this(6);
    }
}
