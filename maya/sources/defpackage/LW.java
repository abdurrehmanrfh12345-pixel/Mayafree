package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class LW {
    public static final Set a = AbstractC7835uU1.h("delivered", "read", "sent", "pending", "sending", "seen");
    public static final List b = TK.m("डिलीवर", "पढ़ा", "भेजा", "भेज दिया");
    public static final List c = TK.m("for everyone", "for all", "सभी के लिए", "सबके लिए");
    public static final List d = TK.m("for me", "for myself", "मेरे लिए", "अपने लिए");
    public static final Set e = AbstractC7835uU1.h("delete", "delete message", "delete messages", "डिलीट", "डिलीट करें", "मिटाएं", "हटाएं");
    public static final Set f = AbstractC7835uU1.h("cancel", "no", "रद्द करें", "रद्द", "नहीं");
    public static final List g = TK.m("you deleted this message", "this message was deleted", "you deleted this", "message deleted", "आपने यह मैसेज डिलीट कर दिया", "यह मैसेज डिलीट कर दिया गया", "आपने इस मैसेज को डिलीट कर दिया", "इस मैसेज को डिलीट कर दिया गया");

    public static boolean a(String str) {
        String e2 = e(str);
        if (e2.length() > 0) {
            Set set = f;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (e2.equals((String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(String str) {
        String e2 = e(str);
        if (e2.length() == 0) {
            return false;
        }
        List list = c;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(e2, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(String str) {
        String e2 = e(str);
        if (e2.length() == 0 || b(e2)) {
            return false;
        }
        List list = d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(e2, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static Boolean d(IW iw, int i) {
        String str = iw.e;
        if (i <= 0) {
            return f(str);
        }
        int i2 = i - iw.c;
        int i3 = (int) (i * 0.04f);
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = iw.b;
        return i4 - i2 > i3 ? Boolean.TRUE : i2 - i4 > i3 ? Boolean.FALSE : f(str);
    }

    public static String e(String str) {
        return AbstractC1815Rl1.l("\\s+", AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static Boolean f(String str) {
        if (AbstractC2396Xa2.p(str)) {
            return null;
        }
        List p = AbstractC8195vw.p("[^\\p{L}\\p{Nd}]+", 0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        Set set = a;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (arrayList.contains((String) it.next())) {
                    return Boolean.TRUE;
                }
            }
        }
        List list = b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (AbstractC1564Pa2.x(str, (String) it2.next(), false)) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }
}
