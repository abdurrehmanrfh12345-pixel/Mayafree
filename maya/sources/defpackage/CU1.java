package defpackage;

/* loaded from: classes.dex */
public final class CU1 {
    public static final CU1 a = new Object();
    public static final M92 b;
    public static final M92 c;
    public static volatile long d;
    public static long e;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, CU1] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        b = b2;
        c = b2;
        d = -1L;
    }

    public final synchronized void a(String str, String str2) {
        if (str2 != null) {
            if (!AbstractC2396Xa2.p(str2)) {
                long j = e + 1;
                e = j;
                M92 m92 = b;
                BU1 bu1 = new BU1(str, str2, j);
                m92.getClass();
                m92.j(null, bu1);
                return;
            }
        }
        b.i(null);
    }
}
