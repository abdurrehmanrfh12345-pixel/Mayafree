package defpackage;

import androidx.security.crypto.MasterKey;

/* renamed from: os1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6432os1 {
    public final String a;
    public final int b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final int h;
    public final long i;
    public final EnumC6109na0 j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final boolean t;
    public final boolean u;
    public final boolean v;
    public final boolean w;

    public C6432os1(String str, int i, String str2, long j, String str3, String str4, String str5, int i2, long j2, EnumC6109na0 enumC6109na0, String str6, String str7, String str8, String str9, String str10, String str11, String str12, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = j;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = i2;
        this.i = j2;
        this.j = enumC6109na0;
        this.k = str6;
        this.l = str7;
        this.m = str8;
        this.n = str9;
        this.o = str10;
        this.p = str11;
        this.q = str12;
        this.r = j3;
        this.s = j4;
        this.t = z;
        this.u = z2;
        this.v = z3;
        this.w = z4;
    }

    public static C6432os1 a(C6432os1 c6432os1, long j, String str, String str2, int i, long j2, EnumC6109na0 enumC6109na0, String str3, String str4, String str5, String str6, String str7, long j3, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        String str8;
        String str9;
        String str10;
        long j4;
        long j5;
        String str11 = c6432os1.a;
        int i3 = c6432os1.b;
        String str12 = c6432os1.c;
        long j6 = (i2 & 8) != 0 ? c6432os1.d : j;
        String str13 = c6432os1.e;
        String str14 = (i2 & 32) != 0 ? c6432os1.f : str;
        String str15 = (i2 & 64) != 0 ? c6432os1.g : str2;
        int i4 = (i2 & 128) != 0 ? c6432os1.h : i;
        long j7 = (i2 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c6432os1.i : j2;
        EnumC6109na0 enumC6109na02 = (i2 & 512) != 0 ? c6432os1.j : enumC6109na0;
        String str16 = (i2 & 1024) != 0 ? c6432os1.k : str3;
        String str17 = (i2 & 2048) != 0 ? c6432os1.l : str4;
        String str18 = (i2 & 4096) != 0 ? c6432os1.m : str5;
        String str19 = (i2 & 8192) != 0 ? c6432os1.n : str6;
        String str20 = c6432os1.o;
        String str21 = c6432os1.p;
        if ((i2 & 65536) != 0) {
            str8 = str21;
            str10 = str16;
            str9 = c6432os1.q;
        } else {
            str8 = str21;
            str9 = str7;
            str10 = str16;
        }
        long j8 = c6432os1.r;
        if ((i2 & 262144) != 0) {
            j4 = j8;
            j5 = c6432os1.s;
        } else {
            j4 = j8;
            j5 = j3;
        }
        boolean z5 = (524288 & i2) != 0 ? c6432os1.t : z;
        boolean z6 = (1048576 & i2) != 0 ? c6432os1.u : z2;
        boolean z7 = (2097152 & i2) != 0 ? c6432os1.v : z3;
        boolean z8 = (i2 & 4194304) != 0 ? c6432os1.w : z4;
        c6432os1.getClass();
        return new C6432os1(str11, i3, str12, j6, str13, str14, str15, i4, j7, enumC6109na02, str10, str17, str18, str19, str20, str8, str9, j4, j5, z5, z6, z7, z8);
    }

    public final int b() {
        long j = this.d;
        if (j <= 0) {
            return 0;
        }
        return BU2.l((int) ((this.i * 100) / j), 0, 100);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6432os1)) {
            return false;
        }
        C6432os1 c6432os1 = (C6432os1) obj;
        return TX2.b(this.a, c6432os1.a) && this.b == c6432os1.b && TX2.b(this.c, c6432os1.c) && this.d == c6432os1.d && TX2.b(this.e, c6432os1.e) && TX2.b(this.f, c6432os1.f) && TX2.b(this.g, c6432os1.g) && this.h == c6432os1.h && this.i == c6432os1.i && this.j == c6432os1.j && TX2.b(this.k, c6432os1.k) && TX2.b(this.l, c6432os1.l) && TX2.b(this.m, c6432os1.m) && TX2.b(this.n, c6432os1.n) && TX2.b(this.o, c6432os1.o) && TX2.b(this.p, c6432os1.p) && TX2.b(this.q, c6432os1.q) && this.r == c6432os1.r && this.s == c6432os1.s && this.t == c6432os1.t && this.u == c6432os1.u && this.v == c6432os1.v && this.w == c6432os1.w;
    }

    public final int hashCode() {
        int b = YK1.b(this.i, AbstractC3637di0.i(this.h, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(YK1.b(this.d, AbstractC2628Zg2.i(AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31), this.c, 31), 31), this.e, 31), this.f, 31), this.g, 31), 31), 31);
        EnumC6109na0 enumC6109na0 = this.j;
        return Boolean.hashCode(this.w) + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(YK1.b(this.s, YK1.b(this.r, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((b + (enumC6109na0 == null ? 0 : enumC6109na0.hashCode())) * 31, this.k, 31), this.l, 31), this.m, 31), this.n, 31), this.o, 31), this.p, 31), this.q, 31), 31), 31), 31, this.t), 31, this.u), 31, this.v);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("PcTransfer(id=");
        sb.append(this.a);
        sb.append(", dir=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? "null" : "FROM_PC" : "TO_PC");
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", mime=");
        sb.append(this.e);
        sb.append(", sha256=");
        sb.append(this.f);
        sb.append(", fileId=");
        sb.append(this.g);
        sb.append(", stage=");
        switch (this.h) {
            case 1:
                str = "PREPARING";
                break;
            case 2:
                str = "UPLOADING";
                break;
            case 3:
                str = "OFFERING";
                break;
            case 4:
                str = "OFFERED";
                break;
            case 5:
                str = "DELIVERED";
                break;
            case 6:
                str = "WAITING_DATA_SAVER";
                break;
            case 7:
                str = "DOWNLOADING";
                break;
            case 8:
                str = "SAVED";
                break;
            case 9:
                str = "FAILED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", done=");
        sb.append(this.i);
        sb.append(", failure=");
        sb.append(this.j);
        sb.append(", detail=");
        sb.append(this.k);
        sb.append(", savedAs=");
        sb.append(this.l);
        sb.append(", where=");
        sb.append(this.m);
        sb.append(", openUri=");
        sb.append(this.n);
        sb.append(", note=");
        sb.append(this.o);
        sb.append(", source=");
        sb.append(this.p);
        sb.append(", from=");
        sb.append(this.q);
        sb.append(", startedAt=");
        sb.append(this.r);
        sb.append(", updatedAt=");
        sb.append(this.s);
        sb.append(", told=");
        sb.append(this.t);
        sb.append(", acked=");
        sb.append(this.u);
        sb.append(", hidden=");
        sb.append(this.v);
        sb.append(", force=");
        return YK1.c(sb, this.w, ")");
    }

    public /* synthetic */ C6432os1(String str, int i, String str2, long j, String str3, String str4, String str5, int i2, EnumC6109na0 enumC6109na0, String str6, String str7, String str8, long j2, long j3, int i3) {
        this(str, i, str2, j, str3, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, i2, 0L, (i3 & 512) != 0 ? null : enumC6109na0, "", "", "", "", str6, (32768 & i3) != 0 ? "" : str7, (i3 & 65536) != 0 ? "" : str8, j2, j3, false, false, false, false);
    }
}
