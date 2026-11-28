package defpackage;

/* loaded from: classes.dex */
public final class R81 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public R81(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof R81)) {
            return false;
        }
        R81 r81 = (R81) obj;
        return ZK.c(this.a, r81.a) && ZK.c(this.b, r81.b) && ZK.c(this.c, r81.c) && ZK.c(this.d, r81.d) && ZK.c(this.e, r81.e) && ZK.c(this.f, r81.f);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.f) + YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }
}
