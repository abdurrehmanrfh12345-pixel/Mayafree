package defpackage;

/* renamed from: Ww1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2379Ww1 {
    public final int a;
    public final long b;
    public final String c;

    public C2379Ww1(int i, int i2, long j, String str) {
        j = (i2 & 2) != 0 ? 0L : j;
        str = (i2 & 4) != 0 ? "" : str;
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2379Ww1)) {
            return false;
        }
        C2379Ww1 c2379Ww1 = (C2379Ww1) obj;
        return this.a == c2379Ww1.a && this.b == c2379Ww1.b && TX2.b(this.c, c2379Ww1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + YK1.b(this.b, AbstractC8195vw.C(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnState(conn=");
        sb.append(AbstractC1815Rl1.q(this.a));
        sb.append(", retryAtMs=");
        sb.append(this.b);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
