package defpackage;

/* loaded from: classes.dex */
public final class DD2 {
    public final ED2 a;
    public final String b;
    public final long c;

    public DD2(ED2 ed2, String str, long j) {
        this.a = ed2;
        this.b = str;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DD2)) {
            return false;
        }
        DD2 dd2 = (DD2) obj;
        return this.a == dd2.a && TX2.b(this.b, dd2.b) && this.c == dd2.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(page=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", updatedAt=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
