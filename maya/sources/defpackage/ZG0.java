package defpackage;

/* loaded from: classes.dex */
public final class ZG0 extends AbstractC5032jH0 {
    public final long a;
    public final long b;
    public final long c;

    public ZG0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZG0)) {
            return false;
        }
        ZG0 zg0 = (ZG0) obj;
        return this.a == zg0.a && this.b == zg0.b && this.c == zg0.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + YK1.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Allowed(grantedMs=");
        sb.append(this.a);
        sb.append(", remainingMs=");
        sb.append(this.b);
        sb.append(", renewDelayMs=");
        return AbstractC5894mj.h(this.c, ")", sb);
    }
}
