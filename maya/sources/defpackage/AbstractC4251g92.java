package defpackage;

import java.lang.Character;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: g92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4251g92 {
    public static final Map a = CP0.f(new C1727Qp1('&', "और"), new C1727Qp1('@', "एट"), new C1727Qp1('+', C6661pn0.m), new C1727Qp1('=', "बराबर"), new C1727Qp1('%', "परसेंट"));

    public static boolean a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != 2364) {
                if (charAt == 2399) {
                    sb.append((char) 2351);
                } else if (charAt != 8204 && charAt != 8205) {
                    sb.append(charAt);
                }
            }
        }
        List list = C8502x92.a0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC1564Pa2.x(sb, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static String b(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt != ' ') {
                if (z) {
                    sb.append(' ');
                }
                sb.append(charAt);
            } else if (sb.length() > 0) {
                z = true;
            }
            z = false;
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:289:0x01cd, code lost:
    
        if (r0.charAt(r7) != '-') goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x02c4, code lost:
    
        if (r10 < r11) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x031c, code lost:
    
        if (r3 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x031e, code lost:
    
        r2.append('+');
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x0323, code lost:
    
        r3 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x032b, code lost:
    
        if (r3.hasNext() == false) goto L768;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x032d, code lost:
    
        r2.append((java.lang.String) r3.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0337, code lost:
    
        r5 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0315, code lost:
    
        if (r8 < ':') goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x031a, code lost:
    
        if (r8 == '0') goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:719:0x039a, code lost:
    
        if (r0.charAt(r7) != '.') goto L219;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:195:0x09ea. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:419:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x085a  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0110 A[EDGE_INSN: B:517:0x0110->B:47:0x0110 BREAK  A[LOOP:20: B:466:0x0551->B:516:0x0551], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0a71  */
    /* JADX WARN: Removed duplicated region for block: B:658:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0a79  */
    /* JADX WARN: Removed duplicated region for block: B:663:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x0884 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC4000f92 c(W82 w82, InterfaceC0543Ff0 interfaceC0543Ff0) {
        String sb;
        String str;
        String str2;
        char c;
        int i;
        int i2;
        char c2;
        String D0;
        Character ch;
        Boolean bool;
        String E0;
        String str3;
        boolean z;
        int parseInt;
        int parseInt2;
        int parseInt3;
        int length;
        String str4;
        char charAt;
        int type;
        int type2;
        int i3;
        int i4;
        int i5;
        int i6;
        char c3;
        char c4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ?? obj = new Object();
        if (w82.a()) {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = w82.b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1955Su1 c1955Su1 = (C1955Su1) it.next();
                String b = N03.b(new C5480l4(c1955Su1, (Object) obj, interfaceC0543Ff0, linkedHashMap, 27), c1955Su1.a.c);
                if (b == null) {
                    String str5 = (String) obj.N;
                    if (str5 == null) {
                        str5 = AbstractC1815Rl1.g("a slot of ", c1955Su1.a.a, " has no twin");
                    }
                    obj.N = str5;
                } else {
                    sb2.append(b);
                }
            }
            sb = sb2.toString();
        } else {
            Map map = (Map) AbstractC8002v92.a.getValue();
            String str6 = w82.a;
            C8252w92 c8252w92 = (C8252w92) map.get(str6);
            if (c8252w92 == null || (sb = c8252w92.c) == null) {
                sb = d(obj, interfaceC0543Ff0, linkedHashMap, str6, false);
            }
        }
        String str7 = (String) obj.N;
        if (str7 != null) {
            return new C3248c92(str7);
        }
        if (!linkedHashMap.isEmpty()) {
            return new C3499d92(SK.q0(linkedHashMap.values()));
        }
        String d = YV2.d(sb);
        if (d == null) {
            return new C3248c92("a letter of another script it cannot read");
        }
        int i7 = 0;
        while (true) {
            if (i7 >= d.length()) {
                str = d;
                break;
            }
            char charAt2 = d.charAt(i7);
            if (2406 > charAt2 || charAt2 >= 2416) {
                i7++;
            } else {
                StringBuilder sb3 = new StringBuilder(d.length());
                int length2 = d.length();
                for (int i8 = 0; i8 < length2; i8++) {
                    char charAt3 = d.charAt(i8);
                    if (2406 <= charAt3 && charAt3 < 2416) {
                        charAt3 = (char) (charAt3 - 2358);
                    }
                    sb3.append(charAt3);
                }
                str = sb3.toString();
            }
        }
        int i9 = 0;
        while (true) {
            str2 = "";
            int i10 = 10;
            int i11 = 13;
            if (i9 < str.length()) {
                char charAt4 = str.charAt(i9);
                if (Character.isDigit(charAt4) && !M03.B0(charAt4)) {
                    break;
                }
                i9++;
            } else {
                int i12 = 0;
                while (true) {
                    if (i12 >= str.length()) {
                        break;
                    }
                    if (M03.B0(str.charAt(i12))) {
                        String C0 = M03.C0(str);
                        if (AbstractC1564Pa2.K(C0, '%', 0, false, 6) >= 0) {
                            StringBuilder sb4 = new StringBuilder(C0.length());
                            int i13 = 0;
                            while (i13 < C0.length()) {
                                C6661pn0 c6661pn0 = AbstractC7160rn0.a;
                                if (AbstractC7160rn0.h(C0.charAt(i13)) && sb4.length() > 0 && M03.B0(sb4.charAt(sb4.length() - 1))) {
                                    int i14 = i13;
                                    while (i14 < C0.length()) {
                                        C6661pn0 c6661pn02 = AbstractC7160rn0.a;
                                        if (!AbstractC7160rn0.h(C0.charAt(i14))) {
                                            break;
                                        }
                                        i14++;
                                    }
                                    if (i14 < C0.length() && C0.charAt(i14) == '%') {
                                        i13 = i14;
                                    }
                                }
                                i13 = AbstractC5894mj.c(C0, i13, sb4, i13, 1);
                            }
                            C0 = sb4.toString();
                        }
                        StringBuilder sb5 = new StringBuilder(C0.length());
                        int i15 = 0;
                        while (true) {
                            c = 4;
                            if (i15 >= C0.length()) {
                                break;
                            }
                            if (i15 != 0) {
                                int i16 = i15 - 1;
                                if (!M03.B0(C0.charAt(i16))) {
                                    if (!Character.isLetter(C0.charAt(i16))) {
                                        if (C0.charAt(i16) != '+') {
                                        }
                                    }
                                }
                                i15 = AbstractC5894mj.c(C0, i15, sb5, i15, 1);
                                i11 = 13;
                            }
                            if (M03.B0(C0.charAt(i15)) || (C0.charAt(i15) == '+' && (i6 = i15 + 1) < C0.length() && M03.B0(C0.charAt(i6)))) {
                                boolean z2 = C0.charAt(i15) == '+';
                                ArrayList arrayList = new ArrayList();
                                int i17 = z2 ? i15 + 1 : i15;
                                int i18 = i17;
                                while (i18 < C0.length() && M03.B0(C0.charAt(i18))) {
                                    i5 = i18;
                                    while (i5 < C0.length() && M03.B0(C0.charAt(i5))) {
                                        i5++;
                                    }
                                    arrayList.add(C0.substring(i18, i5));
                                    i18 = i5 + 1;
                                    if (i18 >= C0.length() || ((C0.charAt(i5) != ' ' && C0.charAt(i5) != '-') || !M03.B0(C0.charAt(i18)))) {
                                        break;
                                    }
                                    i17 = i5;
                                }
                                i5 = i17;
                                if ((i5 >= C0.length() || (!Character.isLetter(C0.charAt(i5)) && !M03.B0(C0.charAt(i5)))) && arrayList.size() >= 2) {
                                    if (z2) {
                                        List F = SK.F(arrayList, 1);
                                        int length3 = ((String) arrayList.get(0)).length();
                                        if (1 <= length3 && length3 < 4) {
                                            if (!F.isEmpty()) {
                                                Iterator it2 = F.iterator();
                                                while (it2.hasNext()) {
                                                    if (((String) it2.next()).length() < 3) {
                                                        break;
                                                    }
                                                }
                                            }
                                            Iterator it3 = F.iterator();
                                            int i19 = 0;
                                            while (it3.hasNext()) {
                                                i19 += ((String) it3.next()).length();
                                            }
                                            if (8 <= i19) {
                                            }
                                        }
                                    } else {
                                        Iterator it4 = arrayList.iterator();
                                        int i20 = 0;
                                        while (it4.hasNext()) {
                                            i20 += ((String) it4.next()).length();
                                        }
                                        char charAt5 = ((String) arrayList.get(0)).charAt(0);
                                        if (!arrayList.isEmpty()) {
                                            Iterator it5 = arrayList.iterator();
                                            while (it5.hasNext()) {
                                                if (((String) it5.next()).length() < 3) {
                                                    break;
                                                }
                                            }
                                        }
                                        if (i10 <= i20) {
                                            if (i20 < 12) {
                                                if ('6' <= charAt5) {
                                                }
                                            }
                                        }
                                    }
                                    i11 = 13;
                                }
                            }
                            i15 = AbstractC5894mj.c(C0, i15, sb5, i15, 1);
                            i11 = 13;
                        }
                        String sb6 = sb5.toString();
                        char c5 = 8211;
                        if (AbstractC1564Pa2.K(sb6, '-', 0, false, 6) < 0) {
                            for (int i21 = 0; i21 < sb6.length(); i21++) {
                                if (sb6.charAt(i21) != 8211) {
                                }
                            }
                            if (AbstractC1564Pa2.K(sb6, '.', 0, false, 6) >= 0 && AbstractC1564Pa2.x(sb6, C6661pn0.r, false)) {
                                StringBuilder sb7 = new StringBuilder(sb6.length());
                                i3 = 0;
                                while (i3 < sb6.length()) {
                                    if (!M03.B0(sb6.charAt(i3)) || (i3 != 0 && M03.G0(sb6.charAt(i3 - 1)))) {
                                        i3 = AbstractC5894mj.c(sb6, i3, sb7, i3, 1);
                                    } else {
                                        int i22 = i3;
                                        while (i22 < sb6.length() && M03.B0(sb6.charAt(i22))) {
                                            i22++;
                                        }
                                        int i23 = i22 + 1;
                                        int i24 = i22 - i3;
                                        if (1 <= i24 && i24 < 3 && i22 < sb6.length() && sb6.charAt(i22) == '.' && (i4 = i22 + 3) <= sb6.length() && M03.B0(sb6.charAt(i23)) && M03.B0(sb6.charAt(i22 + 2)) && ((i4 == sb6.length() || !M03.B0(sb6.charAt(i4))) && Integer.parseInt(sb6.substring(i3, i22)) <= 23 && Integer.parseInt(sb6.substring(i23, i4)) <= 59)) {
                                            if (sb6.startsWith(" " + C6661pn0.r, i4)) {
                                                sb7.append((CharSequence) sb6, i3, i22);
                                                sb7.append(':');
                                                sb7.append((CharSequence) sb6, i23, i4);
                                                i3 = i4;
                                            }
                                        }
                                        sb7.append((CharSequence) sb6, i3, i22);
                                        i3 = i22;
                                    }
                                }
                                sb6 = sb7.toString();
                            }
                            StringBuilder sb8 = new StringBuilder(sb6.length() + 32);
                            i2 = 0;
                            while (true) {
                                if (i2 >= sb6.length()) {
                                    C6661pn0 c6661pn03 = AbstractC7160rn0.a;
                                    if (AbstractC7160rn0.h(sb6.charAt(i2))) {
                                        i2 = AbstractC5894mj.c(sb6, i2, sb8, i2, 1);
                                    } else {
                                        int i25 = i2;
                                        while (i25 < sb6.length()) {
                                            C6661pn0 c6661pn04 = AbstractC7160rn0.a;
                                            if (AbstractC7160rn0.h(sb6.charAt(i25))) {
                                                break;
                                            }
                                            i25++;
                                        }
                                        String substring = sb6.substring(i2, i25);
                                        int i26 = 0;
                                        while (true) {
                                            if (i26 >= substring.length()) {
                                                c2 = c;
                                                break;
                                            }
                                            if (M03.B0(substring.charAt(i26))) {
                                                int length4 = substring.length();
                                                int i27 = 0;
                                                while (i27 < length4 && (AbstractC1564Pa2.y("([\"'", substring.charAt(i27)) || (type2 = Character.getType(substring.charAt(i27))) == 21 || type2 == 29)) {
                                                    i27++;
                                                }
                                                while (length4 > i27) {
                                                    int i28 = length4 - 1;
                                                    if (!AbstractC1564Pa2.y(".,!?;:)]\"'", substring.charAt(i28)) && (charAt = substring.charAt(i28)) != 2404 && charAt != 8230 && (type = Character.getType(charAt)) != 22 && type != 30) {
                                                        break;
                                                    }
                                                    length4--;
                                                }
                                                String substring2 = substring.substring(i27, length4);
                                                if (substring2.length() != 0) {
                                                    boolean z3 = substring2.charAt(0) == '+';
                                                    String substring3 = z3 ? substring2.substring(1) : substring2;
                                                    if (M03.a(substring3)) {
                                                        if (z3) {
                                                            int length5 = substring3.length();
                                                            if (7 <= length5 && length5 < 16) {
                                                                str3 = AbstractC3830eU.j(C6661pn0.m, " ", AbstractC7160rn0.f(substring3));
                                                                c2 = 4;
                                                            }
                                                        } else if (substring3.length() <= 15) {
                                                            if (substring3.length() >= 7) {
                                                                str3 = AbstractC7160rn0.f(substring3);
                                                            } else {
                                                                if (substring3.length() > 1) {
                                                                    str4 = substring3;
                                                                    if (str4.charAt(0) == '0') {
                                                                        str3 = AbstractC7160rn0.f(str4);
                                                                    }
                                                                } else {
                                                                    str4 = substring3;
                                                                }
                                                                str3 = (str4.length() < 5 || AbstractC2396Xa2.m(str4, "00", false)) ? M03.E0(substring2) : AbstractC7160rn0.f(str4);
                                                            }
                                                            c2 = 4;
                                                        }
                                                    } else if (!z3) {
                                                        if (substring2.charAt(0) == 8377) {
                                                            String substring4 = substring2.substring(1);
                                                            int K = AbstractC1564Pa2.K(substring4, '.', 0, false, 6);
                                                            String substring5 = K < 0 ? substring4 : substring4.substring(0, K);
                                                            String substring6 = K < 0 ? "" : substring4.substring(K + 1);
                                                            if (M03.b(substring5) && (K < 0 || (M03.a(substring6) && 1 <= (length = substring6.length()) && length < 3))) {
                                                                if (substring6.length() == 0) {
                                                                    parseInt3 = 0;
                                                                } else {
                                                                    if (substring6.length() == 1) {
                                                                        substring6 = substring6.concat("0");
                                                                    }
                                                                    parseInt3 = Integer.parseInt(substring6);
                                                                }
                                                                long parseLong = Long.parseLong(AbstractC2396Xa2.s(substring5, ",", "", false));
                                                                StringBuilder sb9 = new StringBuilder();
                                                                if (parseLong > 0 || parseInt3 == 0) {
                                                                    sb9.append(M03.d(substring5));
                                                                    sb9.append(' ');
                                                                    sb9.append(C6661pn0.z);
                                                                }
                                                                if (parseInt3 > 0) {
                                                                    if (sb9.length() > 0) {
                                                                        sb9.append(' ');
                                                                    }
                                                                    sb9.append(AbstractC7160rn0.r(parseInt3, true));
                                                                    sb9.append(' ');
                                                                    sb9.append("पैसे");
                                                                }
                                                                D0 = sb9.toString();
                                                                str3 = D0;
                                                            }
                                                        } else if (AbstractC2396Xa2.m(substring2, "%", false)) {
                                                            String substring7 = substring2.substring(0, substring2.length() - 1);
                                                            if (M03.b(substring7)) {
                                                                str3 = M03.E0(substring2);
                                                            } else {
                                                                String e = M03.e(substring7);
                                                                if (e == null) {
                                                                    e = M03.D0(substring7);
                                                                }
                                                                if (e != null) {
                                                                    D0 = AbstractC3830eU.j(e, " ", C6661pn0.y);
                                                                    str3 = D0;
                                                                }
                                                            }
                                                        } else {
                                                            int K2 = AbstractC1564Pa2.K(substring2, ':', 0, false, 6);
                                                            if (K2 > 0) {
                                                                String substring8 = substring2.substring(0, K2);
                                                                String substring9 = substring2.substring(K2 + 1);
                                                                if (M03.a(substring8) && substring8.length() <= 2 && M03.a(substring9) && substring9.length() == 2) {
                                                                    if (Integer.parseInt(substring8) <= 23 && Integer.parseInt(substring9) <= 59) {
                                                                        D0 = M03.E0(substring2);
                                                                    }
                                                                }
                                                            } else {
                                                                D0 = M03.D0(substring2);
                                                                if (D0 == null && (D0 = M03.e(substring2)) == null) {
                                                                    for (int i29 = 0; i29 < substring2.length(); i29++) {
                                                                        char charAt6 = substring2.charAt(i29);
                                                                        if (charAt6 != '/' && charAt6 != '.') {
                                                                            if (charAt6 != '-') {
                                                                            }
                                                                        }
                                                                        ch = Character.valueOf(charAt6);
                                                                    }
                                                                    ch = null;
                                                                    if (ch != null) {
                                                                        List d0 = AbstractC1564Pa2.d0(substring2, new char[]{ch.charValue()}, 0, 6);
                                                                        if (d0.size() == 3) {
                                                                            if (!d0.isEmpty()) {
                                                                                Iterator it6 = d0.iterator();
                                                                                while (it6.hasNext()) {
                                                                                    if (!M03.a((String) it6.next())) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            String str8 = (String) d0.get(0);
                                                                            String str9 = (String) d0.get(1);
                                                                            String str10 = (String) d0.get(2);
                                                                            if (str8.length() > 2 || str9.length() > 2) {
                                                                                c2 = 4;
                                                                            } else {
                                                                                c2 = 4;
                                                                                if (str10.length() == 4 && 1 <= (parseInt = Integer.parseInt(str8)) && parseInt < 32 && 1 <= (parseInt2 = Integer.parseInt(str9)) && parseInt2 < 13) {
                                                                                    z = true;
                                                                                    bool = Boolean.valueOf(z);
                                                                                    if (bool == null) {
                                                                                        if (bool.booleanValue()) {
                                                                                            E0 = M03.E0(substring2);
                                                                                            str3 = E0;
                                                                                        }
                                                                                        str3 = null;
                                                                                    } else {
                                                                                        if (M03.b(substring2)) {
                                                                                            E0 = M03.E0(substring2);
                                                                                            str3 = E0;
                                                                                        }
                                                                                        str3 = null;
                                                                                    }
                                                                                }
                                                                            }
                                                                            z = false;
                                                                            bool = Boolean.valueOf(z);
                                                                            if (bool == null) {
                                                                            }
                                                                        }
                                                                        c2 = 4;
                                                                        if (d0.size() >= 2) {
                                                                            bool = Boolean.FALSE;
                                                                            if (bool == null) {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        c2 = 4;
                                                                    }
                                                                    bool = null;
                                                                    if (bool == null) {
                                                                    }
                                                                }
                                                            }
                                                            str3 = D0;
                                                        }
                                                        c2 = 4;
                                                    }
                                                    substring = str3 != null ? null : AbstractC3830eU.j(substring.substring(0, i27), str3, substring.substring(length4));
                                                    if (substring == null) {
                                                        break;
                                                    }
                                                }
                                                str3 = null;
                                                c2 = 4;
                                                if (str3 != null) {
                                                }
                                                if (substring == null) {
                                                }
                                            } else {
                                                i26++;
                                            }
                                        }
                                        sb8.append(substring);
                                        i2 = i25;
                                        c = c2;
                                    }
                                } else {
                                    C6661pn0 c6661pn05 = AbstractC7160rn0.a;
                                    d = AbstractC7160rn0.m(sb8.toString());
                                    for (int i30 = 0; i30 < d.length(); i30++) {
                                        if (!Character.isDigit(d.charAt(i30))) {
                                        }
                                    }
                                }
                            }
                        }
                        StringBuilder sb10 = new StringBuilder(sb6.length());
                        int i31 = 0;
                        while (i31 < sb6.length()) {
                            if (M03.B0(sb6.charAt(i31))) {
                                if (i31 != 0) {
                                    int i32 = i31 - 1;
                                    if (!M03.G0(sb6.charAt(i32))) {
                                        if (sb6.charAt(i32) != ',') {
                                        }
                                    }
                                }
                                int i33 = i31;
                                while (i33 < sb6.length() && M03.B0(sb6.charAt(i33))) {
                                    i33++;
                                }
                                int i34 = i33 + 3;
                                if (i34 < sb6.length() && sb6.charAt(i33) == ' ') {
                                    int i35 = i33 + 1;
                                    if ((sb6.charAt(i35) == '-' || sb6.charAt(i35) == c5) && sb6.charAt(i33 + 2) == ' ' && M03.B0(sb6.charAt(i34))) {
                                        int i36 = i34;
                                        while (i36 < sb6.length() && M03.B0(sb6.charAt(i36))) {
                                            i36++;
                                        }
                                        boolean z4 = i36 >= sb6.length() || !(M03.G0(sb6.charAt(i36)) || sb6.charAt(i36) == ',' || (sb6.charAt(i36) == '.' && (i = i36 + 1) < sb6.length() && M03.B0(sb6.charAt(i))));
                                        String substring10 = sb6.substring(i31, i33);
                                        String substring11 = sb6.substring(i34, i36);
                                        if (z4 && substring10.length() <= 6 && substring11.length() <= 6 && Long.parseLong(substring10) < Long.parseLong(substring11)) {
                                            sb10.append(substring10);
                                            sb10.append('-');
                                            sb10.append(substring11);
                                            i31 = i36;
                                            c5 = 8211;
                                        }
                                    }
                                }
                                sb10.append((CharSequence) sb6, i31, i33);
                                i31 = i33;
                                c5 = 8211;
                            }
                            i31 = AbstractC5894mj.c(sb6, i31, sb10, i31, 1);
                            c5 = 8211;
                        }
                        sb6 = sb10.toString();
                        if (AbstractC1564Pa2.K(sb6, '.', 0, false, 6) >= 0) {
                            StringBuilder sb72 = new StringBuilder(sb6.length());
                            i3 = 0;
                            while (i3 < sb6.length()) {
                            }
                            sb6 = sb72.toString();
                        }
                        StringBuilder sb82 = new StringBuilder(sb6.length() + 32);
                        i2 = 0;
                        while (true) {
                            if (i2 >= sb6.length()) {
                            }
                        }
                    } else {
                        i12++;
                        i10 = 10;
                        i11 = 13;
                    }
                }
            }
        }
        d = null;
        if (d == null) {
            return new C3248c92("a number it will not guess at");
        }
        StringBuilder sb11 = new StringBuilder(d.length());
        int i37 = 0;
        int i38 = 0;
        while (i37 < d.length()) {
            int codePointAt = Character.codePointAt(d, i37);
            i37 += Character.charCount(codePointAt);
            if (codePointAt == 2405) {
                sb11.append((char) 2404);
            } else {
                if (2406 > codePointAt || codePointAt >= 2416) {
                    if (g(codePointAt)) {
                        if (h(codePointAt)) {
                            i38++;
                        }
                        sb11.appendCodePoint(codePointAt);
                    } else {
                        if (codePointAt == 10) {
                            c3 = 2404;
                        } else if (codePointAt == 13) {
                            c3 = 2404;
                        } else if (codePointAt <= 65535 && AbstractC7160rn0.h((char) codePointAt)) {
                            sb11.append(' ');
                        } else if (codePointAt == 44 || codePointAt == 46 || codePointAt == 63 || codePointAt == 33) {
                            sb11.appendCodePoint(codePointAt);
                        } else {
                            if (codePointAt == 58) {
                                c4 = ',';
                            } else if (codePointAt == 59) {
                                c4 = ',';
                            } else if (codePointAt == 8230) {
                                sb11.append((char) 2404);
                            } else {
                                if (codePointAt <= 65535) {
                                    Map map2 = a;
                                    char c6 = (char) codePointAt;
                                    if (map2.containsKey(Character.valueOf(c6))) {
                                        sb11.append(' ');
                                        sb11.append((String) CP0.c(Character.valueOf(c6), map2));
                                        sb11.append(' ');
                                    }
                                }
                                if (!e(codePointAt)) {
                                    if (codePointAt != 34 && codePointAt != 35 && codePointAt != 39 && codePointAt != 42) {
                                        if (codePointAt != 47 && codePointAt != 60 && codePointAt != 62 && codePointAt != 92 && codePointAt != 94 && codePointAt != 96 && codePointAt != 124 && codePointAt != 126 && ((8592 > codePointAt || codePointAt >= 8704) && ((10224 > codePointAt || codePointAt >= 10240) && (10496 > codePointAt || codePointAt >= 10624)))) {
                                            int type3 = Character.getType(codePointAt);
                                            if (type3 != 29 && type3 != 30) {
                                                switch (type3) {
                                                }
                                                if (str2 == null) {
                                                    return new C3248c92("a letter or a mark it cannot read");
                                                }
                                                if (str2.length() == 0) {
                                                    return new C3248c92("nothing sayable");
                                                }
                                                int length6 = str2.length();
                                                int i39 = 0;
                                                int i40 = 0;
                                                while (true) {
                                                    if (i39 < length6) {
                                                        char charAt7 = str2.charAt(i39);
                                                        if ((2406 > charAt7 || charAt7 >= 2416) && charAt7 != 2405) {
                                                            if (g(charAt7)) {
                                                                if (h(charAt7)) {
                                                                    i40++;
                                                                }
                                                            } else if (charAt7 != ' ') {
                                                                if (charAt7 != ',' && charAt7 != '.' && charAt7 != '?' && charAt7 != '!') {
                                                                }
                                                                i39++;
                                                            }
                                                            i39++;
                                                        }
                                                    } else if (i40 > 0) {
                                                        return a(str2) ? new C3248c92("it carries the wake word") : str2.length() > 700 ? new C3248c92("too long") : new C3749e92(str2);
                                                    }
                                                }
                                                return new C3248c92("not clean after tidying");
                                            }
                                            sb11.append(' ');
                                        }
                                    }
                                    sb11.append(' ');
                                }
                            }
                            sb11.append(c4);
                        }
                        sb11.append(c3);
                        sb11.append(' ');
                    }
                }
                str2 = null;
                if (str2 == null) {
                }
            }
        }
        if (i38 != 0) {
            String b2 = b(sb11.toString());
            StringBuilder sb12 = new StringBuilder(b2.length());
            int length7 = b2.length();
            for (int i41 = 0; i41 < length7; i41++) {
                char charAt8 = b2.charAt(i41);
                if (charAt8 != ',' && charAt8 != '.' && charAt8 != '?' && charAt8 != '!') {
                    if (charAt8 != 2404) {
                        sb12.append(charAt8);
                    }
                }
                if (sb12.length() > 0 && sb12.charAt(sb12.length() - 1) == ' ') {
                    sb12.setLength(sb12.length() - 1);
                }
                sb12.append(charAt8);
            }
            str2 = sb12.toString();
        }
        if (str2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String d(UG1 ug1, InterfaceC0543Ff0 interfaceC0543Ff0, LinkedHashMap linkedHashMap, String str, boolean z) {
        String str2;
        int f;
        String d = YV2.d(str);
        if (d == null) {
            String str3 = (String) ug1.N;
            if (str3 == null) {
                str3 = "a letter of another script it cannot read";
            }
            ug1.N = str3;
            return "";
        }
        if (!z) {
            d = M03.C0(d);
        }
        StringBuilder sb = new StringBuilder(d.length());
        int i = 0;
        int i2 = 0;
        while (i2 < d.length()) {
            int codePointAt = Character.codePointAt(d, i2);
            i2 += Character.charCount(codePointAt);
            if (codePointAt == 10 || codePointAt == 13) {
                sb.append(z ? " " : ". ");
            } else if (codePointAt <= 65535 && AbstractC7160rn0.h((char) codePointAt)) {
                sb.append(' ');
            } else if (e(codePointAt)) {
                sb.append(' ');
            } else if (!z || Character.isLetterOrDigit(codePointAt) || g(codePointAt) || codePointAt == 39) {
                sb.appendCodePoint(codePointAt);
            } else {
                sb.append(' ');
            }
        }
        String b = b(sb.toString());
        if (b.length() == 0) {
            if (z) {
                String str4 = (String) ug1.N;
                if (str4 == null) {
                    str4 = "a name with nothing sayable in it";
                }
                ug1.N = str4;
            }
            return "";
        }
        if (b.length() > (z ? 60 : 400)) {
            String str5 = (String) ug1.N;
            if (str5 == null) {
                str5 = z ? "a name too long to be one" : "too much text to respell";
            }
            ug1.N = str5;
            return "";
        }
        if (!f(b)) {
            return b;
        }
        if (AbstractC1564Pa2.x(b, "maya", true)) {
            String str6 = (String) ug1.N;
            if (str6 == null) {
                str6 = "it carries the wake word";
            }
            ug1.N = str6;
            return "";
        }
        String str7 = (String) interfaceC0543Ff0.l(b);
        if (str7 != null) {
            return str7;
        }
        if (!z) {
            LL1 ll1 = KL1.a;
            C3874ef e = KL1.e(b, true);
            if (((List) e.Q).isEmpty()) {
                while (true) {
                    str2 = (String) e.P;
                    if (i >= str2.length()) {
                        break;
                    }
                    char charAt = str2.charAt(i);
                    if (charAt == '[' && (f = KL1.f(i, str2)) > i) {
                        i = f;
                    } else {
                        if (KL1.c(charAt)) {
                            break;
                        }
                        i++;
                    }
                }
                if (str2 != null) {
                    String str8 = f(str2) ^ true ? str2 : null;
                    if (str8 != null) {
                        return str8;
                    }
                }
            }
            str2 = null;
            if (str2 != null) {
            }
        }
        linkedHashMap.put(b, new C2998b92(b, z));
        return "";
    }

    public static boolean e(int i) {
        if (g(i)) {
            return false;
        }
        int type = Character.getType(i);
        return type == 0 || type == 6 || type == 7 || type == 8 || type == 15 || type == 16 || type == 18 || type == 19 || type == 27 || type == 28;
    }

    public static boolean f(String str) {
        int i = 0;
        while (i < str.length()) {
            int codePointAt = Character.codePointAt(str, i);
            i += Character.charCount(codePointAt);
            if (97 <= codePointAt && codePointAt < 123) {
                return true;
            }
            if (65 <= codePointAt && codePointAt < 91) {
                return true;
            }
            if (codePointAt > 127 && Character.isLetter(codePointAt) && Character.UnicodeScript.of(codePointAt) == Character.UnicodeScript.LATIN) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(int i) {
        return 2304 <= i && i < 2432;
    }

    public static boolean h(int i) {
        return (2308 <= i && i < 2362) || (2392 <= i && i < 2402) || (2418 <= i && i < 2432);
    }

    public static ArrayList i(String str) {
        int i;
        String str2;
        char charAt;
        ArrayList arrayList = new ArrayList(4);
        int i2 = 0;
        loop0: while (true) {
            i = i2;
            while (true) {
                if (i2 >= str.length()) {
                    break loop0;
                }
                char charAt2 = str.charAt(i2);
                if (charAt2 == '.' || charAt2 == '?' || charAt2 == '!' || charAt2 == 2404) {
                    break;
                }
                i2++;
            }
            while (i2 < str.length() && ((charAt = str.charAt(i2)) == '.' || charAt == '?' || charAt == '!' || charAt == 2404)) {
                i2++;
            }
            String obj = AbstractC1564Pa2.s0(str.substring(i, i2)).toString();
            str2 = obj.length() > 0 ? obj : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        String obj2 = AbstractC1564Pa2.s0(str.substring(i)).toString();
        str2 = obj2.length() > 0 ? obj2 : null;
        if (str2 != null) {
            arrayList.add(str2);
        }
        return arrayList;
    }
}
