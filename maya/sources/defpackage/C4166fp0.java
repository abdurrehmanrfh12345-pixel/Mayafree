package defpackage;

import java.util.LinkedHashMap;

/* renamed from: fp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4166fp0 {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;
    public static final C6534pH1 f;
    public static final C6534pH1 g;
    public static final C6534pH1 h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("<link\\b[^>]*>", enumC6784qH1);
        b = new C6534pH1("<script\\b[^>]*\\bsrc\\s*=\\s*[\"']([^\"']+)[\"'][^>]*>\\s*</script\\s*>", enumC6784qH1);
        c = new C6534pH1("\\bhref\\s*=\\s*[\"']([^\"']+)[\"']", enumC6784qH1);
        d = new C6534pH1("\\brel\\s*=\\s*[\"']?stylesheet\\b", enumC6784qH1);
        e = new C6534pH1("<meta\\b[^>]*\\bname\\s*=\\s*[\"']viewport[\"']", enumC6784qH1);
        f = new C6534pH1("<meta\\b[^>]*\\bcharset", enumC6784qH1);
        g = new C6534pH1("<head\\b[^>]*>", enumC6784qH1);
        h = new C6534pH1("([^\\{\\}]+)\\{([^\\{\\}]*)\\}");
        i = new C6534pH1("(^|[\\s,>+~])(button|a)\\b|\\.(btn|button|nav-toggle|menu-toggle|hamburger|burger|cta|link|tab|chip|fab)\\b|role\\s*=\\s*[\"']?button", enumC6784qH1);
        j = new C6534pH1("<html\\b[^>]*>", enumC6784qH1);
    }

    public static C6534pH1 a(String str) {
        return new C6534pH1(AbstractC1815Rl1.g("(?:^|[;\\{\\s])", str, "\\s*:\\s*([0-9]+)\\s*px"), EnumC6784qH1.IGNORE_CASE);
    }

    public static final boolean b(String str) {
        return AbstractC2396Xa2.u(str, "http://", true) || AbstractC2396Xa2.u(str, "https://", true) || AbstractC2396Xa2.u(str, "//", false) || AbstractC2396Xa2.u(str, "data:", true);
    }

    public static String c(String str, LinkedHashMap linkedHashMap) {
        String f2 = b.f(a.f(str, new C5238k6(linkedHashMap, 1)), new C5238k6(linkedHashMap, 2));
        boolean z = !e.a(f2);
        boolean z2 = !f.a(f2);
        if (!z && !z2) {
            return f2;
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append("\n    <meta charset=\"utf-8\">");
        }
        if (z) {
            sb.append("\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">");
        }
        String sb2 = sb.toString();
        C3577dT0 b2 = C6534pH1.b(g, f2);
        if (b2 != null) {
            return AbstractC3830eU.j(f2.substring(0, b2.b().O + 1), sb2, f2.substring(b2.b().O + 1));
        }
        C3577dT0 b3 = C6534pH1.b(j, f2);
        return b3 != null ? AbstractC3830eU.l(f2.substring(0, b3.b().O + 1), "\n<head>", sb2, "\n</head>", f2.substring(b3.b().O + 1)) : AbstractC3830eU.k("<head>", sb2, "\n</head>\n", f2);
    }
}
