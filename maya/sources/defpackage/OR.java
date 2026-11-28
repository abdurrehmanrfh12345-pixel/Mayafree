package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class OR {
    public final EnumC7821uR a;
    public final DR b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final List k;
    public final List l;

    public OR(EnumC7821uR enumC7821uR, DR dr, String str, int i, String str2, String str3, String str4, List list, String str5, String str6, List list2, List list3) {
        this.a = enumC7821uR;
        this.b = dr;
        this.c = str;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = list;
        this.i = str5;
        this.j = str6;
        this.k = list2;
        this.l = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OR)) {
            return false;
        }
        OR or = (OR) obj;
        return this.a == or.a && this.b == or.b && TX2.b(this.c, or.c) && this.d == or.d && TX2.b(this.e, or.e) && TX2.b(this.f, or.f) && TX2.b(this.g, or.g) && TX2.b(this.h, or.h) && TX2.b(this.i, or.i) && TX2.b(this.j, or.j) && TX2.b(this.k, or.k) && TX2.b(this.l, or.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + AbstractC8232w42.d(this.k, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.h, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.d, AbstractC2628Zg2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), 31), this.e, 31), this.f, 31), this.g, 31), 31), this.i, 31), this.j, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParsedItem(kind=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", pillar=");
        sb.append(this.c);
        sb.append(", day=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", hook=");
        sb.append(this.f);
        sb.append(", caption=");
        sb.append(this.g);
        sb.append(", hashtags=");
        sb.append(this.h);
        sb.append(", cta=");
        sb.append(this.i);
        sb.append(", body=");
        sb.append(this.j);
        sb.append(", slides=");
        sb.append(this.k);
        sb.append(", scenes=");
        return AbstractC5894mj.o(sb, this.l, ")");
    }
}
