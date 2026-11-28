package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public final class O71 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final int g;
    public final String h;
    public final long i;
    public final long j;
    public final int k;
    public final String l;
    public final long m;
    public final long n;
    public final String o;
    public final long p;
    public final String q;
    public final boolean r;

    public O71(long j, String str, String str2, long j2, String str3, String str4, int i, String str5, long j3, long j4, int i2, String str6, long j5, long j6, String str7, long j7, String str8, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = str3;
        this.f = str4;
        this.g = i;
        this.h = str5;
        this.i = j3;
        this.j = j4;
        this.k = i2;
        this.l = str6;
        this.m = j5;
        this.n = j6;
        this.o = str7;
        this.p = j7;
        this.q = str8;
        this.r = z;
    }

    public static O71 a(O71 o71, long j, String str, String str2, long j2, String str3, int i, String str4, long j3, long j4, int i2, String str5, long j5, long j6, String str6, long j7, String str7, boolean z, int i3) {
        long j8;
        String str8;
        long j9 = (i3 & 1) != 0 ? o71.a : j;
        String str9 = (i3 & 2) != 0 ? o71.b : str;
        String str10 = (i3 & 4) != 0 ? o71.c : str2;
        long j10 = (i3 & 8) != 0 ? o71.d : j2;
        String str11 = o71.e;
        String str12 = (i3 & 32) != 0 ? o71.f : str3;
        int i4 = (i3 & 64) != 0 ? o71.g : i;
        String str13 = (i3 & 128) != 0 ? o71.h : str4;
        long j11 = (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? o71.i : j3;
        long j12 = (i3 & 512) != 0 ? o71.j : j4;
        int i5 = (i3 & 1024) != 0 ? o71.k : i2;
        String str14 = (i3 & 2048) != 0 ? o71.l : str5;
        int i6 = i5;
        long j13 = (i3 & 4096) != 0 ? o71.m : j5;
        long j14 = (i3 & 8192) != 0 ? o71.n : j6;
        String str15 = (i3 & 16384) != 0 ? o71.o : str6;
        long j15 = (32768 & i3) != 0 ? o71.p : j7;
        if ((i3 & 65536) != 0) {
            j8 = j15;
            str8 = o71.q;
        } else {
            j8 = j15;
            str8 = str7;
        }
        boolean z2 = (i3 & 131072) != 0 ? o71.r : z;
        o71.getClass();
        return new O71(j9, str9, str10, j10, str11, str12, i4, str13, j11, j12, i6, str14, j13, j14, str15, j8, str8, z2);
    }

    public final boolean b() {
        return this.n != 0 || this.o.length() > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O71)) {
            return false;
        }
        O71 o71 = (O71) obj;
        return this.a == o71.a && TX2.b(this.b, o71.b) && TX2.b(this.c, o71.c) && this.d == o71.d && TX2.b(this.e, o71.e) && TX2.b(this.f, o71.f) && this.g == o71.g && TX2.b(this.h, o71.h) && this.i == o71.i && this.j == o71.j && this.k == o71.k && TX2.b(this.l, o71.l) && this.m == o71.m && this.n == o71.n && TX2.b(this.o, o71.o) && this.p == o71.p && TX2.b(this.q, o71.q) && this.r == o71.r;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.r) + AbstractC2628Zg2.i(YK1.b(this.p, AbstractC2628Zg2.i(YK1.b(this.n, YK1.b(this.m, AbstractC2628Zg2.i(IB0.d(this.k, YK1.b(this.j, YK1.b(this.i, AbstractC2628Zg2.i(IB0.d(this.g, AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.d, AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), this.e, 31), this.f, 31), 31), this.h, 31), 31), 31), 31), this.l, 31), 31), 31), this.o, 31), 31), this.q, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MemoryEntry(id=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", category=");
        sb.append(this.c);
        sb.append(", createdAt=");
        sb.append(this.d);
        sb.append(", source=");
        sb.append(this.e);
        sb.append(", type=");
        sb.append(this.f);
        sb.append(", importance=");
        sb.append(this.g);
        sb.append(", origin=");
        sb.append(this.h);
        sb.append(", updatedAt=");
        sb.append(this.i);
        sb.append(", lastUsedAt=");
        sb.append(this.j);
        sb.append(", useCount=");
        sb.append(this.k);
        sb.append(", provenance=");
        sb.append(this.l);
        sb.append(", docId=");
        sb.append(this.m);
        sb.append(", hiddenBy=");
        sb.append(this.n);
        sb.append(", hiddenWhy=");
        sb.append(this.o);
        sb.append(", eventAt=");
        sb.append(this.p);
        sb.append(", attr=");
        sb.append(this.q);
        sb.append(", restored=");
        return YK1.c(sb, this.r, ")");
    }

    public /* synthetic */ O71(long j, String str, String str2, long j2, String str3, String str4, int i, String str5, long j3, long j4, int i2, String str6, long j5, String str7, int i3) {
        this(j, str, str2, j2, str3, (i3 & 32) != 0 ? "other" : str4, (i3 & 64) != 0 ? 2 : i, (i3 & 128) != 0 ? "explicit" : str5, (i3 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? j2 : j3, (i3 & 512) != 0 ? j2 : j4, (i3 & 1024) != 0 ? 0 : i2, (i3 & 2048) != 0 ? "" : str6, 0L, 0L, "", (32768 & i3) != 0 ? 0L : j5, (i3 & 65536) != 0 ? "" : str7, false);
    }
}
