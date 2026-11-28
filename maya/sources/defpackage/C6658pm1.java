package defpackage;

import java.util.List;

/* renamed from: pm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6658pm1 {
    public final String a;
    public final String b;
    public final List c;

    public C6658pm1(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6658pm1)) {
            return false;
        }
        C6658pm1 c6658pm1 = (C6658pm1) obj;
        return TX2.b(this.a, c6658pm1.a) && TX2.b(this.b, c6658pm1.b) && TX2.b(this.c, c6658pm1.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((hashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Section(title=");
        sb.append(this.a);
        sb.append(", note=");
        sb.append(this.b);
        sb.append(", notices=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
