package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: rC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7013rC1 {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final double e;
    public final String f;
    public final long g;
    public final Long h;
    public final boolean i;

    public C7013rC1(long j, String str, String str2, boolean z, double d, String str3, long j2, Long l, boolean z2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = d;
        this.f = str3;
        this.g = j2;
        this.h = l;
        this.i = z2;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(' ');
        sb.append(this.d ? "≥ " : "≤ ");
        double d = this.e;
        sb.append((Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)));
        String str = this.f;
        if (!AbstractC2396Xa2.p(str)) {
            sb.append(" — ");
            sb.append(str);
        }
        if (this.h != null && !this.i) {
            sb.append(" (fired)");
        }
        return sb.toString();
    }

    public final boolean b() {
        return this.h == null || this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7013rC1)) {
            return false;
        }
        C7013rC1 c7013rC1 = (C7013rC1) obj;
        return this.a == c7013rC1.a && TX2.b(this.b, c7013rC1.b) && TX2.b(this.c, c7013rC1.c) && this.d == c7013rC1.d && Double.compare(this.e, c7013rC1.e) == 0 && TX2.b(this.f, c7013rC1.f) && this.g == c7013rC1.g && TX2.b(this.h, c7013rC1.h) && this.i == c7013rC1.i;
    }

    public final int hashCode() {
        int b = YK1.b(this.g, AbstractC2628Zg2.i(AbstractC2628Zg2.g(this.e, AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), 31), this.f, 31), 31);
        Long l = this.h;
        return Boolean.hashCode(this.i) + ((b + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PriceAlert(id=");
        sb.append(this.a);
        sb.append(", symbol=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", above=");
        sb.append(this.d);
        sb.append(", price=");
        sb.append(this.e);
        sb.append(", note=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.g);
        sb.append(", firedAt=");
        sb.append(this.h);
        sb.append(", repeat=");
        return YK1.c(sb, this.i, ")");
    }
}
