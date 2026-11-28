package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class D71 {
    public final String a;
    public final List b;

    public D71(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D71)) {
            return false;
        }
        D71 d71 = (D71) obj;
        return TX2.b(this.a, d71.a) && TX2.b(this.b, d71.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Rendered(text=" + this.a + ", included=" + this.b + ")";
    }
}
