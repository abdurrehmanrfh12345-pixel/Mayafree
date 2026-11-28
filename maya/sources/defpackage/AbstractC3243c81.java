package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: c81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3243c81 {
    public static final C6534pH1 a = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final Set b = AbstractC7835uU1.h("the", "and", "for", "was", "are", "you", "your", "with", "that", "this", "have", "has", "had", "what", "when", "where", "who", "how", "why", "did", "does", "not", "but", "his", "her", "its", "our", "their", "from", "about", "into", "over", "than", "then", "there", "here", "all", "any", "can", "will", "would", "should", "could", "been", "being", "hai", "hain", "tha", "thi", "hoon", "ho", "hu", "hun", "kya", "kaun", "kab", "kaha", "kahan", "kaise", "kyu", "kyun", "mera", "meri", "mere", "tera", "teri", "tere", "uska", "uski", "unka", "aap", "tum", "main", "hum", "yeh", "ye", "woh", "wo", "koi", "kuch", "sab", "aur", "par", "bhi", "toh", "to", "se", "ka", "ki", "ke", "ko", "me", "mein", "pe", "ne", "hi", "na", "nahi", "haan", "raha", "rahi", "rahe", "kar", "karo", "karna", "gaya", "gayi", "wala", "wali", "bata", "batao", "yaad", "bhool", "bhulo", "bhula", "bhoolo", "forget", "delete", "hatao", "hata", "remove", "nikalo", "baat", "baare", "wale", "walo", "about");

    public static List a(String str, ArrayList arrayList, int i, SI1 si1) {
        List c = c(str, arrayList, arrayList.size(), si1);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : c) {
            if (((C2742a81) obj).b >= 1.0d) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return H30.N;
        }
        Iterator it = arrayList2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double d = ((C2742a81) it.next()).b;
        while (it.hasNext()) {
            d = Math.max(d, ((C2742a81) it.next()).b);
        }
        return XT1.m(new C0893Io2(XT1.l(XT1.f(new C6390oi(arrayList2, 1), new C2993b81(d)), i), P31.q0));
    }

    public static ArrayList b(String str, ArrayList arrayList, int i, SI1 si1) {
        List c = c(str, arrayList, i, si1);
        ArrayList arrayList2 = new ArrayList(UK.t(c, 10));
        Iterator it = c.iterator();
        while (it.hasNext()) {
            arrayList2.add(((C2742a81) it.next()).a);
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0077, code lost:
    
        if (r8 == null) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List c(String str, ArrayList arrayList, int i, SI1 si1) {
        Set<String> d;
        SI1 si12 = si1;
        HashSet d2 = d(str);
        boolean isEmpty = d2.isEmpty();
        H30 h30 = H30.N;
        if (isEmpty || arrayList.isEmpty()) {
            return h30;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            if (si12 != null) {
                HashMap hashMap = si12.a;
                long j = o71.a;
                C1727Qp1 c1727Qp1 = (C1727Qp1) hashMap.get(Long.valueOf(j));
                String str2 = o71.b + "\u0000" + o71.c;
                if (c1727Qp1 == null || !TX2.b(c1727Qp1.N, str2)) {
                    HashSet d3 = d(str2);
                    hashMap.put(Long.valueOf(j), new C1727Qp1(str2, d3));
                    d = d3;
                } else {
                    d = (Set) c1727Qp1.O;
                }
            }
            StringBuilder i2 = AbstractC1815Rl1.i(o71.b, "\u0000");
            i2.append(o71.c);
            d = d(i2.toString());
            Iterator it2 = d2.iterator();
            double d4 = 0.0d;
            while (it2.hasNext()) {
                String str3 = (String) it2.next();
                if (d.contains(str3)) {
                    d4 += 1.0d;
                } else if (str3.length() >= 4) {
                    for (String str4 : d) {
                        if (str4.length() >= 4 && (AbstractC2396Xa2.u(str4, str3, false) || AbstractC2396Xa2.u(str3, str4, false))) {
                            d4 += 0.5d;
                            break;
                        }
                    }
                }
            }
            if (d4 > 0.0d) {
                arrayList2.add(new C2742a81(o71, d4, (o71.g * 0.3d) + d4));
            }
            si12 = si1;
        }
        if (arrayList2.isEmpty()) {
            return h30;
        }
        XK.v(arrayList2, new C7107ra(new C4528hG0(19), 17));
        return arrayList2.size() > i ? new ArrayList(arrayList2.subList(0, i)) : arrayList2;
    }

    public static HashSet d(String str) {
        List h = a.h(0, str.toLowerCase(Locale.ROOT));
        HashSet hashSet = new HashSet();
        for (Object obj : h) {
            String str2 = (String) obj;
            if (str2.length() > 2 && !b.contains(str2)) {
                hashSet.add(obj);
            }
        }
        return hashSet;
    }
}
