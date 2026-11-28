package defpackage;

/* renamed from: Jm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0987Jm0 {
    public final long a;
    public final long b;
    public final int c;
    public final float d;

    public C0987Jm0(long j, long j2, int i, float f) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0987Jm0)) {
            return false;
        }
        C0987Jm0 c0987Jm0 = (C0987Jm0) obj;
        return this.a == c0987Jm0.a && this.b == c0987Jm0.b && this.c == c0987Jm0.c && Float.compare(this.d, c0987Jm0.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + AbstractC3637di0.i(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heard(fromAt=");
        sb.append(this.a);
        sb.append(", toAt=");
        sb.append(this.b);
        sb.append(", voice=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "UNSURE" : "STRANGER" : "KNOWN" : "OWNER");
        sb.append(", score=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
