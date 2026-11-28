package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* renamed from: gl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4403gl2 {
    public static final Map a = CP0.f(new C1727Qp1((char) 2325, "k"), new C1727Qp1((char) 2326, "kh"), new C1727Qp1((char) 2327, "g"), new C1727Qp1((char) 2328, "gh"), new C1727Qp1((char) 2329, "n"), new C1727Qp1((char) 2330, "ch"), new C1727Qp1((char) 2331, "chh"), new C1727Qp1((char) 2332, "j"), new C1727Qp1((char) 2333, "jh"), new C1727Qp1((char) 2334, "n"), new C1727Qp1((char) 2335, "t"), new C1727Qp1((char) 2336, "th"), new C1727Qp1((char) 2337, "d"), new C1727Qp1((char) 2338, "dh"), new C1727Qp1((char) 2339, "n"), new C1727Qp1((char) 2340, "t"), new C1727Qp1((char) 2341, "th"), new C1727Qp1((char) 2342, "d"), new C1727Qp1((char) 2343, "dh"), new C1727Qp1((char) 2344, "n"), new C1727Qp1((char) 2346, "p"), new C1727Qp1((char) 2347, "ph"), new C1727Qp1((char) 2348, "b"), new C1727Qp1((char) 2349, "bh"), new C1727Qp1((char) 2350, "m"), new C1727Qp1((char) 2351, "y"), new C1727Qp1((char) 2352, "r"), new C1727Qp1((char) 2354, "l"), new C1727Qp1((char) 2355, "l"), new C1727Qp1((char) 2357, "v"), new C1727Qp1((char) 2358, "sh"), new C1727Qp1((char) 2359, "sh"), new C1727Qp1((char) 2360, "s"), new C1727Qp1((char) 2361, "h"), new C1727Qp1((char) 2353, "r"), new C1727Qp1((char) 2345, "n"));
    public static final Map b = CP0.f(new C1727Qp1((char) 2325, "k"), new C1727Qp1((char) 2326, "kh"), new C1727Qp1((char) 2327, "g"), new C1727Qp1((char) 2332, "z"), new C1727Qp1((char) 2337, "d"), new C1727Qp1((char) 2338, "dh"), new C1727Qp1((char) 2347, "f"), new C1727Qp1((char) 2351, "y"));
    public static final Map c = CP0.f(new C1727Qp1((char) 2309, "a"), new C1727Qp1((char) 2310, "aa"), new C1727Qp1((char) 2311, "i"), new C1727Qp1((char) 2312, "ee"), new C1727Qp1((char) 2313, "u"), new C1727Qp1((char) 2314, "oo"), new C1727Qp1((char) 2315, "ri"), new C1727Qp1((char) 2319, "e"), new C1727Qp1((char) 2320, "ai"), new C1727Qp1((char) 2323, "o"), new C1727Qp1((char) 2324, "au"), new C1727Qp1((char) 2321, "o"), new C1727Qp1((char) 2317, "e"), new C1727Qp1((char) 2318, "e"), new C1727Qp1((char) 2322, "o"));
    public static final Map d = CP0.f(new C1727Qp1((char) 2366, "aa"), new C1727Qp1((char) 2367, "i"), new C1727Qp1((char) 2368, "ee"), new C1727Qp1((char) 2369, "u"), new C1727Qp1((char) 2370, "oo"), new C1727Qp1((char) 2371, "ri"), new C1727Qp1((char) 2375, "e"), new C1727Qp1((char) 2376, "ai"), new C1727Qp1((char) 2379, "o"), new C1727Qp1((char) 2380, "au"), new C1727Qp1((char) 2377, "o"), new C1727Qp1((char) 2373, "e"), new C1727Qp1((char) 2374, "e"), new C1727Qp1((char) 2378, "o"));
    public static final Map e = CP0.f(new C1727Qp1("bday", "birthday"), new C1727Qp1("bdy", "birthday"), new C1727Qp1("hbd", "birthday"), new C1727Qp1("brthday", "birthday"), new C1727Qp1("bithday", "birthday"), new C1727Qp1("nmbr", "number"), new C1727Qp1("numbr", "number"), new C1727Qp1("nbr", "number"), new C1727Qp1("num", "number"), new C1727Qp1("no.", "number"), new C1727Qp1("pls", "please"), new C1727Qp1("plz", "please"), new C1727Qp1("msg", "message"), new C1727Qp1("addr", "address"), new C1727Qp1("tym", "time"), new C1727Qp1("kl", "kal"), new C1727Qp1("kb", "kab"), new C1727Qp1("nhi", "nahi"), new C1727Qp1("nahin", "nahi"), new C1727Qp1("nai", "nahi"), new C1727Qp1("h", "hai"), new C1727Qp1("he", "hai"), new C1727Qp1("hain", "hai"), new C1727Qp1("hy", "hai"), new C1727Qp1("kya", "kya"), new C1727Qp1("kia", "kya"), new C1727Qp1("ky", "kya"), new C1727Qp1("frnd", "friend"), new C1727Qp1("dost", "dost"), new C1727Qp1("bro", "bro"), new C1727Qp1("sis", "sister"), new C1727Qp1("bhaiya", "bhai"), new C1727Qp1("bhaiyya", "bhai"), new C1727Qp1("bhayia", "bhai"), new C1727Qp1("mein", "me"), new C1727Qp1("main", "mai"), new C1727Qp1("mujhe", "mujhe"), new C1727Qp1("muje", "mujhe"), new C1727Qp1("mko", "mujhe"), new C1727Qp1("tmhe", "tumhe"), new C1727Qp1("abi", "abhi"), new C1727Qp1("bht", "bahut"), new C1727Qp1("bohot", "bahut"), new C1727Qp1("bhot", "bahut"), new C1727Qp1("bahot", "bahut"), new C1727Qp1("kese", "kaise"), new C1727Qp1("kaise", "kaise"), new C1727Qp1("kitna", "kitna"), new C1727Qp1("ktna", "kitna"), new C1727Qp1("kidhar", "kahan"), new C1727Qp1("kaha", "kahan"), new C1727Qp1("thik", "theek"), new C1727Qp1("thk", "theek"), new C1727Qp1("tik", "theek"), new C1727Qp1("ok", "ok"), new C1727Qp1("okk", "ok"));
    public static final HashSet f;

    static {
        ArrayList d0 = SK.d0(AbstractC1564Pa2.d0("आप इस उनका उस उसका उसकी एक और कब कर करना करो कहाँ कहां का कि की कुछ के कैसे को कोई कौन क्या गई गए गया जो तुम तो था थी थे नहीं ने पर बता बताओ भी मुझे मे में मेरा मेरी मेरे मैं यह याद ये रहा रही रहे लिए वह वाला वाली वाले वो सब से हम हाँ हां ही है हैं", new char[]{' '}, 0, 6), AbstractC1564Pa2.d0("aap about all and any are aur baare baat bata batao been being bhi bhool bhoolo bhula bhulo but can could delete did does for forget from gaya gayi haan had hai hain has hata hatao have her here hi his ho hoon how hu hum hun into its ka kab kaha kahan kaise kar karna karo kaun ke ki ko koi kuch kya kyu kyun main me mein mera mere meri na nahi ne nikalo not our over par pe raha rahe rahi remove sab se should tera tere teri tha than that the their then there thi this to toh tum unka uska uski wala wale wali walo was what when where who why will with wo woh would yaad ye yeh you your", new char[]{' '}, 0, 6));
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(b(e((String) it.next())));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        f = SK.o0(arrayList2);
    }

    public static String a(String str) {
        if (str.length() < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        int i;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String str2 = (String) e.get(lowerCase);
        if (str2 != null) {
            lowerCase = str2;
        }
        StringBuilder sb = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() == 0) {
            return "";
        }
        if (c(sb2)) {
            return sb2;
        }
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb2, "cch", "ch", false), "iye", "ie", false), "ph", "f", false), "w", "v", false), "z", "j", false), "q", "k", false), "ck", "k", false), "x", "ks", false), "chh", "C", false), "ch", "C", false);
        StringBuilder sb3 = new StringBuilder(s.length());
        int length2 = s.length();
        for (int i3 = 0; i3 < length2; i3++) {
            char charAt2 = s.charAt(i3);
            if (charAt2 == 'c' && (i = i3 + 1) < s.length() && (s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'y')) {
                sb3.append('s');
            } else {
                sb3.append(charAt2);
            }
        }
        String s2 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb3.toString(), "c", "k", false), "sh", "s", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false), "aa", "a", false);
        if (s2.length() >= 2 && s2.charAt(s2.length() - 1) == 'y') {
            char charAt3 = s2.charAt(s2.length() - 2);
            if (!d(charAt3) && charAt3 != 'C') {
                s2 = s2.substring(0, s2.length() - 1).concat("i");
            }
        }
        return AbstractC2396Xa2.s(a(s2), "C", "ch", false);
    }

    public static boolean c(String str) {
        if (str.length() <= 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if ('0' > charAt || charAt >= ':') {
                return false;
            }
        }
        return true;
    }

    public static boolean d(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x004b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0129 -> B:29:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0130 -> B:29:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0132 -> B:29:0x0094). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x011b -> B:29:0x0094). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String e(String str) {
        String str2;
        char charAt;
        String replace = str.replace((char) 2404, ' ').replace((char) 2405, ' ');
        StringBuilder sb = new StringBuilder(replace.length());
        int i = 0;
        while (i < replace.length()) {
            char charAt2 = replace.charAt(i);
            if (2304 > charAt2 || charAt2 >= 2432) {
                i = AbstractC5894mj.c(replace, i, sb, i, 1);
            } else {
                int i2 = i;
                while (i2 < replace.length() && 2304 <= (charAt = replace.charAt(i2)) && charAt < 2432) {
                    i2++;
                }
                String substring = replace.substring(i, i2);
                ArrayList arrayList = new ArrayList();
                int length = substring.length();
                int i3 = 0;
                while (true) {
                    str2 = "";
                    if (i3 >= length) {
                        break;
                    }
                    char charAt3 = substring.charAt(i3);
                    String valueOf = (2406 > charAt3 || charAt3 >= 2416) ? null : String.valueOf(charAt3 - 2406);
                    if (valueOf != null) {
                        arrayList.add(new C4152fl2(null, valueOf));
                    } else {
                        String str3 = (String) c.get(Character.valueOf(charAt3));
                        String str4 = (String) a.get(Character.valueOf(charAt3));
                        if (str3 != null) {
                            arrayList.add(new C4152fl2(null, str3));
                            i3++;
                            if (i3 < length) {
                                char charAt4 = substring.charAt(i3);
                                if ((charAt4 == 2306 || charAt4 == 2305) || substring.charAt(i3) == 2307) {
                                    char charAt5 = substring.charAt(i3);
                                    if ((charAt5 == 2306 || charAt5 == 2305) && (!arrayList.isEmpty())) {
                                        ((C4152fl2) AbstractC6454oy.d(arrayList, 1)).d = true;
                                    } else if (substring.charAt(i3) == 2307 && (!arrayList.isEmpty())) {
                                        ((C4152fl2) AbstractC6454oy.d(arrayList, 1)).a = "h";
                                    }
                                    i3++;
                                    if (i3 < length) {
                                    }
                                }
                            }
                        } else if (str4 != null) {
                            int i4 = i3 + 1;
                            if (i4 < length && substring.charAt(i4) == 2364) {
                                String str5 = (String) b.get(Character.valueOf(charAt3));
                                if (str5 != null) {
                                    str4 = str5;
                                }
                                i4 = i3 + 2;
                            }
                            if (i4 < length) {
                                Character valueOf2 = Character.valueOf(substring.charAt(i4));
                                Map map = d;
                                if (map.containsKey(valueOf2)) {
                                    str2 = (String) map.get(Character.valueOf(substring.charAt(i4)));
                                    i4++;
                                    arrayList.add(new C4152fl2(str4, str2));
                                    i3 = i4;
                                    if (i3 < length) {
                                    }
                                }
                            }
                            if (i4 >= length || substring.charAt(i4) != 2381) {
                                str2 = null;
                                arrayList.add(new C4152fl2(str4, str2));
                                i3 = i4;
                                if (i3 < length) {
                                }
                            }
                            i4++;
                            arrayList.add(new C4152fl2(str4, str2));
                            i3 = i4;
                            if (i3 < length) {
                            }
                        }
                    }
                    i3++;
                }
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    boolean[] zArr = new boolean[size];
                    for (int i5 = 0; i5 < size; i5++) {
                        zArr[i5] = true;
                    }
                    int i6 = size - 1;
                    for (int i7 = i6; -1 < i7; i7--) {
                        C4152fl2 c4152fl2 = (C4152fl2) arrayList.get(i7);
                        if (c4152fl2.b != null && c4152fl2.c == null && !c4152fl2.d) {
                            if (i7 == i6) {
                                if (size > 1) {
                                    zArr[i7] = false;
                                }
                            } else if (i7 != 0) {
                                int i8 = i7 - 1;
                                boolean z = !TX2.b(((C4152fl2) arrayList.get(i8)).c, "") && zArr[i8];
                                if (TX2.b(((C4152fl2) arrayList.get(i8)).c, "") && i8 >= 1) {
                                    z = true;
                                }
                                int i9 = i7 + 1;
                                boolean z2 = !TX2.b(((C4152fl2) arrayList.get(i9)).c, "") && zArr[i9];
                                if (z && z2) {
                                    zArr[i7] = false;
                                }
                            }
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (int i10 = 0; i10 < size; i10++) {
                        C4152fl2 c4152fl22 = (C4152fl2) arrayList.get(i10);
                        String str6 = c4152fl22.c;
                        String str7 = c4152fl22.b;
                        if (str7 == null) {
                            sb2.append(str6);
                        } else {
                            sb2.append(str7);
                            if (str6 != null) {
                                sb2.append(str6);
                            } else if (zArr[i10]) {
                                sb2.append('a');
                            }
                        }
                        if (c4152fl22.d && i10 != i6) {
                            sb2.append('n');
                        }
                        if (c4152fl22.a.length() > 0) {
                            sb2.append(c4152fl22.a);
                        }
                    }
                    str2 = sb2.toString();
                }
                sb.append(str2);
                i = i2;
            }
        }
        return sb.toString();
    }

    public static String f(String str) {
        if (str.length() == 0 || c(str)) {
            return "";
        }
        String substring = str.substring(1);
        if (AbstractC1564Pa2.C(substring, 'y')) {
            substring = substring.substring(0, substring.length() - 1);
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(str.charAt(0));
        int length = substring.length();
        for (int i = 0; i < length; i++) {
            char charAt = substring.charAt(i);
            if (!d(charAt)) {
                sb.append(charAt);
            }
        }
        return a(sb.toString());
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            switch (Character.getType(codePointAt)) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    sb.appendCodePoint(codePointAt);
                    break;
                default:
                    if (sb.length() <= 0) {
                        break;
                    } else {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                        break;
                    }
            }
            i += Character.charCount(codePointAt);
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static ArrayList h(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it = g(e(str).toLowerCase(Locale.ROOT)).iterator();
        while (it.hasNext()) {
            String b2 = b((String) it.next());
            if (b2.length() != 0 && !f.contains(b2)) {
                if (b2.length() >= 2 || c(b2)) {
                    arrayList.add(b2);
                }
                String f2 = f(b2);
                if (f2.length() >= 2) {
                    arrayList.add("#".concat(f2));
                }
            }
        }
        return arrayList;
    }
}
