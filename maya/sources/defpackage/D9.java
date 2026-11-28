package defpackage;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class D9 {
    public static final List a;
    public static final C6534pH1 b;

    static {
        Set singleton = Collections.singleton(EnumC6784qH1.IGNORE_CASE);
        a = TK.m(new C6534pH1("\\bapks?\\b", singleton), new C6534pH1("\\bandroid\\s*(?:apps?|application|aap)\\b", singleton), new C6534pH1("\\bandroid\\s+(?:ka|ke\\s+liye|wala|wali|me|mein)\\s+(?:app|aap)\\b", singleton), new C6534pH1("\\b(?:phone|mobile)\\s+(?:ka|ke\\s+liye|ki|wala|wali|me|mein|pe|par)\\s+(?:app|aap)\\b", singleton), new C6534pH1("\\bmobile\\s+(?:app|aap)\\b", singleton), new C6534pH1("\\binstall\\s+(?:hone|ho\\s+jaane|karne)\\s+wal[aie]\\s+(?:app|aap)\\b", singleton));
        b = new C6534pH1("\\b(?:website|web\\s*site|web\\s*page|webpage|landing\\s*page|html|portfolio|python|script|bot|flask|django|node(?:\\.?js)?|bash|shell|scraper)\\b", singleton);
    }
}
