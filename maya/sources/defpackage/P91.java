package defpackage;

/* loaded from: classes.dex */
public final class P91 {
    public final int a;
    public long b;
    public long d;
    public long e;
    public int h;
    public int i;
    public boolean j;
    public long c = 20000000;
    public final long[] f = new long[512];
    public final long[] g = new long[512];

    public P91(int i) {
        this.a = i;
    }

    public final long a(long j, long j2, boolean z) {
        int i;
        long[] jArr;
        int i2;
        long j3 = 1000000000 * j;
        int i3 = this.a;
        long j4 = j2 - (j3 / i3);
        long j5 = j - ((i3 * 2000) / 1000);
        while (true) {
            i = this.i;
            jArr = this.f;
            if (i <= 0) {
                break;
            }
            int i4 = this.h;
            if (jArr[i4] >= j5) {
                break;
            }
            this.h = (i4 + 1) % 512;
            this.i = i - 1;
        }
        long[] jArr2 = this.g;
        if (i > 0 && this.j != z) {
            if (!z) {
                return (j3 / i3) + jArr2[this.h];
            }
            this.i = 0;
        }
        this.j = z;
        while (true) {
            i2 = this.i;
            if (i2 <= 0 || jArr2[((this.h + i2) - 1) % 512] < j4) {
                break;
            }
            this.i = i2 - 1;
        }
        if (i2 == 512) {
            this.h = (this.h + 1) % 512;
            this.i = i2 - 1;
        }
        int i5 = this.h;
        int i6 = this.i;
        int i7 = (i5 + i6) % 512;
        jArr[i7] = j;
        jArr2[i7] = j4;
        this.i = i6 + 1;
        long j6 = jArr2[i5];
        long j7 = j4 - j6;
        if (j7 > 1000000) {
            this.d++;
            if (j7 > this.e) {
                this.e = j7;
            }
        }
        return (j3 / i3) + j6;
    }
}
