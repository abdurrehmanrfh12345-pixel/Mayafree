package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class UB {
    public final boolean a;
    public final List b;

    public UB(List list, boolean z) {
        this.a = z;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UB)) {
            return false;
        }
        UB ub = (UB) obj;
        return this.a == ub.a && TX2.b(this.b, ub.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shortlist(direct=");
        sb.append(this.a);
        sb.append(", shown=");
        return AbstractC5894mj.o(sb, this.b, ")");
    }
}
