package defpackage;

/* renamed from: uW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7841uW {
    public final int a;
    public final int c;
    public final double[] d;
    public final double[] e;
    public final double[] f;
    public double g;
    public double h;
    public double i;
    public long k;
    public int l;
    public int m;
    public final double[] n;
    public boolean o;
    public float p;
    public int q;
    public float s;
    public final int b = 300;
    public double j = 1.0d;
    public float r = Float.NaN;

    public C7841uW(int i, int i2) {
        this.a = i;
        int i3 = (i2 - i) + 1;
        this.c = i3;
        this.d = new double[i3];
        this.e = new double[i3];
        this.f = new double[i3];
        this.n = new double[i3];
    }

    public final void a(float f, float[] fArr, int i, long j) {
        double[] dArr;
        double[] dArr2;
        double[] dArr3;
        int i2;
        double[] dArr4;
        double d;
        double d2;
        double d3 = this.j * 1.0003333333333333d;
        this.j = d3;
        double d4 = f;
        double d5 = d3 * d4;
        this.g += d3;
        this.h += d5;
        this.i = (d5 * d4) + this.i;
        long j2 = j - this.a;
        int i3 = 0;
        while (true) {
            dArr = this.d;
            dArr2 = this.f;
            dArr3 = this.e;
            i2 = this.c;
            if (i3 >= i2) {
                break;
            }
            double d6 = fArr[(int) (i & j2)];
            double d7 = d4;
            double d8 = this.j * d6;
            dArr3[i3] = dArr3[i3] + d8;
            dArr2[i3] = (d6 * d8) + dArr2[i3];
            dArr[i3] = (d8 * d7) + dArr[i3];
            j2--;
            i3++;
            d4 = d7;
        }
        double d9 = this.j;
        if (d9 > 1000000.0d) {
            double d10 = 1.0d / d9;
            for (int i4 = 0; i4 < i2; i4++) {
                dArr[i4] = dArr[i4] * d10;
                dArr3[i4] = dArr3[i4] * d10;
                dArr2[i4] = dArr2[i4] * d10;
            }
            this.g *= d10;
            this.h *= d10;
            this.i *= d10;
            this.j = 1.0d;
        }
        this.k++;
        int i5 = this.l + 1;
        this.l = i5;
        if (i5 >= 100) {
            this.l = 0;
            double d11 = this.g * this.i;
            double d12 = this.h;
            double d13 = d11 - (d12 * d12);
            double d14 = 1.0E-9d;
            if (d13 <= 1.0E-9d) {
                return;
            }
            int i6 = -1;
            int i7 = 0;
            double d15 = -2.0d;
            while (true) {
                dArr4 = this.n;
                if (i7 >= i2) {
                    break;
                }
                double d16 = d13;
                double d17 = this.g;
                double d18 = dArr2[i7] * d17;
                double d19 = dArr3[i7];
                double d20 = d18 - (d19 * d19);
                d = d20 > d14 ? ((d17 * dArr[i7]) - (d19 * this.h)) / Math.sqrt(d20 * d16) : 0.0d;
                dArr4[i7] = d;
                if (d > d15) {
                    i6 = i7;
                    d15 = d;
                }
                i7++;
                d13 = d16;
                d14 = 1.0E-9d;
            }
            if (i6 < 0) {
                return;
            }
            double d21 = -2.0d;
            for (int i8 = 0; i8 < i2; i8++) {
                if (Math.abs(i8 - i6) >= 15) {
                    double d22 = dArr4[i8];
                    if (d22 > d21) {
                        d21 = d22;
                    }
                }
            }
            if (1 > i6 || i6 >= i2 - 1) {
                d2 = d21;
            } else {
                double d23 = dArr4[i6 - 1];
                double d24 = dArr4[i6];
                double d25 = dArr4[i6 + 1];
                d2 = d21;
                double d26 = (d23 - (2 * d24)) + d25;
                if (d26 < 0.0d) {
                    d = BU2.j(((d23 - d25) * 0.5d) / d26, -0.5d, 0.5d);
                }
            }
            float f2 = (float) (r1 + i6 + d);
            boolean z = 1 <= i6 && i6 < i2 - 1 && d15 >= 0.3d && d15 - d2 >= 0.04d;
            this.r = z ? f2 : Float.NaN;
            this.s = (float) d15;
            if (z) {
                if (!this.o) {
                    if (this.k < this.b) {
                        return;
                    }
                    this.o = true;
                    this.p = f2;
                    this.m = 0;
                    this.q++;
                    return;
                }
                float f3 = f2 - this.p;
                if (Math.abs(f3) <= 8.0f) {
                    this.m = 0;
                    this.p = BU2.k(f3, -0.5f, 0.5f) + this.p;
                    return;
                }
                int i9 = this.m + 1;
                this.m = i9;
                if (i9 >= 5) {
                    this.m = 0;
                    this.p = f2;
                    this.q++;
                }
            }
        }
    }

    public final void b() {
        AbstractC6140ni.q(this.d, 0.0d);
        AbstractC6140ni.q(this.e, 0.0d);
        AbstractC6140ni.q(this.f, 0.0d);
        this.g = 0.0d;
        this.h = 0.0d;
        this.i = 0.0d;
        this.j = 1.0d;
        this.k = 0L;
        this.l = 0;
        this.m = 0;
        this.o = false;
        this.p = 0.0f;
        this.q = 0;
        this.r = Float.NaN;
        this.s = 0.0f;
    }
}
