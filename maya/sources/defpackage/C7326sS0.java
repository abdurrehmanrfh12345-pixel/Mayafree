package defpackage;

/* renamed from: sS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7326sS0 extends AbstractC8966z03 {
    public final String b;
    public final long c;
    public final int d;

    public C7326sS0(long j, int i, String str) {
        this.b = str;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7326sS0)) {
            return false;
        }
        C7326sS0 c7326sS0 = (C7326sS0) obj;
        return TX2.b(this.b, c7326sS0.b) && this.c == c7326sS0.c && this.d == c7326sS0.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + YK1.b(this.c, this.b.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Join(game=");
        sb.append(this.b);
        sb.append(", nowMs=");
        sb.append(this.c);
        sb.append(", size=");
        return AbstractC5894mj.m(sb, this.d, ")");
    }
}
