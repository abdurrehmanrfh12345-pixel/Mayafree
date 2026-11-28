package defpackage;

import java.util.Arrays;

/* renamed from: pd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6622pd1 {
    public long[] a;
    public int[] b;
    public Object[] c;
    public int d;
    public int e;
    public int f;

    public C6622pd1(int i) {
        this.a = VN1.a;
        this.b = AbstractC0307Cy0.a;
        this.c = AbstractC3539dJ2.c;
        if (i >= 0) {
            g(VN1.f(i));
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
        this.f = VN1.c(this.d) - this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int i) {
        int i2;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[i2] == i) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return i2 >= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i) {
        int i2;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[i2] == i) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return i2 >= 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(int i) {
        long j;
        int i2;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        long j2;
        int i3;
        char c = 11601;
        int hashCode = Integer.hashCode(i) * (-862048943);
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
            int i12 = i9;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            for (long j6 = (~j5) & (j5 - 72340172838076673L) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int numberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j6) >> 3)) & i7;
                if (this.b[numberOfTrailingZeros] == i) {
                    return numberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int e = e(i5);
                long j7 = 128;
                long j8 = 255;
                if (this.f == 0) {
                    long j9 = 254;
                    if (((this.a[e >> 3] >> ((e & 7) << 3)) & 255) != 254) {
                        int i13 = this.d;
                        if (i13 > 8) {
                            i2 = i5;
                            if (Long.compareUnsigned(this.e * 32, i13 * 25) <= 0) {
                                long[] jArr3 = this.a;
                                int i14 = this.d;
                                int[] iArr3 = this.b;
                                Object[] objArr = this.c;
                                VN1.a(jArr3, i14);
                                int i15 = 0;
                                int i16 = -1;
                                while (i15 != i14) {
                                    int i17 = i15 >> 3;
                                    int i18 = (i15 & 7) << 3;
                                    long j10 = (jArr3[i17] >> i18) & 255;
                                    if (j10 == j7) {
                                        i16 = i15;
                                        i15++;
                                    } else if (j10 != j9) {
                                        i15++;
                                    } else {
                                        int hashCode2 = Integer.hashCode(iArr3[i15]) * (-862048943);
                                        int i19 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                        int e2 = e(i19);
                                        int i20 = i19 & i14;
                                        if (((e2 - i20) & i14) / 8 == ((i15 - i20) & i14) / 8) {
                                            jArr3[i17] = (jArr3[i17] & (~(255 << i18))) | ((r20 & 127) << i18);
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i15++;
                                        } else {
                                            int i21 = i15;
                                            int i22 = e2 >> 3;
                                            long j11 = jArr3[i22];
                                            int i23 = (e2 & 7) << 3;
                                            if (((j11 >> i23) & 255) == 128) {
                                                j2 = j4;
                                                iArr2 = iArr3;
                                                jArr3[i22] = ((~(255 << i23)) & j11) | ((r20 & 127) << i23);
                                                jArr3[i17] = (jArr3[i17] & (~(255 << i18))) | (128 << i18);
                                                iArr2[e2] = iArr2[i21];
                                                iArr2[i21] = 0;
                                                objArr[e2] = objArr[i21];
                                                objArr[i21] = null;
                                                i16 = i21;
                                                i3 = i14;
                                            } else {
                                                int i24 = i14;
                                                iArr2 = iArr3;
                                                j2 = j4;
                                                jArr3[i22] = ((r20 & 127) << i23) | ((~(255 << i23)) & j11);
                                                int i25 = i16;
                                                if (i25 == -1) {
                                                    i3 = i24;
                                                    i16 = VN1.b(jArr3, i21 + 1, i3);
                                                } else {
                                                    i3 = i24;
                                                    i16 = i25;
                                                }
                                                iArr2[i16] = iArr2[e2];
                                                iArr2[e2] = iArr2[i21];
                                                iArr2[i21] = iArr2[i16];
                                                objArr[i16] = objArr[e2];
                                                objArr[e2] = objArr[i21];
                                                objArr[i21] = objArr[i16];
                                                i21--;
                                            }
                                            jArr3[jArr3.length - 1] = (jArr3[0] & 72057594037927935L) | Long.MIN_VALUE;
                                            i15 = i21 + 1;
                                            i14 = i3;
                                            j4 = j2;
                                            iArr3 = iArr2;
                                        }
                                        j7 = 128;
                                        j9 = 254;
                                    }
                                }
                                j = j4;
                                this.f = VN1.c(this.d) - this.e;
                                e = e(i2);
                                this.e++;
                                int i26 = this.f;
                                long[] jArr4 = this.a;
                                int i27 = e >> 3;
                                long j12 = jArr4[i27];
                                int i28 = (e & 7) << 3;
                                this.f = i26 - (((j12 >> i28) & 255) != 128 ? 0 : 1);
                                int i29 = this.d;
                                long j13 = (j12 & (~(255 << i28))) | (j << i28);
                                jArr4[i27] = j13;
                                jArr4[(((e - 7) & i29) + (i29 & 7)) >> 3] = j13;
                                return e;
                            }
                        } else {
                            i2 = i5;
                        }
                        j = j4;
                        int d = VN1.d(this.d);
                        long[] jArr5 = this.a;
                        int[] iArr4 = this.b;
                        Object[] objArr2 = this.c;
                        int i30 = this.d;
                        g(d);
                        long[] jArr6 = this.a;
                        int[] iArr5 = this.b;
                        Object[] objArr3 = this.c;
                        int i31 = this.d;
                        int i32 = 0;
                        while (i32 < i30) {
                            if (((jArr5[i32 >> 3] >> ((i32 & 7) << 3)) & j8) < 128) {
                                int i33 = iArr4[i32];
                                int hashCode3 = Integer.hashCode(i33) * (-862048943);
                                int i34 = hashCode3 ^ (hashCode3 << 16);
                                int e3 = e(i34 >>> 7);
                                long j14 = i34 & 127;
                                int i35 = e3 >> 3;
                                int i36 = (e3 & 7) << 3;
                                jArr = jArr5;
                                iArr = iArr4;
                                long j15 = (jArr6[i35] & (~(255 << i36))) | (j14 << i36);
                                jArr6[i35] = j15;
                                jArr6[(((e3 - 7) & i31) + (i31 & 7)) >> 3] = j15;
                                iArr5[e3] = i33;
                                objArr3[e3] = objArr2[i32];
                            } else {
                                jArr = jArr5;
                                iArr = iArr4;
                            }
                            i32++;
                            jArr5 = jArr;
                            iArr4 = iArr;
                            j8 = 255;
                        }
                        e = e(i2);
                        this.e++;
                        int i262 = this.f;
                        long[] jArr42 = this.a;
                        int i272 = e >> 3;
                        long j122 = jArr42[i272];
                        int i282 = (e & 7) << 3;
                        this.f = i262 - (((j122 >> i282) & 255) != 128 ? 0 : 1);
                        int i292 = this.d;
                        long j132 = (j122 & (~(255 << i282))) | (j << i282);
                        jArr42[i272] = j132;
                        jArr42[(((e - 7) & i292) + (i292 & 7)) >> 3] = j132;
                        return e;
                    }
                }
                j = j4;
                this.e++;
                int i2622 = this.f;
                long[] jArr422 = this.a;
                int i2722 = e >> 3;
                long j1222 = jArr422[i2722];
                int i2822 = (e & 7) << 3;
                this.f = i2622 - (((j1222 >> i2822) & 255) != 128 ? 0 : 1);
                int i2922 = this.d;
                long j1322 = (j1222 & (~(255 << i2822))) | (j << i2822);
                jArr422[i2722] = j1322;
                jArr422[(((e - 7) & i2922) + (i2922 & 7)) >> 3] = j1322;
                return e;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
            c = c;
        }
    }

    public final int e(int i) {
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6622pd1)) {
            return false;
        }
        C6622pd1 c6622pd1 = (C6622pd1) obj;
        if (c6622pd1.e != this.e) {
            return false;
        }
        int[] iArr = this.b;
        Object[] objArr = this.c;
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
                            int i5 = iArr[i4];
                            Object obj2 = objArr[i4];
                            if (obj2 == null) {
                                if (c6622pd1.f(i5) != null || !c6622pd1.c(i5)) {
                                    break loop0;
                                }
                            } else if (!obj2.equals(c6622pd1.f(i5))) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i) {
        int i2;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[i2] == i) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (i2 >= 0) {
            return this.c[i2];
        }
        return null;
    }

    public final void g(int i) {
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
        this.b = new int[max];
        this.c = new Object[max];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0063, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(int i) {
        int i2;
        int hashCode = Integer.hashCode(i) * (-862048943);
        int i3 = hashCode ^ (hashCode << 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63)) | (jArr[i8] >>> i9);
            long j2 = (i4 * 72340172838076673L) ^ j;
            long j3 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                i2 = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[i2] == i) {
                    break loop0;
                }
                j3 &= j3 - 1;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        if (i2 < 0) {
            return null;
        }
        this.e--;
        long[] jArr2 = this.a;
        int i10 = this.d;
        int i11 = i2 >> 3;
        int i12 = (i2 & 7) << 3;
        long j4 = (jArr2[i11] & (~(255 << i12))) | (254 << i12);
        jArr2[i11] = j4;
        jArr2[(((i2 - 7) & i10) + (i10 & 7)) >> 3] = j4;
        Object[] objArr = this.c;
        Object obj = objArr[i2];
        objArr[i2] = null;
        return obj;
    }

    public final int hashCode() {
        int[] iArr = this.b;
        Object[] objArr = this.c;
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
                            int i7 = iArr[i6];
                            Object obj = objArr[i6];
                            i3 += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i7);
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

    public final void i(int i, Object obj) {
        int d = d(i);
        this.b[d] = i;
        this.c[d] = obj;
    }

    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        int[] iArr = this.b;
        Object[] objArr = this.c;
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
                            int i6 = iArr[i5];
                            Object obj = objArr[i5];
                            sb.append(i6);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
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

    public /* synthetic */ C6622pd1() {
        this(6);
    }
}
