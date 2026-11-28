package defpackage;

/* loaded from: classes.dex */
public final class LZ implements Comparable {
    public final float N;

    public static final boolean a(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String b(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.N, ((LZ) obj).N);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LZ) {
            return Float.compare(this.N, ((LZ) obj).N) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.N);
    }

    public final String toString() {
        return b(this.N);
    }
}
