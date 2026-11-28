package defpackage;

/* loaded from: classes.dex */
public final class HB1 {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final int e;
    public final int f;

    public HB1(String str, String str2, long j, long j2, int i, int i2) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HB1)) {
            return false;
        }
        HB1 hb1 = (HB1) obj;
        return TX2.b(this.a, hb1.a) && TX2.b(this.b, hb1.b) && this.c == hb1.c && this.d == hb1.d && this.e == hb1.e && this.f == hb1.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + IB0.d(this.e, YK1.b(this.d, YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Offer(prompt=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", atMs=");
        sb.append(this.c);
        sb.append(", turnMark=");
        sb.append(this.d);
        sb.append(", left=");
        sb.append(this.e);
        sb.append(", weekLimit=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
