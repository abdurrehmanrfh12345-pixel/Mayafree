package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: fB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4007fB1 {
    public int b;
    public int c;
    public int e;
    public long g;
    public int i;
    public int q;
    public final int[] a = new int[64];
    public int d = -1;
    public int f = 1;
    public final int[] h = new int[2];
    public int[] j = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] k = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] l = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] m = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public int[] n = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public long[] o = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public long[] p = new long[512];

    public static void j(int i, int i2, int[] iArr, SG1 sg1, int i3, int i4) {
        if (i != i2) {
            int i5 = sg1.N;
            sg1.N = i5 + 1;
            iArr[i5] = (i4 << 6) | i3;
            return;
        }
        int i6 = sg1.N;
        sg1.N = i6 + 1;
        iArr[i6] = CJ2.b(i3, i4, 5, 0);
        int i7 = sg1.N;
        sg1.N = i7 + 1;
        iArr[i7] = CJ2.b(i3, i4, 4, 0);
        int i8 = sg1.N;
        sg1.N = i8 + 1;
        iArr[i8] = CJ2.b(i3, i4, 3, 0);
        int i9 = sg1.N;
        sg1.N = i9 + 1;
        iArr[i9] = CJ2.b(i3, i4, 2, 0);
    }

    public final boolean a(int i, int i2) {
        int i3 = i & 7;
        int i4 = i >> 3;
        int[] iArr = this.a;
        if (i2 == 0) {
            if (i4 > 0) {
                if (i3 > 0 && iArr[i - 9] == 1) {
                    return true;
                }
                if (i3 < 7 && iArr[i - 7] == 1) {
                    return true;
                }
            }
        } else if (i4 < 7) {
            if (i3 > 0 && iArr[i + 7] == 9) {
                return true;
            }
            if (i3 < 7 && iArr[i + 9] == 9) {
                return true;
            }
        }
        int i5 = i2 << 3;
        int i6 = 2 | i5;
        int[][] iArr2 = AbstractC8130vf2.a;
        for (int i7 : AbstractC8130vf2.a[i]) {
            if (iArr[i7] == i6) {
                return true;
            }
        }
        int i8 = 6 | i5;
        int[][] iArr3 = AbstractC8130vf2.a;
        for (int i9 : AbstractC8130vf2.b[i]) {
            if (iArr[i9] == i8) {
                return true;
            }
        }
        int i10 = 4 | i5;
        int i11 = 3 | i5;
        int i12 = i5 | 5;
        for (int i13 = 0; i13 < 4; i13++) {
            int[][] iArr4 = AbstractC8130vf2.a;
            int[] iArr5 = AbstractC8130vf2.e[i13][i];
            int length = iArr5.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    break;
                }
                int i15 = iArr[iArr5[i14]];
                if (i15 == 0) {
                    i14++;
                } else if (i15 == i10 || i15 == i12) {
                    return true;
                }
            }
        }
        for (int i16 = 4; i16 < 8; i16++) {
            int[][] iArr6 = AbstractC8130vf2.a;
            int[] iArr7 = AbstractC8130vf2.e[i16][i];
            int length2 = iArr7.length;
            int i17 = 0;
            while (true) {
                if (i17 >= length2) {
                    break;
                }
                int i18 = iArr[iArr7[i17]];
                if (i18 == 0) {
                    i17++;
                } else if (i18 == i11 || i18 == i12) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C4007fB1 b() {
        C4007fB1 c4007fB1 = new C4007fB1();
        System.arraycopy(this.a, 0, c4007fB1.a, 0, 64);
        c4007fB1.b = this.b;
        c4007fB1.c = this.c;
        c4007fB1.d = this.d;
        c4007fB1.e = this.e;
        c4007fB1.f = this.f;
        c4007fB1.g = this.g;
        int[] iArr = this.h;
        int i = iArr[0];
        int[] iArr2 = c4007fB1.h;
        iArr2[0] = i;
        iArr2[1] = iArr[1];
        long[] jArr = this.p;
        c4007fB1.p = Arrays.copyOf(jArr, jArr.length);
        c4007fB1.q = this.q;
        return c4007fB1;
    }

    public final boolean c(int i, int i2) {
        int i3 = i >> 3;
        if (i2 == 0 && i3 != 5) {
            return false;
        }
        if (i2 == 1 && i3 != 2) {
            return false;
        }
        int i4 = i2 == 0 ? i - 8 : i + 8;
        int[] iArr = this.a;
        if (iArr[i4] != (((i2 ^ 1) << 3) | 1)) {
            return false;
        }
        int i5 = (i2 << 3) | 1;
        int i6 = i & 7;
        int i7 = i4 >> 3;
        if (i6 > 0) {
            if (iArr[(i7 * 8) + (i6 - 1)] == i5) {
                return true;
            }
        }
        if (i6 < 7) {
            if (iArr[(i7 * 8) + i6 + 1] == i5) {
                return true;
            }
        }
        return false;
    }

    public final void d() {
        int[] iArr = this.j;
        int length = iArr.length * 2;
        this.j = Arrays.copyOf(iArr, length);
        this.k = Arrays.copyOf(this.k, length);
        this.l = Arrays.copyOf(this.l, length);
        this.m = Arrays.copyOf(this.m, length);
        this.n = Arrays.copyOf(this.n, length);
        this.o = Arrays.copyOf(this.o, length);
    }

    public final boolean e() {
        int i = this.b;
        return a(this.h[i], i ^ 1);
    }

    public final boolean f() {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i >= 64) {
                if (i2 <= 1) {
                    return true;
                }
                if (i3 == 0) {
                    return i4 == 0 || i5 == 0;
                }
                return false;
            }
            int i6 = this.a[i] & 7;
            if (i6 == 1) {
                break;
            }
            if (i6 == 2) {
                i2++;
                i3++;
            } else if (i6 == 3) {
                i2++;
                if (((i & 7) + (i >> 3)) % 2 == 1) {
                    i4++;
                } else {
                    i5++;
                }
            } else if (i6 == 4 || i6 == 5) {
                break;
            }
            i++;
        }
        return false;
    }

    public final ArrayList g() {
        int[] iArr = new int[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        int k = k(iArr, false);
        ArrayList arrayList = new ArrayList(k);
        for (int i = 0; i < k; i++) {
            h(iArr[i]);
            int i2 = this.b;
            if (!a(this.h[i2 ^ 1], i2)) {
                arrayList.add(Integer.valueOf(iArr[i]));
            }
            m();
        }
        return arrayList;
    }

    public final void h(int i) {
        C1727Qp1 c1727Qp1;
        C1727Qp1 c1727Qp12;
        if (this.i == this.j.length) {
            d();
        }
        int i2 = i & 63;
        int i3 = (i >> 6) & 63;
        int i4 = (i >> 15) & 3;
        int i5 = (i >> 12) & 7;
        int[] iArr = this.a;
        int i6 = iArr[i2];
        int i7 = this.b;
        int i8 = iArr[i3];
        long j = this.g;
        int[] iArr2 = this.j;
        int i9 = this.i;
        iArr2[i9] = i;
        this.l[i9] = this.c;
        int[] iArr3 = this.m;
        int i10 = this.d;
        iArr3[i9] = i10;
        this.n[i9] = this.e;
        this.o[i9] = j;
        if (i10 >= 0) {
            long[][] jArr = AbstractC3781eH2.b;
            j ^= AbstractC3781eH2.e[i10 & 7];
        }
        int i11 = 0;
        if (i4 == 2) {
            int i12 = i7 == 0 ? i3 - 8 : i3 + 8;
            i8 = iArr[i12];
            iArr[i12] = 0;
            long[][] jArr2 = AbstractC3781eH2.b;
            j ^= AbstractC3781eH2.b[i8][i12];
        } else if (i8 != 0) {
            long[][] jArr3 = AbstractC3781eH2.b;
            j ^= AbstractC3781eH2.b[i8][i3];
        }
        this.k[i9] = i8;
        iArr[i2] = 0;
        long[][] jArr4 = AbstractC3781eH2.b;
        long[][] jArr5 = AbstractC3781eH2.b;
        long j2 = j ^ jArr5[i6][i2];
        int i13 = i5 != 0 ? i5 | (i7 << 3) : i6;
        iArr[i3] = i13;
        long j3 = j2 ^ jArr5[i13][i3];
        if (i4 == 3) {
            if (i3 == 2) {
                c1727Qp1 = new C1727Qp1(0, 3);
            } else if (i3 == 6) {
                c1727Qp1 = new C1727Qp1(7, 5);
            } else if (i3 != 62) {
                c1727Qp12 = new C1727Qp1(56, 59);
                int intValue = ((Number) c1727Qp12.N).intValue();
                int intValue2 = ((Number) c1727Qp12.O).intValue();
                int i14 = iArr[intValue];
                iArr[intValue] = 0;
                iArr[intValue2] = i14;
                long[] jArr6 = jArr5[i14];
                j3 = (j3 ^ jArr6[intValue]) ^ jArr6[intValue2];
            } else {
                c1727Qp1 = new C1727Qp1(63, 61);
            }
            c1727Qp12 = c1727Qp1;
            int intValue3 = ((Number) c1727Qp12.N).intValue();
            int intValue22 = ((Number) c1727Qp12.O).intValue();
            int i142 = iArr[intValue3];
            iArr[intValue3] = 0;
            iArr[intValue22] = i142;
            long[] jArr62 = jArr5[i142];
            j3 = (j3 ^ jArr62[intValue3]) ^ jArr62[intValue22];
        }
        int i15 = i6 & 7;
        if (i15 == 6) {
            this.h[i7] = i3;
        }
        long[] jArr7 = AbstractC3781eH2.d;
        int i16 = this.c;
        long j4 = jArr7[i16] ^ j3;
        int[][] iArr4 = AbstractC8130vf2.a;
        int[] iArr5 = AbstractC8130vf2.f;
        int i17 = i16 & iArr5[i2] & iArr5[i3];
        this.c = i17;
        long j5 = j4 ^ jArr7[i17];
        this.d = -1;
        if (i4 == 1) {
            int i18 = (i2 + i3) / 2;
            if (c(i18, i7 ^ 1)) {
                this.d = i18;
                j5 ^= AbstractC3781eH2.e[i18 & 7];
            }
        }
        if (i15 != 1 && i8 == 0) {
            i11 = this.e + 1;
        }
        this.e = i11;
        if (i7 == 1) {
            this.f++;
        }
        this.b = i7 ^ 1;
        long j6 = AbstractC3781eH2.c ^ j5;
        this.g = j6;
        this.i++;
        int i19 = this.q;
        long[] jArr8 = this.p;
        if (i19 == jArr8.length) {
            this.p = Arrays.copyOf(jArr8, jArr8.length * 2);
        }
        long[] jArr9 = this.p;
        int i20 = this.q;
        this.q = 1 + i20;
        jArr9[i20] = j6;
    }

    public final int i(String str) {
        int i;
        Object obj;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() < 4) {
            return 0;
        }
        int b = H03.b(lowerCase.substring(0, 2));
        int b2 = H03.b(lowerCase.substring(2, 4));
        if (lowerCase.length() < 5 || (i = AbstractC1564Pa2.K(" pnbrqk", lowerCase.charAt(4), 0, false, 6)) < 0) {
            i = 0;
        }
        Iterator it = g().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            int intValue = ((Number) obj).intValue();
            if ((intValue & 63) == b && ((intValue >> 6) & 63) == b2 && ((intValue >> 12) & 7) == i) {
                break;
            }
        }
        Integer num = (Integer) obj;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, SG1] */
    public final int k(int[] iArr, boolean z) {
        int i;
        int i2;
        int i3;
        SG1 sg1;
        int i4;
        int i5;
        int i6;
        int i7 = this.b;
        int i8 = i7 ^ 1;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i11 < 64) {
            int[] iArr2 = this.a;
            int i12 = iArr2[i11];
            if (i12 != 0 && (i12 >> 3) == i7) {
                switch (i12 & 7) {
                    case 1:
                        ?? obj = new Object();
                        obj.N = i10;
                        int i13 = i11 & 7;
                        int i14 = i11 >> 3;
                        int i15 = i7 == 0 ? 8 : -8;
                        int i16 = i7 == 0 ? 1 : 6;
                        int i17 = i7 != 0 ? 1 : 6;
                        int i18 = i11 + i15;
                        if (i18 >= 0 && i18 < 64) {
                            if (iArr2[i18] != 0 || (z && i14 != i17)) {
                                i = i18;
                                i2 = i17;
                                i3 = i14;
                                sg1 = obj;
                            } else {
                                i = i18;
                                i2 = i17;
                                i3 = i14;
                                int i19 = i16;
                                sg1 = obj;
                                j(i14, i17, iArr, obj, i11, i);
                                if (!z && i3 == i19) {
                                    int i20 = i + i15;
                                    if (iArr2[i20] == 0) {
                                        int i21 = sg1.N;
                                        sg1.N = i21 + 1;
                                        iArr[i21] = (i20 << 6) | i11 | 32768;
                                    }
                                }
                            }
                            int[] iArr3 = {-1, 1};
                            int i22 = 0;
                            while (i22 < 2) {
                                int i23 = iArr3[i22];
                                int i24 = i13 + i23;
                                if (i24 < 0) {
                                    i4 = i22;
                                } else if (i24 > 7) {
                                    i4 = i22;
                                } else {
                                    int i25 = i + i23;
                                    int i26 = iArr2[i25];
                                    if (i26 == 0 || (i26 >> 3) == i7) {
                                        i4 = i22;
                                        if (i25 == this.d && i26 == 0) {
                                            int i27 = sg1.N;
                                            sg1.N = i27 + 1;
                                            iArr[i27] = (i25 << 6) | i11 | 65536;
                                        }
                                    } else {
                                        i4 = i22;
                                        j(i3, i2, iArr, sg1, i11, i25);
                                    }
                                }
                                i22 = i4 + 1;
                            }
                            i10 = sg1.N;
                            break;
                        }
                        break;
                    case 2:
                        int[] iArr4 = AbstractC8130vf2.a[i11];
                        int length = iArr4.length;
                        for (int i28 = i9; i28 < length; i28++) {
                            int i29 = iArr4[i28];
                            int i30 = iArr2[i29];
                            if (i30 == 0) {
                                if (!z) {
                                    i5 = i10 + 1;
                                    iArr[i10] = (i29 << 6) | i11;
                                    i10 = i5;
                                }
                            } else if ((i30 >> 3) == i8) {
                                i5 = i10 + 1;
                                iArr[i10] = (i29 << 6) | i11;
                                i10 = i5;
                            }
                        }
                        break;
                    case 3:
                        i10 = l(i11, 4, 8, i8, iArr, i10, z);
                        break;
                    case 4:
                        i10 = l(i11, 0, 4, i8, iArr, i10, z);
                        break;
                    case 5:
                        i10 = l(i11, 0, 8, i8, iArr, i10, z);
                        break;
                    case 6:
                        int[] iArr5 = AbstractC8130vf2.b[i11];
                        int length2 = iArr5.length;
                        for (int i31 = i9; i31 < length2; i31++) {
                            int i32 = iArr5[i31];
                            int i33 = iArr2[i32];
                            if (i33 == 0) {
                                if (!z) {
                                    iArr[i10] = (i32 << 6) | i11;
                                    i10++;
                                }
                            } else if ((i33 >> 3) == i8) {
                                iArr[i10] = (i32 << 6) | i11;
                                i10++;
                            }
                        }
                        if (z) {
                            break;
                        } else if (i7 == 0) {
                            if ((this.c & 1) != 0 && iArr2[5] == 0 && iArr2[6] == 0 && iArr2[7] == 4 && iArr2[4] == 6 && !a(4, i8) && !a(5, i8) && !a(6, i8)) {
                                iArr[i10] = 98692;
                                i10++;
                            }
                            if ((this.c & 2) != 0 && iArr2[3] == 0 && iArr2[2] == 0 && iArr2[1] == 0 && iArr2[i9] == 4 && iArr2[4] == 6 && !a(4, i8) && !a(3, i8) && !a(2, i8)) {
                                i6 = i10 + 1;
                                iArr[i10] = 98436;
                                i10 = i6;
                                break;
                            }
                        } else {
                            if ((4 & this.c) != 0 && iArr2[61] == 0 && iArr2[62] == 0 && iArr2[63] == 12 && iArr2[60] == 14 && !a(60, i8) && !a(61, i8) && !a(62, i8)) {
                                iArr[i10] = 102332;
                                i10++;
                            }
                            if ((this.c & 8) != 0 && iArr2[59] == 0 && iArr2[58] == 0 && iArr2[57] == 0 && iArr2[56] == 12 && iArr2[60] == 14 && !a(60, i8) && !a(59, i8) && !a(58, i8)) {
                                i6 = i10 + 1;
                                iArr[i10] = 102076;
                                i10 = i6;
                            }
                        }
                        break;
                }
            }
            i11++;
            i9 = 0;
        }
        return i10;
    }

    public final int l(int i, int i2, int i3, int i4, int[] iArr, int i5, boolean z) {
        while (i2 < i3) {
            int[] iArr2 = AbstractC8130vf2.e[i2][i];
            int length = iArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                int i7 = iArr2[i6];
                int i8 = this.a[i7];
                if (i8 == 0) {
                    if (!z) {
                        iArr[i5] = (i7 << 6) | i;
                        i5++;
                    }
                    i6++;
                } else if ((i8 >> 3) == i4) {
                    iArr[i5] = (i7 << 6) | i;
                    i5++;
                }
            }
            i2++;
        }
        return i5;
    }

    public final void m() {
        int i = this.i - 1;
        this.i = i;
        this.q--;
        int i2 = this.j[i];
        int i3 = i2 & 63;
        int i4 = (i2 >> 6) & 63;
        int i5 = (i2 >> 15) & 3;
        int i6 = (i2 >> 12) & 7;
        int i7 = this.b ^ 1;
        this.b = i7;
        int[] iArr = this.a;
        int i8 = iArr[i4];
        if (i6 != 0) {
            i8 = 1 | (i7 << 3);
        }
        iArr[i3] = i8;
        iArr[i4] = 0;
        int i9 = this.k[this.i];
        if (i5 == 2) {
            iArr[i7 == 0 ? i4 - 8 : i4 + 8] = i9;
        } else {
            iArr[i4] = i9;
        }
        if (i5 == 3) {
            C1727Qp1 c1727Qp1 = i4 != 2 ? i4 != 6 ? i4 != 62 ? new C1727Qp1(56, 59) : new C1727Qp1(63, 61) : new C1727Qp1(7, 5) : new C1727Qp1(0, 3);
            int intValue = ((Number) c1727Qp1.N).intValue();
            int intValue2 = ((Number) c1727Qp1.O).intValue();
            iArr[intValue] = iArr[intValue2];
            iArr[intValue2] = 0;
        }
        if ((i8 & 7) == 6) {
            this.h[i7] = i3;
        }
        int[] iArr2 = this.l;
        int i10 = this.i;
        this.c = iArr2[i10];
        this.d = this.m[i10];
        this.e = this.n[i10];
        this.g = this.o[i10];
        if (i7 == 1) {
            this.f--;
        }
    }
}
