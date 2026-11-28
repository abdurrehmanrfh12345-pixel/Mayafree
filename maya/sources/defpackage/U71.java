package defpackage;

/* loaded from: classes.dex */
public final class U71 extends AbstractC1675Qc1 {
    public final String b;
    public final boolean c;
    public final String d;

    public U71(String str, String str2, boolean z) {
        this.b = str;
        this.c = z;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U71)) {
            return false;
        }
        U71 u71 = (U71) obj;
        return TX2.b(this.b, u71.b) && this.c == u71.c && TX2.b(this.d, u71.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.h(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Blocked(reason=");
        sb.append(this.b);
        sb.append(", credential=");
        sb.append(this.c);
        sb.append(", code=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }

    public /* synthetic */ U71(String str, boolean z) {
        this(str, "", z);
    }
}
