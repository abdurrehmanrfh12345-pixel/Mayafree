package defpackage;

/* loaded from: classes.dex */
public final class QQ {
    public final String a;
    public final String b;
    public final String c;

    public QQ(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QQ)) {
            return false;
        }
        QQ qq = (QQ) obj;
        return TX2.b(this.a, qq.a) && TX2.b(this.b, qq.b) && TX2.b(this.c, qq.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Hit(name=");
        sb.append(this.a);
        sb.append(", address=");
        sb.append(this.b);
        sb.append(", label=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
