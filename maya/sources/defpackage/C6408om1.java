package defpackage;

import java.util.List;

/* renamed from: om1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6408om1 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;
    public final List f;

    public C6408om1(String str, String str2, String str3, List list, List list2, List list3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
        this.f = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6408om1)) {
            return false;
        }
        C6408om1 c6408om1 = (C6408om1) obj;
        return TX2.b(this.a, c6408om1.a) && TX2.b(this.b, c6408om1.b) && TX2.b(this.c, c6408om1.c) && TX2.b(this.d, c6408om1.d) && TX2.b(this.e, c6408om1.e) && TX2.b(this.f, c6408om1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Notice(name=");
        sb.append(this.a);
        sb.append(", credit=");
        sb.append(this.b);
        sb.append(", licence=");
        sb.append(this.c);
        sb.append(", notes=");
        sb.append(this.d);
        sb.append(", links=");
        sb.append(this.e);
        sb.append(", texts=");
        return AbstractC5894mj.o(sb, this.f, ")");
    }
}
