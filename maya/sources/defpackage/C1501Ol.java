package defpackage;

import java.util.List;

/* renamed from: Ol, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1501Ol {
    public final C2300Wc2 a;
    public final List b;

    public C1501Ol(C2300Wc2 c2300Wc2, List list) {
        if (c2300Wc2 == null) {
            throw new NullPointerException("Null surfaceEdge");
        }
        this.a = c2300Wc2;
        if (list == null) {
            throw new NullPointerException("Null outConfigs");
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1501Ol)) {
            return false;
        }
        C1501Ol c1501Ol = (C1501Ol) obj;
        return this.a.equals(c1501Ol.a) && this.b.equals(c1501Ol.b);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{surfaceEdge=");
        sb.append(this.a);
        sb.append(", outConfigs=");
        return AbstractC5894mj.o(sb, this.b, "}");
    }
}
