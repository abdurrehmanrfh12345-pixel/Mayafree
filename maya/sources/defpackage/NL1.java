package defpackage;

/* loaded from: classes.dex */
public final class NL1 {
    public final String a;
    public final int b;
    public final String c;
    public final String d;
    public final long e;

    public NL1(int i, long j, String str, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NL1)) {
            return false;
        }
        NL1 nl1 = (NL1) obj;
        return TX2.b(this.a, nl1.a) && this.b == nl1.b && TX2.b(this.c, nl1.c) && TX2.b(this.d, nl1.d) && this.e == nl1.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomLine(room=");
        sb.append(this.a);
        sb.append(", kind=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "TEXT" : "QUICK" : "REACT");
        sb.append(", from=");
        sb.append(this.c);
        sb.append(", body=");
        sb.append(this.d);
        sb.append(", ts=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
