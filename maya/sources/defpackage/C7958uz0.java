package defpackage;

/* renamed from: uz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7958uz0 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C7958uz0(long j, long j2, String str, String str2, String str3, String str4) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7958uz0)) {
            return false;
        }
        C7958uz0 c7958uz0 = (C7958uz0) obj;
        return this.a == c7958uz0.a && this.b == c7958uz0.b && TX2.b(this.c, c7958uz0.c) && TX2.b(this.d, c7958uz0.d) && TX2.b(this.e, c7958uz0.e) && TX2.b(this.f, c7958uz0.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(id=");
        sb.append(this.a);
        sb.append(", at=");
        sb.append(this.b);
        sb.append(", where=");
        sb.append(this.c);
        sb.append(", who=");
        sb.append(this.d);
        sb.append(", outcome=");
        sb.append(this.e);
        sb.append(", photo=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
