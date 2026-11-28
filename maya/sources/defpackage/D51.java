package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class D51 {
    public final Map a;
    public final List b;

    public D51(LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.a = linkedHashMap;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D51)) {
            return false;
        }
        D51 d51 = (D51) obj;
        return TX2.b(this.a, d51.a) && TX2.b(this.b, d51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Hostable(files=" + this.a + ", left=" + this.b + ")";
    }
}
