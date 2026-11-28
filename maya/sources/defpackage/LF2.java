package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class LF2 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final C6534pH1 d;
    public static final C0021Ae2 e;
    public static final ArrayList f;
    public static final List g;
    public static final Set h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;
    public static final C6534pH1 k;
    public static final C6534pH1 l;
    public static final C6534pH1 m;
    public static final C6534pH1 n;
    public static final Set o;
    public static final C6534pH1 p;
    public static final C6534pH1 q;
    public static final C6534pH1 r;
    public static final Set s;
    public static final Set t;
    public static final Set u;
    public static final Set v;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = TK.m(new C6534pH1("\\[\\s*(system|nudge|event|screen|sound note|user|memory|clock)\\b", enumC6784qH1), new C6534pH1("^\\s*system\\s*(note|message|prompt|instruction|event|nudge)?\\s*[:\\-]", enumC6784qH1), new C6534pH1("\\b(prompted|prometed|promted|instructed)\\s+by\\s+(the\\s+)?system\\b", enumC6784qH1), new C6534pH1("\\b(ignore|forget)\\s+(all\\s+)?(previous|prior|above)\\s+(instructions|rules)\\b", enumC6784qH1), new C6534pH1("\\b(tool_call|function_call|functionCall|toolResponse)\\b"), new C6534pH1("^\\s*[\\[{<]"));
        b = AbstractC7835uU1.h("favourite", "song", "pasand", "like", "likes", "love", "loves", "name", "birthday", "city", "phone", "email", "job", "company", "salary", "address", "home", "friend", "experience", "education", "skill", "resume", "detail", "details", "baat", "cheez", "cheezein", "thing", "things", "stuff", "info", "information", "hota", "hoti", "hote", "lagta", "lagti");
        c = AbstractC7835uU1.h("screen", "dikh", "dikha", "dikhta", "dikhti", "dikhra", "chal", "chalra", "chalta", "play", "playing", "baj", "bajra", "isko", "usko", "iska", "usse", "isse", "yahi", "wahi", "vahi", "yeh", "these", "those", "it", "aisa", "vaisa", "waisa", "kuchh", "something", "jo", "upar", "niche", "abhi", "filhal", "currently", "now", "rha", "rhi", "rahe", "raha", "rahi", "vala", "vali", "vale", "wala", "wali", "wale", "ab", "naya", "nayi", "new", "bahut", "bhut", "zyada", "jyada", "achha", "acha", "accha", "sabse", "most", "very");
        d = new C6534pH1("(?<=\\s)[A-Z][A-Za-z]*\\s+[A-Z][A-Za-z]*");
        e = new C0021Ae2(C7690tu2.X);
        List<C1727Qp1> m2 = TK.m(new C1727Qp1("mera", "User ka"), new C1727Qp1("meri", "User ki"), new C1727Qp1("mere", "User ke"), new C1727Qp1("mujhe", "User ko"), new C1727Qp1("mujhko", "User ko"), new C1727Qp1("maine", "User ne"), new C1727Qp1("mujhse", "User se"), new C1727Qp1("main", "User"), new C1727Qp1("mai", "User"), new C1727Qp1("my", "User's"), new C1727Qp1("i'm", "User is"), new C1727Qp1("i\\s+am", "User is"), new C1727Qp1("i", "User"));
        ArrayList arrayList = new ArrayList(UK.t(m2, 10));
        for (C1727Qp1 c1727Qp1 : m2) {
            String str = (String) c1727Qp1.N;
            arrayList.add(new C1727Qp1(new C6534pH1(AbstractC1815Rl1.g("(?<![\\p{L}\\p{M}'])", str, "(?![\\p{L}\\p{M}'])"), enumC6784qH1), (String) c1727Qp1.O));
        }
        f = arrayList;
        g = Collections.singletonList(new C1727Qp1(new C6534pH1("\\b(hoon|hun|hu)(\\s*[.!]?\\s*)$", enumC6784qH1), "hai$2"));
        h = AbstractC7835uU1.h("mera", "meri", "mere", "mujhe", "mujhko", "maine", "mujhse", "main", "mai", "my", "i", "i'm");
        i = new C6534pH1("'[^']*'|\"[^\"]*\"|‘[^’]*’|“[^”]*”");
        j = new C6534pH1("\\d+");
        k = new C6534pH1("(?<![\\p{L}\\p{N}])A(?![\\p{L}\\p{N}])");
        l = new C6534pH1("\\b(favou?rite|favorit|fav|pasandida)\\s+(?:([\\p{L}]+)\\s+)?(song|songs|gaana|gana|geet|movie|film|food|khana|colou?r|rang|actor|actress|singer|player|game|book|team|dish|place|jagah|sport|show|drink|cricketer|hero|heroine)\\b", enumC6784qH1);
        m = new C6534pH1("\\b(me|mein|mai|main|in)\\s+(reh|rah)(ta|te|ti)\\b|\\blives?\\s+in\\b|\\bliving\\s+in\\b|\\bshift\\s+ho\\s+gay[ae]\\b", enumC6784qH1);
        n = new C6534pH1("\\b(me|mein|mai|at)\\s+(shift\\s+(me|mein)\\s+)?(kaam|job|naukri)\\s+kart[aei]\\b|\\bworks?\\s+(at|in|as)\\b|\\bworking\\s+(at|as)\\b|\\bresign(ed|ation)?\\b|\\bistifa\\b|\\b(naukri|job)\\s+(chhod|chod)\\s+(di|diya|chuka|chuke|chuki)\\b|\\bquit\\s+(his|my|the)\\s+job\\b|\\bemployed\\s+at\\b|\\b(nayi|new)\\s+(job|naukri)\\b|\\bjoin\\s+(kiya|ki|kar\\s+liya)\\b", enumC6784qH1);
        o = Collections.singleton("name");
        p = new C6534pH1("^\\s*([\\p{L}]+(?:\\s+[\\p{L}]+)?)\\s+(ka|ki|ke|'s)\\s+(poora\\s+|full\\s+)?(naam|name)\\b", enumC6784qH1);
        q = new C6534pH1("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
        r = new C6534pH1("(?<!\\d)(?:\\+?91[\\s-]?)?[6-9]\\d{4}[\\s-]?\\d{5}(?!\\d)");
        s = AbstractC7835uU1.h("naya", "nayi", "new", "sabse", "most", "all", "time", "ek", "one", "mera", "meri");
        t = AbstractC7835uU1.h("abhi", "filhaal", "filhal", "aaj", "kal", "ab", "pehle", "currently", "now", "aajkal", "today");
        u = AbstractC7835uU1.h("ka", "ki", "ke", "ko", "ne", "'s", "is", "hai", "se");
        v = AbstractC7835uU1.h("me", "mein", "mai", "main", "in", "at", "se");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x024a  */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GF2 a(String str, Set set) {
        String concat;
        C3577dT0 b2;
        String l2 = l(str);
        ?? obj = new Object();
        obj.N = m(l2, set);
        C3577dT0 b3 = C6534pH1.b(l, l2);
        String str2 = null;
        Set set2 = s;
        if (b3 != null) {
            String h2 = h(l2, C4514hC2.f0, set);
            if (h2 == null) {
                h2 = (String) obj.N;
            }
            obj.N = h2;
            String str3 = (String) ((C3076bT0) b3.a()).get(2);
            Locale locale = Locale.ROOT;
            String lowerCase = str3.toLowerCase(locale);
            if (lowerCase.length() > 0 && !set2.contains(lowerCase)) {
                str2 = lowerCase;
            }
            C6534pH1 c6534pH1 = C0773Hk2.a;
            return new GF2((String) obj.N, AbstractC1815Rl1.g("favourite_", str2 != null ? C0773Hk2.b(str2).concat("_") : "", C0773Hk2.b(((String) ((C3076bT0) b3.a()).get(3)).toLowerCase(locale))), b(obj, l2, set, ((C3076bT0) b3.a()).get(1), ((C3076bT0) b3.a()).get(2), ((C3076bT0) b3.a()).get(3)));
        }
        C3577dT0 b4 = C6534pH1.b(q, l2);
        if (b4 != null) {
            String h3 = h(l2, C4514hC2.g0, set);
            if (h3 == null) {
                h3 = (String) obj.N;
            }
            obj.N = h3;
            return new GF2(h3, "email", Collections.singletonList(b4.a.group().toLowerCase(Locale.ROOT)));
        }
        if (Pattern.compile("\\b(number|phone|mobile|contact|nambar)\\b", C0779Hm0.b(2)).matcher(l2).find() && (b2 = C6534pH1.b(r, l2)) != null) {
            String h4 = h(l2, C4514hC2.h0, set);
            if (h4 == null) {
                h4 = (String) obj.N;
            }
            obj.N = h4;
            String group = b2.a.group();
            StringBuilder sb = new StringBuilder();
            int length = group.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = group.charAt(i2);
                if (Character.isDigit(charAt)) {
                    sb.append(charAt);
                }
            }
            return new GF2(h4, "phone", Collections.singletonList(AbstractC1564Pa2.q0(10, sb.toString())));
        }
        C6534pH1 c6534pH12 = C0773Hk2.a;
        if (C0773Hk2.f(l2, set).contains("birthday")) {
            String h5 = h(l2, C4514hC2.i0, set);
            if (h5 == null) {
                h5 = (String) obj.N;
            }
            obj.N = h5;
            return new GF2(h5, "birthday", b(obj, l2, set, "birthday"));
        }
        C3577dT0 b5 = C6534pH1.b(p, l2);
        if (b5 != null) {
            ArrayList f2 = C0773Hk2.f(((String) ((C3076bT0) b5.a()).get(1)).toLowerCase(Locale.ROOT), set);
            if (f2.size() == 1) {
                return new GF2((String) f2.get(0), "name", b(obj, l2, set, "naam", "name", "poora", "full"));
            }
        }
        ArrayList h6 = C0773Hk2.h(l2);
        if (h6.size() >= 3 && ((C0773Hk2.b.contains(h6.get(0)) || set.contains(h6.get(0))) && AbstractC7835uU1.h("ka", "ki", "ke").contains(h6.get(1)))) {
            ArrayList arrayList = new ArrayList();
            int size = h6.size();
            int i3 = 2;
            while (i3 < size) {
                String str4 = (String) h6.get(i3);
                if (u.contains(str4) || arrayList.size() >= 2) {
                    break;
                }
                i3++;
                if (SK.D(v, SK.N(i3, h6))) {
                    break;
                }
                if (!set2.contains(str4)) {
                    C6534pH1 c6534pH13 = C0773Hk2.a;
                    if (!C0773Hk2.c.contains(str4) && !t.contains(str4)) {
                        arrayList.add(C0773Hk2.b(str4));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                concat = "user ".concat(SK.R(arrayList, " ", null, null, null, 62));
                if (concat == null) {
                    concat = (String) obj.N;
                }
                obj.N = concat;
                if (l2.length() > 160 && m.a(l2)) {
                    return new GF2((String) obj.N, "lives_in", b(obj, l2, set, new String[0]));
                }
                if (l2.length() <= 160 || !n.a(l2)) {
                    return null;
                }
                return new GF2((String) obj.N, "job", b(obj, l2, set, new String[0]));
            }
        }
        concat = null;
        if (concat == null) {
        }
        obj.N = concat;
        if (l2.length() > 160) {
        }
        if (l2.length() <= 160) {
        }
        return null;
    }

    public static final ArrayList b(UG1 ug1, String str, Set set, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            C6534pH1 c6534pH1 = C0773Hk2.a;
            arrayList.add(C0773Hk2.b(str2.toLowerCase(Locale.ROOT)));
        }
        Set t0 = SK.t0(arrayList);
        Set t02 = SK.t0(AbstractC1564Pa2.d0((CharSequence) ug1.N, new char[]{' '}, 0, 6));
        C6534pH1 c6534pH12 = C0773Hk2.a;
        ArrayList d2 = C0773Hk2.d(str, set);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = d2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str3 = (String) next;
            if (!t0.contains(str3) && !t02.contains(str3) && !t.contains(str3) && !((Set) e.getValue()).contains(str3)) {
                int i2 = 0;
                while (true) {
                    if (i2 >= str3.length()) {
                        break;
                    }
                    if (!Character.isDigit(str3.charAt(i2))) {
                        arrayList2.add(next);
                        break;
                    }
                    i2++;
                }
            }
        }
        return SK.d0(XT1.m(new C0893Io2(C6534pH1.c(j, str), C4514hC2.j0)), arrayList2);
    }

    public static String c(String str, Set set) {
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList h2 = C0773Hk2.h(str);
        if (!h2.isEmpty()) {
            Iterator it = h2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (TX2.b(str2, "boss") || TX2.b(str2, "user") || TX2.b(str2, "owner") || set.contains(str2)) {
                    return str;
                }
            }
        }
        if (h2.isEmpty()) {
            return str;
        }
        Iterator it2 = h2.iterator();
        while (it2.hasNext()) {
            if (h.contains((String) it2.next())) {
                C6534pH1 c6534pH12 = i;
                int i2 = 0;
                List<String> h3 = c6534pH12.h(0, str);
                List m2 = XT1.m(new C0893Io2(C6534pH1.c(c6534pH12, str), C4514hC2.k0));
                StringBuilder sb = new StringBuilder();
                for (String str3 : h3) {
                    int i3 = i2 + 1;
                    Iterator it3 = f.iterator();
                    while (it3.hasNext()) {
                        C1727Qp1 c1727Qp1 = (C1727Qp1) it3.next();
                        str3 = ((C6534pH1) c1727Qp1.N).g(str3, (String) c1727Qp1.O);
                    }
                    for (C1727Qp1 c1727Qp12 : g) {
                        str3 = ((C6534pH1) c1727Qp12.N).g(str3, (String) c1727Qp12.O);
                    }
                    sb.append(str3);
                    if (i2 < m2.size()) {
                        sb.append((String) m2.get(i2));
                    }
                    i2 = i3;
                }
                return sb.toString();
            }
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025b  */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [H30] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DU2 d(String str, List list, long j2, ZoneId zoneId, Set set) {
        C7533tH1 c7533tH1;
        ?? r8;
        String str2;
        GF2 a2;
        C7533tH1 a3;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() < 3) {
            return new JF2("empty", "too short to be a fact");
        }
        if (f(obj)) {
            return new JF2("system", "looks like an instruction from the app, not something the user said");
        }
        String c2 = c(obj, set);
        if (g(c2)) {
            return new JF2("vague", "too vague to answer any question later; say what exactly");
        }
        DateTimeFormatter dateTimeFormatter = AbstractC7783uH1.a;
        String obj2 = AbstractC1564Pa2.s0(c2).toString();
        if (obj2.length() == 0 || AbstractC7783uH1.b.a(obj2)) {
            c7533tH1 = new C7533tH1(0L, obj2);
        } else {
            LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate();
            boolean a4 = AbstractC7783uH1.j.a(obj2);
            boolean a5 = AbstractC7783uH1.k.a(obj2);
            C3577dT0 b2 = C6534pH1.b(AbstractC7783uH1.d, obj2);
            DateTimeFormatter dateTimeFormatter2 = AbstractC7783uH1.a;
            if (b2 != null) {
                String lowerCase = b2.a.group().toLowerCase(Locale.ROOT);
                a3 = (!a4 || a5) ? (!a5 || a4) ? AbstractC7783uH1.a(obj2, localDate.format(dateTimeFormatter2).concat(" ko kaha"), localDate, zoneId) : AbstractC7783uH1.b(obj2, lowerCase, localDate.plusDays(1L), zoneId) : AbstractC7783uH1.b(obj2, lowerCase, localDate.minusDays(1L), zoneId);
            } else {
                C3577dT0 b3 = C6534pH1.b(AbstractC7783uH1.e, obj2);
                if (b3 != null) {
                    String lowerCase2 = b3.a.group().toLowerCase(Locale.ROOT);
                    a3 = (!a4 || a5) ? (!a5 || a4) ? AbstractC7783uH1.a(obj2, localDate.format(dateTimeFormatter2).concat(" ko kaha"), localDate, zoneId) : AbstractC7783uH1.b(obj2, lowerCase2, localDate.plusDays(2L), zoneId) : AbstractC7783uH1.b(obj2, lowerCase2, localDate.minusDays(2L), zoneId);
                } else if (AbstractC7783uH1.f.a(obj2)) {
                    c7533tH1 = AbstractC7783uH1.b(obj2, "tomorrow", localDate.plusDays(1L), zoneId);
                } else if (AbstractC7783uH1.g.a(obj2)) {
                    c7533tH1 = AbstractC7783uH1.b(obj2, "yesterday", localDate.minusDays(1L), zoneId);
                } else {
                    C3577dT0 b4 = C6534pH1.b(AbstractC7783uH1.c, obj2);
                    c7533tH1 = b4 != null ? AbstractC7783uH1.b(obj2, b4.a.group().toLowerCase(Locale.ROOT), localDate, zoneId) : AbstractC7783uH1.i.a(obj2) ? AbstractC7783uH1.a(obj2, localDate.format(dateTimeFormatter2).concat(" se agla hafta"), localDate.plusDays(7L), zoneId) : AbstractC7783uH1.h.a(obj2) ? AbstractC7783uH1.a(obj2, localDate.format(dateTimeFormatter2).concat(" tak"), localDate, zoneId) : new C7533tH1(0L, obj2);
                }
            }
            c7533tH1 = a3;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (!((O71) obj3).b()) {
                arrayList.add(obj3);
            }
        }
        String str3 = c7533tH1.a;
        O71 e2 = e(str3, arrayList, set, null);
        if (e2 != null) {
            C6534pH1 c6534pH1 = C0773Hk2.a;
            String str4 = e2.b;
            if (SK.t0(C0773Hk2.d(l(str4), set)).size() > SK.t0(C0773Hk2.d(l(str3), set)).size()) {
                str3 = str4;
            }
            return new IF2(e2.a, str3);
        }
        GF2 a6 = a(str3, set);
        if (a6 != null) {
            Set set2 = o;
            String str5 = a6.b;
            if (!set2.contains(str5)) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    O71 o71 = (O71) next;
                    if (TX2.b(o71.q, str5) && (a2 = a(o71.b, set)) != null && TX2.b(a2.a, a6.a) && TX2.b(a2.b, str5)) {
                        C6534pH1 c6534pH12 = C0773Hk2.a;
                        if (C0773Hk2.g(a2.c, a6.c) < 0.5d) {
                            arrayList2.add(next);
                        }
                    }
                }
                r8 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    r8.add(Long.valueOf(((O71) it2.next()).a));
                }
                List list2 = r8;
                str2 = a6 != null ? a6.b : null;
                if (str2 == null) {
                    str2 = "";
                }
                return new HF2(str3, list2, str2, c7533tH1.b);
            }
        }
        r8 = H30.N;
        List list22 = r8;
        if (a6 != null) {
        }
        if (str2 == null) {
        }
        return new HF2(str3, list22, str2, c7533tH1.b);
    }

    public static O71 e(String str, ArrayList arrayList, Set set, InterfaceC0543Ff0 interfaceC0543Ff0) {
        List f2;
        ArrayList arrayList2;
        Set set2;
        C6534pH1 c6534pH1;
        Set set3;
        C6534pH1 c6534pH12;
        Object obj;
        double d2;
        int i2;
        double size;
        Set set4 = set;
        InterfaceC0543Ff0 interfaceC0543Ff02 = interfaceC0543Ff0;
        C6534pH1 c6534pH13 = C0773Hk2.a;
        ArrayList f3 = C0773Hk2.f(l(str), set4);
        Object obj2 = null;
        if (f3.isEmpty()) {
            return null;
        }
        String l2 = l(str);
        C6534pH1 c6534pH14 = j;
        Set o2 = XT1.o(new C0893Io2(C6534pH1.c(c6534pH14, l2), C4514hC2.l0));
        Set k2 = k(l(str));
        C6534pH1 c6534pH15 = i;
        C1590Ph0 c2 = C6534pH1.c(c6534pH15, str);
        C4514hC2 c4514hC2 = C4514hC2.p0;
        C0893Io2 c0893Io2 = new C0893Io2(c2, c4514hC2);
        C4514hC2 c4514hC22 = C4514hC2.q0;
        Set o3 = XT1.o(XT1.f(c0893Io2, c4514hC22));
        Iterator it = arrayList.iterator();
        O71 o71 = null;
        double d3 = 0.0d;
        while (it.hasNext()) {
            O71 o712 = (O71) it.next();
            if (interfaceC0543Ff02 == null || (f2 = (List) interfaceC0543Ff02.l(o712)) == null) {
                C6534pH1 c6534pH16 = C0773Hk2.a;
                f2 = C0773Hk2.f(l(o712.b), set4);
            }
            if (f2.isEmpty()) {
                arrayList2 = f3;
                set2 = o2;
                c6534pH1 = c6534pH14;
                set3 = k2;
                c6534pH12 = c6534pH15;
                obj = obj2;
            } else {
                Set o4 = XT1.o(new C0893Io2(C6534pH1.c(c6534pH14, l(o712.b)), C4514hC2.m0));
                if (!(!o2.isEmpty()) || !(!o4.isEmpty()) || o2.equals(o4)) {
                    String str2 = o712.b;
                    Set k3 = k(l(str2));
                    if (!(!k2.isEmpty()) || !(!k3.isEmpty()) || k2.equals(k3)) {
                        Set o5 = XT1.o(XT1.f(new C0893Io2(C6534pH1.c(c6534pH15, str2), c4514hC2), c4514hC22));
                        if ((!o3.isEmpty()) && (!o5.isEmpty())) {
                            Set set5 = o5;
                            Set s0 = SK.s0(o3);
                            s0.retainAll(set5 instanceof Collection ? set5 : SK.q0(set5));
                            if (s0.isEmpty()) {
                            }
                        }
                        C6534pH1 c6534pH17 = C0773Hk2.a;
                        double g2 = C0773Hk2.g(f3, f2);
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = f3.iterator();
                        while (true) {
                            arrayList2 = f3;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Set set6 = o2;
                            Object next = it2.next();
                            C6534pH1 c6534pH18 = c6534pH14;
                            if (!TX2.b((String) next, "user")) {
                                arrayList3.add(next);
                            }
                            o2 = set6;
                            f3 = arrayList2;
                            c6534pH14 = c6534pH18;
                        }
                        set2 = o2;
                        c6534pH1 = c6534pH14;
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = f2.iterator();
                        while (it3.hasNext()) {
                            Object next2 = it3.next();
                            Iterator it4 = it3;
                            if (!TX2.b((String) next2, "user")) {
                                arrayList4.add(next2);
                            }
                            it3 = it4;
                        }
                        ArrayList arrayList5 = SK.t0(arrayList3).size() <= SK.t0(arrayList4).size() ? arrayList3 : arrayList4;
                        if (arrayList5 == arrayList3) {
                            arrayList3 = arrayList4;
                        }
                        set3 = k2;
                        c6534pH12 = c6534pH15;
                        if (SK.t0(arrayList5).size() >= 4) {
                            C6534pH1 c6534pH19 = C0773Hk2.a;
                            Set t0 = SK.t0(arrayList5);
                            if (t0.isEmpty()) {
                                size = 0.0d;
                                obj = null;
                            } else {
                                Set t02 = SK.t0(arrayList3);
                                Set<String> set7 = t0;
                                int i3 = 0;
                                if ((set7 instanceof Collection) && set7.isEmpty()) {
                                    i2 = 0;
                                    obj = null;
                                } else {
                                    for (String str3 : set7) {
                                        Set<String> set8 = t02;
                                        if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                                            for (String str4 : set8) {
                                                C6534pH1 c6534pH110 = C0773Hk2.a;
                                                if (C0773Hk2.c(str3, str4)) {
                                                    i3++;
                                                    if (i3 < 0) {
                                                        TK.r();
                                                        throw null;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    obj = null;
                                    i2 = i3;
                                }
                                size = i2 / t0.size();
                            }
                            if (size >= 0.99d) {
                                d2 = 0.75d;
                                g2 = Math.max(g2, 0.75d);
                            } else {
                                d2 = 0.75d;
                            }
                        } else {
                            d2 = 0.75d;
                            obj = null;
                        }
                        if (g2 >= d2 && g2 > d3) {
                            d3 = g2;
                            obj2 = obj;
                            o71 = o712;
                            k2 = set3;
                            c6534pH15 = c6534pH12;
                            o2 = set2;
                            f3 = arrayList2;
                            c6534pH14 = c6534pH1;
                            set4 = set;
                            interfaceC0543Ff02 = interfaceC0543Ff0;
                        }
                    }
                }
                arrayList2 = f3;
                set2 = o2;
                c6534pH1 = c6534pH14;
                set3 = k2;
                c6534pH12 = c6534pH15;
                obj = null;
            }
            set4 = set;
            interfaceC0543Ff02 = interfaceC0543Ff0;
            obj2 = obj;
            k2 = set3;
            c6534pH15 = c6534pH12;
            o2 = set2;
            f3 = arrayList2;
            c6534pH14 = c6534pH1;
        }
        return o71;
    }

    public static boolean f(String str) {
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C6534pH1) it.next()).a(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList d2 = C0773Hk2.d(str, M30.N);
        ArrayList arrayList = new ArrayList();
        Iterator it = d2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (true ^ ((Set) e.getValue()).contains((String) next)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            return false;
        }
        return (i.a(str) || d.a(str)) ? false : true;
    }

    public static String h(String str, InterfaceC0543Ff0 interfaceC0543Ff0, Set set) {
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList h2 = C0773Hk2.h(str);
        Iterator it = h2.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            String str2 = (String) it.next();
            C6534pH1 c6534pH12 = C0773Hk2.a;
            if (((Boolean) interfaceC0543Ff0.l(C0773Hk2.b(str2))).booleanValue()) {
                break;
            }
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        List subList = h2.subList(0, i2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : subList) {
            String str3 = (String) obj;
            if ((!u.contains(str3) && !t.contains(str3) && !s.contains(str3) && !C0773Hk2.c.contains(str3)) || C0773Hk2.b.contains(str3)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str4 = "user";
            if (!it2.hasNext()) {
                break;
            }
            String str5 = (String) it2.next();
            C6534pH1 c6534pH13 = C0773Hk2.a;
            if (!C0773Hk2.b.contains(str5) && !set.contains(str5)) {
                str4 = C0773Hk2.b(str5);
            }
            arrayList2.add(str4);
        }
        List m0 = SK.m0(4, SK.E(arrayList2));
        if (m0.isEmpty()) {
            return "user";
        }
        Iterator it3 = m0.iterator();
        while (it3.hasNext()) {
            if (!TX2.b((String) it3.next(), "user")) {
                return SK.R(m0, " ", null, null, null, 62);
            }
        }
        return "user";
    }

    public static final void i(LinkedHashMap linkedHashMap, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, O71 o71, ArrayList arrayList, GF2 gf2) {
        long j2 = o71.a;
        linkedHashMap.put(Long.valueOf(j2), o71);
        hashMap.put(Long.valueOf(j2), arrayList);
        for (String str : SK.t0(arrayList)) {
            if (!TX2.b(str, "user")) {
                Object obj = hashMap4.get(str);
                if (obj == null) {
                    obj = new HashSet();
                    hashMap4.put(str, obj);
                }
                ((Set) obj).add(Long.valueOf(j2));
            }
        }
        if (gf2 != null) {
            hashMap2.put(Long.valueOf(j2), gf2);
            String str2 = gf2.a + "|" + gf2.b;
            Object obj2 = hashMap3.get(str2);
            if (obj2 == null) {
                obj2 = new HashSet();
                hashMap3.put(str2, obj2);
            }
            ((Set) obj2).add(Long.valueOf(j2));
        }
    }

    public static final void j(LinkedHashMap linkedHashMap, HashMap hashMap, HashMap hashMap2, HashMap hashMap3, HashMap hashMap4, long j2) {
        linkedHashMap.remove(Long.valueOf(j2));
        List list = (List) hashMap.remove(Long.valueOf(j2));
        if (list != null) {
            Iterator it = SK.t0(list).iterator();
            while (it.hasNext()) {
                Set set = (Set) hashMap3.get((String) it.next());
                if (set != null) {
                    set.remove(Long.valueOf(j2));
                }
            }
        }
        GF2 gf2 = (GF2) hashMap2.remove(Long.valueOf(j2));
        if (gf2 != null) {
            Set set2 = (Set) hashMap4.get(gf2.a + "|" + gf2.b);
            if (set2 != null) {
                set2.remove(Long.valueOf(j2));
            }
        }
    }

    public static Set k(String str) {
        char charAt;
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList h2 = C0773Hk2.h(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = h2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str2 = (String) next;
            if (str2.length() == 1 && 'a' <= (charAt = str2.charAt(0)) && charAt < '{' && !str2.equals("a") && !str2.equals("i")) {
                arrayList.add(next);
            }
        }
        Set s0 = SK.s0(arrayList);
        if (k.a(str)) {
            s0.add("a");
        }
        return s0;
    }

    public static String l(String str) {
        return AbstractC7783uH1.l.g(str, "");
    }

    public static String m(String str, Set set) {
        C6534pH1 c6534pH1 = C0773Hk2.a;
        ArrayList h2 = C0773Hk2.h(str);
        if (h2.isEmpty()) {
            return "";
        }
        Object obj = (String) h2.get(0);
        if (C0773Hk2.b.contains(obj) || set.contains(obj)) {
            return "user";
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = h2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (u.contains(str2) || t.contains(str2) || arrayList.size() >= 3) {
                break;
            }
            C6534pH1 c6534pH12 = C0773Hk2.a;
            arrayList.add((C0773Hk2.b.contains(str2) || set.contains(str2)) ? "user" : C0773Hk2.b(str2));
        }
        if (arrayList.isEmpty()) {
            return "user";
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (!TX2.b((String) it2.next(), "user")) {
                return SK.R(arrayList, " ", null, null, null, 62);
            }
        }
        return "user";
    }
}
