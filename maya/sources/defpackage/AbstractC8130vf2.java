package defpackage;

import java.util.ArrayList;

/* renamed from: vf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8130vf2 {
    public static final int[][] a;
    public static final int[][] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[][][] e;
    public static final int[] f;

    static {
        int[][] iArr = new int[64];
        for (int i = 0; i < 64; i++) {
            iArr[i] = a(new int[]{1, 2, 2, 1, -1, -2, -2, -1}, new int[]{2, 1, -1, -2, -2, -1, 1, 2}, i);
        }
        a = iArr;
        int[][] iArr2 = new int[64];
        for (int i2 = 0; i2 < 64; i2++) {
            iArr2[i2] = a(new int[]{1, 1, 1, 0, -1, -1, -1, 0}, new int[]{1, 0, -1, -1, -1, 0, 1, 1}, i2);
        }
        b = iArr2;
        c = new int[]{0, 0, 1, -1, 1, -1, 1, -1};
        d = new int[]{1, -1, 0, 0, 1, 1, -1, -1};
        int[][][] iArr3 = new int[8][];
        for (int i3 = 0; i3 < 8; i3++) {
            int[][] iArr4 = new int[64];
            for (int i4 = 0; i4 < 64; i4++) {
                ArrayList arrayList = new ArrayList();
                int i5 = (i4 & 7) + c[i3];
                int i6 = i4 >> 3;
                int i7 = d[i3];
                while (true) {
                    i6 += i7;
                    if (i5 >= 0 && i5 < 8 && i6 >= 0 && i6 < 8) {
                        arrayList.add(Integer.valueOf((i6 * 8) + i5));
                        i5 += c[i3];
                        i7 = d[i3];
                    }
                }
                iArr4[i4] = SK.p0(arrayList);
            }
            iArr3[i3] = iArr4;
        }
        e = iArr3;
        int[] iArr5 = new int[64];
        for (int i8 = 0; i8 < 64; i8++) {
            iArr5[i8] = 15;
        }
        iArr5[0] = 13;
        iArr5[7] = 14;
        iArr5[4] = 12;
        iArr5[56] = 7;
        iArr5[63] = 11;
        iArr5[60] = 3;
        f = iArr5;
    }

    public static int[] a(int[] iArr, int[] iArr2, int i) {
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = (i & 7) + iArr[i2];
            int i4 = (i >> 3) + iArr2[i2];
            if (i3 >= 0 && i3 < 8 && i4 >= 0 && i4 < 8) {
                arrayList.add(Integer.valueOf((i4 * 8) + i3));
            }
        }
        return SK.p0(arrayList);
    }
}
