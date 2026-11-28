package defpackage;

import android.content.Context;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: sb1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7363sb1 implements InterfaceC5330kT, InterfaceC0685Go2, InterfaceC2629Zh, InterfaceC2469Xt, XG, KR {
    public static volatile WW i0;
    public static volatile C7363sb1 l0;
    public final /* synthetic */ int N;
    public static final C2657Zo O = new C2657Zo(-1.0f, -1.0f);
    public static final C2657Zo P = new C2657Zo(0.0f, -1.0f);
    public static final C2657Zo Q = new C2657Zo(1.0f, -1.0f);
    public static final C2657Zo R = new C2657Zo(-1.0f, 0.0f);
    public static final C2657Zo S = new C2657Zo(0.0f, 0.0f);
    public static final C2657Zo T = new C2657Zo(1.0f, 0.0f);
    public static final C2657Zo U = new C2657Zo(-1.0f, 1.0f);
    public static final C2657Zo V = new C2657Zo(0.0f, 1.0f);
    public static final C2657Zo W = new C2657Zo(1.0f, 1.0f);
    public static final C2553Yo X = new C2553Yo(-1.0f);
    public static final C2553Yo Y = new C2553Yo(0.0f);
    public static final C2553Yo Z = new C2553Yo(1.0f);
    public static final C2449Xo a0 = new C2449Xo(-1.0f);
    public static final C2449Xo b0 = new C2449Xo(0.0f);
    public static final C2449Xo c0 = new C2449Xo(1.0f);
    public static final C7363sb1 d0 = new C7363sb1(2, 0);
    public static final C7363sb1 e0 = new C7363sb1(3, 0);
    public static final /* synthetic */ C7363sb1 f0 = new C7363sb1(4, 0);
    public static final C7363sb1 g0 = new C7363sb1(5, 0);
    public static final C7363sb1 h0 = new C7363sb1(6, 0);
    public static final /* synthetic */ C7363sb1 j0 = new C7363sb1(7, 0);
    public static final Object k0 = new Object();
    public static final C7363sb1 m0 = new C7363sb1(9, 0);
    public static final C7363sb1 n0 = new C7363sb1(11, 0);
    public static final C3229c5 o0 = new C3229c5(11);
    public static final int[] p0 = {8, 16, 32};
    public static final /* synthetic */ C7363sb1 q0 = new C7363sb1(17, 0);

    public /* synthetic */ C7363sb1(int i, byte b) {
        this.N = i;
    }

    public static AbstractC4465h03 f(A42 a42, int i, Integer num) {
        boolean z;
        Integer num2;
        int i2;
        A42 a422;
        int i3;
        LinkedHashSet linkedHashSet;
        int i4;
        Integer num3;
        ArrayList arrayList;
        int i5;
        A42 a423;
        int i6;
        LinkedHashSet linkedHashSet2;
        int i7;
        if (a42.b()) {
            return new C7982v42(1);
        }
        if (1 > i || i >= 7) {
            return new C7982v42(2);
        }
        if (num != null && num.intValue() != a42.c) {
            return new C7982v42(3);
        }
        List list = a42.b;
        int i8 = a42.c;
        int intValue = ((Number) list.get(i8)).intValue();
        int d = a42.d(i8);
        int i9 = a42.d;
        if (i == 6 && i9 == 2) {
            return new C7732u42(new C3857ea2(i8, i, intValue, intValue, intValue, 1, 3, false, false, A42.a(a42, null, d, 0, null, null, 115)));
        }
        int i10 = intValue + i;
        if (i10 > 100) {
            z = i == 6;
            if (z) {
                i5 = i9 + 1;
                num3 = null;
                linkedHashSet2 = null;
                arrayList = null;
                i6 = 0;
                i7 = 119;
                a423 = a42;
            } else {
                num3 = null;
                arrayList = null;
                i5 = 0;
                a423 = a42;
                i6 = d;
                linkedHashSet2 = null;
                i7 = 115;
            }
            return new C7732u42(new C3857ea2(i8, i, intValue, intValue, intValue, 1, 2, z, false, A42.a(a423, arrayList, i6, i5, num3, linkedHashSet2, i7)));
        }
        C5229k32 c5229k32 = a42.f;
        boolean containsKey = c5229k32.a.containsKey(Integer.valueOf(i10));
        TreeMap treeMap = c5229k32.b;
        int i11 = containsKey ? 2 : treeMap.containsKey(Integer.valueOf(i10)) ? 3 : 1;
        Integer num4 = (Integer) c5229k32.a.get(Integer.valueOf(i10));
        int intValue2 = (num4 == null && (num4 = (Integer) treeMap.get(Integer.valueOf(i10))) == null) ? i10 : num4.intValue();
        ArrayList arrayList2 = new ArrayList(list);
        arrayList2.set(i8, Integer.valueOf(intValue2));
        if (intValue2 == 100) {
            return new C7732u42(new C3857ea2(i8, i, intValue, i10, intValue2, i11, 1, false, true, A42.a(a42, arrayList2, d, 0, Integer.valueOf(i8), null, 97)));
        }
        z = i == 6;
        if (z) {
            i2 = i9 + 1;
            num2 = null;
            linkedHashSet = null;
            i3 = 0;
            i4 = 117;
            a422 = a42;
        } else {
            num2 = null;
            i2 = 0;
            a422 = a42;
            i3 = d;
            linkedHashSet = null;
            i4 = 113;
        }
        return new C7732u42(new C3857ea2(i8, i, intValue, i10, intValue2, i11, 1, z, false, A42.a(a422, arrayList2, i3, i2, num2, linkedHashSet, i4)));
    }

    public static C3157bn1 h(C4007fB1 c4007fB1, F40 f40, C3606da1 c3606da1, MF2 mf2) {
        C6864qb1 c6864qb1 = C6864qb1.Z;
        ArrayList g = c4007fB1.g();
        Integer num = null;
        if (g.isEmpty()) {
            return null;
        }
        int i = 0;
        if (g.size() == 1) {
            return new C3157bn1(((Number) g.get(0)).intValue(), 1);
        }
        C3355ca1 c3355ca1 = new C3355ca1(f40.b, f40.i, f40.j);
        if (f40.g) {
            C4007fB1 b = c4007fB1.b();
            Iterator it = g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int intValue = ((Number) it.next()).intValue();
                b.h(intValue);
                boolean z = b.e() && b.g().isEmpty();
                b.m();
                if (z) {
                    num = Integer.valueOf(intValue);
                    break;
                }
            }
            if (num != null) {
                return new C3157bn1(num.intValue(), 2);
            }
        }
        if (f40.h) {
            int i2 = c3606da1.h(c4007fB1, c3355ca1, c6864qb1).a;
            if (i2 == 0) {
                i2 = ((Number) g.get(0)).intValue();
            }
            return new C3157bn1(i2, 5);
        }
        if (mf2.c() < f40.c) {
            return new C3157bn1(((Number) g.get(mf2.g(0, g.size()))).intValue(), 3);
        }
        int i3 = f40.e;
        List g2 = c3606da1.g(c4007fB1, c3355ca1, i3 < 1 ? 1 : i3, c6864qb1);
        if (g2.isEmpty()) {
            return new C3157bn1(((Number) g.get(0)).intValue(), 4);
        }
        if (mf2.c() < f40.d) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : g2) {
                int i4 = ((C3105ba1) obj).a;
                if (c4007fB1.a[(i4 >> 6) & 63] == 0 && ((i4 >> 15) & 3) != 2) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                g2 = arrayList;
            }
        }
        Iterator it2 = g2.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        int i5 = ((C3105ba1) it2.next()).b;
        while (it2.hasNext()) {
            int i6 = ((C3105ba1) it2.next()).b;
            if (i5 < i6) {
                i5 = i6;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : g2) {
            if (((C3105ba1) obj2).b >= i5 - i3) {
                arrayList2.add(obj2);
            }
        }
        double d = BU2.d(f40.f, 1.0d);
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(Math.exp(BU2.d((((C3105ba1) it3.next()).b - i5) / d, -50.0d))));
        }
        double c = mf2.c();
        Iterator it4 = arrayList3.iterator();
        double d2 = 0.0d;
        while (it4.hasNext()) {
            d2 += ((Number) it4.next()).doubleValue();
        }
        double d3 = c * d2;
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            int i7 = i + 1;
            d3 -= ((Number) it5.next()).doubleValue();
            if (d3 <= 0.0d) {
                return new C3157bn1(((C3105ba1) arrayList2.get(i)).a, 4);
            }
            i = i7;
        }
        return new C3157bn1(((C3105ba1) SK.S(arrayList2)).a, 4);
    }

    public static ArrayList j(HashMap hashMap, float f, float f2) {
        int[] iArr;
        int i;
        int i2;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = p0;
        int i3 = 0;
        while (true) {
            float f3 = 0.0f;
            if (i3 >= 3) {
                break;
            }
            int i4 = iArr2[i3];
            ZG2 zg2 = (ZG2) hashMap.get(Integer.valueOf(i4));
            if (zg2 != null) {
                int i5 = 640 / i4;
                float[] fArr2 = zg2.a;
                int min = Math.min(fArr2.length, zg2.b.length);
                int i6 = 0;
                while (i6 < min) {
                    float sqrt = (float) Math.sqrt(BU2.k(r11[i6], f3, 1.0f) * BU2.k(fArr2[i6], f3, 1.0f));
                    if (sqrt >= f2) {
                        float f4 = i6 % i5;
                        int i7 = i6 * 4;
                        float[] fArr3 = zg2.c;
                        float f5 = i4;
                        float f6 = (f4 + fArr3[i7]) * f5;
                        float f7 = i6 / i5;
                        float f8 = (f7 + fArr3[i7 + 1]) * f5;
                        iArr = iArr2;
                        i2 = i5;
                        float exp = ((float) Math.exp(fArr3[i7 + 2])) * f5;
                        float exp2 = ((float) Math.exp(fArr3[i7 + 3])) * f5;
                        float[] fArr4 = new float[10];
                        i = i4;
                        int i8 = 0;
                        while (i8 < 5) {
                            int i9 = i8 * 2;
                            int i10 = (i6 * 10) + i9;
                            float[] fArr5 = fArr2;
                            float[] fArr6 = zg2.d;
                            fArr4[i9] = ((fArr6[i10] + f4) * f5) / f;
                            fArr4[i9 + 1] = ((fArr6[i10 + 1] + f7) * f5) / f;
                            i8++;
                            fArr2 = fArr5;
                        }
                        fArr = fArr2;
                        arrayList.add(new A70(sqrt, (f6 - (exp / 2.0f)) / f, (f8 - (exp2 / 2.0f)) / f, exp / f, exp2 / f, fArr4));
                    } else {
                        iArr = iArr2;
                        i = i4;
                        i2 = i5;
                        fArr = fArr2;
                    }
                    i6++;
                    iArr2 = iArr;
                    i5 = i2;
                    i4 = i;
                    fArr2 = fArr;
                    f3 = 0.0f;
                }
            }
            i3++;
            iArr2 = iArr2;
        }
        ArrayList arrayList2 = new ArrayList();
        for (A70 a70 : SK.k0(arrayList, new Z52(27))) {
            if (!arrayList2.isEmpty()) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    A70 a702 = (A70) it.next();
                    float f9 = a702.b;
                    float f10 = a702.d;
                    float f11 = a70.b;
                    float f12 = a70.d;
                    float max = Math.max(0.0f, Math.min(f9 + f10, f11 + f12) - Math.max(f9, f11));
                    float f13 = a702.c;
                    float f14 = a702.e;
                    float f15 = a70.c;
                    float f16 = a70.e;
                    float max2 = Math.max(0.0f, Math.min(f13 + f14, f15 + f16) - Math.max(f13, f15)) * max;
                    float f17 = ((f12 * f16) + (f10 * f14)) - max2;
                    if ((f17 <= 0.0f ? 0.0f : max2 / f17) > 0.3f) {
                        break;
                    }
                }
            }
            arrayList2.add(a70);
            if (arrayList2.size() >= 20) {
                break;
            }
        }
        return arrayList2;
    }

    public static C7363sb1 m() {
        C7363sb1 c7363sb1;
        synchronized (k0) {
            try {
                if (l0 == null) {
                    l0 = new C7363sb1(3);
                }
                c7363sb1 = l0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7363sb1;
    }

    public static List n(String str) {
        Object obj;
        int i = 0;
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        H30 h30 = H30.N;
        if (length == 0) {
            return h30;
        }
        Iterator it = EnumC6735q50.n0.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((EnumC6735q50) obj).N, lowerCase)) {
                break;
            }
        }
        EnumC6735q50 enumC6735q50 = (EnumC6735q50) obj;
        if (enumC6735q50 != null) {
            return Collections.singletonList(enumC6735q50);
        }
        List d02 = AbstractC1564Pa2.d0(lowerCase, new char[]{' ', ',', '-', '_', '/'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d02) {
            if (((String) obj2).length() > 2) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return h30;
        }
        C2980b50 c2980b50 = EnumC6735q50.n0;
        ArrayList arrayList2 = new ArrayList();
        c2980b50.getClass();
        C2957b0 c2957b0 = new C2957b0(c2980b50, i);
        while (c2957b0.hasNext()) {
            Object next = c2957b0.next();
            EnumC6735q50 enumC6735q502 = (EnumC6735q50) next;
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    List<String> list = enumC6735q502.R;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (String str3 : list) {
                            if (TX2.b(str3, str2) || AbstractC2396Xa2.u(str3, str2, false) || AbstractC2396Xa2.u(str2, str3, false)) {
                                break;
                            }
                        }
                    }
                    if (AbstractC1564Pa2.x(enumC6735q502.O.toLowerCase(Locale.ROOT), str2, false)) {
                        arrayList2.add(next);
                        break;
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && !arrayList.isEmpty()) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                if (AbstractC7835uU1.h("sab", "sabhi", "all", "everything", "sabkuch").contains((String) it3.next())) {
                    return SK.q0(EnumC6735q50.n0);
                }
            }
        }
        return arrayList2;
    }

    public static EnumC2999bA o(String str) {
        String obj;
        Object obj2 = null;
        String lowerCase = (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) ? null : obj.toLowerCase(Locale.ROOT);
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (lowerCase.length() == 0) {
            return null;
        }
        if (AbstractC7835uU1.h("easy", "aasaan", "asaan", "simple", "halka", "beginner", "1").contains(lowerCase)) {
            return EnumC2999bA.T;
        }
        if (AbstractC7835uU1.h("medium", "normal", "theek", "beech", "2").contains(lowerCase)) {
            return EnumC2999bA.U;
        }
        if (AbstractC7835uU1.h("hard", "mushkil", "tough", "expert", "pro", "3").contains(lowerCase)) {
            return EnumC2999bA.V;
        }
        C2980b50 c2980b50 = EnumC2999bA.X;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                break;
            }
            Object next = j.next();
            if (TX2.b(((EnumC2999bA) next).N, lowerCase)) {
                obj2 = next;
                break;
            }
        }
        return (EnumC2999bA) obj2;
    }

    public static String p(C4007fB1 c4007fB1, int i, List list) {
        boolean z;
        int i2 = i & 63;
        int i3 = i >> 6;
        int i4 = i3 & 63;
        int[] iArr = c4007fB1.a;
        int i5 = iArr[i2];
        int i6 = i5 & 7;
        StringBuilder sb = new StringBuilder();
        int i7 = (i >> 15) & 3;
        if (i7 == 3) {
            sb.append((i3 & 7) == 6 ? "O-O" : "O-O-O");
        } else {
            boolean z2 = true;
            boolean z3 = iArr[i4] != 0 || i7 == 2;
            if (i6 != 1) {
                sb.append("  NBRQK".charAt(i6));
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    int intValue = ((Number) obj).intValue();
                    if (intValue != i && ((intValue >> 6) & 63) == i4 && iArr[intValue & 63] == i5) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if ((((Number) it.next()).intValue() & 7) == (i & 7)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            if (((((Number) it2.next()).intValue() & 63) >> 3) == (i2 >> 3)) {
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (!z) {
                        sb.append((char) ((i & 7) + 97));
                    } else if (z2) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((char) ((i & 7) + 97));
                        sb2.append((char) ((i2 >> 3) + 49));
                        sb.append(sb2.toString());
                    } else {
                        sb.append((char) ((i2 >> 3) + 49));
                    }
                }
            } else if (z3) {
                sb.append((char) ((i & 7) + 97));
            }
            if (z3) {
                sb.append('x');
            }
            char c = (char) ((i3 & 7) + 97);
            char c2 = (char) ((i4 >> 3) + 49);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(c);
            sb3.append(c2);
            sb.append(sb3.toString());
            int i8 = (i >> 12) & 7;
            if (i8 != 0) {
                sb.append('=');
                sb.append("  NBRQK".charAt(i8));
            }
        }
        c4007fB1.h(i);
        if (c4007fB1.e()) {
            sb.append(c4007fB1.g().isEmpty() ? '#' : '+');
        }
        c4007fB1.m();
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0164 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List q(C4007fB1 c4007fB1, String str, ArrayList arrayList) {
        int i;
        int i2;
        int i3;
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString(), "!", "", false), "?", "", false), "+", "", false), "#", "", false);
        int length = s.length();
        H30 h30 = H30.N;
        if (length == 0) {
            return h30;
        }
        String replace = s.replace('0', 'O').replace('o', 'O');
        Locale locale = Locale.ROOT;
        String upperCase = replace.toUpperCase(locale);
        if (upperCase.equals("O-O") || upperCase.equals("OO")) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                int intValue = ((Number) next).intValue();
                if (((intValue >> 15) & 3) == 3 && ((intValue >> 6) & 7) == 6) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
        if (upperCase.equals("O-O-O") || upperCase.equals("OOO")) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int intValue2 = ((Number) next2).intValue();
                if (((intValue2 >> 15) & 3) == 3 && ((intValue2 >> 6) & 7) == 2) {
                    arrayList3.add(next2);
                }
            }
            return arrayList3;
        }
        int K = AbstractC1564Pa2.K(s, '=', 0, false, 6);
        if (K >= 0) {
            Character H = AbstractC1564Pa2.H(K + 1, s);
            i = AbstractC1564Pa2.K("  NBRQK", H != null ? Character.toUpperCase(H.charValue()) : ' ', 0, false, 6);
            if (i < 0) {
                i = 0;
            }
            if (i < 2 || i > 5) {
                return h30;
            }
            s = s.substring(0, K);
        } else if (s.length() >= 3 && AbstractC1564Pa2.y("NBRQ", Character.toUpperCase(AbstractC1564Pa2.N(s))) && Character.isDigit(s.charAt(s.length() - 2))) {
            i = AbstractC1564Pa2.K("  NBRQK", Character.toUpperCase(AbstractC1564Pa2.N(s)), 0, false, 6);
            s = AbstractC1564Pa2.B(1, s);
        } else {
            i = 0;
        }
        if (s.length() > 0 && AbstractC1564Pa2.y("NBRQK", s.charAt(0))) {
            i2 = AbstractC1564Pa2.K("  NBRQK", s.charAt(0), 0, false, 6);
            s = s.substring(1);
        } else if (s.length() <= 0 || !AbstractC1564Pa2.y("nrqk", s.charAt(0)) || s.length() < 3) {
            i2 = 1;
        } else {
            i2 = AbstractC1564Pa2.K("  NBRQK", Character.toUpperCase(s.charAt(0)), 0, false, 6);
            s = s.substring(1);
        }
        String s2 = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(s, "x", "", false), "X", "", false), ":", "", false), "-", "", false);
        if (s2.length() < 2) {
            return h30;
        }
        String q02 = AbstractC1564Pa2.q0(2, s2);
        int i4 = -1;
        if (q02.length() == 2) {
            int lowerCase = Character.toLowerCase(q02.charAt(0)) - 'a';
            int charAt = q02.charAt(1) - '1';
            if (lowerCase >= 0 && lowerCase < 8 && charAt >= 0 && charAt < 8) {
                i3 = (charAt * 8) + lowerCase;
                if (i3 >= 0) {
                    return h30;
                }
                String lowerCase2 = AbstractC1564Pa2.B(2, s2).toLowerCase(locale);
                int length2 = lowerCase2.length();
                int i5 = -1;
                for (int i6 = 0; i6 < length2; i6++) {
                    char charAt2 = lowerCase2.charAt(i6);
                    if ('a' <= charAt2 && charAt2 < 'i') {
                        i4 = charAt2 - 'a';
                    } else {
                        if ('1' > charAt2 || charAt2 >= '9') {
                            return h30;
                        }
                        i5 = charAt2 - '1';
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    int intValue3 = ((Number) next3).intValue();
                    int i7 = intValue3 & 63;
                    if (((intValue3 >> 6) & 63) == i3 && (c4007fB1.a[i7] & 7) == i2 && ((intValue3 >> 15) & 3) != 3 && (i4 < 0 || (intValue3 & 7) == i4)) {
                        if (i5 < 0 || (i7 >> 3) == i5) {
                            if ((i == 0 && ((intValue3 >> 12) & 7) == 0) || ((i != 0 && ((intValue3 >> 12) & 7) == i) || (i == 0 && i2 == 1 && ((intValue3 >> 12) & 7) != 0))) {
                                arrayList4.add(next3);
                            }
                        }
                    }
                }
                return arrayList4;
            }
        }
        i3 = -1;
        if (i3 >= 0) {
        }
    }

    public static C8482x42 s(int i, List list) {
        C5229k32 c5229k32 = C5229k32.c;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        A42 a42 = new A42(i, arrayList, 0, 0, null, c5229k32, M30.N);
        ArrayList arrayList2 = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC4465h03 f = f(a42, ((Number) it.next()).intValue(), null);
            C7732u42 c7732u42 = f instanceof C7732u42 ? (C7732u42) f : null;
            if (c7732u42 == null) {
                return new C8482x42(a42, arrayList2, false);
            }
            C3857ea2 c3857ea2 = c7732u42.a;
            arrayList2.add(c3857ea2);
            a42 = c3857ea2.j;
        }
        return new C8482x42(a42, arrayList2, true);
    }

    public static String t(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // defpackage.XG
    public void a() {
    }

    @Override // defpackage.InterfaceC0685Go2
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.XG
    public void c(String str) {
    }

    @Override // defpackage.XG
    public void close() {
    }

    @Override // defpackage.InterfaceC2469Xt
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // defpackage.InterfaceC2629Zh
    public void d(PW pw, int i, int[] iArr, int[] iArr2) {
        AbstractC3385ci.c(i, iArr, iArr2, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0111, code lost:
    
        if (r11 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r10v3, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(CS cs, Context context, String str) {
        LB lb;
        EnumC7579tT enumC7579tT;
        int i;
        Object L;
        ZA za;
        String str2;
        int i2;
        if (cs instanceof LB) {
            lb = (LB) cs;
            int i3 = lb.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                lb.U = i3 - Integer.MIN_VALUE;
                Object obj = lb.S;
                enumC7579tT = EnumC7579tT.N;
                i = lb.U;
                if (i != 0) {
                    LX2.c(obj);
                    CA.a.f(context);
                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                    lb.Q = context;
                    lb.R = str;
                    lb.U = 1;
                    obj = AbstractC6067nP2.e(4000L, abstractC8122vd2, lb);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        za = (ZA) lb.R;
                        str = (String) lb.Q;
                        LX2.c(obj);
                        boolean booleanValue = ((Boolean) obj).booleanValue();
                        if (za != null || (i2 = za.q) == 0) {
                            if (za != null) {
                                str2 = AbstractC5894mj.k(1 - za.b() == 0 ? "safed" : "kaali", " se. ", za.h ? "Break Boss ka." : AbstractC1815Rl1.g("Break ", str, " ka."), AbstractC8195vw.o("Boss ", za.b() == 0 ? "safed" : "kaali", " goti se hain, ", str, " "));
                            }
                            str2 = "Board aate hi dikhega kaun safed hai.";
                            StringBuilder h = AbstractC8232w42.h(str, " ke saath carrom shuru. ", str2, " ", !booleanValue ? "Board screen pe hai. " : "");
                            h.append("Boss shot ungli se maarte hain; 'tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati.");
                            return AbstractC8195vw.s("success", "message", h.toString(), true);
                        }
                        boolean z = i2 == 10;
                        String obj2 = AbstractC1564Pa2.s0(str).toString();
                        String str3 = "dost";
                        if (obj2.length() != 0) {
                            if (Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(obj2).find()) {
                                obj2 = "dost";
                            }
                            str3 = obj2;
                        }
                        JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(AbstractC2628Zg2.l(str3, " ke phone pe Carrom ka ", z ? "naya" : "purana", " version hai: ye game is phone pe nahi khel sakte, dono phone pe shot ka hisaab alag aayega (koi shot nahi gaya). Dono phone update karo, phir dobara khelo."), " Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati."), false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    str = (String) lb.R;
                    context = (Context) lb.Q;
                    LX2.c(obj);
                }
                ZA za2 = (ZA) obj;
                q13 q13Var = q13.V;
                lb.Q = str;
                lb.R = za2;
                lb.U = 2;
                L = q13Var.L(context, lb);
                if (L != enumC7579tT) {
                    return enumC7579tT;
                }
                za = za2;
                obj = L;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                if (za != null) {
                }
                if (za != null) {
                }
                str2 = "Board aate hi dikhega kaun safed hai.";
                StringBuilder h2 = AbstractC8232w42.h(str, " ke saath carrom shuru. ", str2, " ", !booleanValue2 ? "Board screen pe hai. " : "");
                h2.append("Boss shot ungli se maarte hain; 'tu chal de' pe carrom_play_for_me, 'shot batao' pe carrom_suggest. Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati.");
                return AbstractC8195vw.s("success", "message", h2.toString(), true);
            }
        }
        lb = new LB(this, cs);
        Object obj3 = lb.S;
        enumC7579tT = EnumC7579tT.N;
        i = lb.U;
        if (i != 0) {
        }
        ZA za22 = (ZA) obj3;
        q13 q13Var2 = q13.V;
        lb.Q = str;
        lb.R = za22;
        lb.U = 2;
        L = q13Var2.L(context, lb);
        if (L != enumC7579tT) {
        }
    }

    @Override // defpackage.KR
    public long g(long j, long j2) {
        if (C5716m02.d(j) <= C5716m02.d(j2) && C5716m02.b(j) <= C5716m02.b(j2)) {
            return AbstractC5102jY2.a(1.0f, 1.0f);
        }
        float min = Math.min(C5716m02.d(j2) / C5716m02.d(j), C5716m02.b(j2) / C5716m02.b(j));
        return AbstractC5102jY2.a(min, min);
    }

    public void i(X30 x30) {
        C7393sj c7393sj = C7393sj.a;
        C8254wA0 c8254wA0 = (C8254wA0) x30;
        c8254wA0.a(AbstractC1098Ko.class, c7393sj);
        c8254wA0.a(C1809Rk.class, c7393sj);
        C8143vj c8143vj = C8143vj.a;
        c8254wA0.a(AbstractC3048bM0.class, c8143vj);
        c8254wA0.a(C6902ql.class, c8143vj);
        C7643tj c7643tj = C7643tj.a;
        c8254wA0.a(PG.class, c7643tj);
        c8254wA0.a(C2537Yk.class, c7643tj);
        C7143rj c7143rj = C7143rj.a;
        c8254wA0.a(K9.class, c7143rj);
        c8254wA0.a(C0978Jk.class, c7143rj);
        C7893uj c7893uj = C7893uj.a;
        c8254wA0.a(AbstractC2797aM0.class, c7893uj);
        c8254wA0.a(C6652pl.class, c7893uj);
        C8393wj c8393wj = C8393wj.a;
        c8254wA0.a(AbstractC3880eg1.class, c8393wj);
        c8254wA0.a(C7901ul.class, c8393wj);
    }

    public WP k(Context context) {
        WP wp = WP.f;
        if (wp == null) {
            synchronized (this) {
                wp = WP.f;
                if (wp == null) {
                    wp = new WP(context.getApplicationContext());
                    WP.f = wp;
                }
            }
        }
        return wp;
    }

    public C3354ca0 l(Context context) {
        C3354ca0 c3354ca0 = C3354ca0.f;
        if (c3354ca0 == null) {
            synchronized (this) {
                c3354ca0 = C3354ca0.f;
                if (c3354ca0 == null) {
                    c3354ca0 = new C3354ca0(context.getApplicationContext());
                    C3354ca0.f = c3354ca0;
                }
            }
        }
        return c3354ca0;
    }

    public C0224Cd1 r(PE1 pe1) {
        byte[] bArr;
        try {
            C8509xB1 r = C8509xB1.r(new C1841Rs(pe1, 1));
            C0224Cd1 c0224Cd1 = new C0224Cd1(false);
            AbstractC7509tB1[] abstractC7509tB1Arr = (AbstractC7509tB1[]) Arrays.copyOf(new AbstractC7509tB1[0], 0);
            c0224Cd1.b();
            if (abstractC7509tB1Arr.length > 0) {
                AbstractC7509tB1 abstractC7509tB1 = abstractC7509tB1Arr[0];
                throw null;
            }
            for (Map.Entry entry : r.p().entrySet()) {
                String str = (String) entry.getKey();
                BB1 bb1 = (BB1) entry.getValue();
                int F = bb1.F();
                switch (F == 0 ? -1 : CB1.a[AbstractC8195vw.C(F)]) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        throw new IOException("Value case is null.", null);
                    case 0:
                    default:
                        throw new RuntimeException();
                    case 1:
                        c0224Cd1.e(new C7259sB1(str), Boolean.valueOf(bb1.w()));
                        break;
                    case 2:
                        c0224Cd1.e(new C7259sB1(str), Float.valueOf(bb1.A()));
                        break;
                    case 3:
                        c0224Cd1.e(new C7259sB1(str), Double.valueOf(bb1.z()));
                        break;
                    case 4:
                        c0224Cd1.e(new C7259sB1(str), Integer.valueOf(bb1.B()));
                        break;
                    case 5:
                        c0224Cd1.e(new C7259sB1(str), Long.valueOf(bb1.C()));
                        break;
                    case 6:
                        c0224Cd1.e(new C7259sB1(str), bb1.D());
                        break;
                    case 7:
                        c0224Cd1.e(new C7259sB1(str), SK.t0(bb1.E().q()));
                        break;
                    case 8:
                        C7259sB1 c7259sB1 = new C7259sB1(str);
                        C2573Yt x = bb1.x();
                        int size = x.size();
                        if (size == 0) {
                            bArr = AbstractC1866Ry0.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            x.g(size, bArr2);
                            bArr = bArr2;
                        }
                        c0224Cd1.e(c7259sB1, bArr);
                        break;
                    case 9:
                        throw new IOException("Value not set.", null);
                }
            }
            return new C0224Cd1(new LinkedHashMap(c0224Cd1.a()), true);
        } catch (C8958yz0 e) {
            throw new IOException("Unable to parse preferences proto.", e);
        }
    }

    public String toString() {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#Bottom";
            default:
                return super.toString();
        }
    }

    public WW u(Context context) {
        WW ww = i0;
        if (ww == null) {
            synchronized (this) {
                ww = i0;
                if (ww == null) {
                    ww = new WW(new C6510pB1(context.getApplicationContext(), 8));
                    i0 = ww;
                }
            }
        }
        return ww;
    }

    public void v(Object obj, OE1 oe1) {
        AbstractC1382Nh0 a;
        Map a2 = ((C0224Cd1) obj).a();
        C8009vB1 q = C8509xB1.q();
        for (Map.Entry entry : a2.entrySet()) {
            C7259sB1 c7259sB1 = (C7259sB1) entry.getKey();
            Object value = entry.getValue();
            String str = c7259sB1.a;
            if (value instanceof Boolean) {
                AB1 G = BB1.G();
                boolean booleanValue = ((Boolean) value).booleanValue();
                G.c();
                BB1.t((BB1) G.O, booleanValue);
                a = G.a();
            } else if (value instanceof Float) {
                AB1 G2 = BB1.G();
                float floatValue = ((Number) value).floatValue();
                G2.c();
                BB1.u((BB1) G2.O, floatValue);
                a = G2.a();
            } else if (value instanceof Double) {
                AB1 G3 = BB1.G();
                double doubleValue = ((Number) value).doubleValue();
                G3.c();
                BB1.r((BB1) G3.O, doubleValue);
                a = G3.a();
            } else if (value instanceof Integer) {
                AB1 G4 = BB1.G();
                int intValue = ((Number) value).intValue();
                G4.c();
                BB1.v((BB1) G4.O, intValue);
                a = G4.a();
            } else if (value instanceof Long) {
                AB1 G5 = BB1.G();
                long longValue = ((Number) value).longValue();
                G5.c();
                BB1.o((BB1) G5.O, longValue);
                a = G5.a();
            } else if (value instanceof String) {
                AB1 G6 = BB1.G();
                G6.c();
                BB1.p((BB1) G6.O, (String) value);
                a = G6.a();
            } else if (value instanceof Set) {
                AB1 G7 = BB1.G();
                C8759yB1 r = C9009zB1.r();
                r.c();
                C9009zB1.o((C9009zB1) r.O, (Set) value);
                G7.c();
                BB1.q((BB1) G7.O, (C9009zB1) r.a());
                a = G7.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                AB1 G8 = BB1.G();
                byte[] bArr = (byte[]) value;
                C2573Yt c2573Yt = C2573Yt.P;
                C2573Yt f = C2573Yt.f(bArr, 0, bArr.length);
                G8.c();
                BB1.s((BB1) G8.O, f);
                a = G8.a();
            }
            q.getClass();
            str.getClass();
            q.c();
            C8509xB1.o((C8509xB1) q.O).put(str, (BB1) a);
        }
        C8509xB1 c8509xB1 = (C8509xB1) q.a();
        NE1 ne1 = new NE1(oe1);
        int b = c8509xB1.b(null);
        Logger logger = PK.g;
        if (b > 4096) {
            b = 4096;
        }
        PK pk = new PK(ne1, b);
        c8509xB1.c(pk);
        if (pk.e > 0) {
            pk.H();
        }
    }

    public C7363sb1() {
        this.N = 29;
        new ArrayList();
        new HashMap();
    }

    public C7363sb1(int i) {
        this.N = 8;
    }
}
