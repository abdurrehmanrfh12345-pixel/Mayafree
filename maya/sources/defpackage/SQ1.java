package defpackage;

/* loaded from: classes.dex */
public final class SQ1 {
    public final long a;
    public final T71 b;
    public final long c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    public SQ1(long j, T71 t71, long j2, double d, double d2, double d3, double d4) {
        this.a = j;
        this.b = t71;
        this.c = j2;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SQ1)) {
            return false;
        }
        SQ1 sq1 = (SQ1) obj;
        return this.a == sq1.a && this.b == sq1.b && this.c == sq1.c && Double.compare(this.d, sq1.d) == 0 && Double.compare(this.e, sq1.e) == 0 && Double.compare(this.f, sq1.f) == 0 && Double.compare(this.g, sq1.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + AbstractC2628Zg2.g(this.f, AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.g(this.d, YK1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        return "SearchHit(id=" + this.a + ", kind=" + this.b + ", timeMs=" + this.c + ", score=" + this.d + ", cosine=" + this.e + ", keyword=" + this.f + ", z=" + this.g + ")";
    }
}
