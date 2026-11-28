package defpackage;

/* renamed from: cD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3261cD {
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

    public C3261cD(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3261cD)) {
            return false;
        }
        C3261cD c3261cD = (C3261cD) obj;
        return ZK.c(this.a, c3261cD.a) && ZK.c(this.b, c3261cD.b) && ZK.c(this.c, c3261cD.c) && ZK.c(this.d, c3261cD.d) && ZK.c(this.e, c3261cD.e) && ZK.c(this.f, c3261cD.f) && ZK.c(this.g, c3261cD.g) && ZK.c(this.h, c3261cD.h) && ZK.c(this.i, c3261cD.i) && ZK.c(this.j, c3261cD.j) && ZK.c(this.k, c3261cD.k) && ZK.c(this.l, c3261cD.l);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.l) + YK1.b(this.k, YK1.b(this.j, YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
