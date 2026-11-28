package defpackage;

/* loaded from: classes.dex */
public final class NC0 {
    public final XC0 a;
    public final double b;
    public final long c;
    public final long d;
    public final boolean e;

    public NC0(XC0 xc0, double d, long j, long j2, boolean z) {
        this.a = xc0;
        this.b = d;
        this.c = j;
        this.d = j2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NC0)) {
            return false;
        }
        NC0 nc0 = (NC0) obj;
        return this.a == nc0.a && Double.compare(this.b, nc0.b) == 0 && this.c == nc0.c && this.d == nc0.d && this.e == nc0.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + YK1.b(this.d, YK1.b(this.c, AbstractC2628Zg2.g(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(metric=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", periodStart=");
        sb.append(this.c);
        sb.append(", periodEnd=");
        sb.append(this.d);
        sb.append(", datedInFile=");
        return YK1.c(sb, this.e, ")");
    }
}
