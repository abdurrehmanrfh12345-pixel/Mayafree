package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class QX2 {
    public static String a(C3299cM1 c3299cM1, String str) {
        String str2;
        List list = c3299cM1.c;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RL1) it.next()).c);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        int indexOf = arrayList2.indexOf(str);
        if (indexOf >= 0 && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i = 1;
            if (1 <= size) {
                while (true) {
                    str2 = (String) arrayList2.get((indexOf + i) % arrayList2.size());
                    if (c3299cM1.x.contains(str2) && !TX2.b(str2, str)) {
                        if (i == size) {
                            break;
                        }
                        i++;
                    } else {
                        break;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public static Y52 b(C8683xt c8683xt, int i) {
        String str;
        String str2;
        String g;
        String str3;
        List c = c8683xt.c();
        String str4 = (String) c.get(Math.floorMod(i, c.size()));
        String str5 = c8683xt.c;
        String p0 = AbstractC1564Pa2.p0(40, PX2.c(AbstractC2396Xa2.p(str5) ? c8683xt.b : str5));
        if (AbstractC2396Xa2.p(p0)) {
            p0 = "business";
        }
        if (AbstractC2396Xa2.p(str5)) {
            str5 = "this business";
        }
        String lowerCase = str4.toLowerCase(Locale.ROOT);
        if (!AbstractC1564Pa2.x(lowerCase, "educat", false) && !AbstractC1564Pa2.x(lowerCase, "tip", false)) {
            if (AbstractC1564Pa2.x(lowerCase, "promo", false) || AbstractC1564Pa2.x(lowerCase, "offer", false)) {
                String str6 = (String) SK.M(c8683xt.g);
                if (str6 == null || (str3 = " - especially: ".concat(str6)) == null) {
                    str3 = "";
                }
                g = AbstractC3830eU.k("why choosing a good ", str5, " is worth it", str3);
            } else if (AbstractC1564Pa2.x(lowerCase, "testimon", false) || AbstractC1564Pa2.x(lowerCase, "proof", false) || AbstractC1564Pa2.x(lowerCase, "review", false)) {
                str = "the relief a customer feels when a ";
                str2 = " gets it right";
            } else {
                g = (AbstractC1564Pa2.x(lowerCase, "behind", false) || AbstractC1564Pa2.x(lowerCase, "bts", false)) ? "the care and unseen work behind a good ".concat(str5) : (AbstractC1564Pa2.x(lowerCase, "faq", false) || AbstractC1564Pa2.x(lowerCase, "question", false)) ? "clearing up the most common doubt people have about a ".concat(str5) : AbstractC3830eU.j(str4, ", as it matters to customers of a ", str5);
            }
            return new Y52(p0, g);
        }
        str = "one genuinely useful tip a customer of a ";
        str2 = " would thank you for";
        g = AbstractC1815Rl1.g(str, str5, str2);
        return new Y52(p0, g);
    }
}
