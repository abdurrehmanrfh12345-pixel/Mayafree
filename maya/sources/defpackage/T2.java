package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class T2 {
    public static final Set a = AbstractC7835uU1.h("ad", "ads", "sponsored", "advertisement", "advert", "promoted", "promoted video", "प्रायोजित", "विज्ञापन", "विज्ञापित");
    public static final Set b = AbstractC7835uU1.h("install", "learn more", "shop now", "visit site", "visit advertiser", "sign up", "order now", "book now", "get offer", "download app", "और जानें", "इंस्टॉल करें");
    public static final List c = TK.m("sponsored", "advertisement", "advertiser");
    public static final List d = TK.m("प्रायोजित", "विज्ञापन", "विज्ञापित");

    public static boolean a(String str) {
        String b2 = b(str);
        if (b2 == null) {
            return false;
        }
        if (!a.contains(b2) && !b.contains(b2)) {
            List list = d;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(b2, (String) it.next(), false)) {
                        break;
                    }
                }
            }
            List<String> list2 = c;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            loop0: for (String str2 : list2) {
                int i = 0;
                while (true) {
                    int L = AbstractC1564Pa2.L(b2, str2, i, false, 4);
                    if (L < 0) {
                        break;
                    }
                    Character H = AbstractC1564Pa2.H(L - 1, b2);
                    Character H2 = AbstractC1564Pa2.H(str2.length() + L, b2);
                    if ((H == null || (!Character.isLetterOrDigit(H.charValue()) && H.charValue() != '_')) && (H2 == null || (!Character.isLetterOrDigit(H2.charValue()) && H2.charValue() != '_'))) {
                        break loop0;
                    }
                    i = L + 1;
                }
            }
            return false;
        }
        return true;
    }

    public static String b(String str) {
        String str2;
        String obj;
        String obj2;
        if (str != null && (obj = AbstractC1564Pa2.s0(str).toString()) != null) {
            char[] charArray = " ·•‧・|-–—:".toCharArray();
            String t0 = AbstractC1564Pa2.t0(obj, Arrays.copyOf(charArray, charArray.length));
            if (t0 != null && (obj2 = AbstractC1564Pa2.s0(t0).toString()) != null) {
                str2 = obj2.toLowerCase(Locale.ROOT);
                if (str2 == null && str2.length() > 0) {
                    return str2;
                }
            }
        }
        str2 = null;
        return str2 == null ? null : null;
    }
}
