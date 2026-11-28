package defpackage;

import java.util.List;

/* renamed from: Lv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1229Lv {
    public final AbstractC4100fY2 a;
    public final List b;
    public final B92 c;

    public C1229Lv(AbstractC4100fY2 abstractC4100fY2, List list, B92 b92) {
        this.a = abstractC4100fY2;
        this.b = list;
        this.c = b92;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1229Lv)) {
            return false;
        }
        C1229Lv c1229Lv = (C1229Lv) obj;
        return TX2.b(this.a, c1229Lv.a) && TX2.b(this.b, c1229Lv.b) && this.c == c1229Lv.c;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
        B92 b92 = this.c;
        return d + (b92 == null ? 0 : b92.hashCode());
    }

    public final String toString() {
        return "CallStep(state=" + this.a + ", effects=" + this.b + ", outcome=" + this.c + ")";
    }

    public /* synthetic */ C1229Lv(AbstractC4100fY2 abstractC4100fY2, List list, int i) {
        this(abstractC4100fY2, (i & 2) != 0 ? H30.N : list, (B92) null);
    }
}
