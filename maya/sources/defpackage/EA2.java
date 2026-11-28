package defpackage;

/* loaded from: classes.dex */
public final class EA2 {
    public final long a;
    public final String b;

    public EA2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EA2)) {
            return false;
        }
        EA2 ea2 = (EA2) obj;
        return this.a == ea2.a && TX2.b(this.b, ea2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Came(at=");
        sb.append(this.a);
        sb.append(", who=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
