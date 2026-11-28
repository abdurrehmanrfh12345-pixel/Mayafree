package defpackage;

/* renamed from: Bz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0206Bz {
    public final KY1 a;
    public final double b;
    public final int c;
    public final int d;

    public C0206Bz(KY1 ky1, double d, int i, int i2) {
        this.a = ky1;
        this.b = d;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0206Bz)) {
            return false;
        }
        C0206Bz c0206Bz = (C0206Bz) obj;
        return TX2.b(this.a, c0206Bz.a) && Double.compare(this.b, c0206Bz.b) == 0 && this.c == c0206Bz.c && this.d == c0206Bz.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + IB0.d(this.c, AbstractC2628Zg2.g(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(shot=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", target=");
        sb.append(this.c);
        sb.append(", pocket=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
