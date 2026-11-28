package defpackage;

/* loaded from: classes.dex */
public final class CI1 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;

    public CI1(long j, long j2, String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CI1)) {
            return false;
        }
        CI1 ci1 = (CI1) obj;
        return TX2.b(this.a, ci1.a) && TX2.b(this.b, ci1.b) && this.c == ci1.c && this.d == ci1.d && TX2.b(this.e, ci1.e) && TX2.b(this.f, ci1.f) && TX2.b(this.g, ci1.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.d, YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Remote(id=");
        sb.append(this.a);
        sb.append(", requestId=");
        sb.append(this.b);
        sb.append(", createdAtMs=");
        sb.append(this.c);
        sb.append(", expiresAtMs=");
        sb.append(this.d);
        sb.append(", aspect=");
        sb.append(this.e);
        sb.append(", mime=");
        sb.append(this.f);
        sb.append(", prompt=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
