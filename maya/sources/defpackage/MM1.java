package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class MM1 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;

    static {
        KM1 km1 = KM1.N;
        LM1 d2 = d(km1, "guzar|गुजर", "gaye|gayi|gaya|gae|gai|gye|gyi|gya|गए|गई|गया|गये|गयी");
        LM1 d3 = d(km1, "chal|चल", "base|basi|basa|बसे|बसी|बसा");
        LM1 d4 = d(km1, "nahi|nhi|नहीं|नही", "rahe|rahi|रहे|रही");
        LM1 d5 = d(km1, "passed", "away");
        LM1 d6 = d(km1, "died");
        LM1 d7 = d(km1, "death|डेथ", "ho|हो");
        LM1 d8 = d(km1, "maut|मौत");
        LM1 d9 = d(km1, "funeral");
        LM1 d10 = d(km1, "antim|अंतिम", "sanskar|संस्कार");
        KM1 km12 = KM1.O;
        LM1 d11 = d(km12, "hospital|अस्पताल|हॉस्पिटल", "me|mein|main|mai|में|मे");
        LM1 d12 = d(km12, "admit|एडमिट");
        LM1 d13 = d(km12, "bimar|बीमार");
        LM1 d14 = d(km12, "bimari|बीमारी");
        LM1 d15 = d(km12, "tabiyat|tabiat|tabyat|तबीयत|तबियत", "kharab|bigad|bigdi|खराब|बिगड़|बिगड़ी");
        LM1 d16 = d(km12, "tabiyat|tabiat|tabyat|तबीयत|तबियत", "thik|ठीक", "nahi|nhi|नहीं|नही");
        LM1 d17 = d(km12, "accident|एक्सीडेंट");
        LM1 d18 = d(km12, "chot|चोट", "lagi|lag|लगी|लग");
        LM1 d19 = d(km12, "bukhar|बुखार");
        LM1 d20 = d(km12, "icu|आईसीयू");
        LM1 d21 = d(km12, "cancer|कैंसर");
        KM1 km13 = KM1.P;
        LM1 d22 = d(km13, "breakup|ब्रेकअप");
        LM1 d23 = d(km13, "break", "up");
        LM1 d24 = d(km13, "dhokha|dhoka|धोखा");
        LM1 d25 = d(km13, "dil|दिल", "tut|tuta|tooti|tuti|टूट|टूटा|टूटी");
        LM1 d26 = d(km13, "divorce|talak|तलाक");
        LM1 d27 = d(km13, "jhagda|jhagada|झगड़ा");
        LM1 d28 = d(km13, "ladai|लड़ाई", "ho|हो");
        LM1 d29 = d(km13, "bura|बुरा", "lag|laga|lagi|लग|लगा|लगी");
        LM1 d30 = d(km13, "danta|danti|dant|daant|scold|scolded|डांटा|डांटी|डांट");
        LM1 d31 = d(km13, "chod|छोड़", "ke|kar|के|कर", "chali|chala|चली|चला");
        KM1 km14 = KM1.Q;
        LM1 b2 = b(km14, "udas|उदास");
        LM1 b3 = b(km14, "dukhi|दुखी");
        LM1 b4 = b(km14, "dukh|दुख");
        LM1 b5 = b(km14, "sad|सैड");
        LM1 b6 = b(km14, "upset|अपसेट");
        LM1 b7 = b(km14, "lonely");
        LM1 b8 = b(km14, "akela|akeli|अकेला|अकेली");
        LM1 b9 = b(km14, "akelapan|अकेलापन");
        LM1 b10 = b(km14, "depressed|depression|डिप्रेशन|डिप्रेस्ड");
        LM1 d32 = d(km14, "rona|रोना", "aa|a|आ");
        LM1 d33 = d(km14, "ro|रो", "raha|rahi|rahe|rha|rhi|रहा|रही|रहे");
        LM1 d34 = d(km14, "man|मन", "nahi|nhi|नहीं|नही", "lag|लग");
        LM1 d35 = d(km14, "dil|दिल", "nahi|nhi|नहीं|नही", "lag|लग");
        LM1 d36 = d(km14, "mood|मूड", "off|kharab|ऑफ|खराब");
        LM1 d37 = d(km14, "kuch|कुछ", "acha|accha|achha|अच्छा", "nahi|nhi|नहीं|नही", "lag|लग");
        LM1 d38 = d(km14, "thak|थक", "gaye|gayi|gaya|gae|gai|gye|gyi|gya|गए|गई|गया|गये|गयी");
        LM1 d39 = d(km14, "bura|kharab|बुरा|खराब", "din|दिन");
        LM1 d40 = d(km14, "din|दिन", "kharab|bura|खराब|बुरा");
        KM1 km15 = KM1.R;
        a = TK.m(d2, d3, d4, d5, d6, d7, d8, d9, d10, d11, d12, d13, d14, d15, d16, d17, d18, d19, d20, d21, d22, d23, d24, d25, d26, d27, d28, d29, d30, d31, b2, b3, b4, b5, b6, b7, b8, b9, b10, d32, d33, d34, d35, d36, d37, d38, d39, d40, b(km15, "tension|टेंशन"), b(km15, "pareshan|परेशान"), b(km15, "stress|stressed|स्ट्रेस"), b(km15, "anxiety|anxious|ghabrahat|घबराहट"), d(km15, "dar|darr|डर", "lag|लग"), d(km15, "naukri|job|नौकरी|जॉब", "chali|chut|chuti|चली|छूट|छूटी"), d(km15, "lost", "my", "job"), d(km15, "paise|paisa|पैसे|पैसा", "dub|डूब"), d(km15, "exam|paper|एग्जाम|पेपर", "kharab|खराब"));
        Set h = AbstractC7835uU1.h("nahi", "nhi", "nahin", "na", "mat", "not", "free", "नहीं", "नही", "ना", "मत");
        ArrayList arrayList = new ArrayList(UK.t(h, 10));
        Iterator it = h.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        b = SK.t0(arrayList);
        Set h2 = AbstractC7835uU1.h("koi", "no", "not", "bina", "कोई", "बिना");
        ArrayList arrayList2 = new ArrayList(UK.t(h2, 10));
        Iterator it2 = h2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(c((String) it2.next()));
        }
        c = SK.t0(arrayList2);
        Set h3 = AbstractC7835uU1.h("tum", "tumhe", "tumko", "tu", "tujhe", "aap", "aapko", "तुम", "तुम्हें", "तुम्हे", "तू", "तुझे", "आप", "आपको");
        ArrayList arrayList3 = new ArrayList(UK.t(h3, 10));
        Iterator it3 = h3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(c((String) it3.next()));
        }
        d = SK.t0(arrayList3);
        Set h4 = AbstractC7835uU1.h("song", "songs", "gana", "gane", "geet", "music", "shayari", "movie", "film", "video", "story", "kahani", "status", "reel", "wala", "wali", "vala", "vali", "type", "bhari", "bhara", "गाना", "गाने", "गीत", "सॉन्ग", "शायरी", "मूवी", "फिल्म", "वीडियो", "स्टोरी", "कहानी", "स्टेटस", "वाला", "वाली", "भरी", "भरा");
        ArrayList arrayList4 = new ArrayList(UK.t(h4, 10));
        Iterator it4 = h4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(c((String) it4.next()));
        }
        e = SK.t0(arrayList4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static KM1 a(String str) {
        String str2;
        ArrayList e2 = e(str);
        if (e2.isEmpty()) {
            return null;
        }
        for (LM1 lm1 : a) {
            for (int i = 0; lm1.b.size() + i <= e2.size(); i++) {
                List list = lm1.b;
                Iterable k = TK.k(list);
                if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                    C8954yy0 it = k.iterator();
                    while (it.P) {
                        int a2 = it.a();
                        if (!((Set) list.get(a2)).contains(e2.get(a2 + i))) {
                            break;
                        }
                    }
                }
                if (lm1.c) {
                    String str3 = (String) SK.N(i - 1, e2);
                    Set set = d;
                    if ((str3 == null || (!c.contains(str3) && !set.contains(str3))) && ((str2 = (String) SK.N(i - 2, e2)) == null || !set.contains(str2))) {
                        int i2 = i + 1;
                        ArrayList v = AbstractC6140ni.v(new String[]{SK.N(i2, e2), SK.N(i + 2, e2)});
                        if (!v.isEmpty()) {
                            Iterator it2 = v.iterator();
                            while (it2.hasNext()) {
                                if (b.contains((String) it2.next())) {
                                    break;
                                }
                            }
                        }
                        String str4 = (String) SK.N(i2, e2);
                        if (str4 != null && e.contains(str4)) {
                        }
                    }
                }
                return lm1.a;
            }
        }
        return null;
    }

    public static LM1 b(KM1 km1, String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'|'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(c((String) it.next()));
        }
        return new LM1(km1, Collections.singletonList(SK.t0(arrayList)), true);
    }

    public static String c(String str) {
        String replace = AbstractC2396Xa2.s(str.toLowerCase(Locale.ROOT), "़", "", false).replace((char) 2305, (char) 2306);
        for (int i = 0; i < replace.length(); i++) {
            char charAt = replace.charAt(i);
            if ('a' <= charAt && charAt < '{') {
                return AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(replace, "chh", "ch", false), "aa", "a", false), "ee", "i", false), "oo", "u", false), "nn", "n", false);
            }
        }
        return replace;
    }

    public static LM1 d(KM1 km1, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            List d0 = AbstractC1564Pa2.d0(str, new char[]{'|'}, 0, 6);
            ArrayList arrayList2 = new ArrayList(UK.t(d0, 10));
            Iterator it = d0.iterator();
            while (it.hasNext()) {
                arrayList2.add(c((String) it.next()));
            }
            arrayList.add(SK.t0(arrayList2));
        }
        return new LM1(km1, arrayList, false);
    }

    public static ArrayList e(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i = 0;
        while (true) {
            char c2 = ' ';
            if (i >= length) {
                break;
            }
            char charAt = lowerCase.charAt(i);
            if (Character.isLetter(charAt) || Character.isDigit(charAt) || Character.getType(charAt) == 6 || Character.getType(charAt) == 8) {
                c2 = charAt;
            }
            sb.append(c2);
            i++;
        }
        List d0 = AbstractC1564Pa2.d0(sb, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(c((String) it.next()));
        }
        return arrayList2;
    }
}
