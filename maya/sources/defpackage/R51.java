package defpackage;

/* loaded from: classes.dex */
public final class R51 implements T51 {
    public final String a;
    public final String b;

    public R51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R51)) {
            return false;
        }
        R51 r51 = (R51) obj;
        return TX2.b(this.a, r51.a) && TX2.b(this.b, r51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SiteSuspended(name=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
