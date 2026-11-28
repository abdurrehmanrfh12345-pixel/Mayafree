package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class EP1 {
    public final String a;
    public final List b;
    public final List c;

    public EP1(String str, List list, List list2) {
        this.a = str;
        this.b = list;
        this.c = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EP1)) {
            return false;
        }
        EP1 ep1 = (EP1) obj;
        return TX2.b(this.a, ep1.a) && TX2.b(this.b, ep1.b) && TX2.b(this.c, ep1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(title=");
        sb.append(this.a);
        sb.append(", outline=");
        sb.append(this.b);
        sb.append(", queries=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
