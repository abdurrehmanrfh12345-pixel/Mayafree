package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Cp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272Cp1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final List j;
    public final List k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final List p;
    public final List q;
    public final int r;
    public final int s;
    public final String t;
    public final int u;
    public final List v;
    public final boolean w;
    public final boolean x;

    public C0272Cp1(String str, String str2, String str3, String str4, String str5, boolean z, String str6, String str7, String str8, ArrayList arrayList, ArrayList arrayList2, int i, int i2, int i3, int i4, List list, List list2, int i5, int i6, String str9, int i7, ArrayList arrayList3, boolean z2, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = z;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = arrayList;
        this.k = arrayList2;
        this.l = i;
        this.m = i2;
        this.n = i3;
        this.o = i4;
        this.p = list;
        this.q = list2;
        this.r = i5;
        this.s = i6;
        this.t = str9;
        this.u = i7;
        this.v = arrayList3;
        this.w = z2;
        this.x = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0272Cp1)) {
            return false;
        }
        C0272Cp1 c0272Cp1 = (C0272Cp1) obj;
        return TX2.b(this.a, c0272Cp1.a) && TX2.b(this.b, c0272Cp1.b) && TX2.b(this.c, c0272Cp1.c) && TX2.b(this.d, c0272Cp1.d) && TX2.b(this.e, c0272Cp1.e) && this.f == c0272Cp1.f && TX2.b(this.g, c0272Cp1.g) && TX2.b(this.h, c0272Cp1.h) && TX2.b(this.i, c0272Cp1.i) && TX2.b(this.j, c0272Cp1.j) && TX2.b(this.k, c0272Cp1.k) && this.l == c0272Cp1.l && this.m == c0272Cp1.m && this.n == c0272Cp1.n && this.o == c0272Cp1.o && TX2.b(this.p, c0272Cp1.p) && TX2.b(this.q, c0272Cp1.q) && this.r == c0272Cp1.r && this.s == c0272Cp1.s && TX2.b(this.t, c0272Cp1.t) && this.u == c0272Cp1.u && TX2.b(this.v, c0272Cp1.v) && this.w == c0272Cp1.w && this.x == c0272Cp1.x;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.x) + AbstractC2628Zg2.h(AbstractC8232w42.d(this.v, IB0.d(this.u, AbstractC2628Zg2.i(IB0.d(this.s, IB0.d(this.r, AbstractC8232w42.d(this.q, AbstractC8232w42.d(this.p, IB0.d(this.o, IB0.d(this.n, IB0.d(this.m, IB0.d(this.l, AbstractC8232w42.d(this.k, AbstractC8232w42.d(this.j, AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), 31, this.f), this.g, 31), this.h, 31), this.i, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), this.t, 31), 31), 31), 31, this.w);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageFacts(title=");
        sb.append(this.a);
        sb.append(", metaDescription=");
        sb.append(this.b);
        sb.append(", metaRobots=");
        sb.append(this.c);
        sb.append(", canonical=");
        sb.append(this.d);
        sb.append(", lang=");
        sb.append(this.e);
        sb.append(", hasViewport=");
        sb.append(this.f);
        sb.append(", ogTitle=");
        sb.append(this.g);
        sb.append(", ogDescription=");
        sb.append(this.h);
        sb.append(", ogImage=");
        sb.append(this.i);
        sb.append(", h1=");
        sb.append(this.j);
        sb.append(", h2=");
        sb.append(this.k);
        sb.append(", imageCount=");
        sb.append(this.l);
        sb.append(", imagesMissingAlt=");
        sb.append(this.m);
        sb.append(", internalLinks=");
        sb.append(this.n);
        sb.append(", externalLinks=");
        sb.append(this.o);
        sb.append(", links=");
        sb.append(this.p);
        sb.append(", jsonLdTypes=");
        sb.append(this.q);
        sb.append(", hreflangCount=");
        sb.append(this.r);
        sb.append(", wordCount=");
        sb.append(this.s);
        sb.append(", text=");
        sb.append(this.t);
        sb.append(", formCount=");
        sb.append(this.u);
        sb.append(", actionTexts=");
        sb.append(this.v);
        sb.append(", hasTelLink=");
        sb.append(this.w);
        sb.append(", hasWhatsAppLink=");
        return YK1.c(sb, this.x, ")");
    }
}
