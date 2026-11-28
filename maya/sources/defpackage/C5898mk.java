package defpackage;

/* renamed from: mk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5898mk {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C5898mk(long j, String str, String str2, String str3, String str4, String str5) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5898mk)) {
            return false;
        }
        C5898mk c5898mk = (C5898mk) obj;
        return this.a == c5898mk.a && TX2.b(this.b, c5898mk.b) && TX2.b(this.c, c5898mk.c) && TX2.b(this.d, c5898mk.d) && TX2.b(this.e, c5898mk.e) && TX2.b(this.f, c5898mk.f);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31);
        String str = this.e;
        return this.f.hashCode() + ((i + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(atMs=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", incoming=");
        sb.append(this.c);
        sb.append(", reply=");
        sb.append(this.d);
        sb.append(", skipped=");
        sb.append(this.e);
        sb.append(", via=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
