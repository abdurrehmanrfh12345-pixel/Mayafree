package defpackage;

/* renamed from: wc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8368wc2 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    public C8368wc2(String str, String str2, String str3, String str4, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = str4;
    }

    public final String a() {
        String str = this.e;
        return AbstractC2396Xa2.u(str, "hold:", false) ? str.substring(5) : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8368wc2)) {
            return false;
        }
        C8368wc2 c8368wc2 = (C8368wc2) obj;
        return TX2.b(this.a, c8368wc2.a) && TX2.b(this.b, c8368wc2.b) && this.c == c8368wc2.c && TX2.b(this.d, c8368wc2.d) && TX2.b(this.e, c8368wc2.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Person(chat=");
        sb.append(this.a);
        sb.append(", note=");
        sb.append(this.b);
        sb.append(", at=");
        sb.append(this.c);
        sb.append(", kind=");
        sb.append(this.d);
        sb.append(", outcome=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
