package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: aO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2805aO0 {
    public final C8060vO0 a;
    public final boolean b;
    public final List c;

    public C2805aO0(C8060vO0 c8060vO0, boolean z, ArrayList arrayList) {
        this.a = c8060vO0;
        this.b = z;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2805aO0)) {
            return false;
        }
        C2805aO0 c2805aO0 = (C2805aO0) obj;
        return TX2.b(this.a, c2805aO0.a) && this.b == c2805aO0.b && TX2.b(this.c, c2805aO0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Replayed(state=");
        sb.append(this.a);
        sb.append(", ok=");
        sb.append(this.b);
        sb.append(", played=");
        return AbstractC5894mj.o(sb, this.c, ")");
    }
}
