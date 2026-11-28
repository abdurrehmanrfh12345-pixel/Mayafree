package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class N72 {
    public static final List a = TK.m("speaker", "handsfree", "स्पीकर", "स्पिकर");
    public static final Set b = AbstractC7835uU1.h("on", "enable", "enabled", "chalu", "chaalu", "चालू", "ऑन");
    public static final Set c = AbstractC7835uU1.h("off", "disable", "disabled", "band", "बंद", "ऑफ", "ऑफ़");

    public static L72 a(String str, K72 k72) {
        int C = AbstractC8195vw.C(c(str, k72));
        if (C == 0) {
            return L72.P;
        }
        if (C == 1 || C == 2) {
            return L72.N;
        }
        if (C == 3) {
            return L72.O;
        }
        throw new RuntimeException();
    }

    public static String b(String str) {
        return AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC1815Rl1.l("[^\\p{L}\\p{M}\\p{Nd} ]", AbstractC2396Xa2.s(AbstractC2396Xa2.s(str.toLowerCase(Locale.ROOT), "\u200c", "", false), "\u200d", "", false), " ")).replaceAll(" ")).toString();
    }

    public static int c(String str, K72 k72) {
        if (str == null) {
            str = "";
        }
        String b2 = b(str);
        if (b2.length() == 0) {
            return 1;
        }
        if (k72.e.contains(b2)) {
            return 4;
        }
        if (k72.d.contains(b2)) {
            return 3;
        }
        if (k72.f.contains(b2)) {
            return 2;
        }
        List<String> d0 = AbstractC1564Pa2.d0(b2, new char[]{' '}, 0, 6);
        if (d0.size() <= 4 && !d0.isEmpty()) {
            for (String str2 : d0) {
                List list = a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC1564Pa2.x(str2, (String) it.next(), false)) {
                            if (!d0.isEmpty()) {
                                Iterator it2 = d0.iterator();
                                while (it2.hasNext()) {
                                    if (c.contains((String) it2.next())) {
                                        return 4;
                                    }
                                }
                            }
                            if (!d0.isEmpty()) {
                                Iterator it3 = d0.iterator();
                                while (it3.hasNext()) {
                                    if (b.contains((String) it3.next())) {
                                        return 3;
                                    }
                                }
                            }
                            return 2;
                        }
                    }
                }
            }
        }
        return 1;
    }
}
