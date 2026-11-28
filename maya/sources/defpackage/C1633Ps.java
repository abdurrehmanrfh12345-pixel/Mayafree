package defpackage;

/* renamed from: Ps, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1633Ps {
    public final int a;
    public final String b;
    public final boolean c;
    public final long d;

    public C1633Ps(int i, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1633Ps)) {
            return false;
        }
        C1633Ps c1633Ps = (C1633Ps) obj;
        return this.a == c1633Ps.a && TX2.b(this.b, c1633Ps.b) && this.c == c1633Ps.c && this.d == c1633Ps.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bubble(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", mine=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
