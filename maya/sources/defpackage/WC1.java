package defpackage;

/* loaded from: classes.dex */
public final class WC1 {
    public final String a;
    public final String b;
    public final long c;

    public WC1(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WC1)) {
            return false;
        }
        WC1 wc1 = (WC1) obj;
        return TX2.b(this.a, wc1.a) && TX2.b(this.b, wc1.b) && this.c == wc1.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Past(value=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", at=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
