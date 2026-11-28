package defpackage;

/* renamed from: aH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2778aH1 {
    public final byte[] a = new byte[262144];
    public final int b = 262143;
    public final long[] c = new long[1024];
    public final int[] d = new int[1024];
    public final int[] e = new int[1024];
    public final int f = 1023;
    public final Object g = new Object();
    public long h;
    public volatile long i;
    public volatile long j;
    public volatile long k;
    public volatile long l;
    public long m;
    public long n;

    public C2778aH1() {
        if (Integer.bitCount(262144) != 1 || Integer.bitCount(1024) != 1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final void a(byte[] bArr, int i, int i2, int i3, long j) {
        int i4 = i2 & (-2);
        if (i4 <= 0 || i4 > this.a.length / 2) {
            if (i4 > 0) {
                this.l++;
                return;
            }
            return;
        }
        synchronized (this.g) {
            try {
                long j2 = this.i;
                if (j2 - this.k < this.c.length) {
                    long j3 = i4;
                    long j4 = (this.h - this.j) + j3;
                    byte[] bArr2 = this.a;
                    if (j4 <= bArr2.length) {
                        int i5 = (int) (this.h & this.b);
                        int min = Math.min(i4, bArr2.length - i5);
                        System.arraycopy(bArr, i, this.a, i5, min);
                        if (min < i4) {
                            System.arraycopy(bArr, i + min, this.a, 0, i4 - min);
                        }
                        int i6 = (int) (this.f & j2);
                        this.c[i6] = j;
                        this.d[i6] = i4;
                        this.e[i6] = i3;
                        this.h += j3;
                        this.i = j2 + 1;
                        return;
                    }
                }
                this.l++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b() {
        return this.d[(int) (this.m & this.f)];
    }

    public final void c(float[] fArr) {
        int b = b();
        int i = (int) (this.n & this.b);
        int i2 = b / 2;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr = this.a;
            int i4 = bArr[i] & 255;
            int i5 = this.b;
            int i6 = (i + 1) & i5;
            byte b2 = bArr[i6];
            i = (i6 + 1) & i5;
            fArr[i3] = ((short) ((b2 << 8) | i4)) / 32768.0f;
        }
        long j = this.n + b;
        this.n = j;
        this.m++;
        this.j = j;
        this.k = this.m;
    }
}
