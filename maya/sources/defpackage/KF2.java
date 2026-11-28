package defpackage;

/* loaded from: classes.dex */
public final class KF2 {
    public final long a;
    public final long b;
    public final String c;

    public KF2(long j, long j2, String str) {
        this.a = j;
        this.b = j2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KF2)) {
            return false;
        }
        KF2 kf2 = (KF2) obj;
        return this.a == kf2.a && this.b == kf2.b && TX2.b(this.c, kf2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hide(id=");
        sb.append(this.a);
        sb.append(", by=");
        sb.append(this.b);
        sb.append(", why=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
