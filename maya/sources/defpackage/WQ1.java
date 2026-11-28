package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class WQ1 {
    public final boolean a;
    public final List b;
    public final List c;
    public final UQ1 d;
    public final double e;
    public final int f;
    public final boolean g;

    public WQ1(boolean z, List list, List list2, UQ1 uq1, double d, int i, boolean z2) {
        this.a = z;
        this.b = list;
        this.c = list2;
        this.d = uq1;
        this.e = d;
        this.f = i;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQ1)) {
            return false;
        }
        WQ1 wq1 = (WQ1) obj;
        return this.a == wq1.a && TX2.b(this.b, wq1.b) && TX2.b(this.c, wq1.c) && this.d == wq1.d && Double.compare(this.e, wq1.e) == 0 && this.f == wq1.f && this.g == wq1.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + IB0.d(this.f, AbstractC2628Zg2.g(this.e, (this.d.hashCode() + AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(found=");
        sb.append(this.a);
        sb.append(", hits=");
        sb.append(this.b);
        sb.append(", nearest=");
        sb.append(this.c);
        sb.append(", mode=");
        sb.append(this.d);
        sb.append(", topZ=");
        sb.append(this.e);
        sb.append(", pending=");
        sb.append(this.f);
        sb.append(", late=");
        return YK1.c(sb, this.g, ")");
    }
}
