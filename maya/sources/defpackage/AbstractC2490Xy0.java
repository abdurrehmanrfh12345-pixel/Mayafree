package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Xy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2490Xy0 {
    public static final List a = TK.m("CLOCK", "SCREEN", "SYSTEM", "SESSION CONTEXT", "PROACTIVE", "USER", "MEMORY", "LANGUAGE REMINDER", "DUET", "CAMERA FACES", "WHATSAPP CHAT", "TOOL KA NATEEJA", "BATTERY");
    public static final Set b = AbstractC7835uU1.h("monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "mon", "tue", "tues", "wed", "thu", "thur", "thurs", "fri", "sat", "sun");
    public static final Set c = AbstractC7835uU1.h("jan", "feb", "mar", "apr", "may", "jun", "jul", "aug", "sep", "sept", "oct", "nov", "dec", "january", "february", "march", "april", "june", "july", "august", "september", "october", "november", "december");
    public static final Set d = AbstractC7835uU1.h('*', '_', '`', '~', '>', '#', '-', 8226, '\"', 8220, 8216, '\'', '(', 171);
    public static final Set e = AbstractC7835uU1.h('*', '_', '`', '~', '\"', 8221, 8217, '\'', ')', 187);

    public static int a(String str, int i, boolean z) {
        int i2;
        int d2 = d(i, str);
        if (!str.regionMatches(true, d2, "isi ko use karo", 0, 15)) {
            return i;
        }
        while (d2 < str.length() && str.charAt(d2) != '\n' && (str.charAt(d2) != '.' || ((i2 = d2 + 1) < str.length() && str.charAt(i2) != ' '))) {
            d2++;
        }
        if (d2 < str.length()) {
            return str.charAt(d2) == '.' ? d2 + 1 : d2;
        }
        if (z) {
            return -2;
        }
        return str.length();
    }

    public static boolean b(StringBuilder sb) {
        int length = sb.length();
        while (length > 0) {
            int i = length - 1;
            if (sb.charAt(i) != ' ' && sb.charAt(i) != '\t') {
                break;
            }
            length--;
        }
        int i2 = length;
        while (i2 > 0) {
            int i3 = i2 - 1;
            if (!d.contains(Character.valueOf(sb.charAt(i3))) && sb.charAt(i3) != ' ' && sb.charAt(i3) != '\t') {
                break;
            }
            i2--;
        }
        while (i2 < length && (sb.charAt(i2) == ' ' || sb.charAt(i2) == '\t')) {
            i2++;
        }
        if (i2 >= length) {
            return false;
        }
        sb.setLength(i2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:201:0x022a, code lost:
    
        if (r2 == false) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0232, code lost:
    
        if ((r0 + 1) < r30.length()) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0234, code lost:
    
        if (r31 == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x02bd, code lost:
    
        r5 = a(r30, r5, r31);
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x02c2, code lost:
    
        r5 = a(r30, r5, r31);
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String c(String str, boolean z) {
        char c2;
        char c3;
        char c4;
        Object obj;
        int i;
        int i2;
        int i3;
        int i4;
        char charAt;
        char c5 = '[';
        if (AbstractC1564Pa2.K(str, '[', 0, false, 6) < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i5 = 0;
        boolean z2 = false;
        while (true) {
            if (i5 >= str.length()) {
                break;
            }
            char charAt2 = str.charAt(i5);
            if (charAt2 == c5) {
                int length = sb.length() - 1;
                while (true) {
                    c2 = ' ';
                    if (length < 0) {
                        break;
                    }
                    if (sb.charAt(length) != ' ' && sb.charAt(length) != '\t') {
                        if (!d.contains(Character.valueOf(sb.charAt(length)))) {
                            char charAt3 = sb.charAt(length);
                            if (!Character.isSurrogate(charAt3) && ((9728 > charAt3 || charAt3 >= 10176) && charAt3 != 65039 && charAt3 != 8205)) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    length--;
                }
                char c6 = '.';
                char c7 = '\n';
                if (length < 0 || (charAt = sb.charAt(length)) == '.' || charAt == '!' || charAt == '?' || charAt == '\n' || charAt == '\r' || charAt == 2404) {
                    int i6 = i5 + 1;
                    while (i6 < str.length() && str.charAt(i6) == ' ') {
                        i6++;
                    }
                    List<String> list = a;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c3 = c7;
                            c4 = c2;
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        String str2 = (String) obj;
                        int i7 = i6;
                        c3 = c7;
                        char c8 = c6;
                        c4 = c2;
                        if (str.regionMatches(true, i7, str2, 0, str2.length())) {
                            i6 = i7;
                            int length2 = str2.length() + i6;
                            if (length2 >= str.length() || !Character.isLetter(str.charAt(length2))) {
                                break;
                            }
                        } else {
                            i6 = i7;
                        }
                        c7 = c3;
                        c6 = c8;
                        c2 = c4;
                    }
                    String str3 = (String) obj;
                    int i8 = -1;
                    if (str3 == null) {
                        if (z) {
                            String substring = str.substring(i6);
                            if (substring.length() != 0) {
                                if (!list.isEmpty()) {
                                    for (String str4 : list) {
                                        if (str4.length() <= substring.length() || !str4.regionMatches(true, 0, substring, 0, substring.length())) {
                                        }
                                    }
                                }
                            }
                            i = -2;
                            i8 = -2;
                            if (i8 == i) {
                                b(sb);
                                break;
                            }
                            if (i8 > i5) {
                                if (b(sb)) {
                                    while (i8 < str.length()) {
                                        if (!e.contains(Character.valueOf(str.charAt(i8)))) {
                                            break;
                                        }
                                        i8++;
                                    }
                                }
                                i5 = i8;
                                while (i5 < str.length()) {
                                    if (str.charAt(i5) != c4 && str.charAt(i5) != '\t') {
                                        if (!AbstractC2396Xa2.p(sb)) {
                                            break;
                                        }
                                        if (str.charAt(i5) != '\n') {
                                            if (str.charAt(i5) != '\r') {
                                                break;
                                            }
                                            i5++;
                                        }
                                        i5++;
                                    }
                                    i5++;
                                }
                                c5 = '[';
                                z2 = true;
                            }
                        }
                        i = -2;
                        if (i8 == i) {
                        }
                    } else {
                        int length3 = str3.length() + i6;
                        while (length3 < str.length() && str.charAt(length3) != ']') {
                            if (str.charAt(length3) == c3 || length3 - i5 > 200) {
                                break;
                            }
                            length3++;
                        }
                        if (length3 >= str.length()) {
                            if (z) {
                                i8 = -2;
                            }
                            i = -2;
                            if (i8 == i) {
                            }
                        } else {
                            int i9 = length3 + 1;
                            if (str3.equals("CLOCK")) {
                                int d2 = d(i9, str);
                                int length4 = str.length() - d2;
                                if (!z || 1 > length4 || length4 >= 17) {
                                    i2 = i9;
                                } else {
                                    i2 = i9;
                                    if ("abhi ka sahi time".regionMatches(true, 0, str, d2, length4)) {
                                        i3 = -2;
                                        i8 = i3;
                                    }
                                }
                                if (str.regionMatches(true, d2, "abhi ka sahi time", 0, 17)) {
                                    int d3 = d(d2 + 17, str);
                                    d2 = (d3 >= str.length() || str.charAt(d3) != ':') ? d3 : d(d3 + 1, str);
                                }
                                int i10 = d2;
                                i3 = i10;
                                boolean z3 = false;
                                boolean z4 = false;
                                while (true) {
                                    if (i10 < str.length()) {
                                        char charAt4 = str.charAt(i10);
                                        if (Character.isDigit(charAt4) && charAt4 < 128) {
                                            while (i10 < str.length() && Character.isDigit(str.charAt(i10))) {
                                                i10++;
                                            }
                                            i3 = i10;
                                            z3 = true;
                                        } else if (charAt4 == ':' && z3 && (i4 = i10 + 1) < str.length() && Character.isDigit(str.charAt(i4))) {
                                            i10 = i4;
                                            z4 = true;
                                        } else if (charAt4 != ',' && charAt4 != c4) {
                                            if (!Character.isLetter(charAt4) || charAt4 >= 128) {
                                                break;
                                            }
                                            int i11 = i10;
                                            while (i11 < str.length() && Character.isLetter(str.charAt(i11)) && str.charAt(i11) < 128) {
                                                i11++;
                                            }
                                            if (i11 >= str.length() && z) {
                                                break;
                                            }
                                            String lowerCase = str.substring(i10, i11).toLowerCase(Locale.ROOT);
                                            if ((lowerCase.equals("am") || lowerCase.equals("pm")) && z3) {
                                                if (i11 < str.length() && str.charAt(i11) == '.') {
                                                    i11++;
                                                }
                                                i3 = a(str, i11, z);
                                            } else {
                                                if (z4 || !(b.contains(lowerCase) || c.contains(lowerCase))) {
                                                    break;
                                                }
                                                i10 = i11;
                                                i3 = i10;
                                                z3 = false;
                                            }
                                        } else {
                                            i10++;
                                        }
                                    } else if (!z || i10 <= i2) {
                                        i3 = a(str, i3, z);
                                    }
                                    if (i8 == i) {
                                    }
                                }
                                i3 = -2;
                                i8 = i3;
                            } else {
                                i8 = i9;
                            }
                            i = -2;
                            if (i8 == i) {
                            }
                        }
                    }
                }
            }
            sb.append(charAt2);
            i5++;
            c5 = '[';
        }
        return (z2 || sb.length() != str.length()) ? sb.toString() : str;
    }

    public static int d(int i, String str) {
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
            i++;
        }
        return i;
    }
}
