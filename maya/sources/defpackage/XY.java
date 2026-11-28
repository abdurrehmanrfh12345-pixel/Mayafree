package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class XY extends OJ2 {
    public final String b;
    public final List c;

    public XY(String str, ArrayList arrayList) {
        this.b = str;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XY)) {
            return false;
        }
        XY xy = (XY) obj;
        return TX2.b(this.b, xy.b) && TX2.b(this.c, xy.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "Several(query=" + this.b + ", candidates=" + this.c + ")";
    }
}
