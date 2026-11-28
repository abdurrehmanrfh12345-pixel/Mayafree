package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class W70 {
    public static final C6534pH1 a = new C6534pH1("[\\s,.?!;:\"'()\\[\\]।]+");
    public static final Set b = AbstractC7835uU1.h("kaun", "kon", "koun", "kaon", "who", "whom", "whose");
    public static final Set c = AbstractC7835uU1.h("sa", "si", "se", "saa", "sii");
    public static final Set d = AbstractC7835uU1.h("kaunsa", "konsa", "kaunsi", "konsi", "kaunse", "konse", "which");
    public static final List e = TK.m("pehchan", "pahchan", "pehchaan", "pahchaan", "pechan", "pehechan", "recogni", "identif", "पहचान");
    public static final List f = TK.m("face", "facial", "chehr", "chehar", "shakal", "shakl");
    public static final Set g = AbstractC7835uU1.h("banda", "bande", "bandi", "aadmi", "admi", "aurat", "insaan", "insan", "vyakti", "log", "logon", "ladka", "ladki", "larka", "larki", "ladke", "ladkiyan", "person", "people", "man", "woman", "guy", "girl", "boy", "uncle", "aunty", "aunti", "bhaiya", "didi", "sir", "madam", "baba", "dada", "dadi", "nana", "nani");
    public static final Set h = AbstractC7835uU1.h("cheez", "chiz", "cheezein", "vastu", "saman", "samaan", "object", "item", "product", "thing", "bill", "price", "daam", "rate", "menu", "document", "page", "qr", "barcode", "phone", "mobile", "brand", "model", "plant", "paudha", "ped", "phool", "janwar", "animal", "saanp", "khana", "dawai", "medicine", "rang", "color", "colour", "book", "kitab", "board", "sign", "label", "packet", "bottle", "car", "gaadi", "bike");
    public static final List i = TK.m("padh", "read", "likh", "text", "translat");
    public static final Set j = AbstractC7835uU1.h("mujhe", "mujhko", "myself");
    public static final Set k = AbstractC7835uU1.h("mera", "meri", "mere", "my");
    public static final Set l = AbstractC7835uU1.h("ye", "yeh", "is", "iska", "iski", "iske", "isko", "isse", "us", "uska", "uski", "usko", "wo", "woh", "this", "that", "him", "her", "inka", "inko", "unka", "unko");
    public static final Set m = AbstractC7835uU1.h("nahi", "nahin", "nai", "na", "mat", "not", "no");
    public static final Set n = AbstractC7835uU1.h("bhi", "zara", "jara", "thoda", "to", "ek", "ab");
    public static final Set o = AbstractC7835uU1.h("band", "bandh", "bnd", "off", "stop", "roko", "rok", "disable", "remove", "delete", "hatao", "hata", "mitao", "mita", "udao", "uda");
    public static final List p = TK.m("bhool", "bhul", "bhoolo", "bhulo", "delet", "hataa", "hatad", "hatan", "hatw", "mitad", "mitan");
    public static final Set q = AbstractC7835uU1.h("lock", "unlock", "facelock", "applock", "pehchaan", "pehchan", "recognition", "recognise", "recognize");
    public static final Set r = AbstractC7835uU1.h("band", "bandh", "bnd");
    public static final Set s = AbstractC7835uU1.h("hai", "he", "h", "hain", "tha", "thi", "the");
    public static final List t = TK.m("gaya", "gayi", "gaye", "gai", "gae", "gya", "gyi", "gye");
    public static final List u = TK.m("ho", "hua", "hui", "hue", "हो", "हु");
    public static final Set v = AbstractC7835uU1.h("बंद", "ऑफ", "ओफ", "हटाओ", "हटा", "डिलीट", "भूल", "भूलो", "मिटाओ", "मिटा");
    public static final Set w = AbstractC7835uU1.h("लॉक", "लोक", "पहचान");
    public static final Set x = Collections.singleton("बंद");
    public static final Set y = AbstractC7835uU1.h("है", "हैं", "था", "थी");
    public static final Set z = AbstractC7835uU1.h("गया", "गयी", "गई", "गए");
    public static final Set A = AbstractC7835uU1.h("apna", "apni", "apne");
    public static final List B = TK.m("save", "sev", "yaad", "yad");
    public static final Set C = AbstractC7835uU1.h("सेव", "याद");
    public static final Set D = AbstractC7835uU1.h("md", "mohd", "mohammad", "mohammed", "muhammad", "sk", "sri", "shri", "shree", "smt", "dr", "mr", "mrs", "ms", "er");
    public static final Set E = AbstractC7835uU1.h("dost", "friend", "yaar", "mummy", "mumma", "mom", "maa", "ammi", "papa", "pappa", "abbu", "dad", "daddy", "bhai", "bhaiya", "behen", "bahen", "didi", "sister", "brother", "wife", "husband", "biwi", "patni", "pati", "beta", "beti", "bachcha", "bachchi", "baccha", "bacchi", "chacha", "chachi", "mama", "mami", "mausi", "nana", "nani", "dada", "dadi", "bua", "uncle", "aunty");
    public static final List F = TK.m("photo", "foto", "pic", "tasveer", "tasvir", "image", "selfie");
    public static final List G = TK.m("फोटो", "फ़ोटो", "तस्वीर", "पिक", "सेल्फी");
    public static final Set H = AbstractC7835uU1.h("lock", "unlock", "lok", "lockk");
    public static final Set I = AbstractC7835uU1.h("लॉक", "लोक");
    public static final Set J = AbstractC7835uU1.h("naam", "nam", "name");
    public static final Set K = Collections.singleton("नाम");
    public static final Set L = AbstractC7835uU1.h("नहीं", "नही", "ना", "मत");
    public static final Set M = AbstractC7835uU1.h("भी", "ज़रा", "जरा", "तो");
    public static final Set N = AbstractC7835uU1.h("front", "selfie");
    public static final Set O = AbstractC7835uU1.h("back", "peeche", "pichhe", "piche", "peechhe", "rear");
    public static final Set P = AbstractC7835uU1.h("कौन", "कोन");
    public static final Set Q = AbstractC7835uU1.h("सा", "सी", "से");
    public static final Set R = AbstractC7835uU1.h("कौनसा", "कौनसी");
    public static final Set S = Collections.singleton("क्या");
    public static final Set T = AbstractC7835uU1.h("चेहरा", "चेहरे", "फेस", "शक्ल");
    public static final Set U = AbstractC7835uU1.h("बंदा", "आदमी", "लड़का", "लड़की", "इंसान", "लोग", "औरत");
    public static final Set V = AbstractC7835uU1.h("चीज़", "चीज", "सामान");
    public static final Set W = AbstractC7835uU1.h("पढ़ो", "लिखा");
    public static final Set X = AbstractC7835uU1.h("मुझे", "मुझको");
    public static final Set Y = Collections.singleton("मैं");
    public static final Set Z = AbstractC7835uU1.h("मेरा", "मेरी");
    public static final Set a0 = AbstractC7835uU1.h("अपना", "अपनी");
    public static final Set b0 = AbstractC7835uU1.h("ये", "यह", "इस", "इसका", "इसको");
    public static final Set c0 = AbstractC7835uU1.h("फ्रंट", "सेल्फी");
    public static final Set d0 = AbstractC7835uU1.h("बैक", "पीछे");

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cf, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(String str, String str2, Set set) {
        int min;
        ArrayList g2 = g(str2);
        ArrayList g3 = g(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = g3.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (z2) {
                arrayList.add(next);
            } else if (!D.contains((String) next)) {
                arrayList.add(next);
                z2 = true;
            }
        }
        if (e(g2, arrayList, set)) {
            return false;
        }
        Iterator it2 = g2.iterator();
        int i2 = 0;
        loop1: while (it2.hasNext()) {
            int i3 = i2 + 1;
            String str3 = (String) it2.next();
            if ((k.contains(str3) || Z.contains(str3) || A.contains(str3) || a0.contains(str3)) && i3 <= (min = Math.min(i2 + 2, g2.size() - 1))) {
                int i4 = i3;
                while (true) {
                    List list = F;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            if (AbstractC2396Xa2.u((String) g2.get(i4), (String) it3.next(), false)) {
                                break loop1;
                            }
                        }
                    }
                    List list2 = G;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator it4 = list2.iterator();
                        while (it4.hasNext()) {
                            if (AbstractC2396Xa2.u((String) g2.get(i4), (String) it4.next(), false)) {
                                break loop1;
                            }
                        }
                    }
                    if (i4 != min) {
                        i4++;
                    }
                }
            }
            i2 = i3;
        }
        return false;
    }

    public static int b(String str) {
        ArrayList g2 = g(str);
        if (g2.isEmpty()) {
            return 3;
        }
        Iterator it = g2.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            if (!it.hasNext()) {
                break;
            }
            i2++;
            String str2 = (String) it.next();
            String str3 = (String) SK.N(i2, g2);
            if (str3 == null || (!c.contains(str3) && !Q.contains(str3))) {
                z2 = false;
            }
            Set set = b;
            boolean contains = set.contains(str2);
            Set set2 = P;
            if ((!contains && !set2.contains(str2)) || !z2) {
                if (!set.contains(str2) && !set2.contains(str2)) {
                    if (!d.contains(str2) && !R.contains(str2)) {
                        List list = e;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                if (AbstractC2396Xa2.u(str2, (String) it2.next(), false)) {
                                    break;
                                }
                            }
                        }
                        if (c(str2)) {
                            i3 += 3;
                        } else if (!g.contains(str2) && !U.contains(str2)) {
                            if (!h.contains(str2) && !V.contains(str2)) {
                                List list2 = i;
                                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                    Iterator it3 = list2.iterator();
                                    while (it3.hasNext()) {
                                        if (AbstractC2396Xa2.u(str2, (String) it3.next(), false)) {
                                            break;
                                        }
                                    }
                                }
                                if (!W.contains(str2)) {
                                    if (TX2.b(str2, "kya") || TX2.b(str2, "what") || S.contains(str2)) {
                                        i4++;
                                    }
                                }
                            }
                        }
                    }
                }
                i3 += 2;
            }
            i4 += 2;
        }
        if (f(g2)) {
            i3 += 3;
        }
        if (i3 <= i4 || i3 < 2) {
            return i4 > i3 ? 2 : 3;
        }
        return 1;
    }

    public static boolean c(String str) {
        List list = f;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC2396Xa2.u(str, (String) it.next(), false)) {
                    break;
                }
            }
        }
        return T.contains(str);
    }

    public static String d(String str, String str2) {
        String str3;
        int max;
        int min;
        ArrayList g2 = g(str);
        Iterator it = g2.iterator();
        int i2 = 0;
        loop0: while (true) {
            str3 = "back";
            if (!it.hasNext()) {
                if (f(g2)) {
                    return "front";
                }
                Iterator it2 = g2.iterator();
                int i3 = 0;
                loop2: while (it2.hasNext()) {
                    int i4 = i3 + 1;
                    String str4 = (String) it2.next();
                    if ((l.contains(str4) || b0.contains(str4)) && (max = Math.max(0, i3 - 2)) <= (min = Math.min(g2.size() - 1, i3 + 2))) {
                        while (true) {
                            if (max != i3) {
                                String str5 = (String) g2.get(max);
                                if (b.contains(str5) || P.contains(str5) || g.contains(str5) || U.contains(str5) || c(str5)) {
                                    break loop2;
                                }
                                List list = e;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator it3 = list.iterator();
                                    while (it3.hasNext()) {
                                        if (AbstractC2396Xa2.u(str5, (String) it3.next(), false)) {
                                            break loop2;
                                        }
                                    }
                                }
                            }
                            if (max != min) {
                                max++;
                            }
                        }
                        return "back";
                    }
                    i3 = i4;
                }
                if (!g2.isEmpty()) {
                    Iterator it4 = g2.iterator();
                    while (it4.hasNext()) {
                        if (c((String) it4.next())) {
                            return "front";
                        }
                    }
                }
                return AbstractC2396Xa2.u(str2, "front", false) ? "front" : "back";
            }
            int i5 = i2 + 1;
            String str6 = (String) it.next();
            Set set = N;
            boolean contains = set.contains(str6);
            Set set2 = d0;
            Set set3 = O;
            Set set4 = c0;
            if (contains || set4.contains(str6)) {
                str3 = "front";
            } else if (!set3.contains(str6) && !set2.contains(str6)) {
                i2 = i5;
            }
            int min2 = Math.min(i2 + 3, g2.size() - 1);
            if (i5 > min2) {
                break;
            }
            int i6 = i5;
            while (true) {
                String str7 = (String) g2.get(i6);
                if (!set.contains(str7) && !set4.contains(str7) && !set3.contains(str7) && !set2.contains(str7)) {
                    if (!m.contains(str7) && !L.contains(str7)) {
                        if (i6 == min2) {
                            break loop0;
                        }
                        i6++;
                    }
                } else {
                    break loop0;
                }
            }
        }
        return str3;
    }

    public static boolean e(ArrayList arrayList, ArrayList arrayList2, Set set) {
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            if (str.length() >= 3 && !set.contains(str) && !k.contains(str) && !j.contains(str) && !A.contains(str) && !c(str) && !str.equals("maya")) {
                arrayList3.add(next);
            }
        }
        if (arrayList3.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            int i3 = i2 + 1;
            if (arrayList3.contains((String) it2.next())) {
                List<String> subList = arrayList.subList(Math.max(0, i2 - 2), i2);
                if ((subList instanceof Collection) && subList.isEmpty()) {
                    return true;
                }
                for (String str2 : subList) {
                    if (!J.contains(str2) && !K.contains(str2)) {
                    }
                }
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    public static boolean f(ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i2 = 0;
        loop0: while (i2 < size) {
            String str = (String) arrayList.get(i2);
            int i3 = i2 + 1;
            String str2 = (String) arrayList.get(i3);
            String str3 = (n.contains(str2) || M.contains(str2) || m.contains(str2) || L.contains(str2)) ? (String) SK.N(i2 + 2, arrayList) : null;
            if (j.contains(str) || X.contains(str)) {
                List list = e;
                boolean z2 = list instanceof Collection;
                if (!z2 || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC2396Xa2.u(str2, (String) it.next(), false)) {
                            break loop0;
                        }
                    }
                }
                if (str3 != null && (!z2 || !list.isEmpty())) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.u(str3, (String) it2.next(), false)) {
                            return true;
                        }
                    }
                }
            }
            if ((TX2.b(str, "main") || TX2.b(str, "mai") || Y.contains(str)) && (b.contains(str2) || P.contains(str2))) {
                return true;
            }
            if ((AbstractC2396Xa2.u(str, "recogni", false) || AbstractC2396Xa2.u(str, "identif", false) || str.equals("scan")) && TX2.b(str2, "me")) {
                return true;
            }
            if (str.equals("who") && TX2.b(str2, "am")) {
                return true;
            }
            if ((k.contains(str) || Z.contains(str)) && c(str2)) {
                return true;
            }
            i2 = i3;
        }
        return false;
    }

    public static ArrayList g(String str) {
        List h2 = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : h2) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
