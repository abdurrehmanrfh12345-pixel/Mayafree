package defpackage;

/* loaded from: classes.dex */
public final class JF2 extends DU2 {
    public final String a;
    public final String b;

    public JF2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JF2)) {
            return false;
        }
        JF2 jf2 = (JF2) obj;
        return TX2.b(this.a, jf2.a) && TX2.b(this.b, jf2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Refuse(code=");
        sb.append(this.a);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
