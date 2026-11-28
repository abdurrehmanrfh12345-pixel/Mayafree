package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class L51 implements T51 {
    public final String a;
    public final List b;

    public L51(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L51)) {
            return false;
        }
        L51 l51 = (L51) obj;
        return TX2.b(this.a, l51.a) && TX2.b(this.b, l51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NameTaken(name=" + this.a + ", suggestions=" + this.b + ")";
    }
}
