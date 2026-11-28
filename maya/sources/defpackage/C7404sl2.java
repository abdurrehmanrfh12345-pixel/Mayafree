package defpackage;

/* renamed from: sl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7404sl2 {
    public static final C7654tl2[] b = {new C7654tl2(0), new C7654tl2(4294967296L), new C7654tl2(8589934592L)};
    public static final long c = UO2.g(Float.NaN, 0);
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final long b(long j) {
        return b[(int) ((j & 1095216660480L) >>> 32)].a;
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        long b2 = b(j);
        if (C7654tl2.a(b2, 0L)) {
            return "Unspecified";
        }
        if (C7654tl2.a(b2, 4294967296L)) {
            return c(j) + ".sp";
        }
        if (!C7654tl2.a(b2, 8589934592L)) {
            return "Invalid";
        }
        return c(j) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7404sl2) {
            return this.a == ((C7404sl2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
