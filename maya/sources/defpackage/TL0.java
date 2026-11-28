package defpackage;

/* loaded from: classes.dex */
public final class TL0 {
    public static final TL0 a = new Object();
    public static volatile WL0 b = WL0.e;
    public static volatile boolean c;
    public static volatile long d;

    public static boolean a(long j) {
        if (d > 0) {
            long j2 = j - d;
            if (0 <= j2 && j2 < 120001) {
                return true;
            }
        }
        return false;
    }
}
