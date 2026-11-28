package defpackage;

/* loaded from: classes.dex */
public final class O31 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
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
    public final long q;
    public final long r;
    public final long s;
    public final boolean t;

    public O31(String str, String str2, String str3, int i, int i2, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = j4;
        this.j = j5;
        this.k = j6;
        this.l = j7;
        this.m = j8;
        this.n = j9;
        this.o = j10;
        this.p = j11;
        this.q = j12;
        this.r = j13;
        this.s = j14;
        this.t = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O31)) {
            return false;
        }
        O31 o31 = (O31) obj;
        return TX2.b(this.a, o31.a) && TX2.b(this.b, o31.b) && TX2.b(this.c, o31.c) && this.d == o31.d && this.e == o31.e && ZK.c(this.f, o31.f) && ZK.c(this.g, o31.g) && ZK.c(this.h, o31.h) && ZK.c(this.i, o31.i) && ZK.c(this.j, o31.j) && ZK.c(this.k, o31.k) && ZK.c(this.l, o31.l) && ZK.c(this.m, o31.m) && ZK.c(this.n, o31.n) && ZK.c(this.o, o31.o) && ZK.c(this.p, o31.p) && ZK.c(this.q, o31.q) && ZK.c(this.r, o31.r) && ZK.c(this.s, o31.s) && this.t == o31.t;
    }

    public final int hashCode() {
        int d = IB0.d(this.e, IB0.d(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), 31), 31);
        int i = ZK.i;
        return Boolean.hashCode(this.t) + YK1.b(this.s, YK1.b(this.r, YK1.b(this.q, YK1.b(this.p, YK1.b(this.o, YK1.b(this.n, YK1.b(this.m, YK1.b(this.l, YK1.b(this.k, YK1.b(this.j, YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, d, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String i = ZK.i(this.f);
        String i2 = ZK.i(this.g);
        String i3 = ZK.i(this.h);
        String i4 = ZK.i(this.i);
        String i5 = ZK.i(this.j);
        String i6 = ZK.i(this.k);
        String i7 = ZK.i(this.l);
        String i8 = ZK.i(this.m);
        String i9 = ZK.i(this.n);
        String i10 = ZK.i(this.o);
        String i11 = ZK.i(this.p);
        String i12 = ZK.i(this.q);
        String i13 = ZK.i(this.r);
        String i14 = ZK.i(this.s);
        StringBuilder sb = new StringBuilder("MayaPalette(key=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", blurb=");
        sb.append(this.c);
        sb.append(", labelRes=");
        sb.append(this.d);
        sb.append(", blurbRes=");
        AbstractC8195vw.t(this.e, ", background=", i, ", backgroundAlt=", sb);
        AbstractC3637di0.o(sb, i2, ", surface=", i3, ", elevated=");
        AbstractC3637di0.o(sb, i4, ", border=", i5, ", primary=");
        AbstractC3637di0.o(sb, i6, ", secondary=", i7, ", warning=");
        AbstractC3637di0.o(sb, i8, ", success=", i9, ", error=");
        AbstractC3637di0.o(sb, i10, ", textPrimary=", i11, ", textSecondary=");
        AbstractC3637di0.o(sb, i12, ", disabled=", i13, ", backgroundEnd=");
        sb.append(i14);
        sb.append(", isLight=");
        return YK1.c(sb, this.t, ")");
    }
}
