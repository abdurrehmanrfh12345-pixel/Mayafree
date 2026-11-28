package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class VY extends OJ2 {
    public final String b;
    public final List c;

    public VY(String str, ArrayList arrayList) {
        this.b = str;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VY)) {
            return false;
        }
        VY vy = (VY) obj;
        return TX2.b(this.b, vy.b) && TX2.b(this.c, vy.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "None(query=" + this.b + ", existing=" + this.c + ")";
    }
}
