package defpackage;

/* renamed from: co, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3409co {
    public final double a;
    public final double b;
    public final double c;

    public C3409co(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3409co)) {
            return false;
        }
        C3409co c3409co = (C3409co) obj;
        return Double.compare(this.a, c3409co.a) == 0 && Double.compare(this.b, c3409co.b) == 0 && Double.compare(this.c, c3409co.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + AbstractC2628Zg2.g(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "Bands(lower=" + this.a + ", mid=" + this.b + ", upper=" + this.c + ")";
    }
}
