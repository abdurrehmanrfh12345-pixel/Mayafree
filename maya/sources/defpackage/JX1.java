package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class JX1 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final C0021Ae2 o;
    public static final List p;
    public static final Map q;

    static {
        HX1 hx1 = HX1.WIFI;
        C1727Qp1 c1727Qp1 = new C1727Qp1("wifi", hx1);
        C1727Qp1 c1727Qp12 = new C1727Qp1("wi fi", hx1);
        C1727Qp1 c1727Qp13 = new C1727Qp1("wlan", hx1);
        C1727Qp1 c1727Qp14 = new C1727Qp1("vai fai", hx1);
        C1727Qp1 c1727Qp15 = new C1727Qp1("vaifai", hx1);
        C1727Qp1 c1727Qp16 = new C1727Qp1("vaee faee", hx1);
        C1727Qp1 c1727Qp17 = new C1727Qp1("vaeefaee", hx1);
        C1727Qp1 c1727Qp18 = new C1727Qp1("vaee fai", hx1);
        C1727Qp1 c1727Qp19 = new C1727Qp1("wai fai", hx1);
        C1727Qp1 c1727Qp110 = new C1727Qp1("waifai", hx1);
        C1727Qp1 c1727Qp111 = new C1727Qp1("oyaifai", hx1);
        C1727Qp1 c1727Qp112 = new C1727Qp1("oyai fai", hx1);
        HX1 hx12 = HX1.BLUETOOTH;
        C1727Qp1 c1727Qp113 = new C1727Qp1("bluetooth", hx12);
        C1727Qp1 c1727Qp114 = new C1727Qp1("blutooth", hx12);
        C1727Qp1 c1727Qp115 = new C1727Qp1("blue tooth", hx12);
        C1727Qp1 c1727Qp116 = new C1727Qp1("blootooth", hx12);
        C1727Qp1 c1727Qp117 = new C1727Qp1("blututh", hx12);
        C1727Qp1 c1727Qp118 = new C1727Qp1("bloo tooth", hx12);
        C1727Qp1 c1727Qp119 = new C1727Qp1("bluetuth", hx12);
        HX1 hx13 = HX1.MOBILE_DATA;
        C1727Qp1 c1727Qp120 = new C1727Qp1("mobile data", hx13);
        C1727Qp1 c1727Qp121 = new C1727Qp1("mobail data", hx13);
        C1727Qp1 c1727Qp122 = new C1727Qp1("mobail deta", hx13);
        C1727Qp1 c1727Qp123 = new C1727Qp1("mobile deta", hx13);
        C1727Qp1 c1727Qp124 = new C1727Qp1("data", hx13);
        C1727Qp1 c1727Qp125 = new C1727Qp1("deta", hx13);
        C1727Qp1 c1727Qp126 = new C1727Qp1("net", hx13);
        C1727Qp1 c1727Qp127 = new C1727Qp1("internet", hx13);
        C1727Qp1 c1727Qp128 = new C1727Qp1("intaranet", hx13);
        C1727Qp1 c1727Qp129 = new C1727Qp1("intarnet", hx13);
        HX1 hx14 = HX1.AIRPLANE;
        C1727Qp1 c1727Qp130 = new C1727Qp1("airplane", hx14);
        C1727Qp1 c1727Qp131 = new C1727Qp1("aeroplane", hx14);
        C1727Qp1 c1727Qp132 = new C1727Qp1("flight", hx14);
        C1727Qp1 c1727Qp133 = new C1727Qp1("flait", hx14);
        C1727Qp1 c1727Qp134 = new C1727Qp1("eroplen", hx14);
        C1727Qp1 c1727Qp135 = new C1727Qp1("eyaraplen", hx14);
        C1727Qp1 c1727Qp136 = new C1727Qp1("eyarplen", hx14);
        C1727Qp1 c1727Qp137 = new C1727Qp1("earoplen", hx14);
        C1727Qp1 c1727Qp138 = new C1727Qp1("hawai jahaz", hx14);
        C1727Qp1 c1727Qp139 = new C1727Qp1("havaee jahaj", hx14);
        C1727Qp1 c1727Qp140 = new C1727Qp1("biman mod", hx14);
        HX1 hx15 = HX1.LOCATION;
        C1727Qp1 c1727Qp141 = new C1727Qp1("location", hx15);
        C1727Qp1 c1727Qp142 = new C1727Qp1("gps", hx15);
        C1727Qp1 c1727Qp143 = new C1727Qp1("lokeshan", hx15);
        C1727Qp1 c1727Qp144 = new C1727Qp1("jeepeees", hx15);
        C1727Qp1 c1727Qp145 = new C1727Qp1("g p s", hx15);
        HX1 hx16 = HX1.NFC;
        C1727Qp1 c1727Qp146 = new C1727Qp1("nfc", hx16);
        C1727Qp1 c1727Qp147 = new C1727Qp1("enefasee", hx16);
        C1727Qp1 c1727Qp148 = new C1727Qp1("n f c", hx16);
        HX1 hx17 = HX1.HOTSPOT;
        C1727Qp1 c1727Qp149 = new C1727Qp1("hotspot", hx17);
        C1727Qp1 c1727Qp150 = new C1727Qp1("hot spot", hx17);
        C1727Qp1 c1727Qp151 = new C1727Qp1("hotaspot", hx17);
        C1727Qp1 c1727Qp152 = new C1727Qp1("hataspat", hx17);
        C1727Qp1 c1727Qp153 = new C1727Qp1("hotspat", hx17);
        C1727Qp1 c1727Qp154 = new C1727Qp1("hatspat", hx17);
        C1727Qp1 c1727Qp155 = new C1727Qp1("wifi hotspot", hx17);
        C1727Qp1 c1727Qp156 = new C1727Qp1("wi fi hotspot", hx17);
        C1727Qp1 c1727Qp157 = new C1727Qp1("wi fi hotaspot", hx17);
        C1727Qp1 c1727Qp158 = new C1727Qp1("wifi hotaspot", hx17);
        C1727Qp1 c1727Qp159 = new C1727Qp1("vaee faee hotaspot", hx17);
        C1727Qp1 c1727Qp160 = new C1727Qp1("vaeefaee hotaspot", hx17);
        HX1 hx18 = HX1.DARK_MODE;
        C1727Qp1 c1727Qp161 = new C1727Qp1("dark mode", hx18);
        C1727Qp1 c1727Qp162 = new C1727Qp1("dark mod", hx18);
        C1727Qp1 c1727Qp163 = new C1727Qp1("dark theme", hx18);
        C1727Qp1 c1727Qp164 = new C1727Qp1("dark theem", hx18);
        C1727Qp1 c1727Qp165 = new C1727Qp1("dark thim", hx18);
        C1727Qp1 c1727Qp166 = new C1727Qp1("night mode", hx18);
        C1727Qp1 c1727Qp167 = new C1727Qp1("nait mod", hx18);
        C1727Qp1 c1727Qp168 = new C1727Qp1("black mode", hx18);
        C1727Qp1 c1727Qp169 = new C1727Qp1("blaik mod", hx18);
        HX1 hx19 = HX1.AUTO_ROTATE;
        C1727Qp1 c1727Qp170 = new C1727Qp1("auto rotate", hx19);
        C1727Qp1 c1727Qp171 = new C1727Qp1("rotate", hx19);
        C1727Qp1 c1727Qp172 = new C1727Qp1("rotation", hx19);
        C1727Qp1 c1727Qp173 = new C1727Qp1("rotet", hx19);
        C1727Qp1 c1727Qp174 = new C1727Qp1("roteshan", hx19);
        HX1 hx110 = HX1.BATTERY_SAVER;
        C1727Qp1 c1727Qp175 = new C1727Qp1("battery saver", hx110);
        C1727Qp1 c1727Qp176 = new C1727Qp1("power saving", hx110);
        C1727Qp1 c1727Qp177 = new C1727Qp1("battery saving", hx110);
        C1727Qp1 c1727Qp178 = new C1727Qp1("power saver", hx110);
        C1727Qp1 c1727Qp179 = new C1727Qp1("baitaree sevar", hx110);
        C1727Qp1 c1727Qp180 = new C1727Qp1("battery sevar", hx110);
        C1727Qp1 c1727Qp181 = new C1727Qp1("baitaree saver", hx110);
        C1727Qp1 c1727Qp182 = new C1727Qp1("pavar seving", hx110);
        C1727Qp1 c1727Qp183 = new C1727Qp1("pavar sevar", hx110);
        C1727Qp1 c1727Qp184 = new C1727Qp1("baitaree seving", hx110);
        HX1 hx111 = HX1.DND;
        List<C1727Qp1> m2 = TK.m(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, c1727Qp19, c1727Qp110, c1727Qp111, c1727Qp112, c1727Qp113, c1727Qp114, c1727Qp115, c1727Qp116, c1727Qp117, c1727Qp118, c1727Qp119, c1727Qp120, c1727Qp121, c1727Qp122, c1727Qp123, c1727Qp124, c1727Qp125, c1727Qp126, c1727Qp127, c1727Qp128, c1727Qp129, c1727Qp130, c1727Qp131, c1727Qp132, c1727Qp133, c1727Qp134, c1727Qp135, c1727Qp136, c1727Qp137, c1727Qp138, c1727Qp139, c1727Qp140, c1727Qp141, c1727Qp142, c1727Qp143, c1727Qp144, c1727Qp145, c1727Qp146, c1727Qp147, c1727Qp148, c1727Qp149, c1727Qp150, c1727Qp151, c1727Qp152, c1727Qp153, c1727Qp154, c1727Qp155, c1727Qp156, c1727Qp157, c1727Qp158, c1727Qp159, c1727Qp160, c1727Qp161, c1727Qp162, c1727Qp163, c1727Qp164, c1727Qp165, c1727Qp166, c1727Qp167, c1727Qp168, c1727Qp169, c1727Qp170, c1727Qp171, c1727Qp172, c1727Qp173, c1727Qp174, c1727Qp175, c1727Qp176, c1727Qp177, c1727Qp178, c1727Qp179, c1727Qp180, c1727Qp181, c1727Qp182, c1727Qp183, c1727Qp184, new C1727Qp1("do not disturb", hx111), new C1727Qp1("dnd", hx111), new C1727Qp1("disturb", hx111), new C1727Qp1("distarb", hx111), new C1727Qp1("deeenadee", hx111), new C1727Qp1("d n d", hx111), new C1727Qp1("pareshan n karen", hx111), new C1727Qp1("pareshan na karen", hx111), new C1727Qp1("pareshan na karo", hx111));
        ArrayList arrayList = new ArrayList(UK.t(m2, 10));
        for (C1727Qp1 c1727Qp185 : m2) {
            arrayList.add(new C1727Qp1(AbstractC1564Pa2.d0((String) c1727Qp185.N, new char[]{' '}, 0, 6), (HX1) c1727Qp185.O));
        }
        a = SK.k0(arrayList, new C8403wl1(26));
        b = AbstractC7835uU1.h("bluetooth", "blootooth", "hotspot", "hotaspot");
        c = AbstractC7835uU1.h("torch", "flashlight", "torchlight", "flaishalait", "tarch");
        d = AbstractC7835uU1.h("saver", "roaming", "calling", "tethering", "history", "scanning", "usage", "limit", "warning", "sharing", "accuracy", "sync", "direct", "password", "paasavard", "pasavard");
        e = AbstractC7835uU1.h("on", "aun", "an", "chalu", "chaloo", "chaaloo", "shuru", "shuroo", "enable", "start");
        f = AbstractC7835uU1.h("off", "of", "af", "aaf", "band", "bandh", "bnd", "disable");
        g = AbstractC7835uU1.h("haan", "han", "ha", "haa", "hn", "yes", "ok", "okay", "theek", "thik", "bilkul", "sure", "pakka", "zaroor", "jaroor", "jarur", "hyan");
        h = AbstractC7835uU1.h("karo", "kardo", "karde", "kar", "kijiye", "keejie", "karie", "jaldi", "jaldee");
        i = AbstractC7835uU1.h("mat", "nahi", "nahin", "naheen", "nai", "no", "ruko", "rehne", "rahne", "rahane", "cancel", "not", "dont");
        j = AbstractC7835uU1.h("karo", "kardo", "karde", "kijiye", "keejie", "karie", "kariye", "karna", "karana", "karen", "rakho", "rakhna", "rakhana", "kardena", "kardijiye");
        k = AbstractC7835uU1.h("do", "de", "dena", "den", "dein", "dijiye", "deejie", "dijie", "dao", "din");
        l = AbstractC7835uU1.h("please", "plij", "pleej", "jaldi", "jaldee", "abhi", "abhee", "yaar", "yar", "bhai", "babu", "jaan", "maya", "jarvis", "friday", "venom");
        m = AbstractC7835uU1.h("ko", "ka", "ki", "bhi", "bhee", "to", "mode", "mod", "abhi", "abhee", "please", "zara", "jara", "ta", "ti");
        n = AbstractC7835uU1.h("karo", "kar", "do", "de", "kardo", "karde", "the", "my", "mera", "meri", "mere", "meraa", "apna", "phone", "ka", "ke", "ki", "turn", "switch", "please");
        o = new C0021Ae2(FL1.Z);
        p = TK.m("turned off", "turned on", "disabled", "enabled", "is off", "is on", "off", "on");
        q = CP0.f(new C1727Qp1((char) 2392, (char) 2325), new C1727Qp1((char) 2393, (char) 2326), new C1727Qp1((char) 2394, (char) 2327), new C1727Qp1((char) 2395, (char) 2332), new C1727Qp1((char) 2396, (char) 2337), new C1727Qp1((char) 2397, (char) 2338), new C1727Qp1((char) 2398, (char) 2347), new C1727Qp1((char) 2399, (char) 2351), new C1727Qp1((char) 2524, (char) 2465), new C1727Qp1((char) 2525, (char) 2466), new C1727Qp1((char) 2527, (char) 2479));
    }

    public static ArrayList a(ArrayList arrayList) {
        Object obj;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        while (i2 < arrayList.size()) {
            Iterator it = a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (c(i2, arrayList, (List) ((C1727Qp1) obj).N)) {
                    break;
                }
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
            if (c1727Qp1 == null) {
                i2++;
            } else {
                List list = (List) c1727Qp1.N;
                arrayList2.add(new C1727Qp1(BU2.v(i2, list.size() + i2), c1727Qp1.O));
                i2 += list.size();
            }
        }
        return arrayList2;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = lowerCase.charAt(i2);
            int type = Character.getType(charAt);
            boolean z = type == 6 || type == 8;
            Character ch = (Character) q.get(Character.valueOf(charAt));
            if (ch != null) {
                charAt = ch.charValue();
            }
            if (charAt != 2364 && charAt != 2492 && (Character.isLetterOrDigit(charAt) || z)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static boolean c(int i2, ArrayList arrayList, List list) {
        if (list.size() + i2 > arrayList.size()) {
            return false;
        }
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            String str = (String) list.get(i3);
            String str2 = (String) arrayList.get(i2 + i3);
            boolean z = i3 == TK.l(list);
            if (!TX2.b(str2, str) && ((!z || str.length() < 5 || !AbstractC2396Xa2.u(str2, str, false)) && (list.size() != 1 || !b.contains(str) || !AbstractC2396Xa2.m(str2, str, false)))) {
                return false;
            }
            i3++;
        }
        return true;
    }

    public static int d(String str, HX1 hx1) {
        List list;
        String str2;
        if (str == null) {
            str = "";
        }
        int length = str.length();
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char charAt = str.charAt(i2);
            if (charAt == ',' || charAt == '\n' || charAt == '.' || charAt == ':' || charAt == ';' || charAt == '|' || charAt == 2404) {
                break;
            }
            i2++;
        }
        str = str.substring(0, i2);
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0 || (list = (List) ((Map) o.getValue()).get(hx1)) == null) {
            return -1;
        }
        int indexOf = list.indexOf(b(obj));
        if (indexOf >= 0) {
            return indexOf;
        }
        String lowerCase = obj.toLowerCase(Locale.ROOT);
        Iterator it = p.iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = obj;
                break;
            }
            if (AbstractC2396Xa2.m(lowerCase, " " + ((String) it.next()), false)) {
                str2 = obj.substring(0, (obj.length() - r4.length()) - 1);
                break;
            }
        }
        if (str2.length() == obj.length()) {
            return -1;
        }
        return list.indexOf(b(str2));
    }

    public static HX1 e(String str) {
        ArrayList f2 = f(str);
        if (f2.isEmpty()) {
            return null;
        }
        for (C1727Qp1 c1727Qp1 : a) {
            List list = (List) c1727Qp1.N;
            HX1 hx1 = (HX1) c1727Qp1.O;
            int size = f2.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (c(i2, f2, list)) {
                    if (hx1 != HX1.BATTERY_SAVER && !f2.isEmpty()) {
                        Iterator it = f2.iterator();
                        while (it.hasNext()) {
                            if (d.contains((String) it.next())) {
                                return null;
                            }
                        }
                    }
                    return hx1;
                }
            }
        }
        return null;
    }

    public static ArrayList f(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            Character ch = (Character) q.get(Character.valueOf(charAt));
            if (ch != null) {
                charAt = ch.charValue();
            }
            sb.append(charAt);
        }
        List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(sb.toString())), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        if (defpackage.SK.D(defpackage.JX1.i, r4) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0107, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        r4 = r5.N;
        r5 = r4 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e5, code lost:
    
        if (r5 < 0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ea, code lost:
    
        if ((r4 - r5) > 4) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ec, code lost:
    
        r6 = (java.lang.String) r13.get(r5);
        r7 = r10.contains(r6);
        r11 = defpackage.JX1.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f8, code lost:
    
        if (r7 != false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fe, code lost:
    
        if (r9.contains(r6) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0105, code lost:
    
        if (r11.contains(r6) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0109, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010c, code lost:
    
        r6 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x010e, code lost:
    
        if (r6 < 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0118, code lost:
    
        if (r8.contains(r13.get(r6)) == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011a, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0125, code lost:
    
        if (r1.contains(java.lang.Integer.valueOf(r6)) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0128, code lost:
    
        r4 = r13.subList(r5 + 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0130, code lost:
    
        if ((r4 instanceof java.util.Collection) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0136, code lost:
    
        if (r4.isEmpty() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0150, code lost:
    
        r4 = java.lang.Boolean.valueOf(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0139, code lost:
    
        r4 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0141, code lost:
    
        if (r4.hasNext() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x014d, code lost:
    
        if (r11.contains((java.lang.String) r4.next()) != false) goto L113;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean g(String str, HX1 hx1) {
        Boolean valueOf;
        boolean contains;
        ArrayList f2 = f(str);
        ArrayList a2 = a(f2);
        ArrayList arrayList = new ArrayList(UK.t(a2, 10));
        Iterator it = a2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C9204zy0) ((C1727Qp1) it.next()).N).O));
        }
        Set t0 = SK.t0(arrayList);
        Iterator it2 = a2.iterator();
        Boolean bool = null;
        while (it2.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it2.next();
            C9204zy0 c9204zy0 = (C9204zy0) c1727Qp1.N;
            if (((HX1) c1727Qp1.O) == hx1) {
                int i2 = c9204zy0.O + 1;
                int i3 = 0;
                while (true) {
                    int size = f2.size();
                    Set set = m;
                    Set set2 = f;
                    Set set3 = e;
                    if (i2 >= size || i3 > 2) {
                        break;
                    }
                    String str2 = (String) f2.get(i2);
                    contains = set3.contains(str2);
                    if (contains || set2.contains(str2)) {
                        break;
                    }
                    if (!set.contains(str2)) {
                        i3++;
                    }
                    i2++;
                }
                String str3 = (String) SK.N(i2 + 1, f2);
                if (str3 != null) {
                    String str4 = (String) SK.N(i2 + 2, f2);
                    if (!j.contains(str3)) {
                        boolean equals = str3.equals("kar");
                        Set set4 = l;
                        if (!equals) {
                        }
                    }
                    if (valueOf == null) {
                        continue;
                    } else {
                        if (bool != null && !bool.equals(valueOf)) {
                            return null;
                        }
                        bool = valueOf;
                    }
                }
                valueOf = Boolean.valueOf(contains);
                if (valueOf == null) {
                }
            }
        }
        return bool;
    }
}
