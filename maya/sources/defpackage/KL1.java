package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class KL1 {
    public static final LL1 a = LL1.a;
    public static final Set b = AbstractC7835uU1.h("st", "nd", "rd", "th", "rs", "s");

    public static String a(int i, String str) {
        int i2;
        if (str.length() <= i) {
            while (i2 < str.length()) {
                char charAt = str.charAt(i2);
                i2 = ('A' <= charAt && charAt < '[') ? i2 + 1 : 0;
            }
            return d(str);
        }
        return null;
    }

    public static boolean b(char c) {
        return '0' <= c && c < ':';
    }

    public static boolean c(char c) {
        return ('a' <= c && c < '{') || ('A' <= c && c < '[');
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length() * 4);
        int length = str.length();
        for (int i = 0; i < length; i++) {
            int lowerCase = Character.toLowerCase(str.charAt(i)) - 'a';
            if (lowerCase >= 0 && lowerCase < 26) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                a.getClass();
                sb.append(LL1.b[lowerCase]);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x032b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3874ef e(String str, boolean z) {
        int i;
        char c;
        String str2;
        int i2;
        char c2;
        int type;
        int type2;
        String a2;
        int i3;
        int length;
        int i4;
        int i5;
        String f;
        int i6;
        char charAt;
        int i7;
        char charAt2;
        int f2;
        int i8 = 6;
        int i9 = 1;
        StringBuilder sb = new StringBuilder(str.length() + 32);
        ArrayList arrayList = new ArrayList(2);
        int length2 = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i10 < length2) {
            char charAt3 = str.charAt(i10);
            if (charAt3 == '[' && (f2 = f(i10, str)) > i10) {
                sb.append((CharSequence) str, i10, f2);
                i10 = f2;
            } else if (c(charAt3) || b(charAt3)) {
                int length3 = str.length();
                int i12 = i10;
                while (i12 < length3) {
                    char charAt4 = str.charAt(i12);
                    if (c(charAt4) || b(charAt4)) {
                        i12 += i9;
                    } else {
                        if ((charAt4 != '.' && charAt4 != '_' && charAt4 != '-') || (i6 = i12 + 1) >= length3 || ((!c(str.charAt(i6)) && !b(str.charAt(i6))) || (charAt4 == '.' && 'A' <= (charAt = str.charAt(i6)) && charAt < '[' && (i7 = i12 + 2) < length3 && 'a' <= (charAt2 = str.charAt(i7)) && charAt2 < '{'))) {
                            break;
                        }
                        i12 = i6;
                    }
                }
                String substring = str.substring(i10, i12);
                int i13 = 0;
                while (true) {
                    if (i13 >= substring.length()) {
                        i = i9;
                        c = ' ';
                        sb.append(substring);
                        break;
                    }
                    if (c(substring.charAt(i13))) {
                        if (z) {
                            int i14 = 0;
                            while (i14 < substring.length() && b(substring.charAt(i14))) {
                                i14 += i9;
                            }
                            if (i14 != 0 && i14 <= i8 && substring.length() == i14 + 2 && substring.charAt(0) != '0') {
                                long parseLong = Long.parseLong(substring.substring(0, i14));
                                String lowerCase = substring.substring(i14).toLowerCase(Locale.ROOT);
                                long j = parseLong % 100;
                                String str3 = "th";
                                if (11 > j || j >= 14) {
                                    long j2 = parseLong % 10;
                                    if (j2 == 1) {
                                        str3 = "st";
                                    } else if (j2 == 2) {
                                        str3 = "nd";
                                    } else if (j2 == 3) {
                                        str3 = "rd";
                                    }
                                }
                                if (lowerCase.equals(str3)) {
                                    str2 = AbstractC7160rn0.j(parseLong);
                                    int i15 = 8;
                                    if (str2 != null) {
                                        LL1 ll1 = a;
                                        ll1.getClass();
                                        String str4 = (String) LL1.c.get(substring.toLowerCase(Locale.ROOT));
                                        if (str4 == null) {
                                            int i16 = 0;
                                            while (true) {
                                                if (i16 >= substring.length()) {
                                                    i2 = i9;
                                                    a2 = a(5, substring);
                                                    break;
                                                }
                                                if (c(substring.charAt(i16))) {
                                                    int i17 = i9;
                                                    i16 += i17;
                                                    i9 = i17;
                                                    i8 = 6;
                                                    i15 = 8;
                                                } else {
                                                    for (int i18 = 0; i18 < substring.length(); i18 += i9) {
                                                        char charAt5 = substring.charAt(i18);
                                                        if (b(charAt5) || charAt5 == '.' || charAt5 == '_') {
                                                            if (AbstractC1564Pa2.K(substring, '.', 0, false, i8) >= 0) {
                                                                char[] cArr = new char[i9];
                                                                cArr[0] = '.';
                                                                List<String> d0 = AbstractC1564Pa2.d0(substring, cArr, 0, i8);
                                                                if (!d0.isEmpty()) {
                                                                    for (String str5 : d0) {
                                                                        if (str5.length() == i9 && c(str5.charAt(0))) {
                                                                        }
                                                                    }
                                                                }
                                                                i3 = i9;
                                                                ArrayList arrayList2 = new ArrayList(i15);
                                                                length = substring.length();
                                                                i4 = 0;
                                                                while (true) {
                                                                    if (i4 >= length) {
                                                                        char charAt6 = substring.charAt(i4);
                                                                        if (c(charAt6)) {
                                                                            int i19 = i4;
                                                                            while (i19 < length && c(substring.charAt(i19))) {
                                                                                i19 += i9;
                                                                            }
                                                                            String substring2 = substring.substring(i4, i19);
                                                                            String lowerCase2 = substring2.toLowerCase(Locale.ROOT);
                                                                            if (i4 > 0 && b(substring.charAt(i4 - i9)) && b.contains(lowerCase2)) {
                                                                                break;
                                                                            }
                                                                            ll1.getClass();
                                                                            String str6 = (String) LL1.c.get(lowerCase2);
                                                                            if (str6 == null && (str6 = a(6, substring2)) == null) {
                                                                                str6 = substring2.length() <= 4 ? d(substring2) : null;
                                                                                if (str6 == null) {
                                                                                    break;
                                                                                }
                                                                            }
                                                                            arrayList2.add(str6);
                                                                            i4 = i19;
                                                                        } else if (b(charAt6)) {
                                                                            int i20 = i4;
                                                                            while (i20 < length && b(substring.charAt(i20))) {
                                                                                i20 += i9;
                                                                            }
                                                                            String substring3 = substring.substring(i4, i20);
                                                                            if (substring3.charAt(0) == '0' || substring3.length() > 4) {
                                                                                i5 = i20;
                                                                                f = AbstractC7160rn0.f(substring3);
                                                                            } else {
                                                                                C6661pn0 c6661pn0 = AbstractC7160rn0.a;
                                                                                i5 = i20;
                                                                                f = AbstractC7160rn0.r(Long.parseLong(substring3), false);
                                                                            }
                                                                            arrayList2.add(f);
                                                                            i4 = i5;
                                                                            i9 = 1;
                                                                        } else {
                                                                            if (charAt6 == '.' && i3 == 0) {
                                                                                ll1.getClass();
                                                                                arrayList2.add("डॉट");
                                                                            }
                                                                            i9 = 1;
                                                                            i4++;
                                                                        }
                                                                    } else {
                                                                        String R = SK.R(arrayList2, " ", null, null, null, 62);
                                                                        if (R.length() > 0) {
                                                                            a2 = R;
                                                                        }
                                                                    }
                                                                }
                                                                a2 = null;
                                                                i2 = 1;
                                                            }
                                                            i3 = 0;
                                                            ArrayList arrayList22 = new ArrayList(i15);
                                                            length = substring.length();
                                                            i4 = 0;
                                                            while (true) {
                                                                if (i4 >= length) {
                                                                }
                                                            }
                                                            a2 = null;
                                                            i2 = 1;
                                                        }
                                                    }
                                                    ArrayList arrayList3 = new ArrayList(3);
                                                    for (String str7 : AbstractC1564Pa2.d0(substring, new char[]{'-'}, 0, 6)) {
                                                        if (str7.length() != 0) {
                                                            ll1.getClass();
                                                            String str8 = (String) LL1.c.get(str7.toLowerCase(Locale.ROOT));
                                                            if (str8 == null && (str8 = a(5, str7)) == null) {
                                                                i2 = 1;
                                                                a2 = null;
                                                                break;
                                                            }
                                                            arrayList3.add(str8);
                                                        }
                                                    }
                                                    String R2 = SK.R(arrayList3, " ", null, null, null, 62);
                                                    a2 = R2.length() > 0 ? R2 : null;
                                                    i2 = 1;
                                                }
                                            }
                                        } else {
                                            i2 = i9;
                                            a2 = str4;
                                        }
                                        str2 = a2;
                                    } else {
                                        i2 = i9;
                                    }
                                    if (str2 != null) {
                                        arrayList.add(substring);
                                        sb.append(substring);
                                        i = i2;
                                        c = ' ';
                                    } else {
                                        i11 += i2;
                                        if (sb.length() > 0) {
                                            char charAt7 = sb.charAt(sb.length() - i2);
                                            if (Character.isLetterOrDigit(charAt7) || (type2 = Character.getType(charAt7)) == 6 || type2 == 8) {
                                                sb.append(' ');
                                            }
                                        }
                                        sb.append(str2);
                                        if (i12 < length2) {
                                            char charAt8 = str.charAt(i12);
                                            if (Character.isLetterOrDigit(charAt8) || (type = Character.getType(charAt8)) == 6 || type == 8) {
                                                c2 = ' ';
                                                sb.append(' ');
                                                i10 = i12;
                                                i8 = 6;
                                                i9 = 1;
                                            }
                                        }
                                        c2 = ' ';
                                        i10 = i12;
                                        i8 = 6;
                                        i9 = 1;
                                    }
                                }
                            }
                        }
                        str2 = null;
                        int i152 = 8;
                        if (str2 != null) {
                        }
                        if (str2 != null) {
                        }
                    } else {
                        int i21 = i9;
                        i13 += i21;
                        i9 = i21;
                        i8 = 6;
                    }
                }
                i9 = i;
                i10 = i12;
                i8 = 6;
            } else {
                sb.append(charAt3);
                i10 += i9;
            }
        }
        return new C3874ef(sb.toString(), i11, arrayList, 6);
    }

    public static int f(int i, String str) {
        int i2 = i + 1;
        int i3 = i2;
        while (i3 < str.length() && (c(str.charAt(i3)) || str.charAt(i3) == '_')) {
            i3++;
        }
        return (i3 <= i2 || i3 >= str.length() || str.charAt(i3) != ']') ? i : i3 + 1;
    }
}
