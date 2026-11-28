package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: y32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8728y32 {
    public final boolean a;
    public final boolean b;
    public final A42 c;
    public final List d;
    public final Set e;
    public final long f;
    public final boolean g;
    public final B42 h;
    public final long i;

    public C8728y32(boolean z, boolean z2, A42 a42, List list, Set set, long j, boolean z3, B42 b42, long j2) {
        this.a = z;
        this.b = z2;
        this.c = a42;
        this.d = list;
        this.e = set;
        this.f = j;
        this.g = z3;
        this.h = b42;
        this.i = j2;
    }

    public final boolean a() {
        A42 a42;
        return this.b && (a42 = this.c) != null && !a42.b() && a42.c == 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8728y32)) {
            return false;
        }
        C8728y32 c8728y32 = (C8728y32) obj;
        return this.a == c8728y32.a && this.b == c8728y32.b && TX2.b(this.c, c8728y32.c) && TX2.b(this.d, c8728y32.d) && TX2.b(this.e, c8728y32.e) && this.f == c8728y32.f && this.g == c8728y32.g && TX2.b(this.h, c8728y32.h) && this.i == c8728y32.i;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b);
        A42 a42 = this.c;
        return Long.hashCode(this.i) + ((this.h.hashCode() + AbstractC2628Zg2.h(YK1.b(this.f, (this.e.hashCode() + AbstractC8232w42.d(this.d, (h + (a42 == null ? 0 : a42.hashCode())) * 31, 31)) * 31, 31), 31, this.g)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(loaded=");
        sb.append(this.a);
        sb.append(", hasGame=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", forHim=");
        sb.append(this.e);
        sb.append(", gameId=");
        sb.append(this.f);
        sb.append(", herTurnPending=");
        sb.append(this.g);
        sb.append(", stats=");
        sb.append(this.h);
        sb.append(", version=");
        return AbstractC5894mj.h(this.i, ")", sb);
    }
}
