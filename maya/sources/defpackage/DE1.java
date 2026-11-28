package defpackage;

/* loaded from: classes2.dex */
public abstract class DE1 {
    public static final CE1 N = new DE1();
    public static final AbstractC5713m0 O;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [DE1, CE1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [m0] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    static {
        Integer num = AbstractC1454Nz0.a;
        O = (num == null || num.intValue() >= 34) ? new DE1() : new S90();
    }

    public abstract int a(int i);

    public boolean b() {
        return a(1) != 0;
    }

    public double c() {
        return ((a(26) << 27) + a(27)) / 9.007199254740992E15d;
    }

    public float d() {
        return a(24) / 1.6777216E7f;
    }

    public abstract int e();

    public int f(int i) {
        return g(0, i);
    }

    public int g(int i, int i2) {
        int e;
        int i3;
        int i4;
        if (i2 <= i) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i) + ", " + Integer.valueOf(i2) + ").").toString());
        }
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i4 = a(31 - Integer.numberOfLeadingZeros(i5));
                return i + i4;
            }
            do {
                e = e() >>> 1;
                i3 = e % i5;
            } while ((i5 - 1) + (e - i3) < 0);
            i4 = i3;
            return i + i4;
        }
        while (true) {
            int e2 = e();
            if (i <= e2 && e2 < i2) {
                return e2;
            }
        }
    }

    public long h() {
        return (e() << 32) + e();
    }

    public long i(long j) {
        return j(0L, j);
    }

    public long j(long j, long j2) {
        long h;
        long j3;
        long j4;
        int e;
        if (j2 <= j) {
            throw new IllegalArgumentException(("Random range is empty: [" + Long.valueOf(j) + ", " + Long.valueOf(j2) + ").").toString());
        }
        long j5 = j2 - j;
        if (j5 > 0) {
            if (((-j5) & j5) == j5) {
                int i = (int) j5;
                int i2 = (int) (j5 >>> 32);
                if (i != 0) {
                    e = a(31 - Integer.numberOfLeadingZeros(i));
                } else {
                    if (i2 != 1) {
                        j4 = (a(31 - Integer.numberOfLeadingZeros(i2)) << 32) + (e() & 4294967295L);
                        return j + j4;
                    }
                    e = e();
                }
                j4 = e & 4294967295L;
                return j + j4;
            }
            do {
                h = h() >>> 1;
                j3 = h % j5;
            } while ((j5 - 1) + (h - j3) < 0);
            j4 = j3;
            return j + j4;
        }
        while (true) {
            long h2 = h();
            if (j <= h2 && h2 < j2) {
                return h2;
            }
        }
    }
}
