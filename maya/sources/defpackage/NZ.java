package defpackage;

/* loaded from: classes.dex */
public final class NZ {
    public final long a;

    public static String a(long j) {
        if (j == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return "(" + ((Object) LZ.b(Float.intBitsToFloat((int) (j >> 32)))) + ", " + ((Object) LZ.b(Float.intBitsToFloat((int) (j & 4294967295L)))) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof NZ) {
            return this.a == ((NZ) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
