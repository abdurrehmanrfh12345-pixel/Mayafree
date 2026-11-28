package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: Nm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404Nm2 {
    public static volatile InterfaceC0543Ff0 c;
    public static final Set a = AbstractC7835uU1.h("search_web", "find_tool", "get_current_time", "read_screen_elements", "get_weather", "get_battery_status");
    public static volatile C3874ef b = new C3874ef(H30.N);
    public static final AtomicInteger d = new AtomicInteger(0);
    public static final List e = TK.m("call", "function", "tool", "respon", "repons", "result", "declar", "output");
    public static final List f = TK.m("respon", "repons", "result", "output");
    public static final Set g = AbstractC7835uU1.h("call", "calling", "function", "function_", "functioncall", "function_call", "tool_code", "tool_call", "tool", "to");
    public static final List h = TK.m("<tool_code>", "</tool_code>", "<tool_call>", "</tool_call>", "<function_calls>", "</function_calls>", "<tool_name>", "{tool_code}");
    public static final List i = TK.m("whatsapp", "youtube", "phonepe", "chatgpt", "capcut", "tradingview", "linkedin", "paypal", "tiktok", "iphone", "ipad", "icloud", "gpay", "jiosaavn", "jiocinema", "jiohotstar", "makemytrip", "freefire", "playstore", "powerpoint", "javascript", "github", "openai", "deepseek", "paytm", "bookmyshow", "truecaller", "sharechat", "pubg", "macbook", "airpods", "onedrive", "onenote", "mxplayer", "kinemaster", "picsart", "inshot", "blinkit", "bigbasket", "irctc", "digilocker", "tataplay", "gamepad", "wifi");

    public static void a(int i2, int i3, String str, StringBuilder sb) {
        if (sb.length() > 0 && !AbstractC5857mZ2.c(AbstractC1564Pa2.N(sb)) && i2 < i3 && !AbstractC5857mZ2.c(str.charAt(i2))) {
            sb.append(' ');
        }
        sb.append((CharSequence) str, i2, i3);
    }

    public static boolean b(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[');
    }

    public static boolean c(String str) {
        if (!TX2.b(str, "cal")) {
            List list = e;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(str, (String) it.next(), false)) {
                }
            }
            return false;
        }
        return true;
    }

    public static Integer d(int i2, String str) {
        int min = Math.min(str.length(), i2 + 400);
        int i3 = 0;
        while (i2 < min) {
            char charAt = str.charAt(i2);
            if (charAt == '(') {
                i3++;
            } else if (charAt == ')') {
                i3--;
                if (i3 == 0) {
                    return Integer.valueOf(i2);
                }
            } else if (charAt == '\n') {
                return null;
            }
            i2++;
        }
        return null;
    }

    public static String e(C3874ef c3874ef, String str, boolean z) {
        C1300Mm2 c1300Mm2;
        int i2;
        if (!l(str)) {
            return str;
        }
        List j = j(c3874ef, str, z);
        int i3 = -1;
        if (z) {
            int length = str.length();
            int i4 = length;
            while (i4 > 0 && h(str.charAt(i4 - 1))) {
                i4--;
            }
            String substring = str.substring(i4, length);
            if (substring.length() <= 0 || (!((HashSet) c3874ef.P).contains(substring) && (((HashSet) c3874ef.Q).contains(substring) || ((HashSet) c3874ef.P).size() == 0))) {
                if (i4 > 0 && str.charAt(i4 - 1) == '`') {
                    i4--;
                }
                if (i4 > 0 && str.charAt(i4 - 1) == ' ' && substring.length() > 0) {
                    i4--;
                }
                int i5 = 0;
                while (i4 > 0 && str.charAt(i4 - 1) == ':' && i5 < 2) {
                    i4--;
                    i5++;
                }
                int i6 = i4;
                while (i6 > 0) {
                    int i7 = i6 - 1;
                    if ((!b(str.charAt(i7)) && str.charAt(i7) != '_') || i4 - i6 >= 24) {
                        break;
                    }
                    i6--;
                }
                if (c(str.substring(i6, i4).toLowerCase(Locale.ROOT))) {
                    i3 = i6;
                }
            }
        }
        if (j.isEmpty() && i3 < 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        if (i3 < 0) {
            i3 = str.length();
        }
        Iterator it = j.iterator();
        int i8 = 0;
        while (it.hasNext() && (i2 = (c1300Mm2 = (C1300Mm2) it.next()).a) < i3) {
            if (i2 > i8) {
                a(i8, i2, str, sb);
            }
            i8 = Math.max(i8, Math.min(c1300Mm2.b, i3));
        }
        if (i8 < i3) {
            a(i8, i3, str, sb);
        }
        StringBuilder sb2 = new StringBuilder(sb.length());
        boolean z2 = false;
        for (int i9 = 0; i9 < sb.length(); i9++) {
            char charAt = sb.charAt(i9);
            if (charAt == ' ' || charAt == '\t') {
                if (!z2) {
                    sb2.append(' ');
                }
                z2 = true;
            } else {
                sb2.append(charAt);
                z2 = false;
            }
        }
        return AbstractC4244g8.l(sb2);
    }

    public static void f(Exception exc) {
        if (d.incrementAndGet() <= 3) {
            try {
                InterfaceC0543Ff0 interfaceC0543Ff0 = c;
                if (interfaceC0543Ff0 != null) {
                    interfaceC0543Ff0.l(exc);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean g(int i2, String str, int i3) {
        char charAt;
        int i4 = i2;
        while (i4 < i3 && (('a' <= (charAt = str.charAt(i4)) && charAt < '{') || str.charAt(i4) == '_')) {
            i4++;
        }
        if (i4 <= i2 || i4 >= i3 || str.charAt(i4) != ':') {
            return false;
        }
        return (i4 - i2 <= 12) | AbstractC1564Pa2.y(str.substring(i2, i4), '_');
    }

    public static boolean h(char c2) {
        return ('a' <= c2 && c2 < '{') || ('0' <= c2 && c2 < ':') || c2 == '_';
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x010b, code lost:
    
        if (r9 < 3456) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int i(int i2, int i3, String str, boolean z) {
        char charAt;
        int i4 = i3 - 1;
        int i5 = i2;
        int i6 = i5;
        while (i5 < i4) {
            if (str.charAt(i5) == ',') {
                int i7 = i5 + 1;
                if (g(i7, str, i3)) {
                    i6 = i7;
                }
            }
            i5++;
        }
        int i8 = i6 + 1;
        loop1: while (true) {
            if (i8 >= i3) {
                if (z) {
                    return i3;
                }
                while (i6 < i4) {
                    char charAt2 = str.charAt(i6);
                    if (charAt2 == '\n') {
                        return i6 + 1;
                    }
                    if ((charAt2 == ',' || charAt2 == '.' || charAt2 == '?' || charAt2 == '!' || charAt2 == 2404) && str.charAt(i6 + 1) == ' ') {
                        if (charAt2 == ',') {
                            int i9 = i6 + 2;
                            if (g(i9, str, i3)) {
                                i6 = i9;
                            }
                        }
                        return i6 + 2;
                    }
                    i6++;
                }
                return i3;
            }
            char charAt3 = str.charAt(i8);
            char charAt4 = str.charAt(i8 - 1);
            boolean z2 = 'A' <= charAt3 && charAt3 < '[';
            if (charAt4 == '\"' || charAt4 == '\'') {
                if (i8 >= 2) {
                    int i10 = i8 - 2;
                    if (str.charAt(i10) == ' ') {
                        continue;
                    } else if (str.charAt(i10) == ':') {
                        continue;
                    } else if (str.charAt(i10) == ',') {
                        continue;
                    } else if (str.charAt(i10) == '{') {
                        continue;
                    } else if (str.charAt(i10) == '(') {
                        continue;
                    }
                } else {
                    continue;
                }
                i8++;
            }
            if (z2 && '0' <= charAt4 && charAt4 < ':') {
                int i11 = i8 + 1;
                if (i11 < str.length() && 'a' <= (charAt = str.charAt(i11)) && charAt < '{') {
                    break;
                }
                i8++;
            } else {
                if (z2 && (('a' <= charAt4 && charAt4 < '{') || AbstractC1564Pa2.y(".!?)\"'", charAt4))) {
                    int i12 = i8;
                    while (i12 > 0 && b(str.charAt(i12 - 1))) {
                        i12--;
                    }
                    int i13 = i8;
                    while (i13 < str.length() && b(str.charAt(i13))) {
                        i13++;
                    }
                    String lowerCase = str.substring(i12, i13).toLowerCase(Locale.ROOT);
                    List<String> list = i;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (String str2 : list) {
                            if (!AbstractC2396Xa2.u(lowerCase, str2, false) || i8 - i12 >= str2.length()) {
                            }
                        }
                        break loop1;
                    }
                    break;
                }
                if (z2) {
                    if (2304 <= charAt4) {
                        if (charAt4 < 3456) {
                            break;
                        }
                    }
                    if (1536 <= charAt4 && charAt4 < 1792) {
                        break;
                    }
                }
                if (2304 <= charAt3) {
                }
                if (1536 <= charAt3) {
                    if (charAt3 >= 1792) {
                        continue;
                    }
                    if (b(charAt4) || (('0' <= charAt4 && charAt4 < ':') || AbstractC1564Pa2.y(".!?)\"'", charAt4))) {
                        break;
                    }
                } else {
                    continue;
                }
                i8++;
            }
        }
        return i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x02c3, code lost:
    
        if (defpackage.AbstractC1564Pa2.K(r4, '\'', 0, false, 6) < 0) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0144, code lost:
    
        r16 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x00db, code lost:
    
        if (r1 <= 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x00dd, code lost:
    
        r14 = r1 - 1;
        r24 = r8;
        r25 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x00e9, code lost:
    
        if (r46.charAt(r14) == ',') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x00f1, code lost:
    
        if (r46.charAt(r14) == '{') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x00f9, code lost:
    
        if (r46.charAt(r14) != ' ') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x00fc, code lost:
    
        if (r1 <= 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0106, code lost:
    
        if (r46.charAt(r1 - 2) != ',') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x00b5, code lost:
    
        if ((r6 - r1) >= 24) goto L438;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x00b7, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x057a, code lost:
    
        if (r46.charAt(r9) == '`') goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009a, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
    
        if (r1 <= 0) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
    
        r4 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a7, code lost:
    
        if (b(r46.charAt(r4)) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        if (r46.charAt(r4) != '_') goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
    
        r4 = r46.substring(r1, r6).toLowerCase(java.util.Locale.ROOT);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        if (r4.equals("tool") != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r4.equals("name") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d6, code lost:
    
        r24 = r8;
        r25 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
    
        if (r4.equals("to") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0113, code lost:
    
        if (r1 < 5) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011d, code lost:
    
        if (r46.startsWith("call ", r1 - 5) == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        if (r1 == 5) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012b, code lost:
    
        if (m(r46.charAt(r1 - 6)) != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012d, code lost:
    
        r1 = r1 - 5;
        r4 = "call";
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0131, code lost:
    
        r27 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0137, code lost:
    
        if (c(r27) != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x013d, code lost:
    
        if (r27.length() <= 0) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0140, code lost:
    
        if ((r6 + r3) != r12) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0142, code lost:
    
        if (r2 != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014a, code lost:
    
        if (c(r27) == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014c, code lost:
    
        r12 = r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x030e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0277 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List j(C3874ef c3874ef, String str, boolean z) {
        String str2;
        String str3;
        int L;
        int i2;
        Object obj;
        Iterator it;
        int i3;
        boolean z2;
        int i4;
        int i5;
        String str4;
        boolean z3;
        boolean z4;
        String str5;
        int i6;
        String str6;
        int i7;
        String str7;
        boolean z5;
        String str8;
        Set set;
        boolean z6;
        int i8;
        String str9;
        boolean z7;
        int i9;
        char c2;
        int i10;
        int i11;
        int i12;
        int i13;
        C0677Gm2 c0677Gm2;
        int i14;
        int i15;
        char charAt;
        boolean z8;
        String str10;
        boolean z9;
        char c3;
        int i16;
        C0677Gm2 c0677Gm22;
        Integer d2;
        String substring;
        String str11;
        String str12;
        if (!l(str)) {
            return H30.N;
        }
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        while (true) {
            int i18 = -1;
            String str13 = "";
            str2 = "to";
            C0677Gm2 c0677Gm23 = null;
            if (i17 >= length) {
                break;
            }
            char charAt2 = str.charAt(i17);
            if ('a' > charAt2 || charAt2 >= '{' || (i17 != 0 && m(str.charAt(i17 - 1)))) {
                i13 = length;
                i17++;
            } else {
                int i19 = i17 + 1;
                while (i19 < length && h(str.charAt(i19))) {
                    i19++;
                }
                int length2 = str.length();
                String substring2 = str.substring(i17, i19);
                boolean z10 = i17 > 0 && str.charAt(i17 + (-1)) == '`';
                int i20 = z10 ? i17 - 1 : i17;
                int i21 = (i20 <= 0 || str.charAt(i20 + (-1)) != ' ') ? i20 : i20 - 1;
                int i22 = 0;
                while (i21 > 0 && str.charAt(i21 - 1) == ':' && i22 < 2) {
                    i21--;
                    i22++;
                }
                i13 = length;
                int i23 = i19;
                int i24 = i18;
                String str14 = str13;
                boolean z11 = i22 > 0 && c(str14);
                if (i22 > 0) {
                    List list = f;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC1564Pa2.x(str14, (String) it2.next(), false)) {
                                i14 = 2;
                                break;
                            }
                        }
                    }
                }
                i14 = 1;
                boolean z12 = i22 == 0 && !z10 && i17 >= 12 && str.startsWith("default_api.", i17 + (-12));
                boolean contains = ((HashSet) c3874ef.P).contains(substring2);
                HashSet hashSet = (HashSet) c3874ef.P;
                int i25 = c3874ef.O;
                if (!contains && z11) {
                    int min = Math.min(substring2.length(), i25);
                    while (true) {
                        if (min < 4) {
                            str12 = null;
                            break;
                        }
                        str12 = substring2.substring(0, min);
                        if (hashSet.contains(str12) && AbstractC1564Pa2.y(str12, '_')) {
                            break;
                        }
                        min--;
                    }
                    if (str12 != null) {
                        i15 = str12.length() + i17;
                        substring2 = str12;
                        contains = true;
                        int i26 = (i15 < length2 || str.charAt(i15) != ' ') ? i15 : i15 + 1;
                        charAt = i26 >= length2 ? str.charAt(i26) : ' ';
                        if (contains && charAt == '{') {
                            int max = Math.max(1, substring2.length() - i25);
                            while (true) {
                                if (max > substring2.length() - 6) {
                                    z8 = contains;
                                    str11 = null;
                                    break;
                                }
                                str11 = substring2.substring(max);
                                if (hashSet.contains(str11)) {
                                    z8 = contains;
                                    if (AbstractC1564Pa2.y(str11, '_')) {
                                        break;
                                    }
                                } else {
                                    z8 = contains;
                                }
                                max++;
                                contains = z8;
                            }
                            if (str11 != null) {
                                str10 = str11;
                                c3 = '_';
                                z9 = true;
                                boolean y = AbstractC1564Pa2.y(str10, c3);
                                if (charAt == '{' || !(z9 || (z11 && y))) {
                                    i16 = i23;
                                    if (charAt == '(' && z9 && (y || z11)) {
                                        if (!z11 && !z12) {
                                            if (i26 != 0 && str.charAt(i26 - 1) != ' ' && (d2 = d(i26, str)) != null) {
                                                substring = str.substring(i26 + 1, d2.intValue());
                                                if (!AbstractC2396Xa2.p(substring)) {
                                                    i23 = i16;
                                                    if (AbstractC1564Pa2.K(substring, '=', 0, false, 6) < 0) {
                                                        if (AbstractC1564Pa2.K(substring, '\"', 0, false, 6) < 0) {
                                                        }
                                                    }
                                                    if (z12) {
                                                        int i27 = i17 - 12;
                                                        if (i27 >= 6) {
                                                            int i28 = i17 - 18;
                                                            if (str.startsWith("print(", i28)) {
                                                                i27 = i28;
                                                            }
                                                        }
                                                        i20 = i27;
                                                    }
                                                    c0677Gm22 = new C0677Gm2(i20, i17, i15, str10, i14, i26, true, z11, z12);
                                                    c0677Gm23 = c0677Gm22;
                                                }
                                            }
                                        }
                                        i23 = i16;
                                        if (z12) {
                                        }
                                        c0677Gm22 = new C0677Gm2(i20, i17, i15, str10, i14, i26, true, z11, z12);
                                        c0677Gm23 = c0677Gm22;
                                    }
                                    i23 = i16;
                                    if (z11 && y && (z9 || ((HashSet) c3874ef.Q).contains(str10))) {
                                        c0677Gm22 = new C0677Gm2(i20, i17, i15, str10, i14, -1, false, true, false);
                                        c0677Gm23 = c0677Gm22;
                                    }
                                } else {
                                    if (z9 && i24 >= 0) {
                                        i20 = Math.min(i20, i24);
                                    }
                                    c0677Gm23 = new C0677Gm2(i20, i17, i15, str10, i14, i26, false, z11, false);
                                }
                                c0677Gm2 = c0677Gm23;
                                if (c0677Gm2 == null) {
                                    arrayList.add(c0677Gm2);
                                    i17 = c0677Gm2.c;
                                } else {
                                    length = i13;
                                    i17 = i23;
                                }
                            }
                        } else {
                            z8 = contains;
                        }
                        str10 = substring2;
                        z9 = z8;
                        c3 = '_';
                        boolean y2 = AbstractC1564Pa2.y(str10, c3);
                        if (charAt == '{') {
                        }
                        i16 = i23;
                        if (charAt == '(') {
                            if (!z11) {
                                if (i26 != 0) {
                                    substring = str.substring(i26 + 1, d2.intValue());
                                    if (!AbstractC2396Xa2.p(substring)) {
                                    }
                                }
                            }
                            i23 = i16;
                            if (z12) {
                            }
                            c0677Gm22 = new C0677Gm2(i20, i17, i15, str10, i14, i26, true, z11, z12);
                            c0677Gm23 = c0677Gm22;
                            c0677Gm2 = c0677Gm23;
                            if (c0677Gm2 == null) {
                            }
                        }
                        i23 = i16;
                        if (z11) {
                            c0677Gm22 = new C0677Gm2(i20, i17, i15, str10, i14, -1, false, true, false);
                            c0677Gm23 = c0677Gm22;
                        }
                        c0677Gm2 = c0677Gm23;
                        if (c0677Gm2 == null) {
                        }
                    }
                }
                i15 = i23;
                if (i15 < length2) {
                }
                if (i26 >= length2) {
                }
                if (contains) {
                }
                z8 = contains;
                str10 = substring2;
                z9 = z8;
                c3 = '_';
                boolean y22 = AbstractC1564Pa2.y(str10, c3);
                if (charAt == '{') {
                }
                i16 = i23;
                if (charAt == '(') {
                }
                i23 = i16;
                if (z11) {
                }
                c0677Gm2 = c0677Gm23;
                if (c0677Gm2 == null) {
                }
            }
            length = i13;
        }
        int i29 = length;
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        int i30 = 0;
        int i31 = 0;
        while (it3.hasNext()) {
            int i32 = i30 + 1;
            C0677Gm2 c0677Gm24 = (C0677Gm2) it3.next();
            int i33 = c0677Gm24.a;
            int i34 = c0677Gm24.b;
            if (i33 >= i31 || i34 >= i31) {
                Iterator it4 = SK.F(arrayList, i32).iterator();
                while (true) {
                    boolean hasNext = it4.hasNext();
                    i2 = c0677Gm24.c;
                    if (!hasNext) {
                        obj = null;
                        break;
                    }
                    obj = it4.next();
                    C0677Gm2 c0677Gm25 = (C0677Gm2) obj;
                    if (c0677Gm25.a >= i2 && (!c0677Gm25.g || c0677Gm25.h || c0677Gm25.i)) {
                        break;
                    }
                }
                C0677Gm2 c0677Gm26 = (C0677Gm2) obj;
                int i35 = c0677Gm26 != null ? c0677Gm26.a : i29;
                int max2 = Math.max(c0677Gm24.a, i31);
                int length3 = str.length();
                int i36 = c0677Gm24.f;
                boolean z13 = c0677Gm24.g;
                boolean z14 = c0677Gm24.h;
                boolean z15 = c0677Gm24.i;
                ArrayList arrayList3 = arrayList;
                int i37 = c0677Gm24.e;
                if (i36 < 0) {
                    it = it3;
                    i3 = max2;
                    z2 = z13;
                    str5 = null;
                    str6 = i37 != 2 ? "call:name" : "response:name";
                    i6 = i2;
                    z4 = false;
                } else {
                    it = it3;
                    if (z13) {
                        Integer d3 = d(i36, str);
                        if (d3 != null) {
                            int intValue = d3.intValue();
                            int i38 = intValue + 1;
                            String substring3 = str.substring(i36 + 1, d3.intValue());
                            if (!z15 || i38 >= length3) {
                                str8 = substring3;
                            } else {
                                str8 = substring3;
                                if (str.charAt(i38) == ')' && max2 < i34 - 12) {
                                    i7 = intValue + 2;
                                    str7 = str8;
                                    z5 = true;
                                }
                            }
                            i7 = i38;
                            str7 = str8;
                            z5 = true;
                        } else {
                            i7 = i(i36 + 1, i35, str, true);
                            str7 = null;
                            z5 = false;
                        }
                        i6 = i7;
                        i3 = max2;
                        str5 = str7;
                        z2 = z13;
                        z4 = z5;
                        str6 = (z15 || z14) ? "api.name()" : "name()";
                    } else {
                        int min2 = Math.min(i35, i36 + 2500);
                        i3 = max2;
                        int i39 = i36;
                        int i40 = -1;
                        int i41 = 0;
                        while (true) {
                            z2 = z13;
                            if (i39 >= min2) {
                                break;
                            }
                            char charAt3 = str.charAt(i39);
                            int i42 = min2;
                            if (charAt3 == '{') {
                                i41++;
                            } else if (charAt3 == '}' && i41 - 1 == 0) {
                                i40 = i39;
                            }
                            if (i40 >= 0) {
                                break;
                            }
                            i39++;
                            z13 = z2;
                            min2 = i42;
                        }
                        int i43 = i40;
                        if (i43 >= 0) {
                            str4 = str.substring(i36 + 1, i43);
                            i5 = i43 + 1;
                            z3 = true;
                            i4 = 2;
                        } else {
                            i4 = 2;
                            i5 = i(i36 + 1, i35, str, i37 == 2 || (z && i35 == length3));
                            str4 = null;
                            z3 = false;
                        }
                        String str15 = i37 != i4 ? z14 ? z3 ? "call:name{}" : "call:name{" : z3 ? "name{}" : "name{" : "response:name";
                        z4 = z3;
                        str5 = str4;
                        i6 = i5;
                        str6 = str15;
                    }
                }
                while (i6 < length3 && str.charAt(i6) == '}') {
                    i6++;
                }
                int i44 = i3;
                while (true) {
                    int i45 = i44;
                    while (i45 > 0 && str.charAt(i45 - 1) == ' ') {
                        i45--;
                    }
                    int i46 = i45;
                    while (i46 > 0) {
                        int i47 = i46 - 1;
                        if (!b(str.charAt(i47)) && str.charAt(i47) != '_') {
                            break;
                        }
                        i46--;
                    }
                    String lowerCase = str.substring(i46, i45).toLowerCase(Locale.ROOT);
                    set = g;
                    if (i46 == i45 || !set.contains(lowerCase) || (i46 > 0 && m(str.charAt(i46 - 1)))) {
                        break;
                    }
                    if (lowerCase.equals(str2)) {
                        if (i46 < 5) {
                            z6 = z14;
                            str9 = str2;
                            i8 = i32;
                            z7 = z2;
                            break;
                        }
                        z6 = z14;
                        i12 = i46;
                        str9 = str2;
                        i8 = i32;
                        z7 = z2;
                        i9 = i44;
                        if (!str.regionMatches(true, i46 - 5, "call ", 0, 5)) {
                            break;
                        }
                    } else {
                        z6 = z14;
                        i12 = i46;
                        str9 = str2;
                        i8 = i32;
                        z7 = z2;
                    }
                    z2 = z7;
                    i44 = i12;
                    str2 = str9;
                    i32 = i8;
                    z14 = z6;
                }
                i9 = i44;
                if (i9 <= 0 || i6 >= length3) {
                    c2 = '`';
                } else {
                    int i48 = i9 - 1;
                    if (str.charAt(i48) != '[' || str.charAt(i6) != ']') {
                        c2 = '`';
                        if (str.charAt(i48) == '`') {
                        }
                    }
                    i6++;
                    i10 = i9 - 1;
                    i11 = i6;
                    while (i11 < length3 && str.charAt(i11) == ' ') {
                        i11++;
                    }
                    i31 = (i11 < length3 || !set.contains(AbstractC1564Pa2.s0(str.substring(i11)).toString().toLowerCase(Locale.ROOT))) ? i6 : length3;
                    arrayList2.add(new C1300Mm2(i10, i31, c0677Gm24.d, c0677Gm24.e, str6, z4, str5, z7 || z15 || z6));
                    str2 = str9;
                    i30 = i8;
                    arrayList = arrayList3;
                    it3 = it;
                }
                if (i6 < length3 && str.charAt(i6) == c2 && AbstractC1564Pa2.y(str.substring(i9, i34), c2)) {
                    i6++;
                }
                i10 = i9;
                i11 = i6;
                while (i11 < length3) {
                    i11++;
                }
                if (i11 < length3) {
                }
                arrayList2.add(new C1300Mm2(i10, i31, c0677Gm24.d, c0677Gm24.e, str6, z4, str5, z7 || z15 || z6));
                str2 = str9;
                i30 = i8;
                arrayList = arrayList3;
                it3 = it;
            } else {
                i30 = i32;
            }
        }
        if (AbstractC1564Pa2.K(str, '<', 0, false, 6) >= 0 || AbstractC1564Pa2.x(str, "{tool_code}", false)) {
            for (String str16 : h) {
                boolean z16 = false;
                int L2 = AbstractC1564Pa2.L(str, str16, 0, false, 6);
                while (L2 >= 0) {
                    int length4 = str16.length() + L2;
                    if (str16.equals("<tool_name>") && length4 <= (L = AbstractC1564Pa2.L(str, "</tool_name>", length4, z16, 4)) && L <= length4 + 60) {
                        String obj2 = AbstractC1564Pa2.s0(str.substring(length4, L)).toString();
                        length4 = L + 12;
                        if (((HashSet) c3874ef.P).contains(obj2)) {
                            str3 = obj2;
                            arrayList2.add(new C1300Mm2(L2, length4, str3, 1, "tag", false, null, false));
                            z16 = false;
                            L2 = AbstractC1564Pa2.L(str, str16, length4, false, 4);
                        }
                    }
                    str3 = "";
                    arrayList2.add(new C1300Mm2(L2, length4, str3, 1, "tag", false, null, false));
                    z16 = false;
                    L2 = AbstractC1564Pa2.L(str, str16, length4, false, 4);
                }
            }
        }
        if (arrayList2.size() > 1) {
            XK.v(arrayList2, new Z52(11));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C1300Mm2 c1300Mm2 = (C1300Mm2) it5.next();
            C1300Mm2 c1300Mm22 = (C1300Mm2) SK.T(arrayList4);
            if (c1300Mm22 != null) {
                int i49 = c1300Mm2.a;
                int i50 = c1300Mm22.b;
                if (i49 < i50) {
                    if (c1300Mm2.b > i50) {
                        arrayList4.set(arrayList4.size() - 1, new C1300Mm2(c1300Mm22.a, c1300Mm2.b, c1300Mm22.c, c1300Mm22.d, c1300Mm22.e, c1300Mm22.f, c1300Mm22.g, c1300Mm22.h));
                    }
                }
            }
            arrayList4.add(c1300Mm2);
        }
        return arrayList4;
    }

    public static String k(String str, int i2, boolean z) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        try {
            return e(b, str, z);
        } catch (Exception e2) {
            f(e2);
            return str;
        }
    }

    public static boolean l(String str) {
        return AbstractC1564Pa2.K(str, '_', 0, false, 6) >= 0 || AbstractC1564Pa2.K(str, '{', 0, false, 6) >= 0 || AbstractC1564Pa2.x(str, "call:", false) || AbstractC1564Pa2.x(str, "<tool", false) || AbstractC1564Pa2.x(str, "<function", false) || AbstractC1564Pa2.x(str, "function:", false) || AbstractC1564Pa2.x(str, "tool:", false) || AbstractC1564Pa2.x(str, "response:", false);
    }

    public static boolean m(char c2) {
        return b(c2) || ('0' <= c2 && c2 < ':') || c2 == '_';
    }
}
