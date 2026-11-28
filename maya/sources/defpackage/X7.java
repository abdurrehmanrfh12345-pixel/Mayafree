package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class X7 {
    public final C3233c6 a;
    public final String b;
    public final W7 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public X7(C3233c6 c3233c6, String str, W7 w7, String str2, String str3, boolean z, String str4, boolean z2, boolean z3) {
        this.a = c3233c6;
        this.b = str;
        this.c = w7;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = str4;
        this.h = z2;
        this.i = z3;
    }

    public final X7 a(String str) {
        Set set = AbstractC7016rD0.a;
        boolean contains = AbstractC7016rD0.a.contains(str);
        return contains == this.h ? this : new X7(this.a, this.b, this.c, this.d, this.e, this.f, this.g, contains, this.i);
    }

    public final boolean b() {
        return TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(this.a.b).toString(), '/'), "maya-plan://agentic");
    }

    public final String c() {
        C3233c6 c3233c6 = this.a;
        return SK.R(TK.m(c3233c6.b, this.f ? "auto:free" : c3233c6.c, c3233c6.d, Boolean.valueOf(c3233c6.e), Integer.valueOf(this.b.hashCode()), Boolean.valueOf(this.d.length() > 0), c3233c6.l, c3233c6.m, Boolean.valueOf(c3233c6.n), this.c.b), "|", null, null, null, 62);
    }

    public final String d() {
        C3233c6 c3233c6 = this.a;
        return SK.R(TK.m(Boolean.valueOf(c3233c6.f), c3233c6.g), "|", null, null, null, 62);
    }

    public final String e() {
        return AbstractC3830eU.l(c(), "|", d(), "|", h());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X7)) {
            return false;
        }
        X7 x7 = (X7) obj;
        return TX2.b(this.a, x7.a) && TX2.b(this.b, x7.b) && TX2.b(this.c, x7.c) && TX2.b(this.d, x7.d) && TX2.b(this.e, x7.e) && this.f == x7.f && TX2.b(this.g, x7.g) && this.h == x7.h && this.i == x7.i;
    }

    public final String f() {
        return this.f ? "" : this.a.c;
    }

    public final int g() {
        C3233c6 c3233c6 = this.a;
        String str = c3233c6.h;
        int[] D = AbstractC8195vw.D(6);
        int length = D.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            int i3 = D[i2];
            if (AbstractC4244g8.a(i3).equals(str)) {
                i = i3;
                break;
            }
            i2++;
        }
        if (i == 0) {
            i = 1;
        }
        if ((i == 2 || i == 3) && !this.h) {
            return 1;
        }
        if ((i == 2 || i == 3) && this.g.length() > 0) {
            return 3;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 2 && AbstractC2396Xa2.p(this.e)) {
            return 1;
        }
        if (i == 5) {
            C5744m71 c5744m71 = C3654dm1.h;
            if (!AbstractC1564Pa2.x(c3233c6.b, "openrouter.ai", true)) {
                return 1;
            }
        }
        if (i == 4 || i == 5) {
            return 1;
        }
        if (i != 6 || (this.i && b())) {
            return i;
        }
        return 1;
    }

    public final String h() {
        String str;
        int g = g();
        C3233c6 c3233c6 = this.a;
        String R = SK.R(TK.m(AbstractC4244g8.a(g), c3233c6.i, c3233c6.j, Integer.valueOf(this.e.hashCode()), this.g), "|", null, null, null, 62);
        if (g() == 6) {
            str = "|" + c3233c6.k;
        } else {
            str = "";
        }
        return AbstractC5894mj.j(R, str);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i((this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31)) * 31, this.d, 31), this.e, 31), 31, this.f), this.g, 31), 31, this.h);
    }

    public final String toString() {
        String str = this.a.c;
        int g = g();
        String str2 = this.b.length() == 0 ? "none" : "set";
        String str3 = this.d.length() == 0 ? "none" : "set";
        String str4 = this.e.length() == 0 ? "none" : "set";
        StringBuilder g2 = AbstractC8232w42.g("AgenticSetup(model=", str, " voice=");
        g2.append(AbstractC4244g8.a(g));
        g2.append(" llmKey=");
        g2.append(str2);
        g2.append(" rules=");
        g2.append(this.c);
        g2.append(" deepgram=");
        g2.append(str3);
        g2.append(" hunterTts=");
        g2.append(str4);
        g2.append(" ultraAllowed=");
        g2.append(this.i);
        g2.append(" autoModel=");
        g2.append(this.f);
        g2.append(" localPack=");
        g2.append(this.g);
        g2.append(" hunterReads=");
        return YK1.c(g2, this.h, ")");
    }

    public /* synthetic */ X7(C3233c6 c3233c6, String str, W7 w7, String str2, boolean z, String str3, boolean z2, int i) {
        this(c3233c6, str, w7, "", str2, (i & 32) != 0 ? false : z, str3, true, z2);
    }
}
