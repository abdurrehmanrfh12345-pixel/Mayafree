package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class UC1 {
    public final Map a;

    public /* synthetic */ UC1() {
        this(I30.N);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UC1) && TX2.b(this.a, ((UC1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Card(fields=" + this.a + ")";
    }

    public UC1(Map map) {
        this.a = map;
    }
}
