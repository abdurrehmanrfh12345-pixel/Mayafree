package defpackage;

/* loaded from: classes.dex */
public final class XE1 {
    public final int a;
    public final int b;
    public final int[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;

    public XE1(int i) {
        this.a = i;
        int i2 = i / 2;
        this.b = i2;
        this.h = new float[i2];
        this.i = new float[i2];
        if (i < 4 || Integer.bitCount(i) != 1) {
            throw new IllegalArgumentException("FFT size must be a power of two".toString());
        }
        int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i2);
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr[i3] = numberOfTrailingZeros == 0 ? 0 : Integer.reverse(i3) >>> (32 - numberOfTrailingZeros);
        }
        this.c = iArr;
        int i4 = this.b / 2;
        float[] fArr = new float[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr[i5] = (float) Math.cos((i5 * (-6.283185307179586d)) / this.b);
        }
        this.d = fArr;
        int i6 = this.b / 2;
        float[] fArr2 = new float[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            fArr2[i7] = (float) Math.sin((i7 * (-6.283185307179586d)) / this.b);
        }
        this.e = fArr2;
        int i8 = this.b + 1;
        float[] fArr3 = new float[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            fArr3[i9] = (float) Math.cos((i9 * 6.283185307179586d) / this.a);
        }
        this.f = fArr3;
        int i10 = this.b + 1;
        float[] fArr4 = new float[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr4[i11] = (float) Math.sin((i11 * 6.283185307179586d) / this.a);
        }
        this.g = fArr4;
    }

    public final void a(float[] fArr, float[] fArr2) {
        float[] fArr3;
        float[] fArr4;
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            fArr3 = this.i;
            fArr4 = this.h;
            i = this.b;
            if (i3 >= i) {
                break;
            }
            int i4 = this.c[i3];
            int i5 = i3 * 2;
            fArr4[i4] = fArr[i5];
            fArr3[i4] = fArr[i5 + 1];
            i3++;
        }
        for (int i6 = 2; i6 <= i; i6 <<= 1) {
            int i7 = i6 / 2;
            int i8 = i / i6;
            for (int i9 = 0; i9 < i; i9 += i6) {
                int i10 = i9 + i7;
                int i11 = 0;
                for (int i12 = i9; i12 < i10; i12++) {
                    float f = this.d[i11];
                    float f2 = this.e[i11];
                    int i13 = i12 + i7;
                    float f3 = fArr4[i13];
                    float f4 = fArr3[i13];
                    float f5 = (f3 * f) - (f4 * f2);
                    float f6 = (f4 * f) + (f3 * f2);
                    fArr4[i13] = fArr4[i12] - f5;
                    fArr3[i13] = fArr3[i12] - f6;
                    fArr4[i12] = fArr4[i12] + f5;
                    fArr3[i12] = fArr3[i12] + f6;
                    i11 += i8;
                }
            }
        }
        if (i < 0) {
            return;
        }
        while (true) {
            float f7 = fArr4[i2 % i];
            float f8 = fArr3[i2 % i];
            float f9 = fArr4[(i - i2) % i];
            float f10 = fArr3[(i - i2) % i];
            float f11 = (f7 + f9) * 0.5f;
            float f12 = (f8 - f10) * 0.5f;
            float f13 = (f8 + f10) * 0.5f;
            float f14 = (f7 - f9) * (-0.5f);
            float f15 = this.f[i2];
            float f16 = this.g[i2];
            float f17 = (f16 * f14) + (f15 * f13) + f11;
            float f18 = ((f15 * f14) + f12) - (f16 * f13);
            fArr2[i2] = (f18 * f18) + (f17 * f17);
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }
}
