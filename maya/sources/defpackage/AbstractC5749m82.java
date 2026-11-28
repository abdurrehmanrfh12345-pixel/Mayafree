package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: m82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5749m82 {
    public static final Map a = CP0.f(new C1727Qp1(21, "k"), new C1727Qp1(22, "kh"), new C1727Qp1(23, "g"), new C1727Qp1(24, "gh"), new C1727Qp1(25, "ng"), new C1727Qp1(26, "ch"), new C1727Qp1(27, "chh"), new C1727Qp1(28, "j"), new C1727Qp1(29, "jh"), new C1727Qp1(30, "ny"), new C1727Qp1(31, "t"), new C1727Qp1(32, "th"), new C1727Qp1(33, "d"), new C1727Qp1(34, "dh"), new C1727Qp1(35, "n"), new C1727Qp1(36, "t"), new C1727Qp1(37, "th"), new C1727Qp1(38, "d"), new C1727Qp1(39, "dh"), new C1727Qp1(40, "n"), new C1727Qp1(41, "n"), new C1727Qp1(42, "p"), new C1727Qp1(43, "f"), new C1727Qp1(44, "b"), new C1727Qp1(45, "bh"), new C1727Qp1(46, "m"), new C1727Qp1(47, "y"), new C1727Qp1(48, "r"), new C1727Qp1(49, "r"), new C1727Qp1(50, "l"), new C1727Qp1(51, "l"), new C1727Qp1(52, "l"), new C1727Qp1(53, "v"), new C1727Qp1(54, "sh"), new C1727Qp1(55, "sh"), new C1727Qp1(56, "s"), new C1727Qp1(57, "h"));
    public static final Map b = CP0.f(new C1727Qp1(5, "a"), new C1727Qp1(6, "aa"), new C1727Qp1(7, "i"), new C1727Qp1(8, "ee"), new C1727Qp1(9, "u"), new C1727Qp1(10, "oo"), new C1727Qp1(11, "ri"), new C1727Qp1(14, "e"), new C1727Qp1(15, "e"), new C1727Qp1(16, "ai"), new C1727Qp1(17, "o"), new C1727Qp1(18, "o"), new C1727Qp1(19, "o"), new C1727Qp1(20, "au"));
    public static final Map c = CP0.f(new C1727Qp1(62, "a"), new C1727Qp1(63, "i"), new C1727Qp1(64, "ee"), new C1727Qp1(65, "u"), new C1727Qp1(66, "oo"), new C1727Qp1(67, "ri"), new C1727Qp1(69, "e"), new C1727Qp1(70, "e"), new C1727Qp1(71, "e"), new C1727Qp1(72, "ai"), new C1727Qp1(73, "o"), new C1727Qp1(74, "o"), new C1727Qp1(75, "o"), new C1727Qp1(76, "au"));
    public static final int[] d = {2304, 2432, 2560, 2688, 2816, 2944, 3072, 3200, 3328};
    public static final List e = TK.m(" sos", " s o s", "help", "bachao", "bacha lo", "bachaa", "emergency", "imarj", "emarj", "madad", "madat", "khatr", "police", "pulis", "polis", "ambulan", "accident", "eksid", "danger", "siren", "sayran", "alert", "mar raha", "maar raha", "mar rahi", "maar rahi", "maar de", "mar de", "chor ", "hamla", "attack", " aag ", "fire", "jaan bacha", "jan bacha", "mujhe bacha", "hospital", "haspatal", "bleeding", "khoon", "khun ");
    public static final Set f = AbstractC7835uU1.h("backup", "bakup", "bakap", "baikap", "baikup", "bekap", "bekup", "byakap", "breakup", "brekap", "brekup", "makeup", "mekap", "mekup", "maikap", "wakeup", "vekap", "wekap", "vakeup");
    public static final Set g = AbstractC7835uU1.h("back", "bak", "baik", "bek", "byak", "break", "brek", "make", "mek", "maik", "wake", "vek", "wek", "vake");
    public static final Set h = AbstractC7835uU1.h("up", "ap");
    public static final Set i = AbstractC7835uU1.h("hello", "helo", "halo", "hey", "hi", "hay", "he", "ok", "okay", "o", "oi", "are", "arre");
    public static final Set j = AbstractC7835uU1.h("maya", "mya", "maia", "maiya", "mayra", "myra", "maira", "may", "mai", "my", "ma", "aya", "mein", "men", "main", "mara");
    public static final Set k = AbstractC7835uU1.h("app", "eye", "eyes", "arm", "ah", "a");
    public static final List l = TK.m(" haan", " han ", " ha ", " yes", " bhejo", " bhej do", " bhej de", " kar do", " karo", " kardo", " ok ", " okay", " theek", " thik", " sahi", " jaldi", " send", " bhejde", " confirm", " kanfarm", " zaroor", " jarur", " pakka");
    public static final List m = TK.m("save", " sev ", "sev kar", "sev ho", " seve", "yaad rakh", "yad rakh", "yaad kar", "yad kar", "yaad rakho", "record", "rikord", "recod", "enrol", "enrol", "inrol", "inrole", "register", "rajist", "store", "stor ", "capture", "kaipchar", "kepchar", "kapchar", "sikh lo", "seekh lo", "sikho", "seekho", "sikhlo", "add kar", "ad kar", "jod do", "jodo", "set kar", "memory me", "memori", "feed kar", "train", "tren", "note kar", "save kr");
    public static final List n = TK.m("naye sire", "naye sir se", "nae sire", "naya sir", "shuru se", "shuruaat se", "reset", "riset", "purani hata", "purana hata", "purani awaaz hata", "purani aawaz hata", "dobara se save", "fir se save", "phir se save", "delete kar ke", "hata ke save", "mita ke", "start over", "from scratch");
    public static final List o = TK.m("pehchan", "pahchan", "pehchaan", "pahachan", "pahachaan", "pehechan", "pehachan", "pechan", "recogni", "identif", "kaun bol", "kon bol", "kaun hoon", "kaun hu", "kon hu", "kon hoon", "whose voice", "who is speak", "meri awaaz hai", "meri aawaz hai", "match kar", "verify");
    public static final List p = TK.m("so ja", "soja", "so jaa", " so jaa", "sleep", "sone", "chup", "shant", "shaant", "quiet", "silent", " bye", " bai ", "good night", "gud nait", "gudnait", "shubh ratri", "shubhratri", "goodbye", "gud bai", "bye bye", "baad me", "bad me", "bad men", "baad mein", " milte", " jao ", " jaao", " tata", " alvida", "aaram kar", "aram kar", " rest kar", "chale ja", "chali ja", "disconnect", " off ho", " of ho ", " off kar", " of kar", "sleep mode", "standby", "sleep ho", " suno mat", " sun mat");
    public static final List q = TK.m(" band ho", " band kar", " bandh");
    public static final Set r = AbstractC7835uU1.h("music", "myoojik", "myujik", "gaana", "gaanaa", "gana", "gaane", "song", "songs", "video", "veediyo", "vidiyo", "torch", "taarch", "flash", "flashlight", "light", "lait", "laait", "wifi", "bluetooth", "blootooth", "data", "deta", "net", "internet", "intarnet", "hotspot", "alarm", "alaarm", "youtube", "yootyoob", "reel", "reels", "camera", "kaimara", "recording", "rikording", "fan", "pankha", "tv", "teevee", "location", "lokeshan", "gps", "notification", "notifications");
    public static final List s = TK.m("theek hai", "thik hai", " ok ", " okay", " chalo", " ja ", " jaa ", " kal ", " nikal", " bas ", " enough", "ho gaya", " done", "kaam ho gaya", "kam ho gaya", "aage ka kaam", " thank", "shukriya", "dhanyavad", "ruk ja", "ruko", " stop", " chhod", " chod", " hato", " hat ja", " rehne do", " rahne do", "nahi chahiye", "nahin chahiye", " leave", " off ", " of ", "mute", " rest", "aaram", "aram", "mat bolo", "bolo mat", "bolna band");
    public static final List t = TK.m(" bay ", "gud naeet", "shut down", "shutdown", "shat daun", "shatadaun", "shatdaun", " yao ", " ghumao", " ghumiye", " ghumiয়e", " ghuma ", " ghumabo", " ghumaite", " ghumate", " shuye", " shuয়e", " af h", " af mode", " af kar", "afalain", "aflain", "offline", " slip", "pare dak", "pare katha", " bida", "bishram k", "vishram k", "suee ja", "sooee ja", "oonghee ja", " jhop ", " jhopa ", "shoipad", "soipad");
    public static final List u = TK.m(" rahane d", " thaink", "bishram", "vishram");
    public static final C0021Ae2 v = new C0021Ae2(FL1.p0);
    public static final C0021Ae2 w = new C0021Ae2(FL1.q0);
    public static final List x = TK.m("so jaun", "so jaaun", "so jau", "so jaoon", "sone jaun", "sone jau", "sone chalu", "sone jaa", "so jaati", "so jati", "so jaungi", "so rahi", "sleep", "good night", "goodnight", "gud nait", " bye", " tata", "alvida", "chalti hoon", "chalti hu", "chalun", "chaloon", "jaun ", "jaaun", "jaoon", "milte hai", "baad me baat", "kal baat", "aaram kar", "rest kar", "neend", "sone ka", "chup ho jaun", "chup ho jau", "band kar du", "band kar doon", "standby", "wake up");
    public static final List y = TK.m("whats", "wats", "vhats", "vhaats", "vats", "vaats", "vots", "vhots");
    public static final Set z = AbstractC7835uU1.h("pc", "pcs", "peesee", "pisi", "pesi", "pici", "computer", "computar", "kanpyootar", "kampyootar", "kanpyutar", "kampyutar", "kompyutar", "laptop", "laptap", "laipatop", "laiptop", "leptop", "lepatop", "duet", "duets", "dyooet", "dyuet", "duaet", "dueat", "dveet", "dvit", "dweet", "tveet", "tvit", "tweet", "dvaad", "dvad", "dwad", "conference", "conferens", "konfrens", "kanfrens", "konfarens", "kanfarens", "konferens", "aapas", "apas");
    public static final List A = TK.m(" dono maya", " donon maya", " dono maayaa", " donon maayaa", " tum dono", " tum donon", " ek dusre", " ek doosre", " dusri maya", " doosri maya", " dusri maayaa", " doosri maayaa", " pee see ", " pi si ", " p c ");
    public static final Set B = AbstractC7835uU1.h("kol", "kaul", "fon", "phon", "dial", "dail", "lagao", "lagaao", "lagado", "lagana", "lagaiye", "milao", "milaao", "milado", "milana", "milaiye", "video", "vidio", "vidiyo", "veediyo", "veedio", "vidyo", "haan", "han", "ha", "haa", "hn", "yes", "ok", "okay", "theek", "thik", "bilkul", "sure", "pakka", "zaroor", "jaroor", "jarur");
    public static final List C = TK.m("call", "phone", "fone", "ring", "dial");
    public static final List D = TK.m(" laga do", " mila do", " baat kara", " baat karva", " baat karwa", " bat kara", " baat karni");
    public static final List E = TK.m("speaker", "speekar", "spikar", "spiker", "speakar", "speeker", "spekar", "speker", "spikr", "sipikar", "sapeekar", "handsfree");
    public static final Set F = AbstractC7835uU1.h("mat", "matt", "nahi", "nahin", "nahee", "naheen", "nhi", "no", "not", "dont", "never", "without", "bina", "binaa", "bagair", "baghair", "off", "band", "bandh");
    public static final Set G = AbstractC7835uU1.h("dont", "never");
    public static final List H = TK.m("daal", "dal", "kar", "rakh", "laga", "lagaa", "chala", "chalu", "chaalu", "kholo", "khol", "put", "keep", "turn", "use", "switch", "make");
    public static final List I = TK.m(new C1727Qp1(" don t ", " dont "), new C1727Qp1(" do not ", " dont "));
    public static final Set J = AbstractC7835uU1.h("bhai", "bhaiya", "bhaiyya", "bhaia", "ji", "jee", "sir", "madam", "mam", "maam", "di", "didi", "dada", "uncle", "ankal", "aunty", "aunti", "anti", "new", "old", "office", "home", "ghar", "work", "jio", "airtel", "vi", "bsnl", "mobile", "number", "no", "phone", "whatsapp", "business", "maya", "mr", "mrs", "dr", "wala", "wali", "vala", "vali");
    public static final List K = TK.m("voice", "vois", "voys", "awaaz", "aawaz", "awaz", "aawaaz", "aavaaj", "aavaj", "avaaj", "avaj", "awaj", "aawaj", "audio", "odio", "aadiyo", "audiyo", "record", "rikord", "recod", "bol ke", "bolke", "bol kar", "bolkar", "sunake", "suna ke", "sunaa ke", "whats", "wats", "vhats", "vats", "vaats", "note", " not ", "message", "mesej", "maisej", "mesaj", "msg", "bhej", "send", "sandesh");
    public static final List L = TK.m("mute", "myoot", "myut", "miut", "miyut", "miyoot", " mut ho", " mut kar", "mic band", "mik band", "maik band", "mike band", "mic ko band", "mik ko band", "maik ko band", "mic bandh", "maik bandh", " mic off", " mic of ", " maik of", " mik of");

    public static boolean a(String str) {
        List list = (List) v.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        for (String str2 : q) {
            int L2 = AbstractC1564Pa2.L(str, str2, 0, false, 6);
            while (L2 >= 0) {
                String obj = AbstractC1564Pa2.u0(str.substring(0, L2)).toString();
                if (!r.contains(AbstractC1564Pa2.j0(obj, ' ', obj))) {
                    return true;
                }
                L2 = AbstractC1564Pa2.L(str, str2, L2 + 1, false, 4);
            }
        }
        return false;
    }

    public static int b(char c2) {
        for (int i2 : d) {
            if (i2 <= c2 && c2 < i2 + 128) {
                return c2 - i2;
            }
        }
        return -1;
    }

    public static String c(String str) {
        String replace = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "sh", "s", false), "ph", "f", false), "ck", "k", false), "ee", "i", false), "oo", "u", false).replace('w', 'v').replace('z', 'j').replace('q', 'k');
        StringBuilder sb = new StringBuilder(replace.length());
        int length = replace.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = replace.charAt(i2);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt) {
                sb.append(charAt);
            }
        }
        if (sb.length() > 2 && sb.charAt(sb.length() - 1) == 'y') {
            sb.setCharAt(sb.length() - 1, 'i');
        }
        return sb.toString();
    }

    public static boolean d(String str, List list) {
        List d0 = AbstractC1564Pa2.d0(h(e(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!J.contains((String) next)) {
                arrayList2.add(next);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty() || list.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList(UK.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(c((String) it2.next()));
        }
        if (!arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                String c2 = c((String) it3.next());
                if (!arrayList3.isEmpty()) {
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        String str2 = (String) it4.next();
                        if (c2.length() != 0 && str2.length() != 0) {
                            if (c2.equals(str2)) {
                                return true;
                            }
                            if (c2.length() >= 4 && str2.length() >= 3) {
                                if (AbstractC2396Xa2.u(str2, c2, false) || c2.equals(str2)) {
                                    return true;
                                }
                                if (Math.abs(c2.length() - str2.length()) <= 1) {
                                    String str3 = c2.length() <= str2.length() ? c2 : str2;
                                    String str4 = c2.length() <= str2.length() ? str2 : c2;
                                    int i2 = 0;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (i2 < str3.length() && i3 < str4.length()) {
                                        if (str3.charAt(i2) != str4.charAt(i3)) {
                                            i4++;
                                            if (i4 > 1) {
                                                break;
                                            }
                                            if (str3.length() != str4.length()) {
                                                i3++;
                                            }
                                        }
                                        i2++;
                                        i3++;
                                    }
                                    if ((str3.length() - i2) + (str4.length() - i3) + i4 <= 1) {
                                        return true;
                                    }
                                }
                                String f2 = f(c2);
                                if (f2.length() >= 4 && f2.equals(f(str2))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            int b2 = b(charAt);
            if (b2 < 0) {
                sb.append(charAt);
            } else {
                Map map = a;
                String str2 = (String) map.get(Integer.valueOf(b2));
                Map map2 = c;
                if (str2 != null) {
                    sb.append(str2);
                    int i3 = i2 + 1;
                    if (i3 < length && b(str.charAt(i3)) == 60) {
                        i3 = i2 + 2;
                    }
                    int b3 = i3 < length ? b(str.charAt(i3)) : -1;
                    String str3 = (String) map2.get(Integer.valueOf(b3));
                    if (str3 != null) {
                        sb.append(str3);
                    } else if (b3 != 77) {
                        if (b3 >= 0 && (map.containsKey(Integer.valueOf(b3)) || b3 == 2 || b3 == 1)) {
                            sb.append('a');
                        }
                        i2 = i3;
                    }
                    i3++;
                    i2 = i3;
                } else {
                    String str4 = (String) b.get(Integer.valueOf(b2));
                    if (str4 == null) {
                        str4 = (String) map2.get(Integer.valueOf(b2));
                    }
                    if (str4 != null) {
                        sb.append(str4);
                    } else if (b2 == 2 || b2 == 1) {
                        sb.append('n');
                    } else if (b2 != 77 && b2 != 60) {
                        sb.append(charAt);
                    }
                }
            }
            i2++;
        }
        return sb.toString();
    }

    public static String f(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            int i4 = i3 + 1;
            if ((i3 == 0 || !AbstractC1564Pa2.y("aeiouy", charAt)) && (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt)) {
                sb.append(charAt);
            }
            i2++;
            i3 = i4;
        }
        return sb.toString();
    }

    public static int g(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return 3;
        }
        String h2 = h(e(obj));
        StringBuilder sb = new StringBuilder(" ");
        sb.append(h2);
        sb.append(" ");
        return a(sb.toString()) ? 1 : 2;
    }

    public static String h(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z2 = true;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(charAt)) {
                sb.append(charAt);
                z2 = false;
            } else if (!z2) {
                sb.append(' ');
                z2 = true;
            }
        }
        return AbstractC4244g8.l(sb);
    }

    public static int i(String str, List list) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (obj == null) {
            obj = "";
        }
        if (obj.length() == 0) {
            return 3;
        }
        String g2 = AbstractC1815Rl1.g(" ", h(e(obj)), " ");
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(g2, (String) it.next(), false)) {
                    return 1;
                }
            }
        }
        return 2;
    }
}
