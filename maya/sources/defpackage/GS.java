package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class GS {
    public final List a;
    public final List b;
    public final String c;

    public GS(String str, List list, List list2) {
        this.a = list;
        this.b = list2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GS)) {
            return false;
        }
        GS gs = (GS) obj;
        return TX2.b(this.a, gs.a) && TX2.b(this.b, gs.b) && TX2.b(this.c, gs.c);
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Proposal(facts=");
        sb.append(this.a);
        sb.append(", card=");
        sb.append(this.b);
        sb.append(", summary=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
