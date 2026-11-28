package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: Pa2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1564Pa2 extends AbstractC2396Xa2 {
    public static String A(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static String B(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length() - i;
        if (length < 0) {
            length = 0;
        }
        return p0(length, str);
    }

    public static boolean C(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && AbstractC5857mZ2.b(charSequence.charAt(G(charSequence)), c, false);
    }

    public static boolean D(CharSequence charSequence, String str) {
        return charSequence instanceof String ? AbstractC2396Xa2.m((String) charSequence, str, false) : W(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static char E(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static Character F(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    public static final int G(CharSequence charSequence) {
        return charSequence.length() - 1;
    }

    public static Character H(int i, CharSequence charSequence) {
        if (i < 0 || i > G(charSequence)) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    public static int I(int i, CharSequence charSequence, String str, boolean z) {
        return (z || !(charSequence instanceof String)) ? J(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int J(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C8704xy0 c8704xy0;
        if (z2) {
            int G = G(charSequence);
            if (i > G) {
                i = G;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            c8704xy0 = new C8704xy0(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length = charSequence.length();
            if (i2 > length) {
                i2 = length;
            }
            c8704xy0 = new C8704xy0(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = c8704xy0.P;
        int i4 = c8704xy0.O;
        int i5 = c8704xy0.N;
        if (z3 && (charSequence2 instanceof String)) {
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (!AbstractC2396Xa2.q(0, i5, ((String) charSequence2).length(), (String) charSequence2, (String) charSequence, z)) {
                    if (i5 != i4) {
                        i5 += i3;
                    }
                }
                return i5;
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            while (!W(charSequence2, 0, charSequence, i5, charSequence2.length(), z)) {
                if (i5 != i4) {
                    i5 += i3;
                }
            }
            return i5;
        }
        return -1;
    }

    public static int K(CharSequence charSequence, char c, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return (z || !(charSequence instanceof String)) ? M(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int L(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return I(i, charSequence, str, z);
    }

    public static final int M(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).indexOf(cArr[0], i);
        }
        if (i < 0) {
            i = 0;
        }
        C8954yy0 it = new C8704xy0(i, G(charSequence), 1).iterator();
        while (it.P) {
            int a = it.a();
            char charAt = charSequence.charAt(a);
            for (char c : cArr) {
                if (AbstractC5857mZ2.b(c, charAt, z)) {
                    return a;
                }
            }
        }
        return -1;
    }

    public static char N(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(G(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int O(int i, CharSequence charSequence, String str, boolean z) {
        int G = (i & 2) != 0 ? G(charSequence) : 0;
        boolean z2 = (i & 4) != 0 ? false : z;
        return (z2 || !(charSequence instanceof String)) ? J(charSequence, str, G, 0, z2, true) : ((String) charSequence).lastIndexOf(str, G);
    }

    public static int P(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = G(charSequence);
        }
        return !(charSequence instanceof String) ? Q(charSequence, new char[]{c}, i, false) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static final int Q(CharSequence charSequence, char[] cArr, int i, boolean z) {
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            if (length != 1) {
                throw new IllegalArgumentException("Array has more than one element.");
            }
            return ((String) charSequence).lastIndexOf(cArr[0], i);
        }
        int G = G(charSequence);
        if (i > G) {
            i = G;
        }
        while (-1 < i) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (AbstractC5857mZ2.b(c, charAt, z)) {
                    return i;
                }
            }
            i--;
        }
        return -1;
    }

    public static C0893Io2 R(CharSequence charSequence) {
        return new C0893Io2(V(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0), new C6428or1(charSequence, 29));
    }

    public static List S(CharSequence charSequence) {
        return XT1.m(R(charSequence));
    }

    public static String T(int i, String str) {
        CharSequence charSequence;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Desired length ", i, " is less than zero."));
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append((CharSequence) str);
            C8954yy0 it = new C8704xy0(1, i - str.length(), 1).iterator();
            while (it.P) {
                it.a();
                sb.append('=');
            }
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static String U(String str, int i, char c) {
        CharSequence charSequence;
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Desired length ", i, " is less than zero."));
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            C8954yy0 it = new C8704xy0(1, i - str.length(), 1).iterator();
            while (it.P) {
                it.a();
                sb.append(c);
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static NW V(CharSequence charSequence, String[] strArr, boolean z, int i) {
        b0(i);
        return new NW(charSequence, 0, i, new C5023jF(Arrays.asList(strArr), z, 3));
    }

    public static final boolean W(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!AbstractC5857mZ2.b(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String X(CharSequence charSequence, String str) {
        return g0(str, charSequence) ? str.substring(charSequence.length()) : str;
    }

    public static CharSequence Y(int i, String str, int i2) {
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC6454oy.e(i2, i, "End index (", ") is less than start index (", ")."));
        }
        if (i2 == i) {
            return str.subSequence(0, str.length());
        }
        StringBuilder sb = new StringBuilder(str.length() - (i2 - i));
        sb.append((CharSequence) str, 0, i);
        sb.append((CharSequence) str, i2, str.length());
        return sb;
    }

    public static String Z(String str, String str2) {
        return D(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static StringBuilder a0(CharSequence charSequence, int i, int i2, CharSequence charSequence2) {
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC6454oy.e(i2, i, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence, 0, i);
        sb.append(charSequence2);
        sb.append(charSequence, i2, charSequence.length());
        return sb;
    }

    public static final void b0(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Limit must be non-negative, but was ", i).toString());
        }
    }

    public static final List c0(int i, CharSequence charSequence, String str, boolean z) {
        b0(i);
        int i2 = 0;
        int I = I(0, charSequence, str, z);
        if (I == -1 || i == 1) {
            return Collections.singletonList(charSequence.toString());
        }
        boolean z2 = i > 0;
        int i3 = 10;
        if (z2 && i <= 10) {
            i3 = i;
        }
        ArrayList arrayList = new ArrayList(i3);
        do {
            arrayList.add(charSequence.subSequence(i2, I).toString());
            i2 = str.length() + I;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            I = I(i2, charSequence, str, z);
        } while (I != -1);
        arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
        return arrayList;
    }

    public static List d0(CharSequence charSequence, char[] cArr, int i, int i2) {
        boolean z = false;
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if (cArr.length == 1) {
            return c0(i, charSequence, String.valueOf(cArr[0]), false);
        }
        b0(i);
        NW<C9204zy0> nw = new NW(charSequence, 0, i, new C5023jF(cArr, z, 2));
        ArrayList arrayList = new ArrayList(UK.t(new C9196zw0(nw, 1), 10));
        for (C9204zy0 c9204zy0 : nw) {
            arrayList.add(charSequence.subSequence(c9204zy0.N, c9204zy0.O + 1).toString());
        }
        return arrayList;
    }

    public static List e0(CharSequence charSequence, String[] strArr) {
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return c0(0, charSequence, str, false);
            }
        }
        NW<C9204zy0> V = V(charSequence, strArr, false, 0);
        ArrayList arrayList = new ArrayList(UK.t(new C9196zw0(V, 1), 10));
        for (C9204zy0 c9204zy0 : V) {
            arrayList.add(charSequence.subSequence(c9204zy0.N, c9204zy0.O + 1).toString());
        }
        return arrayList;
    }

    public static boolean f0(CharSequence charSequence, char c) {
        return charSequence.length() > 0 && AbstractC5857mZ2.b(charSequence.charAt(0), c, false);
    }

    public static boolean g0(CharSequence charSequence, CharSequence charSequence2) {
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? AbstractC2396Xa2.u((String) charSequence, (String) charSequence2, false) : W(charSequence, 0, charSequence2, 0, charSequence2.length(), false);
    }

    public static String h0(String str, char c, String str2) {
        int K = K(str, c, 0, false, 6);
        return K == -1 ? str2 : str.substring(K + 1, str.length());
    }

    public static String i0(String str, String str2, String str3) {
        int L = L(str, str2, 0, false, 6);
        return L == -1 ? str3 : str.substring(str2.length() + L, str.length());
    }

    public static String j0(String str, char c, String str2) {
        int P = P(str, c, 0, 6);
        return P == -1 ? str2 : str.substring(P + 1, str.length());
    }

    public static String k0(String str, String str2) {
        int O = O(6, str, str2, false);
        return O == -1 ? str : str.substring(str2.length() + O, str.length());
    }

    public static String l0(String str, char c, String str2) {
        int K = K(str, c, 0, false, 6);
        return K == -1 ? str2 : str.substring(0, K);
    }

    public static String m0(String str, String str2) {
        int L = L(str, str2, 0, false, 6);
        return L == -1 ? str : str.substring(0, L);
    }

    public static String n0(String str, char c, String str2) {
        int P = P(str, c, 0, 6);
        return P == -1 ? str2 : str.substring(0, P);
    }

    public static String o0(String str, String str2) {
        int O = O(6, str, str2, false);
        return O == -1 ? str : str.substring(0, O);
    }

    public static String p0(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static String q0(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("Requested character count ", i, " is less than zero.").toString());
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(length - i);
    }

    public static Set r0(String str) {
        int length = str.length();
        if (length == 0) {
            return M30.N;
        }
        if (length == 1) {
            return Collections.singleton(Character.valueOf(str.charAt(0)));
        }
        int length2 = str.length();
        if (length2 > 128) {
            length2 = 128;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(CP0.e(length2));
        for (int i = 0; i < str.length(); i++) {
            linkedHashSet.add(Character.valueOf(str.charAt(i)));
        }
        return linkedHashSet;
    }

    public static CharSequence s0(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean c = AbstractC5857mZ2.c(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!c) {
                    break;
                }
                length--;
            } else if (c) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static String t0(String str, char... cArr) {
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean e = AbstractC6140ni.e(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!e) {
                    break;
                }
                length--;
            } else if (e) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static CharSequence u0(CharSequence charSequence) {
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!AbstractC5857mZ2.c(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        return "";
    }

    public static String v0(String str, char... cArr) {
        CharSequence charSequence;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!AbstractC6140ni.e(cArr, str.charAt(length))) {
                    charSequence = str.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        charSequence = "";
        return charSequence.toString();
    }

    public static ArrayList w(int i, String str) {
        MZ2.a(i, i);
        int length = str.length();
        int i2 = 0;
        ArrayList arrayList = new ArrayList((length / i) + (length % i == 0 ? 0 : 1));
        while (i2 >= 0 && i2 < length) {
            int i3 = i2 + i;
            arrayList.add(str.subSequence(i2, (i3 < 0 || i3 > length) ? length : i3).toString());
            i2 = i3;
        }
        return arrayList;
    }

    public static CharSequence w0(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!AbstractC5857mZ2.c(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    public static boolean x(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        if (charSequence2 instanceof String) {
            if (L(charSequence, (String) charSequence2, 0, z, 2) < 0) {
                return false;
            }
        } else if (J(charSequence, charSequence2, 0, charSequence.length(), z, false) < 0) {
            return false;
        }
        return true;
    }

    public static String x0(String str, char... cArr) {
        CharSequence charSequence;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                charSequence = "";
                break;
            }
            if (!AbstractC6140ni.e(cArr, str.charAt(i))) {
                charSequence = str.subSequence(i, str.length());
                break;
            }
            i++;
        }
        return charSequence.toString();
    }

    public static boolean y(CharSequence charSequence, char c) {
        return K(charSequence, c, 0, false, 2) >= 0;
    }
}
