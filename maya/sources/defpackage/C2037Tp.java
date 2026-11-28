package defpackage;

/* renamed from: Tp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2037Tp {
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public C2037Tp(int i, int i2, String str, String str2, String str3, String str4) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2037Tp)) {
            return false;
        }
        C2037Tp c2037Tp = (C2037Tp) obj;
        return this.a == c2037Tp.a && this.b == c2037Tp.b && TX2.b(this.c, c2037Tp.c) && TX2.b(this.d, c2037Tp.d) && TX2.b(this.e, c2037Tp.e) && TX2.b(this.f, c2037Tp.f);
    }

    public final int hashCode() {
        int d = IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
        String str = this.c;
        int hashCode = (d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Editor(inputType=");
        sb.append(this.a);
        sb.append(", imeOptions=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(this.c);
        sb.append(", label=");
        sb.append(this.d);
        sb.append(", fieldName=");
        sb.append(this.e);
        sb.append(", packageName=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
