package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: zm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9155zm {
    public static final ArrayList A;
    public static final ArrayList B;
    public static final ArrayList C;
    public static final ArrayList D;
    public static final ArrayList E;
    public static final Set F;
    public static final ArrayList G;
    public static final ArrayList H;
    public static final ArrayList I;
    public static final ArrayList J;
    public static final Set K;
    public static final Map L;
    public static final ArrayList M;
    public static final ArrayList N;
    public static final Set O;
    public static final Map P;
    public static final Set Q;
    public static final Set R;
    public static final Set S;
    public static final Set T;
    public static final Set U;
    public static final Set V;
    public static final Set W;
    public static final Set X;
    public static final Set Y;
    public static final Set Z;
    public static final Set a0;
    public static final Set b0;
    public static final Set c0;
    public static final Set d0;
    public static final Set e0;
    public static final Set f0;
    public static final Set g0;
    public static final Set h0;
    public static final Set i0;
    public static final Set j0;
    public static final Set k0;
    public static final LinkedHashSet l0;
    public static final Set p;
    public static final Map q;
    public static final ArrayList r;
    public static final ArrayList s;
    public static final String t;
    public static final String u;
    public static final ArrayList v;
    public static final ArrayList w;
    public static final ArrayList x;
    public static final ArrayList y;
    public static final ArrayList z;
    public static final Set a = AbstractC7835uU1.h(2366, 2375, 2368, 2367);
    public static final Set b = AbstractC7835uU1.h('.', ',', '!', '?', ';', ':', 2404, 2405, 8230, '\n', 1567);
    public static final Set c = AbstractC7835uU1.h("lol", "lmao", "lmfao", "rofl");
    public static final Set d = AbstractC7835uU1.h("wink", "winks");
    public static final Set e = AbstractC7835uU1.h("problem", "problems", "tension", "worries", "worry", "doubt", "issue", "chinta");
    public static final Set f = AbstractC7835uU1.h("ha", "haa", "he", "hi", new String(new int[]{2361, 2366}, 0, 2), new String(new int[]{2361, 2375}, 0, 2));
    public static final Set g = AbstractC7835uU1.h("pata", "pta", new String(new int[]{2346, 2340, 2366}, 0, 3));
    public static final Set h = AbstractC7835uU1.h("kya", "kyaa", "kyaaa", "what", "whaat", new String(new int[]{2325, 2381, 2351, 2366}, 0, 4));
    public static final ArrayList i = SK.d0(TK.m(c("flying kiss", new int[]{2347, 2381, 2354, 2366, 2311, 2306, 2327}, new int[]{2325, 2367, 2360}), c("chumma", new int[]{2330, 2369, 2350, 2381, 2350, 2366}), c("umma", new int[]{2313, 2350, 2381, 2350, 2366})), k("flying kiss", "flyingkiss", "kiss", "kisses", "kissi", "umma", "ummah", "ummmah", "chumma", "chummi", "pucchi", "puchhi"));
    public static final ArrayList j = SK.d0(TK.m(c("jhappi", new int[]{2333, 2346, 2381, 2346, 2368}), c("gale lagao", new int[]{2327, 2354, 2375}, new int[]{2354, 2327, 2366, 2323})), k("hug", "hugs", "jhappi", "jhappiyan", "gale lagao", "gale laga lo", "gale lag jao", "gale lagaa lo", "gale lagalo"));
    public static final ArrayList k = SK.d0(TK.m(c("high five", new int[]{2361, 2366, 2312}, new int[]{2347, 2366, 2311, 2357}), c("taali de", new int[]{2340, 2366, 2354, 2368}, new int[]{2342, 2375}), c("taali do", new int[]{2340, 2366, 2354, 2368}, new int[]{2342, 2379})), k("high five", "high fives", "highfive", "high 5", "hi five", "hi 5", "hi fi", "hifi", "high fi", "taali de", "taali do", "de taali", "taali maar", "taali maaro", "tali de", "tali do", "taali dena"));
    public static final ArrayList l = SK.d0(TK.m(c("maaf", new int[]{2350, 2366, 2347}), c("maafi", new int[]{2350, 2366, 2347, 2368}), c("kaan pakad", new int[]{2325, 2366, 2344}, new int[]{2346, 2325, 2337})), k("maaf", "maafi", "maf karna", "maaf karna", "kaan pakad", "kaan pakadti", "kaan pakadta", "kaan pakadke", "kaan pakde", "my bad"));
    public static final Set m = AbstractC7835uU1.h("hear", "sunke", "sunkar", new String(new int[]{2360, 2369, 2344, 2325, 2375}, 0, 5));
    public static final String n = new String(new int[]{2360, 2377, 2352, 2368}, 0, 4);
    public static final String o = new String(new int[]{2360, 2379, 2352, 2368}, 0, 4);

    static {
        String str = new String(new int[]{2344, 2366, 2330}, 0, 3);
        String str2 = new String(new int[]{2344, 2366, 2330, 2370, 2306, 2327, 2368}, 0, 7);
        String str3 = new String(new int[]{2337, 2366, 2306, 2360}, 0, 4);
        p = AbstractC7835uU1.h("dance", "dancing", "naach", "naacho", "naachu", "naachungi", "naachenge", "naachna", "naachne", "nachu", "nachungi", "nachenge", "nachna", "nachne", "thumka", "thumke", str, str2, str3);
        q = CP0.f(new C1727Qp1(str, "naach~"), new C1727Qp1(str2, "naachungi~"), new C1727Qp1(str3, "dance~"));
        r = k("party time", "party karte", "party karenge", "party karo", "party toh banti", "party to banti");
        s = SK.d0(TK.m(c("hey bhagwan", new int[]{2361, 2375}, new int[]{2349, 2327, 2357, 2366, 2344}), c("sir pakad", new int[]{2360, 2367, 2352}, new int[]{2346, 2325, 2337})), k("hey bhagwan", "he bhagwan", "hai bhagwan", "hay bhagwan", "oh god", "sir pakad", "sar pakad", "facepalm"));
        t = new String(new int[]{2313, 2347}, 0, 2);
        u = new String(new int[]{2313, 2347, 2381, 2347}, 0, 4);
        v = k("no idea", "who knows", "god knows", "kaun jaane", "kon jaane", "kaun jane", "bhagwan jaane");
        w = SK.d0(TK.m(c("pata nahi", new int[]{2346, 2340, 2366}, new int[]{2344, 2361, 2368, 2306}), c("nahi pata", new int[]{2344, 2361, 2368, 2306}, new int[]{2346, 2340, 2366}), c("kya pata", new int[]{2325, 2381, 2351, 2366}, new int[]{2346, 2340, 2366})), k("pata nahi", "pata nahin", "pta nahi", "pata nai", "nahi pata", "nahin pata", "kya pata", "kya pta", "idk", "dunno"));
        x = SK.d0(Collections.singletonList(c("dil", new int[]{2342, 2367, 2354})), k("dil", "heart"));
        y = SK.d0(TK.m(c("love you", new int[]{2354, 2357}, new int[]{2351, 2370}), c("miss you", new int[]{2350, 2367, 2360}, new int[]{2351, 2370}), c("jaanu", new int[]{2332, 2366, 2344, 2370}), c("jaanu", new int[]{2332, 2366, 2344, 2369}), c("pyaar karti", new int[]{2346, 2381, 2351, 2366, 2352}, new int[]{2325, 2352, 2340, 2368})), k("love you", "love u", "luv you", "luv u", "lub you", "miss you", "miss u", "jaanu", "jaanuu", "janu", "pyaar karti", "pyar karti", "pyaar karta", "pyar karta"));
        z = SK.d0(Collections.singletonList(c("baap re", new int[]{2348, 2366, 2346}, new int[]{2352, 2375})), k("omg", "omgg", "oh my god", "oh my gosh", "whoa", "woah", "baap re", "oh teri", "hai ram"));
        A = SK.d0(TK.m(c("sach mein", new int[]{2360, 2330}, new int[]{2350, 2375, 2306}), c("sach me", new int[]{2360, 2330}, new int[]{2350, 2375}), c("sachchi", new int[]{2360, 2330, 2381, 2330, 2368}), c("sachi", new int[]{2360, 2330, 2368})), k("sach me", "sach mein", "sach mai", "sach main", "sachi", "sachchi", "sacchi", "sachii", "really", "seriously"));
        B = SK.d0(TK.m(c("sharma gayi", new int[]{2358, 2352, 2381, 2350, 2366}, new int[]{2327, 2312}), c("sharma gayi", new int[]{2358, 2352, 2381, 2350, 2366}, new int[]{2327, 2351, 2368}), c("sharma gayi", new int[]{2358, 2352, 2350, 2366}, new int[]{2327, 2312}), c("sharam aa", new int[]{2358, 2352, 2381, 2350}, new int[]{2310})), k("sharma gayi", "sharma gai", "sharma gyi", "sharma rahi", "sharmaa gayi", "sharmaa rahi", "sharmati", "sharmaati", "sharmao", "sharmaao", "sharam aa", "sharam aati", "blush", "blushing", "blushes"));
        C = SK.d0(TK.m(c("please", new int[]{2346, 2381, 2354, 2368, 2332}), c("maan jao", new int[]{2350, 2366, 2344}, new int[]{2332, 2366, 2323})), k("maan jao", "maan jaao", "maan jaiye", "maan bhi jao", "man jao"));
        D = SK.d0(TK.m(c("wah", new int[]{2357, 2366, 2361}), c("mast", new int[]{2350, 2360, 2381, 2340}), c("zabardast", new int[]{2332, 2348, 2352, 2342, 2360, 2381, 2340}), c("shabaash", new int[]{2358, 2366, 2348, 2366, 2358}), c("kamaal", new int[]{2325, 2350, 2366, 2354})), k("wohoo", "woohoo", "wooho", "woo hoo", "hurray", "hooray", "hurrah", "mast", "zabardast", "jabardast", "zabardust", "shabaash", "shabash", "kamaal", "kya baat hai"));
        E = SK.d0(Collections.singletonList(c("ho gaya", new int[]{2361, 2379}, new int[]{2327, 2351, 2366})), k("ho gaya", "ho gya", "hogaya", "hogya"));
        F = AbstractC7835uU1.h("kaam", "set", "done", "bas", "lo", "le", "sab", "ready", "save", "saved", "chalo", new String(new int[]{2325, 2366, 2350}, 0, 3), new String(new int[]{2360, 2375, 2335}, 0, 3), new String(new int[]{2354, 2379}, 0, 2), new String(new int[]{2348, 2360}, 0, 2));
        G = SK.d0(TK.m(c("namaste", new int[]{2344, 2350, 2360, 2381, 2340, 2375}), c("namaskar", new int[]{2344, 2350, 2360, 2381, 2325, 2366, 2352}), c("pranam", new int[]{2346, 2381, 2352, 2339, 2366, 2350})), k("namaste", "namastey", "namaskar", "namaskaar", "pranam", "pranaam"));
        H = SK.d0(TK.m(c("bye", new int[]{2348, 2366, 2351}), c("tata", new int[]{2335, 2366, 2335, 2366}), c("alvida", new int[]{2309, 2354, 2357, 2367, 2342, 2366})), k("tata", "ta ta", "alvida", "see you", "see ya"));
        I = SK.d0(TK.m(c("good night", new int[]{2327, 2369, 2337}, new int[]{2344, 2366, 2311, 2335}), c("so jao", new int[]{2360, 2379}, new int[]{2332, 2366, 2323}), c("shubh ratri", new int[]{2358, 2369, 2349}, new int[]{2352, 2366, 2340, 2381, 2352, 2367})), k("good night", "goodnight", "gud night", "gn", "shubh ratri", "so jao", "so jaao", "sojao", "so jaiye", "neend aa"));
        String str4 = new String(new int[]{2344, 2361, 2368, 2306}, 0, 4);
        String str5 = new String(new int[]{2344, 2361, 2368}, 0, 3);
        String str6 = new String(new int[]{2344, 2366}, 0, 2);
        J = SK.d0(TK.m(new C8905ym("na baba~", TK.m(str6, new String(new int[]{2348, 2366, 2348, 2366}, 0, 4))), new C8905ym("nahi nahi~", TK.m(str4, str4)), new C8905ym("bilkul nahi~", TK.m(new String(new int[]{2348, 2367, 2354, 2381, 2325, 2369, 2354}, 0, 7), str4)), new C8905ym("bilkul nahi~", TK.m(new String(new int[]{2348, 2367, 2354, 2325, 2369, 2354}, 0, 6), str4))), k("na baba", "naa baba", "no no", "na na", "naa naa", "nahi nahi", "nahin nahin", "bilkul nahi", "bilkul nahin", "bilkul bhi nahi", "no way", "kabhi nahi"));
        K = AbstractC7835uU1.h("nahi", "nahin", "nai", "nope", "no", "na", "naa", str4, str5, str6);
        L = CP0.f(new C1727Qp1(str4, "nahi~"), new C1727Qp1(str5, "nahi~"), new C1727Qp1(str6, "na~"));
        M = SK.d0(TK.m(c("haan ji", new int[]{2361, 2366, 2306}, new int[]{2332, 2368}), c("haan", new int[]{2361, 2366, 2306}), c("haanji", new int[]{2361, 2366, 2306, 2332, 2368}), c("bilkul", new int[]{2348, 2367, 2354, 2381, 2325, 2369, 2354}), c("bilkul", new int[]{2348, 2367, 2354, 2325, 2369, 2354}), c("zaroor", new int[]{2332, 2352, 2370, 2352})), k("haan ji", "ji haan", "of course", "haan", "haa", "haanji", "hanji", "haanjii", "bilkul", "zaroor", "zarur", "jaroor", "jarur", "yes", "yeah", "yep", "yup", "sure", "ofcourse"));
        N = SK.d0(TK.m(c("love you", new int[]{2354, 2357}, new int[]{2351, 2370}), c("miss you", new int[]{2350, 2367, 2360}, new int[]{2351, 2370})), k("love you", "love u", "luv you", "luv u", "miss you", "miss u", "you are the best", "tum best ho", "aap best ho", "tu best hai", "jaanu"));
        String str7 = new String(new int[]{2325, 2381, 2351, 2370, 2335}, 0, 5);
        String str8 = new String(new int[]{2346, 2381, 2351, 2366, 2352, 2368}, 0, 6);
        String str9 = new String(new int[]{2360, 2369, 2306, 2342, 2352}, 0, 5);
        String str10 = new String(new int[]{2360, 2369, 2344, 2381, 2342, 2352}, 0, 6);
        String str11 = new String(new int[]{2326, 2370, 2348, 2360, 2370, 2352, 2340}, 0, 7);
        O = AbstractC7835uU1.h("cute", "cutie", "pyari", "pyaari", "piyari", "sundar", "khoobsurat", "khubsurat", "khubsoorat", "khoobsoorat", "beautiful", "pretty", "hot", "gorgeous", "lovely", "adorable", "sweet", "smart", str7, str8, str9, str10, str11);
        P = CP0.f(new C1727Qp1(str7, "cute~"), new C1727Qp1(str8, "pyari~"), new C1727Qp1(str9, "sundar~"), new C1727Qp1(str10, "sundar~"), new C1727Qp1(str11, "khoobsurat~"));
        Q = AbstractC7835uU1.h("tum", "tu", "tumhari", "tumhara", "tumhe", "tumko", "aap", "aapki", "aapka", "you", "your", "youre", "ur", "u", "ho", "lagti", "maya", new String(new int[]{2340, 2369, 2350}, 0, 3), new String(new int[]{2340, 2370}, 0, 2), new String(new int[]{2310, 2346}, 0, 2), new String(new int[]{2361, 2379}, 0, 2));
        R = AbstractC7835uU1.h("nahi", "nahin", "nai", "not", "never", "dont", "don", "isnt", "isn", "aren", str4, str5);
        Set h2 = AbstractC7835uU1.h(128514, 129315);
        S = h2;
        Set h3 = AbstractC7835uU1.h(128516, 128513, 128518, 128517, 129325);
        T = h3;
        Set h4 = AbstractC7835uU1.h(128536, 128139, 128538, 128535, 128537);
        U = h4;
        Set h5 = AbstractC7835uU1.h(129303, 129730);
        V = h5;
        Set h6 = AbstractC7835uU1.h(10084, 128149, 128150, 128151, 128147, 128158, 128152, 129782);
        W = h6;
        Set singleton = Collections.singleton(128525);
        X = singleton;
        Set h7 = AbstractC7835uU1.h(129392, 9786, 128584, 128522, 128563);
        Y = h7;
        Set h8 = AbstractC7835uU1.h(128558, 128562, 128561, 128559, 129327);
        Z = h8;
        Set singleton2 = Collections.singleton(129402);
        a0 = singleton2;
        Set h9 = AbstractC7835uU1.h(127881, 129395, 128079);
        b0 = h9;
        Set h10 = AbstractC7835uU1.h(128077, 128076);
        c0 = h10;
        Set singleton3 = Collections.singleton(9996);
        d0 = singleton3;
        Set h11 = AbstractC7835uU1.h(128521, 128540);
        e0 = h11;
        Set h12 = AbstractC7835uU1.h(128564, 129393);
        f0 = h12;
        Set singleton4 = Collections.singleton(128075);
        g0 = singleton4;
        Set singleton5 = Collections.singleton(128591);
        h0 = singleton5;
        Set h13 = AbstractC7835uU1.h(128131, 128378);
        i0 = h13;
        Set singleton6 = Collections.singleton(129318);
        j0 = singleton6;
        Set singleton7 = Collections.singleton(129335);
        k0 = singleton7;
        l0 = AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(AbstractC7835uU1.f(h2, h3), h4), h5), h6), singleton), h7), h8), singleton2), h9), h10), singleton3), h11), h12), singleton4), singleton5), h13), singleton6), singleton7);
    }

    public static ArrayList a(String str) {
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        loop0: while (true) {
            i2 = i3;
            while (i3 < str.length()) {
                Character valueOf = Character.valueOf(str.charAt(i3));
                Set set = b;
                if (set.contains(valueOf)) {
                    while (i3 < str.length() && set.contains(Character.valueOf(str.charAt(i3)))) {
                        i3++;
                    }
                    if (!AbstractC2396Xa2.p(str.substring(i2, i3))) {
                        arrayList.add(BU2.v(i2, i3));
                    }
                } else {
                    i3++;
                }
            }
            break loop0;
        }
        if (i2 < str.length() && (!AbstractC2396Xa2.p(str.substring(i2)))) {
            arrayList.add(BU2.v(i2, str.length()));
        }
        return arrayList;
    }

    public static ArrayList b(String str) {
        ArrayList a2 = a(str);
        ArrayList arrayList = new ArrayList(UK.t(a2, 10));
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            C9204zy0 c9204zy0 = (C9204zy0) it.next();
            arrayList.add(str.substring(c9204zy0.N, c9204zy0.O + 1));
        }
        return arrayList;
    }

    public static C8905ym c(String str, int[]... iArr) {
        String concat = str.concat("~");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int[] iArr2 : iArr) {
            arrayList.add(new String(iArr2, 0, iArr2.length));
        }
        return new C8905ym(concat, arrayList);
    }

    public static C8405wm d(C2608Zb2 c2608Zb2, Set set, EnumC7405sm enumC7405sm, String str) {
        int i2 = -1;
        for (Map.Entry entry : ((Map) c2608Zb2.e).entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            int intValue2 = ((Number) entry.getValue()).intValue();
            if (set.contains(Integer.valueOf(intValue)) && (i2 < 0 || intValue2 < i2)) {
                i2 = intValue2;
            }
        }
        if (i2 < 0) {
            return null;
        }
        return new C8405wm(enumC7405sm, "emoji_".concat(str), i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:335:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8405wm e(String str) {
        C8405wm j2;
        int i2;
        int i3;
        C8405wm c2;
        C8405wm j3;
        int i4;
        C8405wm j4;
        int i5;
        String substring;
        int i6;
        int i7;
        String substring2;
        int i8;
        C2608Zb2 b2 = JU2.b(str);
        List<String> list = (List) b2.c;
        if (list.isEmpty() && ((Map) b2.e).keySet().isEmpty()) {
            return null;
        }
        C8405wm d2 = d(b2, U, EnumC7405sm.V, "kiss");
        if (d2 == null) {
            Iterator it = list.iterator();
            int i9 = 0;
            loop0: while (true) {
                if (!it.hasNext()) {
                    d2 = j(b2, i, EnumC7405sm.V);
                    break;
                }
                int i10 = i9 + 1;
                String str2 = (String) it.next();
                String v0 = AbstractC1564Pa2.v0(str2, 'h');
                if (v0.length() >= 3 && v0.length() != str2.length() && v0.charAt(0) == 'm') {
                    String substring3 = v0.substring(1);
                    if (AbstractC2396Xa2.u(substring3, "wa", false)) {
                        substring2 = substring3.substring(1);
                    } else if (AbstractC2396Xa2.u(substring3, "ua", false)) {
                        substring2 = substring3.substring(1);
                    } else {
                        continue;
                    }
                    if (substring2.length() > 0) {
                        for (0; i8 < substring2.length(); i8 + 1) {
                            i8 = substring2.charAt(i8) == 'a' ? i8 + 1 : 0;
                        }
                        d2 = b2.c(EnumC7405sm.V, "mwah", i9);
                        break loop0;
                    }
                    continue;
                }
                i9 = i10;
            }
        }
        if (d2 != null) {
            return d2;
        }
        C8405wm h2 = h(b2);
        if (h2 != null) {
            return h2;
        }
        EnumC7405sm enumC7405sm = EnumC7405sm.W;
        C8405wm d3 = d(b2, V, enumC7405sm, "hug");
        C8405wm j5 = d3 != null ? d3 : j(b2, j, enumC7405sm);
        if (j5 != null) {
            return j5;
        }
        C8405wm j6 = j(b2, k, EnumC7405sm.i0);
        if (j6 != null) {
            return j6;
        }
        EnumC7405sm enumC7405sm2 = EnumC7405sm.U;
        C8405wm d4 = d(b2, X, enumC7405sm2, "love");
        C8405wm j7 = d4 != null ? d4 : j(b2, y, enumC7405sm2);
        if (j7 != null) {
            return j7;
        }
        EnumC7405sm enumC7405sm3 = EnumC7405sm.X;
        C8405wm d5 = d(b2, W, enumC7405sm3, "heart");
        C8405wm j8 = d5 != null ? d5 : j(b2, x, enumC7405sm3);
        if (j8 != null) {
            return j8;
        }
        EnumC7405sm enumC7405sm4 = EnumC7405sm.T;
        C8405wm d6 = d(b2, Z, enumC7405sm4, "wow");
        boolean z2 = b2.a;
        boolean z3 = b2.b;
        if (d6 != null) {
            j2 = d6;
        } else {
            j2 = j(b2, z, enumC7405sm4);
            if (j2 == null) {
                Iterator it2 = list.iterator();
                int i11 = 0;
                loop26: while (true) {
                    if (it2.hasNext()) {
                        int i12 = i11 + 1;
                        String str3 = (String) it2.next();
                        if (str3.length() >= 3 && AbstractC2396Xa2.u(str3, "wo", false)) {
                            String A2 = AbstractC1564Pa2.A(2, str3);
                            for (0; i2 < A2.length(); i2 + 1) {
                                i2 = A2.charAt(i2) == 'w' ? i2 + 1 : 0;
                            }
                            j2 = b2.c(EnumC7405sm.T, "wow", i11);
                            break loop26;
                        }
                        i11 = i12;
                    } else if ((!list.isEmpty()) && list.size() <= 2 && h.contains(SK.K(list)) && !SK.D(g, SK.N(1, list)) && (z2 || (z3 && list.size() == 1))) {
                        j2 = b2.c(EnumC7405sm.T, "kya!", 0);
                    } else if ((!z3 && (!z2 || list.size() > 3)) || (j2 = j(b2, A, EnumC7405sm.T)) == null) {
                        j2 = null;
                    }
                }
            }
        }
        if (j2 != null) {
            return j2;
        }
        C8405wm d7 = d(b2, Y, EnumC7405sm.S, "blush");
        if (d7 == null) {
            Iterator it3 = list.iterator();
            int i13 = 0;
            loop2: while (true) {
                if (!it3.hasNext()) {
                    d7 = j(b2, B, EnumC7405sm.S);
                    break;
                }
                int i14 = i13 + 1;
                String str4 = (String) it3.next();
                if (str4.length() >= 2 && str4.charAt(0) == 'a') {
                    String A3 = AbstractC1564Pa2.A(1, str4);
                    for (0; i7 < A3.length(); i7 + 1) {
                        i7 = A3.charAt(i7) == 'w' ? i7 + 1 : 0;
                    }
                    d7 = b2.c(EnumC7405sm.S, "aww", i13);
                    break loop2;
                }
                i13 = i14;
            }
        }
        if (d7 != null) {
            return d7;
        }
        int i15 = 5;
        if (!list.isEmpty()) {
            Iterator it4 = list.iterator();
            while (it4.hasNext()) {
                if (m.contains((String) it4.next())) {
                    break;
                }
            }
        }
        C8405wm j9 = j(b2, l, EnumC7405sm.l0);
        if (j9 == null) {
            int i16 = 0;
            for (String str5 : list) {
                int i17 = i16 + 1;
                if (!TX2.b(str5, "sry") && !TX2.b(str5, "sowwy") && !TX2.b(str5, n) && !TX2.b(str5, o)) {
                    if (str5.length() >= i15 && AbstractC2396Xa2.u(str5, "sorr", false)) {
                        String A4 = AbstractC1564Pa2.A(4, str5);
                        while (true) {
                            if (i3 < A4.length()) {
                                i3 = A4.charAt(i3) == 'y' ? i3 + 1 : 0;
                            } else if (AbstractC2396Xa2.m(str5, "y", false)) {
                            }
                        }
                    }
                    i16 = i17;
                    i15 = 5;
                }
                if (!TX2.b(SK.N(i17, list), "to")) {
                    j9 = b2.c(EnumC7405sm.l0, "sorry", i16);
                }
                j9 = null;
            }
            j9 = null;
        }
        if (j9 != null) {
            return j9;
        }
        C8405wm d8 = d(b2, a0, EnumC7405sm.Y, "plead");
        if (d8 == null) {
            int i18 = 0;
            for (String str6 : list) {
                int i19 = i18 + 1;
                if (!i(str6, 'z') && !i(str6, 's')) {
                    if (AbstractC2396Xa2.u(str6, "ple", false)) {
                        int i20 = 3;
                        while (i20 < str6.length() && str6.charAt(i20) == 'e') {
                            i20++;
                        }
                        while (i20 < str6.length() && str6.charAt(i20) == 'a') {
                            i20++;
                        }
                        int i21 = i20;
                        while (i21 < str6.length() && str6.charAt(i21) == 's') {
                            i21++;
                        }
                        if (i21 == i20) {
                            continue;
                        } else {
                            while (i21 < str6.length() && str6.charAt(i21) == 'e') {
                                i21++;
                            }
                            if (i21 == str6.length()) {
                            }
                        }
                    }
                    i18 = i19;
                }
                d8 = b2.c(EnumC7405sm.Y, "please", i18);
            }
            d8 = j(b2, C, EnumC7405sm.Y);
        }
        if (d8 != null) {
            return d8;
        }
        C8405wm d9 = d(b2, i0, EnumC7405sm.m0, "dance");
        if (d9 == null) {
            Iterator it5 = list.iterator();
            int i22 = 0;
            while (true) {
                if (it5.hasNext()) {
                    int i23 = i22 + 1;
                    String str7 = (String) it5.next();
                    if (p.contains(str7)) {
                        EnumC7405sm enumC7405sm5 = EnumC7405sm.m0;
                        String str8 = (String) q.get(str7);
                        if (str8 != null) {
                            str7 = str8;
                        }
                        d9 = b2.c(enumC7405sm5, str7, i22);
                    } else {
                        i22 = i23;
                    }
                } else {
                    d9 = j(b2, r, EnumC7405sm.m0);
                    if (d9 == null) {
                        if (z2 && !z3) {
                            Iterator it6 = list.iterator();
                            int i24 = 0;
                            while (it6.hasNext()) {
                                int i25 = i24 + 1;
                                if (TX2.b((String) it6.next(), "party")) {
                                    d9 = b2.c(EnumC7405sm.m0, "party!", i24);
                                    break;
                                }
                                i24 = i25;
                            }
                        }
                        d9 = null;
                    }
                }
            }
        }
        if (d9 != null) {
            return d9;
        }
        C8405wm d10 = d(b2, b0, EnumC7405sm.c0, "party");
        if (d10 == null) {
            Iterator it7 = list.iterator();
            int i26 = 0;
            loop12: while (true) {
                if (!it7.hasNext()) {
                    d10 = j(b2, D, EnumC7405sm.c0);
                    break;
                }
                int i27 = i26 + 1;
                String str9 = (String) it7.next();
                if (str9.length() >= 3) {
                    if (str9.charAt(0) == 'y') {
                        int i28 = 1;
                        while (i28 < str9.length() && (str9.charAt(i28) == 'a' || str9.charAt(i28) == 'e')) {
                            i28++;
                        }
                        if (i28 != 1) {
                            int i29 = i28;
                            while (i29 < str9.length() && str9.charAt(i29) == 'y') {
                                i29++;
                            }
                            if (i29 > i28 && i29 == str9.length()) {
                                d10 = b2.c(EnumC7405sm.c0, "yay", i26);
                                break;
                            }
                        }
                    }
                    if (str9.length() >= 3 && ((str9.charAt(0) == 'w' || str9.charAt(0) == 'v') && AbstractC2396Xa2.m(str9, "h", false))) {
                        substring = str9.substring(1, str9.length() - 1);
                        if (substring.length() > 0) {
                            for (0; i6 < substring.length(); i6 + 1) {
                                i6 = substring.charAt(i6) == 'a' ? i6 + 1 : 0;
                            }
                            d10 = b2.c(EnumC7405sm.c0, "wah", i26);
                            break loop12;
                        }
                    }
                    i26 = i27;
                }
                if (str9.length() >= 3) {
                    substring = str9.substring(1, str9.length() - 1);
                    if (substring.length() > 0) {
                    }
                }
                i26 = i27;
            }
        }
        if (d10 != null) {
            return d10;
        }
        EnumC7405sm enumC7405sm6 = EnumC7405sm.f0;
        C8405wm d11 = d(b2, e0, enumC7405sm6, "wink");
        if (d11 == null) {
            Iterator it8 = list.iterator();
            int i30 = 0;
            while (true) {
                if (!it8.hasNext()) {
                    i30 = -1;
                    break;
                }
                if (d.contains((String) it8.next())) {
                    break;
                }
                i30++;
            }
            C8405wm c3 = i30 < 0 ? null : b2.c(enumC7405sm6, (String) list.get(i30), i30);
            if (c3 != null) {
                return c3;
            }
            C8405wm d12 = d(b2, d0, EnumC7405sm.e0, "peace");
            if (d12 != null) {
                return d12;
            }
            EnumC7405sm enumC7405sm7 = EnumC7405sm.d0;
            C8405wm d13 = d(b2, c0, enumC7405sm7, "thumbs");
            if (d13 != null) {
                c2 = d13;
            } else {
                if (!z3) {
                    int indexOf = list.indexOf("done");
                    if (indexOf < 0) {
                        Iterator it9 = E.iterator();
                        while (it9.hasNext()) {
                            C8905ym c8905ym = (C8905ym) it9.next();
                            int b3 = b2.b(c8905ym.b);
                            if (b3 >= 0 && (b3 == 0 || F.contains(list.get(b3 - 1)))) {
                                c2 = b2.c(EnumC7405sm.d0, c8905ym.a, b3);
                                break;
                            }
                        }
                    } else {
                        c2 = b2.c(enumC7405sm7, "done", indexOf);
                    }
                }
                c2 = null;
            }
            if (c2 != null) {
                return c2;
            }
            EnumC7405sm enumC7405sm8 = EnumC7405sm.b0;
            C8405wm d14 = d(b2, h0, enumC7405sm8, "namaste");
            C8405wm j10 = d14 != null ? d14 : j(b2, G, enumC7405sm8);
            if (j10 != null) {
                return j10;
            }
            C8405wm d15 = d(b2, g0, EnumC7405sm.h0, "wave");
            if (d15 == null) {
                Iterator it10 = list.iterator();
                int i31 = 0;
                loop17: while (true) {
                    if (!it10.hasNext()) {
                        d15 = j(b2, H, EnumC7405sm.h0);
                        break;
                    }
                    int i32 = i31 + 1;
                    String X2 = AbstractC1564Pa2.X("good", (String) it10.next());
                    if (X2.length() >= 3 && AbstractC2396Xa2.u(X2, "bye", false)) {
                        String A5 = AbstractC1564Pa2.A(3, X2);
                        for (0; i5 < A5.length(); i5 + 1) {
                            i5 = A5.charAt(i5) == 'e' ? i5 + 1 : 0;
                        }
                        d15 = b2.c(EnumC7405sm.h0, "bye", i31);
                        break loop17;
                    }
                    i31 = i32;
                }
            }
            if (d15 != null) {
                return d15;
            }
            EnumC7405sm enumC7405sm9 = EnumC7405sm.g0;
            C8405wm d16 = d(b2, f0, enumC7405sm9, "sleep");
            C8405wm j11 = d16 != null ? d16 : j(b2, I, enumC7405sm9);
            if (j11 != null) {
                return j11;
            }
            EnumC7405sm enumC7405sm10 = EnumC7405sm.k0;
            C8405wm d17 = d(b2, j0, enumC7405sm10, "facepalm");
            if (d17 != null) {
                j3 = d17;
            } else {
                j3 = j(b2, s, enumC7405sm10);
                if (j3 == null) {
                    if (list.size() <= 3) {
                        int i33 = 0;
                        loop21: for (String str10 : list) {
                            int i34 = i33 + 1;
                            if (!TX2.b(str10, t) && !TX2.b(str10, u)) {
                                String Z2 = AbstractC1564Pa2.Z(str10, "o");
                                if (Z2.length() >= 3 && Z2.charAt(0) == 'u') {
                                    String A6 = AbstractC1564Pa2.A(1, Z2);
                                    for (0; i4 < A6.length(); i4 + 1) {
                                        i4 = A6.charAt(i4) == 'f' ? i4 + 1 : 0;
                                    }
                                }
                                i33 = i34;
                            }
                            j3 = b2.c(EnumC7405sm.k0, "uff", i33);
                        }
                    }
                    j3 = null;
                }
            }
            if (j3 != null) {
                return j3;
            }
            EnumC7405sm enumC7405sm11 = EnumC7405sm.j0;
            C8405wm d18 = d(b2, k0, enumC7405sm11, "shrug");
            C8405wm j12 = (d18 == null && (d18 = j(b2, v, enumC7405sm11)) == null) ? (list.size() > 5 || z3) ? null : j(b2, w, enumC7405sm11) : d18;
            if (j12 != null) {
                return j12;
            }
            if (!z3) {
                ArrayList arrayList = J;
                EnumC7405sm enumC7405sm12 = EnumC7405sm.a0;
                j4 = j(b2, arrayList, enumC7405sm12);
                if (j4 == null) {
                    String str11 = (String) SK.M(list);
                    if (str11 != null && K.contains(str11) && list.size() <= 3 && !SK.D(e, SK.N(1, list))) {
                        String str12 = (String) L.get(str11);
                        if (str12 != null) {
                            str11 = str12;
                        }
                        j4 = b2.c(enumC7405sm12, str11, 0);
                    }
                }
                if (j4 == null) {
                    return j4;
                }
                if (!z3 && !list.isEmpty()) {
                    Iterator it11 = M.iterator();
                    loop19: while (it11.hasNext()) {
                        C8905ym c8905ym2 = (C8905ym) it11.next();
                        List list2 = c8905ym2.b;
                        if (list2.size() <= list.size()) {
                            Iterable k2 = TK.k(list2);
                            if (!(k2 instanceof Collection) || !((Collection) k2).isEmpty()) {
                                C8954yy0 it12 = k2.iterator();
                                while (it12.P) {
                                    int a2 = it12.a();
                                    if (!TX2.b(list.get(a2), list2.get(a2))) {
                                        break;
                                    }
                                }
                            }
                            d11 = b2.c(EnumC7405sm.Z, c8905ym2.a, 0);
                            break;
                        }
                    }
                }
                d11 = null;
            }
            j4 = null;
            if (j4 == null) {
            }
        }
        return d11;
    }

    public static ArrayList f(String str) {
        List<C9204zy0> list;
        ArrayList arrayList = new ArrayList();
        Iterator it = a(str).iterator();
        while (it.hasNext()) {
            C9204zy0 c9204zy0 = (C9204zy0) it.next();
            int i2 = c9204zy0.N;
            int i3 = c9204zy0.O + 1;
            if (((List) l(str.substring(i2, i3)).N).size() <= 12) {
                list = Collections.singletonList(BU2.v(i2, i3));
            } else {
                ArrayList arrayList2 = new ArrayList();
                boolean z2 = false;
                int i4 = 0;
                int i5 = i2;
                while (i2 < i3) {
                    boolean c2 = AbstractC5857mZ2.c(str.charAt(i2));
                    if (!c2 && !z2 && (i4 = i4 + 1) > 12) {
                        arrayList2.add(BU2.v(i5, i2));
                        i5 = i2;
                        i4 = 1;
                    }
                    z2 = !c2;
                    i2++;
                }
                if (i5 < i3) {
                    arrayList2.add(BU2.v(i5, i3));
                }
                list = arrayList2;
            }
            for (C9204zy0 c9204zy02 : list) {
                C8405wm e2 = e(str.substring(c9204zy02.N, c9204zy02.O + 1));
                if (e2 != null) {
                    arrayList.add(new C8405wm(e2.a, e2.b, c9204zy02.N + e2.c));
                }
            }
        }
        return arrayList;
    }

    public static C8405wm g(String str) {
        C8405wm c8405wm;
        Object obj;
        Iterator it = b(str).iterator();
        while (true) {
            c8405wm = null;
            if (!it.hasNext()) {
                break;
            }
            C2608Zb2 b2 = JU2.b((String) it.next());
            List list = (List) b2.c;
            if (!list.isEmpty()) {
                C8405wm h2 = h(b2);
                if (h2 != null) {
                    return new C8405wm(EnumC7405sm.R, h2.b, 0);
                }
                if (!list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (R.contains((String) it2.next())) {
                            break;
                        }
                    }
                }
                C8405wm j2 = j(b2, N, EnumC7405sm.S);
                if (j2 != null) {
                    c8405wm = j2;
                } else {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it3.next();
                        if (O.contains((String) obj)) {
                            break;
                        }
                    }
                    String str2 = (String) obj;
                    if (str2 != null && !list.isEmpty()) {
                        Iterator it4 = list.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                break;
                            }
                            if (Q.contains((String) it4.next())) {
                                EnumC7405sm enumC7405sm = EnumC7405sm.S;
                                String str3 = (String) P.get(str2);
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                c8405wm = new C8405wm(enumC7405sm, str2, 0);
                            }
                        }
                    }
                }
                if (c8405wm != null) {
                    break;
                }
            }
        }
        return c8405wm;
    }

    public static C8405wm h(C2608Zb2 c2608Zb2) {
        C8655xm c8655xm;
        EnumC7405sm enumC7405sm;
        String str;
        C8405wm d2 = d(c2608Zb2, S, EnumC7405sm.Q, "laugh");
        if (d2 != null) {
            return d2;
        }
        C8405wm d3 = d(c2608Zb2, T, EnumC7405sm.R, "giggle");
        if (d3 != null) {
            return d3;
        }
        List<String> list = (List) c2608Zb2.c;
        int i2 = 0;
        for (String str2 : list) {
            int i3 = i2 + 1;
            if (c.contains(str2)) {
                return c2608Zb2.c(EnumC7405sm.Q, str2, i2);
            }
            char c2 = 'h';
            String v0 = AbstractC1564Pa2.v0(str2, 'h');
            if (v0.length() >= 4) {
                int i4 = 0;
                int i5 = 0;
                boolean z2 = true;
                while (true) {
                    if (i4 < v0.length()) {
                        if (v0.charAt(i4) != c2) {
                            break;
                        }
                        int i6 = i4 + 1;
                        int i7 = i6;
                        while (i7 < v0.length() && AbstractC1564Pa2.y("aei", v0.charAt(i7))) {
                            if (v0.charAt(i7) != 'a') {
                                z2 = false;
                            }
                            i7++;
                        }
                        if (i7 == i6) {
                            break;
                        }
                        i5++;
                        i4 = i7;
                        c2 = 'h';
                    } else if (i5 >= 2) {
                        c8655xm = new C8655xm(z2 && i5 >= 3, false);
                    }
                }
            }
            c8655xm = null;
            if (c8655xm == null) {
                if (AbstractC1564Pa2.C(str2, (char) 2361)) {
                    str2 = AbstractC1564Pa2.B(1, str2);
                }
                if (str2.length() >= 4 && str2.length() % 2 == 0) {
                    boolean z3 = true;
                    for (int i8 = 0; i8 < str2.length(); i8 += 2) {
                        if (str2.charAt(i8) == 2361) {
                            char charAt = str2.charAt(i8 + 1);
                            if (a.contains(Character.valueOf(charAt))) {
                                if (charAt != 2366) {
                                    z3 = false;
                                }
                            }
                        }
                    }
                    c8655xm = new C8655xm(z3 && str2.length() / 2 >= 3, false);
                }
                c8655xm = null;
                break;
            }
            if (c8655xm != null) {
                if (c8655xm.a) {
                    enumC7405sm = EnumC7405sm.Q;
                    str = "hahaha";
                } else {
                    enumC7405sm = EnumC7405sm.R;
                    str = "haha";
                }
                return c2608Zb2.c(enumC7405sm, str, i2);
            }
            i2 = i3;
        }
        Iterator it = list.iterator();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (it.hasNext()) {
            int i13 = i10 + 1;
            i12 = f.contains((String) it.next()) ? i12 + 1 : 0;
            if (i12 > i9) {
                i11 = (i10 - i12) + 1;
                i9 = i12;
            }
            i10 = i13;
        }
        if (i9 >= 3) {
            return c2608Zb2.c(EnumC7405sm.Q, "ha ha ha", i11);
        }
        if (i9 == 2) {
            return c2608Zb2.c(EnumC7405sm.R, "ha ha", i11);
        }
        return null;
    }

    public static boolean i(String str, char c2) {
        if (str.length() <= 2 || !AbstractC2396Xa2.u(str, "pl", false)) {
            return false;
        }
        String A2 = AbstractC1564Pa2.A(2, str);
        for (int i2 = 0; i2 < A2.length(); i2++) {
            if (A2.charAt(i2) != c2) {
                return false;
            }
        }
        return true;
    }

    public static C8405wm j(C2608Zb2 c2608Zb2, List list, EnumC7405sm enumC7405sm) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8905ym c8905ym = (C8905ym) it.next();
            int b2 = c2608Zb2.b(c8905ym.b);
            if (b2 >= 0) {
                return c2608Zb2.c(enumC7405sm, c8905ym.a, b2);
            }
        }
        return null;
    }

    public static ArrayList k(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(new C8905ym(str, AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6)));
        }
        return arrayList;
    }

    public static C1727Qp1 l(String str) {
        int type;
        String normalize = Normalizer.normalize(str.toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        StringBuilder sb = new StringBuilder(normalize.length());
        int length = normalize.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = normalize.charAt(i2);
            if (charAt != 2364 && charAt != 8205 && charAt != 8204) {
                if (charAt == 2305) {
                    sb.append((char) 2306);
                } else {
                    sb.append(charAt);
                }
            }
        }
        String sb2 = sb.toString();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb3 = new StringBuilder();
        int i3 = 0;
        int i4 = 0;
        while (i3 < sb2.length()) {
            int codePointAt = sb2.codePointAt(i3);
            if (Character.isLetterOrDigit(codePointAt) || (type = Character.getType(codePointAt)) == 6 || type == 7 || type == 8) {
                if (sb3.length() == 0) {
                    i4 = i3;
                }
                sb3.appendCodePoint(codePointAt);
            } else if (sb3.length() > 0) {
                arrayList.add(sb3.toString());
                arrayList2.add(Integer.valueOf(i4));
                sb3.setLength(0);
            }
            i3 += Character.charCount(codePointAt);
        }
        if (sb3.length() > 0) {
            arrayList.add(sb3.toString());
            arrayList2.add(Integer.valueOf(i4));
        }
        boolean z2 = sb2.length() == str.length();
        int size = arrayList2.size();
        int[] iArr = new int[size];
        for (int i5 = 0; i5 < size; i5++) {
            int intValue = ((Number) arrayList2.get(i5)).intValue();
            if (!z2 && sb2.length() != 0) {
                intValue = BU2.l((int) ((intValue * str.length()) / sb2.length()), 0, str.length());
            }
            iArr[i5] = intValue;
        }
        return new C1727Qp1(arrayList, iArr);
    }
}
