package defpackage;

import java.util.List;

/* renamed from: uv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7943uv1 {
    public static final List a = TK.m(30000L, 60000L, 300000L, 900000L, 3600000L);

    public static long a(C7693tv1 c7693tv1, long j, long j2) {
        long j3 = c7693tv1.b;
        if (j3 <= 0) {
            return 0L;
        }
        long f = j3 - BU2.f(j2 - c7693tv1.d, 0L);
        long j4 = c7693tv1.c;
        return BU2.m(Math.max(f, j >= j4 ? j3 - (j - j4) : 0L), 0L, c7693tv1.b);
    }
}
