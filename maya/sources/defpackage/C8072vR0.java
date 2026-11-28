package defpackage;

import java.util.List;

/* renamed from: vR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8072vR0 {
    public final C6823qR0 a;
    public final boolean b;
    public final boolean c;
    public final String d;
    public final String e;
    public final List f;
    public final boolean g;

    public C8072vR0(C6823qR0 c6823qR0, boolean z, boolean z2, String str, String str2, List list, boolean z3) {
        this.a = c6823qR0;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = str2;
        this.f = list;
        this.g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8072vR0)) {
            return false;
        }
        C8072vR0 c8072vR0 = (C8072vR0) obj;
        return TX2.b(this.a, c8072vR0.a) && this.b == c8072vR0.b && this.c == c8072vR0.c && TX2.b(this.d, c8072vR0.d) && TX2.b(this.e, c8072vR0.e) && TX2.b(this.f, c8072vR0.f) && this.g == c8072vR0.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), this.d, 31), this.e, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarketingOutcome(job=");
        sb.append(this.a);
        sb.append(", success=");
        sb.append(this.b);
        sb.append(", partial=");
        sb.append(this.c);
        sb.append(", message=");
        sb.append(this.d);
        sb.append(", board=");
        sb.append(this.e);
        sb.append(", itemIds=");
        sb.append(this.f);
        sb.append(", deliveredInline=");
        return YK1.c(sb, this.g, ")");
    }
}
