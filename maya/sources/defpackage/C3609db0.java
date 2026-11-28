package defpackage;

import java.util.List;

/* renamed from: db0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3609db0 {
    public final String a;
    public final String b;
    public final List c;

    public C3609db0(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3609db0)) {
            return false;
        }
        C3609db0 c3609db0 = (C3609db0) obj;
        return TX2.b(this.a, c3609db0.a) && TX2.b(this.b, c3609db0.b) && TX2.b(this.c, c3609db0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finding(question=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", sources=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
