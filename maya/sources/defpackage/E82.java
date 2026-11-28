package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class E82 {
    public static final Set a = AbstractC7835uU1.h("hun", "hu", "hain");
    public static final Set b = AbstractC7835uU1.h("rahi", "raha", "rahe");
    public static final Set c = AbstractC7835uU1.h("kar", "kara", "de", "le");
    public static final Map d = CP0.f(new C1727Qp1("kar", "kar"), new C1727Qp1("kara", "kar"), new C1727Qp1("d", "de"), new C1727Qp1("l", "le"));
    public static final Set e = AbstractC7835uU1.h("dekh", "bhej", "khol", "dhundh", "dhund", "dhudh", "khoj", "laga", "likh", "bana", "padh", "baja", "mila", "dal", "bhar", "hata", "badha", "ghata", "check", "chek", "try", "search", "sarch", "install", "download", "send", "open", "set", "play", "call", "save", "upload", "type", "tap");
    public static final Set f = AbstractC7835uU1.h("check", "chek", "chaik", "search", "sarch", "set", "try", "trai", "install", "instal", "download", "daunlod", "play", "ple", "open", "opan", "send", "sent", "call", "kal", "kol", "on", "off", "start", "type", "taip", "tap", "taip", "update", "apdet", "save", "sev", "upload", "book", "scan", "skain", "record", "rikord", "confirm", "verify", "pata", "connect", "dial", "share", "post", "fix", "build", "bild", "run", "setup", "copy", "delete", "submit", "login", "unlock", "lock", "band", "chalu");
    public static final Set g = AbstractC7835uU1.h("pyar", "pyaar", "miss", "baat", "bat", "intezar", "intezaar", "wait", "wet", "yad", "yaad", "mehsus", "feel", "pasand", "like", "love", "respect", "shukriya", "maaf", "maf", "sorry", "koshish", "kosis", "vada", "wada", "promise", "aram", "araam");
    public static final Set h = AbstractC7835uU1.h("abhi", "ab", "turant", "jaldi", "main", "mai", "me", "mein", "han", "haan", "ha", "ok", "okay", "theek", "thik");
    public static final Set i = AbstractC7835uU1.h("batati", "batata", "bataungi", "bataunga", "batauti");
    public static final Set j = AbstractC7835uU1.h("par", "pe", "jab", "baad", "jane", "jayega", "jaye", "jaaye", "hote", "hone", "complete", "khatam");
    public static final Set k = AbstractC7835uU1.h("sec", "second", "seconds", "sekand", "sekend", "minute", "min", "minat", "mint", "pal", "lamha", "moment");
    public static final Set l = AbstractC7835uU1.h("nahi", "nahin", "nhi", "nai", "mat", "not", "dont", "cant", "wont", "never", "kabhi");
    public static final Set m = AbstractC7835uU1.h("agar", "if", "chaho", "chahte", "chahti", "chahen", "chahein");
    public static final List n = TK.m(TK.m("kaho", "to"), TK.m("bolo", "to"), TK.m("kaho", "toh"), TK.m("bolo", "toh"), TK.m("chahiye", "to"), TK.m("chahiye", "toh"), TK.m("want", "me"));
    public static final Set o = AbstractC7835uU1.h("baad", "bad", "later", "kal");
    public static final Set p = AbstractC7835uU1.h("bye", "alvida", "night", "goodnight", "milte", "milenge", "tata", "chalti", "chalta", "chalati");
    public static final List q = TK.m(TK.m("thodi", "der", "me"), TK.m("thodi", "der", "baad"));
    public static final Set r = AbstractC7835uU1.h("check", "see", "find", "send", "open", "look", "search", "try", "do", "get", "set", "play", "call", "fix", "make", "write");
    public static final Set s = AbstractC7835uU1.h("checking", "searching", "sending", "opening", "looking");
    public static final Set t = AbstractC7835uU1.h("kya", "kaun", "kaunsa", "konsa", "kis", "kab", "kahan", "kaha", "kitna", "kitne", "kaise", "kyun", "kyu");
    public static final Set u = AbstractC7835uU1.h("batao", "bataiye", "bataen", "bataye", "boliye", "kaunsa", "konsa", "kaunsi", "konsi", "kya");
    public static final Set v = AbstractC7835uU1.h("bhejun", "bhejum", "dun", "du", "karun", "karu", "lagaun", "kholun", "chalaun", "likhun", "lun");

    public static boolean a(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            List list3 = (List) it.next();
            int size = list.size() - list3.size();
            if (size >= 0) {
                for (int i2 = 0; i2 >= 0; i2++) {
                    int size2 = list3.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (!TX2.b(list.get(i2 + i3), list3.get(i3))) {
                            if (i2 != size) {
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.m(obj, "?", false) || AbstractC2396Xa2.m(obj, "？", false)) {
            return true;
        }
        List f2 = f(obj);
        if (f2.isEmpty()) {
            return false;
        }
        if (t.contains(SK.K(f2))) {
            return true;
        }
        if (!f2.isEmpty()) {
            Iterator it = f2.iterator();
            while (it.hasNext()) {
                if (u.contains((String) it.next())) {
                    break;
                }
            }
        }
        if (!v.contains(SK.S(f2))) {
            return false;
        }
        return true;
    }

    public static boolean c(String str, String str2) {
        if (str2 == null || g.contains(str2)) {
            return false;
        }
        if (f.contains(str2) || g(str2)) {
            return true;
        }
        return (TX2.b(str, "kar") || TX2.b(str, "kara")) && h.contains(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x02d7, code lost:
    
        if (defpackage.E82.f.contains(r7) != false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02dd, code lost:
    
        if (g(r7) != false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x02e3, code lost:
    
        if (defpackage.TX2.b(r6, "karke") == false) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02e5, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0258 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean d(String str) {
        int i2;
        String B;
        boolean z;
        boolean z2;
        String B2;
        List f2 = f(str);
        if (f2.isEmpty()) {
            return false;
        }
        if (!f2.isEmpty()) {
            Iterator it = f2.iterator();
            while (it.hasNext()) {
                if (l.contains((String) it.next())) {
                    return false;
                }
            }
        }
        if (!f2.isEmpty()) {
            Iterator it2 = f2.iterator();
            while (it2.hasNext()) {
                if (m.contains((String) it2.next())) {
                    break;
                }
            }
        }
        if (!a(f2, n) && !a(f2, q)) {
            if (!f2.isEmpty()) {
                Iterator it3 = f2.iterator();
                while (it3.hasNext()) {
                    if (o.contains((String) it3.next())) {
                        break;
                    }
                }
            }
            if (!f2.isEmpty()) {
                Iterator it4 = f2.iterator();
                while (it4.hasNext()) {
                    if (p.contains((String) it4.next())) {
                        return false;
                    }
                }
            }
            boolean isEmpty = f2.isEmpty();
            Set set = i;
            if (!isEmpty) {
                Iterator it5 = f2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    if (set.contains((String) it5.next())) {
                        if (!f2.isEmpty()) {
                            Iterator it6 = f2.iterator();
                            while (it6.hasNext()) {
                                if (j.contains((String) it6.next())) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            int size = f2.size();
            while (true) {
                Set set2 = k;
                if (i2 < size) {
                    String str2 = (String) f2.get(i2);
                    int i3 = i2 + 1;
                    String str3 = (String) SK.N(i3, f2);
                    String str4 = (String) SK.N(i2 + 2, f2);
                    boolean b2 = TX2.b(str2, "let");
                    Set set3 = r;
                    i2 = ((b2 && TX2.b(str3, "me") && SK.D(set3, str4)) || (TX2.b(str2, "i") && TX2.b(str3, "ll") && SK.D(set3, str4)) || ((TX2.b(str2, "i") && TX2.b(str3, "will") && SK.D(set3, str4)) || (((TX2.b(str2, "one") || TX2.b(str2, "a")) && SK.D(set2, str3) && (AbstractC7835uU1.h("just", "give", null).contains(SK.N(i2 - 1, f2)) || TX2.b(str2, "one"))) || ((s.contains(str2) && (TX2.b(str3, "now") || str3 == null)) || (TX2.b(str2, "on") && TX2.b(str3, "it") && str4 == null))))) ? 0 : i3;
                } else {
                    int size2 = f2.size() - 1;
                    for (int i4 = 0; i4 < size2; i4++) {
                        if (TX2.b(f2.get(i4), "ek") && set2.contains(f2.get(i4 + 1))) {
                            return true;
                        }
                    }
                    int size3 = f2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        String str5 = (String) f2.get(i5);
                        String str6 = (String) SK.N(i5 - 1, f2);
                        String str7 = (String) SK.N(i5 - 2, f2);
                        i5++;
                        boolean D = SK.D(a, (String) SK.N(i5, f2));
                        Set set4 = c;
                        if (D) {
                            if (AbstractC2396Xa2.m(str5, "ti", false)) {
                                B2 = AbstractC1564Pa2.B(2, str5);
                            } else if (AbstractC2396Xa2.m(str5, "ta", false)) {
                                B2 = AbstractC1564Pa2.B(2, str5);
                            } else {
                                if (!AbstractC2396Xa2.m(str5, "te", false)) {
                                    z2 = false;
                                    if (!z2) {
                                        if ((!b.contains(str5) || str6 == null) ? false : set4.contains(str6) ? c(str6, str7) : g(str6)) {
                                        }
                                    }
                                    return true;
                                }
                                B2 = AbstractC1564Pa2.B(2, str5);
                            }
                            z2 = set4.contains(B2) ? c(B2, str6) : g(B2);
                            if (!z2) {
                            }
                            return true;
                        }
                        if (AbstractC2396Xa2.m(str5, "ungi", false)) {
                            B = AbstractC1564Pa2.B(4, str5);
                        } else {
                            if (AbstractC2396Xa2.m(str5, "unga", false)) {
                                B = AbstractC1564Pa2.B(4, str5);
                            }
                            z = false;
                            if (z) {
                                return true;
                            }
                            if (set.contains(str5) && (TX2.b(str6, "karke") || TX2.b(str6, "ke") || TX2.b(str6, "kar"))) {
                            }
                        }
                        if (B.length() != 0) {
                            Map map = d;
                            if (map.containsKey(B)) {
                                z = c((String) CP0.c(B, map), str6);
                            } else if (set4.contains(B)) {
                                z = c(B, str6);
                            } else if (!B.equals("bata") && !B.equals("bat")) {
                                z = g(B);
                            }
                            if (z) {
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static ArrayList e(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            sb.append(charAt);
            if (charAt == '.' || charAt == '!' || charAt == '?' || charAt == '\n' || charAt == 2404 || charAt == 65311) {
                if (!AbstractC2396Xa2.p(sb)) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            }
        }
        if (!AbstractC2396Xa2.p(sb)) {
            arrayList.add(sb.toString());
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!f((String) next).isEmpty()) {
                arrayList3.add(next);
            }
        }
        return arrayList3;
    }

    public static List f(String str) {
        String s2 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC5749m82.h(AbstractC5749m82.e(str)), "aa", "a", false), "ee", "i", false), "oo", "u", false);
        if (AbstractC2396Xa2.p(s2)) {
            return H30.N;
        }
        List d0 = AbstractC1564Pa2.d0(s2, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean g(String str) {
        Set set = e;
        if (set.contains(str)) {
            return true;
        }
        return AbstractC2396Xa2.m(str, "a", false) && set.contains(AbstractC1564Pa2.B(1, str));
    }
}
