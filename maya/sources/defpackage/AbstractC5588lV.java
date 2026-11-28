package defpackage;

import java.util.regex.Pattern;

/* renamed from: lV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5588lV {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.DOT_MATCHES_ALL;
        a = new C6534pH1("<a[^>]+class=\"result__a\"[^>]*href=\"([^\"]+)\"[^>]*>(.*?)</a>", enumC6784qH1);
        b = new C6534pH1("<a[^>]+href=\"([^\"]+)\"[^>]*class=['\"]result-link['\"][^>]*>(.*?)</a>", enumC6784qH1);
        c = new C6534pH1("class=\"result__snippet\"[^>]*>(.*?)</a>", enumC6784qH1);
        d = new C6534pH1("class=['\"]result-snippet['\"][^>]*>(.*?)</td>", enumC6784qH1);
        e = new C6534pH1("<[^>]+>");
    }

    public static String a(String str) {
        return AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(e.g(str, ""), "&amp;", "&", false), "&quot;", "\"", false), "&#39;", "'", false), "&#x27;", "'", false), "&lt;", "<", false), "&gt;", ">", false), "&nbsp;", " ", false)).replaceAll(" ")).toString();
    }
}
