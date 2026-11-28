package defpackage;

import java.util.Arrays;

/* renamed from: Kd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1056Kd1 {
    public long[] a;
    public Object[] b;
    public int c;
    public int d;
    public int e;

    public C1056Kd1(int i) {
        this.a = VN1.a;
        this.b = AbstractC3539dJ2.c;
        if (i >= 0) {
            f(VN1.f(i));
        } else {
            VX2.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i = this.d;
        this.b[d(obj)] = obj;
        return this.d != i;
    }

    public final void b() {
        this.d = 0;
        long[] jArr = this.a;
        if (jArr != VN1.a) {
            AbstractC6140ni.s(jArr, -9187201950435737472L);
            long[] jArr2 = this.a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        Arrays.fill(this.b, 0, this.c, (Object) null);
        this.e = VN1.c(this.c) - this.d;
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
    public final boolean c(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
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

    public final int d(Object obj) {
        long j;
        int i;
        long j2;
        int i2;
        int i3;
        int i4 = -862048943;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i5 = hashCode ^ (hashCode << 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.c;
        int i9 = i6 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j3 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j4 = i7;
            int i13 = i7;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j6) >> 3)) & i8;
                if (TX2.b(this.b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            int i14 = 8;
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int e = e(i6);
                long j7 = 128;
                long j8 = 255;
                if (this.e != 0 || ((this.a[e >> 3] >> ((e & 7) << 3)) & 255) == 254) {
                    j = j4;
                    i = 0;
                } else {
                    int i15 = this.c;
                    if (i15 <= 8 || Long.compareUnsigned(this.d * 32, i15 * 25) > 0) {
                        j = j4;
                        i = 0;
                        int d = VN1.d(this.c);
                        long[] jArr2 = this.a;
                        Object[] objArr = this.b;
                        int i16 = this.c;
                        f(d);
                        long[] jArr3 = this.a;
                        Object[] objArr2 = this.b;
                        int i17 = this.c;
                        int i18 = 0;
                        while (i18 < i16) {
                            if (((jArr2[i18 >> 3] >> ((i18 & 7) << 3)) & j8) < 128) {
                                Object obj2 = objArr[i18];
                                int hashCode2 = (obj2 != null ? obj2.hashCode() : 0) * (-862048943);
                                int i19 = hashCode2 ^ (hashCode2 << 16);
                                int e2 = e(i19 >>> 7);
                                long j9 = i19 & 127;
                                int i20 = e2 >> 3;
                                int i21 = (e2 & 7) << 3;
                                long j10 = (j9 << i21) | (jArr3[i20] & (~(255 << i21)));
                                jArr3[i20] = j10;
                                jArr3[(((e2 - 7) & i17) + (i17 & 7)) >> 3] = j10;
                                objArr2[e2] = obj2;
                            }
                            i18++;
                            j8 = 255;
                        }
                    } else {
                        long[] jArr4 = this.a;
                        int i22 = this.c;
                        Object[] objArr3 = this.b;
                        VN1.a(jArr4, i22);
                        int i23 = 0;
                        int i24 = -1;
                        while (i23 != i22) {
                            int i25 = i23 >> 3;
                            int i26 = (i23 & 7) << 3;
                            long j11 = (jArr4[i25] >> i26) & 255;
                            if (j11 == j7) {
                                i24 = i23;
                                i23++;
                            } else if (j11 != 254) {
                                i23++;
                            } else {
                                Object obj3 = objArr3[i23];
                                int hashCode3 = (obj3 != null ? obj3.hashCode() : 0) * i4;
                                int i27 = (hashCode3 ^ (hashCode3 << 16)) >>> 7;
                                int e3 = e(i27);
                                int i28 = i27 & i22;
                                if (((e3 - i28) & i22) / 8 == ((i23 - i28) & i22) / i14) {
                                    jArr4[i25] = ((r21 & 127) << i26) | (jArr4[i25] & (~(255 << i26)));
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23++;
                                } else {
                                    int i29 = i24;
                                    int i30 = e3 >> 3;
                                    long j12 = jArr4[i30];
                                    int i31 = (e3 & 7) << 3;
                                    if (((j12 >> i31) & 255) == 128) {
                                        i3 = i23;
                                        j2 = j4;
                                        jArr4[i30] = (j12 & (~(255 << i31))) | ((r21 & 127) << i31);
                                        jArr4[i25] = (jArr4[i25] & (~(255 << i26))) | (128 << i26);
                                        objArr3[e3] = objArr3[i3];
                                        objArr3[i3] = null;
                                        i2 = i3;
                                    } else {
                                        j2 = j4;
                                        int i32 = i23;
                                        jArr4[i30] = (j12 & (~(255 << i31))) | ((r21 & 127) << i31);
                                        if (i29 == -1) {
                                            i29 = VN1.b(jArr4, i32 + 1, i22);
                                        }
                                        objArr3[i29] = objArr3[e3];
                                        objArr3[e3] = objArr3[i32];
                                        objArr3[i32] = objArr3[i29];
                                        i2 = i32 - 1;
                                        i3 = i29;
                                    }
                                    jArr4[jArr4.length - 1] = (jArr4[0] & 72057594037927935L) | Long.MIN_VALUE;
                                    i23 = i2 + 1;
                                    i24 = i3;
                                    j4 = j2;
                                }
                                i14 = 8;
                                i4 = -862048943;
                                j7 = 128;
                            }
                        }
                        j = j4;
                        i = 0;
                        this.e = VN1.c(this.c) - this.d;
                    }
                    e = e(i6);
                }
                this.d++;
                int i33 = this.e;
                long[] jArr5 = this.a;
                int i34 = e >> 3;
                long j13 = jArr5[i34];
                int i35 = (e & 7) << 3;
                this.e = i33 - (((j13 >> i35) & 255) != 128 ? i : 1);
                int i36 = this.c;
                long j14 = (j13 & (~(255 << i35))) | (j << i35);
                jArr5[i34] = j14;
                jArr5[(((e - 7) & i36) + (i36 & 7)) >> 3] = j14;
                return e;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
            i7 = i13;
            i4 = -862048943;
        }
    }

    public final int e(int i) {
        int i2 = this.c;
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1056Kd1)) {
            return false;
        }
        C1056Kd1 c1056Kd1 = (C1056Kd1) obj;
        if (c1056Kd1.d != this.d) {
            return false;
        }
        Object[] objArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !c1056Kd1.c(objArr[(i << 3) + i3])) {
                            return false;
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

    public final void f(int i) {
        long[] jArr;
        int max = i > 0 ? Math.max(7, VN1.e(i)) : 0;
        this.c = max;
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
        this.e = VN1.c(this.c) - this.d;
        this.b = new Object[max];
    }

    public final boolean g() {
        return this.d == 0;
    }

    public final boolean h() {
        return this.d != 0;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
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
                            Object obj = objArr[(i2 << 3) + i5];
                            i3 += obj != null ? obj.hashCode() : 0;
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

    public final void i(C1056Kd1 c1056Kd1) {
        Object[] objArr = c1056Kd1.b;
        long[] jArr = c1056Kd1.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i << 3) + i3];
                        this.b[d(obj)] = obj;
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(Object obj) {
        int i;
        int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i2 = hashCode ^ (hashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.c;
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
        boolean z = i >= 0;
        if (z) {
            k(i);
        }
        return z;
    }

    public final void k(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = this.c;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
        this.b[i] = null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i4];
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            sb.append((CharSequence) (obj == this ? "(this)" : String.valueOf(obj)));
                            i2++;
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
        sb.append((CharSequence) "]");
        return sb.toString();
    }

    public /* synthetic */ C1056Kd1() {
        this(6);
    }
}
