package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class SQ {
    public static final List a = TK.m("ji", "jee", "जी");
    public static final HashSet b;
    public static final C7314sP0 c;

    static {
        Set h = AbstractC7835uU1.h("ji", "jee", "my", "meri", "mere", "mera", "apni", "apne", "apna", "ko", "ka", "ki", "ke", "se", "wali", "wale", "wala", "call", "phone", "number", "num", "no", "mob", "mobile", "cell", "new", "old", "home", "ghar", "office", "personal", "jio", "airtel", "vi", "vodafone", "idea", "bsnl", "sim", "whatsapp", "wa", "dear", "pyari", "pyare", "sweet", "जी", "मेरी", "मेरे", "मेरा", "को", "का", "की", "के", "আমার", "میری", "کو");
        HashSet hashSet = new HashSet();
        Iterator it = h.iterator();
        while (it.hasNext()) {
            hashSet.add(Normalizer.normalize((String) it.next(), Normalizer.Form.NFC));
        }
        b = hashSet;
        C7314sP0 c7314sP0 = new C7314sP0();
        a(c7314sP0, RQ.N, "mummy", "mummi", "mumy", "mumma", "mummaa", "mamma", "mommy", "mom", "mommi", "mum", "mother", "maa", "ma", "mata", "maata", "maai", "maiya", "ammi", "amma", "ammu", "ammijaan", "aai", "aayi", "aama", "मम्मी", "माँ", "मां", "माता", "अम्मी", "अम्मा", "मम्मा", "आई", "आमा", "মা", "আম্মু", "امی", "ماں");
        a(c7314sP0, RQ.O, "papa", "pappa", "papaa", "paapa", "dad", "daddy", "dady", "father", "pita", "pitaji", "pitashri", "abbu", "abba", "abbajaan", "babuji", "bauji", "bapu", "bapuji", "buba", "buwa", "पापा", "पिता", "अब्बू", "अब्बा", "डैडी", "बुबा", "बुवा", "বাবা", "আব্বু", "ابو", "ابا");
        a(c7314sP0, RQ.P, "bhai", "bhaiya", "bhaiyaa", "bhaiyya", "bhaia", "bhaiyu", "bhayya", "bhaijaan", "bhaisahab", "bhaisaab", "bro", "brother", "bhau", "veer", "dai", "daju", "dajyu", "भाई", "भैया", "भइया", "भैय्या", "भाऊ", "दाइ", "दाजु", "ভাই", "দাদা", "ভাইয়া", "بھائی");
        a(c7314sP0, RQ.Q, "didi", "dii", "di", "sister", "sis", "behen", "bahen", "behan", "bahan", "behna", "baji", "aapi", "apa", "apu", "दीदी", "दिदी", "बहन", "बहिन", "দিদি", "বোন", "আপু", "باجی", "بہن", "آپی");
        a(c7314sP0, RQ.R, "wife", "wifey", "biwi", "bivi", "patni", "begum", "gharwali", "missus", "bou", "पत्नी", "बीवी", "घरवाली", "বউ", "বৌ", "স্ত্রী", "بیوی", "بیگم");
        a(c7314sP0, RQ.S, "husband", "hubby", "pati", "patidev", "shohar", "पति", "স্বামী", "شوہر");
        a(c7314sP0, RQ.T, "beta", "son", "बेटा");
        a(c7314sP0, RQ.U, "beti", "daughter", "बेटी");
        a(c7314sP0, RQ.V, "dadi", "daadi", "dadima", "thakuma", "दादी", "ঠাকুমা");
        a(c7314sP0, RQ.W, "nani", "naani", "nanima", "dida", "नानी", "দিদা");
        a(c7314sP0, RQ.X, "grandma", "granny", "grandmother");
        a(c7314sP0, RQ.Y, "dadaji", "दादा");
        a(c7314sP0, RQ.Z, "nana", "naana", "nanaji", "नाना");
        a(c7314sP0, RQ.a0, "grandpa", "grandfather", "dadu", "দাদু");
        a(c7314sP0, RQ.b0, "chacha", "chachu", "kaka", "चाचा", "কাকা");
        a(c7314sP0, RQ.c0, "chachi", "kaki", "चाची", "কাকি");
        a(c7314sP0, RQ.d0, "mama", "mamu", "mamoo", "मामा", "মামা");
        a(c7314sP0, RQ.e0, "mami", "मामी", "মামি");
        a(c7314sP0, RQ.f0, "mausi", "masi", "maasi", "mosi", "मौसी", "मासी", "মাসি");
        a(c7314sP0, RQ.g0, "mausa", "masa", "मौसा");
        a(c7314sP0, RQ.h0, "bua", "phuphi", "fufi", "pishi", "pisi", "बुआ", "পিসি");
        a(c7314sP0, RQ.i0, "fufa", "phupha", "फूफा");
        a(c7314sP0, RQ.j0, "tau", "taya", "tayaji", "ताऊ");
        a(c7314sP0, RQ.k0, "tai", "ताई");
        a(c7314sP0, RQ.l0, "uncle");
        a(c7314sP0, RQ.m0, "aunty", "aunti", "auntie", "anty");
        c = c7314sP0.b();
    }

    public static final void a(C7314sP0 c7314sP0, RQ rq, String... strArr) {
        for (String str : strArr) {
            c7314sP0.put(Normalizer.normalize(str, Normalizer.Form.NFC), rq);
        }
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3067bR c3067bR = (C3067bR) it.next();
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C3067bR c3067bR2 = (C3067bR) it2.next();
                    if (!TX2.b(c3067bR2.a, c3067bR.a)) {
                        StringBuilder sb = new StringBuilder();
                        String str = c3067bR2.b;
                        int length = str.length();
                        for (int i = 0; i < length; i++) {
                            char charAt = str.charAt(i);
                            if ('0' <= charAt && charAt < ':') {
                                sb.append(charAt);
                            }
                        }
                        String q0 = AbstractC1564Pa2.q0(10, sb.toString());
                        if (q0.length() >= 7) {
                            StringBuilder sb2 = new StringBuilder();
                            String str2 = c3067bR.b;
                            int length2 = str2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                char charAt2 = str2.charAt(i2);
                                if ('0' <= charAt2 && charAt2 < ':') {
                                    sb2.append(charAt2);
                                }
                            }
                            if (q0.equals(AbstractC1564Pa2.q0(10, sb2.toString()))) {
                                break;
                            }
                        }
                    }
                }
            }
            arrayList.add(c3067bR);
        }
        return arrayList;
    }

    public static RQ c(String str) {
        RQ rq;
        C7314sP0 c7314sP0 = c;
        RQ rq2 = (RQ) c7314sP0.get(str);
        if (rq2 != null) {
            return rq2;
        }
        for (String str2 : a) {
            if (str.length() > str2.length() + 1 && AbstractC2396Xa2.m(str, str2, false) && (rq = (RQ) c7314sP0.get(AbstractC1564Pa2.B(str2.length(), str))) != null) {
                return rq;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(String str, ArrayList arrayList) {
        C4138fi0 c4138fi0;
        Object obj;
        List p = AbstractC0748He1.p(str);
        if (p.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        String str2 = null;
        while (it.hasNext()) {
            C3067bR c3067bR = (C3067bR) it.next();
            Map map = AbstractC0748He1.a;
            String str3 = c3067bR.a;
            List p2 = AbstractC0748He1.p(str3);
            if (!p.isEmpty() && p.size() <= p2.size()) {
                int size = p2.size() - p.size();
                int i = -1;
                if (size >= 0) {
                    int i2 = 0;
                    while (true) {
                        int size2 = p.size();
                        int i3 = 0;
                        boolean z = false;
                        while (true) {
                            if (i3 < size2) {
                                C0540Fe1 c0540Fe1 = (C0540Fe1) p.get(i3);
                                C0540Fe1 c0540Fe12 = (C0540Fe1) p2.get(i2 + i3);
                                if (!AbstractC0748He1.l(c0540Fe1, c0540Fe12, true)) {
                                    break;
                                }
                                if (c0540Fe1.d != c0540Fe12.d) {
                                    z = true;
                                }
                                i3++;
                            } else {
                                if (!z) {
                                    c4138fi0 = new C4138fi0(true, (String) null);
                                    break;
                                }
                                if (i < 0) {
                                    i = i2;
                                }
                            }
                        }
                        if (i2 == size) {
                            break;
                        }
                        i2++;
                    }
                    if (c4138fi0 == null) {
                        obj = null;
                    } else {
                        if (c4138fi0.b) {
                            return null;
                        }
                        obj = null;
                        String str4 = c4138fi0.a;
                        if (str4 != null) {
                            if (str2 == null) {
                                str2 = str4;
                            } else if (!str2.equalsIgnoreCase(str4)) {
                                return null;
                            }
                            arrayList2.add(c3067bR);
                            if (b(arrayList2).size() > 1) {
                                return null;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                if (i >= 0) {
                    Iterator it2 = p.iterator();
                    int i4 = 0;
                    while (it2.hasNext()) {
                        i4 += ((C0540Fe1) it2.next()).c.length();
                    }
                    if (i4 >= 3) {
                        ArrayList m = AbstractC0748He1.m(str3);
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = m.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            Map map2 = AbstractC0748He1.a;
                            if (AbstractC0748He1.o(Normalizer.normalize((String) next, Normalizer.Form.NFKC)) != null) {
                                arrayList3.add(next);
                            }
                        }
                        if (arrayList3.size() != p2.size()) {
                            arrayList3 = new ArrayList(UK.t(p2, 10));
                            Iterator it4 = p2.iterator();
                            while (it4.hasNext()) {
                                arrayList3.add(((C0540Fe1) it4.next()).a);
                            }
                        }
                        c4138fi0 = new C4138fi0(false, SK.R(BU2.v(i, p.size() + i), " ", null, null, new MR0(7, arrayList3), 30));
                        if (c4138fi0 == null) {
                        }
                    }
                }
            }
            c4138fi0 = null;
            if (c4138fi0 == null) {
            }
        }
        return str2;
    }

    public static int e(String str, RQ rq) {
        ArrayList f = f(g(str));
        if (f.isEmpty()) {
            return 3;
        }
        ArrayList arrayList = new ArrayList(UK.t(f, 10));
        Iterator it = f.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        if (!arrayList.contains(rq)) {
            return 3;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((RQ) it2.next()) != rq) {
                    return 2;
                }
            }
        }
        return 1;
    }

    public static ArrayList f(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = (String) next;
            if (!b.contains(str)) {
                int i = 0;
                while (true) {
                    if (i >= str.length()) {
                        break;
                    }
                    if (!Character.isDigit(str.charAt(i))) {
                        arrayList2.add(next);
                        break;
                    }
                    i++;
                }
            }
        }
        return arrayList2;
    }

    public static ArrayList g(String str) {
        String lowerCase = Normalizer.normalize(str, Normalizer.Form.NFC).toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            int type = Character.getType(charAt);
            boolean z = true;
            boolean z2 = type == 6 || type == 8 || type == 7;
            if (charAt != 8205 && charAt != 8204) {
                z = false;
            }
            if (Character.isLetterOrDigit(charAt) || z2 || z) {
                if (!z && (!z2 || sb.length() != 0)) {
                    sb.append(charAt);
                }
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
