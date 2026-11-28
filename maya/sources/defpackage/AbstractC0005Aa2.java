package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Aa2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0005Aa2 {
    public static final Set a = AbstractC7835uU1.h("maya", "mayaa", "maaya", "mia", "status", "post", "posts", "share", "upload", "lagao", "lagade", "lagado", "lagana", "lagani", "lagaye", "lagaiye", "lagaa", "daal", "daalo", "daldo", "daaldo", "daalna", "dalna", "daale", "dale", "daalde", "dalde", "karo", "kardo", "karde", "kar", "banao", "banade", "banado", "banana", "bnao", "please", "plz", "pls", "yaar", "yar", "jaldi", "abhi", "zara", "jara", "thoda", "bhai", "babu", "jaan", "boss", "mere", "mera", "meri", "liye", "apna", "hai", "hain", "hey", "hello", "okay", "haan", "acha", "chalo", "phir", "fir", "bhi", "waala", "waali", "one", "put", "add", "make", "create", "new", "naya", "nayi", "pic", "text", "line", "likh", "likho", "likhke", "likhkar", "per", "mein", "main", "profile", "account", "page", "feed", "reel", "dono", "teeno", "tino", "teenon", "sab", "sabhi", "sabpe", "jagah", "har", "all", "everywhere", "app", "apps", "meta", "tum", "tumhe", "mujhe", "kya", "koi", "kuchh", "wahan", "yahan", "usme", "isme", "ismein", "usmein", "try", "dobara", "again", "wahi", "vahi", "same", "rakho", "rakh", "chahiye", "kijiye", "karna", "karni", "dena", "dedo", "dijiye", "jee", "apne", "apni", "taraf", "tarf", "khud", "badhiya", "sundar", "mast", "nice", "good", "best", "pyara", "pyaara", "achhi", "acchi", "aisa", "waisa", "kuchh", "wali");
    public static final Set b = AbstractC7835uU1.h("माया", "स्टोरी", "स्टेटस", "लगा", "लगाओ", "लगादो", "लगादे", "डाल", "डालो", "डालदो", "करो", "करदो", "बनाओ", "बना", "में", "यार", "जल्दी", "अभी", "पोस्ट", "वाला", "वाली", "मेरा", "मेरी", "मेरे", "लिए", "प्लीज", "प्लीज़", "कुछ", "फिर", "दोबारा", "ट्राई", "हैं");
    public static final List c = TK.m("कुछ भी", "कोई भी");
    public static final List d = TK.m("अपने बारे", "तुम्हारे बारे", "खुद के बारे");
    public static final Set e = AbstractC7835uU1.h("teeno", "tino", "teenon", "sab", "sabhi", "sabpe", "all", "everywhere");
    public static final List f = TK.m("kuch bhi", "kuchh bhi", "kuchbhi", "koi bhi", "anything", "apni marzi", "tumhari marzi", "jo tumhe", "jo achha lage", "jo accha lage", "jo mann kare", "khud socho", "tum socho");
    public static final List g = TK.m("apne baare", "apne bare", "apne barey", "tumhare baare", "tumhare bare", "khud ke baare", "khud ke bare", "about you", "yourself", "apne upar", "tumhare upar", "apni baat");
    public static final Set h = AbstractC7835uU1.h("story", "status", "stori", "post", "facebook", "instagram", "insta", "whatsapp", "image", "photo", "poster", "quote", "quotes", "wala", "wali", "baare", "bare", "about", "daalo", "dalo", "lagao", "laga", "banao", "bana", "achha", "accha", "kuch", "ek", "the", "and", "for", "aur", "par", "pe", "ki", "ka", "ke");
    public static final Set i = AbstractC7835uU1.h("image", "images", "photo", "photos", "picture", "pic", "tasveer", "tasvir", "poster", "chatgpt", "real", "generate", "generated");
    public static final List j = TK.m("फोटो", "तस्वीर", "इमेज");

    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        if (r0.isEmpty() == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r2 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a5, code lost:
    
        if (r2.hasNext() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a7, code lost:
    
        r4 = (java.lang.String) r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b3, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r4, "insta", false) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bb, code lost:
    
        if (r4.equals("ig") == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c4, code lost:
    
        r1.add(defpackage.EnumC8860ya2.O);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cd, code lost:
    
        if (r0.isEmpty() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d0, code lost:
    
        r2 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d8, code lost:
    
        if (r2.hasNext() == false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00da, code lost:
    
        r4 = (java.lang.String) r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e6, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r4, "whatsapp", false) != false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ee, code lost:
    
        if (r4.equals("wa") != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f6, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r4, "watsapp", false) != false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fe, code lost:
    
        if (r4.equals("whats") == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0107, code lost:
    
        r1.add(defpackage.EnumC8860ya2.P);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0110, code lost:
    
        if (r0.isEmpty() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0113, code lost:
    
        r9 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011b, code lost:
    
        if (r9.hasNext() == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x011d, code lost:
    
        r0 = (java.lang.String) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0129, code lost:
    
        if (defpackage.TX2.b(r0, "dono") != false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0131, code lost:
    
        if (defpackage.TX2.b(r0, "both") == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0138, code lost:
    
        if (r1.size() >= 2) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013a, code lost:
    
        r1.add(defpackage.EnumC8860ya2.N);
        r1.add(defpackage.EnumC8860ya2.O);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0144, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0105, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r9, "व्हाट्स", false) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00c2, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r9, "इंस्टा", false) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x008f, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r9, "फेसबुक", false) != false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Set a(String str) {
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : null;
        if (lowerCase == null) {
            lowerCase = "";
        }
        ArrayList b2 = b(lowerCase);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!b2.isEmpty()) {
            Iterator it = b2.iterator();
            while (it.hasNext()) {
                if (e.contains((String) it.next())) {
                    break;
                }
            }
        }
        if (!AbstractC1564Pa2.x(lowerCase, "har jagah", false) && (!AbstractC1564Pa2.x(lowerCase, "फेसबुक", false) || !AbstractC1564Pa2.x(lowerCase, "इंस्टा", false) || !AbstractC1564Pa2.x(lowerCase, "व्हाट्स", false))) {
            if (!b2.isEmpty()) {
                Iterator it2 = b2.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (TX2.b(str2, "facebook") || TX2.b(str2, "fb") || TX2.b(str2, "face")) {
                        break;
                    }
                }
            }
        }
        return SK.t0(EnumC8860ya2.R);
    }

    public static ArrayList b(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' ', ',', '.', '!', '?', '\n', '-', '/', ':', 2404}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList c(String str) {
        ArrayList b2 = b(str);
        ArrayList arrayList = new ArrayList(UK.t(b2, 10));
        Iterator it = b2.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1564Pa2.t0((String) it.next(), '\"', '\'', 8217, '(', ')'));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }
}
