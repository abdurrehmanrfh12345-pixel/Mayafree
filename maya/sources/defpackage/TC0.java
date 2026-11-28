package defpackage;

/* loaded from: classes.dex */
public final class TC0 {
    public final String a;
    public final String b;

    public TC0(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TC0)) {
            return false;
        }
        TC0 tc0 = (TC0) obj;
        return TX2.b(this.a, tc0.a) && TX2.b(this.b, tc0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Alert(area=");
        sb.append(this.a);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
