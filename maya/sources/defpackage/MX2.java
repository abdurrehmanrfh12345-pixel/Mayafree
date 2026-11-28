package defpackage;

/* loaded from: classes.dex */
public abstract class MX2 {
    public static final long a(int i, int i2) {
        return (i2 & 4294967295L) | (i << 32);
    }

    public static String b(String str, String str2) {
        String p0 = AbstractC1564Pa2.p0(140, PX2.c(str2));
        return p0.length() == 0 ? "" : AbstractC3830eU.k("- ", str, ": ", p0);
    }

    public static final long c(long j) {
        return (Math.round(C7891ui1.f(j)) & 4294967295L) | (Math.round(C7891ui1.e(j)) << 32);
    }
}
