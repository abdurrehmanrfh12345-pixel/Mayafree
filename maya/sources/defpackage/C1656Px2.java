package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Px2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1656Px2 {
    public final List a;
    public final List b;
    public final List c;

    public C1656Px2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1656Px2)) {
            return false;
        }
        C1656Px2 c1656Px2 = (C1656Px2) obj;
        return TX2.b(this.a, c1656Px2.a) && TX2.b(this.b, c1656Px2.b) && TX2.b(this.c, c1656Px2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(ids=");
        sb.append(this.a);
        sb.append(", descriptions=");
        sb.append(this.b);
        sb.append(", texts=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
