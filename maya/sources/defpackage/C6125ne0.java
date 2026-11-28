package defpackage;

/* renamed from: ne0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6125ne0 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C6125ne0(int i, String str, String str2, String str3, String str4, String str5) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6125ne0)) {
            return false;
        }
        C6125ne0 c6125ne0 = (C6125ne0) obj;
        return this.a == c6125ne0.a && TX2.b(this.b, c6125ne0.b) && TX2.b(this.c, c6125ne0.c) && TX2.b(this.d, c6125ne0.d) && TX2.b(this.e, c6125ne0.e) && TX2.b(this.f, c6125ne0.f);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        return hashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Field(index=");
        sb.append(this.a);
        sb.append(", hint=");
        sb.append(this.b);
        sb.append(", label=");
        sb.append(this.c);
        sb.append(", id=");
        sb.append(this.d);
        sb.append(", desc=");
        sb.append(this.e);
        sb.append(", nearby=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
