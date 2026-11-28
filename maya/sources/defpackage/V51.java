package defpackage;

/* loaded from: classes.dex */
public final class V51 {
    public final boolean a;
    public final String b;
    public final String c;

    public V51(String str, String str2, boolean z) {
        this.a = z;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V51)) {
            return false;
        }
        V51 v51 = (V51) obj;
        return this.a == v51.a && TX2.b(this.b, v51.b) && TX2.b(this.c, v51.c);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
        String str = this.c;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Said(ok=");
        sb.append(this.a);
        sb.append(", message=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
