package defpackage;

import java.util.ArrayList;

/* renamed from: ei2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3889ei2 {
    public final String a;
    public final long b;
    public final String c;

    public C3889ei2(String str, long j, String str2) {
        this.a = str;
        this.b = j;
        this.c = str2;
    }

    public final ArrayList a() {
        String str = this.c;
        return AbstractC6140ni.v(new C1727Qp1[]{str != null ? new C1727Qp1(EnumC4140fi2.N, str) : null, new C1727Qp1(EnumC4140fi2.O, this.a)});
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3889ei2)) {
            return false;
        }
        C3889ei2 c3889ei2 = (C3889ei2) obj;
        return TX2.b(this.a, c3889ei2.a) && this.b == c3889ei2.b && TX2.b(this.c, c3889ei2.c);
    }

    public final int hashCode() {
        int b = YK1.b(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return b + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Asset(url=");
        sb.append(this.a);
        sb.append(", size=");
        sb.append(this.b);
        sb.append(", apiUrl=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
