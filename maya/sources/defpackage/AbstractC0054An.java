package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: An, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0054An {
    public static final Map a = CP0.f(new C1727Qp1((char) 2309, "a"), new C1727Qp1((char) 2310, "aa"), new C1727Qp1((char) 2311, "i"), new C1727Qp1((char) 2312, "ii"), new C1727Qp1((char) 2313, "u"), new C1727Qp1((char) 2314, "uu"), new C1727Qp1((char) 2315, "ri"), new C1727Qp1((char) 2319, "e"), new C1727Qp1((char) 2320, "ai"), new C1727Qp1((char) 2323, "o"), new C1727Qp1((char) 2324, "au"), new C1727Qp1((char) 2321, "o"), new C1727Qp1((char) 2317, "e"));
    public static final Map b = CP0.f(new C1727Qp1((char) 2366, "aa"), new C1727Qp1((char) 2367, "i"), new C1727Qp1((char) 2368, "ii"), new C1727Qp1((char) 2369, "u"), new C1727Qp1((char) 2370, "uu"), new C1727Qp1((char) 2371, "ri"), new C1727Qp1((char) 2375, "e"), new C1727Qp1((char) 2376, "ai"), new C1727Qp1((char) 2379, "o"), new C1727Qp1((char) 2380, "au"), new C1727Qp1((char) 2377, "o"), new C1727Qp1((char) 2373, "e"));
    public static final Map c = CP0.f(new C1727Qp1((char) 2325, "k"), new C1727Qp1((char) 2326, "kh"), new C1727Qp1((char) 2327, "g"), new C1727Qp1((char) 2328, "gh"), new C1727Qp1((char) 2329, "n"), new C1727Qp1((char) 2330, "ch"), new C1727Qp1((char) 2331, "chh"), new C1727Qp1((char) 2332, "j"), new C1727Qp1((char) 2333, "jh"), new C1727Qp1((char) 2334, "n"), new C1727Qp1((char) 2335, "t"), new C1727Qp1((char) 2336, "th"), new C1727Qp1((char) 2337, "d"), new C1727Qp1((char) 2338, "dh"), new C1727Qp1((char) 2339, "n"), new C1727Qp1((char) 2340, "t"), new C1727Qp1((char) 2341, "th"), new C1727Qp1((char) 2342, "d"), new C1727Qp1((char) 2343, "dh"), new C1727Qp1((char) 2344, "n"), new C1727Qp1((char) 2346, "p"), new C1727Qp1((char) 2347, "ph"), new C1727Qp1((char) 2348, "b"), new C1727Qp1((char) 2349, "bh"), new C1727Qp1((char) 2350, "m"), new C1727Qp1((char) 2351, "y"), new C1727Qp1((char) 2352, "r"), new C1727Qp1((char) 2354, "l"), new C1727Qp1((char) 2357, "v"), new C1727Qp1((char) 2358, "sh"), new C1727Qp1((char) 2359, "sh"), new C1727Qp1((char) 2360, "s"), new C1727Qp1((char) 2361, "h"), new C1727Qp1((char) 2392, "k"), new C1727Qp1((char) 2393, "kh"), new C1727Qp1((char) 2394, "g"), new C1727Qp1((char) 2395, "j"), new C1727Qp1((char) 2396, "r"), new C1727Qp1((char) 2397, "rh"), new C1727Qp1((char) 2398, "f"), new C1727Qp1((char) 2399, "y"));
    public static final Set d = e("haan", "haa", "han", "hn", "aan", "haanji", "hanji", "ji", "hmm", "hm", "hum", "hun", "umm", "acha", "achha", "accha", "achcha", "ok", "oke", "okay", "okey", "theek", "thik", "sahi", "uh", "huh", "aha");
    public static final Set e = e("hai", "he", "hae", "hain");
    public static final Set f = e("theek", "thik", "sahi");
    public static final Set g = e("na", "nai", "nahi", "nahin", "nhi", "nehi", "mat", "no", "nope", "jo", "to", "ka", "ki", "ke", "ko", "ja", "tak", "aur", "par", "vo", "wo", "ye", "yeh", "mai", "main", "tum", "ap", "aap", "bolo", "suno", "sun");
    public static final Set h = e("ruko", "roko", "ruk", "rok", "rukiye", "rukjao", "bas", "chup", "stop", "wait", "vet");
    public static final Set i = e("baat", "bata", "batao", "rakh", "rakho", "top");
    public static final List j = TK.m(new C1727Qp1(e("ek"), e("minute", "minut", "minat", "mint")), new C1727Qp1(e("rehne", "rahne", "rene"), e("do")));
    public static final Set k = e("kya", "kia", "kiya", "kyu", "kyun", "kyon", "kaise", "kese", "kab", "kahan", "kaun", "kon", "kitna", "kitne", "kitni", "kitana", "kitane", "kitani", "kidhar", "what", "why", "how", "when", "where", "who");

    public static C9159zn a(String str) {
        ArrayList f2 = f(str);
        ArrayList arrayList = new ArrayList(UK.t(f2, 10));
        Iterator it = f2.iterator();
        while (it.hasNext()) {
            arrayList.add(d((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        int size = f(str).size();
        boolean z = false;
        if (arrayList2.isEmpty()) {
            return size == 0 ? new C9159zn(5, 0) : new C9159zn(4, size);
        }
        int max = Math.max(arrayList2.size(), size);
        if (!arrayList2.isEmpty()) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str2 = (String) it3.next();
                if (!i.contains(str2)) {
                    Set set = h;
                    if (!(set instanceof Collection) || !set.isEmpty()) {
                        Iterator it4 = set.iterator();
                        while (it4.hasNext()) {
                            if (c(str2, (String) it4.next())) {
                                return new C9159zn(2, max);
                            }
                        }
                    }
                }
            }
        }
        for (C1727Qp1 c1727Qp1 : j) {
            Set set2 = (Set) c1727Qp1.N;
            Set set3 = (Set) c1727Qp1.O;
            int size2 = arrayList2.size() - 1;
            for (int i2 = 0; i2 < size2; i2++) {
                Set set4 = set2;
                if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                    Iterator it5 = set4.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            break;
                        }
                        if (c((String) arrayList2.get(i2), (String) it5.next())) {
                            Set set5 = set3;
                            if (!(set5 instanceof Collection) || !set5.isEmpty()) {
                                Iterator it6 = set5.iterator();
                                while (it6.hasNext()) {
                                    if (c((String) arrayList2.get(i2 + 1), (String) it6.next())) {
                                        return new C9159zn(2, max);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        int i3 = 0;
        while (true) {
            if (i3 >= str.length()) {
                if (!arrayList2.isEmpty()) {
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        if (k.contains((String) it7.next())) {
                        }
                    }
                }
                if (max <= 4 && size == arrayList2.size()) {
                    if (!arrayList2.isEmpty()) {
                        Iterator it8 = arrayList2.iterator();
                        while (it8.hasNext()) {
                            if (g.contains((String) it8.next())) {
                                break;
                            }
                        }
                    }
                    boolean isEmpty = arrayList2.isEmpty();
                    Set set6 = e;
                    if (!isEmpty) {
                        Iterator it9 = arrayList2.iterator();
                        loop11: while (it9.hasNext()) {
                            String str3 = (String) it9.next();
                            if (!set6.contains(str3)) {
                                Set set7 = d;
                                if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                                    Iterator it10 = set7.iterator();
                                    while (it10.hasNext()) {
                                        if (c(str3, (String) it10.next())) {
                                            break;
                                        }
                                    }
                                    break loop11;
                                }
                                break;
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        Iterator it11 = arrayList2.iterator();
                        while (true) {
                            if (!it11.hasNext()) {
                                break;
                            }
                            if (!set6.contains((String) it11.next())) {
                                if (!arrayList2.isEmpty()) {
                                    Iterator it12 = arrayList2.iterator();
                                    while (true) {
                                        if (!it12.hasNext()) {
                                            break;
                                        }
                                        if (set6.contains((String) it12.next())) {
                                            if (!arrayList2.isEmpty()) {
                                                Iterator it13 = arrayList2.iterator();
                                                loop15: while (it13.hasNext()) {
                                                    String str4 = (String) it13.next();
                                                    Set set8 = f;
                                                    if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                                                        Iterator it14 = set8.iterator();
                                                        while (it14.hasNext()) {
                                                            if (c(str4, (String) it14.next())) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z = true;
                            }
                        }
                    }
                }
                return new C9159zn(z ? 1 : 4, max);
            }
            char charAt = str.charAt(i3);
            if (charAt == '?' || charAt == 65311 || charAt == 1567) {
                break;
            }
            i3++;
        }
        return new C9159zn(3, max);
    }

    public static int b(String str, String str2) {
        if (TX2.b(str, str2)) {
            return 0;
        }
        if (str.length() == 0) {
            return str2.length();
        }
        if (str2.length() == 0) {
            return str.length();
        }
        int length = str2.length() + 1;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = i2;
        }
        int[] iArr2 = new int[str2.length() + 1];
        int length2 = str.length();
        if (1 <= length2) {
            int i3 = 1;
            while (true) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
                iArr[0] = i3;
                int length3 = str2.length();
                if (1 <= length3) {
                    int i4 = 1;
                    while (true) {
                        int i5 = i4 - 1;
                        iArr[i4] = Math.min(iArr2[i4] + 1, Math.min(iArr[i5] + 1, iArr2[i5] + (str.charAt(i3 + (-1)) == str2.charAt(i5) ? 0 : 1)));
                        if (i4 == length3) {
                            break;
                        }
                        i4++;
                    }
                }
                if (i3 == length2) {
                    break;
                }
                i3++;
            }
        }
        return iArr[str2.length()];
    }

    public static boolean c(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        int length = str2.length();
        if (length <= 1) {
            return false;
        }
        return length <= 4 ? (length > 3 || (str.length() != 0 && str.charAt(0) == str2.charAt(0))) && b(str, str2) <= 1 : b(str, str2) <= 2;
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 4);
        int i2 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            String str2 = (String) c.get(Character.valueOf(charAt));
            if (str2 != null) {
                sb.append(str2);
                int i3 = i2 + 1;
                if (i3 < str.length() && str.charAt(i3) == 2364) {
                    i3 = i2 + 2;
                }
                Character valueOf = i3 < str.length() ? Character.valueOf(str.charAt(i3)) : null;
                if (valueOf != null) {
                    if (valueOf.charValue() != 2381) {
                        Map map = b;
                        if (map.get(valueOf) != null) {
                            sb.append((String) map.get(valueOf));
                        } else {
                            sb.append('a');
                        }
                    }
                    i3++;
                }
                i2 = i3;
            } else {
                String str3 = (String) a.get(Character.valueOf(charAt));
                if (str3 != null) {
                    sb.append(str3);
                } else if (charAt == 2306 || charAt == 2305) {
                    sb.append('n');
                } else if (charAt == 2307) {
                    sb.append('h');
                } else if (charAt != 2364 && charAt != 2381) {
                    sb.append(charAt);
                }
                i2++;
            }
        }
        String lowerCase = sb.toString().toLowerCase(Locale.ROOT);
        StringBuilder sb2 = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i4 = 0; i4 < length; i4++) {
            char charAt2 = lowerCase.charAt(i4);
            if ('a' <= charAt2 && charAt2 < '{') {
                sb2.append(charAt2);
            }
        }
        String replace = AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb2.toString(), "ee", "i", false), "oo", "u", false).replace('w', 'v').replace('z', 'j').replace('q', 'k');
        StringBuilder sb3 = new StringBuilder(replace.length());
        int length2 = replace.length();
        for (int i5 = 0; i5 < length2; i5++) {
            char charAt3 = replace.charAt(i5);
            if ((charAt3 != 'h' || sb3.length() <= 0 || !AbstractC1564Pa2.y("kgcjtdpb", sb3.charAt(sb3.length() - 1))) && (sb3.length() <= 0 || sb3.charAt(sb3.length() - 1) != charAt3)) {
                sb3.append(charAt3);
            }
        }
        return sb3.toString();
    }

    public static Set e(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(d(str));
        }
        return SK.t0(arrayList);
    }

    public static ArrayList f(String str) {
        byte type;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (Character.isLetterOrDigit(charAt) || (type = (byte) Character.getType(charAt)) == 6 || type == 8 || type == 7 || charAt == '\'') {
                sb.append(charAt);
                if (Character.isLetterOrDigit(charAt)) {
                    z = true;
                }
            } else {
                if (sb.length() > 0 && z) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
                z = false;
            }
        }
        if (sb.length() > 0 && z) {
            arrayList.add(sb.toString());
        }
        sb.setLength(0);
        return arrayList;
    }

    public static ArrayList g(String str) {
        ArrayList f2 = f(str);
        ArrayList arrayList = new ArrayList(UK.t(f2, 10));
        Iterator it = f2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String d2 = d(str2);
            if (d2.length() == 0) {
                d2 = str2.toLowerCase(Locale.ROOT);
            }
            arrayList.add(d2);
        }
        return arrayList;
    }
}
