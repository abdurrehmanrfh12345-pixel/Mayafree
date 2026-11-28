package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class S91 {
    public static final Set a = AbstractC7835uU1.h("arre", "are", "arey", "abe", "oye", "oy", "hey", "maya", "yaar", "yar", "bhai", "jaan", "babu", "baby", "please", "plz", "pliz", "ok", "okay", "achha", "acha", "accha", "haan", "han", "ha", "nahi", "nahin", "naheen", "no", "abhi", "ab", "zara", "jara", "thoda", "ek", "second", "sekand", "minute", "minat", "min", "ye", "yeh", "isko", "ise", "isse", "usko", "use", "sab", "sabko", "kaam", "kam", "to", "toh", "na", "tum", "tu", "aap", "ke", "liye", "filhaal", "filhal", "bas");
    public static final Set b = AbstractC7835uU1.h("ruk", "ruko", "rukna", "rukana", "rukiye", "rukie", "rukja", "rukjao", "wait", "abort", "chhodo", "chodo", "chhoddo", "choddo");
    public static final Set c = AbstractC7835uU1.h("mat", "nahi", "nahin", "naheen");
    public static final List d = TK.m(new C1727Qp1("rehne", "do"), new C1727Qp1("rehne", "de"), new C1727Qp1("rahne", "do"), new C1727Qp1("rahne", "de"), new C1727Qp1("rahane", "do"), new C1727Qp1("rahane", "de"), new C1727Qp1("chhod", "do"), new C1727Qp1("chhod", "de"), new C1727Qp1("chod", "do"), new C1727Qp1("chod", "de"), new C1727Qp1("jane", "do"), new C1727Qp1("jaane", "do"), new C1727Qp1("mat", "karo"), new C1727Qp1("mat", "kar"), new C1727Qp1("mat", "karna"), new C1727Qp1("mat", "karana"), new C1727Qp1("nahi", "karna"), new C1727Qp1("nahin", "karna"), new C1727Qp1("naheen", "karana"), new C1727Qp1("nahi", "chahiye"), new C1727Qp1("nahin", "chahiye"), new C1727Qp1("naheen", "chaahie"), new C1727Qp1("naheen", "chaahiye"), new C1727Qp1("hold", "on"));
    public static final Set e = AbstractC7835uU1.h("stop", "staap", "stap", "cancel", "kainsal", "kainsil", "kensal", "kansal", "roko", "rokna", "rokana");
    public static final List f = TK.m(new C1727Qp1("band", "karo"), new C1727Qp1("band", "kar"), new C1727Qp1("band", "kardo"), new C1727Qp1("band", "kariye"), new C1727Qp1("band", "ho"), new C1727Qp1("bandh", "karo"), new C1727Qp1("bandh", "kar"), new C1727Qp1("bandh", "kardo"), new C1727Qp1("rok", "do"), new C1727Qp1("rok", "de"), new C1727Qp1("rok", "dijiye"));
    public static final Set g = AbstractC7835uU1.h("karo", "kar", "kardo", "do", "de", "dijiye", "ja", "jao", "jaa", "it", "this", "that", "now", "na", "ye", "yeh", "isko", "ise", "sab", "kaam", "kam", "abhi", "ab", "please", "plz", "yaar", "yar", "maya", "bhai", "jaan", "babu", "bas", "to", "toh");
    public static final Set h = AbstractC7835uU1.h("nahi", "nahin", "naheen", "nai", "na", "no", "nope");
    public static final Set i = AbstractC7835uU1.h("mat", "na", "nahi", "nahin", "naheen");
    public static final Set j = AbstractC7835uU1.h("bhejo", "bhej", "bhejna", "bhejana", "bhejiye", "bhejie", "bhejoo", "bhejde", "bhejdo", "send", "sending", "sent");
    public static final Set k = AbstractC7835uU1.h("bas", "karo", "kar", "kardo", "bahut", "rehne", "rahne", "rahane", "ruk", "ruko", "yaar", "yar", "maya");

    public static boolean a(String str) {
        if (c(str)) {
            return true;
        }
        ArrayList d2 = d(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = d2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!TX2.b((String) next, "|")) {
                arrayList.add(next);
            }
        }
        boolean z = false;
        if (arrayList.isEmpty()) {
            return false;
        }
        int size = arrayList.size();
        Set set = i;
        Set set2 = j;
        if (size >= 2) {
            Object obj = arrayList.get(0);
            Set set3 = h;
            if (set3.contains(obj) && set3.contains(arrayList.get(1))) {
                int size2 = d2.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    if (set2.contains(d2.get(i2))) {
                        String str2 = (String) SK.N(i2 - 1, d2);
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (!set.contains(str2) && !set3.contains(str2)) {
                            z = true;
                            break;
                        }
                    }
                    i2++;
                }
                return !z;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = d2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!(!TX2.b((String) next2, "|"))) {
                break;
            }
            arrayList2.add(next2);
        }
        List l0 = SK.l0(arrayList2, 9);
        int size3 = l0.size();
        int i3 = 0;
        while (i3 < size3) {
            String str3 = (String) l0.get(i3);
            int i4 = i3 + 1;
            String str4 = (String) SK.N(i4, l0);
            if (str4 == null) {
                str4 = "";
            }
            String str5 = (String) SK.N(i3 + 2, l0);
            if (str5 == null) {
                str5 = "";
            }
            if (set.contains(str3) && set2.contains(str4)) {
                return true;
            }
            if (TX2.b(str3, "do") && str4.equals("not") && set2.contains(str5)) {
                return true;
            }
            if ((TX2.b(str3, "don") || TX2.b(str3, "dont")) && (set2.contains(str4) || (str4.equals("t") && set2.contains(str5)))) {
                return true;
            }
            if ((e.contains(str3) || b.contains(str3)) && !c.contains(str4)) {
                return true;
            }
            List<C1727Qp1> list = f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (C1727Qp1 c1727Qp1 : list) {
                    if (TX2.b(c1727Qp1.N, str3) && TX2.b(c1727Qp1.O, str4)) {
                        return true;
                    }
                }
            }
            i3 = i4;
        }
        return false;
    }

    public static boolean b(int i2, int i3) {
        if (i2 != 2) {
            return i2 == 1 && i3 >= 1;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
    
        if (defpackage.S91.k.contains(r7) != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str) {
        int i2;
        boolean z;
        ArrayList d2 = d(str);
        int i3 = 0;
        int i4 = 0;
        while (i3 < d2.size() && i4 <= 6) {
            String str2 = (String) d2.get(i3);
            if (TX2.b(str2, "|")) {
                i3++;
            } else {
                String str3 = (String) d2.get(i3);
                int i5 = i3 + 1;
                String str4 = (String) SK.N(i5, d2);
                if (str4 == null) {
                    str4 = "";
                }
                if (TX2.b(str3, "bas")) {
                    if (str4.length() != 0) {
                    }
                    z = true;
                } else if (b.contains(str3)) {
                    z = !c.contains(str4);
                } else {
                    List<C1727Qp1> list = d;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (C1727Qp1 c1727Qp1 : list) {
                            if (TX2.b(c1727Qp1.N, str3) && TX2.b(c1727Qp1.O, str4)) {
                                break;
                            }
                        }
                    }
                    if (!e.contains(str3)) {
                        List<C1727Qp1> list2 = f;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            for (C1727Qp1 c1727Qp12 : list2) {
                                if (TX2.b(c1727Qp12.N, str3) && TX2.b(c1727Qp12.O, str4)) {
                                    i2 = 2;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                    i2 = 1;
                    for (int i6 = i3 + i2; i6 < d2.size() && !TX2.b(d2.get(i6), "|"); i6++) {
                        if (!g.contains(d2.get(i6))) {
                            z = false;
                            break;
                        }
                    }
                    z = true;
                }
                if (z) {
                    return true;
                }
                if (!a.contains(str2)) {
                    return false;
                }
                i4++;
                i3 = i5;
            }
        }
        return false;
    }

    public static ArrayList d(String str) {
        String e2 = AbstractC5749m82.e(str);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = e2.length();
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                char charAt = i2 < e2.length() ? e2.charAt(i2) : ' ';
                if (Character.isLetterOrDigit(charAt)) {
                    sb.append(Character.toLowerCase(charAt));
                } else {
                    if (sb.length() > 0) {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                    }
                    if ((charAt == ',' || charAt == '.' || charAt == '!' || charAt == '?' || charAt == ';' || charAt == '\n' || charAt == 2404) && (!arrayList.isEmpty()) && !TX2.b(SK.S(arrayList), "|")) {
                        arrayList.add("|");
                    }
                }
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        if ((!arrayList.isEmpty()) && TX2.b(SK.S(arrayList), "|")) {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }
}
