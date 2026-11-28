package defpackage;

/* loaded from: classes.dex */
public final class OR1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;

    public OR1(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof OR1)) {
            return false;
        }
        OR1 or1 = (OR1) obj;
        return ZK.c(this.a, or1.a) && ZK.c(this.b, or1.b) && ZK.c(this.c, or1.c) && ZK.c(this.d, or1.d) && ZK.c(this.e, or1.e) && ZK.c(this.f, or1.f) && ZK.c(this.g, or1.g) && ZK.c(this.h, or1.h) && ZK.c(this.i, or1.i) && ZK.c(this.j, or1.j) && ZK.c(this.k, or1.k) && ZK.c(this.l, or1.l) && ZK.c(this.m, or1.m);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.m) + YK1.b(this.l, YK1.b(this.k, YK1.b(this.j, YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
