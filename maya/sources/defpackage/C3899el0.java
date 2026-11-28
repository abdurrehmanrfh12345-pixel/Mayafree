package defpackage;

/* renamed from: el0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3899el0 {
    public final String a;
    public final String b;
    public final NB1 c;
    public final String d;

    public C3899el0(String str, String str2, NB1 nb1, String str3) {
        this.a = str;
        this.b = str2;
        this.c = nb1;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3899el0)) {
            return false;
        }
        C3899el0 c3899el0 = (C3899el0) obj;
        return TX2.b(this.a, c3899el0.a) && TX2.b(this.b, c3899el0.b) && this.c == c3899el0.c && TX2.b(this.d, c3899el0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GzFriend(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", presence=");
        sb.append(this.c);
        sb.append(", status=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
