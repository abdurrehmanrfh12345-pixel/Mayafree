package defpackage;

/* renamed from: Uy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2177Uy {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final C1937Sq e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public C2177Uy(int i, String str, String str2, String str3, C1937Sq c1937Sq, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = c1937Sq;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
    }

    public static C2177Uy a(C2177Uy c2177Uy, int i) {
        String str = c2177Uy.b;
        String str2 = c2177Uy.c;
        String str3 = c2177Uy.d;
        C1937Sq c1937Sq = c2177Uy.e;
        boolean z = c2177Uy.f;
        boolean z2 = c2177Uy.g;
        boolean z3 = c2177Uy.h;
        boolean z4 = c2177Uy.i;
        boolean z5 = c2177Uy.j;
        c2177Uy.getClass();
        return new C2177Uy(i, str, str2, str3, c1937Sq, z, z2, z3, z4, z5);
    }

    public final boolean b() {
        return this.f || this.g;
    }

    public final String c() {
        String obj;
        String obj2;
        String str = null;
        String str2 = this.b;
        if (str2 != null && (obj2 = AbstractC1564Pa2.s0(str2).toString()) != null) {
            if (obj2.length() == 0) {
                obj2 = null;
            }
            if (obj2 != null) {
                return obj2;
            }
        }
        String str3 = this.c;
        if (str3 != null && (obj = AbstractC1564Pa2.s0(str3).toString()) != null && obj.length() != 0) {
            str = obj;
        }
        return str == null ? "(no label)" : str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2177Uy)) {
            return false;
        }
        C2177Uy c2177Uy = (C2177Uy) obj;
        return this.a == c2177Uy.a && TX2.b(this.b, c2177Uy.b) && TX2.b(this.c, c2177Uy.c) && TX2.b(this.d, c2177Uy.d) && TX2.b(this.e, c2177Uy.e) && this.f == c2177Uy.f && this.g == c2177Uy.g && this.h == c2177Uy.h && this.i == c2177Uy.i && this.j == c2177Uy.j;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return Boolean.hashCode(this.j) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h((this.e.hashCode() + ((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(handle=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", desc=");
        sb.append(this.c);
        sb.append(", idHint=");
        sb.append(this.d);
        sb.append(", box=");
        sb.append(this.e);
        sb.append(", clickable=");
        sb.append(this.f);
        sb.append(", editable=");
        sb.append(this.g);
        sb.append(", enabled=");
        sb.append(this.h);
        sb.append(", checkable=");
        sb.append(this.i);
        sb.append(", checked=");
        return YK1.c(sb, this.j, ")");
    }
}
