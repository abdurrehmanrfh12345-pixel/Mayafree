package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class OX1 {
    public final NX1 a;
    public final String b;
    public final String c;
    public final List d;
    public final boolean e;
    public final boolean f;

    public OX1(NX1 nx1, String str, String str2, List list, boolean z, boolean z2, int i) {
        z = (i & 16) != 0 ? false : z;
        z2 = (i & 32) != 0 ? false : z2;
        this.a = nx1;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OX1)) {
            return false;
        }
        OX1 ox1 = (OX1) obj;
        return this.a == ox1.a && TX2.b(this.b, ox1.b) && TX2.b(this.c, ox1.c) && TX2.b(this.d, ox1.d) && this.e == ox1.e && this.f == ox1.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + AbstractC2628Zg2.h(AbstractC8232w42.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(grant=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", why=");
        sb.append(this.c);
        sb.append(", permissions=");
        sb.append(this.d);
        sb.append(", required=");
        sb.append(this.e);
        sb.append(", anyOf=");
        return YK1.c(sb, this.f, ")");
    }
}
