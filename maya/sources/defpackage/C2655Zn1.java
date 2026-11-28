package defpackage;

/* renamed from: Zn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2655Zn1 {
    public final String a;
    public final C5756mA1 b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    public C2655Zn1(String str, C5756mA1 c5756mA1, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = c5756mA1;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2655Zn1)) {
            return false;
        }
        C2655Zn1 c2655Zn1 = (C2655Zn1) obj;
        return TX2.b(this.a, c2655Zn1.a) && TX2.b(this.b, c2655Zn1.b) && TX2.b(this.c, c2655Zn1.c) && TX2.b(this.d, c2655Zn1.d) && TX2.b(this.e, c2655Zn1.e) && this.f == c2655Zn1.f;
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, this.c, 31), this.d, 31);
        String str = this.e;
        return Integer.hashCode(this.f) + ((i + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutgoingInvite(invite=");
        sb.append(this.a);
        sb.append(", to=");
        sb.append(this.b);
        sb.append(", game=");
        sb.append(this.c);
        sb.append(", status=");
        sb.append(this.d);
        sb.append(", room=");
        sb.append(this.e);
        sb.append(", expiresInSec=");
        return AbstractC5894mj.m(sb, this.f, ")");
    }
}
