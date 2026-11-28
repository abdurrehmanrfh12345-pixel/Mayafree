package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class NE {
    public final C6633pg0 a;
    public final boolean b;
    public final List c;

    public NE(C6633pg0 c6633pg0, boolean z, ArrayList arrayList) {
        this.a = c6633pg0;
        this.b = z;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NE)) {
            return false;
        }
        NE ne = (NE) obj;
        return TX2.b(this.a, ne.a) && this.b == ne.b && TX2.b(this.c, ne.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(game=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", played=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
