package defpackage;

import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: dD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3514dD1 {
    public static final C6534pH1 a = new C6534pH1("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    public static final C6534pH1 b = new C6534pH1("(?<![\\d])(?:\\+?91[\\s-]?)?[6-9]\\d{4}[\\s-]?\\d{5}(?![\\d])");
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final Map e;
    public static final C6534pH1 f;
    public static final ArrayList g;
    public static final C6534pH1 h;
    public static final C6534pH1 i;
    public static final C6534pH1 j;
    public static final C6534pH1 k;
    public static final C6534pH1 l;
    public static final C6534pH1 m;
    public static final C6534pH1 n;
    public static final C6534pH1 o;
    public static final C6534pH1 p;
    public static final C6534pH1 q;
    public static final C6534pH1 r;
    public static final C6534pH1 s;
    public static final C6534pH1 t;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        c = new C6534pH1("(?:https?://)?(?:www\\.)?linkedin\\.com/in/[A-Za-z0-9_-]+/?", enumC6784qH1);
        d = new C6534pH1("(\\d{1,2}(?:\\.\\d)?)\\s*\\+?\\s*(?:years?|yrs?|saal)(?:\\s+(?:and\\s+)?(\\d{1,2})\\s*(?:months?|mahine))?\\s*(?:of\\s+)?(?:total\\s+)?(?:work\\s+|professional\\s+|industry\\s+)?(?:experience|exp|ka\\s+experience|anubhav)", enumC6784qH1);
        e = CP0.f(new C1727Qp1("jan", 1), new C1727Qp1("feb", 2), new C1727Qp1("mar", 3), new C1727Qp1("apr", 4), new C1727Qp1("may", 5), new C1727Qp1("jun", 6), new C1727Qp1("jul", 7), new C1727Qp1("aug", 8), new C1727Qp1("sep", 9), new C1727Qp1("sept", 9), new C1727Qp1("oct", 10), new C1727Qp1("nov", 11), new C1727Qp1("dec", 12));
        f = new C6534pH1("(?:(jan|feb|mar|apr|may|jun|jul|aug|sept?|oct|nov|dec)[a-z]*\\.?\\s*[',]?\\s*)?((?:19|20)\\d{2})\\s*(?:-|–|—|to|till)\\s*(?:(present|current|now|till\\s+date|date|ongoing)|(?:(jan|feb|mar|apr|may|jun|jul|aug|sept?|oct|nov|dec)[a-z]*\\.?\\s*[',]?\\s*)?((?:19|20)\\d{2}))", enumC6784qH1);
        List<C1727Qp1> m2 = TK.m(new C1727Qp1("(professional\\s+|career\\s+)?(summary|profile|objective|about\\s+me|career\\s+objective)", EnumC3263cD1.O), new C1727Qp1("(work\\s+|professional\\s+|employment\\s+|job\\s+)?(experience|history|employment)|work\\s+history|career\\s+history|internships?", EnumC3263cD1.P), new C1727Qp1("(educational\\s+|academic\\s+)?(education|qualifications?|academics|academic\\s+background)", EnumC3263cD1.Q), new C1727Qp1("(technical\\s+|key\\s+|core\\s+|it\\s+|professional\\s+)?(skills?|skill\\s+set|technologies|competencies|tools)", EnumC3263cD1.R), new C1727Qp1("languages?(\\s+known)?", EnumC3263cD1.S), new C1727Qp1("(academic\\s+|key\\s+|personal\\s+)?projects?", EnumC3263cD1.T), new C1727Qp1("certifications?|certificates?|courses|trainings?", EnumC3263cD1.U), new C1727Qp1("personal\\s+(details|information|info|profile)|contact(\\s+details|\\s+information)?", EnumC3263cD1.V), new C1727Qp1("hobbies|interests|achievements|awards|declaration|references|strengths", EnumC3263cD1.W));
        ArrayList arrayList = new ArrayList(UK.t(m2, 10));
        for (C1727Qp1 c1727Qp1 : m2) {
            arrayList.add(new C1727Qp1(new C6534pH1(AbstractC1815Rl1.g("^\\s*(?:", (String) c1727Qp1.N, ")\\s*:?\\s*$"), enumC6784qH1), (EnumC3263cD1) c1727Qp1.O));
        }
        g = arrayList;
        h = new C6534pH1("^\\s*([A-Za-z][A-Za-z ]{1,30})\\s*:\\s*(.+)$");
        i = new C6534pH1("\\b(ltd|limited|pvt|private|inc|llp|llc|corp|corporation|technologies|technology|solutions|services|systems|labs|software|consultancy|consulting|infotech|tech|bank|group|industries|enterprises|global|digital|analytics|networks)\\b\\.?", enumC6784qH1);
        j = new C6534pH1("\\b(engineer|developer|manager|analyst|intern|associate|consultant|lead|designer|executive|officer|specialist|architect|administrator|tester|trainee|programmer|accountant|teacher|clerk|assistant|head|director)\\b", enumC6784qH1);
        k = new C6534pH1("\\s+(?:—|–|-|\\||@|at)\\s+|\\s*\\|\\s*");
        l = new C6534pH1("(?<![A-Za-z])(resume|cv|biodata|bio[\\s_-]?data|profile|curriculum)(?![A-Za-z])", enumC6784qH1);
        m = new C6534pH1("\\b(?:naam|name)\\s+(?:is\\s+)?([\\p{L}][\\p{L} .]{1,40}?)\\s+(?:hai|h|he)\\b", enumC6784qH1);
        n = new C6534pH1("\\bname\\s+is\\s+([\\p{L}][\\p{L} .]{1,40})", enumC6784qH1);
        o = new C6534pH1("(?:^|\\s)(?:abhi\\s+|filhaal\\s+|ab\\s+)?([\\p{L}][\\p{L}, ]{1,40}?)\\s+(?:me|mein|mai|main)\\s+(?:reh|rah)", enumC6784qH1);
        p = new C6534pH1("\\blives?\\s+in\\s+([\\p{L}][\\p{L}, ]{1,40})", enumC6784qH1);
        q = new C6534pH1("(?:^|\\s)([\\p{L}][\\p{L}&. ]{1,40}?)\\s+(?:me|mein|mai|main)\\s+(?:kaam|job|naukri)\\s+kart", enumC6784qH1);
        r = new C6534pH1("\\bworks?\\s+at\\s+([\\p{L}][\\p{L}&. ]{1,40})", enumC6784qH1);
        s = new C6534pH1("\\bexpected\\s+(?:salary|ctc|package)\\s*(?:is|hai|:)?\\s*([^.;]{1,30})", enumC6784qH1);
        t = new C6534pH1("^\\s*[-*]?\\s*([a-z_]+)\\s*[:=]\\s*(.+?)\\s*$");
    }

    public static boolean a(String str) {
        return i.a(str) && !j.a(str);
    }

    public static final boolean b(String str) {
        return str.length() < 70 && !AbstractC2396Xa2.m(str, ".", false) && C6534pH1.b(f, str) == null && a(str) && k.h(0, str).size() == 1;
    }

    public static String c(List list) {
        if (list == null) {
            list = H30.N;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YK.w(new C6534pH1("\\s*[,;|•]\\s*").h(0, (String) it.next()), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0((String) it2.next()).toString(), '.'));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            String str = (String) next;
            if (str.length() > 0 && str.length() < 60) {
                arrayList3.add(next);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (hashSet.add(((String) next2).toLowerCase(Locale.ROOT))) {
                arrayList4.add(next2);
            }
        }
        return SK.R(arrayList4, ", ", null, null, null, 62);
    }

    /* JADX WARN: Code restructure failed: missing block: B:177:0x04c9, code lost:
    
        if (r11 != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0225, code lost:
    
        if (java.lang.Character.isUpperCase(defpackage.AbstractC1564Pa2.E(r5)) == false) goto L369;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0634 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04da  */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(String str, long j2, ZoneId zoneId) {
        EnumC3263cD1 enumC3263cD1;
        EnumC3263cD1 enumC3263cD12;
        EnumC3263cD1 enumC3263cD13;
        String str2;
        String str3;
        String str4;
        String str5;
        YearMonth of;
        String g2;
        H30 h30;
        String str6;
        boolean z;
        LinkedHashMap linkedHashMap;
        String str7;
        int i2;
        String str8;
        String str9;
        ?? r7;
        String str10;
        int i3;
        Object obj;
        Iterator it;
        String str11 = "";
        List d0 = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(str, "\r", "", false), new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it2 = d0.iterator();
        while (it2.hasNext()) {
            arrayList.add(AbstractC1564Pa2.s0(AbstractC1564Pa2.x0(AbstractC1564Pa2.s0((String) it2.next()).toString(), 8226, '*', '-', 9679, 9642)).toString());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        EnumC3263cD1 enumC3263cD14 = EnumC3263cD1.N;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it3 = arrayList.iterator();
        EnumC3263cD1 enumC3263cD15 = enumC3263cD14;
        while (true) {
            boolean hasNext = it3.hasNext();
            enumC3263cD1 = EnumC3263cD1.U;
            enumC3263cD12 = EnumC3263cD1.S;
            enumC3263cD13 = EnumC3263cD1.R;
            if (!hasNext) {
                break;
            }
            String str12 = (String) it3.next();
            if (str12.length() != 0) {
                EnumC3263cD1 f2 = f(str12);
                if (f2 != null) {
                    enumC3263cD15 = f2;
                } else {
                    C3577dT0 b2 = C6534pH1.b(h, str12);
                    if (b2 != null) {
                        String lowerCase = AbstractC1564Pa2.s0((String) ((C3076bT0) b2.a()).get(1)).toString().toLowerCase(Locale.ROOT);
                        String obj2 = AbstractC1564Pa2.s0((String) ((C3076bT0) b2.a()).get(2)).toString();
                        linkedHashMap3.putIfAbsent(lowerCase, obj2);
                        EnumC3263cD1 f3 = f((String) ((C3076bT0) b2.a()).get(1));
                        if (f3 == enumC3263cD13 || f3 == enumC3263cD12 || f3 == enumC3263cD1) {
                            Object obj3 = linkedHashMap2.get(f3);
                            if (obj3 == null) {
                                obj3 = new ArrayList();
                                linkedHashMap2.put(f3, obj3);
                            }
                            ((List) obj3).add(obj2);
                        }
                    }
                    Object obj4 = linkedHashMap2.get(enumC3263cD15);
                    if (obj4 == null) {
                        obj4 = new ArrayList();
                        linkedHashMap2.put(enumC3263cD15, obj4);
                    }
                    ((List) obj4).add(str12);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        String str13 = (String) linkedHashMap3.get("name");
        H30 h302 = H30.N;
        if (str13 == null && (str13 = (String) linkedHashMap3.get("full name")) == null) {
            List list = (List) linkedHashMap2.get(enumC3263cD14);
            if (list == null) {
                list = h302;
            }
            Iterator it4 = list.iterator();
            loop2: while (true) {
                if (!it4.hasNext()) {
                    str2 = str11;
                    obj = null;
                    break;
                }
                obj = it4.next();
                String str14 = (String) obj;
                if (str14.length() <= 40) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < str14.length()) {
                            if (Character.isDigit(str14.charAt(i4))) {
                                break;
                            }
                            i4++;
                        } else if (!AbstractC1564Pa2.y(str14, '@') && !AbstractC1564Pa2.y(str14, ':') && !AbstractC1564Pa2.y(str14, '/')) {
                            List<String> p2 = AbstractC8195vw.p("\\s+", 0, str14);
                            int size = p2.size();
                            it = it4;
                            if (2 <= size && size < 5 && f(str14) == null) {
                                Set h2 = AbstractC7835uU1.h("resume", "curriculum", "vitae", "cv", "developer", "engineer", "manager", "profile", "summary", "biodata");
                                if (!p2.isEmpty()) {
                                    Iterator it5 = p2.iterator();
                                    while (it5.hasNext()) {
                                        Iterator it6 = it5;
                                        str2 = str11;
                                        if (h2.contains(AbstractC1564Pa2.t0(((String) it5.next()).toLowerCase(Locale.ROOT), '.'))) {
                                            break;
                                        }
                                        it5 = it6;
                                        str11 = str2;
                                    }
                                }
                                str2 = str11;
                                if (!p2.isEmpty()) {
                                    for (String str15 : p2) {
                                        String t0 = AbstractC1564Pa2.t0(str15, '.');
                                        int i5 = 0;
                                        while (true) {
                                            if (i5 >= t0.length()) {
                                                break;
                                            }
                                            if (!Character.isLetter(t0.charAt(i5))) {
                                                break;
                                            }
                                            i5++;
                                        }
                                    }
                                    break loop2;
                                }
                                break;
                            }
                        }
                    }
                }
                it = it4;
                str2 = str11;
                it4 = it;
                str11 = str2;
            }
            String str16 = (String) obj;
            str13 = str16 != null ? SK.R(AbstractC8195vw.p("\\s+", 0, str16), " ", null, null, C5690lu1.p0, 30) : null;
        } else {
            str2 = "";
        }
        e("name", str13, arrayList2);
        C3577dT0 b3 = C6534pH1.b(b, str);
        if (b3 != null) {
            e("phone", Pattern.compile("\\s+").matcher(b3.a.group()).replaceAll(" "), arrayList2);
        }
        C3577dT0 b4 = C6534pH1.b(a, str);
        if (b4 != null) {
            e("email", b4.a.group(), arrayList2);
        }
        C3577dT0 b5 = C6534pH1.b(c, str);
        if (b5 != null) {
            e("linkedin", b5.a.group(), arrayList2);
        }
        String str17 = (String) linkedHashMap3.get("location");
        if (str17 == null && (str17 = (String) linkedHashMap3.get("current location")) == null) {
            str17 = (String) linkedHashMap3.get("city");
        }
        e("city", str17 != null ? (String) SK.M(AbstractC1564Pa2.d0(str17, new char[]{','}, 0, 6)) : null, arrayList2);
        String str18 = (String) linkedHashMap3.get("address");
        if (str18 == null && (str18 = (String) linkedHashMap3.get("permanent address")) == null) {
            str18 = (String) linkedHashMap3.get("current address");
        }
        e("address", str18, arrayList2);
        String str19 = (String) linkedHashMap3.get("date of birth");
        if (str19 == null && (str19 = (String) linkedHashMap3.get("dob")) == null && (str19 = (String) linkedHashMap3.get("d.o.b")) == null) {
            str19 = (String) linkedHashMap3.get("birth date");
        }
        e("dob", str19, arrayList2);
        String str20 = (String) linkedHashMap3.get("gender");
        if (str20 == null) {
            str20 = (String) linkedHashMap3.get("sex");
        }
        e("gender", str20, arrayList2);
        e("notice_period", (String) linkedHashMap3.get("notice period"), arrayList2);
        String str21 = (String) linkedHashMap3.get("current ctc");
        if (str21 == null && (str21 = (String) linkedHashMap3.get("current salary")) == null) {
            str21 = (String) linkedHashMap3.get("ctc");
        }
        e("current_salary", str21, arrayList2);
        String str22 = (String) linkedHashMap3.get("expected ctc");
        if (str22 == null) {
            str22 = (String) linkedHashMap3.get("expected salary");
        }
        e("expected_salary", str22, arrayList2);
        List list2 = (List) linkedHashMap2.get(EnumC3263cD1.P);
        if (list2 == null) {
            list2 = h302;
        }
        ArrayList arrayList3 = new ArrayList();
        Pattern compile = Pattern.compile("\\s(at|@)\\s", C0779Hm0.b(2));
        int i6 = 0;
        while (true) {
            int size2 = list2.size();
            C6534pH1 c6534pH1 = f;
            if (i6 >= size2) {
                EnumC3263cD1 enumC3263cD16 = enumC3263cD1;
                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                EnumC3263cD1 enumC3263cD17 = enumC3263cD12;
                Collection collection = h302;
                EnumC3263cD1 enumC3263cD18 = enumC3263cD13;
                ArrayList arrayList4 = new ArrayList();
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    Object next = it7.next();
                    C2762aD1 c2762aD1 = (C2762aD1) next;
                    if (c2762aD1.a != null || c2762aD1.c != null) {
                        arrayList4.add(next);
                    }
                }
                C2762aD1 c2762aD12 = (C2762aD1) SK.M(arrayList4);
                if (c2762aD12 != null) {
                    e("current_company", c2762aD12.b, arrayList2);
                    e("current_role", c2762aD12.a, arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    e("work_history", SK.R(SK.l0(arrayList4, 6), "; ", null, null, C5690lu1.o0, 30), arrayList2);
                }
                C3577dT0 b6 = C6534pH1.b(d, str);
                if (b6 != null) {
                    Object obj5 = ((C3076bT0) b6.a()).get(2);
                    if (((String) obj5).length() <= 0) {
                        obj5 = null;
                    }
                    String str23 = (String) obj5;
                    str3 = ((C3076bT0) b6.a()).get(1) + " years" + ((str23 == null || (g2 = AbstractC1815Rl1.g(" ", str23, " months")) == null) ? str2 : g2);
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    YearMonth from = YearMonth.from(Instant.ofEpochMilli(j2).atZone(zoneId));
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it8 = list2.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            break;
                        }
                        C3577dT0 b7 = C6534pH1.b(c6534pH1, (String) it8.next());
                        if (b7 != null) {
                            Map map = e;
                            String str24 = (String) ((C3076bT0) b7.a()).get(1);
                            Locale locale = Locale.ROOT;
                            String p0 = AbstractC1564Pa2.p0(4, str24.toLowerCase(locale));
                            if (!p0.equals("sept")) {
                                p0 = AbstractC1564Pa2.p0(3, p0);
                            }
                            Integer num = (Integer) map.get(p0);
                            YearMonth of2 = YearMonth.of(Integer.parseInt((String) ((C3076bT0) b7.a()).get(2)), num != null ? num.intValue() : 1);
                            if (((CharSequence) ((C3076bT0) b7.a()).get(3)).length() > 0) {
                                of = from;
                            } else {
                                String p02 = AbstractC1564Pa2.p0(4, ((String) ((C3076bT0) b7.a()).get(4)).toLowerCase(locale));
                                if (!p02.equals("sept")) {
                                    p02 = AbstractC1564Pa2.p0(3, p02);
                                }
                                Integer num2 = (Integer) map.get(p02);
                                of = YearMonth.of(Integer.parseInt((String) ((C3076bT0) b7.a()).get(5)), num2 != null ? num2.intValue() : 12);
                            }
                            if (!of.isBefore(of2)) {
                                arrayList5.add(new C1727Qp1(of2, of));
                            }
                        }
                    }
                    if (arrayList5.isEmpty()) {
                        str5 = null;
                    } else {
                        HashSet hashSet = new HashSet();
                        Iterator it9 = arrayList5.iterator();
                        while (it9.hasNext()) {
                            C1727Qp1 c1727Qp1 = (C1727Qp1) it9.next();
                            YearMonth yearMonth = (YearMonth) c1727Qp1.O;
                            for (YearMonth yearMonth2 = (YearMonth) c1727Qp1.N; !yearMonth2.isAfter(yearMonth); yearMonth2 = yearMonth2.plusMonths(1L)) {
                                hashSet.add(yearMonth2);
                            }
                        }
                        int size3 = hashSet.size() / 12;
                        int size4 = hashSet.size() % 12;
                        if (size3 == 0) {
                            str4 = AbstractC8195vw.f(size4, " months");
                        } else if (size4 == 0) {
                            str4 = AbstractC8195vw.f(size3, " years");
                        } else {
                            str4 = size3 + " years " + size4 + " months";
                        }
                        str5 = str4;
                    }
                    str3 = str5;
                }
                e("total_experience", str3, arrayList2);
                Collection collection2 = (List) linkedHashMap4.get(EnumC3263cD1.Q);
                if (collection2 == null) {
                    collection2 = collection;
                }
                e("education", AbstractC1564Pa2.p0(600, SK.R(SK.l0(collection2, 3), "; ", null, null, null, 62)), arrayList2);
                e("skills", AbstractC1564Pa2.p0(600, c((List) linkedHashMap4.get(enumC3263cD18))), arrayList2);
                e("languages", c((List) linkedHashMap4.get(enumC3263cD17)), arrayList2);
                Collection collection3 = (List) linkedHashMap4.get(enumC3263cD16);
                if (collection3 == null) {
                    collection3 = collection;
                }
                e("certifications", SK.R(SK.l0(collection3, 4), "; ", null, null, null, 62), arrayList2);
                Collection collection4 = (List) linkedHashMap4.get(EnumC3263cD1.T);
                Collection collection5 = collection4 == null ? collection : collection4;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : collection5) {
                    if (((String) obj6).length() < 120) {
                        arrayList6.add(obj6);
                    }
                }
                e("projects", SK.R(SK.l0(arrayList6, 4), "; ", null, null, null, 62), arrayList2);
                ArrayList arrayList7 = new ArrayList();
                Iterator it10 = arrayList2.iterator();
                while (it10.hasNext()) {
                    Object next2 = it10.next();
                    if (!ZC1.c.contains(((C3013bD1) next2).a)) {
                        arrayList7.add(next2);
                    }
                }
                return arrayList7;
            }
            String str25 = (String) list2.get(i6);
            C3577dT0 b8 = C6534pH1.b(c6534pH1, str25);
            if (b8 != null) {
                C9204zy0 b9 = b8.b();
                h30 = h302;
                str6 = AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(AbstractC1564Pa2.Y(b9.N, str25, b9.O + 1).toString()).toString(), ',', '|', '(', ')', '-', 8211, 8212)).toString();
            } else {
                h30 = h302;
                str6 = str25;
            }
            EnumC3263cD1 enumC3263cD19 = enumC3263cD1;
            List h3 = k.h(0, str6);
            EnumC3263cD1 enumC3263cD110 = enumC3263cD12;
            EnumC3263cD1 enumC3263cD111 = enumC3263cD13;
            ArrayList arrayList8 = new ArrayList(UK.t(h3, 10));
            for (Iterator it11 = h3.iterator(); it11.hasNext(); it11 = it11) {
                arrayList8.add(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) it11.next()).toString(), ',', '(', ')'));
            }
            ArrayList arrayList9 = new ArrayList();
            Iterator it12 = arrayList8.iterator();
            while (it12.hasNext()) {
                Object next3 = it12.next();
                if (((String) next3).length() > 0) {
                    arrayList9.add(next3);
                }
            }
            String obj7 = b8 != null ? AbstractC1564Pa2.s0(b8.a.group()).toString() : null;
            if (b8 == null && b(str25)) {
                arrayList3.add(new C2762aD1(null, AbstractC1564Pa2.s0((String) SK.K(AbstractC1564Pa2.d0(str25, new char[]{','}, 0, 6))).toString(), null));
                i6++;
                enumC3263cD13 = enumC3263cD111;
                h302 = h30;
                enumC3263cD1 = enumC3263cD19;
                enumC3263cD12 = enumC3263cD110;
            } else {
                if (!arrayList9.isEmpty()) {
                    Iterator it13 = arrayList9.iterator();
                    while (it13.hasNext()) {
                        if (a((String) it13.next())) {
                            break;
                        }
                    }
                }
                if (!compile.matcher(str6).find()) {
                    z = false;
                    if (b8 != null) {
                        linkedHashMap = linkedHashMap2;
                        if (arrayList9.size() >= 2) {
                            if (str25.length() < 100) {
                                if (!AbstractC2396Xa2.m(str25, ".", false)) {
                                }
                            }
                        }
                        i6++;
                        enumC3263cD13 = enumC3263cD111;
                        h302 = h30;
                        enumC3263cD1 = enumC3263cD19;
                        enumC3263cD12 = enumC3263cD110;
                        linkedHashMap2 = linkedHashMap;
                    } else {
                        linkedHashMap = linkedHashMap2;
                    }
                    if (arrayList9.size() < 2) {
                        Iterator it14 = arrayList9.iterator();
                        int i7 = 0;
                        while (true) {
                            if (!it14.hasNext()) {
                                i3 = 1;
                                i7 = -1;
                                break;
                            }
                            if (a((String) it14.next())) {
                                i3 = 1;
                                break;
                            }
                            i7++;
                        }
                        if (compile.matcher(str6).find()) {
                            String str26 = (String) arrayList9.get(0);
                            str8 = (String) arrayList9.get(i3);
                            str9 = str26;
                            i2 = 0;
                            str7 = null;
                            if (str8 != null) {
                                char[] cArr = new char[1];
                                cArr[i2] = ',';
                                String str27 = (String) SK.M(AbstractC1564Pa2.d0(str8, cArr, i2, 6));
                                if (str27 != null) {
                                    str10 = AbstractC1564Pa2.s0(str27).toString();
                                    if (str9 == null || str10 != null) {
                                        arrayList3.add(new C2762aD1(str9, str10, obj7));
                                    }
                                    i6++;
                                }
                            }
                            str10 = str7;
                            if (str9 == null) {
                            }
                            arrayList3.add(new C2762aD1(str9, str10, obj7));
                            i6++;
                        } else {
                            if (i7 >= 0) {
                                String str28 = (String) arrayList9.get(i7);
                                ArrayList arrayList10 = new ArrayList();
                                Iterator it15 = arrayList9.iterator();
                                int i8 = 0;
                                while (it15.hasNext()) {
                                    Object next4 = it15.next();
                                    int i9 = i8 + 1;
                                    if (i8 < 0) {
                                        TK.s();
                                        throw null;
                                    }
                                    if (i8 != i7) {
                                        arrayList10.add(next4);
                                    }
                                    i8 = i9;
                                }
                                str7 = null;
                                str9 = (String) SK.M(arrayList10);
                                str8 = str28;
                            } else {
                                str7 = null;
                                String str29 = (String) arrayList9.get(0);
                                str8 = (String) arrayList9.get(1);
                                str9 = str29;
                            }
                            i2 = 0;
                            if (str8 != null) {
                            }
                            str10 = str7;
                            if (str9 == null) {
                            }
                            arrayList3.add(new C2762aD1(str9, str10, obj7));
                            i6++;
                        }
                    } else {
                        str7 = null;
                        if (arrayList9.size() == 1) {
                            C2762aD1 c2762aD13 = (C2762aD1) SK.T(arrayList3);
                            int i10 = i6 + 1;
                            str9 = (String) SK.N(i10, list2);
                            if (c2762aD13 == null || c2762aD13.a != null || c2762aD13.c != null) {
                                r7 = 0;
                            } else if (a((String) arrayList9.get(0))) {
                                r7 = 0;
                            } else {
                                arrayList3.set(arrayList3.size() - 1, new C2762aD1((String) arrayList9.get(0), c2762aD13.b, obj7));
                                i6 = i10;
                            }
                            if (a((String) arrayList9.get(r7))) {
                                str8 = (String) arrayList9.get(r7);
                                if (str9 == null || YV2.a(c6534pH1.N.matcher(str9), r7, str9) != null || str9.length() >= 60 || AbstractC2396Xa2.m(str9, ".", r7) || b(str9)) {
                                    str9 = null;
                                } else {
                                    i6 = i10;
                                }
                                i2 = 0;
                            } else if (str9 == null || !b(str9)) {
                                i2 = 0;
                                str9 = (String) arrayList9.get(0);
                                str8 = null;
                            } else {
                                i2 = 0;
                                String str30 = (String) arrayList9.get(0);
                                str8 = str9;
                                str9 = str30;
                                i6 = i10;
                            }
                        } else {
                            i2 = 0;
                            str8 = null;
                            str9 = null;
                        }
                        if (str8 != null) {
                        }
                        str10 = str7;
                        if (str9 == null) {
                        }
                        arrayList3.add(new C2762aD1(str9, str10, obj7));
                        i6++;
                    }
                    enumC3263cD13 = enumC3263cD111;
                    h302 = h30;
                    enumC3263cD1 = enumC3263cD19;
                    enumC3263cD12 = enumC3263cD110;
                    linkedHashMap2 = linkedHashMap;
                }
                z = true;
                if (b8 != null) {
                }
                if (arrayList9.size() < 2) {
                }
                enumC3263cD13 = enumC3263cD111;
                h302 = h30;
                enumC3263cD1 = enumC3263cD19;
                enumC3263cD12 = enumC3263cD110;
                linkedHashMap2 = linkedHashMap;
            }
        }
    }

    public static final void e(String str, String str2, ArrayList arrayList) {
        String obj;
        String t0;
        String obj2 = (str2 == null || (obj = AbstractC1564Pa2.s0(str2).toString()) == null || (t0 = AbstractC1564Pa2.t0(obj, ',', ';', '|')) == null) ? null : AbstractC1564Pa2.s0(t0).toString();
        if (obj2 == null || obj2.length() == 0) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (TX2.b(((C3013bD1) it.next()).a, str)) {
                    return;
                }
            }
        }
        arrayList.add(new C3013bD1(str, obj2));
    }

    public static EnumC3263cD1 f(String str) {
        Object obj;
        String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), ':')).toString();
        if (obj2.length() > 40) {
            return null;
        }
        Iterator it = g.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((C6534pH1) ((C1727Qp1) obj).N).e(obj2)) {
                break;
            }
        }
        C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
        if (c1727Qp1 != null) {
            return (EnumC3263cD1) c1727Qp1.O;
        }
        return null;
    }
}
