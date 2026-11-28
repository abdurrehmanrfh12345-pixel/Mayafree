package defpackage;

/* loaded from: classes.dex */
public final class HS1 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;

    public HS1(String str, long j, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HS1)) {
            return false;
        }
        HS1 hs1 = (HS1) obj;
        return TX2.b(this.a, hs1.a) && TX2.b(this.b, hs1.b) && TX2.b(this.c, hs1.c) && this.d == hs1.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shot(path=");
        sb.append(this.a);
        sb.append(", sendTo=");
        sb.append(this.b);
        sb.append(", caption=");
        sb.append(this.c);
        sb.append(", at=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
