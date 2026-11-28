package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class J51 implements T51 {
    public final int a;
    public final List b;

    public J51(int i, List list) {
        this.a = i;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J51)) {
            return false;
        }
        J51 j51 = (J51) obj;
        return this.a == j51.a && TX2.b(this.b, j51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LimitReached(max=" + this.a + ", sites=" + this.b + ")";
    }
}
