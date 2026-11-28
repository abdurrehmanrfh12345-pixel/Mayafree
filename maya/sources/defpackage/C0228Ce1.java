package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: Ce1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0228Ce1 {
    public static final C0228Ce1 a = new Object();
    public static final Set b = AbstractC7835uU1.h("naam", "nam", "name", "nem", "neim", "naama", "naame");
    public static final Set c = AbstractC7835uU1.h("tumhara", "tumhaara", "tumhari", "tumharee", "tumhare", "tera", "teri", "teree", "tere", "aapka", "aapaka", "aapki", "aapakee", "aapke", "aapake", "tumara", "tumaara", "your", "uska", "iska", "unka", "unki", "uski", "iski", "inka", "inki", "jiska", "kiska", "his", "her", "their", "its", "maya");
    public static final Set d = AbstractC7835uU1.h("ka", "ki", "ke", "kaa", "kee");
    public static final Set e = AbstractC7835uU1.h("mera", "meri", "mere", "my", "hamara", "hamari");
    public static final Set f = AbstractC7835uU1.h("kya", "bata", "batao", "bataiye", "batana", "bol", "bolo", "pata", "puch", "puchna", "jaan", "jaanna", "kaun", "kon", "what", "tell");
    public static final Set g = AbstractC7835uU1.h("kya", "kaise", "kis", "what", "how");
    public static final Set h = AbstractC7835uU1.h("hoon", "hu", "hun", "hon", "hoo");
    public static final Set i = AbstractC7835uU1.h("raha", "rahi", "rha", "rhi", "rahaa", "rahee");
    public static final Set j = AbstractC7835uU1.h("main", "mai", "tum", "aap", "tumse", "aapse", "ab", "abhi", "yahan", "yaha", "wahan", "ghar", "bahut", "bhi", "nahi", "nahin", "theek", "thik", "busy", "free", "fine", "good", "ok", "okay", "ready", "sorry", "sure", "here", "back", "tired", "happy", "bilkul", "sach", "kya", "kaun", "kon", "ye", "yeh", "wo", "woh", "jo", "so", "sleepy", "the", "a", "not", "just", "bol", "raha", "rahi", "rha", "rhi", "kar", "kuch", "hai");
    public static final Set k = AbstractC7835uU1.h("ko", "se", "ne", "ka", "ki", "ke", "pe", "par", "tak", "wala", "wali", "wale", "vala", "vali", "vale");
    public static final Set l = AbstractC7835uU1.h("ji", "jee", "bhai", "bhaiya", "bhaiyya", "didi", "di", "sir", "madam", "mam", "maam");
    public static final Set m = AbstractC7835uU1.h("call", "message", "msg", "text", "tell", "ask", "phone", "whatsapp", "dial", "ping", "mail", "email", "with", "about", "for", "from", "of");
    public static final Set n = AbstractC7835uU1.h("mr", "mrs", "dr", "sir", "madam", "mam", "maam", "bhai", "bhaiya", "bhaiyya", "ji", "jee", "didi", "di");

    public static boolean a(long j2, long j3, long j4, long j5, boolean z) {
        if (j2 - j3 >= j5) {
            return false;
        }
        return !z || j4 <= 0 || j4 < j3 || j2 - j4 < 700;
    }

    public static ArrayList b(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC5749m82.h(AbstractC5749m82.e(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
