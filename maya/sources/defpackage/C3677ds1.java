package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: ds1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3677ds1 {
    public final String a;
    public final String b;
    public final EnumC5932ms1 c;
    public final int d;
    public final List e;
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public final double j;
    public final boolean k;
    public final List l;
    public final boolean m;
    public final String n;
    public final String o;

    public C3677ds1(String str, String str2, EnumC5932ms1 enumC5932ms1, int i, List list, long j, long j2, long j3, String str3, double d, boolean z, List list2, boolean z2, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = enumC5932ms1;
        this.d = i;
        this.e = list;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = str3;
        this.j = d;
        this.k = z;
        this.l = list2;
        this.m = z2;
        this.n = str4;
        this.o = str5;
    }

    public static C3677ds1 a(C3677ds1 c3677ds1, String str, EnumC5932ms1 enumC5932ms1, int i, List list, long j, long j2, String str2, double d, boolean z, List list2, boolean z2, String str3, String str4, int i2) {
        return new C3677ds1(c3677ds1.a, (i2 & 2) != 0 ? c3677ds1.b : str, (i2 & 4) != 0 ? c3677ds1.c : enumC5932ms1, (i2 & 8) != 0 ? c3677ds1.d : i, (i2 & 16) != 0 ? c3677ds1.e : list, c3677ds1.f, (i2 & 64) != 0 ? c3677ds1.g : j, (i2 & 128) != 0 ? c3677ds1.h : j2, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c3677ds1.i : str2, (i2 & 512) != 0 ? c3677ds1.j : d, (i2 & 1024) != 0 ? c3677ds1.k : z, (i2 & 2048) != 0 ? c3677ds1.l : list2, (i2 & 4096) != 0 ? c3677ds1.m : z2, (i2 & 8192) != 0 ? c3677ds1.n : str3, (i2 & 16384) != 0 ? c3677ds1.o : str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3677ds1)) {
            return false;
        }
        C3677ds1 c3677ds1 = (C3677ds1) obj;
        return TX2.b(this.a, c3677ds1.a) && TX2.b(this.b, c3677ds1.b) && this.c == c3677ds1.c && this.d == c3677ds1.d && TX2.b(this.e, c3677ds1.e) && this.f == c3677ds1.f && this.g == c3677ds1.g && this.h == c3677ds1.h && TX2.b(this.i, c3677ds1.i) && Double.compare(this.j, c3677ds1.j) == 0 && this.k == c3677ds1.k && TX2.b(this.l, c3677ds1.l) && this.m == c3677ds1.m && TX2.b(this.n, c3677ds1.n) && TX2.b(this.o, c3677ds1.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC8232w42.d(this.l, AbstractC2628Zg2.h(AbstractC2628Zg2.g(this.j, AbstractC2628Zg2.i(YK1.b(this.h, YK1.b(this.g, YK1.b(this.f, AbstractC8232w42.d(this.e, IB0.d(this.d, (this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31, 31), 31), 31), 31), 31), this.i, 31), 31), 31, this.k), 31), 31, this.m), this.n, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PcJob(id=");
        sb.append(this.a);
        sb.append(", task=");
        sb.append(this.b);
        sb.append(", state=");
        sb.append(this.c);
        sb.append(", steps=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", startedAt=");
        sb.append(this.f);
        sb.append(", newsAt=");
        sb.append(this.g);
        sb.append(", endedAt=");
        sb.append(this.h);
        sb.append(", text=");
        sb.append(this.i);
        sb.append(", tookSec=");
        sb.append(this.j);
        sb.append(", told=");
        sb.append(this.k);
        sb.append(", seqs=");
        sb.append(this.l);
        sb.append(", hidden=");
        sb.append(this.m);
        sb.append(", asked=");
        sb.append(this.n);
        sb.append(", pendingReq=");
        return AbstractC6454oy.g(sb, this.o, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C3677ds1(String str, String str2, EnumC5932ms1 enumC5932ms1, int i, List list, long j, long j2, String str3, List list2, String str4, int i2) {
        this(str, str2, enumC5932ms1, r6, r1 != 0 ? r2 : list, j, j2, 0L, (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? "" : str3, 0.0d, false, (i2 & 2048) != 0 ? r2 : list2, false, (i2 & 8192) != 0 ? "" : str4, "");
        int i3 = (i2 & 8) != 0 ? 0 : i;
        int i4 = i2 & 16;
        H30 h30 = H30.N;
    }
}
