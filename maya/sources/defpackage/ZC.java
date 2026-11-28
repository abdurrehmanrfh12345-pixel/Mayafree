package defpackage;

/* loaded from: classes.dex */
public final class ZC {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public ZC(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZC)) {
            return false;
        }
        ZC zc = (ZC) obj;
        return TX2.b(this.a, zc.a) && TX2.b(this.b, zc.b) && TX2.b(this.c, zc.c) && TX2.b(this.d, zc.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", arguments=");
        sb.append(this.c);
        sb.append(", extra=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
