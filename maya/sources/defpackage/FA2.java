package defpackage;

/* loaded from: classes.dex */
public final class FA2 {
    public final M80 a;
    public final String b;
    public final String c;
    public final String d;

    public FA2(M80 m80, String str, String str2, String str3) {
        this.a = m80;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FA2)) {
            return false;
        }
        FA2 fa2 = (FA2) obj;
        return this.a == fa2.a && TX2.b(this.b, fa2.b) && TX2.b(this.c, fa2.c) && TX2.b(this.d, fa2.d);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + AbstractC2628Zg2.i((hashCode + (str == null ? 0 : str.hashCode())) * 31, this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Face(kind=");
        sb.append(this.a);
        sb.append(", personId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", role=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
