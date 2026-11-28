package defpackage;

import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class OC2 {
    public static final List a = TK.m("my status", "status", "add to status", "add to my status", "mera status", "my update", "मेरा स्टेटस", "स्टेटस");

    public static boolean a(String str) {
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        if (AbstractC2396Xa2.u(lowerCase, "status", false) || AbstractC2396Xa2.u(lowerCase, "my status", false) || AbstractC2396Xa2.u(lowerCase, "mera status", false)) {
            return !AbstractC1564Pa2.y(lowerCase, ',');
        }
        return false;
    }

    public static boolean b(String str) {
        String obj;
        if (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) {
            return false;
        }
        return a.contains(obj.toLowerCase(Locale.ROOT));
    }
}
