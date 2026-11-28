package defpackage;

/* renamed from: ty2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7706ty2 {
    public final int a;
    public final double b;
    public final double c;
    public final double d;

    public C7706ty2(int i, double d, double d2, double d3) {
        this.a = i;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7706ty2)) {
            return false;
        }
        C7706ty2 c7706ty2 = (C7706ty2) obj;
        return this.a == c7706ty2.a && Double.compare(this.b, c7706ty2.b) == 0 && Double.compare(this.c, c7706ty2.c) == 0 && Double.compare(this.d, c7706ty2.d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, AbstractC8195vw.C(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Band(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? "null" : "HIGH_SHELF" : "PEAK");
        sb.append(", hz=");
        sb.append(this.b);
        sb.append(", db=");
        sb.append(this.c);
        sb.append(", q=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }
}
