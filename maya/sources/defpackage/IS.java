package defpackage;

/* loaded from: classes.dex */
public abstract class IS {
    public static final C6534pH1 a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("^\\s*[-*]?\\s*FACT\\s*:\\s*(.+)$", enumC6784qH1);
        b = new C6534pH1("^\\s*[-*]?\\s*CARD\\s+([a-z_]+)\\s*[:=]\\s*(.+)$", enumC6784qH1);
        c = new C6534pH1("^\\s*[-*]?\\s*SUMMARY\\s*:\\s*(.+)$", enumC6784qH1);
    }
}
