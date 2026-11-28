package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: nr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6177nr0 {
    public static final byte[] a = {1, 2, 3};
    public static final C6534pH1 b = new C6534pH1("\\s+");

    public static int a(float[] fArr, int i, int i2, byte[] bArr, byte b2) {
        byte b3;
        int i3 = -1;
        float f = Float.NEGATIVE_INFINITY;
        for (int i4 = 0; i4 < i2; i4++) {
            if (b2 == 0 || (b3 = bArr[i4]) == 0 || b3 == b2) {
                float f2 = fArr[i + i4];
                if (i3 < 0 || f2 > f) {
                    i3 = i4;
                    f = f2;
                }
            }
        }
        return i3;
    }

    public static float b(float[] fArr, int i, List list) {
        byte[] bArr;
        int i2 = i + 1;
        if (i <= 0 || fArr.length % i2 != 0) {
            return 0.0f;
        }
        byte[] bArr2 = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr2[i3] = f((String) SK.N(i3, list));
        }
        for (int i4 = 0; i4 < i2; i4++) {
            if (bArr2[i4] == 3) {
                int length = fArr.length / i2;
                double d = 0.0d;
                double d2 = 0.0d;
                for (int i5 = 0; i5 < length; i5++) {
                    int i6 = 0;
                    while (i6 < i2) {
                        byte b2 = bArr2[i6];
                        if (b2 != 0) {
                            bArr = bArr2;
                            double exp = Math.exp(fArr[(i5 * i2) + i6]);
                            if (b2 == 3) {
                                d += exp;
                            } else {
                                d2 += exp;
                            }
                        } else {
                            bArr = bArr2;
                        }
                        i6++;
                        bArr2 = bArr;
                    }
                }
                double d3 = d2 + d;
                if (d3 > 0.0d) {
                    return (float) (d / d3);
                }
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public static String c(int[] iArr, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i : iArr) {
            String str = (String) SK.N(i, list);
            if (str != null && (!AbstractC2396Xa2.u(str, "<", false) || !AbstractC2396Xa2.m(str, ">", false))) {
                sb.append(str);
            }
        }
        return AbstractC1564Pa2.s0(b.g(sb.toString().replace((char) 9601, ' '), " ")).toString();
    }

    public static C5677lr0 d(float[] fArr, int i, List list, C5927mr0 c5927mr0) {
        int i2;
        int i3;
        ArrayList arrayList;
        String str;
        Set set;
        int i4;
        int i5;
        ArrayList arrayList2;
        byte[] bArr;
        int i6;
        int i7 = i + 1;
        if (i <= 0 || fArr.length % i7 != 0) {
            return null;
        }
        int length = fArr.length / i7;
        byte[] bArr2 = new byte[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            bArr2[i8] = f((String) SK.N(i8, list));
        }
        float[] copyOf = Arrays.copyOf(fArr, fArr.length);
        for (int i9 = 0; i9 < i7; i9++) {
            if (bArr2[i9] == c5927mr0.a) {
                for (int i10 = 0; i10 < length; i10++) {
                    int i11 = (i10 * i7) + i9;
                    copyOf[i11] = copyOf[i11] - c5927mr0.b;
                }
            }
        }
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = a(copyOf, i12 * i7, i7, bArr2, (byte) 0);
        }
        ArrayList arrayList3 = new ArrayList();
        int i13 = 0;
        int i14 = 0;
        int i15 = -1;
        double d = 0.0d;
        while (i14 < length) {
            int i16 = iArr[i14];
            if (i16 == i || i16 == i15 || h((String) SK.N(i16, list))) {
                i6 = length;
            } else {
                i6 = length;
                d = Math.exp(fArr[(i14 * i7) + i16]) + d;
                i13++;
                if (arrayList3.isEmpty() || AbstractC1564Pa2.f0((CharSequence) list.get(i16), (char) 9601)) {
                    arrayList3.add(new C1727Qp1(Integer.valueOf(i14), TK.o(Integer.valueOf(i16))));
                } else {
                    ((List) ((C1727Qp1) SK.S(arrayList3)).O).add(Integer.valueOf(i16));
                }
            }
            i14++;
            i15 = i16;
            length = i6;
        }
        int i17 = length;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList3.iterator();
        int i18 = 0;
        int i19 = 0;
        while (it.hasNext()) {
            int i20 = i18 + 1;
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            int intValue = ((Number) c1727Qp1.N).intValue();
            List list2 = (List) c1727Qp1.O;
            int intValue2 = i20 < arrayList3.size() ? ((Number) ((C1727Qp1) arrayList3.get(i20)).N).intValue() : i17;
            ArrayList arrayList4 = new ArrayList(UK.t(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Byte.valueOf(bArr2[((Number) it2.next()).intValue()]));
                it = it;
            }
            Iterator it3 = it;
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                if (((Number) next).byteValue() != 0) {
                    arrayList5.add(next);
                }
            }
            Set t0 = SK.t0(arrayList5);
            if (t0.size() < 2) {
                str = SK.R(list2, "", null, null, new C1457Oa(22, list), 30);
                i3 = i7;
                i2 = i20;
                arrayList = arrayList3;
            } else {
                i19++;
                byte[] bArr3 = a;
                i2 = i20;
                int i21 = 0;
                C1727Qp1 c1727Qp12 = null;
                while (i21 < 3) {
                    byte b2 = bArr3[i21];
                    int i22 = i19;
                    if (t0.contains(Byte.valueOf(b2))) {
                        StringBuilder sb2 = new StringBuilder();
                        set = t0;
                        arrayList2 = arrayList3;
                        int i23 = intValue;
                        int i24 = -1;
                        double d2 = 0.0d;
                        while (i23 < intValue2) {
                            int i25 = intValue2;
                            byte[] bArr4 = bArr3;
                            int a2 = a(copyOf, i23 * i7, i7, bArr2, b2);
                            int i26 = i7;
                            byte b3 = b2;
                            d2 += copyOf[r8 + a2];
                            if (a2 != i && a2 != i24 && !h((String) SK.N(a2, list))) {
                                sb2.append((String) list.get(a2));
                            }
                            i23++;
                            i24 = a2;
                            intValue2 = i25;
                            bArr3 = bArr4;
                            i7 = i26;
                            b2 = b3;
                        }
                        i4 = i7;
                        i5 = intValue2;
                        bArr = bArr3;
                        Double valueOf = Double.valueOf(d2);
                        C1727Qp1 c1727Qp13 = new C1727Qp1(valueOf, sb2.toString());
                        if (c1727Qp12 == null || valueOf.doubleValue() > ((Number) c1727Qp12.N).doubleValue()) {
                            c1727Qp12 = c1727Qp13;
                        }
                    } else {
                        set = t0;
                        i4 = i7;
                        i5 = intValue2;
                        arrayList2 = arrayList3;
                        bArr = bArr3;
                    }
                    i21++;
                    i19 = i22;
                    t0 = set;
                    arrayList3 = arrayList2;
                    intValue2 = i5;
                    bArr3 = bArr;
                    i7 = i4;
                }
                i3 = i7;
                arrayList = arrayList3;
                str = (String) c1727Qp12.O;
            }
            sb.append(' ');
            sb.append(str.replace((char) 9601, ' '));
            it = it3;
            i18 = i2;
            arrayList3 = arrayList;
            i7 = i3;
        }
        List h = b.h(0, sb.toString());
        ArrayList arrayList6 = new ArrayList();
        for (Object obj : h) {
            if (((String) obj).length() > 0) {
                arrayList6.add(obj);
            }
        }
        ArrayList arrayList7 = new ArrayList(UK.t(arrayList6, 10));
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            arrayList7.add(i((String) it5.next()));
        }
        ArrayList arrayList8 = new ArrayList();
        Iterator it6 = arrayList7.iterator();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            if (((String) next2).length() > 0) {
                arrayList8.add(next2);
            }
        }
        return new C5677lr0(SK.R(arrayList8, " ", null, null, null, 62), i13 == 0 ? 0.0f : (float) (d / i13), i19, 56);
    }

    public static ArrayList e(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1564Pa2.v0((String) it.next(), '\r'));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            arrayList3.add(AbstractC1564Pa2.l0(str2, '\t', str2));
        }
        return arrayList3;
    }

    public static byte f(String str) {
        if (str == null || h(str)) {
            return (byte) 0;
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (2304 <= charAt && charAt < 2432) {
                return (byte) 2;
            }
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt2 = str.charAt(i2);
            if (2432 <= charAt2 && charAt2 < 2560) {
                return (byte) 3;
            }
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char charAt3 = str.charAt(i3);
            if ('a' <= charAt3 && charAt3 < '{') {
                return (byte) 1;
            }
        }
        return (byte) 0;
    }

    public static boolean g(List list) {
        String str = (String) SK.M(list);
        String lowerCase = str != null ? AbstractC1564Pa2.l0(str, '-', str).toLowerCase(Locale.ROOT) : null;
        return TX2.b(lowerCase, "hi") || TX2.b(lowerCase, "bn");
    }

    public static boolean h(String str) {
        return str == null || (AbstractC2396Xa2.u(str, "<", false) && AbstractC2396Xa2.m(str, ">", false));
    }

    public static String i(String str) {
        String str2;
        int i;
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ((2304 > charAt || charAt >= 2308) && ((2362 > charAt || charAt >= 2384 || charAt == 2365) && ((2385 > charAt || charAt >= 2392) && ((2402 > charAt || charAt >= 2404) && ((2433 > charAt || charAt >= 2436) && charAt != 2492 && ((2494 > charAt || charAt >= 2510) && charAt != 2519 && (2530 > charAt || charAt >= 2532))))))) {
                str2 = str.substring(i2);
                break;
            }
        }
        str2 = "";
        StringBuilder sb = new StringBuilder(str2.length());
        int length2 = str2.length();
        while (i < length2) {
            char charAt2 = str2.charAt(i);
            if (j(charAt2) && sb.length() > 0) {
                char charAt3 = sb.charAt(sb.length() - 1);
                if (charAt3 == 2381 || charAt3 == 2509) {
                    sb.setLength(sb.length() - 1);
                } else {
                    i = j(charAt3) ? i + 1 : 0;
                }
            }
            sb.append(charAt2);
        }
        return sb.toString();
    }

    public static boolean j(char c) {
        return (2366 <= c && c < 2381) || (2389 <= c && c < 2392) || ((2402 <= c && c < 2404) || ((2494 <= c && c < 2509) || c == 2519 || (2530 <= c && c < 2532)));
    }
}
