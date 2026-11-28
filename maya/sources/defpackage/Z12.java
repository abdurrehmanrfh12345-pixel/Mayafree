package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class Z12 {
    public final String a;
    public final int b;
    public final List c;
    public final boolean d;

    public Z12(String str, int i, List list, boolean z) {
        this.a = str;
        this.b = i;
        this.c = list;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z12)) {
            return false;
        }
        Z12 z12 = (Z12) obj;
        return TX2.b(this.a, z12.a) && this.b == z12.b && TX2.b(this.c, z12.c) && this.d == z12.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC8232w42.d(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PatternReport(description=");
        sb.append(this.a);
        sb.append(", switched=");
        sb.append(this.b);
        sb.append(", failed=");
        sb.append(this.c);
        sb.append(", stopped=");
        return YK1.c(sb, this.d, ")");
    }
}
