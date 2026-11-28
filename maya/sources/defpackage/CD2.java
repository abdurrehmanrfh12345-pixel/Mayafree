package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class CD2 {
    public final ED2 a;
    public final List b;

    public CD2(ED2 ed2, ArrayList arrayList) {
        this.a = ed2;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CD2)) {
            return false;
        }
        CD2 cd2 = (CD2) obj;
        return this.a == cd2.a && TX2.b(this.b, cd2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Work(page=");
        sb.append(this.a);
        sb.append(", evidence=");
        return AbstractC5894mj.o(sb, this.b, ")");
    }
}
