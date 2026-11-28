package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class VC1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final List f;

    public VC1(String str, String str2, String str3, String str4, long j, List list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = list;
    }

    public static VC1 a(VC1 vc1, long j, List list, int i) {
        if ((i & 16) != 0) {
            j = vc1.e;
        }
        long j2 = j;
        if ((i & 32) != 0) {
            list = vc1.f;
        }
        return new VC1(vc1.a, vc1.b, vc1.c, vc1.d, j2, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VC1)) {
            return false;
        }
        VC1 vc1 = (VC1) obj;
        return TX2.b(this.a, vc1.a) && TX2.b(this.b, vc1.b) && TX2.b(this.c, vc1.c) && TX2.b(this.d, vc1.d) && this.e == vc1.e && TX2.b(this.f, vc1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + YK1.b(this.e, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(key=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.c);
        sb.append(", sourceRef=");
        sb.append(this.d);
        sb.append(", at=");
        sb.append(this.e);
        sb.append(", history=");
        return AbstractC5894mj.o(sb, this.f, ")");
    }
}
