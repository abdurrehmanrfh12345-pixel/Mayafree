package defpackage;

/* loaded from: classes.dex */
public final class IF2 extends DU2 {
    public final long a;
    public final String b;

    public IF2(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IF2)) {
            return false;
        }
        IF2 if2 = (IF2) obj;
        return this.a == if2.a && TX2.b(this.b, if2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Merge(targetId=");
        sb.append(this.a);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
