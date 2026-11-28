package defpackage;

import java.util.Arrays;

/* renamed from: Th, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2005Th {
    public static float[] s;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public float h;
    public float i;
    public final float[] j;
    public final float k;
    public final float l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final boolean q;
    public final boolean r;

    public C2005Th(int i, float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        float f7;
        float f8;
        float f9 = f3;
        this.a = f;
        this.b = f2;
        this.c = f9;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        float f10 = f5 - f9;
        float f11 = f6 - f4;
        int i2 = 1;
        boolean z2 = i == 1 || (i == 4 ? f11 > 0.0f : !(i != 5 || f11 >= 0.0f));
        this.q = z2;
        float f12 = f2 - f;
        float f13 = 1 / f12;
        this.k = f13;
        boolean z3 = 3 == i;
        if (z3 || Math.abs(f10) < 0.001f || Math.abs(f11) < 0.001f) {
            float hypot = (float) Math.hypot(f11, f10);
            this.g = hypot;
            this.p = hypot * f13;
            this.n = f10 / f12;
            this.o = f11 / f12;
            this.j = new float[101];
            this.l = Float.NaN;
            this.m = Float.NaN;
            z = true;
        } else {
            this.j = new float[101];
            this.l = (z2 ? -1 : 1) * f10;
            this.m = f11 * (z2 ? 1 : -1);
            this.n = z2 ? f5 : f9;
            this.o = z2 ? f4 : f6;
            float f14 = f4 - f6;
            int length = q13.b().length;
            float f15 = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            int i3 = 0;
            while (i3 < length) {
                double radians = (float) Math.toRadians((i3 * 90.0d) / (q13.b().length - i2));
                float sin = ((float) Math.sin(radians)) * f10;
                float cos = ((float) Math.cos(radians)) * f14;
                if (i3 > 0) {
                    f7 = f14;
                    f8 = cos;
                    f15 += (float) Math.hypot(sin - f16, cos - f17);
                    q13.b()[i3] = f15;
                } else {
                    f7 = f14;
                    f8 = cos;
                }
                i3++;
                f14 = f7;
                f17 = f8;
                f16 = sin;
                i2 = 1;
            }
            this.g = f15;
            int length2 = q13.b().length;
            for (int i4 = 0; i4 < length2; i4++) {
                float[] b = q13.b();
                b[i4] = b[i4] / f15;
            }
            float[] fArr = this.j;
            int length3 = fArr.length;
            for (int i5 = 0; i5 < length3; i5++) {
                float length4 = i5 / (fArr.length - 1);
                float[] b2 = q13.b();
                int binarySearch = Arrays.binarySearch(b2, 0, b2.length, length4);
                if (binarySearch >= 0) {
                    fArr[i5] = binarySearch / (q13.b().length - 1);
                } else if (binarySearch == -1) {
                    fArr[i5] = 0.0f;
                } else {
                    int i6 = -binarySearch;
                    int i7 = i6 - 2;
                    fArr[i5] = (((length4 - q13.b()[i7]) / (q13.b()[i6 - 1] - q13.b()[i7])) + i7) / (q13.b().length - 1);
                }
            }
            this.p = this.g * this.k;
            z = z3;
        }
        this.r = z;
    }

    public final float a() {
        float f = this.l * this.i;
        float hypot = this.p / ((float) Math.hypot(f, (-this.m) * this.h));
        if (this.q) {
            f = -f;
        }
        return f * hypot;
    }

    public final float b() {
        float f = this.l * this.i;
        float f2 = (-this.m) * this.h;
        float hypot = this.p / ((float) Math.hypot(f, f2));
        return this.q ? (-f2) * hypot : f2 * hypot;
    }

    public final void c(float f) {
        float f2 = (this.q ? this.b - f : f - this.a) * this.k;
        float f3 = 0.0f;
        if (f2 > 0.0f) {
            f3 = 1.0f;
            if (f2 < 1.0f) {
                float[] fArr = this.j;
                float length = f2 * (fArr.length - 1);
                int i = (int) length;
                float f4 = fArr[i];
                f3 = AbstractC4244g8.c(fArr[i + 1], f4, length - i, f4);
            }
        }
        double d = f3 * 1.5707964f;
        this.h = (float) Math.sin(d);
        this.i = (float) Math.cos(d);
    }
}
