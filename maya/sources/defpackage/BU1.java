package defpackage;

/* loaded from: classes.dex */
public final class BU1 {
    public final String a;
    public final String b;
    public final long c;

    public BU1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BU1)) {
            return false;
        }
        BU1 bu1 = (BU1) obj;
        return TX2.b(this.a, bu1.a) && TX2.b(this.b, bu1.b) && this.c == bu1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(route=");
        sb.append(this.a);
        sb.append(", key=");
        sb.append(this.b);
        sb.append(", id=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
