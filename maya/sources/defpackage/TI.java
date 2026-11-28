package defpackage;

/* loaded from: classes.dex */
public final class TI {
    public final String a;
    public final String b;

    public TI(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TI)) {
            return false;
        }
        TI ti = (TI) obj;
        return TX2.b(this.a, ti.a) && TX2.b(this.b, ti.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Identity(name=");
        sb.append(this.a);
        sb.append(", email=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
