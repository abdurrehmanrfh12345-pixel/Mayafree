package defpackage;

/* renamed from: Hd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0745Hd2 {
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
    public final long n;
    public final long o;
    public final long p;

    public C0745Hd2(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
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
        this.n = j14;
        this.o = j15;
        this.p = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0745Hd2)) {
            return false;
        }
        C0745Hd2 c0745Hd2 = (C0745Hd2) obj;
        return ZK.c(this.a, c0745Hd2.a) && ZK.c(this.b, c0745Hd2.b) && ZK.c(this.c, c0745Hd2.c) && ZK.c(this.d, c0745Hd2.d) && ZK.c(this.e, c0745Hd2.e) && ZK.c(this.f, c0745Hd2.f) && ZK.c(this.g, c0745Hd2.g) && ZK.c(this.h, c0745Hd2.h) && ZK.c(this.i, c0745Hd2.i) && ZK.c(this.j, c0745Hd2.j) && ZK.c(this.k, c0745Hd2.k) && ZK.c(this.l, c0745Hd2.l) && ZK.c(this.m, c0745Hd2.m) && ZK.c(this.n, c0745Hd2.n) && ZK.c(this.o, c0745Hd2.o) && ZK.c(this.p, c0745Hd2.p);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.p) + YK1.b(this.o, YK1.b(this.n, YK1.b(this.m, YK1.b(this.l, YK1.b(this.k, YK1.b(this.j, YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
