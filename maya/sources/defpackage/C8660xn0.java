package defpackage;

/* renamed from: xn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8660xn0 {
    public final String a;
    public final String b;
    public final double c;
    public final double d;
    public final long e;

    public C8660xn0(String str, String str2, double d, double d2, long j) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = d2;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8660xn0)) {
            return false;
        }
        C8660xn0 c8660xn0 = (C8660xn0) obj;
        return TX2.b(this.a, c8660xn0.a) && TX2.b(this.b, c8660xn0.b) && Double.compare(this.c, c8660xn0.c) == 0 && Double.compare(this.d, c8660xn0.d) == 0 && this.e == c8660xn0.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Holding(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", qty=");
        sb.append(this.c);
        sb.append(", avgPrice=");
        sb.append(this.d);
        sb.append(", addedAt=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
