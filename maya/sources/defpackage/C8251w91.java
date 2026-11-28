package defpackage;

/* renamed from: w91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8251w91 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;

    public C8251w91(long j, String str, String str2, String str3, String str4, boolean z, int i) {
        j = (i & 1) != 0 ? 0L : j;
        str4 = (i & 16) != 0 ? "" : str4;
        z = (i & 32) != 0 ? false : z;
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8251w91)) {
            return false;
        }
        C8251w91 c8251w91 = (C8251w91) obj;
        return this.a == c8251w91.a && TX2.b(this.b, c8251w91.b) && TX2.b(this.c, c8251w91.c) && TX2.b(this.d, c8251w91.d) && TX2.b(this.e, c8251w91.e) && this.f == c8251w91.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageTemplate(id=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", subject=");
        sb.append(this.e);
        sb.append(", builtIn=");
        return YK1.c(sb, this.f, ")");
    }
}
