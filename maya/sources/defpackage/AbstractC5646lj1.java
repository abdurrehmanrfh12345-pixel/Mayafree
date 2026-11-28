package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: lj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5646lj1 {
    public static final List a;
    public static final Set b;
    public static final Map c;
    public static final Set d;
    public static final Set e;
    public static final Map f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;

    static {
        Boolean bool = Boolean.FALSE;
        C1727Qp1 c1727Qp1 = new C1727Qp1("oongaa", bool);
        C1727Qp1 c1727Qp12 = new C1727Qp1("ungaa", bool);
        C1727Qp1 c1727Qp13 = new C1727Qp1("oonga", bool);
        C1727Qp1 c1727Qp14 = new C1727Qp1("unga", bool);
        Boolean bool2 = Boolean.TRUE;
        a = TK.m(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, new C1727Qp1("oongi", bool2), new C1727Qp1("ungi", bool2));
        b = AbstractC7835uU1.h("hun", "hoon", "hu", "hoo", "huun");
        c = CP0.f(new C1727Qp1("maine", new C1727Qp1("{N} ne", "unhone")), new C1727Qp1("mujhe", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("mujhko", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("mujko", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("meko", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("mereko", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("merko", new C1727Qp1("{N} ko", "unhe")), new C1727Qp1("mujhse", new C1727Qp1("{N} se", "unse")), new C1727Qp1("mujhpe", new C1727Qp1("{N} pe", "un pe")), new C1727Qp1("mujhpar", new C1727Qp1("{N} par", "un par")), new C1727Qp1("mujh", new C1727Qp1("{N}", "un")), new C1727Qp1("mera", new C1727Qp1("{N} ka", "unka")), new C1727Qp1("meri", new C1727Qp1("{N} ki", "unki")), new C1727Qp1("mere", new C1727Qp1("{N} ke", "unke")));
        d = AbstractC7835uU1.h("i", "i'm", "i'll", "i've", "i'd", "my", "mine", "myself");
        e = AbstractC7835uU1.h("can", "can't", "cannot", "could", "couldn't", "will", "won't", "would", "wouldn't", "should", "shouldn't", "may", "might", "must", "shall", "was", "wasn't", "did", "didn't", "had", "hadn't");
        f = CP0.f(new C1727Qp1("raha", "rahe"), new C1727Qp1("rha", "rhe"), new C1727Qp1("rahaa", "rahe"), new C1727Qp1("gaya", "gaye"), new C1727Qp1("gya", "gye"), new C1727Qp1("gayaa", "gaye"), new C1727Qp1("chuka", "chuke"), new C1727Qp1("sakta", "sakte"), new C1727Qp1("skta", "skte"), new C1727Qp1("paya", "paye"), new C1727Qp1("paaya", "paaye"), new C1727Qp1("tha", "the"), new C1727Qp1("thaa", "the"), new C1727Qp1("hua", "hue"));
        g = AbstractC7835uU1.h("rahi", "rhi", "gayi", "gai", "gyi", "chuki", "sakti", "skti", "thi", "hui", "payi", "paayi");
        h = AbstractC7835uU1.h("zinda", "jinda", "jyada", "zyada", "ziyada", "kya", "na", "ka", "ya", "sa", "bhi", "hi", "ki", "nahi", "nhi", "abhi", "yahi", "wahi", "ji", "sahi", "pakka", "bhai", "pati", "saathi", "sathi", "padosi", "aadmi", "admi", "papa", "beta", "chacha", "mama", "nana", "dada", "raja", "neta", "pita", "bhaiya", "bhaiyya", "bachcha", "baccha");
        i = AbstractC7835uU1.h("ki", "aur", "or", "to", "toh", "ab", "abhi", "bas", "haan", "han", "ha", "kal", "aaj", "parso", "phir", "fir", "par", "lekin", "magar", "shayad", "sorry", "bhai", "yaar", "yar", "ok", "okay", "acha", "accha", "achha", "sun", "suno", "dekho", "jab", "agar", "kyunki", "kyonki", "isliye", "tab", "sach", "ji", "haanji", "waise", "vaise", "baad", "pehle", "hello", "hi", "hey", "dear");
        j = AbstractC7835uU1.h("ghar", "office", "ofis", "minute", "minutes", "min", "mins", "ghante", "ghanta", "ghanton", "din", "dino", "raste", "raaste", "rastey", "gaadi", "gadi", "car", "bus", "train", "metro", "market", "bazaar", "bazar", "college", "school", "shop", "dukaan", "dukan", "kamre", "kamra", "room", "meeting", "traffic", "hospital", "city", "sheher", "shehar", "gaon", "gaanv", "mahine", "saal", "hafte", "week", "time", "der", "jaldi", "kaam", "call", "line", "beech", "andar", "bahar");
        k = AbstractC7835uU1.h("hi", "hello", "hey", "namaste", "namaskar", "dear", "salaam", "salam", "bhai", "ji");
        l = AbstractC7835uU1.h("assistant", "asistant", "behalf");
    }

    public static String a(String str) {
        if (str.length() <= 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public static C1727Qp1 b(String str) {
        for (C1727Qp1 c1727Qp1 : a) {
            String str2 = (String) c1727Qp1.N;
            Boolean bool = (Boolean) c1727Qp1.O;
            bool.getClass();
            if (str.length() > str2.length() && AbstractC2396Xa2.m(str, str2, false)) {
                return new C1727Qp1(AbstractC1564Pa2.B(str2.length(), str), bool);
            }
        }
        return null;
    }

    public static String c(String str, String str2) {
        Character F = AbstractC1564Pa2.F(str);
        return (F == null || !Character.isUpperCase(F.charValue())) ? str2 : a(str2);
    }

    public static final String d(C1929So c1929So, boolean z) {
        String str;
        if (c1929So.b) {
            str = c1929So.a ? "she" : "he";
        } else {
            c1929So.b = true;
            str = (String) c1929So.c;
        }
        return z ? a(str) : str;
    }

    public static ArrayList e(String str) {
        int i2;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i3 = 0;
        boolean z = false;
        while (i3 < length) {
            char charAt = str.charAt(i3);
            boolean z2 = true;
            boolean z3 = (charAt == '\'' || charAt == 8217) && z && (i2 = i3 + 1) < str.length() && Character.isLetter(str.charAt(i2));
            if (!Character.isLetterOrDigit(charAt) && !z3) {
                z2 = false;
            }
            if (z2 != z && sb.length() > 0) {
                arrayList.add(new C4394gj1(sb.toString(), z));
                sb.setLength(0);
            }
            if (charAt == 8217) {
                charAt = '\'';
            }
            sb.append(charAt);
            i3++;
            z = z2;
        }
        if (sb.length() > 0) {
            arrayList.add(new C4394gj1(sb.toString(), z));
        }
        return arrayList;
    }

    public static Set f(String str) {
        ArrayList e2 = e(str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        Iterator it = e2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C4394gj1 c4394gj1 = (C4394gj1) next;
            if (c4394gj1.b && c4394gj1.a.length() >= 2) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C4394gj1) it2.next()).a);
        }
        return SK.t0(arrayList2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0336, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:247:0x0676. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:89:0x02a0. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0336 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x01da A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:442:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x09ef  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0b80  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0b90  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0bc6  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0b55  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0b71  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MO2 g(String str, C5396kj1 c5396kj1, String str2) {
        boolean z;
        int i2;
        String str3;
        Iterator it;
        int length;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        List list;
        boolean z4;
        boolean z5;
        Set set;
        Set set2;
        boolean z6;
        String str4;
        String str5;
        String str6;
        Set set3;
        HashMap hashMap;
        C1929So c1929So;
        boolean z7;
        int i3;
        Set set4;
        String str7;
        Set set5;
        HashMap hashMap2;
        List list2;
        C4143fj1 c4143fj1;
        C1929So c1929So2;
        Object obj;
        Map map;
        Object obj2;
        boolean z8;
        String str8;
        int i4;
        Integer num;
        Map map2;
        Map map3;
        Set set6;
        String str9;
        int i5;
        String str10;
        Object obj3;
        boolean z9;
        String s;
        String str11;
        Iterator it2;
        Object next;
        int i6;
        Iterable k2;
        C8954yy0 it3;
        String str12 = str;
        C5396kj1 c5396kj12 = c5396kj1;
        int i7 = 1;
        ArrayList e2 = e(str);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = e2.iterator();
        int i8 = 0;
        boolean z10 = true;
        while (it4.hasNext()) {
            int i9 = i8 + 1;
            C4394gj1 c4394gj1 = (C4394gj1) it4.next();
            if (c4394gj1.b) {
                arrayList3.add(Integer.valueOf(i8));
            } else {
                String str13 = c4394gj1.a;
                int i10 = 0;
                while (true) {
                    if (i10 >= str13.length()) {
                        break;
                    }
                    if (AbstractC1564Pa2.y(".!?,;:\n—–()\"…|", str13.charAt(i10))) {
                        if (!arrayList3.isEmpty()) {
                            arrayList2.add(new C4143fj1(arrayList3, z10, AbstractC1564Pa2.y(c4394gj1.a, ',')));
                            arrayList3 = new ArrayList();
                            z10 = false;
                        }
                        String str14 = c4394gj1.a;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= str14.length()) {
                                break;
                            }
                            if (AbstractC1564Pa2.y(".!?\n…", str14.charAt(i11))) {
                                z10 = true;
                                break;
                            }
                            i11++;
                        }
                    } else {
                        i10++;
                    }
                }
            }
            i8 = i9;
        }
        if (!arrayList3.isEmpty()) {
            arrayList2.add(new C4143fj1(arrayList3, z10, false));
        }
        String str15 = c5396kj12.a;
        Set f2 = f(str15);
        String str16 = c5396kj12.c;
        Set f3 = f(str16);
        Set f4 = f(str2);
        String obj4 = AbstractC1564Pa2.s0(str15).toString();
        if (obj4.length() > 0) {
            obj4 = Character.toUpperCase(obj4.charAt(0)) + obj4.substring(1);
        }
        HashMap hashMap3 = new HashMap();
        boolean z11 = c5396kj12.b;
        C1929So c1929So3 = new C1929So(obj4, z11);
        Iterator it5 = arrayList2.iterator();
        boolean z12 = false;
        int i12 = 0;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        while (true) {
            boolean hasNext = it5.hasNext();
            H30<String> h30 = null;
            h30 = null;
            boolean z16 = c5396kj12.d;
            String str17 = " ";
            int i13 = -1;
            if (!hasNext) {
                String str18 = str12;
                ArrayList arrayList4 = arrayList2;
                String str19 = obj4;
                String str20 = str16;
                Set set7 = f3;
                Set set8 = f4;
                HashMap hashMap4 = hashMap3;
                int i14 = i7;
                if (z12) {
                    return new C4895ij1(i14, str18);
                }
                if (!z13 && !z14) {
                    return new C4645hj1(str18);
                }
                String obj5 = AbstractC1564Pa2.s0(str20).toString();
                if (obj5.length() > 0) {
                    obj5 = Character.toUpperCase(obj5.charAt(0)) + obj5.substring(1);
                }
                if (obj5.length() > 0) {
                    Set f5 = f(str);
                    if (!(f5 instanceof Collection) || !f5.isEmpty()) {
                        Iterator it6 = f5.iterator();
                        while (it6.hasNext()) {
                            Set set9 = set7;
                            if (set9.contains((String) it6.next())) {
                                z4 = false;
                                if (z4) {
                                    z = true;
                                    if (z) {
                                        i2 = 0;
                                    } else {
                                        String g2 = z13 ? AbstractC6454oy.g(AbstractC8195vw.o("main ", obj5, " bol ", z16 ? "rahi" : "raha", " hoon, "), str19, " ki taraf se.") : AT0.i("this is ", obj5, ", speaking for ", str19, ".");
                                        C4143fj1 c4143fj12 = (C4143fj1) SK.M(arrayList4);
                                        if (c4143fj12 != null && (list = c4143fj12.a) != null) {
                                            ArrayList arrayList5 = new ArrayList(UK.t(list, 10));
                                            Iterator it7 = list.iterator();
                                            while (it7.hasNext()) {
                                                arrayList5.add(((C4394gj1) e2.get(((Number) it7.next()).intValue())).a.toLowerCase(Locale.ROOT));
                                            }
                                            h30 = arrayList5;
                                        }
                                        if (h30 == null) {
                                            h30 = H30.N;
                                        }
                                        if (arrayList4.size() <= 1 || z15 || h30.size() > 3) {
                                            arrayList = arrayList4;
                                        } else {
                                            arrayList = arrayList4;
                                            if (((C4143fj1) arrayList.get(0)).c) {
                                                if (!h30.isEmpty()) {
                                                    for (String str21 : h30) {
                                                        Set set10 = set8;
                                                        if (set10.contains(str21) || k.contains(str21)) {
                                                            z3 = true;
                                                            if (z3) {
                                                                z2 = true;
                                                                if (z2) {
                                                                    i2 = 0;
                                                                    hashMap4.put(-1, a(g2) + " ");
                                                                } else {
                                                                    int intValue = ((Number) ((C4143fj1) arrayList.get(1)).a.get(0)).intValue();
                                                                    C4394gj1 c4394gj12 = (C4394gj1) e2.get(intValue);
                                                                    if (hashMap4.get(Integer.valueOf(intValue)) == null) {
                                                                        String str22 = c4394gj12.a;
                                                                        if (str22.length() > 0) {
                                                                            str22 = Character.toUpperCase(str22.charAt(0)) + str22.substring(1);
                                                                        }
                                                                        c4394gj12.a = str22;
                                                                    }
                                                                    Integer valueOf = Integer.valueOf(intValue);
                                                                    String str23 = (String) hashMap4.get(Integer.valueOf(intValue));
                                                                    if (str23 == null) {
                                                                        str23 = "";
                                                                    }
                                                                    if (str23.length() > 0) {
                                                                        i2 = 0;
                                                                        str23 = Character.toUpperCase(str23.charAt(0)) + str23.substring(1);
                                                                    } else {
                                                                        i2 = 0;
                                                                    }
                                                                    hashMap4.put(valueOf, g2 + " " + str23);
                                                                }
                                                            }
                                                        } else {
                                                            set8 = set10;
                                                        }
                                                    }
                                                }
                                                z3 = false;
                                                if (z3) {
                                                }
                                            }
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                    }
                                    str3 = (String) hashMap4.get(-1);
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    StringBuilder sb = new StringBuilder(str3);
                                    it = e2.iterator();
                                    int i15 = i2;
                                    while (it.hasNext()) {
                                        int i16 = i15 + 1;
                                        C4394gj1 c4394gj13 = (C4394gj1) it.next();
                                        String str24 = (String) hashMap4.get(Integer.valueOf(i15));
                                        if (str24 == null) {
                                            str24 = "";
                                        }
                                        sb.append(str24);
                                        sb.append(c4394gj13.a);
                                        i15 = i16;
                                    }
                                    String sb2 = sb.toString();
                                    StringBuilder sb3 = new StringBuilder(sb2.length());
                                    length = sb2.length();
                                    while (i2 < length) {
                                        char charAt = sb2.charAt(i2);
                                        if (charAt != ' ' || !AbstractC1564Pa2.C(sb3, ' ')) {
                                            sb3.append(charAt);
                                        }
                                        i2++;
                                    }
                                    return new C5145jj1(AbstractC1564Pa2.s0(sb3.toString()).toString());
                                }
                            } else {
                                set7 = set9;
                            }
                        }
                    }
                    z4 = true;
                    if (z4) {
                    }
                }
                z = false;
                if (z) {
                }
                str3 = (String) hashMap4.get(-1);
                if (str3 == null) {
                }
                StringBuilder sb4 = new StringBuilder(str3);
                it = e2.iterator();
                int i152 = i2;
                while (it.hasNext()) {
                }
                String sb22 = sb4.toString();
                StringBuilder sb32 = new StringBuilder(sb22.length());
                length = sb22.length();
                while (i2 < length) {
                }
                return new C5145jj1(AbstractC1564Pa2.s0(sb32.toString()).toString());
            }
            int i17 = i12 + 1;
            C4143fj1 c4143fj13 = (C4143fj1) it5.next();
            Iterator it8 = it5;
            ArrayList arrayList6 = arrayList2;
            ArrayList arrayList7 = new ArrayList(UK.t(c4143fj13.a, 10));
            for (Iterator it9 = r1.iterator(); it9.hasNext(); it9 = it9) {
                arrayList7.add(((C4394gj1) e2.get(((Number) it9.next()).intValue())).a.toLowerCase(Locale.ROOT));
            }
            if (!arrayList7.isEmpty()) {
                Iterator it10 = arrayList7.iterator();
                while (it10.hasNext()) {
                    if (f2.contains((String) it10.next())) {
                        z5 = true;
                        if (!arrayList7.isEmpty()) {
                            Iterator it11 = arrayList7.iterator();
                            while (it11.hasNext()) {
                                Iterator it12 = it11;
                                String str25 = (String) it11.next();
                                if (f3.contains(str25)) {
                                    set = f2;
                                } else {
                                    set = f2;
                                    if (!l.contains(str25)) {
                                        it11 = it12;
                                        f2 = set;
                                    }
                                }
                                set2 = f3;
                                z6 = true;
                                if (!z5 || z6) {
                                    str4 = str12;
                                    str5 = obj4;
                                    str6 = str16;
                                    set3 = f4;
                                    hashMap = hashMap3;
                                    c1929So = c1929So3;
                                    z7 = z11;
                                    i3 = 1;
                                    if (z5) {
                                        c1929So.b = true;
                                    }
                                } else {
                                    C9204zy0 k3 = TK.k(arrayList7);
                                    ArrayList arrayList8 = new ArrayList();
                                    C8954yy0 it13 = k3.iterator();
                                    while (it13.P) {
                                        Object next2 = it13.next();
                                        if (b((String) arrayList7.get(((Number) next2).intValue())) != null) {
                                            arrayList8.add(next2);
                                        }
                                    }
                                    C9204zy0 k4 = TK.k(arrayList7);
                                    ArrayList arrayList9 = new ArrayList();
                                    C8954yy0 it14 = k4.iterator();
                                    while (true) {
                                        boolean z17 = it14.P;
                                        str6 = str16;
                                        Set set11 = b;
                                        if (z17) {
                                            Object next3 = it14.next();
                                            C8954yy0 c8954yy0 = it14;
                                            if (set11.contains(arrayList7.get(((Number) next3).intValue()))) {
                                                arrayList9.add(next3);
                                            }
                                            it14 = c8954yy0;
                                            str16 = str6;
                                        } else {
                                            boolean z18 = (arrayList8.isEmpty() ^ true) || (arrayList9.isEmpty() ^ true);
                                            C8954yy0 it15 = TK.k(arrayList7).iterator();
                                            Set set12 = set11;
                                            while (true) {
                                                boolean z19 = it15.P;
                                                set4 = j;
                                                str7 = str17;
                                                set5 = i;
                                                hashMap2 = hashMap3;
                                                list2 = c4143fj13.a;
                                                if (z19) {
                                                    next = it15.next();
                                                    int intValue2 = ((Number) next).intValue();
                                                    C8954yy0 c8954yy02 = it15;
                                                    String str26 = (String) arrayList7.get(intValue2);
                                                    c4143fj1 = c4143fj13;
                                                    int i18 = intValue2 - 1;
                                                    c1929So2 = c1929So3;
                                                    String str27 = (String) SK.N(i18, arrayList7);
                                                    switch (str26.hashCode()) {
                                                        case 107861:
                                                            str5 = obj4;
                                                            if (!str26.equals("mai")) {
                                                                continue;
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                            }
                                                            if (intValue2 != 0 && !SK.D(set5, str27) && !SK.D(f4, str27)) {
                                                                if (z18 && str27 != null) {
                                                                    i6 = 0;
                                                                    while (true) {
                                                                        if (i6 >= str27.length()) {
                                                                            break;
                                                                        }
                                                                        if (!Character.isDigit(str27.charAt(i6))) {
                                                                            if (!set4.contains(str27) && !Character.isUpperCase(AbstractC1564Pa2.E(((C4394gj1) e2.get(((Number) list2.get(i18)).intValue())).a))) {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            i6++;
                                                                        }
                                                                    }
                                                                }
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                            }
                                                            break;
                                                        case 107985:
                                                            str5 = obj4;
                                                            if (!str26.equals("mei")) {
                                                                continue;
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                            }
                                                            if (!z18) {
                                                                continue;
                                                            } else if (intValue2 != 0 && !SK.D(set5, str27)) {
                                                            }
                                                            str17 = str7;
                                                            hashMap3 = hashMap2;
                                                            c4143fj13 = c4143fj1;
                                                            it15 = c8954yy02;
                                                            obj4 = str5;
                                                            c1929So3 = c1929So2;
                                                            break;
                                                        case 3343801:
                                                            str5 = obj4;
                                                            if (!str26.equals("main")) {
                                                                continue;
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                            }
                                                            if (intValue2 != 0) {
                                                                if (z18) {
                                                                    i6 = 0;
                                                                    while (true) {
                                                                        if (i6 >= str27.length()) {
                                                                            break;
                                                                        }
                                                                        i6++;
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                                break;
                                                            }
                                                            break;
                                                        case 3347645:
                                                            if (str26.equals("mein")) {
                                                                str5 = obj4;
                                                                if (!z18) {
                                                                }
                                                                str17 = str7;
                                                                hashMap3 = hashMap2;
                                                                c4143fj13 = c4143fj1;
                                                                it15 = c8954yy02;
                                                                obj4 = str5;
                                                                c1929So3 = c1929So2;
                                                            }
                                                            break;
                                                        default:
                                                            str5 = obj4;
                                                            str17 = str7;
                                                            hashMap3 = hashMap2;
                                                            c4143fj13 = c4143fj1;
                                                            it15 = c8954yy02;
                                                            obj4 = str5;
                                                            c1929So3 = c1929So2;
                                                    }
                                                } else {
                                                    c4143fj1 = c4143fj13;
                                                    str5 = obj4;
                                                    c1929So2 = c1929So3;
                                                    obj = null;
                                                }
                                            }
                                            obj = next;
                                            Integer num2 = (Integer) obj;
                                            C9204zy0 k5 = TK.k(arrayList7);
                                            ArrayList arrayList10 = new ArrayList();
                                            C8954yy0 it16 = k5.iterator();
                                            while (true) {
                                                boolean z20 = it16.P;
                                                Map map4 = c;
                                                if (z20) {
                                                    Object next4 = it16.next();
                                                    C8954yy0 c8954yy03 = it16;
                                                    if (map4.containsKey(arrayList7.get(((Number) next4).intValue()))) {
                                                        arrayList10.add(next4);
                                                    }
                                                    it16 = c8954yy03;
                                                } else {
                                                    C9204zy0 k6 = TK.k(arrayList7);
                                                    ArrayList arrayList11 = new ArrayList();
                                                    C8954yy0 it17 = k6.iterator();
                                                    set3 = f4;
                                                    while (true) {
                                                        boolean z21 = it17.P;
                                                        Map map5 = map4;
                                                        Set set13 = d;
                                                        if (z21) {
                                                            Object next5 = it17.next();
                                                            C8954yy0 c8954yy04 = it17;
                                                            if (set13.contains(arrayList7.get(((Number) next5).intValue()))) {
                                                                arrayList11.add(next5);
                                                            }
                                                            map4 = map5;
                                                            it17 = c8954yy04;
                                                        } else {
                                                            if (num2 != null || !arrayList10.isEmpty() || z18 || !arrayList11.isEmpty()) {
                                                                Iterator it18 = arrayList8.iterator();
                                                                boolean z22 = false;
                                                                boolean z23 = false;
                                                                while (it18.hasNext()) {
                                                                    if (((Boolean) b((String) arrayList7.get(((Number) it18.next()).intValue())).O).booleanValue()) {
                                                                        z23 = true;
                                                                    } else {
                                                                        z22 = true;
                                                                    }
                                                                }
                                                                Iterator it19 = arrayList9.iterator();
                                                                while (true) {
                                                                    boolean hasNext2 = it19.hasNext();
                                                                    boolean z24 = z22;
                                                                    String str28 = "a";
                                                                    boolean z25 = z23;
                                                                    Set set14 = h;
                                                                    if (hasNext2) {
                                                                        String str29 = (String) SK.N(((Number) it19.next()).intValue() - 1, arrayList7);
                                                                        if (str29 == null || set14.contains(str29)) {
                                                                            it2 = it19;
                                                                        } else {
                                                                            it2 = it19;
                                                                            if (str29.length() >= 2) {
                                                                                z22 = AbstractC2396Xa2.m(str29, "a", false) ? true : z24;
                                                                                if (AbstractC2396Xa2.m(str29, "i", false)) {
                                                                                    it19 = it2;
                                                                                    z23 = true;
                                                                                } else {
                                                                                    z23 = z25;
                                                                                    it19 = it2;
                                                                                }
                                                                            }
                                                                        }
                                                                        z22 = z24;
                                                                        z23 = z25;
                                                                        it19 = it2;
                                                                    } else {
                                                                        Iterator it20 = arrayList7.iterator();
                                                                        boolean z26 = z24;
                                                                        Set set15 = set14;
                                                                        boolean z27 = z25;
                                                                        while (true) {
                                                                            boolean hasNext3 = it20.hasNext();
                                                                            String str30 = str28;
                                                                            Map map6 = f;
                                                                            if (hasNext3) {
                                                                                Iterator it21 = it20;
                                                                                String str31 = (String) it20.next();
                                                                                if (map6.containsKey(str31)) {
                                                                                    z26 = true;
                                                                                }
                                                                                str28 = str30;
                                                                                if (g.contains(str31)) {
                                                                                    it20 = it21;
                                                                                    z27 = true;
                                                                                } else {
                                                                                    it20 = it21;
                                                                                }
                                                                            } else {
                                                                                Boolean valueOf2 = z26 != z27 ? Boolean.valueOf(z27) : null;
                                                                                if (valueOf2 == null || !valueOf2.equals(Boolean.valueOf(z16)) || valueOf2.equals(Boolean.valueOf(z11))) {
                                                                                    if (str5.length() == 0) {
                                                                                        str12 = str;
                                                                                        c5396kj12 = c5396kj1;
                                                                                        i12 = i17;
                                                                                        it5 = it8;
                                                                                        arrayList2 = arrayList6;
                                                                                        f2 = set;
                                                                                        f3 = set2;
                                                                                        str16 = str6;
                                                                                        hashMap3 = hashMap2;
                                                                                        f4 = set3;
                                                                                        obj4 = str5;
                                                                                        c1929So3 = c1929So2;
                                                                                        i7 = 1;
                                                                                        z12 = true;
                                                                                    } else {
                                                                                        HashSet hashSet = new HashSet();
                                                                                        c1929So = c1929So2;
                                                                                        String str32 = (String) c1929So.c;
                                                                                        boolean z28 = c4143fj1.b;
                                                                                        if (num2 == null && arrayList10.isEmpty() && arrayList11.isEmpty()) {
                                                                                            int intValue3 = ((Number) list2.get(0)).intValue();
                                                                                            if (c1929So.b) {
                                                                                                z7 = z11;
                                                                                                str11 = "wo";
                                                                                            } else {
                                                                                                c1929So.b = true;
                                                                                                str11 = str32;
                                                                                                z7 = z11;
                                                                                            }
                                                                                            Integer valueOf3 = Integer.valueOf(intValue3);
                                                                                            map = map6;
                                                                                            obj2 = "i";
                                                                                            hashMap = hashMap2;
                                                                                            String str33 = (String) hashMap.get(Integer.valueOf(intValue3));
                                                                                            if (str33 == null) {
                                                                                                str33 = "";
                                                                                            }
                                                                                            if (z28) {
                                                                                                str11 = a(str11);
                                                                                            }
                                                                                            z8 = z28;
                                                                                            hashMap.put(valueOf3, str33 + str11 + str7);
                                                                                            C4394gj1 c4394gj14 = (C4394gj1) e2.get(intValue3);
                                                                                            String str34 = c4394gj14.a;
                                                                                            Locale locale = Locale.ROOT;
                                                                                            if (set5.contains(str34.toLowerCase(locale)) || set4.contains(c4394gj14.a.toLowerCase(locale))) {
                                                                                                String str35 = c4394gj14.a;
                                                                                                if (str35.length() > 0) {
                                                                                                    str35 = Character.toLowerCase(str35.charAt(0)) + str35.substring(1);
                                                                                                }
                                                                                                c4394gj14.a = str35;
                                                                                            }
                                                                                            z13 = true;
                                                                                            i13 = 0;
                                                                                        } else {
                                                                                            map = map6;
                                                                                            obj2 = "i";
                                                                                            z7 = z11;
                                                                                            hashMap = hashMap2;
                                                                                            z8 = z28;
                                                                                        }
                                                                                        int size = arrayList7.size();
                                                                                        int i19 = i13;
                                                                                        int i20 = 0;
                                                                                        while (i20 < size) {
                                                                                            C4394gj1 c4394gj15 = (C4394gj1) e2.get(((Number) list2.get(i20)).intValue());
                                                                                            String str36 = (String) arrayList7.get(i20);
                                                                                            if (num2 != null && i20 == num2.intValue()) {
                                                                                                String str37 = c4394gj15.a;
                                                                                                if (c1929So.b) {
                                                                                                    str8 = "wo";
                                                                                                } else {
                                                                                                    c1929So.b = true;
                                                                                                    str8 = str32;
                                                                                                }
                                                                                                c4394gj15.a = c(str37, str8);
                                                                                                hashSet.add(Integer.valueOf(i20));
                                                                                                i4 = size;
                                                                                                i19 = i20 + 1;
                                                                                                num = num2;
                                                                                                map2 = map5;
                                                                                                map3 = map;
                                                                                                set6 = set15;
                                                                                                str9 = str30;
                                                                                                i5 = 1;
                                                                                                z13 = true;
                                                                                                str10 = str32;
                                                                                            } else {
                                                                                                Map map7 = map5;
                                                                                                if (map7.containsKey(str36)) {
                                                                                                    String str38 = c4394gj15.a;
                                                                                                    C1727Qp1 c1727Qp1 = (C1727Qp1) CP0.c(str36, map7);
                                                                                                    i4 = size;
                                                                                                    String str39 = (String) c1727Qp1.N;
                                                                                                    String str40 = (String) c1727Qp1.O;
                                                                                                    if (c1929So.b) {
                                                                                                        num = num2;
                                                                                                        s = str40;
                                                                                                    } else {
                                                                                                        num = num2;
                                                                                                        s = AbstractC2396Xa2.s(str39, "{N}", str32, false);
                                                                                                    }
                                                                                                    c1929So.b = true;
                                                                                                    c4394gj15.a = c(str38, s);
                                                                                                    hashSet.add(Integer.valueOf(i20));
                                                                                                    str10 = str32;
                                                                                                    map2 = map7;
                                                                                                    map3 = map;
                                                                                                    set6 = set15;
                                                                                                    str9 = str30;
                                                                                                    i5 = 1;
                                                                                                    z13 = true;
                                                                                                } else {
                                                                                                    i4 = size;
                                                                                                    num = num2;
                                                                                                    if (set13.contains(str36)) {
                                                                                                        C4394gj1 c4394gj16 = (C4394gj1) e2.get(((Number) list2.get(i20)).intValue());
                                                                                                        boolean z29 = i20 == 0 && z8;
                                                                                                        String str41 = (String) arrayList7.get(i20);
                                                                                                        int hashCode = str41.hashCode();
                                                                                                        boolean z30 = c1929So.a;
                                                                                                        switch (hashCode) {
                                                                                                            case -1059117320:
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                if (str41.equals("myself")) {
                                                                                                                    c1929So.b = true;
                                                                                                                    c4394gj16.a = z30 ? "herself" : "himself";
                                                                                                                }
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 105:
                                                                                                                obj3 = obj2;
                                                                                                                if (str41.equals(obj3)) {
                                                                                                                    int i21 = i20 + 1;
                                                                                                                    String str42 = (String) SK.N(i21, arrayList7);
                                                                                                                    if (str42 == null) {
                                                                                                                        str10 = str32;
                                                                                                                    } else {
                                                                                                                        C4394gj1 c4394gj17 = (C4394gj1) e2.get(((Number) list2.get(i21)).intValue());
                                                                                                                        str10 = str32;
                                                                                                                        if (str42.equals("am")) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                            c4394gj17.a = "is";
                                                                                                                        } else if (str42.equals("have")) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                            c4394gj17.a = "has";
                                                                                                                        } else if (str42.equals("haven't")) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                            c4394gj17.a = "hasn't";
                                                                                                                        } else if (str42.equals("do")) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                            c4394gj17.a = "does";
                                                                                                                        } else if (str42.equals("don't") ? true : str42.equals("dont")) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                            c4394gj17.a = "doesn't";
                                                                                                                        } else if (e.contains(str42)) {
                                                                                                                            c4394gj16.a = d(c1929So, z29);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    z9 = true;
                                                                                                                    break;
                                                                                                                } else {
                                                                                                                    str10 = str32;
                                                                                                                }
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 3500:
                                                                                                                if (str41.equals("my")) {
                                                                                                                    String a2 = c1929So.a();
                                                                                                                    if (z29) {
                                                                                                                        a2 = a(a2);
                                                                                                                    }
                                                                                                                    c4394gj16.a = a2;
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 102214:
                                                                                                                if (str41.equals("i'd")) {
                                                                                                                    c4394gj16.a = AbstractC5894mj.j(d(c1929So, z29), " would");
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 102223:
                                                                                                                if (str41.equals("i'm")) {
                                                                                                                    c4394gj16.a = AbstractC5894mj.j(d(c1929So, z29), " is");
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 3168990:
                                                                                                                if (str41.equals("i'll")) {
                                                                                                                    c4394gj16.a = AbstractC5894mj.j(d(c1929So, z29), " will");
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 3169293:
                                                                                                                if (str41.equals("i've")) {
                                                                                                                    c4394gj16.a = AbstractC5894mj.j(d(c1929So, z29), " has");
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            case 3351635:
                                                                                                                if (str41.equals("mine")) {
                                                                                                                    String a3 = c1929So.a();
                                                                                                                    if (!AbstractC2396Xa2.m(a3, "'s", false)) {
                                                                                                                        a3 = z30 ? "hers" : "his";
                                                                                                                    }
                                                                                                                    c4394gj16.a = a3;
                                                                                                                }
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                            default:
                                                                                                                str10 = str32;
                                                                                                                obj3 = obj2;
                                                                                                                z9 = false;
                                                                                                                break;
                                                                                                        }
                                                                                                        if (z9) {
                                                                                                            return new C4895ij1(2, str);
                                                                                                        }
                                                                                                        hashSet.add(Integer.valueOf(i20));
                                                                                                        obj2 = obj3;
                                                                                                        map2 = map7;
                                                                                                        map3 = map;
                                                                                                        set6 = set15;
                                                                                                        str9 = str30;
                                                                                                        i5 = 1;
                                                                                                        z14 = true;
                                                                                                    } else {
                                                                                                        str10 = str32;
                                                                                                        Object obj6 = obj2;
                                                                                                        if (b(str36) != null) {
                                                                                                            String str43 = c4394gj15.a;
                                                                                                            C1727Qp1 b2 = b(str36.toLowerCase(Locale.ROOT));
                                                                                                            if (b2 == null) {
                                                                                                                obj2 = obj6;
                                                                                                                map2 = map7;
                                                                                                            } else {
                                                                                                                String str44 = (String) b2.N;
                                                                                                                boolean booleanValue = ((Boolean) b2.O).booleanValue();
                                                                                                                obj2 = obj6;
                                                                                                                String str45 = TX2.b(str44, "h") ? "ho" : str44;
                                                                                                                map2 = map7;
                                                                                                                String str46 = booleanValue ? "engi" : "enge";
                                                                                                                str36 = TX2.b(str45, "ho") ? booleanValue ? "hongi" : "honge" : AbstractC1564Pa2.y("aeiou", AbstractC1564Pa2.N(str45)) ? AbstractC3830eU.j(str45, "y", str46) : str45.concat(str46);
                                                                                                            }
                                                                                                            c4394gj15.a = c(str43, str36);
                                                                                                            map3 = map;
                                                                                                            set6 = set15;
                                                                                                            str9 = str30;
                                                                                                        } else {
                                                                                                            Set set16 = set12;
                                                                                                            obj2 = obj6;
                                                                                                            map2 = map7;
                                                                                                            if (set16.contains(str36)) {
                                                                                                                c4394gj15.a = c(c4394gj15.a, "hain");
                                                                                                                int i22 = i20 - 1;
                                                                                                                if (i22 >= 0 && !hashSet.contains(Integer.valueOf(i22))) {
                                                                                                                    C4394gj1 c4394gj18 = (C4394gj1) e2.get(((Number) list2.get(i22)).intValue());
                                                                                                                    String lowerCase = c4394gj18.a.toLowerCase(Locale.ROOT);
                                                                                                                    if (lowerCase.length() > 1) {
                                                                                                                        str9 = str30;
                                                                                                                        if (AbstractC2396Xa2.m(lowerCase, str9, false)) {
                                                                                                                            set6 = set15;
                                                                                                                            if (set6.contains(lowerCase)) {
                                                                                                                                set12 = set16;
                                                                                                                            } else {
                                                                                                                                set12 = set16;
                                                                                                                                c4394gj18.a = AbstractC5894mj.j(AbstractC1564Pa2.v0(c4394gj18.a, 'a', 'A'), "e");
                                                                                                                                map3 = map;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            set12 = set16;
                                                                                                                            set6 = set15;
                                                                                                                        }
                                                                                                                        map3 = map;
                                                                                                                    }
                                                                                                                }
                                                                                                                set12 = set16;
                                                                                                                set6 = set15;
                                                                                                                str9 = str30;
                                                                                                                map3 = map;
                                                                                                            } else {
                                                                                                                set12 = set16;
                                                                                                                set6 = set15;
                                                                                                                str9 = str30;
                                                                                                                if (i19 >= 0 && i19 <= i20) {
                                                                                                                    map3 = map;
                                                                                                                    if (map3.containsKey(str36)) {
                                                                                                                        c4394gj15.a = c(c4394gj15.a, (String) CP0.c(str36, map3));
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    map3 = map;
                                                                                                                }
                                                                                                                i5 = 1;
                                                                                                            }
                                                                                                        }
                                                                                                        i5 = 1;
                                                                                                        z13 = true;
                                                                                                    }
                                                                                                    i20 += i5;
                                                                                                    map = map3;
                                                                                                    str30 = str9;
                                                                                                    set15 = set6;
                                                                                                    size = i4;
                                                                                                    num2 = num;
                                                                                                    str32 = str10;
                                                                                                    map5 = map2;
                                                                                                }
                                                                                            }
                                                                                            i20 += i5;
                                                                                            map = map3;
                                                                                            str30 = str9;
                                                                                            set15 = set6;
                                                                                            size = i4;
                                                                                            num2 = num;
                                                                                            str32 = str10;
                                                                                            map5 = map2;
                                                                                        }
                                                                                        str4 = str;
                                                                                        i3 = 1;
                                                                                        if (i12 == 0) {
                                                                                            c5396kj12 = c5396kj1;
                                                                                            c1929So3 = c1929So;
                                                                                            i7 = 1;
                                                                                            z15 = true;
                                                                                            str12 = str4;
                                                                                            hashMap3 = hashMap;
                                                                                            i12 = i17;
                                                                                            it5 = it8;
                                                                                            arrayList2 = arrayList6;
                                                                                            f2 = set;
                                                                                            f3 = set2;
                                                                                            str16 = str6;
                                                                                            z11 = z7;
                                                                                            f4 = set3;
                                                                                            obj4 = str5;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            str4 = str;
                                                            z7 = z11;
                                                            hashMap = hashMap2;
                                                            c1929So = c1929So2;
                                                            i3 = 1;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                c5396kj12 = c5396kj1;
                                c1929So3 = c1929So;
                                i7 = i3;
                                z15 = z15;
                                str12 = str4;
                                hashMap3 = hashMap;
                                i12 = i17;
                                it5 = it8;
                                arrayList2 = arrayList6;
                                f2 = set;
                                f3 = set2;
                                str16 = str6;
                                z11 = z7;
                                f4 = set3;
                                obj4 = str5;
                            }
                        }
                        set = f2;
                        k2 = TK.k(arrayList7);
                        if ((k2 instanceof Collection) || !((Collection) k2).isEmpty()) {
                            it3 = k2.iterator();
                            while (it3.P) {
                                int a4 = it3.a();
                                C8954yy0 c8954yy05 = it3;
                                set2 = f3;
                                if (TX2.b(arrayList7.get(a4), "taraf") && TX2.b(SK.N(a4 + 1, arrayList7), "se")) {
                                    z6 = true;
                                    if (z5) {
                                    }
                                    str4 = str12;
                                    str5 = obj4;
                                    str6 = str16;
                                    set3 = f4;
                                    hashMap = hashMap3;
                                    c1929So = c1929So3;
                                    z7 = z11;
                                    i3 = 1;
                                    if (z5) {
                                    }
                                    c5396kj12 = c5396kj1;
                                    c1929So3 = c1929So;
                                    i7 = i3;
                                    z15 = z15;
                                    str12 = str4;
                                    hashMap3 = hashMap;
                                    i12 = i17;
                                    it5 = it8;
                                    arrayList2 = arrayList6;
                                    f2 = set;
                                    f3 = set2;
                                    str16 = str6;
                                    z11 = z7;
                                    f4 = set3;
                                    obj4 = str5;
                                } else {
                                    it3 = c8954yy05;
                                    f3 = set2;
                                }
                            }
                        }
                        set2 = f3;
                        z6 = false;
                        if (z5) {
                        }
                        str4 = str12;
                        str5 = obj4;
                        str6 = str16;
                        set3 = f4;
                        hashMap = hashMap3;
                        c1929So = c1929So3;
                        z7 = z11;
                        i3 = 1;
                        if (z5) {
                        }
                        c5396kj12 = c5396kj1;
                        c1929So3 = c1929So;
                        i7 = i3;
                        z15 = z15;
                        str12 = str4;
                        hashMap3 = hashMap;
                        i12 = i17;
                        it5 = it8;
                        arrayList2 = arrayList6;
                        f2 = set;
                        f3 = set2;
                        str16 = str6;
                        z11 = z7;
                        f4 = set3;
                        obj4 = str5;
                    }
                }
            }
            z5 = false;
            if (!arrayList7.isEmpty()) {
            }
            set = f2;
            k2 = TK.k(arrayList7);
            if (k2 instanceof Collection) {
            }
            it3 = k2.iterator();
            while (it3.P) {
            }
            set2 = f3;
            z6 = false;
            if (z5) {
            }
            str4 = str12;
            str5 = obj4;
            str6 = str16;
            set3 = f4;
            hashMap = hashMap3;
            c1929So = c1929So3;
            z7 = z11;
            i3 = 1;
            if (z5) {
            }
            c5396kj12 = c5396kj1;
            c1929So3 = c1929So;
            i7 = i3;
            z15 = z15;
            str12 = str4;
            hashMap3 = hashMap;
            i12 = i17;
            it5 = it8;
            arrayList2 = arrayList6;
            f2 = set;
            f3 = set2;
            str16 = str6;
            z11 = z7;
            f4 = set3;
            obj4 = str5;
        }
    }
}
