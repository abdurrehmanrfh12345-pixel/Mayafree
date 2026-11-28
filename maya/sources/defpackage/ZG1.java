package defpackage;

/* loaded from: classes.dex */
public final class ZG1 {
    public int a;
    public long b = 1;
    public long c = 1;
    public int d = 1;
    public float[] e = new float[0];
    public boolean f = true;
    public final float[] g = new float[64];
    public long h;
    public long i;
    public long j;

    public static long c(long j, long j2) {
        return j2 == 0 ? j : c(j2, j % j2);
    }

    public final int a(long j, float[] fArr, int i) {
        int i2 = i;
        while (true) {
            long j2 = this.i * this.c;
            long j3 = this.b;
            long j4 = j2 / j3;
            if (j4 >= j) {
                return i2;
            }
            long j5 = 16;
            if (j4 + j5 > this.h - 1) {
                return i2;
            }
            int i3 = this.d;
            long j6 = j2 % j3;
            if (i3 != j3) {
                j6 = (j6 * i3) / j3;
            }
            int i4 = ((int) j6) * 32;
            long j7 = (j4 - j5) + 1;
            float f = 0.0f;
            for (int i5 = 0; i5 < 32; i5++) {
                if (j7 >= 0) {
                    f = (this.g[(int) (63 & j7)] * this.e[i4 + i5]) + f;
                }
                j7++;
            }
            fArr[i2] = f;
            this.i++;
            i2++;
        }
    }

    public final int b(float[] fArr) {
        if (this.f) {
            return 0;
        }
        long j = this.j;
        int i = 0;
        for (int i2 = 0; i2 < 17; i2++) {
            long j2 = this.h;
            this.g[(int) (63 & j2)] = 0.0f;
            this.h = j2 + 1;
            i = a(j, fArr, i);
        }
        return i;
    }

    public final int d(float[] fArr, int i, float[] fArr2) {
        if (this.f) {
            System.arraycopy(fArr, 0, fArr2, 0, i);
            long j = i;
            this.h += j;
            this.j += j;
            this.i += j;
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long j2 = this.h;
            this.g[(int) (63 & j2)] = fArr[i3];
            this.h = j2 + 1;
            this.j++;
            i2 = a(Long.MAX_VALUE, fArr2, i2);
        }
        return i2;
    }

    public final void e(int i) {
        double sin;
        if (4000 > i || i >= 192001) {
            throw new IllegalArgumentException(AbstractC4244g8.j("sample rate ", i).toString());
        }
        if (i != this.a) {
            this.a = i;
            boolean z = i == 16000;
            this.f = z;
            if (!z) {
                long j = i;
                long j2 = 16000;
                long c = c(j, j2);
                long j3 = j2 / c;
                this.b = j3;
                this.c = j / c;
                this.d = (int) Math.min(j3, 512L);
                double min = (Math.min(i, 16000) * 0.46d) / i;
                int i2 = this.d;
                this.e = new float[i2 * 32];
                for (int i3 = 0; i3 < i2; i3++) {
                    double d = i3 / this.d;
                    double d2 = 0.0d;
                    for (int i4 = 0; i4 < 32; i4++) {
                        double d3 = (i4 - 15) - d;
                        double d4 = 2.0d * min;
                        double d5 = d4 * d3;
                        if (Math.abs(d5) < 1.0E-9d) {
                            sin = 1.0d;
                        } else {
                            double d6 = d5 * 3.141592653589793d;
                            sin = Math.sin(d6) / d6;
                        }
                        double d7 = (d3 + 16) / 32.0d;
                        double cos = ((d7 <= 0.0d || d7 >= 1.0d) ? 0.0d : (Math.cos(d7 * 12.566370614359172d) * 0.08d) + (0.42d - (Math.cos(6.283185307179586d * d7) * 0.5d))) * d4 * sin;
                        this.e[(i3 * 32) + i4] = (float) cos;
                        d2 += cos;
                    }
                    if (d2 != 0.0d) {
                        for (int i5 = 0; i5 < 32; i5++) {
                            this.e[(i3 * 32) + i5] = (float) (r6[r7] / d2);
                        }
                    }
                }
            }
        }
        AbstractC6140ni.r(this.g, 0.0f);
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
    }
}
