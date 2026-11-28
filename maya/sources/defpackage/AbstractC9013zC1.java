package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: zC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9013zC1 {
    public static final Set a = AbstractC7835uU1.h("ko", "ka", "ki", "ke", "me", "mein", "pe", "par", "se", "aur", "ya", "to", "do", "de", "dedo", "kar", "karo", "karna", "kardo", "hai", "hain", "ho", "jao", "lo", "le", "na", "ab", "phir", "fir", "zara", "please", "plz", "mera", "meri", "mere", "tera", "teri", "apna", "apni", "ek", "sa", "si", "the", "a", "an", "to", "for", "and", "or", "my", "me", "please", "can", "you", "just", "now", "then", "it", "that", "this", "with", "of", "in", "on");
    public static final Set b = AbstractC7835uU1.h("call", "dial", "ring", "message", "msg", "text", "whatsapp", "wa", "sms", "email", "mail", "send", "bhejo", "bhej", "bhejna", "bhejdo", "likho", "likh", "search", "dhoondo", "dhundo", "play", "chalao", "bajao", "kholo", "open", "post", "share", "remind", "record", "delete", "hatao");

    public static C8763yC1 a(String str, List list) {
        String d = d(str);
        if (AbstractC2396Xa2.p(d)) {
            return null;
        }
        C0893Io2 c0893Io2 = new C0893Io2(XT1.f(XT1.f(new C6390oi(list, 1), C5690lu1.n0), new C3334cV0(d, 18)), new C3334cV0(d, 19));
        C7107ra c7107ra = new C7107ra(new C8403wl1(12), 21);
        List n = XT1.n(c0893Io2);
        XK.v(n, c7107ra);
        Iterator it = ((ArrayList) n).iterator();
        C1727Qp1 c1727Qp1 = (C1727Qp1) (!it.hasNext() ? null : it.next());
        if (c1727Qp1 != null) {
            return (C8763yC1) c1727Qp1.N;
        }
        return null;
    }

    public static C8763yC1 b(C8763yC1 c8763yC1, String str, List list, boolean z, long j) {
        String d = d(str);
        if (c8763yC1 == null) {
            AbstractC5857mZ2.a(16);
            c8763yC1 = new C8763yC1("p_".concat(Long.toString(d.hashCode() & 4294967295L, 16)), AbstractC8195vw.h(str, 120), d, H30.N, 0, 0, 0, 0L);
        }
        if (!z || !(!list.isEmpty())) {
            list = c8763yC1.d;
        }
        return new C8763yC1(c8763yC1.a, c8763yC1.b, c8763yC1.c, list, c8763yC1.e + (z ? 1 : 0), c8763yC1.f + (!z ? 1 : 0), z ? 0 : c8763yC1.g + 1, j);
    }

    public static boolean c(String str, String str2) {
        Set f = f(str);
        Set f2 = f(str2);
        if (!f.isEmpty() && !f2.isEmpty()) {
            if (e(str, str2) >= 0.6d) {
                return true;
            }
            if (f.size() >= 2 && f2.size() >= 2) {
                Set e = AbstractC7835uU1.e(f, f2);
                Set e2 = AbstractC7835uU1.e(f2, f);
                if (e.size() <= 1 && e2.size() <= 1) {
                    LinkedHashSet f3 = AbstractC7835uU1.f(e, e2);
                    if (!f3.isEmpty()) {
                        Iterator it = f3.iterator();
                        while (it.hasNext()) {
                            if (b.contains((String) it.next())) {
                                return false;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static String d(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC1815Rl1.l("[^\\p{L}\\p{M}\\p{Nd} ]", str.toLowerCase(Locale.ROOT), " "), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str2 = (String) next;
            if (str2.length() > 1 && !a.contains(str2)) {
                arrayList2.add(next);
            }
        }
        return SK.R(SK.j0(SK.E(arrayList2)), " ", null, null, null, 62);
    }

    public static double e(String str, String str2) {
        Set f = f(str);
        Set f2 = f(str2);
        if (f.isEmpty() || f2.isEmpty()) {
            return 0.0d;
        }
        Set set = f;
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (f2.contains((String) it.next()) && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        double d = i;
        return d / ((f2.size() + f.size()) - d);
    }

    public static Set f(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        return SK.t0(arrayList);
    }
}
