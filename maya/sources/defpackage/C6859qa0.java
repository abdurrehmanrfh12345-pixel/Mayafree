package defpackage;

/* renamed from: qa0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6859qa0 {
    public final long a;
    public final int b;
    public final long c;
    public final long d;

    public C6859qa0(int i, long j, long j2, long j3) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6859qa0)) {
            return false;
        }
        C6859qa0 c6859qa0 = (C6859qa0) obj;
        return this.a == c6859qa0.a && this.b == c6859qa0.b && this.c == c6859qa0.c && this.d == c6859qa0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + YK1.b(this.c, IB0.d(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FileLimits(maxBytes=");
        sb.append(this.a);
        sb.append(", chunkBytes=");
        sb.append(this.b);
        sb.append(", ttlSec=");
        sb.append(this.c);
        sb.append(", userQuotaBytes=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
