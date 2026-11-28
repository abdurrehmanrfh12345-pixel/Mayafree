package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* loaded from: classes.dex */
public final class VF0 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final ZF0 k;
    public final List l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;
    public final int q;

    public VF0(long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ZF0 zf0, List list, long j3, long j4, long j5, long j6, int i) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = zf0;
        this.l = list;
        this.m = j3;
        this.n = j4;
        this.o = j5;
        this.p = j6;
        this.q = i;
    }

    public static VF0 a(VF0 vf0, long j, long j2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ZF0 zf0, List list, long j3, long j4, long j5, long j6, int i, int i2) {
        long j7 = (i2 & 1) != 0 ? vf0.a : j;
        long j8 = (i2 & 2) != 0 ? vf0.b : j2;
        String str9 = (i2 & 4) != 0 ? vf0.c : str;
        String str10 = (i2 & 8) != 0 ? vf0.d : str2;
        String str11 = (i2 & 16) != 0 ? vf0.e : str3;
        String str12 = (i2 & 32) != 0 ? vf0.f : str4;
        String str13 = (i2 & 64) != 0 ? vf0.g : str5;
        String str14 = (i2 & 128) != 0 ? vf0.h : str6;
        String str15 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? vf0.i : str7;
        String str16 = (i2 & 512) != 0 ? vf0.j : str8;
        ZF0 zf02 = (i2 & 1024) != 0 ? vf0.k : zf0;
        List list2 = (i2 & 2048) != 0 ? vf0.l : list;
        ZF0 zf03 = zf02;
        long j9 = (i2 & 4096) != 0 ? vf0.m : j3;
        long j10 = (i2 & 8192) != 0 ? vf0.n : j4;
        long j11 = (i2 & 16384) != 0 ? vf0.o : j5;
        long j12 = (i2 & 32768) != 0 ? vf0.p : j6;
        int i3 = (i2 & 65536) != 0 ? vf0.q : i;
        vf0.getClass();
        return new VF0(j7, j8, str9, str10, str11, str12, str13, str14, str15, str16, zf03, list2, j9, j10, j11, j12, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VF0)) {
            return false;
        }
        VF0 vf0 = (VF0) obj;
        return this.a == vf0.a && this.b == vf0.b && TX2.b(this.c, vf0.c) && TX2.b(this.d, vf0.d) && TX2.b(this.e, vf0.e) && TX2.b(this.f, vf0.f) && TX2.b(this.g, vf0.g) && TX2.b(this.h, vf0.h) && TX2.b(this.i, vf0.i) && TX2.b(this.j, vf0.j) && this.k == vf0.k && TX2.b(this.l, vf0.l) && this.m == vf0.m && this.n == vf0.n && this.o == vf0.o && this.p == vf0.p && this.q == vf0.q;
    }

    public final int hashCode() {
        return Integer.hashCode(this.q) + YK1.b(this.p, YK1.b(this.o, YK1.b(this.n, YK1.b(this.m, AbstractC8232w42.d(this.l, (this.k.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.b, Long.hashCode(this.a) * 31, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Lead(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", phone=");
        sb.append(this.d);
        sb.append(", email=");
        sb.append(this.e);
        sb.append(", source=");
        sb.append(this.f);
        sb.append(", service=");
        sb.append(this.g);
        sb.append(", budget=");
        sb.append(this.h);
        sb.append(", location=");
        sb.append(this.i);
        sb.append(", urgency=");
        sb.append(this.j);
        sb.append(", stage=");
        sb.append(this.k);
        sb.append(", notes=");
        sb.append(this.l);
        sb.append(", createdAt=");
        sb.append(this.m);
        sb.append(", updatedAt=");
        sb.append(this.n);
        sb.append(", lastContactAt=");
        sb.append(this.o);
        sb.append(", nextFollowUpAt=");
        sb.append(this.p);
        sb.append(", dripStep=");
        return AbstractC5894mj.m(sb, this.q, ")");
    }

    public /* synthetic */ VF0(long j, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this(0L, j, str, (i & 8) != 0 ? "" : str2, "", (i & 32) != 0 ? "" : str3, (i & 64) != 0 ? "" : str4, (i & 128) != 0 ? "" : str5, "", (i & 512) != 0 ? "" : str6, ZF0.Q, H30.N, 0L, 0L, 0L, 0L, 0);
    }
}
