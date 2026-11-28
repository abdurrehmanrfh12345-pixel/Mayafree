package defpackage;

/* loaded from: classes.dex */
public final class Z80 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;

    public Z80(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z80)) {
            return false;
        }
        Z80 z80 = (Z80) obj;
        return this.a == z80.a && TX2.b(this.b, z80.b) && this.c == z80.c && TX2.b(this.d, z80.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + YK1.b(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Answer(at=");
        sb.append(this.a);
        sb.append(", lens=");
        sb.append(this.b);
        sb.append(", turn=");
        sb.append(this.c);
        sb.append(", text=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
