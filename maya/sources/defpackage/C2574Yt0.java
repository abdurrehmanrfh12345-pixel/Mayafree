package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Yt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2574Yt0 {
    public final List a;
    public final List b;
    public final List c;

    public C2574Yt0(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2574Yt0)) {
            return false;
        }
        C2574Yt0 c2574Yt0 = (C2574Yt0) obj;
        return TX2.b(this.a, c2574Yt0.a) && TX2.b(this.b, c2574Yt0.b) && TX2.b(this.c, c2574Yt0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(fetch=");
        sb.append(this.a);
        sb.append(", repost=");
        sb.append(this.b);
        sb.append(", drop=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
