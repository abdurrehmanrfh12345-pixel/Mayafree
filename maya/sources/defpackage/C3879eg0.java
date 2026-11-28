package defpackage;

import java.util.List;

/* renamed from: eg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3879eg0 {
    public final long a;
    public final String b;
    public final List c;

    public C3879eg0(long j, String str, List list) {
        this.a = j;
        this.b = str;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3879eg0)) {
            return false;
        }
        C3879eg0 c3879eg0 = (C3879eg0) obj;
        return this.a == c3879eg0.a && TX2.b(this.b, c3879eg0.b) && TX2.b(this.c, c3879eg0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoEntry(modified=");
        sb.append(this.a);
        sb.append(", sig=");
        sb.append(this.b);
        sb.append(", people=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
