package defpackage;

/* renamed from: aD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2762aD1 {
    public final String a;
    public final String b;
    public final String c;

    public C2762aD1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2762aD1)) {
            return false;
        }
        C2762aD1 c2762aD1 = (C2762aD1) obj;
        return TX2.b(this.a, c2762aD1.a) && TX2.b(this.b, c2762aD1.b) && TX2.b(this.c, c2762aD1.c);
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(role=");
        sb.append(this.a);
        sb.append(", company=");
        sb.append(this.b);
        sb.append(", dates=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
