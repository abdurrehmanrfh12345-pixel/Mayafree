package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: hn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4662hn2 {
    public final boolean a;
    public final List b;
    public final int c;

    public C4662hn2(boolean z, ArrayList arrayList, int i) {
        this.a = z;
        this.b = arrayList;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4662hn2)) {
            return false;
        }
        C4662hn2 c4662hn2 = (C4662hn2) obj;
        return this.a == c4662hn2.a && TX2.b(this.b, c4662hn2.b) && this.c == c4662hn2.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC8232w42.d(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FaceLook(ownerSeen=");
        sb.append(this.a);
        sb.append(", names=");
        sb.append(this.b);
        sb.append(", unknown=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
