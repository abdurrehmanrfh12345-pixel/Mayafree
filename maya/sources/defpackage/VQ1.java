package defpackage;

/* loaded from: classes.dex */
public final class VQ1 {
    public final String a;
    public final String b;
    public final String c;

    public VQ1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        boolean p = AbstractC2396Xa2.p(str);
        String str2 = this.b;
        if (p) {
            str = str2;
        }
        sb.append(str);
        String str3 = this.c;
        if (!AbstractC2396Xa2.p(str3)) {
            sb.append(" — ");
            sb.append(str3);
        }
        if (!AbstractC2396Xa2.p(str2)) {
            sb.append(" [");
            sb.append(str2);
            sb.append("]");
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VQ1)) {
            return false;
        }
        VQ1 vq1 = (VQ1) obj;
        return TX2.b(this.a, vq1.a) && TX2.b(this.b, vq1.b) && TX2.b(this.c, vq1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(title=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", snippet=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
