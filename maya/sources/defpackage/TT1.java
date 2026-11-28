package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class TT1 {
    public static final byte[] w = new byte[0];
    public int j;
    public int l;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public long r;
    public long s;
    public int t;
    public long u;
    public final int a = 24000;
    public final int b = 480;
    public final int c = ((24000 * 100) / 1000) * 2;
    public final int d = ((24000 * 20) / 1000) * 2;
    public final int e = ((24000 * 30) / 1000) * 2;
    public final int f = ((24000 * 5) / 1000) * 2;
    public final int g = 50;
    public int v = 1;
    public final C1391Nj1 h = new C1391Nj1();
    public int[] i = new int[64];
    public final byte[] k = new byte[480];
    public final C1391Nj1 m = new C1391Nj1();

    public static int c(byte[] bArr, int i, int i2) {
        int i3 = (i2 & (-2)) + i;
        int i4 = 0;
        while (i < i3) {
            int i5 = (bArr[i] & 255) | (bArr[i + 1] << 8);
            if (i5 < 0) {
                i5 = -i5;
            }
            if (i5 > i4) {
                i4 = i5;
            }
            i += 2;
        }
        return i4;
    }

    public final void a(long j) {
        boolean z = false;
        this.h.b = 0;
        this.j = 0;
        this.l = 0;
        this.n = false;
        this.o = 0;
        if (this.q && (-((this.r / 1000) - j)) <= 1500) {
            z = true;
        }
        this.v = z ? 3 : 2;
        this.p = z;
        if (z) {
            this.t++;
        }
    }

    public final byte[] b(long j) {
        C1391Nj1 c1391Nj1 = this.m;
        if (c1391Nj1.b == 0) {
            return w;
        }
        if (this.p) {
            this.p = false;
            this.u = Math.max(this.u, -((this.r / 1000) - j));
        }
        long j2 = j * 1000;
        if (!this.q || this.r < j2) {
            this.r = j2;
        }
        long j3 = this.r;
        int i = c1391Nj1.b;
        this.r = ((i * 1000000) / (this.a * 2)) + j3;
        this.q = true;
        byte[] copyOf = Arrays.copyOf(c1391Nj1.a, i);
        c1391Nj1.b = 0;
        return copyOf;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Zg] */
    public final C2625Zg d() {
        long j = (this.s * 1000) / (this.a * 2);
        int i = this.t;
        long j2 = this.u;
        ?? obj = new Object();
        obj.a = j;
        obj.c = i;
        obj.b = j2;
        this.s = 0L;
        this.t = 0;
        this.u = 0L;
        return obj;
    }

    public final void e(byte[] bArr, int i, int i2) {
        int C = AbstractC8195vw.C(this.v);
        C1391Nj1 c1391Nj1 = this.m;
        if (C != 0) {
            if (C == 1) {
                c1391Nj1.a(bArr, i, i2);
                if (c(bArr, i, i2) > 1000) {
                    this.v = 4;
                    this.n = true;
                    return;
                }
                return;
            }
            C1391Nj1 c1391Nj12 = this.h;
            if (C == 2) {
                c1391Nj12.a(bArr, i, i2);
                int c = c(bArr, i, i2);
                int i3 = this.j;
                int[] iArr = this.i;
                if (i3 == iArr.length) {
                    this.i = Arrays.copyOf(iArr, iArr.length * 2);
                }
                int[] iArr2 = this.i;
                int i4 = this.j;
                int i5 = i4 + 1;
                this.j = i5;
                iArr2[i4] = c;
                if (c <= 1000) {
                    if (i5 >= this.g) {
                        c1391Nj1.getClass();
                        c1391Nj1.a(c1391Nj12.a, 0, c1391Nj12.b);
                        c1391Nj12.b = 0;
                        this.j = 0;
                        this.v = 5;
                        return;
                    }
                    return;
                }
                while (i4 > 0 && this.i[i4 - 1] > 130) {
                    i4--;
                }
                int i6 = i4 * this.b;
                int max = Math.max(0, i6 - this.d);
                byte[] bArr2 = c1391Nj12.a;
                int min = Math.min(this.f, i6 - max) / 2;
                int i7 = 0;
                while (i7 < min) {
                    int i8 = (i7 * 2) + max;
                    i7++;
                    int i9 = (int) (((bArr2[i8] & 255) | (bArr2[r7] << 8)) * (i7 / min));
                    bArr2[i8] = (byte) i9;
                    bArr2[i8 + 1] = (byte) (i9 >> 8);
                }
                c1391Nj1.a(c1391Nj12.a, max, c1391Nj12.b - max);
                this.s += max;
                c1391Nj12.b = 0;
                this.j = 0;
                this.v = 4;
                this.n = true;
                this.o = 0;
                return;
            }
            if (C == 3) {
                int c2 = c(bArr, i, i2);
                if (c2 > 1000) {
                    c1391Nj1.getClass();
                    c1391Nj1.a(c1391Nj12.a, 0, c1391Nj12.b);
                    c1391Nj12.b = 0;
                    c1391Nj1.a(bArr, i, i2);
                    this.n = true;
                    this.o = 0;
                    return;
                }
                if (c2 <= 130 || !this.n) {
                    c1391Nj12.a(bArr, i, i2);
                    this.n = false;
                    return;
                } else {
                    c1391Nj1.a(bArr, i, i2);
                    this.o = 0;
                    return;
                }
            }
            if (C != 4) {
                return;
            }
        }
        c1391Nj1.a(bArr, i, i2);
    }
}
