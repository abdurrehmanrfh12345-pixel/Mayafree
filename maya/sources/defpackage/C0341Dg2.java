package defpackage;

import java.util.List;

/* renamed from: Dg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0341Dg2 {
    public final String a;
    public final List b;
    public final long c;

    public C0341Dg2(long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0341Dg2)) {
            return false;
        }
        C0341Dg2 c0341Dg2 = (C0341Dg2) obj;
        return TX2.b(this.a, c0341Dg2.a) && TX2.b(this.b, c0341Dg2.b) && this.c == c0341Dg2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Line(text=");
        sb.append(this.a);
        sb.append(", spans=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
