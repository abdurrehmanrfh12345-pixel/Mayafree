package defpackage;

/* renamed from: j82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4998j82 {
    public static final C6534pH1 a = new C6534pH1("\\[([^\\]\\[]+)\\]\\([^)\\s]*\\)");
    public static final C6534pH1 b = new C6534pH1("(?m)^[ \\t]*(?:[#>]+|[\\-*•][ \\t])[ \\t]*");
    public static final C6534pH1 c = new C6534pH1("[ \\t]+");
    public static final C6534pH1 d = new C6534pH1("(?:\\.\\s*)+\\.\\s");
    public static final C6534pH1 e = new C6534pH1("\\[[^\\]\\[\\n]+\\]:[ \\t]*");

    public static String a(String str) {
        Character ch;
        if (AbstractC2396Xa2.p(str)) {
            return "";
        }
        int i = 0;
        if (AbstractC1564Pa2.x(str, "```", false)) {
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (true) {
                int L = AbstractC1564Pa2.L(str, "```", i2, false, 4);
                if (L >= 0) {
                    sb.append((CharSequence) str, i2, L);
                    sb.append(' ');
                    int L2 = AbstractC1564Pa2.L(str, "```", L + 3, false, 4);
                    if (L2 < 0) {
                        break;
                    }
                    i2 = L2 + 3;
                } else {
                    sb.append((CharSequence) str, i2, str.length());
                    break;
                }
            }
            str = sb.toString();
        }
        String g = b.g(a.f(e.g(str, ""), RU1.o0), "");
        StringBuilder sb2 = new StringBuilder(g.length());
        while (i < g.length()) {
            int codePointAt = g.codePointAt(i);
            i += Character.charCount(codePointAt);
            if ((127744 <= codePointAt && codePointAt < 129792) || ((9728 <= codePointAt && codePointAt < 10176) || ((127462 <= codePointAt && codePointAt < 127488) || ((8592 <= codePointAt && codePointAt < 8704) || ((11008 <= codePointAt && codePointAt < 11264) || ((65024 <= codePointAt && codePointAt < 65040) || codePointAt == 8205 || codePointAt == 8419)))))) {
                sb2.append(' ');
            } else if (codePointAt != 42 && codePointAt != 96) {
                if (codePointAt == 10 || codePointAt == 13) {
                    int length = sb2.length() - 1;
                    if (length >= 0) {
                        while (true) {
                            int i3 = length - 1;
                            char charAt = sb2.charAt(length);
                            if (!AbstractC5857mZ2.c(charAt)) {
                                ch = Character.valueOf(charAt);
                                break;
                            }
                            if (i3 < 0) {
                                break;
                            }
                            length = i3;
                        }
                    }
                    ch = null;
                    if (ch != null && !AbstractC1564Pa2.y(".?!।", ch.charValue()) && ch.charValue() != ',' && ch.charValue() != ':') {
                        sb2.append('.');
                    }
                    sb2.append(' ');
                } else {
                    sb2.appendCodePoint(codePointAt);
                }
            }
        }
        return AbstractC1564Pa2.s0(d.g(c.g(sb2, " "), ". ")).toString();
    }
}
