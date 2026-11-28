package defpackage;

/* loaded from: classes.dex */
public final class WS0 extends AbstractC2825aT0 {
    public final String a;
    public final long b;
    public final int c;

    public WS0(long j, int i, String str) {
        this.a = str;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WS0)) {
            return false;
        }
        WS0 ws0 = (WS0) obj;
        return TX2.b(this.a, ws0.a) && this.b == ws0.b && this.c == ws0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + YK1.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Joining(game=");
        sb.append(this.a);
        sb.append(", sinceMs=");
        sb.append(this.b);
        sb.append(", size=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
