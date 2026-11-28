package defpackage;

import java.util.Arrays;
import java.util.List;

/* renamed from: vy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8206vy2 {
    public final C7956uy2 a;
    public final double[] b;
    public final double[] c;
    public final double d;
    public final int e;
    public final double f;
    public final double[] g;
    public int h;
    public double i;
    public final double[] j;
    public double k;
    public int l;
    public final double[] m;
    public int n;
    public int o;

    public C8206vy2(C7956uy2 c7956uy2, int i) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        C7956uy2 c7956uy22 = (i & 1) != 0 ? C7956uy2.f : c7956uy2;
        this.a = c7956uy22;
        List list = c7956uy22.a;
        this.b = new double[list.size() * 5];
        this.c = new double[list.size() * 2];
        double d7 = 10.0d;
        this.d = Math.pow(10.0d, c7956uy22.b / 20.0d);
        double d8 = 24000;
        int d9 = AbstractC4078fT0.d((c7956uy22.d * d8) / 1000.0d);
        d9 = d9 < 1 ? 1 : d9;
        this.e = d9;
        this.f = Math.exp((-1.0d) / ((c7956uy22.e * 0.001d) * d8));
        this.g = new double[d9];
        this.i = 1.0d;
        this.j = new double[d9];
        this.m = new double[d9 - 1];
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            C7706ty2 c7706ty2 = (C7706ty2) obj;
            int i4 = i2 * 5;
            double pow = Math.pow(d7, c7706ty2.c / 40.0d);
            double d10 = (c7706ty2.b * 6.283185307179586d) / d8;
            double sin = Math.sin(d10) / (c7706ty2.d * 2.0d);
            double cos = Math.cos(d10);
            int C = AbstractC8195vw.C(c7706ty2.a);
            if (C == 0) {
                double d11 = sin * pow;
                d = d11 + 1.0d;
                d2 = cos * (-2.0d);
                d3 = 1.0d - d11;
                double d12 = sin / pow;
                d4 = d12 + 1.0d;
                d5 = 1.0d - d12;
                d6 = d2;
            } else {
                if (C != 1) {
                    throw new RuntimeException();
                }
                double sqrt = Math.sqrt(pow) * 2.0d * sin;
                double d13 = pow + 1.0d;
                double d14 = pow - 1.0d;
                double d15 = d14 * cos;
                double d16 = d13 + d15;
                d = (d16 + sqrt) * pow;
                double d17 = cos * d13;
                d2 = (d14 + d17) * (-2.0d) * pow;
                d3 = (d16 - sqrt) * pow;
                double d18 = d13 - d15;
                d4 = d18 + sqrt;
                d6 = (d14 - d17) * 2.0d;
                d5 = d18 - sqrt;
            }
            double[] dArr = this.b;
            dArr[i4] = d / d4;
            dArr[i4 + 1] = d2 / d4;
            dArr[i4 + 2] = d3 / d4;
            dArr[i4 + 3] = d6 / d4;
            dArr[i4 + 4] = d5 / d4;
            i2 = i3;
            d7 = 10.0d;
        }
        d();
    }

    public static int c(byte[] bArr, int i, double d) {
        int l = BU2.l((int) Math.floor((d * 32768.0d) + 0.5d), -32768, 32767);
        bArr[i] = (byte) l;
        bArr[i + 1] = (byte) (l >> 8);
        return i + 2;
    }

    public final byte[] a() {
        int i = this.e - 1;
        byte[] bArr = new byte[(i - this.o) * 2];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            double e = e(0.0d);
            int i4 = this.o;
            if (i4 > 0) {
                this.o = i4 - 1;
            } else {
                i2 = c(bArr, i2, e);
            }
        }
        this.o = i;
        return bArr;
    }

    public final byte[] b(int i, byte[] bArr) {
        int i2 = i / 2;
        int i3 = i2 * 2;
        byte[] bArr2 = new byte[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 * 2;
            double e = e(((bArr[i6 + 1] << 8) | (bArr[i6] & 255)) / 32768.0d);
            int i7 = this.o;
            if (i7 > 0) {
                this.o = i7 - 1;
            } else {
                i4 = c(bArr2, i4, e);
            }
        }
        return i4 == i3 ? bArr2 : Arrays.copyOf(bArr2, i4);
    }

    public final void d() {
        AbstractC6140ni.q(this.c, 0.0d);
        AbstractC6140ni.q(this.g, 1.0d);
        this.h = 0;
        this.i = 1.0d;
        AbstractC6140ni.q(this.j, 1.0d);
        int i = this.e;
        this.k = i;
        this.l = 0;
        AbstractC6140ni.q(this.m, 0.0d);
        this.n = 0;
        this.o = i - 1;
    }

    public final double e(double d) {
        double d2;
        int i = 0;
        int i2 = 0;
        while (true) {
            double[] dArr = this.b;
            if (i >= dArr.length) {
                break;
            }
            double d3 = dArr[i] * d;
            double[] dArr2 = this.c;
            double d4 = d3 + dArr2[i2];
            int i3 = i2 + 1;
            dArr2[i2] = ((dArr[i + 1] * d) - (dArr[i + 3] * d4)) + dArr2[i3];
            dArr2[i3] = (dArr[i + 2] * d) - (dArr[i + 4] * d4);
            i += 5;
            i2 += 2;
            d = d4;
        }
        double d5 = d * this.d;
        double abs = Math.abs(d5);
        double d6 = this.a.c;
        double d7 = abs <= d6 ? 1.0d : d6 / abs;
        int i4 = this.l;
        double[] dArr3 = this.g;
        if (dArr3[i4] < 1.0d) {
            this.h--;
        }
        if (d7 < 1.0d) {
            this.h++;
        }
        dArr3[i4] = d7;
        if (this.h > 0) {
            d2 = 1.0d;
            for (double d8 : dArr3) {
                if (d8 < d2) {
                    d2 = d8;
                }
            }
        } else {
            d2 = 1.0d;
        }
        double min = Math.min(d2, 1.0d - ((1.0d - this.i) * this.f));
        this.i = min;
        double d9 = this.k;
        int i5 = this.l;
        double[] dArr4 = this.j;
        double d10 = (min - dArr4[i5]) + d9;
        this.k = d10;
        dArr4[i5] = min;
        int i6 = i5 + 1;
        int i7 = this.e;
        this.l = i6 == i7 ? 0 : i5 + 1;
        double[] dArr5 = this.m;
        if (dArr5.length != 0) {
            int i8 = this.n;
            double d11 = dArr5[i8];
            dArr5[i8] = d5;
            this.n = i8 + 1 != dArr5.length ? i8 + 1 : 0;
            d5 = d11;
        }
        return (d10 / i7) * d5;
    }
}
