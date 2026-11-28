package defpackage;

/* loaded from: classes.dex */
public final class LJ0 {
    public final MJ0 a;
    public final String b;
    public final String c;

    public LJ0(MJ0 mj0, String str, String str2) {
        this.a = mj0;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LJ0)) {
            return false;
        }
        LJ0 lj0 = (LJ0) obj;
        return this.a == lj0.a && TX2.b(this.b, lj0.b) && TX2.b(this.c, lj0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Meta(place=");
        sb.append(this.a);
        sb.append(", workdir=");
        sb.append(this.b);
        sb.append(", command=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
