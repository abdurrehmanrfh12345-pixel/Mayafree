package defpackage;

/* loaded from: classes.dex */
public final class HH implements JH {
    public final String a;
    public final String b;

    public HH(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HH)) {
            return false;
        }
        HH hh = (HH) obj;
        return TX2.b(this.a, hh.a) && TX2.b(this.b, hh.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Build(request=");
        sb.append(this.a);
        sb.append(", said=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
