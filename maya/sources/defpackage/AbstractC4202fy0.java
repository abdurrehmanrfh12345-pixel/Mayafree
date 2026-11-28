package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: fy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4202fy0 {
    public static final List a = TK.m("instal", "instol", "downlo", "downlod", "daunlo", "dounlo", "inistal");
    public static final C6534pH1 b = new C6534pH1("(^| )(play|ple|plei|pley|pile) ?(store|stor|istor|estor)( |$)");
    public static final Set c = AbstractC7835uU1.h("nahi", "nahin", "nhi", "naheen", "mat", "ruko", "ruk", "rukna", "rehne", "rahne", "cancel", "kainsal", "no", "stop", "chhodo", "chodo", "chhod");
    public static final List d = TK.m("dow", "dau", "dou", "dao", "daw");

    public static boolean a(String str, String str2) {
        ArrayList d2 = d(str);
        if (d2.isEmpty()) {
            return false;
        }
        if (!d2.isEmpty()) {
            Iterator it = d2.iterator();
            while (it.hasNext()) {
                if (c((String) it.next())) {
                    return true;
                }
            }
        }
        if (b.a(SK.R(d2, " ", null, null, null, 62))) {
            return true;
        }
        return (AbstractC2396Xa2.p(str2) ^ true) && AbstractC5749m82.d(str2, d2);
    }

    public static String b(String str, String str2) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if ((i <= 0 || (!AbstractC1564Pa2.y("aeiou", charAt) && !AbstractC1564Pa2.y(str2, charAt))) && (sb.length() <= 0 || sb.charAt(sb.length() - 1) != charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static boolean c(String str) {
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (str.length() < 5) {
            return false;
        }
        if (AbstractC2396Xa2.u(str, "in", false) && AbstractC2396Xa2.u(b(str, ""), "instl", false)) {
            return true;
        }
        List list2 = d;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (AbstractC2396Xa2.u(str, (String) it2.next(), false)) {
                    if (AbstractC2396Xa2.u(b(str, "wv"), "dnl", false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ArrayList d(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
