package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class NY {
    public static final C6534pH1 a = new C6534pH1("(?<!\\d)(\\d{4})[ -]?(\\d{4})[ -]?(\\d{4})(?!\\d)");
    public static final C6534pH1 b = new C6534pH1("\\b([A-Z]{5})(\\d{4})([A-Z])\\b");
    public static final C6534pH1 c = new C6534pH1("(?<!\\d)(?:\\d[ -]?){12,18}(\\d{4})(?!\\d)");
    public static final C6534pH1 d = new C6534pH1("(?im)^.*\\b(password|passcode|otp|cvv|upi\\s?pin|mpin|atm\\s?pin)\\b.*$");
    public static final C6534pH1 e = new C6534pH1("(?i)\\b(a/?c|account)\\s*(no\\.?|number|#)?\\s*[:.]?\\s*(\\d{6,14})(\\d{4})\\b");

    public static final void a(String str, StringBuilder sb, ArrayList arrayList) {
        String l = AbstractC4244g8.l(sb);
        if (l.length() > 0 && arrayList.size() < 999) {
            arrayList.add(str + l);
        }
        sb.setLength(0);
    }

    public static String b(String str) {
        return b.f(a.f(c.f(e.f(d.g(str, "[hidden line]"), BR.e0), BR.f0), BR.g0), BR.h0);
    }
}
