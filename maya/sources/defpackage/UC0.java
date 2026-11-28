package defpackage;

/* loaded from: classes.dex */
public final class UC0 {
    public final double a;
    public final double b;
    public final double c;

    public UC0(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UC0)) {
            return false;
        }
        UC0 uc0 = (UC0) obj;
        return Double.compare(this.a, uc0.a) == 0 && Double.compare(this.b, uc0.b) == 0 && Double.compare(this.c, uc0.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC2628Zg2.g(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Rules(cplRisePct=" + this.a + ", lowConversionPct=" + this.b + ", leadsDropPct=" + this.c + ")";
    }
}
