package defpackage;

/* renamed from: zE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9021zE1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public C9021zE1(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9021zE1)) {
            return false;
        }
        C9021zE1 c9021zE1 = (C9021zE1) obj;
        return ZK.c(this.a, c9021zE1.a) && ZK.c(this.b, c9021zE1.b) && ZK.c(this.c, c9021zE1.c) && ZK.c(this.d, c9021zE1.d);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.d) + YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }
}
