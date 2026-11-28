package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class N80 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    public N80(String str, String str2, String str3, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N80)) {
            return false;
        }
        N80 n80 = (N80) obj;
        return TX2.b(this.a, n80.a) && TX2.b(this.b, n80.b) && TX2.b(this.c, n80.c) && TX2.b(this.d, n80.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", role=");
        sb.append(this.c);
        sb.append(", prints=");
        return AbstractC5894mj.o(sb, this.d, ")");
    }
}
