package defpackage;

/* loaded from: classes.dex */
public final class R02 {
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

    public R02(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        return z ? z2 ? this.b : this.d : z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof R02)) {
            return false;
        }
        R02 r02 = (R02) obj;
        return ZK.c(this.a, r02.a) && ZK.c(this.b, r02.b) && ZK.c(this.c, r02.c) && ZK.c(this.d, r02.d) && ZK.c(this.e, r02.e) && ZK.c(this.f, r02.f) && ZK.c(this.g, r02.g) && ZK.c(this.h, r02.h) && ZK.c(this.i, r02.i) && ZK.c(this.j, r02.j);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.j) + YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, YK1.b(this.e, YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
