package defpackage;

/* loaded from: classes.dex */
public final class X52 {
    public final String a;
    public final String b;
    public final String c;

    public X52(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X52)) {
            return false;
        }
        X52 x52 = (X52) obj;
        return TX2.b(this.a, x52.a) && TX2.b(this.b, x52.b) && TX2.b(this.c, x52.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Fact(text=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", category=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
