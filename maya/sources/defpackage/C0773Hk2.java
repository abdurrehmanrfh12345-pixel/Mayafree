package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Hk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0773Hk2 {
    public static final C6534pH1 a = new C6534pH1("[^\\p{L}\\p{M}\\p{N}]+");
    public static final Set b = AbstractC7835uU1.h("user", "boss", "owner", "malik", "main", "mai", "mujhe", "mujhko", "mera", "meri", "mere", "maine", "mujhse", "i", "my", "mine", "myself");
    public static final Set c = AbstractC7835uU1.h("the", "and", "for", "was", "are", "you", "your", "with", "that", "this", "have", "has", "had", "what", "when", "where", "who", "how", "why", "did", "does", "not", "but", "his", "her", "its", "our", "their", "from", "about", "into", "than", "then", "there", "here", "all", "any", "can", "will", "would", "should", "could", "been", "being", "is", "a", "an", "of", "to", "in", "on", "at", "by", "it", "be", "hai", "hain", "tha", "thi", "the", "hoon", "ho", "hu", "hun", "kya", "kaun", "kab", "kaha", "kahan", "kaise", "kyu", "kyun", "tera", "teri", "tere", "uska", "uski", "uske", "unka", "unki", "unke", "apna", "apni", "apne", "aap", "tum", "hum", "yeh", "ye", "woh", "wo", "koi", "kuch", "sab", "aur", "par", "bhi", "toh", "to", "se", "ka", "ki", "ke", "ko", "me", "pe", "ne", "hi", "na", "nahi", "haan", "raha", "rahi", "rahe", "kar", "karo", "karna", "gaya", "gayi", "wala", "wali", "wale", "bata", "batao", "yaad", "rakho", "rakhna", "bahut", "bhut", "ek", "jo", "jab", "tab", "abhi", "ab", "isi", "is", "us", "liye", "lie", "tak", "mein", "hu", "h");
    public static final C7314sP0 d;

    static {
        C7314sP0 c7314sP0 = new C7314sP0();
        a(c7314sP0, "birthday", "bday", "janamdin", "janmdin", "jnmdin", "janamdivas", "dob", "birthdate", "janmdivas");
        a(c7314sP0, "song", "gaana", "gana", "geet", "gaane", "gaano", "songs");
        a(c7314sP0, "salary", "tankhwah", "tankhwa", "tankha", "sallary", "pagar", "ctc", "package");
        a(c7314sP0, "city", "shehar", "sheher", "sahar", "town");
        a(c7314sP0, "job", "naukri", "nokri", "naukari", "employment");
        a(c7314sP0, "phone", "mobile", "number", "nambar", "contact");
        a(c7314sP0, "email", "mail", "gmail", "emailid");
        a(c7314sP0, "favourite", "favorite", "fav", "favourit", "pasandida", "fevrit");
        a(c7314sP0, "resume", "cv", "biodata");
        a(c7314sP0, "experience", "exp", "anubhav", "tajurba");
        a(c7314sP0, "company", "kampani", "firm", "employer");
        a(c7314sP0, "wife", "biwi", "patni");
        a(c7314sP0, "husband", "pati");
        a(c7314sP0, "mother", "mom", "mummy", "maa", "ammi", "mata", "mummi");
        a(c7314sP0, "father", "dad", "papa", "pita", "abbu", "pitaji");
        a(c7314sP0, "brother", "bhaiya", "bhai");
        a(c7314sP0, "sister", "behen", "bahan", "didi", "behan");
        a(c7314sP0, "friend", "dost", "yaar", "friends");
        a(c7314sP0, "home", "ghar");
        a(c7314sP0, "gym", "kasrat", "workout", "exercise");
        a(c7314sP0, "education", "padhai", "qualification", "degree");
        a(c7314sP0, "name", "naam");
        a(c7314sP0, "skill", "skills", "hunar");
        d = c7314sP0.b();
    }

    public static final void a(C7314sP0 c7314sP0, String str, String... strArr) {
        c7314sP0.put(str, str);
        for (String str2 : strArr) {
            c7314sP0.put(str2, str);
        }
    }

    public static String b(String str) {
        C7314sP0 c7314sP0 = d;
        String str2 = (String) c7314sP0.get(str);
        if (str2 != null) {
            return str2;
        }
        String e = e(str);
        String str3 = (String) c7314sP0.get(e);
        return str3 == null ? e : str3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        if (r7.length() < r8.length()) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() < 4 || str2.length() < 4) {
            return false;
        }
        if (AbstractC2396Xa2.u(str, str2, false) || AbstractC2396Xa2.u(str2, str, false)) {
            return true;
        }
        if (Math.abs(str.length() - str2.length()) > 1) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < str.length() && i2 < str2.length()) {
            if (str.charAt(i) != str2.charAt(i2)) {
                i3++;
                if (i3 > 1) {
                    return false;
                }
                if (str.length() > str2.length()) {
                    i++;
                }
            }
            i++;
            i2++;
        }
        return ((str2.length() - i2) + (str.length() - i)) + i3 <= 1;
    }

    public static ArrayList d(String str, Set set) {
        ArrayList f = f(str, set);
        ArrayList arrayList = new ArrayList();
        Iterator it = f.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!TX2.b((String) next, "user")) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static String e(String str) {
        int i;
        if (str.length() != 0) {
            for (0; i < str.length(); i + 1) {
                char charAt = str.charAt(i);
                i = (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) ? i + 1 : 0;
            }
            String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "ph", "f", false), "w", "v", false), "z", "j", false), "ee", "i", false), "oo", "u", false), "aa", "a", false);
            StringBuilder sb = new StringBuilder(s.length());
            int length = s.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt2 = s.charAt(i2);
                if (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt2) {
                    sb.append(charAt2);
                }
            }
            return sb.toString();
        }
        return str;
    }

    public static ArrayList f(String str, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = h(str).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (b.contains(str2) || set.contains(str2)) {
                arrayList.add("user");
            } else if (!c.contains(str2) && str2.length() >= 2) {
                arrayList.add(b(str2));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0035, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double g(Collection collection, Collection collection2) {
        int i;
        Set t0 = SK.t0(collection);
        Set t02 = SK.t0(collection2);
        if (t0.isEmpty() || t02.isEmpty()) {
            return 0.0d;
        }
        Set<String> set = t0;
        boolean z = set instanceof Collection;
        int i2 = 0;
        if (z && set.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (String str : set) {
                Set set2 = t02;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator it = set2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (c(str, (String) it.next())) {
                            i++;
                            if (i < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        Set<String> set3 = t02;
        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
            for (String str2 : set3) {
                if (!z || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (c(str2, (String) it2.next())) {
                            i2++;
                            if (i2 < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                }
            }
        }
        double d2 = (i + i2) / 2.0d;
        double size = (t02.size() + t0.size()) - d2;
        if (size <= 0.0d) {
            return 0.0d;
        }
        return d2 / size;
    }

    public static ArrayList h(String str) {
        List h = a.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : h) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
