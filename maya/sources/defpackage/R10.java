package defpackage;

/* loaded from: classes2.dex */
public abstract class R10 implements Comparable {
    public static final long N;
    public static final long O;

    static {
        int i = T10.a;
        N = Long.MAX_VALUE;
        O = -9223372036854775805L;
    }

    public static final long a() {
        int i = ((int) 0) & 1;
        long j = O;
        long j2 = N;
        if (i == 1) {
            if (true ^ (0 == j2 || 0 == j)) {
                return 0L;
            }
        }
        U10 u10 = U10.MILLISECONDS;
        if (0 == j2) {
            return Long.MAX_VALUE;
        }
        if (0 == j) {
            return Long.MIN_VALUE;
        }
        return u10.N.convert(0L, (i == 0 ? U10.NANOSECONDS : u10).N);
    }
}
