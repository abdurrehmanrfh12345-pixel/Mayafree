package defpackage;

/* loaded from: classes.dex */
public final class K51 implements T51 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public K51(String str, String str2, boolean z, boolean z2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K51)) {
            return false;
        }
        K51 k51 = (K51) obj;
        return TX2.b(this.a, k51.a) && TX2.b(this.b, k51.b) && this.c == k51.c && this.d == k51.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Live(name=");
        sb.append(this.a);
        sb.append(", url=");
        sb.append(this.b);
        sb.append(", created=");
        sb.append(this.c);
        sb.append(", unchanged=");
        return YK1.c(sb, this.d, ")");
    }
}
