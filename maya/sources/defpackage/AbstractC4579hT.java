package defpackage;

/* renamed from: hT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4579hT {
    public static final long a = AbstractC7583tU.a(0.0f, 0.0f);
    public static final /* synthetic */ int b = 0;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float c(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static String d(long j) {
        if (b(j) == c(j)) {
            return "CornerRadius.circular(" + AbstractC8078vS2.e(b(j)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC8078vS2.e(b(j)) + ", " + AbstractC8078vS2.e(c(j)) + ')';
    }
}
