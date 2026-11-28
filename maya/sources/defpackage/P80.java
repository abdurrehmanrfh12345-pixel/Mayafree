package defpackage;

/* loaded from: classes.dex */
public final class P80 {
    public final String a;
    public final long b;
    public final String c;

    public P80(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P80)) {
            return false;
        }
        P80 p80 = (P80) obj;
        return TX2.b(this.a, p80.a) && this.b == p80.b && TX2.b(this.c, p80.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pin(name=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", sha256=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
