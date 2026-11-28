package defpackage;

/* renamed from: yb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8862yb0 {
    public final float a;
    public final float b;
    public final long c;

    public C8862yb0(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8862yb0)) {
            return false;
        }
        C8862yb0 c8862yb0 = (C8862yb0) obj;
        return Float.compare(this.a, c8862yb0.a) == 0 && Float.compare(this.b, c8862yb0.b) == 0 && this.c == c8862yb0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.a + ", distance=" + this.b + ", duration=" + this.c + ')';
    }
}
