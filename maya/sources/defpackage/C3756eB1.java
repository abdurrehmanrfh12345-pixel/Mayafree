package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: eB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3756eB1 {
    public final double a;
    public final double b;
    public final Double c;
    public final List d;
    public final List e;
    public final double f;

    public C3756eB1(double d, double d2, Double d3, ArrayList arrayList, ArrayList arrayList2, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3756eB1)) {
            return false;
        }
        C3756eB1 c3756eB1 = (C3756eB1) obj;
        return Double.compare(this.a, c3756eB1.a) == 0 && Double.compare(this.b, c3756eB1.b) == 0 && TX2.b(this.c, c3756eB1.c) && TX2.b(this.d, c3756eB1.d) && TX2.b(this.e, c3756eB1.e) && Double.compare(this.f, c3756eB1.f) == 0;
    }

    public final int hashCode() {
        int g = AbstractC2628Zg2.g(this.b, Double.hashCode(this.a) * 31, 31);
        Double d = this.c;
        return Double.hashCode(this.f) + AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, (g + (d == null ? 0 : d.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        return "Totals(investedPriced=" + this.a + ", value=" + this.b + ", pnlPct=" + this.c + ", priced=" + this.d + ", unpriced=" + this.e + ", investedUnpriced=" + this.f + ")";
    }
}
