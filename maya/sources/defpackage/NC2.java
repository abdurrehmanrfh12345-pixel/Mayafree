package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public abstract class NC2 {
    public static final List a;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = TK.m(new C6534pH1("^reacted\\b", enumC6784qH1), new C6534pH1("\\breacted to\\b", enumC6784qH1), new C6534pH1("\\breacted\\s+\\S{1,4}\\s+to\\b", enumC6784qH1), new C6534pH1("\\breact\\s+kiya\\b", enumC6784qH1), new C6534pH1("\\bpratikriya\\s+di\\b", enumC6784qH1));
    }
}
