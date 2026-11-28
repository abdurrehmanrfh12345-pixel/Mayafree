package defpackage;

/* loaded from: classes.dex */
public final class GS1 {
    public final String a;
    public final String b;
    public final long c;

    public GS1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GS1)) {
            return false;
        }
        GS1 gs1 = (GS1) obj;
        return TX2.b(this.a, gs1.a) && TX2.b(this.b, gs1.b) && this.c == gs1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request(sendTo=");
        sb.append(this.a);
        sb.append(", caption=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
