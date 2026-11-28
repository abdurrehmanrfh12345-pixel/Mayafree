package defpackage;

/* loaded from: classes.dex */
public final class OB2 extends PB2 {
    public final String a;
    public final String b;
    public final String c;

    public OB2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OB2)) {
            return false;
        }
        OB2 ob2 = (OB2) obj;
        return TX2.b(this.a, ob2.a) && TX2.b(this.b, ob2.b) && TX2.b(this.c, ob2.c);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(message=");
        sb.append(this.a);
        sb.append(", chat=");
        sb.append(this.b);
        sb.append(", alias=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }

    public /* synthetic */ OB2(String str, int i, String str2) {
        this(str, (i & 2) != 0 ? null : str2, (String) null);
    }
}
