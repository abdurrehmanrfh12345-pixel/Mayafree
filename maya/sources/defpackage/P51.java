package defpackage;

/* loaded from: classes.dex */
public final class P51 implements T51 {
    public final String a;
    public final String b;

    public P51(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P51)) {
            return false;
        }
        P51 p51 = (P51) obj;
        return TX2.b(this.a, p51.a) && TX2.b(this.b, p51.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(category=");
        sb.append(this.a);
        sb.append(", tellUser=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
