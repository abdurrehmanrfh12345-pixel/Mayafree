package defpackage;

/* renamed from: aC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2757aC0 {
    public static final C6534pH1 a = new C6534pH1("\\bAIza[0-9A-Za-z_-]{6,}|\\bAQ\\.[0-9A-Za-z_.-]{8,}");
    public static final C6534pH1 b = new C6534pH1("(api_key[:=])[^\\s'\"]+", EnumC6784qH1.IGNORE_CASE);

    public static String a(String str) {
        if (!AbstractC1564Pa2.x(str, "AIza", false) && !AbstractC1564Pa2.x(str, "AQ.", false) && !AbstractC1564Pa2.x(str, "api_key", true)) {
            return str;
        }
        return a.f(b.f(str, C0619Fy0.W), C0619Fy0.V);
    }
}
