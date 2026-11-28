package defpackage;

/* renamed from: Ay2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0101Ay2 {
    public final long a;
    public final String b;
    public final String c;

    public C0101Ay2(long j, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0101Ay2)) {
            return false;
        }
        C0101Ay2 c0101Ay2 = (C0101Ay2) obj;
        return this.a == c0101Ay2.a && TX2.b(this.b, c0101Ay2.b) && TX2.b(this.c, c0101Ay2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(contactId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", jid=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
