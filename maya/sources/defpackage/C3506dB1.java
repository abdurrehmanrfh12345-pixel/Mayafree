package defpackage;

/* renamed from: dB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3506dB1 {
    public final String a;
    public final double b;
    public final double c;
    public final Double d;

    public C3506dB1(String str, double d, double d2, Double d3) {
        this.a = str;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3506dB1)) {
            return false;
        }
        C3506dB1 c3506dB1 = (C3506dB1) obj;
        return TX2.b(this.a, c3506dB1.a) && Double.compare(this.b, c3506dB1.b) == 0 && Double.compare(this.c, c3506dB1.c) == 0 && TX2.b(this.d, c3506dB1.d);
    }

    public final int hashCode() {
        int g = AbstractC2628Zg2.g(this.c, AbstractC2628Zg2.g(this.b, this.a.hashCode() * 31, 31), 31);
        Double d = this.d;
        return g + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        return "Position(symbol=" + this.a + ", qty=" + this.b + ", avgPrice=" + this.c + ", price=" + this.d + ")";
    }
}
