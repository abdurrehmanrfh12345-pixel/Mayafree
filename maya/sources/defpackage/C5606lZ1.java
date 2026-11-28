package defpackage;

/* renamed from: lZ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5606lZ1 {
    public final boolean a;
    public final String b;
    public final int c;
    public final boolean d;
    public final String e;
    public final boolean f;

    public C5606lZ1(int i, int i2, String str, String str2, boolean z, boolean z2, boolean z3) {
        str = (i2 & 2) != 0 ? "" : str;
        i = (i2 & 4) != 0 ? 0 : i;
        z2 = (i2 & 8) != 0 ? false : z2;
        str2 = (i2 & 16) != 0 ? "" : str2;
        z3 = (i2 & 32) != 0 ? false : z3;
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = z2;
        this.e = str2;
        this.f = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5606lZ1)) {
            return false;
        }
        C5606lZ1 c5606lZ1 = (C5606lZ1) obj;
        return this.a == c5606lZ1.a && TX2.b(this.b, c5606lZ1.b) && this.c == c5606lZ1.c && this.d == c5606lZ1.d && TX2.b(this.e, c5606lZ1.e) && this.f == c5606lZ1.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.i(AbstractC2628Zg2.h(IB0.d(this.c, AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31), 31), 31, this.d), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SitemapFacts(reachable=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", urlCount=");
        sb.append(this.c);
        sb.append(", isIndex=");
        sb.append(this.d);
        sb.append(", unreadable=");
        sb.append(this.e);
        sb.append(", truncated=");
        return YK1.c(sb, this.f, ")");
    }
}
