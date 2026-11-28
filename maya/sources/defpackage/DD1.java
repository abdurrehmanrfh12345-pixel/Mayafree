package defpackage;

/* loaded from: classes.dex */
public final class DD1 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;

    public DD1(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DD1)) {
            return false;
        }
        DD1 dd1 = (DD1) obj;
        return this.a == dd1.a && TX2.b(this.b, dd1.b) && this.c == dd1.c && TX2.b(this.d, dd1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + YK1.b(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocLine(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", addedAt=");
        sb.append(this.c);
        sb.append(", about=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
