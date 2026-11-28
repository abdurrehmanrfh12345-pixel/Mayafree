package defpackage;

/* loaded from: classes.dex */
public final class MR {
    public final EnumC7821uR a;
    public final DR b;
    public final String c;

    public MR(EnumC7821uR enumC7821uR, DR dr, String str) {
        this.a = enumC7821uR;
        this.b = dr;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MR)) {
            return false;
        }
        MR mr = (MR) obj;
        return this.a == mr.a && this.b == mr.b && TX2.b(this.c, mr.c);
    }

    public final int hashCode() {
        EnumC7821uR enumC7821uR = this.a;
        return this.c.hashCode() + ((this.b.hashCode() + ((enumC7821uR == null ? 0 : enumC7821uR.hashCode()) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Defaults(kind=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", pillar=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
