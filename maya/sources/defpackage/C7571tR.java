package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.List;

/* renamed from: tR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7571tR {
    public final long a;
    public final long b;
    public final EnumC7821uR c;
    public final DR d;
    public final String e;
    public final String f;
    public final String g;
    public final List h;
    public final String i;
    public final String j;
    public final List k;
    public final List l;
    public final String m;
    public final UR n;
    public final long o;
    public final long p;
    public final long q;
    public final long r;
    public final long s;
    public final List t;

    public C7571tR(long j, long j2, EnumC7821uR enumC7821uR, DR dr, String str, String str2, String str3, List list, String str4, String str5, List list2, List list3, String str6, UR ur, long j3, long j4, long j5, long j6, long j7, List list4) {
        this.a = j;
        this.b = j2;
        this.c = enumC7821uR;
        this.d = dr;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = list;
        this.i = str4;
        this.j = str5;
        this.k = list2;
        this.l = list3;
        this.m = str6;
        this.n = ur;
        this.o = j3;
        this.p = j4;
        this.q = j5;
        this.r = j6;
        this.s = j7;
        this.t = list4;
    }

    public static C7571tR a(C7571tR c7571tR, long j, String str, String str2, String str3, List list, String str4, String str5, List list2, List list3, UR ur, long j2, long j3, long j4, long j5, long j6, List list4, int i) {
        long j7 = (i & 1) != 0 ? c7571tR.a : j;
        long j8 = c7571tR.b;
        EnumC7821uR enumC7821uR = c7571tR.c;
        DR dr = c7571tR.d;
        String str6 = (i & 16) != 0 ? c7571tR.e : str;
        String str7 = (i & 32) != 0 ? c7571tR.f : str2;
        String str8 = (i & 64) != 0 ? c7571tR.g : str3;
        List list5 = (i & 128) != 0 ? c7571tR.h : list;
        String str9 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c7571tR.i : str4;
        String str10 = (i & 512) != 0 ? c7571tR.j : str5;
        List list6 = (i & 1024) != 0 ? c7571tR.k : list2;
        List list7 = (i & 2048) != 0 ? c7571tR.l : list3;
        String str11 = c7571tR.m;
        UR ur2 = (i & 8192) != 0 ? c7571tR.n : ur;
        long j9 = (i & 16384) != 0 ? c7571tR.o : j2;
        long j10 = (32768 & i) != 0 ? c7571tR.p : j3;
        long j11 = (65536 & i) != 0 ? c7571tR.q : j4;
        long j12 = (131072 & i) != 0 ? c7571tR.r : j5;
        long j13 = (262144 & i) != 0 ? c7571tR.s : j6;
        List list8 = (i & 524288) != 0 ? c7571tR.t : list4;
        c7571tR.getClass();
        return new C7571tR(j7, j8, enumC7821uR, dr, str6, str7, str8, list5, str9, str10, list6, list7, str11, ur2, j9, j10, j11, j12, j13, list8);
    }

    public final String b() {
        String str = this.e;
        if (AbstractC2396Xa2.p(str)) {
            str = this.f;
        }
        if (AbstractC2396Xa2.p(str) && (str = (String) XT1.g(AbstractC1564Pa2.R(this.g))) == null) {
            str = "";
        }
        if (AbstractC2396Xa2.p(str)) {
            str = this.c.O;
        }
        return AbstractC1564Pa2.p0(80, str);
    }

    public final boolean c() {
        int ordinal = this.c.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4 && ordinal != 5) {
                            throw new RuntimeException();
                        }
                        if (AbstractC2396Xa2.p(this.j)) {
                            return false;
                        }
                    }
                } else if (this.k.size() < 3) {
                    return false;
                }
            } else if (!(!AbstractC2396Xa2.p(this.f)) || this.l.size() < 2) {
                return false;
            }
            return true;
        }
        if (AbstractC2396Xa2.p(this.g)) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7571tR)) {
            return false;
        }
        C7571tR c7571tR = (C7571tR) obj;
        return this.a == c7571tR.a && this.b == c7571tR.b && this.c == c7571tR.c && this.d == c7571tR.d && TX2.b(this.e, c7571tR.e) && TX2.b(this.f, c7571tR.f) && TX2.b(this.g, c7571tR.g) && TX2.b(this.h, c7571tR.h) && TX2.b(this.i, c7571tR.i) && TX2.b(this.j, c7571tR.j) && TX2.b(this.k, c7571tR.k) && TX2.b(this.l, c7571tR.l) && TX2.b(this.m, c7571tR.m) && this.n == c7571tR.n && this.o == c7571tR.o && this.p == c7571tR.p && this.q == c7571tR.q && this.r == c7571tR.r && this.s == c7571tR.s && TX2.b(this.t, c7571tR.t);
    }

    public final int hashCode() {
        return this.t.hashCode() + YK1.b(this.s, YK1.b(this.r, YK1.b(this.q, YK1.b(this.p, YK1.b(this.o, (this.n.hashCode() + AbstractC2628Zg2.i(AbstractC8232w42.d(this.l, AbstractC8232w42.d(this.k, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.h, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.d.hashCode() + ((this.c.hashCode() + YK1.b(this.b, Long.hashCode(this.a) * 31, 31)) * 31)) * 31, this.e, 31), this.f, 31), this.g, 31), 31), this.i, 31), this.j, 31), 31), 31), this.m, 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentItem(id=");
        sb.append(this.a);
        sb.append(", businessId=");
        sb.append(this.b);
        sb.append(", kind=");
        sb.append(this.c);
        sb.append(", platform=");
        sb.append(this.d);
        sb.append(", title=");
        sb.append(this.e);
        sb.append(", hook=");
        sb.append(this.f);
        sb.append(", caption=");
        sb.append(this.g);
        sb.append(", hashtags=");
        sb.append(this.h);
        sb.append(", cta=");
        sb.append(this.i);
        sb.append(", body=");
        sb.append(this.j);
        sb.append(", slides=");
        sb.append(this.k);
        sb.append(", scenes=");
        sb.append(this.l);
        sb.append(", pillar=");
        sb.append(this.m);
        sb.append(", status=");
        sb.append(this.n);
        sb.append(", plannedAt=");
        sb.append(this.o);
        sb.append(", createdAt=");
        sb.append(this.p);
        sb.append(", updatedAt=");
        sb.append(this.q);
        sb.append(", publishedAt=");
        sb.append(this.r);
        sb.append(", notifiedAt=");
        sb.append(this.s);
        sb.append(", images=");
        return AbstractC5894mj.o(sb, this.t, ")");
    }
}
