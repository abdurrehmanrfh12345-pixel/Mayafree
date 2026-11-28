package defpackage;

/* loaded from: classes.dex */
public final class XI extends AbstractC2784aJ {
    public final String a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;

    public XI(String str, String str2, String str3, int i, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = z;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XI)) {
            return false;
        }
        XI xi = (XI) obj;
        return TX2.b(this.a, xi.a) && TX2.b(this.b, xi.b) && this.c == xi.c && this.d == xi.d && TX2.b(this.e, xi.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.h(IB0.d(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(repo=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", files=");
        sb.append(this.c);
        sb.append(", created=");
        sb.append(this.d);
        sb.append(", identityNote=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
