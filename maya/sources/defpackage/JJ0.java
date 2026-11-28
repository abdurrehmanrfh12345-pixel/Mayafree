package defpackage;

/* loaded from: classes.dex */
public final class JJ0 {
    public final String a;
    public final MJ0 b;
    public final String c;
    public final String d;
    public final boolean e;

    public JJ0(String str, MJ0 mj0, String str2, String str3, boolean z) {
        this.a = str;
        this.b = mj0;
        this.c = str2;
        this.d = str3;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JJ0)) {
            return false;
        }
        JJ0 jj0 = (JJ0) obj;
        return TX2.b(this.a, jj0.a) && this.b == jj0.b && TX2.b(this.c, jj0.c) && TX2.b(this.d, jj0.d) && this.e == jj0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Begin(token=");
        sb.append(this.a);
        sb.append(", place=");
        sb.append(this.b);
        sb.append(", workdir=");
        sb.append(this.c);
        sb.append(", command=");
        sb.append(this.d);
        sb.append(", cut=");
        return YK1.c(sb, this.e, ")");
    }
}
