package defpackage;

/* loaded from: classes.dex */
public final class YD1 {
    public static final int[][] a;
    public static final int[][] b;

    static {
        int[] b2 = b(XD1.Q);
        int[] iArr = new int[64];
        for (int i = 0; i < 64; i++) {
            iArr[i] = Integer.valueOf(new int[]{0, 0, 6, 14, 26, 44, 70, 0}[Integer.valueOf(i).intValue() >> 3]).intValue();
        }
        int[] iArr2 = new int[64];
        for (int i2 = 0; i2 < 64; i2++) {
            int intValue = Integer.valueOf(i2).intValue();
            iArr2[i2] = Integer.valueOf((24 - (a(intValue) * 12)) - ((intValue >> 3) == 0 ? 6 : 0)).intValue();
        }
        int[] b3 = b(C5690lu1.s0);
        int[] b4 = b(XD1.R);
        int[] iArr3 = new int[64];
        for (int i3 = 0; i3 < 64; i3++) {
            iArr3[i3] = Integer.valueOf((Integer.valueOf(i3).intValue() >> 3) == 6 ? 12 : 0).intValue();
        }
        int[] iArr4 = new int[64];
        for (int i4 = 0; i4 < 64; i4++) {
            iArr4[i4] = Integer.valueOf(6 - (a(Integer.valueOf(i4).intValue()) * 3)).intValue();
        }
        int[] b5 = b(XD1.P);
        int[] iArr5 = new int[64];
        for (int i5 = 0; i5 < 64; i5++) {
            iArr5[i5] = Integer.valueOf(24 - (a(Integer.valueOf(i5).intValue()) * 14)).intValue();
        }
        a = new int[][]{new int[64], b2, iArr2, b3, b4, iArr4, b5};
        b = new int[][]{new int[64], iArr, iArr2, b3, iArr3, iArr4, iArr5};
    }

    public static final int a(int i) {
        return Math.max(Math.abs(((i & 7) * 2) - 7), Math.abs(((i >> 3) * 2) - 7)) / 2;
    }

    public static int[] b(InterfaceC0543Ff0 interfaceC0543Ff0) {
        int[] iArr = new int[64];
        for (int i = 0; i < 64; i++) {
            iArr[i] = ((Number) interfaceC0543Ff0.l(Integer.valueOf(i))).intValue();
        }
        return iArr;
    }
}
