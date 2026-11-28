package defpackage;

/* loaded from: classes.dex */
public final class ER {
    public final String a;
    public final String b;

    public ER(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ER)) {
            return false;
        }
        ER er = (ER) obj;
        return TX2.b(this.a, er.a) && TX2.b(this.b, er.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Prompt(system=");
        sb.append(this.a);
        sb.append(", user=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
