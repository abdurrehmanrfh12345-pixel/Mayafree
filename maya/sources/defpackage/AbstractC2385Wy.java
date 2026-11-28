package defpackage;

/* renamed from: Wy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2385Wy {
    public static final C6534pH1 a;
    public static final C6534pH1 b;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = new C6534pH1("(i'?m|i am) (just )?(a|an) (large )?(language|ai|text-based) ?(language )?model\\b|\\bas an? (ai|language model)\\b.{0,40}\\b(can'?t|cannot|can not|unable to) (help|assist|do)", enumC6784qH1);
        b = new C6534pH1("((i'?m|i am) (just )?(a|an) (large )?(language|ai|text-based) ?(language )?model\\b|\\bas an? (ai|language model)\\b.{0,40}\\b(can'?t|cannot|can not|unable to) (help|assist|do))[^.!?\\n]*[.!?]?", enumC6784qH1);
    }
}
