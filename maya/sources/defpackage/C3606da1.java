package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: da1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3606da1 {
    public static final int[] o = {0, 120, 300, 320, 530, 940, 0};
    public static final int[] p = {0, 0, 1, 1, 2, 4, 0};
    public static final int[] q = {0, 5, 8, 14, 24, 40, 60, 0};
    public static final int[] r = {0, 10, 16, 28, 48, 80, 120, 0};
    public final int a;
    public final long[] b;
    public final int[] c;
    public final int[] d;
    public final byte[] e;
    public final byte[] f;
    public final int[][] g;
    public final int[][] h;
    public final int[][] i;
    public final int[][] j;
    public long k;
    public long l;
    public long m;
    public InterfaceC0439Ef0 n;

    public C3606da1(int i) {
        int i2 = 1 << i;
        this.a = i2 - 1;
        this.b = new long[i2];
        this.c = new int[i2];
        this.d = new int[i2];
        this.e = new byte[i2];
        this.f = new byte[i2];
        int[][] iArr = new int[64];
        for (int i3 = 0; i3 < 64; i3++) {
            iArr[i3] = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        this.g = iArr;
        int[][] iArr2 = new int[64];
        for (int i4 = 0; i4 < 64; i4++) {
            iArr2[i4] = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        this.h = iArr2;
        int[][] iArr3 = new int[64];
        for (int i5 = 0; i5 < 64; i5++) {
            iArr3[i5] = new int[2];
        }
        this.i = iArr3;
        int[][] iArr4 = new int[16];
        for (int i6 = 0; i6 < 16; i6++) {
            iArr4[i6] = new int[64];
        }
        this.j = iArr4;
        this.n = C7294sK0.s0;
    }

    public static int b(C4007fB1 c4007fB1) {
        int i;
        int i2;
        int[] iArr;
        int i3;
        int i4 = 2;
        int[] iArr2 = new int[2];
        int[][] iArr3 = new int[2];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 8;
            if (i6 >= 2) {
                break;
            }
            iArr3[i6] = new int[8];
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            iArr = c4007fB1.a;
            if (i7 >= 64) {
                break;
            }
            int i11 = iArr[i7];
            if (i11 != 0) {
                int i12 = i11 & 7;
                int i13 = i11 >> 3;
                int i14 = i13 == 0 ? i7 : i7 ^ 56;
                int i15 = i13 == 0 ? 1 : -1;
                i8 = ((AbstractC9062zO2.a[i12] + YD1.a[i12][i14]) * i15) + i8;
                i9 = ((o[i12] + YD1.b[i12][i14]) * i15) + i9;
                i10 += p[i12];
                if (i12 == 3) {
                    iArr2[i13] = iArr2[i13] + 1;
                }
                if (i12 == 1) {
                    int[] iArr4 = iArr3[i13];
                    int i16 = i7 & 7;
                    iArr4[i16] = iArr4[i16] + 1;
                }
            }
            i7++;
        }
        if (iArr2[0] >= 2) {
            i8 += 30;
            i9 += 45;
        }
        if (iArr2[1] >= 2) {
            i8 -= 30;
            i9 -= 45;
        }
        int i17 = 0;
        while (i17 < i4) {
            int i18 = i17 == 0 ? 1 : -1;
            int i19 = i5;
            while (i19 < 8) {
                int[] iArr5 = iArr3[i17];
                int i20 = iArr5[i19];
                if (i20 > 1) {
                    int i21 = i20 - 1;
                    i8 -= (i18 * 12) * i21;
                    i9 -= (i18 * 20) * i21;
                }
                if (i20 > 0) {
                    int i22 = i19 > 0 ? iArr5[i19 - 1] : 0;
                    int i23 = i19 < 7 ? iArr5[i19 + 1] : 0;
                    if (i22 == 0 && i23 == 0) {
                        i8 -= i18 * 10;
                        i9 -= i18 * 14;
                    }
                }
                i19++;
            }
            i17++;
            i4 = 2;
            i5 = 0;
        }
        int i24 = 0;
        for (i2 = 64; i24 < i2; i2 = 64) {
            int i25 = iArr[i24];
            if ((i25 & 7) == 1) {
                int i26 = i25 >> 3;
                int i27 = i24 & 7;
                int i28 = i24 >> 3;
                int i29 = 1 | ((i26 ^ 1) << 3);
                C8704xy0 c8704xy0 = i26 == 0 ? new C8704xy0(i28 + 1, 6, 1) : BU2.v(1, i28);
                int i30 = c8704xy0.N;
                int i31 = c8704xy0.O;
                if (i30 <= i31) {
                    while (true) {
                        int i32 = i27 - 1;
                        int i33 = i27 + 1;
                        if (i32 <= i33) {
                            while (true) {
                                if (i32 < 0 || i32 >= i || iArr[(i30 * 8) + i32] != i29) {
                                    if (i32 == i33) {
                                        break;
                                    }
                                    i32++;
                                    i = 8;
                                }
                            }
                        }
                        if (i30 == i31) {
                            break;
                        }
                        i30++;
                        i = 8;
                    }
                }
                if (i26 != 0) {
                    i28 = 7 - i28;
                }
                int i34 = i26 == 0 ? 1 : -1;
                int i35 = (q[i28] * i34) + i8;
                i9 = (i34 * r[i28]) + i9;
                i8 = i35;
            }
            i24++;
            i = 8;
        }
        if (i10 > 24) {
            i10 = 24;
        }
        int i36 = (((24 - i10) * i9) + (i8 * i10)) / 24;
        if (i10 <= 6) {
            if (Math.abs(i36) < 300) {
                i3 = 0;
            } else {
                char c = i36 > 0 ? (char) 0 : (char) 1;
                int[] iArr6 = c4007fB1.h;
                int i37 = iArr6[c];
                int i38 = iArr6[c ^ 1];
                int i39 = i38 & 7;
                int i40 = i38 >> 3;
                int max = ((7 - Math.max(Math.abs((i37 & 7) - i39), Math.abs((i37 >> 3) - i40))) * 6) + (Math.max(3 - Math.min(i39, 7 - i39), 3 - Math.min(i40, 7 - i40)) * 15);
                i3 = c == 0 ? max : -max;
            }
            i36 += i3;
        }
        if (c4007fB1.b != 0) {
            i36 = -i36;
        }
        return i36 + 10;
    }

    public static void e(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = i;
        for (int i4 = i + 1; i4 < i2; i4++) {
            if (iArr2[i4] > iArr2[i3]) {
                i3 = i4;
            }
        }
        if (i3 != i) {
            int i5 = iArr[i];
            iArr[i] = iArr[i3];
            iArr[i3] = i5;
            int i6 = iArr2[i];
            iArr2[i] = iArr2[i3];
            iArr2[i3] = i6;
        }
    }

    public final void a(C3355ca1 c3355ca1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.k = 0L;
        long j = c3355ca1.b;
        this.l = j > 0 ? System.nanoTime() + (j * 1000000) : 0L;
        this.m = c3355ca1.c;
        this.n = interfaceC0439Ef0;
        for (int[] iArr : this.i) {
            AbstractC6140ni.n(0, iArr);
        }
        for (int[] iArr2 : this.j) {
            int length = iArr2.length;
            for (int i = 0; i < length; i++) {
                iArr2[i] = iArr2[i] >> 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x00b7, code lost:
    
        if (r1 >= r46) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c(C4007fB1 c4007fB1, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int[] iArr;
        byte[] bArr;
        byte[] bArr2;
        long[] jArr;
        int i7;
        int[] iArr2;
        boolean z2;
        int i8;
        int i9;
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int[] iArr3;
        int i14;
        int i15;
        char c;
        int i16;
        int i17;
        int i18;
        int[] iArr4;
        int i19;
        int i20;
        int i21;
        int[] iArr5;
        byte[] bArr3;
        long[] jArr2;
        int i22;
        byte[] bArr4;
        long j = this.k + 1;
        this.k = j;
        if ((j & 1023) == 0 && i()) {
            throw Z91.N;
        }
        int i23 = c4007fB1.e;
        if (i23 < 100) {
            int i24 = c4007fB1.q;
            int max = Math.max(0, (i24 - 1) - i23);
            int i25 = i24 - 3;
            while (true) {
                if (i25 >= max) {
                    if (c4007fB1.p[i25] == c4007fB1.g) {
                        break;
                    }
                    i25 -= 2;
                } else if (!c4007fB1.f()) {
                    if (i4 >= 62) {
                        return b(c4007fB1);
                    }
                    boolean e = c4007fB1.e();
                    int i26 = e ? i + 1 : i;
                    if (i26 <= 0) {
                        return f(c4007fB1, i2, i3, i4, false);
                    }
                    int i27 = i4 - 30000;
                    if (i27 >= i3) {
                        return i27;
                    }
                    long j2 = c4007fB1.g;
                    int i28 = (int) (this.a & j2);
                    long[] jArr3 = this.b;
                    long j3 = jArr3[i28];
                    byte[] bArr5 = this.f;
                    int i29 = i27;
                    int[] iArr6 = this.d;
                    int[] iArr7 = this.c;
                    byte[] bArr6 = this.e;
                    if (j3 == j2) {
                        int i30 = iArr7[i28];
                        if (bArr6[i28] >= i26) {
                            int i31 = iArr6[i28];
                            if (i31 >= 29936) {
                                i31 -= i4;
                            } else if (i31 <= -29936) {
                                i31 += i4;
                            }
                            byte b = bArr5[i28];
                            if (b != 0) {
                                i5 = i30;
                                if (b != 1) {
                                    if (b == 2 && i31 <= i2) {
                                        return i31;
                                    }
                                }
                            }
                            return i31;
                        }
                        i5 = i30;
                    } else {
                        i5 = 0;
                    }
                    int[] iArr8 = c4007fB1.a;
                    if (!z || e || i26 < 3) {
                        i6 = i29;
                        iArr = iArr8;
                        bArr = bArr5;
                        bArr2 = bArr6;
                        jArr = jArr3;
                        i7 = i28;
                        iArr2 = iArr6;
                        z2 = true;
                        i8 = 2;
                    } else {
                        int i32 = c4007fB1.b;
                        byte[] bArr7 = bArr5;
                        int i33 = 0;
                        while (true) {
                            if (i33 >= 64) {
                                i6 = i29;
                                iArr = iArr8;
                                bArr2 = bArr6;
                                jArr = jArr3;
                                i7 = i28;
                                bArr = bArr7;
                                z2 = true;
                                i8 = 2;
                                break;
                            }
                            int i34 = iArr8[i33];
                            if (i34 != 0) {
                                int[] iArr9 = iArr8;
                                if ((i34 >> 3) == i32) {
                                    int i35 = i34 & 7;
                                    if (i35 == 1) {
                                        i21 = i29;
                                        bArr3 = bArr6;
                                        i22 = i28;
                                        bArr4 = bArr7;
                                        iArr5 = iArr9;
                                    } else if (i35 == 6) {
                                        i21 = i29;
                                        bArr3 = bArr6;
                                        i22 = i28;
                                        bArr4 = bArr7;
                                        iArr5 = iArr9;
                                    } else if (b(c4007fB1) >= i3) {
                                        if (c4007fB1.i == c4007fB1.j.length) {
                                            c4007fB1.d();
                                        }
                                        int[] iArr10 = c4007fB1.j;
                                        int i36 = c4007fB1.i;
                                        iArr10[i36] = 0;
                                        c4007fB1.l[i36] = c4007fB1.c;
                                        int[] iArr11 = c4007fB1.m;
                                        int i37 = c4007fB1.d;
                                        iArr11[i36] = i37;
                                        int[] iArr12 = c4007fB1.n;
                                        int i38 = c4007fB1.e;
                                        iArr12[i36] = i38;
                                        long[] jArr4 = c4007fB1.o;
                                        byte[] bArr8 = bArr6;
                                        long[] jArr5 = jArr3;
                                        long j4 = c4007fB1.g;
                                        jArr4[i36] = j4;
                                        c4007fB1.k[i36] = 0;
                                        if (i37 >= 0) {
                                            j4 ^= AbstractC3781eH2.e[i37 & 7];
                                        }
                                        c4007fB1.d = -1;
                                        c4007fB1.b ^= 1;
                                        long j5 = j4 ^ AbstractC3781eH2.c;
                                        c4007fB1.g = j5;
                                        c4007fB1.e = i38 + 1;
                                        c4007fB1.i = i36 + 1;
                                        int i39 = c4007fB1.q;
                                        long[] jArr6 = c4007fB1.p;
                                        if (i39 == jArr6.length) {
                                            c4007fB1.p = Arrays.copyOf(jArr6, jArr6.length * 2);
                                        }
                                        long[] jArr7 = c4007fB1.p;
                                        int i40 = c4007fB1.q;
                                        c4007fB1.q = i40 + 1;
                                        jArr7[i40] = j5;
                                        int i41 = -i3;
                                        iArr = iArr9;
                                        i8 = 2;
                                        bArr = bArr7;
                                        bArr2 = bArr8;
                                        jArr = jArr5;
                                        i7 = i28;
                                        i6 = i29;
                                        iArr2 = iArr6;
                                        int i42 = -c(c4007fB1, i26 - 3, i41, i41 + 1, i4 + 1, false);
                                        int i43 = c4007fB1.i - 1;
                                        c4007fB1.i = i43;
                                        c4007fB1.q--;
                                        z2 = true;
                                        c4007fB1.b ^= 1;
                                        c4007fB1.c = c4007fB1.l[i43];
                                        c4007fB1.d = c4007fB1.m[i43];
                                        c4007fB1.e = c4007fB1.n[i43];
                                        c4007fB1.g = c4007fB1.o[i43];
                                        if (i42 >= i3) {
                                            return i3;
                                        }
                                    } else {
                                        i6 = i29;
                                        bArr2 = bArr6;
                                        i7 = i28;
                                        bArr = bArr7;
                                        iArr = iArr9;
                                        z2 = true;
                                        i8 = 2;
                                        jArr = jArr3;
                                    }
                                } else {
                                    i21 = i29;
                                    bArr3 = bArr6;
                                    i22 = i28;
                                    bArr4 = bArr7;
                                    iArr5 = iArr9;
                                }
                                jArr2 = jArr3;
                            } else {
                                i21 = i29;
                                iArr5 = iArr8;
                                bArr3 = bArr6;
                                jArr2 = jArr3;
                                i22 = i28;
                                bArr4 = bArr7;
                            }
                            i33++;
                            bArr6 = bArr3;
                            iArr8 = iArr5;
                            i29 = i21;
                            iArr6 = iArr6;
                            jArr3 = jArr2;
                            i28 = i22;
                            bArr7 = bArr4;
                        }
                        iArr2 = iArr6;
                    }
                    int[] iArr13 = this.g[i4];
                    int[] iArr14 = this.h[i4];
                    int[] iArr15 = iArr14;
                    int k = c4007fB1.k(iArr13, false);
                    int[] iArr16 = iArr13;
                    d(c4007fB1, iArr13, iArr14, k, i5, i4);
                    int i44 = -32000;
                    int i45 = i2;
                    int i46 = 0;
                    int i47 = 0;
                    int i48 = 0;
                    while (true) {
                        if (i47 >= k) {
                            i9 = 1;
                            break;
                        }
                        e(i47, k, iArr16, iArr15);
                        int i49 = iArr16[i47];
                        c4007fB1.h(i49);
                        int i50 = c4007fB1.b;
                        int i51 = k;
                        if (c4007fB1.a(c4007fB1.h[i50 ^ 1], i50)) {
                            c4007fB1.m();
                            i11 = i51;
                            i13 = i47;
                            iArr3 = iArr15;
                            iArr4 = iArr16;
                        } else {
                            int i52 = i46 + 1;
                            int i53 = c4007fB1.i;
                            if ((i53 == 0 ? 0 : c4007fB1.k[i53 - 1]) == 0 && ((i49 >> 12) & 7) == 0) {
                                i10 = 1;
                                z3 = true;
                            } else {
                                i10 = 1;
                                z3 = false;
                            }
                            if (i52 == i10) {
                                i12 = i49;
                                i11 = i51;
                                i13 = i47;
                                iArr3 = iArr15;
                                i14 = i44;
                                i20 = -c(c4007fB1, i26 - 1, -i3, -i45, i4 + 1, true);
                                iArr4 = iArr16;
                                i19 = i45;
                                i17 = i52;
                            } else {
                                i11 = i51;
                                i12 = i49;
                                int i54 = i45;
                                i13 = i47;
                                iArr3 = iArr15;
                                i14 = i44;
                                if (!z3 || e) {
                                    i15 = i52;
                                    c = 3;
                                } else {
                                    c = 3;
                                    if (i26 >= 3) {
                                        i15 = i52;
                                        if (i15 > 4 && !c4007fB1.e()) {
                                            i16 = 1;
                                            int i55 = i26 - 1;
                                            int i56 = -i54;
                                            int i57 = i4 + 1;
                                            i17 = i15;
                                            i18 = -c(c4007fB1, i55 - i16, i56 - 1, i56, i57, true);
                                            if (i18 > i54 || (i16 <= 0 && i18 >= i3)) {
                                                iArr4 = iArr16;
                                                i19 = i54;
                                            } else {
                                                iArr4 = iArr16;
                                                i19 = i54;
                                                i18 = -c(c4007fB1, i55, -i3, i56, i57, true);
                                            }
                                            i20 = i18;
                                        }
                                    } else {
                                        i15 = i52;
                                    }
                                }
                                i16 = 0;
                                int i552 = i26 - 1;
                                int i562 = -i54;
                                int i572 = i4 + 1;
                                i17 = i15;
                                i18 = -c(c4007fB1, i552 - i16, i562 - 1, i562, i572, true);
                                if (i18 > i54) {
                                }
                                iArr4 = iArr16;
                                i19 = i54;
                                i20 = i18;
                            }
                            c4007fB1.m();
                            if (i20 > i14) {
                                i14 = i20;
                                i48 = i12;
                            }
                            if (i20 <= i19) {
                                i44 = i14;
                                i45 = i19;
                            } else if (i20 >= i3) {
                                if (z3) {
                                    int[] iArr17 = this.i[i4];
                                    int i58 = iArr17[0];
                                    int i59 = i12;
                                    i9 = 1;
                                    if (i58 != i59) {
                                        iArr17[1] = i58;
                                        iArr17[0] = i59;
                                    }
                                    int[] iArr18 = this.j[iArr[i59 & 63]];
                                    int i60 = (i59 >> 6) & 63;
                                    iArr18[i60] = (i26 * i26) + iArr18[i60];
                                } else {
                                    i9 = 1;
                                }
                                i44 = i14;
                                i46 = i17;
                            } else {
                                i45 = i20;
                                i44 = i14;
                            }
                            i46 = i17;
                        }
                        i47 = i13 + 1;
                        k = i11;
                        iArr15 = iArr3;
                        iArr16 = iArr4;
                    }
                    if (i46 == 0) {
                        if (e) {
                            return i6;
                        }
                        return 0;
                    }
                    int i61 = i44 >= i3 ? i9 : i44 > i2 ? 0 : i8;
                    long j6 = jArr[i7];
                    long j7 = c4007fB1.g;
                    if (j6 != j7 || i26 >= bArr2[i7]) {
                        jArr[i7] = j7;
                        iArr7[i7] = i48;
                        iArr2[i7] = i44 >= 29936 ? i44 + i4 : i44 <= -29936 ? i44 - i4 : i44;
                        if (i26 > 127) {
                            i26 = 127;
                        }
                        bArr2[i7] = (byte) i26;
                        bArr[i7] = (byte) i61;
                    }
                    return i44;
                }
            }
        }
        return 0;
    }

    public final void d(C4007fB1 c4007fB1, int[] iArr, int[] iArr2, int i, int i2, int i3) {
        int i4;
        int[] iArr3 = this.i[i3];
        for (int i5 = 0; i5 < i; i5++) {
            int i6 = iArr[i5];
            int i7 = (i6 >> 6) & 63;
            int[] iArr4 = c4007fB1.a;
            int i8 = iArr4[i7];
            int i9 = iArr4[i6 & 63];
            if (i6 == i2) {
                i4 = 1000000;
            } else if (i8 != 0) {
                int[] iArr5 = AbstractC9062zO2.a;
                i4 = ((iArr5[i8 & 7] * 10) + 100000) - (iArr5[i9 & 7] / 10);
            } else {
                int i10 = (i6 >> 12) & 7;
                if (i10 != 0) {
                    i4 = 90000 + i10;
                } else if (((i6 >> 15) & 3) == 2) {
                    i4 = 100990;
                } else if (i6 == iArr3[0]) {
                    i4 = 80000;
                } else if (i6 == iArr3[1]) {
                    i4 = 79000;
                } else {
                    i4 = this.j[i9][i7];
                    if (i4 > 70000) {
                        i4 = 70000;
                    }
                }
            }
            iArr2[i5] = i4;
        }
    }

    public final int f(C4007fB1 c4007fB1, int i, int i2, int i3, boolean z) {
        int i4;
        if (z) {
            this.k++;
        } else {
            long j = this.k + 1;
            this.k = j;
            if ((1023 & j) == 0 && i()) {
                throw Z91.N;
            }
        }
        int b = b(c4007fB1);
        if (b >= i2) {
            return b;
        }
        int i5 = b > i ? b : i;
        if (i3 >= 62) {
            return b;
        }
        int[] iArr = this.g[i3];
        int[] iArr2 = this.h[i3];
        int k = c4007fB1.k(iArr, true);
        d(c4007fB1, iArr, iArr2, k, 0, i3);
        int i6 = b;
        int i7 = 0;
        while (i7 < k) {
            e(i7, k, iArr, iArr2);
            int i8 = iArr[i7];
            if (AbstractC9062zO2.a[c4007fB1.a[(i8 >> 6) & 63] & 7] + (((i8 >> 12) & 7) != 0 ? 800 : 0) + b + 200 >= i5 || ((i8 >> 15) & 3) == 2) {
                c4007fB1.h(i8);
                int i9 = c4007fB1.b;
                if (c4007fB1.a(c4007fB1.h[i9 ^ 1], i9)) {
                    c4007fB1.m();
                } else {
                    int i10 = i6;
                    i4 = i7;
                    int i11 = -f(c4007fB1, -i2, -i5, i3 + 1, z);
                    c4007fB1.m();
                    if (i11 > i10) {
                        i10 = i11;
                    }
                    if (i11 > i5) {
                        if (i11 >= i2) {
                            return i10;
                        }
                        i5 = i11;
                    }
                    i6 = i10;
                    i7 = i4 + 1;
                }
            }
            i4 = i7;
            i7 = i4 + 1;
        }
        return i6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0101  */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List g(C4007fB1 c4007fB1, C3355ca1 c3355ca1, int i, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int i2;
        boolean z;
        ?? k0;
        int i3;
        int i4;
        ArrayList arrayList;
        int i5;
        int i6;
        a(c3355ca1, interfaceC0439Ef0);
        C4007fB1 b = c4007fB1.b();
        ArrayList g = b.g();
        if (g.isEmpty()) {
            return H30.N;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(g, 10));
        Iterator it = g.iterator();
        while (true) {
            i2 = 0;
            if (it.hasNext()) {
                arrayList2.add(new C3105ba1(((Number) it.next()).intValue(), 0));
            } else {
                try {
                    break;
                } catch (Z91 unused) {
                }
            }
        }
        int i7 = 1;
        int l = BU2.l(c3355ca1.a, 1, 56);
        if (1 <= l) {
            ArrayList arrayList3 = arrayList2;
            boolean z2 = false;
            int i8 = 1;
            while (true) {
                try {
                    ArrayList arrayList4 = new ArrayList(arrayList3.size());
                    Iterator it2 = arrayList3.iterator();
                    int i9 = -32000;
                    int i10 = i2;
                    while (it2.hasNext()) {
                        int i11 = i10 + 1;
                        int i12 = ((C3105ba1) it2.next()).a;
                        b.h(i12);
                        if (i10 == 0) {
                            i3 = i12;
                            i4 = i9;
                            arrayList = arrayList4;
                            i6 = -c(b, i8 - 1, -32000, 32000, 1, true);
                            i5 = i8;
                        } else {
                            i3 = i12;
                            i4 = i9;
                            arrayList = arrayList4;
                            int i13 = i8;
                            int i14 = (i4 - i) - i7;
                            if (i14 < -31999) {
                                i14 = -31999;
                            }
                            i5 = i13;
                            i6 = -c(b, i13 - 1, -32000, -i14, 1, true);
                        }
                        b.m();
                        i9 = i6 > i4 ? i6 : i4;
                        C3105ba1 c3105ba1 = new C3105ba1(i3, i6);
                        ArrayList arrayList5 = arrayList;
                        arrayList5.add(c3105ba1);
                        arrayList4 = arrayList5;
                        i8 = i5;
                        i10 = i11;
                        i7 = 1;
                    }
                    int i15 = i8;
                    k0 = SK.k0(arrayList4, new C4528hG0(22));
                    try {
                        if (i() || i15 == l) {
                            break;
                        }
                        i8 = i15 + 1;
                        i2 = 0;
                        i7 = 1;
                        z2 = true;
                        arrayList3 = k0;
                    } catch (Z91 unused2) {
                    }
                } catch (Z91 unused3) {
                    arrayList2 = arrayList3;
                    z = z2;
                }
            }
            arrayList2 = k0;
            z = true;
            if (!z) {
                return arrayList2;
            }
            C4007fB1 b2 = c4007fB1.b();
            ArrayList arrayList6 = new ArrayList(UK.t(g, 10));
            Iterator it3 = g.iterator();
            while (it3.hasNext()) {
                int intValue = ((Number) it3.next()).intValue();
                b2.h(intValue);
                int i16 = -f(b2, -32000, 32000, 1, true);
                b2.m();
                arrayList6.add(new C3105ba1(intValue, i16));
            }
            return SK.k0(arrayList6, new C4528hG0(23));
        }
        z = false;
        if (!z) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2854aa1 h(C4007fB1 c4007fB1, C3355ca1 c3355ca1, InterfaceC0439Ef0 interfaceC0439Ef0) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int c;
        a(c3355ca1, interfaceC0439Ef0);
        C4007fB1 b = c4007fB1.b();
        ArrayList g = b.g();
        if (g.isEmpty()) {
            return new C2854aa1(0, b.e() ? -30000 : 0, 0, 0L);
        }
        int intValue = ((Number) g.get(0)).intValue();
        ArrayList arrayList = new ArrayList(g);
        int i11 = -32000;
        try {
            int l = BU2.l(c3355ca1.a, 1, 56);
            i3 = intValue;
            if (1 <= l) {
                ArrayList arrayList2 = arrayList;
                i2 = 1;
                int i12 = 0;
                int i13 = -32000;
                while (true) {
                    try {
                        int intValue2 = ((Number) arrayList2.get(r9)).intValue();
                        Iterator it = arrayList2.iterator();
                        int i14 = intValue2;
                        int i15 = r9;
                        int i16 = -32000;
                        while (it.hasNext()) {
                            int i17 = i15 + 1;
                            int intValue3 = ((Number) it.next()).intValue();
                            b.h(intValue3);
                            if (i15 == 0) {
                                i7 = intValue3;
                                i8 = i16;
                                i9 = i14;
                                c = c(b, i2 - 1, -32000, -i16, 1, true);
                            } else {
                                i7 = intValue3;
                                i8 = i16;
                                i9 = i14;
                                int i18 = i2 - 1;
                                int i19 = -i8;
                                i10 = -c(b, i18, i19 - 1, i19, 1, true);
                                if (i10 > i8) {
                                    c = c(b, i18, -32000, i19, 1, true);
                                }
                                i16 = i10;
                                b.m();
                                if (i16 <= i8) {
                                    i15 = i17;
                                    i14 = i7;
                                } else {
                                    i14 = i9;
                                    i16 = i8;
                                    i15 = i17;
                                }
                            }
                            i10 = -c;
                            i16 = i10;
                            b.m();
                            if (i16 <= i8) {
                            }
                        }
                        i4 = i16;
                        int i20 = i14;
                        try {
                            List singletonList = Collections.singletonList(Integer.valueOf(i20));
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : arrayList2) {
                                i5 = i20;
                                if (((Number) obj).intValue() != i5) {
                                    try {
                                        arrayList3.add(obj);
                                    } catch (Z91 unused) {
                                        intValue = i5;
                                        i11 = i4;
                                        i = i2;
                                        i3 = intValue;
                                        i2 = i;
                                        return new C2854aa1(i3, i2 != 0 ? b(c4007fB1.b()) : i11, i2, this.k);
                                    }
                                }
                                i20 = i5;
                            }
                            i6 = i20;
                            arrayList2 = new ArrayList(SK.d0(arrayList3, singletonList));
                            if (i4 >= 29936 || i() || i2 == l) {
                                break;
                            }
                            i3 = i6;
                            i13 = i4;
                            i12 = i2;
                            r9 = 0;
                            i2++;
                        } catch (Z91 unused2) {
                            i5 = i20;
                        }
                    } catch (Z91 unused3) {
                        intValue = i3;
                        i11 = i13;
                        i = i12;
                    }
                }
                i3 = i6;
                i11 = i4;
            } else {
                i2 = 0;
            }
        } catch (Z91 unused4) {
            i = 0;
        }
        return new C2854aa1(i3, i2 != 0 ? b(c4007fB1.b()) : i11, i2, this.k);
    }

    public final boolean i() {
        if (this.l == 0 || System.nanoTime() <= this.l) {
            long j = this.m;
            if ((j <= 0 || this.k < j) && !((Boolean) this.n.a()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
