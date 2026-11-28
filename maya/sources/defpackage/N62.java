package defpackage;

/* loaded from: classes.dex */
public final class N62 {
    public final boolean a;
    public final String b;
    public final String c;

    public /* synthetic */ N62(String str) {
        this(str, null, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N62)) {
            return false;
        }
        N62 n62 = (N62) obj;
        return this.a == n62.a && TX2.b(this.b, n62.b) && TX2.b(this.c, n62.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SosResult(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }

    public N62(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }
}
