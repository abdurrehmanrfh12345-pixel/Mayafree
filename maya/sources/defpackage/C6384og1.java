package defpackage;

/* renamed from: og1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6384og1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public C6384og1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6384og1)) {
            return false;
        }
        C6384og1 c6384og1 = (C6384og1) obj;
        return TX2.b(this.a, c6384og1.a) && TX2.b(this.b, c6384og1.b) && TX2.b(this.c, c6384og1.c) && this.d == c6384og1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NewsItem(title=");
        sb.append(this.a);
        sb.append(", publisher=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.c);
        sb.append(", publishedSec=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
