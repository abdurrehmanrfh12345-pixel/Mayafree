package defpackage;

/* renamed from: it2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4935it2 {
    public final long a;
    public final long b;
    public final String c;

    public C4935it2(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4935it2)) {
            return false;
        }
        C4935it2 c4935it2 = (C4935it2) obj;
        return this.a == c4935it2.a && this.b == c4935it2.b && TX2.b(this.c, c4935it2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", summary=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
