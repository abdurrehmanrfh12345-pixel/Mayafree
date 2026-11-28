package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PR extends R03 {
    public final List b;
    public final List c;

    public PR(ArrayList arrayList, List list) {
        this.b = list;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PR)) {
            return false;
        }
        PR pr = (PR) obj;
        return TX2.b(this.b, pr.b) && TX2.b(this.c, pr.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Parsed(items=" + this.b + ", dropped=" + this.c + ")";
    }
}
