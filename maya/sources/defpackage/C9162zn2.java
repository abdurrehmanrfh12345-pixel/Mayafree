package defpackage;

import java.util.List;

/* renamed from: zn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9162zn2 {
    public final long a;
    public final List b;
    public final int c;

    public C9162zn2(int i, long j, List list) {
        this.a = j;
        this.b = list;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9162zn2)) {
            return false;
        }
        C9162zn2 c9162zn2 = (C9162zn2) obj;
        return this.a == c9162zn2.a && TX2.b(this.b, c9162zn2.b) && this.c == c9162zn2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC8232w42.d(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Touch(at=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
