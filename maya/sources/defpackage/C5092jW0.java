package defpackage;

import java.util.List;

/* renamed from: jW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5092jW0 {
    public final List a;
    public final List b;
    public final List c;

    public C5092jW0(List list, List list2, List list3) {
        this.a = list;
        this.b = list2;
        this.c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5092jW0)) {
            return false;
        }
        C5092jW0 c5092jW0 = (C5092jW0) obj;
        return TX2.b(this.a, c5092jW0.a) && TX2.b(this.b, c5092jW0.b) && TX2.b(this.c, c5092jW0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotResult(steps=");
        sb.append(this.a);
        sb.append(", applied=");
        sb.append(this.b);
        sb.append(", unresolved=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
