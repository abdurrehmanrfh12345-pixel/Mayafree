package defpackage;

/* loaded from: classes.dex */
public final class VG1 {
    public final int a;
    public long b;
    public long c;
    public int e;
    public int i;
    public boolean j;
    public long l;
    public long m;
    public boolean n;
    public int o;
    public long d = 2305843009213693951L;
    public long f = Long.MIN_VALUE;
    public long g = Long.MIN_VALUE;
    public long h = 150000000;
    public long k = Long.MIN_VALUE;

    public VG1(int i) {
        this.a = i;
    }

    public final long a(long j, long j2, boolean z, long j3, long j4, long j5, int i, boolean z2) {
        long j6;
        long j7;
        if (j2 != this.k) {
            this.k = j2;
            this.l = 0L;
            this.m = j5;
            this.n = true;
        }
        long j8 = (j + this.c) - j2;
        long j9 = this.d;
        long j10 = ((j9 / 2) * 3) + 2400;
        if (j8 < (-((i < 0 ? 0 : i) + 2400)) || j8 > j10) {
            j8 = z2 ? BU2.f(j9 - i, 0L) : 0L;
            this.c = (j2 - j) + j8;
            this.e++;
        }
        long m = BU2.m(j8, 0L, this.d) * 1000000000;
        int i2 = this.a;
        long j11 = (m / i2) + j5;
        long j12 = this.h + j11;
        if (!z) {
            this.j = false;
            return j12;
        }
        if (j4 <= this.f || j3 <= this.g || j5 - j4 > 1000000000 || j4 - j5 > 5000000) {
            this.j = false;
            return j12;
        }
        long j13 = ((((j + this.c) - j3) * 1000000000) / i2) + j4;
        boolean z3 = j8 < 0 && i > 0;
        if (z3) {
            long j14 = i;
            j6 = j12;
            j7 = (((j14 * 1000000000) / i2) + j13) - (j5 + ((BU2.m(j8 + j14, 0L, this.d) * 1000000000) / i2));
        } else {
            j6 = j12;
            j7 = j13 - j11;
        }
        if (j7 < 10000000 || j7 > 600000000) {
            this.j = false;
            return j6;
        }
        if (!z3) {
            int i3 = this.i;
            if (i3 != 0) {
                long j15 = this.h;
                j7 = ((j7 - j15) / 8) + j15;
            }
            this.h = j7;
            this.i = i3 + 1;
        }
        this.j = true;
        return j13;
    }
}
