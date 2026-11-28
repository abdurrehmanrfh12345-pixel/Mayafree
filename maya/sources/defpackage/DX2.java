package defpackage;

import java.util.Locale;

/* loaded from: classes.dex */
public abstract class DX2 {
    public static C1854Rv0 a;

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (Character.isDigit(charAt) || (('a' <= charAt && charAt < 'g') || ('A' <= charAt && charAt < 'G'))) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt2 = str.charAt(i2);
            if (Character.isLetter(charAt2) && (('a' > charAt2 || charAt2 >= 'g') && ('A' > charAt2 || charAt2 >= 'G'))) {
                return null;
            }
        }
        if (sb2.length() != 12) {
            return null;
        }
        return SK.R(AbstractC1564Pa2.w(2, sb2.toUpperCase(Locale.ROOT)), ":", null, null, null, 62);
    }

    public static final void b(String str) {
        throw new IllegalArgumentException(str);
    }
}
