package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: Im2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0885Im2 {
    public static final Set a = AbstractC7835uU1.h("find_tool", "run_tool", "go_to_sleep");
    public static final Set b = AbstractC7835uU1.h("call", "calls", "result", "results", "response");
    public static final Set c = AbstractC7835uU1.h("tool", "tools", "function", "functions", "brief", "api", "nudge", "toolcall", "json", "schema", "parameter", "parameters", "argument", "arguments");
    public static final Set d = AbstractC7835uU1.h("is", "wants", "wanted", "said", "says", "asked", "asks", "has", "seems", "just", "needs", "isn't", "doesn't");
    public static final Set e = AbstractC7835uU1.h("leaving", "going", "asking", "saying", "done", "gone", "trying", "looking");
    public static final List f = TK.m(TK.m("i", "am", "going", "to"), TK.m("i'm", "going", "to"), TK.m("i", "need", "to"), TK.m("i", "have", "to"), TK.m("i'd", "better"), TK.m("i'm", "gonna"), TK.m("i", "will"), TK.m("i", "should"), TK.m("i", "must"), TK.m("let", "me"), Collections.singletonList("i'll"));
    public static final Set g = AbstractC7835uU1.h("check", "verify", "use", "run", "invoke", "trigger", "fetch", "query", "search", "look", "grab", "pull", "read", "open", "execute", "find");
    public static final Set h = AbstractC7835uU1.h("you", "u", "on", "in", "up");
    public static final Set i = AbstractC7835uU1.h("the", "a", "an", "is", "are", "was", "were", "be", "been", "am", "i", "i'm", "i'll", "i've", "i'd", "you", "your", "you're", "it", "it's", "this", "that", "to", "of", "for", "with", "and", "or", "but", "let", "me", "my", "will", "would", "should", "can", "could", "need", "have", "has", "does", "did", "not", "don't", "can't", "now", "first", "then", "he", "she", "he's", "she's", "they", "we", "what", "how", "why", "when", "where", "on", "in", "at", "from", "just", "going", "gonna", "want", "wants", "get", "user", "so");
    public static final Set j = AbstractC7835uU1.h("hai", "hain", "hu", "hoon", "hun", "ho", "hoga", "hogi", "hoge", "tha", "thi", "raha", "rahi", "rahe", "rha", "rhi", "gaya", "gayi", "gaye", "diya", "liya", "kiya", "kiye", "kar", "karo", "karti", "karta", "karte", "karna", "karni", "karungi", "karunga", "karenge", "kardo", "kardi", "kya", "kyu", "kyun", "kyon", "nahi", "nahin", "nhi", "mat", "ka", "ki", "ke", "ko", "se", "mein", "mujhe", "mujhse", "mera", "meri", "mere", "tum", "tu", "tumhe", "tumhara", "tumhari", "tumse", "tujhe", "tera", "teri", "aap", "aapka", "aapki", "aapko", "hame", "humko", "humein", "abhi", "bas", "chalo", "chal", "accha", "acha", "achha", "achcha", "theek", "thik", "jaan", "yaar", "ek", "bhi", "toh", "phir", "kal", "aaj", "baat", "bolo", "bol", "bola", "boli", "bata", "batao", "bataya", "dekho", "dekh", "dekha", "dekhti", "dekhta", "suno", "jao", "ja", "jaa", "jaana", "wala", "wali", "wale", "kuch", "kaise", "kaisa", "kaisi", "kab", "kahan", "kaha", "kidhar", "idhar", "udhar", "yahan", "wahan", "haan", "arre", "arey", "arrey", "bilkul", "zaroor", "pakka", "sach", "sahi", "galat", "matlab", "lekin", "aur", "jab", "agar", "kyunki", "isliye", "waise", "vaise", "sab", "koi", "kisi", "kaun", "kitna", "kitni", "hota", "hoti", "hote", "apna", "apni", "apne", "bahut", "bohot", "thoda", "thodi", "jaldi", "pehle", "baad", "khol", "kholti", "kholta", "khul", "chahiye", "chahte", "chahti", "milte", "milenge", "pyaar", "pyar", "dil", "neend", "zara", "ruko", "ruk", "na", "ji", "ab", "par", "wo", "woh", "ye", "yeh", "isko", "usko", "iska", "uska", "kaam", "dhyan", "rakhna", "khana", "sona", "aana", "aaja", "aao", "beta", "babu", "jaanu", "samjha", "samjhi", "pe", "laga", "lagao", "lagado", "lagati", "lagaun", "baje", "wahi", "yahi", "kitne", "uthna", "chhe", "uth");

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a(String str) {
        int i2 = 0;
        while (true) {
            if (i2 >= str.length()) {
                ArrayList d2 = d(str);
                if (d2.isEmpty()) {
                    return false;
                }
                Iterator it = d2.iterator();
                while (it.hasNext()) {
                    if (j.contains((String) it.next())) {
                    }
                }
                return false;
            }
            char charAt = str.charAt(i2);
            if (2304 <= charAt && charAt < 3584) {
                break;
            }
            i2++;
        }
    }

    public static boolean b(String str, ArrayList arrayList) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (2304 <= charAt && charAt < 3584) {
                return false;
            }
        }
        if (arrayList.size() < 3) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (j.contains((String) it.next())) {
                    return false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (i.contains((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static int c(int i2, CharSequence charSequence) {
        while (i2 < charSequence.length() && AbstractC5857mZ2.c(charSequence.charAt(i2))) {
            i2++;
        }
        return i2;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            char lowerCase = (charAt == 8217 || charAt == 8216) ? '\'' : Character.toLowerCase(charAt);
            if (('a' > lowerCase || lowerCase >= '{') && (('0' > lowerCase || lowerCase >= ':') && lowerCase != '_' && (lowerCase != '\'' || sb.length() <= 0))) {
                e(sb, arrayList);
            } else {
                sb.append(lowerCase);
            }
        }
        e(sb, arrayList);
        return arrayList;
    }

    public static final void e(StringBuilder sb, ArrayList arrayList) {
        if (sb.length() > 0) {
            String t0 = AbstractC1564Pa2.t0(sb.toString(), '\'');
            if (t0.length() > 0) {
                arrayList.add(t0);
            }
            sb.setLength(0);
        }
    }
}
