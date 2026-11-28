package defpackage;

import java.util.Arrays;

/* renamed from: gT0 */
/* loaded from: classes.dex */
public final class C4329gT0 {
    public final float[] a;

    public /* synthetic */ C4329gT0(float[] fArr) {
        this.a = fArr;
    }

    public static float[] a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final long b(long j, float[] fArr) {
        float e = C7891ui1.e(j);
        float f = C7891ui1.f(j);
        float f2 = 1 / (((fArr[7] * f) + (fArr[3] * e)) + fArr[15]);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            f2 = 0.0f;
        }
        return HO2.a(((fArr[4] * f) + (fArr[0] * e) + fArr[12]) * f2, ((fArr[5] * f) + (fArr[1] * e) + fArr[13]) * f2);
    }

    public static final void c(float[] fArr, C0536Fd1 c0536Fd1) {
        long b = b(HO2.a(c0536Fd1.b, c0536Fd1.c), fArr);
        long b2 = b(HO2.a(c0536Fd1.b, c0536Fd1.e), fArr);
        long b3 = b(HO2.a(c0536Fd1.d, c0536Fd1.c), fArr);
        long b4 = b(HO2.a(c0536Fd1.d, c0536Fd1.e), fArr);
        c0536Fd1.b = Math.min(Math.min(C7891ui1.e(b), C7891ui1.e(b2)), Math.min(C7891ui1.e(b3), C7891ui1.e(b4)));
        c0536Fd1.c = Math.min(Math.min(C7891ui1.f(b), C7891ui1.f(b2)), Math.min(C7891ui1.f(b3), C7891ui1.f(b4)));
        c0536Fd1.d = Math.max(Math.max(C7891ui1.e(b), C7891ui1.e(b2)), Math.max(C7891ui1.e(b3), C7891ui1.e(b4)));
        c0536Fd1.e = Math.max(Math.max(C7891ui1.f(b), C7891ui1.f(b2)), Math.max(C7891ui1.f(b3), C7891ui1.f(b4)));
    }

    public static final void d(float[] fArr) {
        int i = 0;
        while (i < 4) {
            int i2 = 0;
            while (i2 < 4) {
                fArr[(i2 * 4) + i] = i == i2 ? 1.0f : 0.0f;
                i2++;
            }
            i++;
        }
    }

    public static final void e(float[] fArr, float f) {
        double d = (f * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        float f2 = fArr[0];
        float f3 = fArr[4];
        float f4 = (sin * f3) + (cos * f2);
        float f5 = -sin;
        float f6 = fArr[1];
        float f7 = fArr[5];
        float f8 = (sin * f7) + (cos * f6);
        float f9 = fArr[2];
        float f10 = fArr[6];
        float f11 = (sin * f10) + (cos * f9);
        float f12 = fArr[3];
        float f13 = fArr[7];
        fArr[0] = f4;
        fArr[1] = f8;
        fArr[2] = f11;
        fArr[3] = (sin * f13) + (cos * f12);
        fArr[4] = (f3 * cos) + (f2 * f5);
        fArr[5] = (f7 * cos) + (f6 * f5);
        fArr[6] = (f10 * cos) + (f9 * f5);
        fArr[7] = (cos * f13) + (f5 * f12);
    }

    public static final void f(float f, float f2, float f3, float[] fArr) {
        fArr[0] = fArr[0] * f;
        fArr[1] = fArr[1] * f;
        fArr[2] = fArr[2] * f;
        fArr[3] = fArr[3] * f;
        fArr[4] = fArr[4] * f2;
        fArr[5] = fArr[5] * f2;
        fArr[6] = fArr[6] * f2;
        fArr[7] = fArr[7] * f2;
        fArr[8] = fArr[8] * f3;
        fArr[9] = fArr[9] * f3;
        fArr[10] = fArr[10] * f3;
        fArr[11] = fArr[11] * f3;
    }

    public static final void g(float[] fArr, float[] fArr2) {
        float c = I03.c(fArr, 0, fArr2, 0);
        float c2 = I03.c(fArr, 0, fArr2, 1);
        float c3 = I03.c(fArr, 0, fArr2, 2);
        float c4 = I03.c(fArr, 0, fArr2, 3);
        float c5 = I03.c(fArr, 1, fArr2, 0);
        float c6 = I03.c(fArr, 1, fArr2, 1);
        float c7 = I03.c(fArr, 1, fArr2, 2);
        float c8 = I03.c(fArr, 1, fArr2, 3);
        float c9 = I03.c(fArr, 2, fArr2, 0);
        float c10 = I03.c(fArr, 2, fArr2, 1);
        float c11 = I03.c(fArr, 2, fArr2, 2);
        float c12 = I03.c(fArr, 2, fArr2, 3);
        float c13 = I03.c(fArr, 3, fArr2, 0);
        float c14 = I03.c(fArr, 3, fArr2, 1);
        float c15 = I03.c(fArr, 3, fArr2, 2);
        float c16 = I03.c(fArr, 3, fArr2, 3);
        fArr[0] = c;
        fArr[1] = c2;
        fArr[2] = c3;
        fArr[3] = c4;
        fArr[4] = c5;
        fArr[5] = c6;
        fArr[6] = c7;
        fArr[7] = c8;
        fArr[8] = c9;
        fArr[9] = c10;
        fArr[10] = c11;
        fArr[11] = c12;
        fArr[12] = c13;
        fArr[13] = c14;
        fArr[14] = c15;
        fArr[15] = c16;
    }

    public static final void h(float f, float f2, float f3, float[] fArr) {
        float f4 = (fArr[8] * f3) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f5 = (fArr[9] * f3) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f6 = (fArr[10] * f3) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f7 = (fArr[11] * f3) + (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        fArr[12] = f4;
        fArr[13] = f5;
        fArr[14] = f6;
        fArr[15] = f7;
    }

    public static /* synthetic */ void i(float[] fArr, float f, float f2) {
        h(f, f2, 0.0f, fArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4329gT0) {
            return TX2.b(this.a, ((C4329gT0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return AbstractC1668Qa2.h(sb.toString());
    }
}
