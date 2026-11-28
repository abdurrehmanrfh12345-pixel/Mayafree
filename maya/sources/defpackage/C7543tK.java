package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: tK, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7543tK {
    public static final C6534pH1 s;
    public static final C6534pH1 t;
    public static final C6534pH1 u;
    public static final C6534pH1 v;
    public static final C6534pH1 w;
    public static final C6534pH1 x;
    public static final C6534pH1 y;
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final List f;
    public final String g;
    public final String h;
    public final boolean i;
    public final List j;
    public final List k;
    public final List l;
    public final List m;
    public final List n;
    public final List o;
    public final List p;
    public final List q;
    public final C6794qK r;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        s = new C6534pH1("^\\s*<{3,}\\s*SEARCH\\s*$", enumC6784qH1);
        t = new C6534pH1("^\\s*>{3,}\\s*REPLACE\\s*$", enumC6784qH1);
        u = new C6534pH1("^\\s*```");
        v = new C6534pH1("^\\s*(?:[-*>]\\s*)?(?:[0-9]+[.)]\\s*)?\\**\\s*(LIST|READ|LINES|GREP|WRITE|APPEND|DELETE|NOTE|REMEMBER|ASK|DONE|SEARCH_WEB|READ_URL|RUN|LOOK|PLAN|STEP_DONE)\\b\\**\\s*:?\\s*(.*)$");
        w = new C6534pH1("^(.*?)[\\s:]+([0-9]+)\\s*(?:-|to|\\s)\\s*([0-9]+)\\s*$", enumC6784qH1);
        x = new C6534pH1("^\\s*(?:[0-9]+[.)]|[-*])\\s+(.+?)\\s*$");
        y = new C6534pH1("[0-9]+");
    }

    public C7543tK(List list, List list2, List list3, List list4, List list5, List list6, String str, String str2, boolean z, List list7, List list8, List list9, List list10, List list11, List list12, List list13, List list14, C6794qK c6794qK) {
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = list5;
        this.f = list6;
        this.g = str;
        this.h = str2;
        this.i = z;
        this.j = list7;
        this.k = list8;
        this.l = list9;
        this.m = list10;
        this.n = list11;
        this.o = list12;
        this.p = list13;
        this.q = list14;
        this.r = c6794qK;
    }

    public static C7543tK a(C7543tK c7543tK, ArrayList arrayList) {
        return new C7543tK(c7543tK.a, c7543tK.b, c7543tK.c, c7543tK.d, c7543tK.e, c7543tK.f, c7543tK.g, c7543tK.h, c7543tK.i, c7543tK.j, arrayList, c7543tK.l, c7543tK.m, c7543tK.n, c7543tK.o, c7543tK.p, c7543tK.q, c7543tK.r);
    }

    public final List b() {
        return this.q;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return this.n;
    }

    public final List e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7543tK)) {
            return false;
        }
        C7543tK c7543tK = (C7543tK) obj;
        return TX2.b(this.a, c7543tK.a) && TX2.b(this.b, c7543tK.b) && TX2.b(this.c, c7543tK.c) && TX2.b(this.d, c7543tK.d) && TX2.b(this.e, c7543tK.e) && TX2.b(this.f, c7543tK.f) && TX2.b(this.g, c7543tK.g) && TX2.b(this.h, c7543tK.h) && this.i == c7543tK.i && TX2.b(this.j, c7543tK.j) && TX2.b(this.k, c7543tK.k) && TX2.b(this.l, c7543tK.l) && TX2.b(this.m, c7543tK.m) && TX2.b(this.n, c7543tK.n) && TX2.b(this.o, c7543tK.o) && TX2.b(this.p, c7543tK.p) && TX2.b(this.q, c7543tK.q) && TX2.b(this.r, c7543tK.r);
    }

    public final List f() {
        return this.o;
    }

    public final List g() {
        return this.b;
    }

    public final List h() {
        return this.f;
    }

    public final int hashCode() {
        int d = AbstractC8232w42.d(this.f, AbstractC8232w42.d(this.e, AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
        String str = this.g;
        int hashCode = (d + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.h;
        int d2 = AbstractC8232w42.d(this.n, AbstractC8232w42.d(this.m, AbstractC8232w42.d(this.l, AbstractC8232w42.d(this.k, AbstractC8232w42.d(this.j, AbstractC2628Zg2.h((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.i), 31), 31), 31), 31), 31);
        List list = this.o;
        int d3 = AbstractC8232w42.d(this.q, AbstractC8232w42.d(this.p, (d2 + (list == null ? 0 : list.hashCode())) * 31, 31), 31);
        C6794qK c6794qK = this.r;
        return d3 + (c6794qK != null ? c6794qK.hashCode() : 0);
    }

    public final List i() {
        return this.m;
    }

    public final boolean j() {
        return (this.a.isEmpty() ^ true) || (this.k.isEmpty() ^ true) || (this.d.isEmpty() ^ true) || (this.q.isEmpty() ^ true);
    }

    public final boolean k() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty() && this.j.isEmpty() && !this.i && this.g == null && this.h == null && this.k.isEmpty() && this.l.isEmpty() && this.m.isEmpty() && this.n.isEmpty() && this.o == null && this.p.isEmpty() && this.q.isEmpty() && this.r == null;
    }

    public final String toString() {
        return "CodeTurn(blocks=" + this.a + ", reads=" + this.b + ", greps=" + this.c + ", deletes=" + this.d + ", notes=" + this.e + ", remembers=" + this.f + ", ask=" + this.g + ", done=" + this.h + ", list=" + this.i + ", searches=" + this.j + ", writes=" + this.k + ", readUrls=" + this.l + ", runs=" + this.m + ", looks=" + this.n + ", plan=" + this.o + ", stepsDone=" + this.p + ", appends=" + this.q + ", cut=" + this.r + ")";
    }
}
