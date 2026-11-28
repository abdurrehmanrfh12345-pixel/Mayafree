package defpackage;

/* loaded from: classes.dex */
public final class RL1 {
    public final String a;
    public final String b;
    public final String c;

    public RL1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RL1)) {
            return false;
        }
        RL1 rl1 = (RL1) obj;
        return TX2.b(this.a, rl1.a) && TX2.b(this.b, rl1.b) && TX2.b(this.c, rl1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoomPlayer(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", seat=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
