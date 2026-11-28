package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class IL1 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final List d;

    public IL1(boolean z, boolean z2, boolean z3, List list) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IL1)) {
            return false;
        }
        IL1 il1 = (IL1) obj;
        return this.a == il1.a && this.b == il1.b && this.c == il1.c && TX2.b(this.d, il1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RobotsFacts(reachable=");
        sb.append(this.a);
        sb.append(", blocksAll=");
        sb.append(this.b);
        sb.append(", blocksPage=");
        sb.append(this.c);
        sb.append(", sitemaps=");
        return AbstractC5894mj.o(sb, this.d, ")");
    }
}
