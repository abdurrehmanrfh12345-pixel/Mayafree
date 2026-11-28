package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: lZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5607lZ2 {
    public static C4181ft a(int i, int i2, int i3) {
        C4181ft c8063vP;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if (i != -2) {
            if (i == -1) {
                if (i2 == 1) {
                    return new C8063vP(1, 2, null);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
            if (i != 0) {
                return i != Integer.MAX_VALUE ? i2 == 1 ? new C4181ft(i, null) : new C8063vP(i, i2, null) : new C4181ft(Reader.READ_DONE, null);
            }
            c8063vP = i2 == 1 ? new C4181ft(0, null) : new C8063vP(1, i2, null);
        } else if (i2 == 1) {
            InterfaceC5262kC.e.getClass();
            c8063vP = new C4181ft(C5011jC.b, null);
        } else {
            c8063vP = new C8063vP(1, i2, null);
        }
        return c8063vP;
    }

    public static final int b(HashMap hashMap, ArrayList arrayList, ArrayList arrayList2, String str, String str2) {
        C1727Qp1 c1727Qp1 = new C1727Qp1(str, str2);
        Object obj = hashMap.get(c1727Qp1);
        if (obj == null) {
            arrayList.add(str);
            arrayList2.add(str2);
            obj = Integer.valueOf(arrayList.size() - 1);
            hashMap.put(c1727Qp1, obj);
        }
        return ((Number) obj).intValue();
    }

    public static int c(String str, int i, String str2) {
        int i2;
        int i3;
        char c = 0;
        if (str.equals(str2)) {
            return 0;
        }
        if (Math.abs(str.length() - str2.length()) > i) {
            return i + 1;
        }
        if (str.length() == 0) {
            return str2.length();
        }
        if (str2.length() == 0) {
            return str.length();
        }
        int[] iArr = new int[str2.length() + 1];
        int length = str2.length() + 1;
        int[] iArr2 = new int[length];
        for (int i4 = 0; i4 < length; i4++) {
            iArr2[i4] = i4;
        }
        int[] iArr3 = new int[str2.length() + 1];
        int length2 = str.length();
        if (1 <= length2) {
            int i5 = 1;
            while (true) {
                iArr3[c] = i5;
                int length3 = str2.length();
                if (1 <= length3) {
                    int i6 = 1;
                    i3 = i5;
                    while (true) {
                        int i7 = i5 - 1;
                        int i8 = i6 - 1;
                        i2 = length2;
                        int min = Math.min(iArr2[i6] + 1, Math.min(iArr3[i8] + 1, iArr2[i8] + (str.charAt(i7) == str2.charAt(i8) ? 0 : 1)));
                        if (i5 > 1 && i6 > 1) {
                            char charAt = str.charAt(i7);
                            int i9 = i6 - 2;
                            if (charAt == str2.charAt(i9) && str.charAt(i5 - 2) == str2.charAt(i8)) {
                                min = Math.min(min, iArr[i9] + 1);
                            }
                        }
                        iArr3[i6] = min;
                        if (min < i3) {
                            i3 = min;
                        }
                        if (i6 == length3) {
                            break;
                        }
                        i6++;
                        length2 = i2;
                    }
                } else {
                    i2 = length2;
                    i3 = i5;
                }
                if (i3 > i) {
                    return i + 1;
                }
                int i10 = i2;
                if (i5 == i10) {
                    iArr2 = iArr3;
                    break;
                }
                i5++;
                length2 = i10;
                c = 0;
                int[] iArr4 = iArr3;
                iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr4;
            }
        }
        return iArr2[str2.length()];
    }

    public static String d(YF0 yf0) {
        String a = IB0.a(yf0.b);
        String concat = yf0.c.isEmpty() ? " - abhi koi signal nahi" : ": ".concat(SK.R(yf0.c, ", ", null, null, null, 62));
        StringBuilder i = AbstractC1815Rl1.i(a, " (");
        i.append(yf0.a);
        i.append(" points)");
        i.append(concat);
        return i.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List e(String str, String str2, JQ1 jq1) {
        C9204zy0 c9204zy0;
        int type;
        ArrayList j = ZQ1.j(str2, jq1);
        ArrayList<String> arrayList = new ArrayList();
        Iterator it = j.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!SU1.h.contains((String) next)) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = ZQ1.j(str2, jq1);
        }
        if (arrayList.isEmpty() || str.length() == 0) {
            return H30.N;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z = false;
        int i = 0;
        int i2 = -1;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            Object[] objArr = Character.isLetterOrDigit(codePointAt) || (type = Character.getType(codePointAt)) == 6 || type == 8;
            if (objArr != false && i2 < 0) {
                i2 = i;
            }
            if (objArr == false && i2 >= 0) {
                arrayList3.add(BU2.v(i2, i));
                i2 = -1;
            }
            i += Character.charCount(codePointAt);
        }
        if (i2 >= 0) {
            arrayList3.add(BU2.v(i2, str.length()));
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C9204zy0 c9204zy02 = (C9204zy0) it2.next();
            int i3 = c9204zy02.N;
            int i4 = c9204zy02.O;
            String substring = str.substring(i3, i4 + 1);
            String b = ZQ1.b(ZQ1.g(substring, jq1));
            if (b.length() != 0) {
                for (String str3 : arrayList) {
                    if (b.equals(str3)) {
                        arrayList2.add(c9204zy02);
                    } else {
                        boolean u = AbstractC2396Xa2.u(b, str3, z);
                        int i5 = c9204zy02.N;
                        if (u) {
                            int i6 = i5;
                            while (i6 <= i4) {
                                i6++;
                                Set set = ZQ1.a;
                                if (ZQ1.b(ZQ1.g(str.substring(i5, i6), jq1)).length() >= str3.length()) {
                                    break;
                                }
                            }
                            while (i6 <= i4) {
                                int i7 = i6 + 1;
                                Set set2 = ZQ1.a;
                                if (!ZQ1.b(ZQ1.g(str.substring(i5, i7), jq1)).equals(ZQ1.b(ZQ1.g(str.substring(i5, i6), jq1)))) {
                                    break;
                                }
                                i6 = i7;
                            }
                            arrayList2.add(BU2.v(i5, i6));
                            z = false;
                        } else {
                            if (h(str3, b, null, null) < 0.66f || str3.length() < 4) {
                                z = false;
                            } else {
                                z = false;
                                z = false;
                                if (!AbstractC1564Pa2.x(b, str3, false)) {
                                    arrayList2.add(c9204zy02);
                                }
                            }
                            if (str3.length() >= 4 && AbstractC1564Pa2.x(b, str3, z)) {
                                Locale locale = Locale.ROOT;
                                int L = AbstractC1564Pa2.L(substring.toLowerCase(locale), AbstractC1564Pa2.s0(str2).toString().toLowerCase(locale), z ? 1 : 0, z, 6);
                                if (L >= 0) {
                                    int i8 = i5 + L;
                                    c9204zy0 = BU2.v(i8, AbstractC1564Pa2.s0(str2).toString().length() + i8);
                                } else {
                                    c9204zy0 = c9204zy02;
                                }
                                arrayList2.add(c9204zy0);
                            }
                        }
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (!((C9204zy0) next2).isEmpty()) {
                    arrayList4.add(next2);
                }
            }
            List<C9204zy0> k0 = SK.k0(arrayList4, new C8403wl1(24));
            arrayList2 = new ArrayList();
            for (C9204zy0 c9204zy03 : k0) {
                C9204zy0 c9204zy04 = (C9204zy0) SK.T(arrayList2);
                if (c9204zy04 != null) {
                    int i9 = c9204zy03.N;
                    int i10 = c9204zy04.O;
                    if (i9 <= i10 + 1) {
                        arrayList2.set(arrayList2.size() - 1, new C8704xy0(c9204zy04.N, Math.max(i10, c9204zy03.O), 1));
                    }
                }
                arrayList2.add(c9204zy03);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x007c, code lost:
    
        g(r0, r1, r12.d, "jaldi chahiye");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (r2.equals("high") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r2.equals("asap") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0056, code lost:
    
        if (r2.equals("aaj") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005f, code lost:
    
        if (r2.equals("urgent") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
    
        if (r2.equals("medium") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0079, code lost:
    
        if (r2.equals("is hafte") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0029, code lost:
    
        if (r2.equals("today") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fe, code lost:
    
        if (r2.equals("whatsapp") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
    
        g(r0, r1, r12.i, "seedha enquiry ki");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0062, code lost:
    
        g(r0, r1, r12.c, "urgent hai");
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0108, code lost:
    
        if (r2.equals("website") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0111, code lost:
    
        if (r2.equals("walk-in") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x011a, code lost:
    
        if (r2.equals("form") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0123, code lost:
    
        if (r2.equals("call") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if (r2.equals("jaldi") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012c, code lost:
    
        if (r2.equals("") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0135, code lost:
    
        if (r2.equals("referral") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015a, code lost:
    
        g(r0, r1, r12.h, "referral se aaya");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013e, code lost:
    
        if (r2.equals("walkin") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x014f, code lost:
    
        if (r2.equals("reference") == false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0158, code lost:
    
        if (r2.equals("jaan pehchan") != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003b, code lost:
    
        if (r2.equals("soon") == false) goto L34;
     */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static YF0 f(VF0 vf0, C8683xt c8683xt, long j, XF0 xf0) {
        ?? obj = new Object();
        ArrayList arrayList = new ArrayList();
        String lowerCase = AbstractC1564Pa2.s0(vf0.j).toString().toLowerCase(Locale.ROOT);
        switch (lowerCase.hashCode()) {
            case -1689629880:
                break;
            case -1078030475:
                break;
            case -836906175:
                break;
            case 96330:
                break;
            case 3003361:
                break;
            case 3202466:
                break;
            case 3536187:
                break;
            case 100889946:
                break;
            case 110534465:
                break;
        }
        if (!AbstractC2396Xa2.p(vf0.h)) {
            g(obj, arrayList, xf0.e, "budget bataya");
        }
        if (!AbstractC2396Xa2.p(vf0.d)) {
            g(obj, arrayList, xf0.f, "phone number hai");
        }
        String str = vf0.g;
        if ((!AbstractC2396Xa2.p(str)) && c8683xt != null) {
            List<String> list = c8683xt.f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (String str2 : list) {
                    if (AbstractC1564Pa2.x(str2, str, true) || AbstractC1564Pa2.x(str, str2, true)) {
                        g(obj, arrayList, xf0.g, "service hamari list me hai");
                    }
                }
            }
        }
        String str3 = vf0.f;
        String lowerCase2 = AbstractC1564Pa2.s0(str3).toString().toLowerCase(Locale.ROOT);
        switch (lowerCase2.hashCode()) {
            case -1298996631:
                break;
            case -925155509:
                break;
            case -795193170:
                break;
            case -722568291:
                break;
            case 0:
                break;
            case 3045982:
                break;
            case 3148996:
                break;
            case 1118757801:
                break;
            case 1224335515:
                break;
            case 1934780818:
                break;
            default:
                g(obj, arrayList, xf0.j, "source: ".concat(str3));
                break;
        }
        long j2 = vf0.m;
        if (j2 > 0 && j - j2 <= 172800000) {
            g(obj, arrayList, xf0.k, "2 din se naya");
        }
        int ordinal = vf0.k.ordinal();
        if (ordinal == 2) {
            g(obj, arrayList, xf0.l, "qualified hai");
        } else if (ordinal == 3) {
            g(obj, arrayList, xf0.m, "quotation ja chuki hai");
        }
        int i = obj.N;
        return new YF0(i, i < xf0.a ? i >= xf0.b ? 2 : 3 : 1, arrayList);
    }

    public static final void g(SG1 sg1, ArrayList arrayList, int i, String str) {
        if (i != 0) {
            sg1.N += i;
            arrayList.add(str + " (+" + i + ")");
        }
    }

    public static float h(String str, String str2, String str3, String str4) {
        int max;
        int min;
        int c;
        float f = 0.0f;
        if (str.length() == 0 || str2.length() == 0) {
            return 0.0f;
        }
        if (str.equals(str2)) {
            return 1.0f;
        }
        int length = str.length();
        int length2 = str2.length();
        if (length2 > length && AbstractC2396Xa2.u(str2, str, false)) {
            if (length == 1) {
                return 0.55f;
            }
            return 0.8f + ((length * 0.12f) / length2);
        }
        int i = 3;
        if (length <= 3) {
            i = 0;
        } else if (length <= 5) {
            i = 1;
        } else if (length <= 8) {
            i = 2;
        }
        if (i > 0 && Math.abs(length - length2) <= i && (c = c(str, i, str2)) <= i) {
            f = 0.86f - (c * 0.1f);
        }
        if (i > 0 && length2 > length && ((str.charAt(0) == str2.charAt(0) || (length > 1 && str.charAt(0) == str2.charAt(1) && str.charAt(1) == str2.charAt(0))) && (max = Math.max(2, length - 1)) <= (min = Math.min(length2 - 1, length + 1)))) {
            while (true) {
                int c2 = c(str, i, str2.substring(0, max));
                if (1 <= c2 && c2 <= i) {
                    f = Math.max(f, 0.76f - ((c2 - 1) * 0.1f));
                }
                if (max == min) {
                    break;
                }
                max++;
            }
        }
        if (length >= 4 && length2 > length && AbstractC1564Pa2.x(str2, str, false)) {
            f = Math.max(f, 0.62f);
        }
        if (str3 == null) {
            return f;
        }
        if (str4 == null) {
            str4 = ZQ1.h(str2);
        }
        return str4.equals(str3) ? Math.max(f, 0.7f) : f;
    }
}
