package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class RO0 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final long e;
    public final List f;

    public RO0(String str, String str2, String str3, List list, long j, List list2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = j;
        this.f = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RO0)) {
            return false;
        }
        RO0 ro0 = (RO0) obj;
        return TX2.b(this.a, ro0.a) && TX2.b(this.b, ro0.b) && TX2.b(this.c, ro0.c) && TX2.b(this.d, ro0.d) && this.e == ro0.e && TX2.b(this.f, ro0.f);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return this.f.hashCode() + YK1.b(this.e, AbstractC8232w42.d(this.d, (i + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MacroDraft(name=");
        sb.append(this.a);
        sb.append(", intent=");
        sb.append(this.b);
        sb.append(", paramName=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", startedAt=");
        sb.append(this.e);
        sb.append(", params=");
        return AbstractC5894mj.o(sb, this.f, ")");
    }
}
