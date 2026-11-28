package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class GF2 {
    public final String a;
    public final String b;
    public final List c;

    public GF2(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GF2)) {
            return false;
        }
        GF2 gf2 = (GF2) obj;
        return TX2.b(this.a, gf2.a) && TX2.b(this.b, gf2.b) && TX2.b(this.c, gf2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Attr(subject=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", value=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
