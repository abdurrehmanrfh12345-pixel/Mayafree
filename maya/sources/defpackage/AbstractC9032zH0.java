package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: zH0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9032zH0 {
    public static final List a = TK.m("sau", "hazaar", "hazar", "hajar", "hajaar", "hundred", "thousand", "सौ", "हजार", "हज़ार");
    public static final List b = TK.m("auto", "apne aap", "barabar", "baraabar", "meri rating", "mere level", "mere jitna", "mere jitni", "meri tarah", "ऑटो", "ओटो", "अपने आप", "बराबर", "मेरी रेटिंग", "मेरे लेवल", "मेरे जितना");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.util.Collection, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [H30] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    public static C8782yH0 a(ArrayList arrayList) {
        ?? r1;
        boolean z;
        boolean z2 = true;
        if (arrayList != null) {
            r1 = new ArrayList();
            for (Object obj : arrayList) {
                if (!AbstractC2396Xa2.p((String) obj)) {
                    r1.add(obj);
                }
            }
        } else {
            r1 = 0;
        }
        if (r1 == 0) {
            r1 = H30.N;
        }
        if (r1.isEmpty()) {
            return new C8782yH0(true, true);
        }
        if (!r1.isEmpty()) {
            Iterator it = r1.iterator();
            while (it.hasNext()) {
                if (c((String) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!r1.isEmpty()) {
            loop1: for (String str : r1) {
                String b2 = b(str);
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC1564Pa2.x(b2, b((String) it2.next()), false)) {
                            break loop1;
                        }
                    }
                }
                if (c(str)) {
                    break;
                }
            }
        }
        z2 = false;
        return new C8782yH0(z, z2);
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (2406 <= charAt && charAt < 2416) {
                sb.append((char) (charAt - 2358));
            } else if (charAt != 2364) {
                if (charAt == 2395) {
                    sb.append((char) 2332);
                } else {
                    sb.append(charAt);
                }
            }
        }
        return sb.toString();
    }

    public static boolean c(String str) {
        String b2 = b(str);
        if (Pattern.compile("\\d{3,}").matcher(b2).find() || Pattern.compile("\\d(\\.\\d)?\\s?k\\b").matcher(b2).find()) {
            return true;
        }
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Pattern.compile("(^|[^\\p{L}\\p{M}])" + Pattern.quote(b((String) it.next())) + "($|[^\\p{L}\\p{M}])").matcher(b2).find()) {
                    return true;
                }
            }
        }
        return false;
    }
}
