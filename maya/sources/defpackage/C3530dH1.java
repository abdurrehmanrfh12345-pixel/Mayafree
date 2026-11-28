package defpackage;

import java.util.List;

/* renamed from: dH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3530dH1 {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final int f;
    public final double g;
    public final double h;
    public final double i;
    public final List j;

    public C3530dH1(boolean z, int i, int i2, String str, String str2, int i3, double d, double d2, double d3, C5040jJ0 c5040jJ0) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = str2;
        this.f = i3;
        this.g = d;
        this.h = d2;
        this.i = d3;
        this.j = c5040jJ0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3530dH1)) {
            return false;
        }
        C3530dH1 c3530dH1 = (C3530dH1) obj;
        return this.a == c3530dH1.a && this.b == c3530dH1.b && this.c == c3530dH1.c && TX2.b(this.d, c3530dH1.d) && TX2.b(this.e, c3530dH1.e) && this.f == c3530dH1.f && Double.compare(this.g, c3530dH1.g) == 0 && Double.compare(this.h, c3530dH1.h) == 0 && Double.compare(this.i, c3530dH1.i) == 0 && TX2.b(this.j, c3530dH1.j);
    }

    public final int hashCode() {
        return this.j.hashCode() + AbstractC2628Zg2.g(this.i, AbstractC2628Zg2.g(this.h, AbstractC2628Zg2.g(this.g, IB0.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(IB0.d(this.c, IB0.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31), this.d, 31), this.e, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralInfo(enabled=");
        sb.append(this.a);
        sb.append(", percent=");
        sb.append(this.b);
        sb.append(", minPayout=");
        sb.append(this.c);
        sb.append(", code=");
        sb.append(this.d);
        sb.append(", link=");
        sb.append(this.e);
        sb.append(", count=");
        sb.append(this.f);
        sb.append(", pending=");
        sb.append(this.g);
        sb.append(", approved=");
        sb.append(this.h);
        sb.append(", paid=");
        sb.append(this.i);
        sb.append(", recent=");
        return AbstractC5894mj.o(sb, this.j, ")");
    }
}
