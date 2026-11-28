package defpackage;

/* renamed from: gu0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4437gu0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public C4437gu0(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4437gu0)) {
            return false;
        }
        C4437gu0 c4437gu0 = (C4437gu0) obj;
        return TX2.b(this.a, c4437gu0.a) && TX2.b(this.b, c4437gu0.b) && TX2.b(this.c, c4437gu0.c) && TX2.b(this.d, c4437gu0.d) && TX2.b(this.e, c4437gu0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Preset(label=");
        sb.append(this.a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", baseUrl=");
        sb.append(this.c);
        sb.append(", model=");
        sb.append(this.d);
        sb.append(", note=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
