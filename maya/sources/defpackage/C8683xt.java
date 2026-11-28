package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Collections;
import java.util.List;

/* renamed from: xt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8683xt {
    public static final List r = TK.m("educational", "promotional", "testimonial", "behind the scenes", "FAQ");
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final List f;
    public final List g;
    public final String h;
    public final List i;
    public final List j;
    public final String k;
    public final List l;
    public final List m;
    public final String n;
    public final String o;
    public final String p;
    public final long q;

    public C8683xt(long j, String str, String str2, String str3, String str4, List list, List list2, String str5, List list3, List list4, String str6, List list5, List list6, String str7, String str8, String str9, long j2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = list;
        this.g = list2;
        this.h = str5;
        this.i = list3;
        this.j = list4;
        this.k = str6;
        this.l = list5;
        this.m = list6;
        this.n = str7;
        this.o = str8;
        this.p = str9;
        this.q = j2;
    }

    public static C8683xt a(C8683xt c8683xt, long j, String str, String str2, String str3, String str4, List list, List list2, String str5, List list3, List list4, String str6, List list5, List list6, String str7, String str8, String str9, int i) {
        long j2 = (i & 1) != 0 ? c8683xt.a : j;
        String str10 = (i & 2) != 0 ? c8683xt.b : str;
        String str11 = (i & 4) != 0 ? c8683xt.c : str2;
        String str12 = (i & 8) != 0 ? c8683xt.d : str3;
        String str13 = (i & 16) != 0 ? c8683xt.e : str4;
        List list7 = (i & 32) != 0 ? c8683xt.f : list;
        List list8 = (i & 64) != 0 ? c8683xt.g : list2;
        String str14 = (i & 128) != 0 ? c8683xt.h : str5;
        List list9 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? c8683xt.i : list3;
        List list10 = (i & 512) != 0 ? c8683xt.j : list4;
        String str15 = (i & 1024) != 0 ? c8683xt.k : str6;
        List list11 = (i & 2048) != 0 ? c8683xt.l : list5;
        List list12 = (i & 4096) != 0 ? c8683xt.m : list6;
        String str16 = (i & 8192) != 0 ? c8683xt.n : str7;
        String str17 = (i & 16384) != 0 ? c8683xt.o : str8;
        String str18 = (i & 32768) != 0 ? c8683xt.p : str9;
        long j3 = c8683xt.q;
        c8683xt.getClass();
        return new C8683xt(j2, str10, str11, str12, str13, list7, list8, str14, list9, list10, str15, list11, list12, str16, str17, str18, j3);
    }

    public final String b() {
        String str = this.n;
        return AbstractC2396Xa2.p(str) ? "Hinglish" : str;
    }

    public final List c() {
        List list = this.m;
        return list.isEmpty() ? r : list;
    }

    public final List d() {
        List list = this.l;
        return list.isEmpty() ? Collections.singletonList("instagram") : list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8683xt)) {
            return false;
        }
        C8683xt c8683xt = (C8683xt) obj;
        return this.a == c8683xt.a && TX2.b(this.b, c8683xt.b) && TX2.b(this.c, c8683xt.c) && TX2.b(this.d, c8683xt.d) && TX2.b(this.e, c8683xt.e) && TX2.b(this.f, c8683xt.f) && TX2.b(this.g, c8683xt.g) && TX2.b(this.h, c8683xt.h) && TX2.b(this.i, c8683xt.i) && TX2.b(this.j, c8683xt.j) && TX2.b(this.k, c8683xt.k) && TX2.b(this.l, c8683xt.l) && TX2.b(this.m, c8683xt.m) && TX2.b(this.n, c8683xt.n) && TX2.b(this.o, c8683xt.o) && TX2.b(this.p, c8683xt.p) && this.q == c8683xt.q;
    }

    public final int hashCode() {
        return Long.hashCode(this.q) + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC8232w42.d(this.m, AbstractC8232w42.d(this.l, AbstractC2628Zg2.i(AbstractC8232w42.d(this.j, AbstractC8232w42.d(this.i, AbstractC2628Zg2.i(AbstractC8232w42.d(this.g, AbstractC8232w42.d(this.f, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31), 31), this.h, 31), 31), 31), this.k, 31), 31), 31), this.n, 31), this.o, 31), this.p, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BusinessProfile(id=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", location=");
        sb.append(this.d);
        sb.append(", audience=");
        sb.append(this.e);
        sb.append(", services=");
        sb.append(this.f);
        sb.append(", usps=");
        sb.append(this.g);
        sb.append(", tone=");
        sb.append(this.h);
        sb.append(", offers=");
        sb.append(this.i);
        sb.append(", faqs=");
        sb.append(this.j);
        sb.append(", handle=");
        sb.append(this.k);
        sb.append(", platforms=");
        sb.append(this.l);
        sb.append(", pillars=");
        sb.append(this.m);
        sb.append(", language=");
        sb.append(this.n);
        sb.append(", phone=");
        sb.append(this.o);
        sb.append(", website=");
        sb.append(this.p);
        sb.append(", createdAt=");
        return AbstractC5894mj.h(this.q, ")", sb);
    }
}
