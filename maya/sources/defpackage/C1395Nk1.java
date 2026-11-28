package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: Nk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1395Nk1 {
    public static final Map a = CP0.f(new C1727Qp1("story", "sad"), new C1727Qp1("kahani", "sad"), new C1727Qp1("narrate", "sad"));
    public static final Map b = CP0.f(new C1727Qp1("jealous", "sulk"), new C1727Qp1("flirty", "tease"), new C1727Qp1("sleepy", "calm"), new C1727Qp1("worried", "sad"), new C1727Qp1("longing", "sad"), new C1727Qp1("proud", "happy"));
    public static final boolean[] c;
    public static final String d;

    /* JADX WARN: Type inference failed for: r2v6, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r3v2, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r5v4, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r6v3, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r7v3, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r8v3, types: [zy0, xy0] */
    /* JADX WARN: Type inference failed for: r9v3, types: [zy0, xy0] */
    static {
        boolean[] zArr = new boolean[128];
        for (C9204zy0 c9204zy0 : TK.m(new C8704xy0(2305, 2307, 1), new C8704xy0(2309, 2315, 1), new C8704xy0(2317, 2321, 1), new C8704xy0(2323, 2362, 1), new C8704xy0(2364, 2371, 1), new C8704xy0(2373, 2381, 1), new C8704xy0(2387, 2387, 1), new C8704xy0(2392, 2400, 1))) {
            int i = c9204zy0.N;
            int i2 = c9204zy0.O;
            if (i <= i2) {
                while (true) {
                    zArr[i - 2304] = true;
                    if (i != i2) {
                        i++;
                    }
                }
            }
        }
        c = zArr;
        d = "\u0013.";
    }

    public static String a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (!AbstractC7160rn0.h(charAt)) {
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

    public static boolean b(char c2) {
        return c2 == '?' || c2 == '!' || c2 == '.' || c2 == '\n' || c2 == 2404 || c2 == 8230;
    }

    public static boolean c(int i) {
        return 2304 <= i && i < 2432 && c[i - 2304];
    }

    public static String d(String str, Set set) {
        String str2;
        if (str == null) {
            str = "";
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean h = AbstractC7160rn0.h(str.charAt(!z ? i : length));
            if (z) {
                if (!h) {
                    break;
                }
                length--;
            } else if (h) {
                i++;
            } else {
                z = true;
            }
        }
        String lowerCase = str.subSequence(i, length + 1).toString().toLowerCase(Locale.ROOT);
        String str3 = (String) a.get(lowerCase);
        if (str3 != null) {
            lowerCase = str3;
        }
        if (set.contains(lowerCase)) {
            return lowerCase;
        }
        String str4 = (String) b.get(lowerCase);
        if (str4 != null) {
            lowerCase = str4;
        }
        return set.contains(lowerCase) ? lowerCase : (set.contains("neutral") || (str2 = (String) SK.Z(set)) == null) ? "neutral" : str2;
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, UG1] */
    public static InterfaceC1188Lk1 e(String str, String str2, Set set) {
        char charAt;
        char charAt2;
        String str3;
        String str4;
        int i = 0;
        String s = AbstractC2396Xa2.s(str, "\r", "", false);
        int i2 = 0;
        while (true) {
            int length = s.length();
            C1084Kk1 c1084Kk1 = C1084Kk1.a;
            if (i2 >= length) {
                return c1084Kk1;
            }
            if (!AbstractC7160rn0.h(s.charAt(i2))) {
                ?? obj = new Object();
                obj.N = d(str2, set);
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                ?? obj2 = new Object();
                int i3 = i;
                while (i3 < s.length() && obj2.N == null) {
                    int i4 = -1;
                    if (s.charAt(i3) == '[') {
                        int i5 = i3 + 1;
                        int i6 = i5;
                        while (i6 < s.length() && (('a' <= (charAt = s.charAt(i6)) && charAt < '{') || (('A' <= (charAt2 = s.charAt(i6)) && charAt2 < '[') || s.charAt(i6) == '_'))) {
                            i6++;
                        }
                        if (i6 > i5 && i6 < s.length() && s.charAt(i6) == ']') {
                            i4 = i6 + 1;
                        }
                    }
                    int i7 = i4;
                    if (i7 > 0) {
                        f(obj2, sb, false, arrayList, obj, "");
                        String lowerCase = s.substring(i3 + 1, i7 - 1).toLowerCase(Locale.ROOT);
                        String str5 = (String) a.get(lowerCase);
                        if (str5 == null) {
                            str5 = lowerCase;
                        }
                        if (set.contains(str5) || b.containsKey(lowerCase)) {
                            obj.N = d(lowerCase, set);
                        }
                        i3 = i7;
                    } else {
                        char charAt3 = s.charAt(i3);
                        if (b(charAt3)) {
                            boolean z = false;
                            boolean z2 = false;
                            boolean z3 = false;
                            while (i3 < s.length() && b(s.charAt(i3))) {
                                char charAt4 = s.charAt(i3);
                                if (charAt4 != '\n' && charAt4 != 8230) {
                                    z3 = true;
                                }
                                if (charAt4 == '?') {
                                    z = true;
                                }
                                if (charAt4 == '!') {
                                    z2 = true;
                                }
                                i3++;
                            }
                            if (z) {
                                str4 = "?";
                            } else if (z2) {
                                str4 = "!";
                            } else if (z3) {
                                str4 = "।";
                            } else {
                                str3 = "";
                                f(obj2, sb, false, arrayList, obj, str3);
                            }
                            str3 = str4;
                            f(obj2, sb, false, arrayList, obj, str3);
                        } else {
                            sb.append(charAt3);
                            i3++;
                        }
                    }
                }
                if (obj2.N == null) {
                    f(obj2, sb, false, arrayList, obj, "");
                }
                List list = (List) obj2.N;
                return list != null ? new C0980Jk1(SK.l0(list, 20)) : arrayList.isEmpty() ? c1084Kk1 : new C0876Ik1(arrayList);
            }
            i2++;
            i = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0220, code lost:
    
        if (r6 != 700) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a1, code lost:
    
        if (r9 < 129792) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00aa, code lost:
    
        if (r9 < 10176) goto L58;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x0093. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x0096. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ac A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(UG1 ug1, StringBuilder sb, boolean z, ArrayList arrayList, UG1 ug12, String str) {
        int i;
        char charAt;
        if (ug1.N != null) {
            sb.setLength(0);
            return;
        }
        boolean z2 = !z;
        StringBuilder sb2 = new StringBuilder(sb.length());
        int i2 = 0;
        while (i2 < sb.length()) {
            int codePointAt = Character.codePointAt(sb, i2);
            int charCount = Character.charCount(codePointAt) + i2;
            boolean z3 = z2 && (codePointAt == 39 || codePointAt == 8217 || codePointAt == 8216 || codePointAt == 700) && i2 > 0 && c(sb.charAt(i2 - 1)) && charCount < sb.length() && c(sb.charAt(charCount));
            if (codePointAt != 34 && codePointAt != 35 && codePointAt != 60 && codePointAt != 62 && codePointAt != 91 && codePointAt != 93 && codePointAt != 65039 && codePointAt != 95 && codePointAt != 96 && codePointAt != 8216 && codePointAt != 8217 && codePointAt != 8220 && codePointAt != 8221) {
                switch (codePointAt) {
                    default:
                        switch (codePointAt) {
                            default:
                                if (126976 <= codePointAt) {
                                    break;
                                }
                                if (9728 <= codePointAt) {
                                    break;
                                }
                                sb2.appendCodePoint(codePointAt);
                                break;
                            case 123:
                            case 124:
                            case 125:
                            case 126:
                                if (!z3) {
                                    sb2.append(' ');
                                    break;
                                }
                                sb2.appendCodePoint(codePointAt);
                                break;
                        }
                    case 40:
                    case 41:
                    case 42:
                        break;
                }
                i2 = charCount;
            }
            if (!z3) {
            }
            sb2.appendCodePoint(codePointAt);
            i2 = charCount;
        }
        String sb3 = sb2.toString();
        sb.setLength(0);
        String m = AbstractC7160rn0.m(sb3);
        TreeSet treeSet = null;
        int i3 = 0;
        while (i3 < m.length()) {
            char charAt2 = m.charAt(i3);
            if (('a' > charAt2 || charAt2 >= '{') && ('A' > charAt2 || charAt2 >= '[')) {
                i3++;
            } else {
                int i4 = i3 + 1;
                for (char c2 = '{'; i4 < m.length() && (('a' <= (charAt = m.charAt(i4)) && charAt < c2) || (('A' <= charAt && charAt < '[') || m.charAt(i4) == '\'' || m.charAt(i4) == '-' || m.charAt(i4) == 8217)); c2 = '{') {
                    i4++;
                }
                if (treeSet == null) {
                    treeSet = new TreeSet();
                }
                treeSet.add(m.substring(i3, i4));
                i3 = i4;
            }
        }
        Collection q0 = treeSet != null ? SK.q0(treeSet) : H30.N;
        if (!q0.isEmpty()) {
            ug1.N = q0;
            return;
        }
        if (z) {
            String a2 = a(a(m).concat(str));
            for (int i5 = 0; i5 < a2.length(); i5++) {
                char charAt3 = a2.charAt(i5);
                if (2304 <= charAt3 && charAt3 < 2432) {
                    arrayList.add(new C1291Mk1((String) ug12.N, a2));
                    return;
                }
            }
            return;
        }
        StringBuilder sb4 = new StringBuilder(m.length());
        int length = m.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt4 = m.charAt(i6);
            if (charAt4 == '!' || charAt4 == ',' || charAt4 == '.' || charAt4 == '?' || charAt4 == 1548 || charAt4 == 2404 || charAt4 == 8230 || charAt4 == ':' || charAt4 == ';' || charAt4 == 8211 || charAt4 == 8212) {
                charAt4 = ' ';
            }
            sb4.append(charAt4);
        }
        String sb5 = sb4.toString();
        StringBuilder sb6 = new StringBuilder(sb5.length() + 4);
        while (i < sb5.length()) {
            int codePointAt2 = Character.codePointAt(sb5, i);
            int charCount2 = Character.charCount(codePointAt2) + i;
            if (c(codePointAt2)) {
                sb6.appendCodePoint(codePointAt2);
            } else {
                C6661pn0 c6661pn0 = AbstractC7160rn0.a;
                if (AbstractC7160rn0.h(sb5.charAt(i))) {
                    sb6.append(' ');
                } else if (codePointAt2 != 8204 && codePointAt2 != 8205 && codePointAt2 != 8288 && codePointAt2 != 65279 && codePointAt2 != 173) {
                    if (codePointAt2 == 2384) {
                        sb6.append(' ');
                        sb6.append(d);
                        sb6.append(' ');
                    } else {
                        if (codePointAt2 != 39 && codePointAt2 != 8217) {
                            if (codePointAt2 != 8216) {
                            }
                        }
                        i = (i > 0 && c(sb5.charAt(i - 1)) && charCount2 < sb5.length() && c(sb5.charAt(charCount2))) ? charCount2 : 0;
                        int type = Character.getType(codePointAt2);
                        if (type != 6 && type != 8 && type != 7) {
                            sb6.append(' ');
                        }
                    }
                }
            }
        }
        String a3 = a(sb6.toString());
        for (int i7 = 0; i7 < a3.length(); i7++) {
            char charAt5 = a3.charAt(i7);
            if (c(charAt5) && ((2309 <= charAt5 && charAt5 < 2362) || (2392 <= charAt5 && charAt5 < 2401))) {
                arrayList.add(new C1291Mk1((String) ug12.N, a3));
                return;
            }
        }
    }
}
