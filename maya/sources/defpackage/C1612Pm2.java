package defpackage;

/* renamed from: Pm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1612Pm2 {
    public final String a;
    public final int b;
    public final long c;
    public final int d;
    public final int e;

    public C1612Pm2(int i, int i2, int i3, long j, String str) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = i2;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1612Pm2)) {
            return false;
        }
        C1612Pm2 c1612Pm2 = (C1612Pm2) obj;
        return TX2.b(this.a, c1612Pm2.a) && this.b == c1612Pm2.b && this.c == c1612Pm2.c && this.d == c1612Pm2.d && this.e == c1612Pm2.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + IB0.d(this.d, YK1.b(this.c, IB0.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Use(name=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", lastUsedAt=");
        sb.append(this.c);
        sb.append(", gatewayCount=");
        sb.append(this.d);
        sb.append(", failCount=");
        return AbstractC5894mj.m(sb, this.e, ")");
    }
}
