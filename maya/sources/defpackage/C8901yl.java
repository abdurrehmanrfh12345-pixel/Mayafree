package defpackage;

/* renamed from: yl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8901yl {
    public final long a;
    public final C2125Ul b;
    public final C4400gl c;

    public C8901yl(long j, C2125Ul c2125Ul, C4400gl c4400gl) {
        this.a = j;
        this.b = c2125Ul;
        this.c = c4400gl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8901yl)) {
            return false;
        }
        C8901yl c8901yl = (C8901yl) obj;
        return this.a == c8901yl.a && this.b.equals(c8901yl.b) && this.c.equals(c8901yl.c);
    }

    public final int hashCode() {
        long j = this.a;
        return ((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
