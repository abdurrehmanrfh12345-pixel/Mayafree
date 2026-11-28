package defpackage;

/* loaded from: classes.dex */
public final class W8 {
    public final long a;
    public final long b;
    public final int c;
    public final boolean d;
    public final String e;

    public W8(int i, long j, long j2, String str, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = z;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W8)) {
            return false;
        }
        W8 w8 = (W8) obj;
        return this.a == w8.a && this.b == w8.b && this.c == w8.c && this.d == w8.d && TX2.b(this.e, w8.e);
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(IB0.d(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d);
        String str = this.e;
        return h + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Entry(tsMs=");
        sb.append(this.a);
        sb.append(", speakerHash=");
        sb.append(this.b);
        sb.append(", durationMs=");
        sb.append(this.c);
        sb.append(", isOwner=");
        sb.append(this.d);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
