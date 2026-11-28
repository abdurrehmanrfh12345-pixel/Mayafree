package defpackage;

import java.util.List;

/* renamed from: c51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3231c51 {
    public final String a;
    public final String b;
    public final List c;

    public C3231c51(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3231c51)) {
            return false;
        }
        C3231c51 c3231c51 = (C3231c51) obj;
        return TX2.b(this.a, c3231c51.a) && TX2.b(this.b, c3231c51.b) && TX2.b(this.c, c3231c51.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Page(route=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", words=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
