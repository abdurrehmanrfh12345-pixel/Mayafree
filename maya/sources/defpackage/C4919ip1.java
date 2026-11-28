package defpackage;

/* renamed from: ip1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4919ip1 {
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final long e;

    public C4919ip1(long j, long j2, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = str3;
        this.e = j2;
    }

    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4919ip1)) {
            return false;
        }
        C4919ip1 c4919ip1 = (C4919ip1) obj;
        return TX2.b(this.a, c4919ip1.a) && TX2.b(this.b, c4919ip1.b) && this.c == c4919ip1.c && TX2.b(this.d, c4919ip1.d) && this.e == c4919ip1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC2628Zg2.i(YK1.b(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PackFile(role=");
        sb.append(this.a);
        sb.append(", file=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", sha256=");
        sb.append(this.d);
        sb.append(", plainSize=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
