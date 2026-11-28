package defpackage;

/* renamed from: d62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3487d62 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public C3487d62(long j, long j2, String str, String str2, String str3, String str4, String str5) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3487d62)) {
            return false;
        }
        C3487d62 c3487d62 = (C3487d62) obj;
        return this.a == c3487d62.a && this.b == c3487d62.b && TX2.b(this.c, c3487d62.c) && TX2.b(this.d, c3487d62.d) && TX2.b(this.e, c3487d62.e) && TX2.b(this.f, c3487d62.f) && TX2.b(this.g, c3487d62.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Pending(id=");
        sb.append(this.a);
        sb.append(", dueAt=");
        sb.append(this.b);
        sb.append(", platform=");
        sb.append(this.c);
        sb.append(", destination=");
        sb.append(this.d);
        sb.append(", imageUri=");
        sb.append(this.e);
        sb.append(", prompt=");
        sb.append(this.f);
        sb.append(", caption=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
