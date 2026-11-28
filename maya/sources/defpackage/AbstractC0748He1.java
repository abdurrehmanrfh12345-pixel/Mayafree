package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: He1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0748He1 {
    public static final Map a = CP0.f(new C1727Qp1(21, "k"), new C1727Qp1(22, "kh"), new C1727Qp1(23, "g"), new C1727Qp1(24, "gh"), new C1727Qp1(25, "ng"), new C1727Qp1(26, "ch"), new C1727Qp1(27, "chh"), new C1727Qp1(28, "j"), new C1727Qp1(29, "jh"), new C1727Qp1(30, "n"), new C1727Qp1(31, "t"), new C1727Qp1(32, "th"), new C1727Qp1(33, "d"), new C1727Qp1(34, "dh"), new C1727Qp1(35, "n"), new C1727Qp1(36, "t"), new C1727Qp1(37, "th"), new C1727Qp1(38, "d"), new C1727Qp1(39, "dh"), new C1727Qp1(40, "n"), new C1727Qp1(41, "n"), new C1727Qp1(42, "p"), new C1727Qp1(43, "f"), new C1727Qp1(44, "b"), new C1727Qp1(45, "bh"), new C1727Qp1(46, "m"), new C1727Qp1(47, "y"), new C1727Qp1(48, "r"), new C1727Qp1(49, "r"), new C1727Qp1(50, "l"), new C1727Qp1(51, "l"), new C1727Qp1(52, "l"), new C1727Qp1(53, "v"), new C1727Qp1(54, "sh"), new C1727Qp1(55, "sh"), new C1727Qp1(56, "s"), new C1727Qp1(57, "h"), new C1727Qp1(88, "k"), new C1727Qp1(89, "kh"), new C1727Qp1(90, "g"), new C1727Qp1(91, "j"), new C1727Qp1(92, "r"), new C1727Qp1(93, "r"), new C1727Qp1(94, "f"), new C1727Qp1(95, "y"));
    public static final Map b = CP0.f(new C1727Qp1(33, "r"), new C1727Qp1(34, "r"), new C1727Qp1(43, "f"), new C1727Qp1(47, "y"));
    public static final Map c = CP0.f(new C1727Qp1(5, "a"), new C1727Qp1(6, "aa"), new C1727Qp1(7, "i"), new C1727Qp1(8, "ee"), new C1727Qp1(9, "u"), new C1727Qp1(10, "oo"), new C1727Qp1(11, "ri"), new C1727Qp1(13, "e"), new C1727Qp1(14, "e"), new C1727Qp1(15, "e"), new C1727Qp1(16, "ai"), new C1727Qp1(17, "o"), new C1727Qp1(18, "o"), new C1727Qp1(19, "o"), new C1727Qp1(20, "au"));
    public static final Map d = CP0.f(new C1727Qp1(62, "aa"), new C1727Qp1(63, "i"), new C1727Qp1(64, "ee"), new C1727Qp1(65, "u"), new C1727Qp1(66, "oo"), new C1727Qp1(67, "ri"), new C1727Qp1(69, "e"), new C1727Qp1(70, "e"), new C1727Qp1(71, "e"), new C1727Qp1(72, "ai"), new C1727Qp1(73, "o"), new C1727Qp1(74, "o"), new C1727Qp1(75, "o"), new C1727Qp1(76, "au"));
    public static final Set e = AbstractC7835uU1.h(35, 40, 46, 47, 48, 50, 53);
    public static final C0021Ae2 f = new C0021Ae2(C6864qb1.S);
    public static final C0021Ae2 g = new C0021Ae2(C6864qb1.R);
    public static final C0021Ae2 h = new C0021Ae2(C6864qb1.Q);

    public static String a(String str) {
        int i = 0;
        while (true) {
            if (i >= str.length()) {
                break;
            }
            if (str.charAt(i) >= 128) {
                str = Normalizer.normalize(str, Normalizer.Form.NFD);
                break;
            }
            i++;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char lowerCase = Character.toLowerCase(str.charAt(i2));
            if (('a' <= lowerCase && lowerCase < '{') || ('0' <= lowerCase && lowerCase < ':')) {
                sb.append(lowerCase);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 'o') {
                charAt = 'a';
            } else if (charAt == 'v') {
                charAt = 'b';
            } else if (charAt == 'y') {
                charAt = 'j';
            }
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt || Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static int c(String str, int i, int i2, int i3, String str2, int i4, ArrayList arrayList) {
        int i5 = i + 1;
        if (i5 < i2 && !f(str.charAt(i5)) && (str.charAt(i5) & 127) == 60) {
            String str3 = (String) b.get(Integer.valueOf(i4));
            if (str3 != null) {
                str2 = str3;
            }
            i5 = i + 2;
        } else if (i3 == 2432 && i4 == 47 && (!(!arrayList.isEmpty()) || !((C0436Ee1) AbstractC6454oy.d(arrayList, 1)).d)) {
            str2 = "j";
        }
        String str4 = str2;
        while (i5 < i2 && f(str.charAt(i5))) {
            i5++;
        }
        int charAt = i5 < i2 ? str.charAt(i5) & 127 : -1;
        String str5 = (String) d.get(Integer.valueOf(charAt));
        if (str5 != null) {
            arrayList.add(new C0436Ee1(str4, str5, false, false, i4, 12));
        } else {
            if (charAt != 77) {
                arrayList.add(new C0436Ee1(str4, "a", true, false, i4, 8));
                return i5;
            }
            arrayList.add(new C0436Ee1(str4, "", false, true, i4, 4));
        }
        return i5 + 1;
    }

    public static String d(String str) {
        boolean z;
        int i;
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 >= length) {
                break;
            }
            char charAt = str.charAt(i2);
            if (sb.length() <= 0 || sb.charAt(sb.length() - 1) != charAt || e(charAt) || Character.isDigit(charAt)) {
                sb.append(charAt);
            }
            i2++;
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder(sb2.length());
        int i3 = 0;
        while (true) {
            char c2 = 'k';
            if (i3 >= sb2.length()) {
                break;
            }
            char charAt2 = sb2.charAt(i3);
            int i4 = i3 + 1;
            char charAt3 = i4 < sb2.length() ? sb2.charAt(i4) : ' ';
            if (charAt2 == 'c' && charAt3 == 'h') {
                sb3.append('c');
                i3 += 2;
            } else {
                if (charAt2 != 'c') {
                    c2 = charAt2;
                } else if (charAt3 == 'e' || charAt3 == 'i' || charAt3 == 'y') {
                    c2 = 's';
                }
                sb3.append(c2);
                i3 = i4;
            }
        }
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb3.toString(), "sh", "s", false), "kh", "k", false), "gh", "g", false), "jh", "j", false), "th", "t", false), "dh", "d", false), "bh", "b", false), "ph", "f", false), "x", "ks", false).replace('q', 'k').replace('z', 'j'), "aa", "a", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false);
        StringBuilder sb4 = new StringBuilder(s.length());
        int i5 = 0;
        while (i5 < s.length()) {
            char charAt4 = s.charAt(i5);
            int i6 = i5 + 1;
            char charAt5 = i6 < s.length() ? s.charAt(i6) : ' ';
            int i7 = i5 + 2;
            char charAt6 = i7 < s.length() ? s.charAt(i7) : ' ';
            boolean z3 = i7 == s.length() ? z : z2;
            boolean z4 = (e(charAt6) || charAt6 == 'y') ? z2 : z;
            if ((charAt4 == 'a' || charAt4 == 'e') && ((charAt5 == 'i' || charAt5 == 'y') && z4)) {
                sb4.append('e');
                i5 = i7;
                z2 = false;
            } else {
                if ((charAt4 == 'a' || charAt4 == 'o') && ((charAt5 == 'u' || charAt5 == 'w') && z4)) {
                    sb4.append('o');
                } else if (charAt4 == 'o' && ((charAt5 == 'i' || charAt5 == 'y') && z3)) {
                    sb4.append('e');
                } else if ((charAt4 == 'a' || charAt4 == 'e') && charAt5 == 'o' && z3 && i5 > 0) {
                    sb4.append(charAt4);
                    sb4.append('v');
                } else {
                    if (charAt4 == 'e' && charAt5 == 'r' && z4) {
                        if (z3) {
                            for (int i8 = 0; i8 < sb4.length(); i8++) {
                                if (!e(sb4.charAt(i8))) {
                                }
                            }
                        }
                        sb4.append("ar");
                    }
                    sb4.append(charAt4);
                    i5 = i6;
                    z2 = false;
                    z = true;
                }
                i5 = i7;
                z2 = false;
                z = true;
            }
        }
        String replace = sb4.toString().replace('w', 'v');
        StringBuilder sb5 = new StringBuilder(replace.length());
        int length2 = replace.length();
        int i9 = 0;
        while (i9 < length2) {
            char charAt7 = replace.charAt(i9);
            if (charAt7 != 'y') {
                sb5.append(charAt7);
            } else {
                char charAt8 = i9 > 0 ? replace.charAt(i9 - 1) : ' ';
                int i10 = i9 + 1;
                char charAt9 = i10 < replace.length() ? replace.charAt(i10) : ' ';
                if (i9 == 0) {
                    sb5.append(charAt7);
                } else if (i9 == replace.length() - 1 || !e(charAt8)) {
                    sb5.append('i');
                } else if (charAt8 != 'i' || !e(charAt9)) {
                    sb5.append(charAt7);
                }
            }
            i9++;
        }
        String sb6 = sb5.toString();
        if (sb6.length() > 3) {
            i = 0;
            if (AbstractC2396Xa2.m(sb6, "ie", false)) {
                sb6 = sb6.substring(0, sb6.length() - 1);
            }
        } else {
            i = 0;
        }
        StringBuilder sb7 = new StringBuilder(sb6.length());
        int length3 = sb6.length();
        while (i < length3) {
            char charAt10 = sb6.charAt(i);
            i++;
            char charAt11 = i < sb6.length() ? sb6.charAt(i) : ' ';
            if (charAt10 == 'm' && (charAt11 == 'p' || charAt11 == 'b' || charAt11 == 'f')) {
                charAt10 = 'n';
            }
            if (sb7.length() == 0 || sb7.charAt(sb7.length() - 1) != charAt10 || Character.isDigit(charAt10)) {
                sb7.append(charAt10);
            }
        }
        if (sb7.length() >= 5 && sb7.charAt(sb7.length() - 1) == 'h' && e(sb7.charAt(sb7.length() - 2))) {
            sb7.setLength(sb7.length() - 1);
        }
        return sb7.toString();
    }

    public static boolean e(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    public static boolean f(char c2) {
        return c2 == 8205 || c2 == 8204;
    }

    /* JADX WARN: Code restructure failed: missing block: B:136:0x0248, code lost:
    
        if (defpackage.AbstractC0748He1.e.contains(java.lang.Integer.valueOf(r6.e)) != false) goto L119;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String g(String str) {
        int i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            char c2 = 2304;
            if (2304 <= charAt) {
                char c3 = 3456;
                if (charAt < 3456) {
                    StringBuilder sb = new StringBuilder(str.length() + 8);
                    int length = str.length();
                    int i3 = 0;
                    while (i3 < length) {
                        char charAt2 = str.charAt(i3);
                        int i4 = (c2 > charAt2 || charAt2 >= c3) ? -1 : charAt2 & 65408;
                        if (i4 < 0) {
                            i3 = AbstractC5894mj.c(str, i3, sb, i3, 1);
                        } else {
                            int i5 = i3;
                            while (i5 < length) {
                                char charAt3 = str.charAt(i5);
                                if (((c2 > charAt3 || charAt3 >= c3) ? -1 : charAt3 & 65408) != i4 && (!f(str.charAt(i5)) || i5 <= i3)) {
                                    break;
                                }
                                i5++;
                            }
                            ArrayList arrayList = new ArrayList();
                            int i6 = i3;
                            while (i6 < i5) {
                                char charAt4 = str.charAt(i6);
                                if (!f(charAt4)) {
                                    int i7 = charAt4 & 127;
                                    if (i4 == 2432) {
                                        if (i7 == 78) {
                                            arrayList.add(new C0436Ee1("t", "", false, true, 36, 4));
                                        } else if (i7 == 112) {
                                            i6 = c(str, i6, i5, i4, "r", 48, arrayList);
                                        } else if (i7 == 113) {
                                            i6 = c(str, i6, i5, i4, "v", 53, arrayList);
                                        }
                                    }
                                    if (i4 == 2560) {
                                        if (i7 == 112) {
                                            arrayList.add(new C0436Ee1("n", "", false, false, 0, 28));
                                        } else if (i7 == 113) {
                                        }
                                    }
                                    String str2 = (String) a.get(Integer.valueOf(i7));
                                    if (str2 != null) {
                                        i6 = (i7 == 28 && (i = i6 + 2) < i5 && (str.charAt(i6 + 1) & 127) == 77 && (str.charAt(i) & 127) == 30) ? c(str, i, i5, i4, "gy", 30, arrayList) : c(str, i6, i5, i4, str2, i7, arrayList);
                                    } else {
                                        String str3 = (String) c.get(Integer.valueOf(i7));
                                        if (str3 == null) {
                                            str3 = (String) d.get(Integer.valueOf(i7));
                                        }
                                        String str4 = str3;
                                        if (str4 != null) {
                                            arrayList.add(new C0436Ee1("", str4, false, false, 0, 28));
                                        } else if (i7 == 2) {
                                            int i8 = i6 + 1;
                                            if (i8 >= i5 || f(str.charAt(i8)) || (str.charAt(i8) & 127) != 57) {
                                                arrayList.add(new C0436Ee1((i4 != 2432 || i8 < i5) ? "n" : "ng", "", false, false, 0, 28));
                                            } else {
                                                i6 = c(str, i8, i5, i4, "ng", 23, arrayList);
                                            }
                                        } else if (i7 == 1) {
                                            if (i4 != 2432 && i6 + 1 < i5) {
                                                arrayList.add(new C0436Ee1("n", "", false, false, 0, 28));
                                            }
                                        } else if (i7 != 3 && i7 != 77 && i7 != 60) {
                                            if (102 > i7 || i7 >= 112) {
                                                arrayList.add(new C0436Ee1(" ", "", false, false, 0, 28));
                                            } else {
                                                arrayList.add(new C0436Ee1(String.valueOf((char) (i7 - 54)), "", false, false, 0, 28));
                                            }
                                        }
                                        i6++;
                                    }
                                }
                                i6++;
                            }
                            if (i4 < 2944) {
                                int size = arrayList.size();
                                int i9 = size - 1;
                                if (i9 > 0 && ((C0436Ee1) arrayList.get(i9)).c) {
                                    C0436Ee1 c0436Ee1 = (C0436Ee1) arrayList.get(i9);
                                    if (((C0436Ee1) arrayList.get(size - 2)).d) {
                                        if (i4 != 2432 && i4 != 2816) {
                                        }
                                    }
                                    c0436Ee1.b = "";
                                    c0436Ee1.c = false;
                                }
                                if (i4 != 2432 && i4 != 2816) {
                                    for (int i10 = size - 2; i10 > 0; i10--) {
                                        C0436Ee1 c0436Ee12 = (C0436Ee1) arrayList.get(i10);
                                        if (c0436Ee12.c && c0436Ee12.e >= 0 && ((C0436Ee1) arrayList.get(i10 - 1)).b.length() != 0) {
                                            int i11 = i10 + 1;
                                            if (((C0436Ee1) arrayList.get(i11)).e >= 0 && !((C0436Ee1) arrayList.get(i11)).f) {
                                                while (i11 < i9 && ((C0436Ee1) arrayList.get(i11)).d) {
                                                    int i12 = i11 + 1;
                                                    if (((C0436Ee1) arrayList.get(i12)).e < 0) {
                                                        break;
                                                    }
                                                    i11 = i12;
                                                }
                                                if (((C0436Ee1) arrayList.get(i11)).b.length() != 0) {
                                                    c0436Ee12.b = "";
                                                    c0436Ee12.c = false;
                                                    c0436Ee12.f = true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                C0436Ee1 c0436Ee13 = (C0436Ee1) it.next();
                                sb.append(c0436Ee13.a);
                                sb.append(c0436Ee13.b);
                            }
                            i3 = i5;
                            c2 = 2304;
                            c3 = 3456;
                        }
                    }
                    return sb.toString();
                }
            }
        }
        return str;
    }

    public static boolean h(List list, List list2) {
        if (list.isEmpty() || list.size() > list2.size()) {
            return false;
        }
        Iterable k = TK.k(list);
        if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
            C8954yy0 it = k.iterator();
            while (it.P) {
                int a2 = it.a();
                if (!l((C0540Fe1) list.get(a2), (C0540Fe1) list2.get(a2), true)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static RQ i(C0540Fe1 c0540Fe1) {
        List list = SQ.a;
        RQ c2 = SQ.c(c0540Fe1.b);
        if (c2 != null) {
            return c2;
        }
        int i = c0540Fe1.d;
        if (i == 0 || i == 1) {
            return null;
        }
        String str = c0540Fe1.c;
        if (str.length() < 3) {
            return null;
        }
        return (RQ) ((Map) f.getValue()).get(str);
    }

    public static boolean j(List list, List list2, boolean z) {
        if (list.isEmpty() || list2.isEmpty()) {
            return false;
        }
        if (list.size() == list2.size()) {
            Iterable k = TK.k(list);
            if (!(k instanceof Collection) || !((Collection) k).isEmpty()) {
                C8954yy0 it = k.iterator();
                while (it.P) {
                    int a2 = it.a();
                    if (!l((C0540Fe1) list.get(a2), (C0540Fe1) list2.get(a2), z)) {
                        return false;
                    }
                }
            }
            return true;
        }
        String R = SK.R(list, "", null, null, C0644Ge1.P, 30);
        if (R.length() >= 2 && R.equals(SK.R(list2, "", null, null, C3995f81.q0, 30))) {
            return true;
        }
        if (z && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C0540Fe1 c0540Fe1 = (C0540Fe1) it2.next();
                if (!list2.isEmpty()) {
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        if (c0540Fe1.d == ((C0540Fe1) it3.next()).d) {
                            return false;
                        }
                    }
                }
            }
        }
        String R2 = SK.R(list, "", null, null, C3995f81.s0, 30);
        return R2.length() >= 2 && R2.equals(SK.R(list2, "", null, null, C3995f81.r0, 30));
    }

    public static boolean k(String str, String str2) {
        if (str.length() < 4 || str2.length() < 4) {
            return false;
        }
        String n = n(str);
        return n.length() >= 3 && n.equals(n(str2));
    }

    public static boolean l(C0540Fe1 c0540Fe1, C0540Fe1 c0540Fe12, boolean z) {
        if (TX2.b(c0540Fe1.b, c0540Fe12.b)) {
            return true;
        }
        int i = c0540Fe1.d;
        int i2 = c0540Fe12.d;
        if ((z && i == i2) || i == 1 || i2 == 1) {
            return false;
        }
        RQ i3 = i(c0540Fe1);
        RQ i4 = i(c0540Fe12);
        String str = c0540Fe1.c;
        String str2 = c0540Fe12.c;
        if (i3 == null && i4 == null) {
            if (TX2.b(str, str2)) {
                return true;
            }
            if (i != 2432 && i2 != 2432) {
                return k(str, str2);
            }
            String b2 = b(str);
            String b3 = b(str2);
            return b2.equals(b3) || k(b2, b3);
        }
        if (i3 != i4) {
            return false;
        }
        if (TX2.b(str, str2)) {
            return true;
        }
        if (str.length() == str2.length() && str.length() >= 3) {
            int length = str.length();
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i5 < length) {
                    if (str.charAt(i5) != str2.charAt(i5) && (!e(str.charAt(i5)) || !e(str2.charAt(i5)) || (i6 = i6 + 1) > 1)) {
                        break;
                    }
                    i5++;
                } else if (i6 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i <= str.length()) {
            int codePointAt = i < str.length() ? str.codePointAt(i) : -1;
            int type = codePointAt >= 0 ? Character.getType(codePointAt) : -1;
            int i2 = 1;
            boolean z = type == 6 || type == 8 || type == 7;
            if (codePointAt >= 0 && Character.isLetterOrDigit(codePointAt)) {
                sb.appendCodePoint(codePointAt);
            } else if (codePointAt < 0 || !z) {
                if (codePointAt != 8205 && codePointAt != 8204 && sb.length() > 0) {
                    arrayList.add(sb.toString());
                    sb.setLength(0);
                }
            } else if (sb.length() > 0) {
                sb.appendCodePoint(codePointAt);
            }
            if (codePointAt >= 0) {
                i2 = Character.charCount(codePointAt);
            }
            i += i2;
        }
        return arrayList;
    }

    public static String n(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (str.charAt(i) != 'a' || i <= 0 || i >= str.length() - 1) {
                sb.append(str.charAt(i));
            }
        }
        int length2 = sb.length() - 1;
        for (int i2 = 0; i2 < length2; i2++) {
            if (sb.charAt(i2) == 'm') {
                int i3 = i2 + 1;
                if (sb.charAt(i3) == 'p' || sb.charAt(i3) == 'b' || sb.charAt(i3) == 'f') {
                    sb.setCharAt(i2, 'n');
                }
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0106, code lost:
    
        if (r2 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0109, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0123, code lost:
    
        if (r2 == null) goto L86;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0540Fe1 o(String str) {
        int i;
        int i2;
        String str2;
        String str3;
        int i3;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        int i4 = 2;
        while (true) {
            i = 0;
            if (i4 >= length) {
                break;
            }
            if (lowerCase.charAt(i4) == lowerCase.charAt(i4 - 1) && lowerCase.charAt(i4) == lowerCase.charAt(i4 - 2) && Character.isLetter(lowerCase.charAt(i4))) {
                StringBuilder sb = new StringBuilder(lowerCase.length());
                for (int i5 = 0; i5 < lowerCase.length(); i5 = i3) {
                    i3 = i5;
                    while (i3 < lowerCase.length() && lowerCase.charAt(i3) == lowerCase.charAt(i5)) {
                        i3++;
                    }
                    if (i3 - i5 < 3 || !Character.isLetter(lowerCase.charAt(i5))) {
                        sb.append((CharSequence) lowerCase, i5, i3);
                    } else {
                        sb.append(lowerCase.charAt(i5));
                    }
                }
                lowerCase = sb.toString();
            } else {
                i4++;
            }
        }
        int length2 = lowerCase.length();
        int i6 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            if (i6 < length2) {
                char charAt = lowerCase.charAt(i6);
                if (2304 > charAt || charAt >= 3456) {
                    if ((1536 <= charAt && charAt < 1920) || ((2208 <= charAt && charAt < 2304) || (64336 <= charAt && charAt < 65280))) {
                        z = true;
                    } else if (Character.isLetter(charAt) && charAt >= 592) {
                        z3 = true;
                    } else if (Character.isLetterOrDigit(charAt)) {
                        z2 = true;
                    }
                    i6++;
                } else {
                    i2 = (2304 > charAt || charAt >= 3456) ? -1 : charAt & 65408;
                }
            } else {
                if (z) {
                    i = 1;
                } else if (!z2 && z3) {
                    i = -1;
                }
                i2 = i;
            }
        }
        if (i2 != -1) {
            C0021Ae2 c0021Ae2 = h;
            if (i2 == 0) {
                str2 = d(a(lowerCase));
                str3 = (String) ((Map) c0021Ae2.getValue()).get(str2);
            } else if (i2 != 1) {
                str2 = d(a(g(lowerCase)));
                String str4 = (String) ((Map) g.getValue()).get(str2);
                if (str4 == null) {
                    str3 = (String) ((Map) c0021Ae2.getValue()).get(str2);
                } else {
                    str2 = str4;
                }
            } else {
                str2 = lowerCase;
            }
        } else {
            str2 = "";
        }
        if (str2.length() == 0) {
            return null;
        }
        return new C0540Fe1(i2, str, lowerCase, str2);
    }

    public static List p(String str) {
        if (str.length() == 0) {
            return H30.N;
        }
        ArrayList m = m(Normalizer.normalize(str, Normalizer.Form.NFKC));
        ArrayList arrayList = new ArrayList();
        Iterator it = m.iterator();
        while (it.hasNext()) {
            C0540Fe1 o = o((String) it.next());
            if (o != null) {
                arrayList.add(o);
            }
        }
        return arrayList;
    }
}
