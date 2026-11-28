package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: Xa2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2396Xa2 extends AbstractC2292Wa2 {
    public static boolean m(String str, String str2, boolean z) {
        return !z ? str.endsWith(str2) : str.regionMatches(true, str.length() - str2.length(), str2, 0, str2.length());
    }

    public static boolean o(String str, String str2) {
        return str == null ? str2 == null : str.equalsIgnoreCase(str2);
    }

    public static boolean p(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return true;
        }
        Iterable c8704xy0 = new C8704xy0(0, charSequence.length() - 1, 1);
        if ((c8704xy0 instanceof Collection) && ((Collection) c8704xy0).isEmpty()) {
            return true;
        }
        Iterator it = c8704xy0.iterator();
        while (it.hasNext()) {
            if (!AbstractC5857mZ2.c(charSequence.charAt(((AbstractC7704ty0) it).a()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean q(int i, int i2, int i3, String str, String str2, boolean z) {
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String r(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        }
        if (i == 0) {
            return "";
        }
        if (i == 1) {
            return str.toString();
        }
        int length = str.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb = new StringBuilder(str.length() * i);
            C8954yy0 it = new C8704xy0(1, i, 1).iterator();
            while (it.P) {
                it.a();
                sb.append((CharSequence) str);
            }
            return sb.toString();
        }
        char charAt = str.charAt(0);
        char[] cArr = new char[i];
        for (int i2 = 0; i2 < i; i2++) {
            cArr[i2] = charAt;
        }
        return new String(cArr);
    }

    public static String s(String str, String str2, String str3, boolean z) {
        int i = 0;
        int I = AbstractC1564Pa2.I(0, str, str2, z);
        if (I < 0) {
            return str;
        }
        int length = str2.length();
        int i2 = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i, I);
            sb.append(str3);
            i = I + length;
            if (I >= str.length()) {
                break;
            }
            I = AbstractC1564Pa2.I(I + i2, str, str2, z);
        } while (I > 0);
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static String t(String str, String str2, String str3) {
        int L = AbstractC1564Pa2.L(str, str2, 0, false, 2);
        return L < 0 ? str : AbstractC1564Pa2.a0(str, L, str2.length() + L, str3).toString();
    }

    public static boolean u(String str, String str2, boolean z) {
        return !z ? str.startsWith(str2) : q(0, 0, str2.length(), str, str2, z);
    }
}
