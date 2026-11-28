package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ED1 {
    public final long a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public ED1(long j, String str, String str2, List list, List list2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ED1)) {
            return false;
        }
        ED1 ed1 = (ED1) obj;
        return this.a == ed1.a && TX2.b(this.b, ed1.b) && TX2.b(this.c, ed1.c) && TX2.b(this.d, ed1.d) && TX2.b(this.e, ed1.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Epoch(builtAt=");
        sb.append(this.a);
        sb.append(", cardHead=");
        sb.append(this.b);
        sb.append(", docsHead=");
        sb.append(this.c);
        sb.append(", docIds=");
        sb.append(this.d);
        sb.append(", baseIds=");
        return AbstractC5894mj.o(sb, this.e, ")");
    }
}
