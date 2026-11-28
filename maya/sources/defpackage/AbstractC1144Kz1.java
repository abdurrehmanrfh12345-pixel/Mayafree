package defpackage;

import java.util.Locale;
import java.util.regex.Pattern;

/* renamed from: Kz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1144Kz1 {
    public static final C6534pH1 a = new C6534pH1("(₹|rs\\.?|inr|\\$|usd)\\s*[0-9][0-9.,]*( ?(inr|usd))?");

    public static EnumC1040Jz1 a(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            return null;
        }
        if (lowerCase.equals("install") || AbstractC2396Xa2.u(lowerCase, "इंस्टॉल", false)) {
            return EnumC1040Jz1.N;
        }
        if (lowerCase.equals("update") || AbstractC2396Xa2.u(lowerCase, "अपडेट", false)) {
            return EnumC1040Jz1.O;
        }
        if (lowerCase.equals("open") || AbstractC2396Xa2.u(lowerCase, "खोलें", false)) {
            return EnumC1040Jz1.P;
        }
        if (lowerCase.equals("uninstall")) {
            return EnumC1040Jz1.Q;
        }
        if (lowerCase.equals("cancel")) {
            return EnumC1040Jz1.R;
        }
        if (a.e(lowerCase)) {
            return EnumC1040Jz1.S;
        }
        return null;
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        return AbstractC1564Pa2.s0(Pattern.compile("[^\\p{L}\\p{N}]+").matcher(str.toLowerCase(Locale.ROOT)).replaceAll(" ")).toString();
    }

    public static boolean c(String str, String str2) {
        String b = b(str);
        String b2 = b(str2);
        if (b2.length() == 0) {
            return false;
        }
        if (AbstractC2396Xa2.u(b, b2, false) || AbstractC1564Pa2.x(b, " ".concat(b2), false) || AbstractC1564Pa2.x(b, b2, false)) {
            return true;
        }
        String s = AbstractC2396Xa2.s(b2, " ", "", false);
        return s.length() >= 5 && AbstractC1564Pa2.x(AbstractC2396Xa2.s(b, " ", "", false), s, false);
    }
}
