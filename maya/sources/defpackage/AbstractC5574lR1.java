package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: lR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5574lR1 {
    public static final List a = TK.m("search", "खोज", "सर्च", "शोध", "অনুসন্ধান", "খুঁজ", "সার্চ", "تلاش");
    public static final List b = TK.m("voice", "mic", "speak", "clear", "close", "cancel", "back", "history", "recent", "वॉइस", "बोलकर", "ভয়েস");
    public static final List c = TK.m("voice", "mic", "close", "clear", "back", "cancel", "history", "result", "suggest", "filter");

    public static boolean a(String str) {
        String c2 = AbstractC4767iD0.c(str);
        if (c2.length() == 0 || c2.length() > 40) {
            return false;
        }
        List<String> d0 = AbstractC1564Pa2.d0(c2, new char[]{' '}, 0, 6);
        if (!d0.isEmpty()) {
            for (String str2 : d0) {
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC2396Xa2.u(str2, (String) it.next(), false)) {
                            return false;
                        }
                    }
                }
            }
        }
        if (AbstractC2396Xa2.u((String) d0.get(0), "search", false)) {
            return true;
        }
        if (!d0.isEmpty()) {
            for (String str3 : d0) {
                List F = SK.F(a, 1);
                if (!F.isEmpty()) {
                    Iterator it2 = F.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.u(str3, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
}
