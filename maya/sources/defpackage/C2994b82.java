package defpackage;

import java.util.Arrays;

/* renamed from: b82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2994b82 {
    public static final C3180bt0 d = new C3180bt0(14);
    public static volatile C2994b82 e;
    public final WY1 a;
    public final Object b = new Object();
    public volatile boolean c;

    public C2994b82(WY1 wy1) {
        this.a = wy1;
    }

    public static float[] a(float[] fArr, boolean[] zArr) {
        int i = 0;
        for (boolean z : zArr) {
            if (z) {
                i++;
            }
        }
        if (i == 0) {
            return new float[0];
        }
        float[] fArr2 = new float[i * 512];
        int length = zArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (zArr[i3]) {
                System.arraycopy(fArr, i3 * 512, fArr2, i2, 512);
                i2 += 512;
            }
        }
        return fArr2;
    }

    public final float[] b(float[] fArr) {
        C1727Qp1 d2 = d(fArr);
        return d2 == null ? new float[0] : a(fArr, (boolean[]) d2.N);
    }

    public final C1727Qp1 c(float[] fArr) {
        int i;
        boolean z;
        int i2;
        C1727Qp1 d2 = d(fArr);
        C4749i82 c4749i82 = C4749i82.g;
        if (d2 == null) {
            return new C1727Qp1(new float[0], c4749i82);
        }
        boolean[] zArr = (boolean[]) d2.N;
        float[] a = a(fArr, zArr);
        int length = zArr.length;
        int i3 = 0;
        while (true) {
            i = -1;
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (zArr[i3]) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            int length2 = zArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i4 = length2 - 1;
                    if (zArr[length2]) {
                        i = length2;
                        break;
                    }
                    if (i4 < 0) {
                        break;
                    }
                    length2 = i4;
                }
            }
            if (i3 <= i) {
                boolean z2 = true;
                int i5 = 0;
                int i6 = 0;
                int i7 = i3;
                while (true) {
                    if (zArr[i7]) {
                        i6++;
                        i5 = 0;
                    } else {
                        i5++;
                        if (i5 > 2) {
                            z2 = false;
                        }
                    }
                    if (i7 == i) {
                        break;
                    }
                    i7++;
                }
                i2 = i6;
                z = z2;
            } else {
                z = true;
                i2 = 0;
            }
            c4749i82 = new C4749i82(i2, i3 <= 2, z, i >= zArr.length + (-3), i3 / zArr.length, (i + 1) / zArr.length);
        }
        return new C1727Qp1(a, c4749i82);
    }

    public final C1727Qp1 d(float[] fArr) {
        int i = 512;
        if (fArr.length < 512) {
            return null;
        }
        int length = fArr.length / 512;
        boolean[] zArr = new boolean[length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 * 512;
            float f = fArr[i4];
            int i5 = i4 + 512;
            double d2 = 0.0d;
            int i6 = 0;
            while (i4 < i5) {
                float f2 = fArr[i4];
                boolean[] zArr2 = zArr;
                d2 += f2 * f2;
                if ((f2 >= 0.0f) != (f >= 0.0f)) {
                    i6++;
                }
                i4++;
                f = f2;
                zArr = zArr2;
                i = 512;
            }
            boolean[] zArr3 = zArr;
            if (((float) Math.sqrt(d2 / i)) >= 0.0035f) {
                float f3 = i6 / i;
                if (0.012f <= f3 && f3 <= 0.45f) {
                    zArr3[i2] = true;
                    i3++;
                }
            }
            i2++;
            zArr = zArr3;
            i = 512;
        }
        boolean[] zArr4 = zArr;
        WY1 wy1 = this.a;
        if ((i3 * 512) / 16000.0f < 1.0f || wy1 == null || this.c) {
            return new C1727Qp1(zArr4, Boolean.FALSE);
        }
        boolean[] zArr5 = new boolean[length];
        synchronized (this.b) {
            try {
                Arrays.fill(wy1.b, 0.0f);
                Arrays.fill(wy1.c, 0.0f);
                for (int i7 = 0; i7 < length; i7++) {
                    try {
                        if (wy1.a(fArr, i7 * 512) >= 0.5f && zArr4[i7]) {
                            zArr5[i7] = true;
                        }
                    } catch (Throwable unused) {
                        this.c = true;
                        return new C1727Qp1(zArr4, Boolean.FALSE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new C1727Qp1(zArr5, Boolean.TRUE);
    }
}
