package defpackage;

/* loaded from: classes.dex */
public final class YG1 {
    public final int a;
    public final VG1 c;
    public long f;
    public long h;
    public long i;
    public int j;
    public int l;
    public boolean n;
    public final long b = 450000000;
    public final XG1 d = new XG1(36000);
    public long e = -2305843009213693952L;
    public long g = -2305843009213693952L;
    public long k = -2305843009213693952L;
    public long m = -2305843009213693952L;

    public YG1(int i) {
        this.a = i;
        this.c = new VG1(i);
    }

    public final void a(long j, long j2) {
        long j3 = this.e;
        if (j3 == -2305843009213693952L) {
            this.f = j2;
            this.g = -2305843009213693952L;
        }
        if (j3 == -2305843009213693952L || j < j3) {
            this.e = j;
        }
        this.h = this.i;
    }

    public final boolean b(long j, long j2) {
        long j3 = this.m;
        if (j3 != -2305843009213693952L) {
            if (j2 == j3) {
                return false;
            }
            this.m = -2305843009213693952L;
            this.f = j;
        }
        return j - this.f >= this.b;
    }

    public final void c(long j, long j2, boolean z, C7952ux2 c7952ux2) {
        C1727Qp1 c1727Qp1;
        C1552Ox2 c1552Ox2;
        long j3 = this.e;
        this.e = -2305843009213693952L;
        this.m = -2305843009213693952L;
        boolean z2 = this.n;
        this.n = false;
        if (z) {
            long j4 = this.g;
            if (j4 != -2305843009213693952L && !z2) {
                long j5 = (j2 - (((j - j3) * 1000000000) / this.a)) - j4;
                this.k = j5;
                if (-100000000 <= j5 && j5 < 600000001) {
                    int i = this.j;
                    if (i != 0) {
                        long j6 = this.i;
                        j5 = ((j5 - j6) / 4) + j6;
                    }
                    this.i = j5;
                    this.j = i + 1;
                }
            }
            this.h = 0L;
        } else {
            this.l++;
        }
        long j7 = this.c.b;
        XG1 xg1 = this.d;
        long max = Math.max(j3, xg1.O);
        long min = Math.min(j7, xg1.P);
        if (min <= max) {
            c1727Qp1 = null;
        } else {
            byte[] bArr = new byte[(int) ((min - max) * 2)];
            long j8 = max;
            int i2 = 0;
            while (j8 < min) {
                int i3 = (int) (j8 % xg1.N);
                int min2 = (int) Math.min(min - j8, r14 - i3);
                int i4 = min2 * 2;
                System.arraycopy((byte[]) xg1.Q, i3 * 2, bArr, i2, i4);
                j8 += min2;
                i2 += i4;
            }
            c1727Qp1 = new C1727Qp1(Long.valueOf(max), bArr);
        }
        if (c1727Qp1 == null) {
            return;
        }
        long longValue = ((Number) c1727Qp1.N).longValue();
        byte[] bArr2 = (byte[]) c1727Qp1.O;
        int i5 = 0;
        while (i5 < bArr2.length) {
            int min3 = Math.min(1920, bArr2.length - i5);
            long j9 = (((((i5 / 2) + longValue) - j) * 1000000000) / this.a) + j2;
            C1552Ox2 c1552Ox22 = c7952ux2.N;
            if (!c1552Ox22.i0) {
                try {
                    c1552Ox2 = c1552Ox22;
                    try {
                        c1552Ox22.s0.g(bArr2, i5, min3, c1552Ox22.W, j9);
                    } catch (Throwable th) {
                        th = th;
                        c1552Ox2.l("detector", th);
                        i5 += min3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c1552Ox2 = c1552Ox22;
                }
            }
            i5 += min3;
        }
    }
}
