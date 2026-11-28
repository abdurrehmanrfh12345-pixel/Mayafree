package defpackage;

import java.util.List;

/* renamed from: a9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2744a9 {
    public final String a;
    public final String b;
    public final List c;

    public C2744a9(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2744a9)) {
            return false;
        }
        C2744a9 c2744a9 = (C2744a9) obj;
        return TX2.b(this.a, c2744a9.a) && TX2.b(this.b, c2744a9.b) && TX2.b(this.c, c2744a9.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnalysisFinding(angle=");
        sb.append(this.a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", sources=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
