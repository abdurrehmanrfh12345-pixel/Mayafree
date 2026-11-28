package defpackage;

/* loaded from: classes.dex */
public final class PL1 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;

    public PL1(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = str3;
    }

    public static PL1 a(PL1 pl1, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str = pl1.b;
        }
        if ((i & 8) != 0) {
            str2 = pl1.d;
        }
        return new PL1(pl1.c, pl1.a, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PL1)) {
            return false;
        }
        PL1 pl1 = (PL1) obj;
        return TX2.b(this.a, pl1.a) && TX2.b(this.b, pl1.b) && this.c == pl1.c && TX2.b(this.d, pl1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC3637di0.i(this.c, AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Open(room=");
        sb.append(this.a);
        sb.append(", game=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(YK1.l(this.c));
        sb.append(", peer=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }

    public /* synthetic */ PL1(String str, int i, String str2) {
        this(i, str, str2, "");
    }
}
