package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* renamed from: dB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3504dB {
    public static final List a;

    static {
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        for (long j = -7; j < 8; j++) {
            for (long j2 = -7; j2 < 8; j2++) {
                c5040jJ0.add(new C1727Qp1(Long.valueOf(j), Long.valueOf(j2)));
            }
        }
        a = SK.k0(AbstractC4716i03.e(c5040jJ0), new C7107ra(new C7107ra(new C6108na(17), 4), 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:605:0x01fd, code lost:
    
        if (r9 > 0) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:361:0x084e A[LOOP:25: B:359:0x0848->B:361:0x084e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x095e  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0a34  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0a66  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0ab8  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0ae5  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0ac2  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0a8d  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0a6b  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0a5a  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:598:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC3253cB a(C6758qB c6758qB, int i, KY1 ky1, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean[] zArr;
        C0622Fz c0622Fz;
        List list;
        boolean[] zArr2;
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        boolean z4;
        Iterator it;
        boolean z5;
        int i4;
        Iterator it2;
        Iterable v;
        C8954yy0 it3;
        boolean z6;
        Iterable v2;
        C8954yy0 it4;
        boolean z7;
        Iterator it5;
        Iterator it6;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List list2;
        C1727Qp1 c1727Qp1;
        ArrayList arrayList5;
        ArrayList arrayList6;
        List list3;
        Iterator it7;
        boolean z8;
        int i5;
        ArrayList arrayList7;
        int i6;
        Object obj;
        Object obj2;
        int i7;
        boolean[] zArr3;
        C0622Fz c0622Fz2;
        ArrayList arrayList8;
        int i8;
        int i9;
        boolean[] zArr4;
        boolean[] zArr5;
        int i10;
        boolean z9;
        int i11;
        long numberOfLeadingZeros;
        boolean z10;
        boolean[] zArr6;
        ArrayList arrayList9;
        int i12;
        boolean[] zArr7;
        long[] jArr;
        C0622Fz c0622Fz3;
        boolean[] zArr8;
        boolean[] zArr9;
        ArrayList arrayList10;
        int i13;
        boolean[] zArr10;
        C0622Fz c0622Fz4;
        boolean[] zArr11;
        long[] jArr2;
        long numberOfLeadingZeros2;
        long j;
        long j2;
        int i14;
        ArrayList arrayList11;
        boolean[] zArr12;
        long j3;
        long j4;
        boolean b = c6758qB.b();
        int i15 = ky1.a;
        int i16 = b ? 1 : i != c6758qB.f ? 2 : !ky1.a() ? 3 : c(c6758qB, i, i15) ? 4 : 0;
        if (i16 != 0) {
            return new C3003bB(i16);
        }
        int[] iArr = c6758qB.a;
        int[] copyOf = Arrays.copyOf(iArr, iArr.length);
        int[] iArr2 = c6758qB.b;
        int[] copyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        boolean[] zArr13 = c6758qB.c;
        boolean[] copyOf3 = Arrays.copyOf(zArr13, zArr13.length);
        long j5 = ((i15 * 1794867) / 1000) + 618086;
        C1727Qp1 c1727Qp12 = i == 1 ? new C1727Qp1(Long.valueOf(3031040 - j5), 2550170L) : new C1727Qp1(Long.valueOf(j5), 480870L);
        long longValue = ((Number) c1727Qp12.N).longValue();
        long longValue2 = ((Number) c1727Qp12.O).longValue();
        long j6 = (ky1.c * 18432) / 1000;
        int i17 = ky1.b;
        long c = (RY2.c(i17) * j6) / 16384;
        long c2 = (RY2.c(i17 + 9000) * j6) / 16384;
        C1727Qp1 c1727Qp13 = i == 1 ? new C1727Qp1(Long.valueOf(-c), Long.valueOf(-c2)) : new C1727Qp1(Long.valueOf(c), Long.valueOf(c2));
        long longValue3 = ((Number) c1727Qp13.N).longValue();
        long longValue4 = ((Number) c1727Qp13.O).longValue();
        int i18 = 19;
        long[] jArr3 = new long[19];
        int i19 = 0;
        while (i19 < i18) {
            jArr3[i19] = copyOf[i19];
            i19++;
            zArr13 = zArr13;
            i18 = 19;
        }
        boolean[] zArr14 = zArr13;
        long[] jArr4 = new long[i18];
        int i20 = 0;
        while (i20 < i18) {
            jArr4[i20] = copyOf2[i20];
            i20++;
            i18 = 19;
        }
        int i21 = 20;
        long[] jArr5 = new long[20];
        long[] jArr6 = new long[20];
        long[] jArr7 = new long[20];
        long[] jArr8 = new long[20];
        long[] jArr9 = new long[20];
        C0622Fz c0622Fz5 = z ? new C0622Fz(0, false) : null;
        int i22 = 0;
        while (i22 < i21) {
            jArr9[i22] = i22 == 19 ? 84582L : 65126L;
            i22++;
            i21 = 20;
        }
        int i23 = i21;
        long[] jArr10 = new long[i23];
        int i24 = 0;
        while (true) {
            long j7 = 5;
            if (i24 >= i23) {
                break;
            }
            if (i24 == 19) {
                j7 = 14;
            }
            jArr10[i24] = j7;
            i24++;
            i23 = 20;
        }
        boolean[] zArr15 = new boolean[i23];
        for (int i25 = 0; i25 < 19; i25++) {
            jArr5[i25] = jArr3[i25];
            jArr6[i25] = jArr4[i25];
            zArr15[i25] = copyOf3[i25];
        }
        jArr5[19] = longValue;
        jArr6[19] = longValue2;
        jArr7[19] = longValue3;
        jArr8[19] = longValue4;
        zArr15[19] = true;
        boolean[] zArr16 = new boolean[20];
        boolean[] zArr17 = new boolean[20];
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        if (z) {
            TY2.e(jArr5, jArr6, zArr15, arrayList14, arrayList15);
        }
        int i26 = 0;
        while (true) {
            if (i26 >= 9000) {
                arrayList = arrayList14;
                arrayList2 = arrayList15;
                zArr = zArr15;
                c0622Fz = c0622Fz5;
                break;
            }
            int i27 = i26 + 1;
            for (int i28 = 0; i28 < 20; i28++) {
                if (zArr15[i28]) {
                    jArr5[i28] = jArr5[i28] + jArr7[i28];
                    jArr6[i28] = jArr6[i28] + jArr8[i28];
                }
            }
            TY2.i(jArr5, jArr6, jArr7, jArr8, zArr15, i27, arrayList12, arrayList13);
            if (c0622Fz5 != null) {
                c0622Fz2 = c0622Fz5;
                ArrayList arrayList16 = c0622Fz2.a;
                if (arrayList16.size() < 600) {
                    int i29 = 0;
                    while (i29 < 20) {
                        if (zArr15[i29]) {
                            long j8 = jArr9[i29];
                            long j9 = jArr5[i29];
                            if (j9 < j8) {
                                long j10 = jArr7[i29];
                                if (j10 < 0) {
                                    j3 = -j10;
                                    j4 = jArr6[i29];
                                    arrayList11 = arrayList14;
                                    if (j4 >= j8) {
                                        zArr12 = zArr16;
                                        long j11 = jArr8[i29];
                                        if (j11 < 0) {
                                            j3 = Math.max(j3, -j11);
                                            if (j3 >= 200) {
                                                C0518Ez c0518Ez = new C0518Ez(j3, i27, 3);
                                                if (arrayList16.size() < 600) {
                                                    arrayList16.add(c0518Ez);
                                                }
                                            }
                                        }
                                    } else {
                                        zArr12 = zArr16;
                                    }
                                    if (j4 > 3031040 - j8) {
                                        long j12 = jArr8[i29];
                                        if (j12 > 0) {
                                            j3 = Math.max(j3, j12);
                                        }
                                    }
                                    if (j3 >= 200) {
                                    }
                                }
                            }
                            if (j9 > 3031040 - j8) {
                                j3 = jArr7[i29];
                            }
                            j3 = 0;
                            j4 = jArr6[i29];
                            arrayList11 = arrayList14;
                            if (j4 >= j8) {
                            }
                            if (j4 > 3031040 - j8) {
                            }
                            if (j3 >= 200) {
                            }
                        } else {
                            arrayList11 = arrayList14;
                            zArr12 = zArr16;
                        }
                        i29++;
                        zArr16 = zArr12;
                        arrayList14 = arrayList11;
                    }
                }
                arrayList8 = arrayList14;
                zArr3 = zArr16;
            } else {
                zArr3 = zArr16;
                c0622Fz2 = c0622Fz5;
                arrayList8 = arrayList14;
            }
            for (int i30 = 0; i30 < 20; i30++) {
                if (zArr15[i30]) {
                    long j13 = jArr9[i30];
                    long j14 = jArr5[i30];
                    if (j14 < j13) {
                        jArr5[i30] = j13;
                        long j15 = jArr7[i30];
                        if (j15 < 0) {
                            jArr7[i30] = ((-j15) * 700) / 1024;
                            jArr8[i30] = (jArr8[i30] * 1000) / 1024;
                        }
                    } else {
                        long j16 = 3031040 - j13;
                        if (j14 > j16) {
                            jArr5[i30] = j16;
                            long j17 = jArr7[i30];
                            if (j17 > 0) {
                                jArr7[i30] = ((-j17) * 700) / 1024;
                                jArr8[i30] = (jArr8[i30] * 1000) / 1024;
                            }
                        }
                    }
                    long j18 = jArr6[i30];
                    if (j18 < j13) {
                        jArr6[i30] = j13;
                        long j19 = jArr8[i30];
                        if (j19 < 0) {
                            jArr8[i30] = ((-j19) * 700) / 1024;
                            jArr7[i30] = (jArr7[i30] * 1000) / 1024;
                        }
                    } else {
                        long j20 = 3031040 - j13;
                        if (j18 > j20) {
                            jArr6[i30] = j20;
                            long j21 = jArr8[i30];
                            if (j21 > 0) {
                                jArr8[i30] = ((-j21) * 700) / 1024;
                                jArr7[i30] = (jArr7[i30] * 1000) / 1024;
                            }
                        }
                    }
                }
            }
            boolean z11 = true;
            Arrays.fill(zArr17, false);
            int i31 = 0;
            while (true) {
                if (i31 >= 20) {
                    break;
                }
                if (zArr15[i31]) {
                    int i32 = i31 + 1;
                    for (int i33 = 20; i32 < i33; i33 = 20) {
                        if (zArr15[i32]) {
                            boolean z12 = jArr7[i31] != 0 || jArr8[i31] != 0 || zArr3[i31] || zArr17[i31];
                            boolean z13 = jArr7[i32] != 0 || jArr8[i32] != 0 || zArr3[i32] || zArr17[i32];
                            if (z12 || z13) {
                                long j22 = jArr9[i31] + jArr9[i32];
                                long j23 = jArr5[i32] - jArr5[i31];
                                if (j23 < j22) {
                                    boolean[] zArr18 = zArr3;
                                    if ((-j23) < j22) {
                                        long j24 = jArr6[i32] - jArr6[i31];
                                        if (j24 < j22) {
                                            arrayList10 = arrayList15;
                                            int i34 = i27;
                                            if ((-j24) < j22) {
                                                long j25 = (j24 * j24) + (j23 * j23);
                                                if (j25 < j22 * j22) {
                                                    if (j25 <= 0) {
                                                        numberOfLeadingZeros2 = 0;
                                                    } else {
                                                        numberOfLeadingZeros2 = 1 << ((65 - Long.numberOfLeadingZeros(j25)) / 2);
                                                        while (true) {
                                                            long j26 = ((j25 / numberOfLeadingZeros2) + numberOfLeadingZeros2) >> 1;
                                                            if (j26 >= numberOfLeadingZeros2) {
                                                                break;
                                                            }
                                                            numberOfLeadingZeros2 = j26;
                                                        }
                                                    }
                                                    if (numberOfLeadingZeros2 == 0) {
                                                        j2 = 0;
                                                        j = 16384;
                                                    } else {
                                                        j = (j23 * 16384) / numberOfLeadingZeros2;
                                                        j2 = (j24 * 16384) / numberOfLeadingZeros2;
                                                    }
                                                    long j27 = (j22 - numberOfLeadingZeros2) + 2;
                                                    long j28 = jArr10[i32];
                                                    long j29 = j27 * j28;
                                                    long j30 = jArr10[i31] + j28;
                                                    long j31 = j2;
                                                    long j32 = j29 / j30;
                                                    jArr2 = jArr8;
                                                    long j33 = j27 - j32;
                                                    jArr5[i31] = jArr5[i31] - TY2.g(j32, j);
                                                    c0622Fz4 = c0622Fz2;
                                                    zArr11 = zArr15;
                                                    jArr6[i31] = jArr6[i31] - TY2.g(j32, j31);
                                                    jArr5[i32] = TY2.g(j33, j) + jArr5[i32];
                                                    jArr6[i32] = TY2.g(j33, j31) + jArr6[i32];
                                                    zArr17[i31] = true;
                                                    zArr17[i32] = true;
                                                    if (c0622Fz4 != null) {
                                                        ArrayList arrayList17 = c0622Fz4.a;
                                                        if (arrayList17.size() >= 600) {
                                                            zArr10 = zArr18;
                                                            zArr9 = zArr17;
                                                            c0622Fz4 = c0622Fz4;
                                                            i13 = i34;
                                                        } else {
                                                            long j34 = (((jArr2[i31] - jArr2[i32]) * j31) + ((jArr7[i31] - jArr7[i32]) * j)) / 16384;
                                                            if (j34 < 200) {
                                                                zArr10 = zArr18;
                                                                zArr9 = zArr17;
                                                                c0622Fz4 = c0622Fz4;
                                                                i13 = i34;
                                                            } else {
                                                                c0622Fz4 = c0622Fz4;
                                                                if (i31 == 19 || i32 == 19) {
                                                                    zArr10 = zArr18;
                                                                    i14 = 2;
                                                                } else {
                                                                    zArr10 = zArr18;
                                                                    i14 = 1;
                                                                }
                                                                Math.min(i31, i32);
                                                                Math.max(i31, i32);
                                                                zArr9 = zArr17;
                                                                i13 = i34;
                                                                C0518Ez c0518Ez2 = new C0518Ez(j34, i13, i14);
                                                                if (arrayList17.size() < 600) {
                                                                    arrayList17.add(c0518Ez2);
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        zArr10 = zArr18;
                                                        zArr9 = zArr17;
                                                        i13 = i34;
                                                    }
                                                    long j35 = jArr7[i31];
                                                    long j36 = jArr7[i32];
                                                    long j37 = jArr2[i31];
                                                    long j38 = jArr2[i32];
                                                    long j39 = (((j37 - j38) * j31) + ((j35 - j36) * j)) / 16384;
                                                    if (j39 > 0) {
                                                        long j40 = (((j38 * j38) + (j36 * j36)) * jArr10[i32]) + (((j37 * j37) + (j35 * j35)) * jArr10[i31]);
                                                        long[] jArr11 = {900, 0};
                                                        int i35 = 0;
                                                        for (int i36 = 2; i35 < i36; i36 = 2) {
                                                            long j41 = (jArr11[i35] + 1024) * j39;
                                                            long j42 = jArr10[i32];
                                                            long j43 = jArr10[i31];
                                                            long j44 = (j43 + j42) * 1024;
                                                            long j45 = (j41 * j42) / j44;
                                                            long j46 = (j41 * j43) / j44;
                                                            long j47 = j35 - ((j45 * j) / 16384);
                                                            long j48 = j37 - ((j45 * j31) / 16384);
                                                            long j49 = ((j46 * j) / 16384) + j36;
                                                            long j50 = ((j46 * j31) / 16384) + j38;
                                                            if ((((j50 * j50) + (j49 * j49)) * j42) + (((j48 * j48) + (j47 * j47)) * j43) <= j40) {
                                                                jArr7[i31] = j47;
                                                                jArr2[i31] = j48;
                                                                jArr7[i32] = j49;
                                                                jArr2[i32] = j50;
                                                                break;
                                                            }
                                                            i35++;
                                                        }
                                                    }
                                                    i32++;
                                                    i27 = i13;
                                                    jArr8 = jArr2;
                                                    zArr15 = zArr11;
                                                    arrayList15 = arrayList10;
                                                    c0622Fz2 = c0622Fz4;
                                                    zArr3 = zArr10;
                                                    zArr17 = zArr9;
                                                }
                                            }
                                            zArr10 = zArr18;
                                            zArr9 = zArr17;
                                            jArr2 = jArr8;
                                            c0622Fz4 = c0622Fz2;
                                            zArr11 = zArr15;
                                            i13 = i34;
                                            i32++;
                                            i27 = i13;
                                            jArr8 = jArr2;
                                            zArr15 = zArr11;
                                            arrayList15 = arrayList10;
                                            c0622Fz2 = c0622Fz4;
                                            zArr3 = zArr10;
                                            zArr17 = zArr9;
                                        }
                                    }
                                    zArr10 = zArr18;
                                    zArr9 = zArr17;
                                    arrayList10 = arrayList15;
                                    i13 = i27;
                                    jArr2 = jArr8;
                                    c0622Fz4 = c0622Fz2;
                                    zArr11 = zArr15;
                                    i32++;
                                    i27 = i13;
                                    jArr8 = jArr2;
                                    zArr15 = zArr11;
                                    arrayList15 = arrayList10;
                                    c0622Fz2 = c0622Fz4;
                                    zArr3 = zArr10;
                                    zArr17 = zArr9;
                                }
                            }
                        }
                        zArr9 = zArr17;
                        arrayList10 = arrayList15;
                        i13 = i27;
                        zArr10 = zArr3;
                        jArr2 = jArr8;
                        c0622Fz4 = c0622Fz2;
                        zArr11 = zArr15;
                        i32++;
                        i27 = i13;
                        jArr8 = jArr2;
                        zArr15 = zArr11;
                        arrayList15 = arrayList10;
                        c0622Fz2 = c0622Fz4;
                        zArr3 = zArr10;
                        zArr17 = zArr9;
                    }
                    zArr6 = zArr17;
                    arrayList9 = arrayList15;
                    i12 = i27;
                    zArr7 = zArr3;
                    jArr = jArr8;
                    c0622Fz3 = c0622Fz2;
                    zArr8 = zArr15;
                    z10 = true;
                } else {
                    z10 = z11;
                    zArr6 = zArr17;
                    arrayList9 = arrayList15;
                    i12 = i27;
                    zArr7 = zArr3;
                    jArr = jArr8;
                    c0622Fz3 = c0622Fz2;
                    zArr8 = zArr15;
                }
                i31++;
                i27 = i12;
                jArr8 = jArr;
                z11 = z10;
                zArr15 = zArr8;
                arrayList15 = arrayList9;
                c0622Fz2 = c0622Fz3;
                zArr3 = zArr7;
                zArr17 = zArr6;
            }
            boolean[] zArr19 = zArr17;
            ArrayList arrayList18 = arrayList15;
            int i37 = i27;
            boolean[] zArr20 = zArr3;
            long[] jArr12 = jArr8;
            c0622Fz = c0622Fz2;
            boolean[] zArr21 = zArr15;
            int i38 = 0;
            for (int i39 = 20; i38 < i39; i39 = 20) {
                if (zArr21[i38]) {
                    long j51 = jArr7[i38];
                    if (j51 == 0 && jArr12[i38] == 0) {
                        i11 = 1;
                        i38 += i11;
                    } else {
                        long j52 = jArr12[i38];
                        long j53 = (j52 * j52) + (j51 * j51);
                        if (j53 <= 0) {
                            numberOfLeadingZeros = 0;
                        } else {
                            numberOfLeadingZeros = 1 << ((65 - Long.numberOfLeadingZeros(j53)) / 2);
                            while (true) {
                                long j54 = ((j53 / numberOfLeadingZeros) + numberOfLeadingZeros) >> 1;
                                if (j54 >= numberOfLeadingZeros) {
                                    break;
                                }
                                numberOfLeadingZeros = j54;
                            }
                        }
                        if (numberOfLeadingZeros <= 5) {
                            jArr7[i38] = 0;
                            jArr12[i38] = 0;
                        } else {
                            long j55 = jArr7[i38];
                            jArr7[i38] = j55 - ((j55 * 5) / numberOfLeadingZeros);
                            long j56 = jArr12[i38];
                            jArr12[i38] = j56 - ((j56 * 5) / numberOfLeadingZeros);
                        }
                    }
                }
                i11 = 1;
                i38 += i11;
            }
            TY2.i(jArr5, jArr6, jArr7, jArr12, zArr21, i37, arrayList12, arrayList13);
            if (z && i37 % 16 == 0) {
                arrayList = arrayList8;
                zArr = zArr21;
                arrayList2 = arrayList18;
                TY2.e(jArr5, jArr6, zArr, arrayList, arrayList2);
            } else {
                arrayList = arrayList8;
                zArr = zArr21;
                arrayList2 = arrayList18;
            }
            while (true) {
                i9 = 20;
                if (i8 >= 20) {
                    zArr4 = zArr20;
                    zArr5 = zArr19;
                    i10 = 0;
                    z9 = false;
                    break;
                }
                i8 = (!zArr[i8] || (jArr7[i8] == 0 && jArr12[i8] == 0 && !zArr19[i8])) ? i8 + 1 : 0;
            }
            zArr4 = zArr20;
            zArr5 = zArr19;
            i10 = 0;
            i9 = 20;
            z9 = true;
            System.arraycopy(zArr5, i10, zArr4, i10, i9);
            if (!z9) {
                i26 = i37;
                break;
            }
            zArr15 = zArr;
            i26 = i37;
            jArr8 = jArr12;
            arrayList14 = arrayList;
            arrayList15 = arrayList2;
            zArr16 = zArr4;
            zArr17 = zArr5;
            c0622Fz5 = c0622Fz;
        }
        if (z && (arrayList.isEmpty() || i26 % 16 != 0)) {
            TY2.e(jArr5, jArr6, zArr, arrayList, arrayList2);
        }
        long[] jArr13 = new long[19];
        for (int i40 = 0; i40 < 19; i40++) {
            jArr13[i40] = jArr5[i40];
        }
        long[] jArr14 = new long[19];
        for (int i41 = 0; i41 < 19; i41++) {
            jArr14[i41] = jArr6[i41];
        }
        boolean[] zArr22 = new boolean[19];
        int i42 = 0;
        for (int i43 = 19; i42 < i43; i43 = 19) {
            zArr22[i42] = zArr[i42];
            i42++;
        }
        if (c0622Fz == null || (list = c0622Fz.a) == null) {
            list = H30.N;
        }
        XO xo = new XO(jArr13, jArr14, zArr22, arrayList12, arrayList13, arrayList, arrayList2, list);
        int i44 = 1 - i;
        int i45 = 19;
        int[] iArr3 = new int[19];
        int i46 = 0;
        while (true) {
            zArr2 = (boolean[]) xo.d;
            if (i46 >= i45) {
                break;
            }
            iArr3[i46] = zArr2[i46] ? (int) ((long[]) xo.b)[i46] : 0;
            i46++;
            i45 = 19;
        }
        int[] iArr4 = new int[i45];
        int i47 = 0;
        while (i47 < i45) {
            iArr4[i47] = zArr2[i47] ? (int) ((long[]) xo.c)[i47] : 0;
            i47++;
            i45 = 19;
        }
        boolean[] copyOf4 = Arrays.copyOf(zArr2, zArr2.length);
        ArrayList arrayList19 = new ArrayList();
        List list4 = (List) xo.e;
        for (Object obj3 : list4) {
            if (((Number) obj3).intValue() < 19) {
                arrayList19.add(obj3);
            }
        }
        ArrayList arrayList20 = new ArrayList();
        Iterator it8 = arrayList19.iterator();
        while (it8.hasNext()) {
            Object next = it8.next();
            int intValue = ((Number) next).intValue();
            if ((intValue < 9 ? 0 : intValue < 18 ? 1 : 2) == i) {
                arrayList20.add(next);
            }
        }
        ArrayList arrayList21 = new ArrayList();
        Iterator it9 = arrayList19.iterator();
        while (it9.hasNext()) {
            Object next2 = it9.next();
            int intValue2 = ((Number) next2).intValue();
            if ((intValue2 < 9 ? 0 : intValue2 < 18 ? 1 : 2) == i44) {
                arrayList21.add(next2);
            }
        }
        boolean contains = arrayList19.contains(18);
        boolean contains2 = list4.contains(19);
        boolean z14 = c6758qB.d(i) > 0;
        boolean e = c6758qB.e(i);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i48 = c6758qB.d;
        boolean z15 = c6758qB.e;
        if (contains2) {
            for (Iterator it10 = SK.j0(arrayList20).iterator(); it10.hasNext(); it10 = it10) {
                linkedHashSet.add(Integer.valueOf(((Number) it10.next()).intValue()));
            }
            z2 = z15;
            int i49 = i == 0 ? 0 : 9;
            C8954yy0 it11 = BU2.v(i49, i49 + 9).iterator();
            while (true) {
                if (!it11.P) {
                    obj2 = null;
                    break;
                }
                obj2 = it11.next();
                if (!zArr14[((Number) obj2).intValue()]) {
                    break;
                }
            }
            Integer num = (Integer) obj2;
            if (num != null) {
                linkedHashSet.add(Integer.valueOf(num.intValue()));
            }
            if (contains || e) {
                linkedHashSet.add(18);
                i7 = 6;
                i48 = -1;
                z2 = false;
            } else {
                i7 = 1;
            }
            i3 = i7;
        } else {
            z2 = z15;
            if (!e) {
                i2 = 1;
            } else if (!arrayList20.isEmpty()) {
                i2 = 3;
                z2 = true;
            } else {
                linkedHashSet.add(18);
                i2 = 5;
                i48 = -1;
                z2 = false;
            }
            if (!contains) {
                z3 = true;
                i3 = i2;
            } else if (z14) {
                z3 = true;
                i48 = i;
                if (!arrayList20.isEmpty()) {
                    z2 = true;
                    i3 = 3;
                } else {
                    z2 = false;
                    i3 = 2;
                }
            } else {
                z3 = true;
                linkedHashSet.add(18);
                i48 = -1;
                z2 = false;
                i3 = 4;
            }
            if ((arrayList20.isEmpty() ^ z3) || (contains && z14)) {
                z4 = true;
                it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    copyOf4[((Integer) it.next()).intValue()] = false;
                }
                boolean z16 = copyOf4[18] && z2 && !linkedHashSet.contains(18);
                int[] iArr5 = {i, i44};
                z5 = z4;
                int i50 = i48;
                i4 = 0;
                boolean z17 = false;
                while (i4 < 2) {
                    int i51 = iArr5[i4];
                    XO xo2 = xo;
                    int[] iArr6 = iArr5;
                    int i52 = i51 == 0 ? 0 : 9;
                    Iterable v3 = BU2.v(i52, i52 + 9);
                    int i53 = i52;
                    if ((v3 instanceof Collection) && ((Collection) v3).isEmpty()) {
                        z8 = contains2;
                        i5 = 0;
                    } else {
                        C8954yy0 it12 = v3.iterator();
                        z8 = contains2;
                        int i54 = 0;
                        while (it12.P) {
                            int a2 = it12.a();
                            if (copyOf4[a2] || linkedHashSet.contains(Integer.valueOf(a2))) {
                                i54++;
                                if (i54 < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                        i5 = i54;
                    }
                    if (i5 != 0 || z16) {
                        arrayList7 = arrayList19;
                        i6 = 1;
                    } else {
                        ListIterator listIterator = arrayList19.listIterator(arrayList19.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                arrayList7 = arrayList19;
                                obj = null;
                                break;
                            }
                            obj = listIterator.previous();
                            int intValue3 = ((Number) obj).intValue();
                            arrayList7 = arrayList19;
                            if ((intValue3 < 9 ? 0 : intValue3 < 18 ? 1 : 2) == i51) {
                                break;
                            }
                            arrayList19 = arrayList7;
                        }
                        Integer num2 = (Integer) obj;
                        linkedHashSet.add(Integer.valueOf(num2 != null ? num2.intValue() : i53));
                        if (i51 == i) {
                            z5 = false;
                        }
                        i6 = 1;
                        z17 = true;
                    }
                    i4 += i6;
                    iArr5 = iArr6;
                    xo = xo2;
                    contains2 = z8;
                    arrayList19 = arrayList7;
                }
                boolean z18 = contains2;
                XO xo3 = xo;
                List k0 = SK.k0(linkedHashSet, new C7107ra(new C6108na(16), 3));
                it2 = k0.iterator();
                while (it2.hasNext()) {
                    int intValue4 = ((Number) it2.next()).intValue();
                    Iterator it13 = a.iterator();
                    while (true) {
                        if (!it13.hasNext()) {
                            it6 = it2;
                            arrayList3 = arrayList20;
                            arrayList4 = arrayList21;
                            list2 = k0;
                            c1727Qp1 = new C1727Qp1(1515520L, 1515520L);
                            break;
                        }
                        C1727Qp1 c1727Qp14 = (C1727Qp1) it13.next();
                        long longValue5 = (((Number) c1727Qp14.N).longValue() * 130508) + 1515520;
                        long longValue6 = (((Number) c1727Qp14.O).longValue() * 130508) + 1515520;
                        it6 = it2;
                        int i55 = 0;
                        while (i55 < 19) {
                            if (copyOf4[i55]) {
                                list3 = k0;
                                it7 = it13;
                                long j57 = iArr3[i55] - longValue5;
                                arrayList5 = arrayList20;
                                arrayList6 = arrayList21;
                                long j58 = iArr4[i55] - longValue6;
                                if ((j58 * j58) + (j57 * j57) < 16969751824L) {
                                    break;
                                }
                            } else {
                                arrayList5 = arrayList20;
                                arrayList6 = arrayList21;
                                list3 = k0;
                                it7 = it13;
                            }
                            i55++;
                            k0 = list3;
                            it13 = it7;
                            arrayList20 = arrayList5;
                            arrayList21 = arrayList6;
                        }
                        arrayList3 = arrayList20;
                        arrayList4 = arrayList21;
                        list2 = k0;
                        c1727Qp1 = new C1727Qp1(Long.valueOf(longValue5), Long.valueOf(longValue6));
                        break;
                        it2 = it6;
                        k0 = list3;
                        it13 = it7;
                        arrayList20 = arrayList5;
                        arrayList21 = arrayList6;
                    }
                    long longValue7 = ((Number) c1727Qp1.N).longValue();
                    long longValue8 = ((Number) c1727Qp1.O).longValue();
                    iArr3[intValue4] = (int) longValue7;
                    iArr4[intValue4] = (int) longValue8;
                    copyOf4[intValue4] = true;
                    it2 = it6;
                    k0 = list2;
                    arrayList20 = arrayList3;
                    arrayList21 = arrayList4;
                }
                ArrayList arrayList22 = arrayList20;
                ArrayList arrayList23 = arrayList21;
                List list5 = k0;
                int i56 = i != 0 ? 0 : 9;
                v = BU2.v(i56, i56 + 9);
                if ((v instanceof Collection) || !((Collection) v).isEmpty()) {
                    it3 = v.iterator();
                    while (it3.P) {
                        if (copyOf4[it3.a()]) {
                            z6 = false;
                            break;
                        }
                    }
                }
                z6 = true;
                int i57 = i44 != 0 ? 0 : 9;
                v2 = BU2.v(i57, i57 + 9);
                if ((v2 instanceof Collection) || !((Collection) v2).isEmpty()) {
                    it4 = v2.iterator();
                    while (it4.P) {
                        if (copyOf4[it4.a()]) {
                            z7 = false;
                            break;
                        }
                    }
                }
                z7 = true;
                boolean z19 = copyOf4[18];
                boolean z20 = z19 && z2;
                int i58 = (z6 || !z20) ? (z7 || !z20) ? -1 : i44 : i;
                if (z5 && i58 < 0) {
                    i44 = i;
                }
                C6758qB c6758qB2 = new C6758qB(iArr3, iArr4, copyOf4, !z19 ? -1 : i50, !z19 ? false : z2, i44, i58, c6758qB.h + 1);
                ArrayList arrayList24 = new ArrayList();
                it5 = arrayList22.iterator();
                while (it5.hasNext()) {
                    Object next3 = it5.next();
                    if (!linkedHashSet.contains(Integer.valueOf(((Number) next3).intValue()))) {
                        arrayList24.add(next3);
                    }
                }
                return new C2752aB(c6758qB2, new MY1(i, ky1, arrayList24, arrayList23, contains, z18, list5, i3, z17, i44 != i && i58 < 0, i58), xo3);
            }
        }
        z4 = false;
        it = linkedHashSet.iterator();
        while (it.hasNext()) {
        }
        if (copyOf4[18]) {
        }
        int[] iArr52 = {i, i44};
        z5 = z4;
        int i502 = i48;
        i4 = 0;
        boolean z172 = false;
        while (i4 < 2) {
        }
        boolean z182 = contains2;
        XO xo32 = xo;
        List k02 = SK.k0(linkedHashSet, new C7107ra(new C6108na(16), 3));
        it2 = k02.iterator();
        while (it2.hasNext()) {
        }
        ArrayList arrayList222 = arrayList20;
        ArrayList arrayList232 = arrayList21;
        List list52 = k02;
        if (i != 0) {
        }
        v = BU2.v(i56, i56 + 9);
        if (v instanceof Collection) {
        }
        it3 = v.iterator();
        while (it3.P) {
        }
        z6 = true;
        if (i44 != 0) {
        }
        v2 = BU2.v(i57, i57 + 9);
        if (v2 instanceof Collection) {
        }
        it4 = v2.iterator();
        while (it4.P) {
        }
        z7 = true;
        boolean z192 = copyOf4[18];
        if (z192) {
        }
        if (z6) {
        }
        if (z5) {
            i44 = i;
        }
        C6758qB c6758qB22 = new C6758qB(iArr3, iArr4, copyOf4, !z192 ? -1 : i502, !z192 ? false : z2, i44, i58, c6758qB.h + 1);
        ArrayList arrayList242 = new ArrayList();
        it5 = arrayList222.iterator();
        while (it5.hasNext()) {
        }
        return new C2752aB(c6758qB22, new MY1(i, ky1, arrayList242, arrayList232, contains, z182, list52, i3, z172, i44 != i && i58 < 0, i58), xo32);
    }

    public static C6758qB b() {
        long j;
        int i;
        int i2;
        int[] iArr = new int[19];
        int[] iArr2 = new int[19];
        boolean[] zArr = new boolean[19];
        for (int i3 = 0; i3 < 19; i3++) {
            zArr[i3] = true;
        }
        int i4 = (int) 1515520;
        iArr[18] = i4;
        iArr2[18] = i4;
        int i5 = 9;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            j = 16384;
            if (i6 >= 6) {
                break;
            }
            int i8 = i6 * 6000;
            int i9 = i6 % 2;
            long c = ((RY2.c(i8 + 9000) * 130508) / 16384) + 1515520;
            long c2 = ((RY2.c(i8) * 130508) / 16384) + 1515520;
            if (i9 == 0) {
                i2 = i5;
                i5 = i7;
                i7++;
            } else {
                i2 = i5 + 1;
            }
            iArr[i5] = (int) c;
            iArr2[i5] = (int) c2;
            i6++;
            i5 = i2;
        }
        int i10 = 2;
        long numberOfLeadingZeros = 1 << ((65 - Long.numberOfLeadingZeros(51097014192L)) / 2);
        while (true) {
            long j2 = ((51097014192L / numberOfLeadingZeros) + numberOfLeadingZeros) >> 1;
            if (j2 >= numberOfLeadingZeros) {
                break;
            }
            numberOfLeadingZeros = j2;
        }
        long j3 = numberOfLeadingZeros + 256;
        int i11 = 0;
        while (i11 < 12) {
            int i12 = i11 * 3000;
            long j4 = i11 % 2 == 0 ? 261272L : j3;
            boolean z = i11 % 4 >= i10;
            long c3 = ((RY2.c(i12 + 9000) * j4) / j) + 1515520;
            long c4 = ((RY2.c(i12) * j4) / 16384) + 1515520;
            if (z) {
                i = i5 + 1;
            } else {
                i = i5;
                i5 = i7;
                i7++;
            }
            iArr[i5] = (int) c3;
            iArr2[i5] = (int) c4;
            i11++;
            i5 = i;
            j = 16384;
            i10 = 2;
        }
        return new C6758qB(iArr, iArr2, zArr, -1, false, 0, -1, 0);
    }

    public static boolean c(C6758qB c6758qB, int i, int i2) {
        long l = ((BU2.l(i2, 0, 1000) * 1794867) / 1000) + 618086;
        C1727Qp1 c1727Qp1 = i == 1 ? new C1727Qp1(Long.valueOf(3031040 - l), 2550170L) : new C1727Qp1(Long.valueOf(l), 480870L);
        long longValue = ((Number) c1727Qp1.N).longValue();
        long longValue2 = ((Number) c1727Qp1.O).longValue();
        for (int i3 = 0; i3 < 19; i3++) {
            if (c6758qB.c[i3]) {
                long j = c6758qB.a[i3] - longValue;
                long j2 = c6758qB.b[i3] - longValue2;
                if ((j2 * j2) + (j * j) < 22412485264L) {
                    return true;
                }
            }
        }
        return false;
    }
}
