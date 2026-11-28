package defpackage;

import java.util.List;

/* renamed from: uD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7765uD {
    public final C5770mE a;
    public final C4808iN1 b;
    public final List c;

    public C7765uD(C5770mE c5770mE, C4808iN1 c4808iN1, List list) {
        this.a = c5770mE;
        this.b = c4808iN1;
        this.c = list;
    }

    public static C7765uD a(C7765uD c7765uD, C5770mE c5770mE, C4808iN1 c4808iN1, int i) {
        if ((i & 1) != 0) {
            c5770mE = c7765uD.a;
        }
        if ((i & 2) != 0) {
            c4808iN1 = c7765uD.b;
        }
        List list = c7765uD.c;
        c7765uD.getClass();
        return new C7765uD(c5770mE, c4808iN1, list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7765uD)) {
            return false;
        }
        C7765uD c7765uD = (C7765uD) obj;
        return TX2.b(this.a, c7765uD.a) && TX2.b(this.b, c7765uD.b) && TX2.b(this.c, c7765uD.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C4808iN1 c4808iN1 = this.b;
        return this.c.hashCode() + ((hashCode + (c4808iN1 == null ? 0 : c4808iN1.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChessData(profile=");
        sb.append(this.a);
        sb.append(", current=");
        sb.append(this.b);
        sb.append(", finished=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }

    public /* synthetic */ C7765uD() {
        this(new C5770mE(), null, H30.N);
    }
}
