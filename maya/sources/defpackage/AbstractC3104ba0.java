package defpackage;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: ba0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3104ba0 {
    public static final List a = TK.m("favourite", "favorite", "pasandida", "sabse pasand", "sabse zyada pasand");
    public static final List b = TK.m("gaana", "gaane", "gana ", "song", "\u0017>(>");
    public static final Set c = AbstractC7835uU1.h("pe", "par", "raha", "rahi", "rahe", "hai", "hain", "dikh", "chal", "mein", "me", "ko", "ka", "ki", "ke", "screen", "wala", "wali", "abhi", "nahi");
    public static final char[] d = {'\"', '\'', 8220, 8221, 8216, 8217};

    public static boolean a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if (AbstractC1564Pa2.x(lowerCase, "nahi daalna", false) || AbstractC1564Pa2.x(lowerCase, "mat daalna", false) || AbstractC1564Pa2.x(lowerCase, "nahi dalna", false) || AbstractC1564Pa2.x(lowerCase, "mat dalna", false) || AbstractC1564Pa2.x(lowerCase, "favourite nahi", false) || AbstractC1564Pa2.x(lowerCase, "favorite nahi", false) || AbstractC1564Pa2.x(lowerCase, "not my fav", false) || AbstractC1564Pa2.x(lowerCase, "not his fav", false) || AbstractC1564Pa2.x(lowerCase, "not a fav", false) || AbstractC1564Pa2.x(lowerCase, "not the fav", false) || AbstractC1564Pa2.x(lowerCase, "not fav", false)) {
            return true;
        }
        if (AbstractC1564Pa2.x(lowerCase, "favourite list", false) || AbstractC1564Pa2.x(lowerCase, "favorite list", false)) {
            return AbstractC1564Pa2.x(lowerCase, " nahi", false) || AbstractC1564Pa2.x(lowerCase, " mat ", false) || AbstractC1564Pa2.x(lowerCase, " not ", false);
        }
        return false;
    }

    public static boolean b(int i, String str) {
        if (!AbstractC6140ni.e(d, str.charAt(i))) {
            return false;
        }
        boolean z = i > 0 && Character.isLetterOrDigit(str.charAt(i + (-1)));
        int i2 = i + 1;
        return (z && (i2 < str.length() && Character.isLetterOrDigit(str.charAt(i2)))) ? false : true;
    }
}
