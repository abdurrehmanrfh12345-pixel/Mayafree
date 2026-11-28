package defpackage;

import android.icu.text.Transliterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class ZQ1 {
    public static final Set a = AbstractC7835uU1.h(1610, 1740, 1609);
    public static final Set b = AbstractC7835uU1.h(1575, 1570, 1571, 1573);
    public static final Map c = CP0.f(new C1727Qp1((char) 1569, ""), new C1727Qp1((char) 1570, "aa"), new C1727Qp1((char) 1571, "a"), new C1727Qp1((char) 1572, "o"), new C1727Qp1((char) 1573, "i"), new C1727Qp1((char) 1574, "i"), new C1727Qp1((char) 1575, "a"), new C1727Qp1((char) 1576, "b"), new C1727Qp1((char) 1577, "a"), new C1727Qp1((char) 1578, "t"), new C1727Qp1((char) 1579, "s"), new C1727Qp1((char) 1580, "j"), new C1727Qp1((char) 1581, "h"), new C1727Qp1((char) 1582, "kh"), new C1727Qp1((char) 1583, "d"), new C1727Qp1((char) 1584, "z"), new C1727Qp1((char) 1585, "r"), new C1727Qp1((char) 1586, "z"), new C1727Qp1((char) 1587, "s"), new C1727Qp1((char) 1588, "sh"), new C1727Qp1((char) 1589, "s"), new C1727Qp1((char) 1590, "z"), new C1727Qp1((char) 1591, "t"), new C1727Qp1((char) 1592, "z"), new C1727Qp1((char) 1593, ""), new C1727Qp1((char) 1594, "gh"), new C1727Qp1((char) 1601, "f"), new C1727Qp1((char) 1602, "k"), new C1727Qp1((char) 1603, "k"), new C1727Qp1((char) 1604, "l"), new C1727Qp1((char) 1605, "m"), new C1727Qp1((char) 1606, "n"), new C1727Qp1((char) 1607, "h"), new C1727Qp1((char) 1657, "t"), new C1727Qp1((char) 1662, "p"), new C1727Qp1((char) 1670, "ch"), new C1727Qp1((char) 1672, "d"), new C1727Qp1((char) 1681, "r"), new C1727Qp1((char) 1688, "zh"), new C1727Qp1((char) 1705, "k"), new C1727Qp1((char) 1711, "g"), new C1727Qp1((char) 1722, "n"), new C1727Qp1((char) 1726, "h"), new C1727Qp1((char) 1728, "a"), new C1727Qp1((char) 1730, "a"), new C1727Qp1((char) 1731, "t"), new C1727Qp1((char) 1746, "e"), new C1727Qp1((char) 1747, "e"), new C1727Qp1((char) 1614, "a"), new C1727Qp1((char) 1616, "i"), new C1727Qp1((char) 1615, "u"), new C1727Qp1((char) 1648, "a"), new C1727Qp1((char) 1611, ""), new C1727Qp1((char) 1612, ""), new C1727Qp1((char) 1613, ""), new C1727Qp1((char) 1617, ""), new C1727Qp1((char) 1618, ""), new C1727Qp1((char) 1619, ""), new C1727Qp1((char) 1620, ""), new C1727Qp1((char) 1621, ""), new C1727Qp1((char) 1600, ""), new C1727Qp1((char) 1548, " "), new C1727Qp1((char) 1563, " "), new C1727Qp1((char) 1567, " "), new C1727Qp1((char) 1748, " "));

    public static String a(String str) {
        if (str.length() < 2) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != charAt) {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static String b(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        for (int i = 0; i < lowerCase.length(); i++) {
            char charAt = lowerCase.charAt(i);
            if (charAt >= 128 && Character.isLetter(charAt)) {
                return lowerCase;
            }
        }
        StringBuilder sb = new StringBuilder(lowerCase.length());
        int length = lowerCase.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt2 = lowerCase.charAt(i2);
            if (('a' <= charAt2 && charAt2 < '{') || ('0' <= charAt2 && charAt2 < ':')) {
                sb.append(charAt2);
            }
        }
        if (sb.length() == 0) {
            return "";
        }
        for (int i3 = 0; i3 < sb.length(); i3++) {
            char charAt3 = sb.charAt(i3);
            if ('0' > charAt3 || charAt3 >= ':') {
                String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb.toString(), "ph", "f", false), "w", "v", false), "z", "j", false), "q", "k", false), "ck", "k", false), "x", "ks", false), "chh", "C", false), "ch", "C", false);
                StringBuilder sb2 = new StringBuilder(s.length());
                int length2 = s.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    char charAt4 = s.charAt(i4);
                    if (charAt4 == 'c') {
                        int i5 = i4 + 1;
                        char charAt5 = i5 < s.length() ? s.charAt(i5) : ' ';
                        sb2.append((charAt5 == 'e' || charAt5 == 'i' || charAt5 == 'y') ? 's' : 'k');
                    } else {
                        sb2.append(charAt4);
                    }
                }
                String s2 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(sb2.toString(), "C", "ch", false), "sh", "s", false), "ee", "i", false), "ii", "i", false), "oo", "u", false), "uu", "u", false), "aa", "a", false);
                if (s2.length() >= 2 && s2.charAt(s2.length() - 1) == 'y' && !e(s2.charAt(s2.length() - 2))) {
                    s2 = AbstractC1564Pa2.B(1, s2).concat("i");
                }
                String a2 = a(s2);
                return (a2.length() > 2 && a2.charAt(a2.length() - 1) == 'h' && e(a2.charAt(a2.length() - 2))) ? AbstractC1564Pa2.B(1, a2) : a2;
            }
        }
        return sb.toString();
    }

    public static String c(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                String normalize = Normalizer.normalize(str, Normalizer.Form.NFD);
                StringBuilder sb = new StringBuilder(normalize.length());
                int length = normalize.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = normalize.charAt(i2);
                    if (Character.getType(charAt) != 6 || charAt >= 880) {
                        sb.append(charAt);
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static boolean d(char c2) {
        return (1536 <= c2 && c2 < 1792) || (1872 <= c2 && c2 < 1920);
    }

    public static boolean e(char c2) {
        return c2 == 'a' || c2 == 'e' || c2 == 'i' || c2 == 'o' || c2 == 'u';
    }

    public static boolean f(Character ch) {
        return ch != null && (b.contains(ch) || ch.charValue() == 1608 || a.contains(ch) || ch.charValue() == 1746);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String g(String str, JQ1 jq1) {
        Object rk1;
        Object rk12;
        Character ch;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        for (int i = 0; i < lowerCase.length(); i++) {
            if (lowerCase.charAt(i) >= 128) {
                String normalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFC);
                int i2 = 0;
                while (true) {
                    if (i2 >= normalize.length()) {
                        break;
                    }
                    char charAt = normalize.charAt(i2);
                    if (2304 <= charAt && charAt < 3456) {
                        normalize = AbstractC5749m82.e(normalize);
                        break;
                    }
                    i2++;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= normalize.length()) {
                        break;
                    }
                    if (d(normalize.charAt(i3))) {
                        StringBuilder sb = new StringBuilder(normalize.length() + 8);
                        int length = normalize.length();
                        int i4 = 0;
                        while (i4 < length) {
                            char charAt2 = normalize.charAt(i4);
                            if (i4 > 0) {
                                int i5 = i4 - 1;
                                if (d(normalize.charAt(i5))) {
                                    ch = Character.valueOf(normalize.charAt(i5));
                                    i4++;
                                    Character valueOf = (i4 < normalize.length() || !d(normalize.charAt(i4))) ? null : Character.valueOf(normalize.charAt(i4));
                                    if (1632 > charAt2 && charAt2 < 1642) {
                                        sb.append((char) (charAt2 - 1584));
                                    } else if (1776 > charAt2 && charAt2 < 1786) {
                                        sb.append((char) (charAt2 - 1728));
                                    } else if (charAt2 != 1608) {
                                        sb.append((ch == null || f(ch) || f(valueOf)) ? "v" : "o");
                                    } else if (a.contains(Character.valueOf(charAt2))) {
                                        sb.append((ch == null || (valueOf != null && (b.contains(valueOf) || valueOf.charValue() == 1608))) ? "y" : "i");
                                    } else if (charAt2 == 1729) {
                                        sb.append((valueOf != null || ch == null) ? "h" : "a");
                                    } else {
                                        String str2 = (String) c.get(Character.valueOf(charAt2));
                                        if (str2 != null) {
                                            sb.append(str2);
                                        } else if (!d(charAt2)) {
                                            sb.append(charAt2);
                                        }
                                    }
                                }
                            }
                            ch = null;
                            i4++;
                            if (i4 < normalize.length()) {
                            }
                            if (1632 > charAt2) {
                            }
                            if (1776 > charAt2) {
                            }
                            if (charAt2 != 1608) {
                            }
                        }
                        normalize = sb.toString();
                    } else {
                        i3++;
                    }
                }
                String c2 = c(normalize);
                if (jq1 == null) {
                    return c2;
                }
                for (int i6 = 0; i6 < c2.length(); i6++) {
                    char charAt3 = c2.charAt(i6);
                    if (Character.isLetter(charAt3) && charAt3 >= 592) {
                        try {
                            Transliterator transliterator = jq1.a;
                            try {
                                synchronized (transliterator) {
                                    rk12 = transliterator.transliterate(c2);
                                }
                            } catch (Throwable th) {
                                rk12 = new RK1(th);
                            }
                            if (rk12 instanceof RK1) {
                                rk12 = null;
                            }
                            rk1 = (String) rk12;
                        } catch (Throwable th2) {
                            rk1 = new RK1(th2);
                        }
                        String str3 = (String) (rk1 instanceof RK1 ? null : rk1);
                        return str3 != null ? c(str3.toLowerCase(Locale.ROOT)) : c2;
                    }
                }
                return c2;
            }
        }
        return lowerCase;
    }

    public static String h(String str) {
        if (str.length() == 0) {
            return "";
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) >= 128) {
                return "";
            }
        }
        StringBuilder sb = new StringBuilder(str.length());
        sb.append(str.charAt(0));
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (!e(str.charAt(i2)) && str.charAt(i2) != 'y') {
                sb.append(str.charAt(i2));
            }
        }
        return a(sb.toString());
    }

    public static ArrayList i(String str, JQ1 jq1) {
        C1727Qp1 c1727Qp1;
        ArrayList k = k(g(str, jq1));
        ArrayList arrayList = new ArrayList();
        Iterator it = k.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String b2 = b(str2);
            if (b2.length() == 0) {
                c1727Qp1 = null;
            } else {
                StringBuilder sb = new StringBuilder(str2.length());
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                for (int i = 0; i < length; i++) {
                    char charAt = lowerCase.charAt(i);
                    if (Character.isLetterOrDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                c1727Qp1 = new C1727Qp1(b2, sb.toString());
            }
            if (c1727Qp1 != null) {
                arrayList.add(c1727Qp1);
            }
        }
        return arrayList;
    }

    public static ArrayList j(String str, JQ1 jq1) {
        ArrayList k = k(g(str, jq1));
        ArrayList arrayList = new ArrayList(UK.t(k, 10));
        Iterator it = k.iterator();
        while (it.hasNext()) {
            arrayList.add(b((String) it.next()));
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

    public static ArrayList k(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            switch (Character.getType(codePointAt)) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    sb.appendCodePoint(codePointAt);
                    break;
                default:
                    if (sb.length() <= 0) {
                        break;
                    } else {
                        arrayList.add(sb.toString());
                        sb.setLength(0);
                        break;
                    }
            }
            i += Character.charCount(codePointAt);
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
