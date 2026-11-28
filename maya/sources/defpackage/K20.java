package defpackage;

/* loaded from: classes.dex */
public final class K20 {
    public final String a;
    public final int b;
    public final String c;

    public K20(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K20)) {
            return false;
        }
        K20 k20 = (K20) obj;
        return TX2.b(this.a, k20.a) && this.b == k20.b && TX2.b(this.c, k20.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Smtp(host=");
        sb.append(this.a);
        sb.append(", port=");
        sb.append(this.b);
        sb.append(", setupHint=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
