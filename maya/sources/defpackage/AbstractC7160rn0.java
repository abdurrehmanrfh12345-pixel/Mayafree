package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: rn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7160rn0 {
    public static final C6661pn0 a = C6661pn0.a;

    public static boolean a(int i, CharSequence charSequence) {
        return (i > 0 && i(charSequence.charAt(i + (-1)))) != (i < charSequence.length() && i(charSequence.charAt(i)));
    }

    public static int b(String str, int i, boolean z) {
        if (i < str.length() && str.charAt(i) == ',') {
            for (int i2 = 3; 1 < i2; i2--) {
                int i3 = i + 1;
                int i4 = i3 + i2;
                if (i4 <= str.length()) {
                    while (true) {
                        if (i3 >= i4) {
                            int b = b(str, i4, false);
                            if (b > 0) {
                                return b;
                            }
                        } else {
                            if (!g(str.charAt(i3))) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        if (z || !a(i, str)) {
            return -1;
        }
        return i;
    }

    public static final boolean c(int i, String str) {
        return i < str.length() && g(str.charAt(i));
    }

    public static final boolean d(int i, String str) {
        return i < str.length() && (str.charAt(i) == '/' || str.charAt(i) == '.' || str.charAt(i) == '-');
    }

    public static int e(char c) {
        int digit = Character.digit(c, 10);
        if (digit < 0) {
            return 0;
        }
        return digit;
    }

    public static String f(CharSequence charSequence) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char charAt = charSequence.charAt(i);
            if (Character.isDigit(charAt)) {
                if (sb.length() > 0) {
                    sb.append(' ');
                }
                a.getClass();
                sb.append(C6661pn0.b[e(charAt)]);
            }
        }
        return sb.toString();
    }

    public static boolean g(char c) {
        return '0' <= c && c < ':';
    }

    public static boolean h(char c) {
        if (c == 133 || c == 160 || c == 5760 || c == 8239 || c == 8287 || c == 12288 || c == 8232 || c == 8233) {
            return true;
        }
        switch (c) {
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case TYPE_UINT32_VALUE:
                return true;
            default:
                switch (c) {
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case ' ':
                        return true;
                    default:
                        return 8192 <= c && c < 8203;
                }
        }
    }

    public static boolean i(char c) {
        int type;
        return c == '_' || Character.isLetterOrDigit(c) || (type = Character.getType(c)) == 10 || type == 11;
    }

    public static String j(long j) {
        C6661pn0 c6661pn0 = a;
        if (1 <= j && j < 11) {
            c6661pn0.getClass();
            return C6661pn0.e[(int) j];
        }
        String r = r(j, false);
        c6661pn0.getClass();
        return AbstractC5894mj.j(r, C6661pn0.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        r5 = r5 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer k(int i, String str) {
        char charAt;
        if (i >= str.length() || '6' > (charAt = str.charAt(i)) || charAt >= ':') {
            return null;
        }
        int i2 = i + 1;
        if (i2 < str.length() && Character.isDigit(str.charAt(i2))) {
            int i3 = i + 2;
            boolean[] zArr = {true, false};
            int i4 = 0;
            while (i4 < 2) {
                int l = zArr[i4] ? l(i3, str) : i3;
                int i5 = 0;
                while (true) {
                    if (i5 >= 4) {
                        boolean[] zArr2 = {true, false};
                        for (int i6 = 0; i6 < 2; i6++) {
                            int l2 = zArr2[i6] ? l(l, str) : l;
                            int i7 = 0;
                            while (true) {
                                if (i7 >= 5) {
                                    if (a(l2, str)) {
                                        return Integer.valueOf(l2);
                                    }
                                } else if (l2 < str.length() && Character.isDigit(str.charAt(l2))) {
                                    l2++;
                                    i7++;
                                }
                            }
                        }
                    } else if (l < str.length() && Character.isDigit(str.charAt(l))) {
                        l++;
                        i5++;
                    }
                }
            }
        }
        for (int i8 = 0; i8 < 9; i8++) {
            if (i2 >= str.length() || !Character.isDigit(str.charAt(i2))) {
                return null;
            }
            i2++;
        }
        if (a(i2, str)) {
            return Integer.valueOf(i2);
        }
        return null;
    }

    public static final int l(int i, String str) {
        return i < str.length() ? (str.charAt(i) == '-' || h(str.charAt(i))) ? i + 1 : i : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:222:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x033a  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m(String str) {
        C6661pn0 c6661pn0;
        int i;
        int i2;
        int[] iArr;
        C6911qn0 c6911qn0;
        int i3;
        long j;
        char c;
        String r;
        String str2;
        int[] iArr2;
        int i4;
        C7420sp2 c7420sp2;
        Integer valueOf;
        C1727Qp1 c1727Qp1;
        char charAt;
        int i5;
        int i6;
        String str3;
        String str4;
        String str5;
        int i7 = 10;
        int i8 = 3;
        ?? r5 = 1;
        boolean z = 0;
        int i9 = 0;
        while (i9 < str.length()) {
            if (Character.isDigit(str.charAt(i9))) {
                StringBuilder sb = new StringBuilder(str.length() + 16);
                int i10 = z ? 1 : 0;
                while (true) {
                    int length = str.length();
                    c6661pn0 = a;
                    if (i10 >= length) {
                        break;
                    }
                    char charAt2 = str.charAt(i10);
                    if (!Character.isDigit(charAt2) || (i10 != 0 && Character.isDigit(str.charAt(i10 - 1)))) {
                        sb.append(charAt2);
                        i10 += r5;
                    } else {
                        int i11 = i10;
                        while (i11 < str.length() && Character.isDigit(str.charAt(i11))) {
                            i11 += r5;
                        }
                        int i12 = i11 - i10;
                        if (r5 <= i12 && i12 < i8 && (i5 = i11 + 2) < str.length() && str.charAt(i11) == ':') {
                            int i13 = i11 + 1;
                            if (Character.isDigit(str.charAt(i13)) && Character.isDigit(str.charAt(i5)) && ((i6 = i11 + 3) >= str.length() || !Character.isDigit(str.charAt(i6)))) {
                                int i14 = z ? 1 : 0;
                                while (i10 < i11) {
                                    i14 = e(str.charAt(i10)) + (i14 * i7);
                                    i10 += r5;
                                }
                                int e = e(str.charAt(i5)) + (e(str.charAt(i13)) * i7);
                                int i15 = i6;
                                while (i15 < str.length() && h(str.charAt(i15))) {
                                    i15 += r5;
                                }
                                c6661pn0.getClass();
                                String str6 = C6661pn0.r;
                                i10 = str.startsWith(str6, i15) ? str6.length() + i15 : i6;
                                if (e != 0) {
                                    if (e == 15) {
                                        str4 = C6661pn0.u;
                                    } else if (e == 30) {
                                        if (i14 == r5) {
                                            str5 = C6661pn0.s;
                                        } else if (i14 != 2) {
                                            str4 = C6661pn0.q;
                                        } else {
                                            str5 = C6661pn0.t;
                                        }
                                        str3 = AbstractC3830eU.j(str5, " ", str6);
                                    } else if (e != 45) {
                                        String str7 = C6661pn0.w;
                                        String str8 = C6661pn0.x;
                                        StringBuilder sb2 = new StringBuilder();
                                        sb2.append(i14);
                                        sb2.append(" ");
                                        sb2.append(str7);
                                        sb2.append(" ");
                                        sb2.append(e);
                                        str3 = AbstractC6454oy.g(sb2, " ", str8);
                                    } else {
                                        str4 = C6661pn0.v;
                                        i14 = (i14 % 12) + r5;
                                    }
                                    str3 = AbstractC3637di0.l(str4, i14, " ", " ", str6);
                                } else {
                                    str3 = i14 + " " + str6;
                                }
                                sb.append(str3);
                            }
                        }
                        sb.append((CharSequence) str, i10, i11);
                        i10 = i11;
                    }
                }
                String sb3 = sb.toString();
                if (AbstractC1564Pa2.K(sb3, '%', z ? 1 : 0, z, 6) >= 0) {
                    StringBuilder sb4 = new StringBuilder(sb3.length() + 16);
                    int i16 = z ? 1 : 0;
                    while (i16 < sb3.length()) {
                        char charAt3 = sb3.charAt(i16);
                        sb4.append(charAt3);
                        i16 += r5;
                        if (Character.isDigit(charAt3)) {
                            int i17 = i16;
                            while (i17 < sb3.length() && h(sb3.charAt(i17))) {
                                i17 += r5;
                            }
                            if (i17 < sb3.length() && sb3.charAt(i17) == '%') {
                                sb4.append(' ');
                                c6661pn0.getClass();
                                sb4.append(C6661pn0.y);
                                i16 = i17 + 1;
                            }
                        }
                    }
                    sb3 = sb4.toString();
                }
                char c2 = 8377;
                if (AbstractC1564Pa2.K(sb3, (char) 8377, z ? 1 : 0, z, 6) >= 0) {
                    StringBuilder sb5 = new StringBuilder(sb3.length() + 16);
                    int i18 = z ? 1 : 0;
                    while (i18 < sb3.length()) {
                        if (sb3.charAt(i18) == c2) {
                            int i19 = i18 + 1;
                            while (i19 < sb3.length() && h(sb3.charAt(i19))) {
                                i19 += r5;
                            }
                            if (i19 < sb3.length() && Character.isDigit(sb3.charAt(i19))) {
                                i18 = i19;
                                while (i18 < sb3.length() && (Character.isDigit(sb3.charAt(i18)) || sb3.charAt(i18) == ',')) {
                                    i18 += r5;
                                }
                                sb5.append((CharSequence) sb3, i19, i18);
                                sb5.append(' ');
                                c6661pn0.getClass();
                                sb5.append(C6661pn0.z);
                                c2 = 8377;
                            }
                        }
                        i18 = AbstractC5894mj.c(sb3, i18, sb5, i18, r5);
                        c2 = 8377;
                    }
                    sb3 = sb5.toString();
                }
                int i20 = z ? 1 : 0;
                while (true) {
                    if (i20 >= sb3.length()) {
                        break;
                    }
                    char charAt4 = sb3.charAt(i20);
                    if (2406 > charAt4 || charAt4 >= 2416) {
                        i20 += r5;
                    } else {
                        StringBuilder sb6 = new StringBuilder(sb3.length() + 16);
                        int i21 = z ? 1 : 0;
                        while (i21 < sb3.length()) {
                            char charAt5 = sb3.charAt(i21);
                            if (2406 > charAt5 || charAt5 >= 2416) {
                                i21 = AbstractC5894mj.c(sb3, i21, sb6, i21, r5);
                            } else {
                                int i22 = i21;
                                while (i22 < sb3.length() && 2406 <= (charAt = sb3.charAt(i22)) && charAt < 2416) {
                                    i22 += r5;
                                }
                                sb6.append(f(sb3.subSequence(i21, i22)));
                                i21 = i22;
                            }
                        }
                        sb3 = sb6.toString();
                    }
                }
                String q = q(sb3);
                if (AbstractC1564Pa2.K(q, 'C', z ? 1 : 0, r5, 2) >= 0 || AbstractC1564Pa2.K(q, 'F', z ? 1 : 0, r5, 2) >= 0) {
                    c6661pn0.getClass();
                    q = o(o(q, 'C', C6661pn0.n), 'F', C6661pn0.o);
                }
                c6661pn0.getClass();
                for (C1727Qp1 c1727Qp12 : C6661pn0.p) {
                    String str9 = (String) c1727Qp12.N;
                    String str10 = (String) c1727Qp12.O;
                    int i23 = z ? 1 : 0;
                    int i24 = i23;
                    StringBuilder sb7 = null;
                    while (i23 < q.length()) {
                        if (Character.isDigit(q.charAt(i23)) && a(i23, q)) {
                            int i25 = i23;
                            while (i25 < q.length() && Character.isDigit(q.charAt(i25))) {
                                i25 += r5;
                            }
                            int i26 = (i25 >= q.length() || !h(q.charAt(i25))) ? i25 : i25 + 1;
                            if (q.regionMatches(true, i26, str9, 0, str9.length())) {
                                int length2 = str9.length() + i26;
                                if (a(length2, q)) {
                                    valueOf = Integer.valueOf(length2);
                                    c1727Qp1 = valueOf == null ? new C1727Qp1(Integer.valueOf(valueOf.intValue()), str10) : null;
                                    if (c1727Qp1 == null) {
                                        if (sb7 == null) {
                                            sb7 = new StringBuilder(q.length() + 32);
                                        }
                                        sb7.append((CharSequence) q, i24, i23);
                                        sb7.append(n(q.subSequence(i23, i25)));
                                        sb7.append(' ');
                                        sb7.append((String) c1727Qp1.O);
                                        Number number = (Number) c1727Qp1.N;
                                        i24 = number.intValue();
                                        i23 = number.intValue();
                                    } else {
                                        i23 = i25;
                                    }
                                }
                            }
                            valueOf = null;
                            if (valueOf == null) {
                            }
                            if (c1727Qp1 == null) {
                            }
                        } else {
                            i23 += r5;
                        }
                    }
                    if (sb7 != null) {
                        sb7.append((CharSequence) q, i24, q.length());
                        q = sb7.toString();
                    }
                }
                int i27 = z ? 1 : 0;
                int i28 = i27;
                StringBuilder sb8 = null;
                while (i27 < q.length()) {
                    String str11 = C6661pn0.l;
                    int length3 = q.startsWith(str11, i27) ? str11.length() : q.regionMatches(true, i27, "Rs", 0, 2) ? 2 : z ? 1 : 0;
                    if (length3 > 0) {
                        if (i27 != 0) {
                            int i29 = i27 - 1;
                            if (!i(q.charAt(i29))) {
                                int type = Character.getType(q.charAt(i29));
                                if (type != 6) {
                                    if (type != 8) {
                                        if (type == 7) {
                                        }
                                    }
                                }
                            }
                        }
                        int i30 = length3 + i27;
                        if (i30 < q.length() && h(q.charAt(i30))) {
                            i30 += r5;
                        }
                        if (i30 < q.length() && g(q.charAt(i30))) {
                            int i31 = i30;
                            while (i31 < q.length() && (g(q.charAt(i31)) || q.charAt(i31) == ',')) {
                                i31 += r5;
                            }
                            if (sb8 == null) {
                                sb8 = new StringBuilder(q.length() + 32);
                            }
                            sb8.append((CharSequence) q, i28, i27);
                            sb8.append(C6661pn0.k);
                            sb8.append(' ');
                            sb8.append(n(q.subSequence(i30, i31)));
                            i27 = i31;
                            i28 = i27;
                        }
                    }
                    i27 += r5;
                }
                if (sb8 != null) {
                    sb8.append((CharSequence) q, i28, q.length());
                    q = sb8.toString();
                }
                if (AbstractC1564Pa2.K(q, '/', z ? 1 : 0, z, 6) >= 0 || AbstractC1564Pa2.K(q, '-', z ? 1 : 0, z, 6) >= 0) {
                    int i32 = z ? 1 : 0;
                    int i33 = i32;
                    StringBuilder sb9 = null;
                    int i34 = r5;
                    int i35 = z;
                    while (i32 < q.length()) {
                        if (g(q.charAt(i32)) && a(i32, q)) {
                            char charAt6 = q.charAt(i32);
                            char c3 = '0';
                            if ('0' > charAt6 || charAt6 >= '4' || !c(i32 + 1, q)) {
                                iArr = new int[i34];
                                iArr[i35 == true ? 1 : 0] = i34;
                            } else {
                                iArr = new int[2];
                                iArr[i35 == true ? 1 : 0] = 2;
                                iArr[i34] = i34;
                            }
                            int length4 = iArr.length;
                            int i36 = i35 == true ? 1 : 0;
                            int i37 = i35;
                            while (true) {
                                if (i36 >= length4) {
                                    c6911qn0 = null;
                                    break;
                                }
                                int i38 = iArr[i36] + i32;
                                if (d(i38, q)) {
                                    int i39 = i38 + 1;
                                    if (c(i39, q)) {
                                        char charAt7 = q.charAt(i39);
                                        if (c3 > charAt7 || charAt7 >= '2' || !c(i38 + 2, q)) {
                                            iArr2 = new int[i34];
                                            iArr2[i37] = i34;
                                        } else {
                                            iArr2 = new int[2];
                                            iArr2[i37] = 2;
                                            iArr2[i34] = i34;
                                        }
                                        int length5 = iArr2.length;
                                        for (int i40 = i37; i40 < length5; i40 += i34) {
                                            int i41 = i39 + iArr2[i40];
                                            if (d(i41, q) && c(i41 + 1, q)) {
                                                if (c(i41 + 2, q) && c(i41 + 3, q) && c(i41 + 4, q)) {
                                                    int i42 = i41 + 5;
                                                    if (a(i42, q)) {
                                                        c6911qn0 = new C6911qn0(i38, i39, i41, i42);
                                                        break;
                                                    }
                                                }
                                                i34 = 1;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                i36 += i34;
                                i37 = 0;
                                c3 = '0';
                            }
                            if (c6911qn0 != null) {
                                Long p = p(q.subSequence(i32, c6911qn0.a));
                                long longValue = p != null ? p.longValue() : 0L;
                                int i43 = c6911qn0.b;
                                int i44 = c6911qn0.c;
                                String substring = q.substring(i43, i44);
                                String x0 = AbstractC1564Pa2.x0(substring, '0');
                                if (x0.length() != 0) {
                                    substring = x0;
                                }
                                Integer k = AbstractC2292Wa2.k(10, substring);
                                if (k != null) {
                                    int intValue = k.intValue();
                                    if (1 > intValue || intValue >= 13) {
                                        k = null;
                                    }
                                    if (k != null && (str2 = C6661pn0.d[k.intValue()]) != null) {
                                        substring = str2;
                                    }
                                }
                                int i45 = c6911qn0.d;
                                Long p2 = p(q.subSequence(i44 + 1, i45));
                                if (p2 != null) {
                                    long longValue2 = p2.longValue();
                                    i3 = i45;
                                    j = longValue2;
                                } else {
                                    i3 = i45;
                                    j = 0;
                                }
                                if (sb9 == null) {
                                    c = ' ';
                                    sb9 = new StringBuilder(q.length() + 32);
                                } else {
                                    c = ' ';
                                }
                                sb9.append((CharSequence) q, i33, i32);
                                sb9.append(j(longValue));
                                sb9.append(c);
                                sb9.append(substring);
                                sb9.append(c);
                                if (1000 > j || j >= 2000) {
                                    r = r(j, false);
                                } else {
                                    r = AbstractC3830eU.j(r(j / 100, false), " ", C6661pn0.g);
                                    long j2 = j % 100;
                                    if (j2 != 0) {
                                        r = AbstractC3830eU.j(r, " ", r(j2, false));
                                    }
                                }
                                sb9.append(r);
                                i32 = i3;
                                i33 = i32;
                                i2 = 1;
                                i35 = 0;
                                i34 = i2;
                            } else {
                                i = 1;
                            }
                        } else {
                            i = i34;
                        }
                        i32 += i;
                        i2 = i;
                        i35 = 0;
                        i34 = i2;
                    }
                    if (sb9 != null) {
                        sb9.append((CharSequence) q, i33, q.length());
                        q = sb9.toString();
                    }
                }
                int i46 = 0;
                StringBuilder sb10 = null;
                int i47 = 0;
                while (i47 < q.length()) {
                    if (q.startsWith("+91", i47)) {
                        int i48 = i47 + 3;
                        int[] iArr3 = {l(i48, q), i48};
                        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(2));
                        for (int i49 = 0; i49 < 2; i49++) {
                            linkedHashSet.add(Integer.valueOf(iArr3[i49]));
                        }
                        Iterator it = SK.q0(linkedHashSet).iterator();
                        while (it.hasNext()) {
                            int intValue2 = ((Number) it.next()).intValue();
                            Integer k2 = k(intValue2, q);
                            if (k2 != null) {
                                c7420sp2 = new C7420sp2(Integer.valueOf(intValue2), Integer.valueOf(k2.intValue()), Boolean.TRUE);
                                break;
                            }
                        }
                    }
                    Integer k3 = k(i47, q);
                    c7420sp2 = k3 != null ? new C7420sp2(Integer.valueOf(i47), Integer.valueOf(k3.intValue()), Boolean.FALSE) : null;
                    if (c7420sp2 != null) {
                        int intValue3 = ((Number) c7420sp2.N).intValue();
                        int intValue4 = ((Number) c7420sp2.O).intValue();
                        boolean booleanValue = ((Boolean) c7420sp2.P).booleanValue();
                        if (sb10 == null) {
                            sb10 = new StringBuilder(q.length() + 64);
                        }
                        sb10.append((CharSequence) q, i46, i47);
                        if (booleanValue) {
                            sb10.append(C6661pn0.m);
                            sb10.append(' ');
                            sb10.append(f("91"));
                            sb10.append(' ');
                        }
                        sb10.append(f(q.subSequence(intValue3, intValue4)));
                        i46 = intValue4;
                        i47 = i46;
                    } else {
                        i47++;
                    }
                }
                if (sb10 != null) {
                    sb10.append((CharSequence) q, i46, q.length());
                    q = sb10.toString();
                }
                if (AbstractC1564Pa2.K(q, ',', 0, false, 6) >= 0) {
                    int i50 = 0;
                    int i51 = 0;
                    StringBuilder sb11 = null;
                    while (i50 < q.length()) {
                        if (g(q.charAt(i50)) && a(i50, q)) {
                            int i52 = 3;
                            while (true) {
                                if (i52 <= 0) {
                                    i4 = -1;
                                    break;
                                }
                                int i53 = i50 + i52;
                                if (i53 <= q.length()) {
                                    int i54 = i50;
                                    while (true) {
                                        if (i54 >= i53) {
                                            i4 = b(q, i53, true);
                                            if (i4 > 0) {
                                                break;
                                            }
                                        } else {
                                            if (!g(q.charAt(i54))) {
                                                break;
                                            }
                                            i54++;
                                        }
                                    }
                                }
                                i52--;
                            }
                            if (i4 > 0) {
                                if (sb11 == null) {
                                    sb11 = new StringBuilder(q.length() + 32);
                                }
                                sb11.append((CharSequence) q, i51, i50);
                                sb11.append(n(q.subSequence(i50, i4)));
                                i50 = i4;
                                i51 = i50;
                            }
                        }
                        i50++;
                    }
                    if (sb11 != null) {
                        sb11.append((CharSequence) q, i51, q.length());
                        q = sb11.toString();
                    }
                }
                int i55 = 0;
                int i56 = 0;
                StringBuilder sb12 = null;
                while (i55 < q.length()) {
                    if (g(q.charAt(i55))) {
                        int i57 = i55;
                        while (i57 < q.length() && g(q.charAt(i57))) {
                            i57++;
                        }
                        if (a(i55, q) && a(i57, q)) {
                            if (sb12 == null) {
                                sb12 = new StringBuilder(q.length() + 32);
                            }
                            sb12.append((CharSequence) q, i56, i55);
                            sb12.append(n(q.subSequence(i55, i57)));
                            i56 = i57;
                        }
                        i55 = i57;
                    } else {
                        i55++;
                    }
                }
                if (sb12 != null) {
                    sb12.append((CharSequence) q, i56, q.length());
                    q = sb12.toString();
                }
                String q2 = q(q);
                int length6 = q2.length() - 1;
                int i58 = 0;
                boolean z2 = false;
                while (i58 <= length6) {
                    boolean h = h(q2.charAt(!z2 ? i58 : length6));
                    if (z2) {
                        if (!h) {
                            break;
                        }
                        length6--;
                    } else if (h) {
                        i58++;
                    } else {
                        z2 = true;
                    }
                }
                String obj = q2.subSequence(i58, length6 + 1).toString();
                StringBuilder sb13 = new StringBuilder(obj.length());
                int i59 = 0;
                while (i59 < obj.length()) {
                    if (Character.isDigit(obj.charAt(i59))) {
                        while (i59 < obj.length() && Character.isDigit(obj.charAt(i59))) {
                            i59++;
                        }
                        sb13.append(' ');
                    } else {
                        i59 = AbstractC5894mj.c(obj, i59, sb13, i59, 1);
                    }
                }
                return sb13.toString();
            }
            int i60 = r5;
            i9 += i60;
            i8 = i8;
            z = z ? 1 : 0;
            i7 = 10;
            r5 = i60;
        }
        return str;
    }

    public static String n(CharSequence charSequence) {
        String r;
        Long p = p(charSequence);
        return (p == null || (r = r(p.longValue(), true)) == null) ? f(charSequence) : r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004e, code lost:
    
        if (r8.charAt(r5) == 176) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r5 >= r8.length()) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (h(r8.charAt(r5)) == false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0089 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String o(String str, char c, String str2) {
        C1727Qp1 c1727Qp1;
        int i = 0;
        StringBuilder sb = null;
        int i2 = 0;
        while (i < str.length()) {
            if (Character.isDigit(str.charAt(i)) && a(i, str)) {
                int i3 = i;
                while (i3 < str.length() && Character.isDigit(str.charAt(i3))) {
                    i3++;
                }
                int i4 = (i3 >= str.length() || !h(str.charAt(i3))) ? i3 : i3 + 1;
                if (i4 < str.length()) {
                }
                if (i4 < str.length() && AbstractC5857mZ2.b(str.charAt(i4), c, true)) {
                    int i5 = i4 + 1;
                    if (a(i5, str)) {
                        c1727Qp1 = new C1727Qp1(Integer.valueOf(i5), str2);
                        if (c1727Qp1 == null) {
                            if (sb == null) {
                                sb = new StringBuilder(str.length() + 32);
                            }
                            sb.append((CharSequence) str, i2, i);
                            sb.append(n(str.subSequence(i, i3)));
                            sb.append(' ');
                            sb.append((String) c1727Qp1.O);
                            Number number = (Number) c1727Qp1.N;
                            i2 = number.intValue();
                            i = number.intValue();
                        } else {
                            i = i3;
                        }
                    }
                }
                c1727Qp1 = null;
                if (c1727Qp1 == null) {
                }
            } else {
                i++;
            }
        }
        if (sb == null) {
            return str;
        }
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static Long p(CharSequence charSequence) {
        long j = 0;
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (charSequence.charAt(i2) != ',') {
                i++;
                if (i > 18) {
                    return null;
                }
                j = (j * 10) + e(r4);
            }
        }
        return Long.valueOf(j);
    }

    public static String q(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (h(charAt)) {
                z = true;
            } else {
                if (z) {
                    if (charAt != '.' && charAt != ',' && charAt != '!' && charAt != '?' && charAt != ';' && charAt != ':' && charAt != 2404) {
                        sb.append(' ');
                    }
                    z = false;
                }
                sb.append(charAt);
            }
        }
        if (z) {
            sb.append(' ');
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object, TG1] */
    public static String r(long j, boolean z) {
        C6661pn0 c6661pn0 = a;
        if (j == 0) {
            c6661pn0.getClass();
            return C6661pn0.b[0];
        }
        if (j < 0) {
            return r(-j, z);
        }
        if (z) {
            c6661pn0.getClass();
            String str = (String) C6661pn0.c.get(Long.valueOf(j));
            if (str != null) {
                return str;
            }
        }
        if (j <= 100) {
            c6661pn0.getClass();
            return j == 100 ? AbstractC3830eU.j(C6661pn0.b[1], " ", C6661pn0.g) : C6661pn0.b[(int) j];
        }
        ?? obj = new Object();
        obj.N = j;
        ArrayList arrayList = new ArrayList(5);
        c6661pn0.getClass();
        s(obj, arrayList, 10000000L, C6661pn0.j);
        s(obj, arrayList, 100000L, C6661pn0.i);
        s(obj, arrayList, 1000L, C6661pn0.h);
        long j2 = obj.N;
        if (j2 >= 100) {
            long j3 = j2 / 100;
            obj.N = j2 % 100;
            String str2 = j3 == 1 ? C6661pn0.b[1] : C6661pn0.b[(int) j3];
            arrayList.add(str2 + " " + C6661pn0.g);
        }
        long j4 = obj.N;
        if (j4 > 0) {
            arrayList.add(C6661pn0.b[(int) j4]);
        }
        return SK.R(arrayList, " ", null, null, null, 62);
    }

    public static final void s(TG1 tg1, ArrayList arrayList, long j, String str) {
        String j2;
        long j3 = tg1.N;
        if (j3 < j) {
            return;
        }
        long j4 = j3 / j;
        tg1.N = j3 % j;
        C6661pn0 c6661pn0 = a;
        if (j4 == 1) {
            c6661pn0.getClass();
            j2 = AbstractC3830eU.j(C6661pn0.b[1], " ", str);
        } else if (j4 <= 100) {
            c6661pn0.getClass();
            j2 = AbstractC3830eU.j(C6661pn0.b[(int) j4], " ", str);
        } else {
            j2 = AbstractC3830eU.j(r(j4, false), " ", str);
        }
        arrayList.add(j2);
    }
}
