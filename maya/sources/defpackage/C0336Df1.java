package defpackage;

/* renamed from: Df1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0336Df1 {
    public int g;
    public long h;
    public long k;
    public final float a = 15.0f;
    public final int b = 1000;
    public final long c = 300;
    public final long d = 3000;
    public final int[] e = new int[100];
    public final double[] f = new double[100];
    public float i = Float.NaN;
    public float j = Float.NaN;

    public final void a(byte[] bArr, float f) {
        double d = f;
        double d2 = d * d;
        int i = 0;
        while (true) {
            int i2 = i + 640;
            if (i2 > bArr.length) {
                return;
            }
            double d3 = 0.0d;
            while (i < i2) {
                double d4 = ((short) ((bArr[i] & 255) | (bArr[i + 1] << 8))) / 32768.0d;
                d3 += d4 * d4;
                i += 2;
            }
            double d5 = d3 / 320;
            if (d5 > 0.0d && d5 >= d2) {
                int l = BU2.l((int) ((Math.log10(d5) * 10.0d) + 100), 0, 99);
                int[] iArr = this.e;
                iArr[l] = iArr[l] + 1;
                double[] dArr = this.f;
                dArr[l] = dArr[l] + d5;
                this.g++;
            }
            i = i2;
        }
    }

    public final void b() {
        AbstractC6140ni.n(0, this.e);
        AbstractC6140ni.q(this.f, 0.0d);
        this.g = 0;
        this.h = 0L;
        this.i = Float.NaN;
    }

    public final float c() {
        int i;
        if (this.h < this.c || (i = this.g) == 0) {
            return Float.NaN;
        }
        int l = BU2.l((int) Math.ceil(i * 0.3d), 1, Math.max(1, this.b / 20));
        double d = 0.0d;
        for (int i2 = 99; -1 < i2; i2--) {
            int i3 = this.e[i2];
            if (i3 != 0) {
                int min = Math.min(i3, l);
                d += (this.f[i2] * min) / i3;
                l -= min;
                if (l == 0) {
                    break;
                }
            }
        }
        double d2 = d / (r0 - l);
        if (d2 <= 0.0d) {
            return Float.NaN;
        }
        return (float) (Math.log10(d2) * 10.0d);
    }

    public final int d(float f) {
        float log10 = f <= 0.0f ? -100.0f : (float) (Math.log10(f) * 20.0d);
        float f2 = this.i;
        boolean isNaN = Float.isNaN(f2);
        float f3 = this.a;
        if (!isNaN && log10 < f2 - f3) {
            return 3;
        }
        float f4 = this.k > 0 ? this.j : Float.NaN;
        return (Float.isNaN(f4) || log10 >= f4 - f3) ? 1 : 2;
    }
}
