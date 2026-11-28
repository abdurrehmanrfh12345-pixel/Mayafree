package defpackage;

/* loaded from: classes.dex */
public final class W41 {
    public final String a;
    public final String b;
    public final String c;

    public W41(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W41)) {
            return false;
        }
        W41 w41 = (W41) obj;
        return TX2.b(this.a, w41.a) && TX2.b(this.b, w41.b) && TX2.b(this.c, w41.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Call(action=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", value=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
