package defpackage;

/* renamed from: pp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6668pp {
    public final String a;
    public final String b;
    public final int c;

    public C6668pp(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6668pp)) {
            return false;
        }
        C6668pp c6668pp = (C6668pp) obj;
        return TX2.b(this.a, c6668pp.a) && TX2.b(this.b, c6668pp.b) && this.c == c6668pp.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Found(address=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", rssi=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
