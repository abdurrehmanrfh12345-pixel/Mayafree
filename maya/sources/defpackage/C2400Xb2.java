package defpackage;

/* renamed from: Xb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2400Xb2 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final String g;

    public C2400Xb2(long j, long j2, String str, String str2, boolean z, String str3, String str4) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2400Xb2)) {
            return false;
        }
        C2400Xb2 c2400Xb2 = (C2400Xb2) obj;
        return this.a == c2400Xb2.a && this.b == c2400Xb2.b && TX2.b(this.c, c2400Xb2.c) && TX2.b(this.d, c2400Xb2.d) && this.e == c2400Xb2.e && TX2.b(this.f, c2400Xb2.f) && TX2.b(this.g, c2400Xb2.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), 31, this.e), this.f, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SupportEntry(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", chat=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", owner=");
        sb.append(this.e);
        sb.append(", note=");
        sb.append(this.f);
        sb.append(", outcome=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
