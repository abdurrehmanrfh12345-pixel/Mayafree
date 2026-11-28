package defpackage;

/* renamed from: Vy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2281Vy {
    public final long a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final long f;

    public C2281Vy(long j, double d, double d2, double d3, double d4, long j2) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = d3;
        this.e = d4;
        this.f = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2281Vy)) {
            return false;
        }
        C2281Vy c2281Vy = (C2281Vy) obj;
        return this.a == c2281Vy.a && Double.compare(this.b, c2281Vy.b) == 0 && Double.compare(this.c, c2281Vy.c) == 0 && Double.compare(this.d, c2281Vy.d) == 0 && Double.compare(this.e, c2281Vy.e) == 0 && this.f == c2281Vy.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candle(timeSec=");
        sb.append(this.a);
        sb.append(", open=");
        sb.append(this.b);
        sb.append(", high=");
        sb.append(this.c);
        sb.append(", low=");
        sb.append(this.d);
        sb.append(", close=");
        sb.append(this.e);
        sb.append(", volume=");
        return AbstractC5894mj.h(this.f, ")", sb);
    }
}
