package defpackage;

/* loaded from: classes.dex */
public final class P02 {
    public final String a;
    public final String b;

    public P02(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P02)) {
            return false;
        }
        P02 p02 = (P02) obj;
        return TX2.b(this.a, p02.a) && TX2.b(this.b, p02.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Slide(heading=");
        sb.append(this.a);
        sb.append(", body=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
