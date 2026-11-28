package defpackage;

/* renamed from: Ne, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1369Ne {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;

    public C1369Ne(String str, String str2, String str3, String str4, long j, boolean z, boolean z2, boolean z3, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369Ne)) {
            return false;
        }
        C1369Ne c1369Ne = (C1369Ne) obj;
        return TX2.b(this.a, c1369Ne.a) && TX2.b(this.b, c1369Ne.b) && TX2.b(this.c, c1369Ne.c) && TX2.b(this.d, c1369Ne.d) && this.e == c1369Ne.e && this.f == c1369Ne.f && this.g == c1369Ne.g && this.h == c1369Ne.h && TX2.b(this.i, c1369Ne.i);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31), 31, this.f), 31, this.g), 31, this.h);
        String str = this.i;
        return h + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(pkg=");
        sb.append(this.a);
        sb.append(", app=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", text=");
        sb.append(this.d);
        sb.append(", atMs=");
        sb.append(this.e);
        sb.append(", ongoing=");
        sb.append(this.f);
        sb.append(", groupSummary=");
        sb.append(this.g);
        sb.append(", silent=");
        sb.append(this.h);
        sb.append(", category=");
        return AbstractC6454oy.g(sb, this.i, ")");
    }
}
