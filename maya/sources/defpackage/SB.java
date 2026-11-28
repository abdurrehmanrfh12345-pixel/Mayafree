package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class SB {
    public final List a;
    public final int b;
    public final String c;

    public SB(int i, String str, List list) {
        this.a = list;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SB)) {
            return false;
        }
        SB sb = (SB) obj;
        return TX2.b(this.a, sb.a) && this.b == sb.b && TX2.b(this.c, sb.c);
    }

    public final int hashCode() {
        int i = AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CatalogLoad(skills=");
        sb.append(this.a);
        sb.append(", origin=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "NONE" : "BUNDLED" : "CACHED" : "LIVE");
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
