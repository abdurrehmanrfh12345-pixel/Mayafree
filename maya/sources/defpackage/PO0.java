package defpackage;

/* loaded from: classes.dex */
public final class PO0 {
    public final double a;
    public final Double b;
    public final Double c;

    public PO0(double d, Double d2, Double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PO0)) {
            return false;
        }
        PO0 po0 = (PO0) obj;
        return Double.compare(this.a, po0.a) == 0 && TX2.b(this.b, po0.b) && TX2.b(this.c, po0.c);
    }

    public final int hashCode() {
        int hashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        return hashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "Macd(line=" + this.a + ", signal=" + this.b + ", histogram=" + this.c + ")";
    }
}
