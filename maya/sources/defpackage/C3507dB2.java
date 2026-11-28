package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: dB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3507dB2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final boolean m;
    public final Boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final int s;
    public final int t;
    public final boolean u;
    public final String v;
    public final List w;
    public final int x;
    public final boolean y;
    public static final Set z = AbstractC7835uU1.h("submit", "button", "reset", "image");
    public static final List A = TK.m("select", "choose", "--", "pick", "चुनें");

    public C3507dB2(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z2, Boolean bool, boolean z3, boolean z4, boolean z5, boolean z6, int i2, int i3, boolean z7, String str12, List list, int i4, boolean z8) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
        this.m = z2;
        this.n = bool;
        this.o = z3;
        this.p = z4;
        this.q = z5;
        this.r = z6;
        this.s = i2;
        this.t = i3;
        this.u = z7;
        this.v = str12;
        this.w = list;
        this.x = i4;
        this.y = z8;
    }

    public final String a() {
        Object obj;
        String obj2;
        int C = AbstractC8195vw.C(c());
        String str = this.i;
        String str2 = this.h;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.e;
        Iterator it = ((C == 3 || C == 4) ? TK.m(str3, str5, str4, str2, str) : TK.m(str5, str4, str3, str2, str)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!AbstractC2396Xa2.p((String) obj)) {
                break;
            }
        }
        String str6 = (String) obj;
        return (str6 == null || (obj2 = AbstractC1564Pa2.s0(str6).toString()) == null) ? "" : AbstractC1564Pa2.p0(80, obj2);
    }

    public final boolean b() {
        return c() == 1 || c() == 3 || c() == 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0084, code lost:
    
        if (defpackage.TX2.b(r1, "button") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        if (defpackage.TX2.b(r1, "link") != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int c() {
        String str = this.b;
        if (TX2.b(str, "select")) {
            return 3;
        }
        boolean b = TX2.b(str, "input");
        String str2 = this.c;
        if (!b || (!TX2.b(str2, "checkbox") && !TX2.b(str2, "radio"))) {
            if (!TX2.b(str, "input") || !z.contains(str2)) {
                int i = 1;
                if (!TX2.b(str, "input") && !TX2.b(str, "textarea") && !TX2.b(str, "editable")) {
                    String str3 = this.d;
                    if (!TX2.b(str3, "checkbox") && !TX2.b(str3, "radio") && !TX2.b(str3, "switch")) {
                        if (!TX2.b(str3, "textbox")) {
                            i = 5;
                            if (TX2.b(str, "a")) {
                            }
                        }
                    }
                }
                return i;
            }
            return 4;
        }
        return 2;
    }

    public final String d() {
        List m = TK.m(this.e, this.g, this.h, this.i, this.f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : m) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        return SK.R(arrayList, " | ", null, null, null, 62);
    }

    public final boolean e() {
        int i;
        if (c() != 3 || (i = this.x) < 0 || this.y) {
            return false;
        }
        String str = (String) SK.N(i, this.w);
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (i != 0) {
            return true;
        }
        if (lowerCase.length() != 0) {
            List list = A;
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(lowerCase, (String) it.next(), false)) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3507dB2)) {
            return false;
        }
        C3507dB2 c3507dB2 = (C3507dB2) obj;
        return this.a == c3507dB2.a && TX2.b(this.b, c3507dB2.b) && TX2.b(this.c, c3507dB2.c) && TX2.b(this.d, c3507dB2.d) && TX2.b(this.e, c3507dB2.e) && TX2.b(this.f, c3507dB2.f) && TX2.b(this.g, c3507dB2.g) && TX2.b(this.h, c3507dB2.h) && TX2.b(this.i, c3507dB2.i) && TX2.b(this.j, c3507dB2.j) && TX2.b(this.k, c3507dB2.k) && TX2.b(this.l, c3507dB2.l) && this.m == c3507dB2.m && TX2.b(this.n, c3507dB2.n) && this.o == c3507dB2.o && this.p == c3507dB2.p && this.q == c3507dB2.q && this.r == c3507dB2.r && this.s == c3507dB2.s && this.t == c3507dB2.t && this.u == c3507dB2.u && TX2.b(this.v, c3507dB2.v) && TX2.b(this.w, c3507dB2.w) && this.x == c3507dB2.x && this.y == c3507dB2.y;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31), 31, this.m);
        Boolean bool = this.n;
        return Boolean.hashCode(this.y) + IB0.d(this.x, AbstractC8232w42.d(this.w, AbstractC2628Zg2.i(AbstractC2628Zg2.h(IB0.d(this.t, IB0.d(this.s, AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h((h + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31), 31), 31, this.u), this.v, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebElement(id=");
        sb.append(this.a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", role=");
        sb.append(this.d);
        sb.append(", label=");
        sb.append(this.e);
        sb.append(", text=");
        sb.append(this.f);
        sb.append(", placeholder=");
        sb.append(this.g);
        sb.append(", name=");
        sb.append(this.h);
        sb.append(", htmlId=");
        sb.append(this.i);
        sb.append(", autocomplete=");
        sb.append(this.j);
        sb.append(", inputMode=");
        sb.append(this.k);
        sb.append(", value=");
        sb.append(this.l);
        sb.append(", filled=");
        sb.append(this.m);
        sb.append(", checked=");
        sb.append(this.n);
        sb.append(", required=");
        sb.append(this.o);
        sb.append(", visible=");
        sb.append(this.p);
        sb.append(", disabled=");
        sb.append(this.q);
        sb.append(", readOnly=");
        sb.append(this.r);
        sb.append(", maxLength=");
        sb.append(this.s);
        sb.append(", form=");
        sb.append(this.t);
        sb.append(", submit=");
        sb.append(this.u);
        sb.append(", href=");
        sb.append(this.v);
        sb.append(", options=");
        sb.append(this.w);
        sb.append(", selectedIndex=");
        sb.append(this.x);
        sb.append(", selectedEmpty=");
        return YK1.c(sb, this.y, ")");
    }
}
