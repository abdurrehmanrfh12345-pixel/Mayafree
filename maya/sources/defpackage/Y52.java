package defpackage;

/* loaded from: classes.dex */
public final class Y52 {
    public final String a;
    public final String b;

    public Y52(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Y52)) {
            return false;
        }
        Y52 y52 = (Y52) obj;
        return TX2.b(this.a, y52.a) && TX2.b(this.b, y52.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Theme(key=");
        sb.append(this.a);
        sb.append(", angle=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
