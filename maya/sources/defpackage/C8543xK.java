package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8543xK {
    public final List a;
    public final List b;
    public final List c;

    public C8543xK(List list, ArrayList arrayList, List list2) {
        this.a = list;
        this.b = arrayList;
        this.c = list2;
    }

    public final List a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8543xK)) {
            return false;
        }
        C8543xK c8543xK = (C8543xK) obj;
        return TX2.b(this.a, c8543xK.a) && TX2.b(this.b, c8543xK.b) && TX2.b(this.c, c8543xK.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Applied(written=");
        sb.append(this.a);
        sb.append(", failed=");
        sb.append(this.b);
        sb.append(", repaired=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
