package defpackage;

import androidx.security.crypto.MasterKey;
import androidx.work.OverwritingInputMerger;

/* renamed from: mF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5777mF2 {
    public final String a;
    public int b;
    public final String c;
    public final String d;
    public final C9083zU e;
    public final C9083zU f;
    public long g;
    public long h;
    public long i;
    public IQ j;
    public final int k;
    public final int l;
    public final long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public final int r;
    public final int s;
    public final int t;
    public final long u;
    public final int v;
    public final int w;

    static {
        C7363sb1.t("WorkSpec");
    }

    public C5777mF2(String str, int i, String str2, String str3, C9083zU c9083zU, C9083zU c9083zU2, long j, long j2, long j3, IQ iq, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, int i6, long j8, int i7, int i8) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = c9083zU;
        this.f = c9083zU2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = iq;
        this.k = i2;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z;
        this.r = i4;
        this.s = i5;
        this.t = i6;
        this.u = j8;
        this.v = i7;
        this.w = i8;
    }

    public final long a() {
        long j;
        boolean z = this.b == 1 && this.k > 0;
        long j2 = this.n;
        boolean c = c();
        long j3 = this.g;
        long j4 = this.i;
        long j5 = this.h;
        long j6 = this.u;
        int i = this.s;
        if (j6 != Long.MAX_VALUE && c) {
            return i == 0 ? j6 : BU2.f(j6, j2 + 900000);
        }
        if (z) {
            int i2 = this.k;
            j = BU2.i(this.l == 2 ? this.m * i2 : Math.scalb((float) r6, i2 - 1), 18000000L) + j2;
        } else if (c) {
            long j7 = i == 0 ? j2 + j3 : j2 + j5;
            j = (j4 == j5 || i != 0) ? j7 : (j5 - j4) + j7;
        } else {
            j = j2 == -1 ? Long.MAX_VALUE : j2 + j3;
        }
        return j;
    }

    public final boolean b() {
        return !IQ.i.equals(this.j);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5777mF2)) {
            return false;
        }
        C5777mF2 c5777mF2 = (C5777mF2) obj;
        return TX2.b(this.a, c5777mF2.a) && this.b == c5777mF2.b && TX2.b(this.c, c5777mF2.c) && TX2.b(this.d, c5777mF2.d) && TX2.b(this.e, c5777mF2.e) && TX2.b(this.f, c5777mF2.f) && this.g == c5777mF2.g && this.h == c5777mF2.h && this.i == c5777mF2.i && TX2.b(this.j, c5777mF2.j) && this.k == c5777mF2.k && this.l == c5777mF2.l && this.m == c5777mF2.m && this.n == c5777mF2.n && this.o == c5777mF2.o && this.p == c5777mF2.p && this.q == c5777mF2.q && this.r == c5777mF2.r && this.s == c5777mF2.s && this.t == c5777mF2.t && this.u == c5777mF2.u && this.v == c5777mF2.v && this.w == c5777mF2.w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b = YK1.b(this.p, YK1.b(this.o, YK1.b(this.n, YK1.b(this.m, AbstractC3637di0.i(this.l, IB0.d(this.k, (this.j.hashCode() + YK1.b(this.i, YK1.b(this.h, YK1.b(this.g, (this.f.hashCode() + ((this.e.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), this.c, 31), this.d, 31)) * 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31);
        boolean z = this.q;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return Integer.hashCode(this.w) + IB0.d(this.v, YK1.b(this.u, IB0.d(this.t, IB0.d(this.s, AbstractC3637di0.i(this.r, (b + i) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return AT0.j(new StringBuilder("{WorkSpec: "), this.a, '}');
    }

    public /* synthetic */ C5777mF2(String str, int i, String str2, String str3, C9083zU c9083zU, C9083zU c9083zU2, long j, long j2, long j3, IQ iq, int i2, int i3, long j4, long j5, long j6, long j7, boolean z, int i4, int i5, long j8, int i6, int i7, int i8) {
        this(str, (i8 & 2) != 0 ? 1 : i, str2, (i8 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i8 & 16) != 0 ? C9083zU.b : c9083zU, (i8 & 32) != 0 ? C9083zU.b : c9083zU2, (i8 & 64) != 0 ? 0L : j, (i8 & 128) != 0 ? 0L : j2, (i8 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j3, (i8 & 512) != 0 ? IQ.i : iq, (i8 & 1024) != 0 ? 0 : i2, (i8 & 2048) != 0 ? 1 : i3, (i8 & 4096) != 0 ? 30000L : j4, (i8 & 8192) != 0 ? -1L : j5, (i8 & 16384) != 0 ? 0L : j6, (32768 & i8) != 0 ? -1L : j7, (65536 & i8) != 0 ? false : z, (131072 & i8) == 0 ? i4 : 1, (262144 & i8) != 0 ? 0 : i5, 0, (1048576 & i8) != 0 ? Long.MAX_VALUE : j8, (2097152 & i8) != 0 ? 0 : i6, (i8 & 4194304) != 0 ? -256 : i7);
    }
}
