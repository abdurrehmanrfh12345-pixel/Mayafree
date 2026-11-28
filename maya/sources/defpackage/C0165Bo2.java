package defpackage;

/* renamed from: Bo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0165Bo2 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    public /* synthetic */ C0165Bo2(double d, double d2, double d3, double d4, double d5) {
        this(d, d2, d3, d4, d5, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0165Bo2)) {
            return false;
        }
        C0165Bo2 c0165Bo2 = (C0165Bo2) obj;
        return Double.compare(this.a, c0165Bo2.a) == 0 && Double.compare(this.b, c0165Bo2.b) == 0 && Double.compare(this.c, c0165Bo2.c) == 0 && Double.compare(this.d, c0165Bo2.d) == 0 && Double.compare(this.e, c0165Bo2.e) == 0 && Double.compare(this.f, c0165Bo2.f) == 0 && Double.compare(this.g, c0165Bo2.g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.g) + AbstractC2628Zg2.g(this.f, AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, Double.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.a + ", a=" + this.b + ", b=" + this.c + ", c=" + this.d + ", d=" + this.e + ", e=" + this.f + ", f=" + this.g + ')';
    }

    public C0165Bo2(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d5 < 0.0d || d5 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d5);
        }
        if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d5 >= 1.0d && d4 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d4 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d2 < 0.0d || d < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
