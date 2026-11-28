package defpackage;

import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class J20 {
    public static final Set a = AbstractC7835uU1.h("hi", "en", "bn", "ur", "ne", "mr", "ta", "te", "gu", "kn", "ml", "pa", "fa");

    static {
        AbstractC7835uU1.h("quota_exceeded", "payment_required", "insufficient_credits", "credits_exhausted", "detected_unusual_activity");
        AbstractC7835uU1.h("invalid_api_key", "missing_permissions", "needs_authorization", "unauthorized");
    }

    public static String a(String str, String str2) {
        if (AbstractC7016rD0.a.contains(str)) {
            return "hi";
        }
        String l0 = AbstractC1564Pa2.l0(str, '_', str);
        Locale locale = Locale.ROOT;
        String lowerCase = l0.toLowerCase(locale);
        Set set = a;
        if (set.contains(lowerCase)) {
            return lowerCase;
        }
        if (str2 == null) {
            str2 = "";
        }
        String lowerCase2 = AbstractC1564Pa2.l0(str2, '-', str2).toLowerCase(locale);
        return set.contains(lowerCase2) ? lowerCase2 : "";
    }
}
