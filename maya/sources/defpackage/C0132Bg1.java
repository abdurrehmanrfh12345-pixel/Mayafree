package defpackage;

/* renamed from: Bg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132Bg1 {
    public final int a;
    public final String b;
    public final String c;

    public C0132Bg1(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0132Bg1)) {
            return false;
        }
        C0132Bg1 c0132Bg1 = (C0132Bg1) obj;
        return this.a == c0132Bg1.a && TX2.b(this.b, c0132Bg1.b) && TX2.b(this.c, c0132Bg1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Decision(outcome=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "REFUSED" : "RELATED" : "HEARD" : "NOT_HELD");
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", heard=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
