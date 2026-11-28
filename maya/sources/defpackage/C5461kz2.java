package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: kz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5461kz2 {
    public final long A;
    public final long B;
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final int s;
    public final long t;
    public final long u;
    public final int v;
    public final long w;
    public final long x;
    public final long y;
    public final String z;

    public C5461kz2(long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i8, long j12, long j13, int i9, long j14, long j15, long j16, String str, long j17, long j18) {
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = j3;
        this.k = j4;
        this.l = j5;
        this.m = j6;
        this.n = j7;
        this.o = j8;
        this.p = j9;
        this.q = j10;
        this.r = j11;
        this.s = i8;
        this.t = j12;
        this.u = j13;
        this.v = i9;
        this.w = j14;
        this.x = j15;
        this.y = j16;
        this.z = str;
        this.A = j17;
        this.B = j18;
    }

    public static C5461kz2 a(C5461kz2 c5461kz2, long j, long j2, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i8, long j12, long j13, int i9, long j14, long j15, long j16, String str, long j17, long j18, int i10) {
        long j19 = (i10 & 1) != 0 ? c5461kz2.a : j;
        long j20 = (i10 & 2) != 0 ? c5461kz2.b : j2;
        int i11 = (i10 & 4) != 0 ? c5461kz2.c : i;
        int i12 = (i10 & 8) != 0 ? c5461kz2.d : i2;
        int i13 = (i10 & 16) != 0 ? c5461kz2.e : i3;
        int i14 = (i10 & 32) != 0 ? c5461kz2.f : i4;
        int i15 = (i10 & 64) != 0 ? c5461kz2.g : i5;
        int i16 = (i10 & 128) != 0 ? c5461kz2.h : i6;
        int i17 = (i10 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c5461kz2.i : i7;
        long j21 = (i10 & 512) != 0 ? c5461kz2.j : j3;
        long j22 = (i10 & 1024) != 0 ? c5461kz2.k : j4;
        long j23 = (i10 & 2048) != 0 ? c5461kz2.l : j5;
        long j24 = (i10 & 4096) != 0 ? c5461kz2.m : j6;
        long j25 = (i10 & 8192) != 0 ? c5461kz2.n : j7;
        long j26 = (i10 & 16384) != 0 ? c5461kz2.o : j8;
        long j27 = (32768 & i10) != 0 ? c5461kz2.p : j9;
        long j28 = (65536 & i10) != 0 ? c5461kz2.q : j10;
        long j29 = (131072 & i10) != 0 ? c5461kz2.r : j11;
        int i18 = (262144 & i10) != 0 ? c5461kz2.s : i8;
        long j30 = j29;
        long j31 = (i10 & 524288) != 0 ? c5461kz2.t : j12;
        long j32 = (i10 & 1048576) != 0 ? c5461kz2.u : j13;
        int i19 = (i10 & 2097152) != 0 ? c5461kz2.v : i9;
        long j33 = (4194304 & i10) != 0 ? c5461kz2.w : j14;
        long j34 = (i10 & 8388608) != 0 ? c5461kz2.x : j15;
        long j35 = (i10 & 16777216) != 0 ? c5461kz2.y : j16;
        String str2 = (i10 & 33554432) != 0 ? c5461kz2.z : str;
        long j36 = (67108864 & i10) != 0 ? c5461kz2.A : j17;
        long j37 = (i10 & 134217728) != 0 ? c5461kz2.B : j18;
        c5461kz2.getClass();
        return new C5461kz2(j19, j20, i11, i12, i13, i14, i15, i16, i17, j21, j22, j23, j24, j25, j26, j27, j28, j30, i18, j31, j32, i19, j33, j34, j35, str2, j36, j37);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5461kz2)) {
            return false;
        }
        C5461kz2 c5461kz2 = (C5461kz2) obj;
        return this.a == c5461kz2.a && this.b == c5461kz2.b && this.c == c5461kz2.c && this.d == c5461kz2.d && this.e == c5461kz2.e && this.f == c5461kz2.f && this.g == c5461kz2.g && this.h == c5461kz2.h && this.i == c5461kz2.i && this.j == c5461kz2.j && this.k == c5461kz2.k && this.l == c5461kz2.l && this.m == c5461kz2.m && this.n == c5461kz2.n && this.o == c5461kz2.o && this.p == c5461kz2.p && this.q == c5461kz2.q && this.r == c5461kz2.r && this.s == c5461kz2.s && this.t == c5461kz2.t && this.u == c5461kz2.u && this.v == c5461kz2.v && this.w == c5461kz2.w && this.x == c5461kz2.x && this.y == c5461kz2.y && TX2.b(this.z, c5461kz2.z) && this.A == c5461kz2.A && this.B == c5461kz2.B;
    }

    public final int hashCode() {
        return Long.hashCode(this.B) + YK1.b(this.A, AbstractC2628Zg2.i(YK1.b(this.y, YK1.b(this.x, YK1.b(this.w, IB0.d(this.v, YK1.b(this.u, YK1.b(this.t, IB0.d(this.s, YK1.b(this.r, YK1.b(this.q, YK1.b(this.p, YK1.b(this.o, YK1.b(this.n, YK1.b(this.m, YK1.b(this.l, YK1.b(this.k, YK1.b(this.j, IB0.d(this.i, IB0.d(this.h, IB0.d(this.g, IB0.d(this.f, IB0.d(this.e, IB0.d(this.d, IB0.d(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), this.z, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(since=");
        sb.append(this.a);
        sb.append(", day=");
        sb.append(this.b);
        sb.append(", dayWakes=");
        sb.append(this.c);
        sb.append(", dayButton=");
        sb.append(this.d);
        sb.append(", dayMicDenied=");
        sb.append(this.e);
        sb.append(", dayMicBusy=");
        sb.append(this.f);
        sb.append(", daySilenced=");
        sb.append(this.g);
        sb.append(", dayKilled=");
        sb.append(this.h);
        sb.append(", dayLease=");
        sb.append(this.i);
        sb.append(", lastWakeAt=");
        sb.append(this.j);
        sb.append(", lastButtonAt=");
        sb.append(this.k);
        sb.append(", micDeniedAt=");
        sb.append(this.l);
        sb.append(", micBusyAt=");
        sb.append(this.m);
        sb.append(", silencedAt=");
        sb.append(this.n);
        sb.append(", killedAt=");
        sb.append(this.o);
        sb.append(", leaseAt=");
        sb.append(this.p);
        sb.append(", armedAt=");
        sb.append(this.q);
        sb.append(", armedBoot=");
        sb.append(this.r);
        sb.append(", armedVersion=");
        sb.append(this.s);
        sb.append(", offAt=");
        sb.append(this.t);
        sb.append(", hintDay=");
        sb.append(this.u);
        sb.append(", dismissals=");
        sb.append(this.v);
        sb.append(", dismissedDay=");
        sb.append(this.w);
        sb.append(", tappedDay=");
        sb.append(this.x);
        sb.append(", checkDay=");
        sb.append(this.y);
        sb.append(", checkWhy=");
        sb.append(this.z);
        sb.append(", swipedAt=");
        sb.append(this.A);
        sb.append(", swipeKilledAt=");
        return AbstractC5894mj.h(this.B, ")", sb);
    }
}
