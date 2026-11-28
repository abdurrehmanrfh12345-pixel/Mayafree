package defpackage;

/* loaded from: classes.dex */
public final class BV {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public BV(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BV)) {
            return false;
        }
        BV bv = (BV) obj;
        if (ZK.c(this.a, bv.a) && ZK.c(this.b, bv.b) && ZK.c(this.c, bv.c) && ZK.c(this.d, bv.d) && ZK.c(this.e, bv.e) && ZK.c(this.f, bv.f) && ZK.c(this.g, bv.g)) {
            return ZK.c(this.h, bv.h);
        }
        return false;
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.h) + YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }
}
