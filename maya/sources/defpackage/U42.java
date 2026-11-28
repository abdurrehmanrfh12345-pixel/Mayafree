package defpackage;

import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class U42 {
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final Long h;
    public final Long i;
    public final List j;
    public final long k;

    public U42(String str, String str2, String str3, double d, Double d2, Double d3, Double d4, Long l, Long l2, C5040jJ0 c5040jJ0, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = d4;
        this.h = l;
        this.i = l2;
        this.j = c5040jJ0;
        this.k = j;
    }

    public final Double a() {
        Double d = this.e;
        if (d == null) {
            return null;
        }
        double doubleValue = d.doubleValue();
        if (doubleValue == 0.0d) {
            return null;
        }
        return Double.valueOf(((this.d - doubleValue) / doubleValue) * 100.0d);
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        String str = this.b;
        boolean p = AbstractC2396Xa2.p(str);
        String str2 = this.a;
        if (p) {
            str = str2;
        }
        AbstractC3637di0.o(sb, str, " (", str2, "): ");
        double d = this.d;
        String str3 = "?";
        sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        sb.append(' ');
        String str4 = this.c;
        if (AbstractC2396Xa2.p(str4)) {
            str4 = "";
        }
        sb.append(str4);
        sb.append(' ');
        Double a = a();
        if (a != null) {
            double doubleValue = a.doubleValue();
            sb.append(doubleValue >= 0.0d ? "+" : "");
            if (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue)) {
                str3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(doubleValue)}, 1));
            }
            sb.append(str3);
            sb.append("% today");
        }
        long currentTimeMillis = System.currentTimeMillis();
        ZoneId zoneId = RP0.a;
        int C = AbstractC8195vw.C(RP0.a(str2, this.i, currentTimeMillis));
        if (C == 1) {
            sb.append(" — market closed, this is the last close");
        } else if (C == 2) {
            sb.append(" — feed hasn't updated (likely a market holiday)");
        }
        return AbstractC1564Pa2.s0(AbstractC2396Xa2.s(sb.toString(), "  ", " ", false)).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U42)) {
            return false;
        }
        U42 u42 = (U42) obj;
        return TX2.b(this.a, u42.a) && TX2.b(this.b, u42.b) && TX2.b(this.c, u42.c) && Double.compare(this.d, u42.d) == 0 && TX2.b(this.e, u42.e) && TX2.b(this.f, u42.f) && TX2.b(this.g, u42.g) && TX2.b(this.h, u42.h) && TX2.b(this.i, u42.i) && TX2.b(this.j, u42.j) && this.k == u42.k;
    }

    public final int hashCode() {
        int g = AbstractC2628Zg2.g(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31);
        Double d = this.e;
        int hashCode = (g + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        int hashCode2 = (hashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.g;
        int hashCode3 = (hashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Long l = this.h;
        int hashCode4 = (hashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.i;
        return Long.hashCode(this.k) + AbstractC8232w42.d(this.j, (hashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(symbol=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", currency=");
        sb.append(this.c);
        sb.append(", price=");
        sb.append(this.d);
        sb.append(", prevClose=");
        sb.append(this.e);
        sb.append(", high52=");
        sb.append(this.f);
        sb.append(", low52=");
        sb.append(this.g);
        sb.append(", volume=");
        sb.append(this.h);
        sb.append(", asOfSec=");
        sb.append(this.i);
        sb.append(", candles=");
        sb.append(this.j);
        sb.append(", fetchedAt=");
        return AbstractC5894mj.h(this.k, ")", sb);
    }
}
