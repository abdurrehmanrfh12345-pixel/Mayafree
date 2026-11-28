package defpackage;

/* loaded from: classes.dex */
public final class F51 implements T51 {
    public final String a;
    public final String b;
    public final String c;

    public F51(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F51)) {
            return false;
        }
        F51 f51 = (F51) obj;
        return TX2.b(this.a, f51.a) && TX2.b(this.b, f51.b) && TX2.b(this.c, f51.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BadName(name=");
        sb.append(this.a);
        sb.append(", why=");
        sb.append(this.b);
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
