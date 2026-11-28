package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: fF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4023fF1 {
    public static final Set a = AbstractC7835uU1.h("haan", "han", "ha", "hmm", "hm", "ok", "okay", "okk", "theek", "thik", "accha", "acha", "achha", "ji", "nahi", "na", "no", "yes", "yeah", "bye", "thanks", "thank", "shukriya", "sahi", "hello", "hi", "oye", "suno", "bolo", "chalo", "done", "good", "nice", "wah", "waah");
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;
    public static final C6534pH1 e;
    public static final C6534pH1 f;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        b = new C6534pH1("\\b(naukri|nokri|job|apply|application|resume|cv|biodata|interview|cover\\s+letter|linkedin|naukri\\.com|indeed)\\b", enumC6784qH1);
        c = new C6534pH1("\\b(form|fill|bharo|bhar\\s+do|bhar\\s+de|register|registration|sign\\s?up|signup|admission|details\\s+(daalo|dalo|bharo|bhar)|kyc|apply)\\b", enumC6784qH1);
        d = new C6534pH1("\\b(email|mail|letter|application|chitthi|patra|likho|likh\\s+do|likh\\s+de|draft|bio|introduction|intro)\\b", enumC6784qH1);
        e = new C6534pH1("\\b(document|pdf|resume|cv|marksheet|certificate|file|agreement)\\b", enumC6784qH1);
        f = new C6534pH1("\\b(yaad\\s+rakh\\w*|yad\\s+rakh\\w*|yaad\\s+kar\\s+lo|remember|save\\s+kar\\w*|rakh\\s+lo|rakh\\s+le|sambhal\\s+ke\\s+rakh\\w*|store\\s+kar\\w*|note\\s+kar\\s+l\\w*|memory\\s+me\\s+(daal|rakh|save)\\w*|keep\\s+(it|this))\\b", enumC6784qH1);
    }

    public static String a(List list, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        return XT1.i(XT1.l(XT1.f(new C6390oi(list, 1), new C3683du(11, interfaceC0543Ff02)), 5), "\n", new C3683du(12, interfaceC0543Ff0), 30);
    }

    public static String b(String str, Set set) {
        List list = LF2.a;
        return AbstractC1564Pa2.p0(400, LF2.c(AbstractC1564Pa2.s0(str).toString(), set));
    }
}
