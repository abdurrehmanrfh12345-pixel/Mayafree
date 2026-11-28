package defpackage;

/* loaded from: classes.dex */
public abstract class TG0 {
    public static final C6534pH1 a = new C6534pH1("</?\\s*[｜|]\\s*DSML\\s*[｜|][^>\\n]*>");
    public static final C6534pH1 b = new C6534pH1("(?:=\")?[A-Za-z_][A-Za-z0-9_]*\"\\s+string=\"(?:true|false)\">(?:\\-?[0-9]+(?:\\.[0-9]+)?)?");

    public static String a(String str) {
        if (!AbstractC1564Pa2.x(str, "string=\"", false) && !AbstractC1564Pa2.x(str, "DSML", false)) {
            return str;
        }
        return b.g(a.g(str, ""), "");
    }
}
