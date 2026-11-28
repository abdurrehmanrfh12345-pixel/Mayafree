package defpackage;

import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: jn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5160jn0 {
    public static final C6534pH1 a = new C6534pH1("(^| )(tumhara|tumhaara|tumhari|tumharee|tumhare|tera|teri|teree|tere|aapka|aapaka|aapki|aapakee|aapke|aapake|tumara|tumaara|your|maya ka|maya ki|maya kee) (naam|nam|name|nem|neim)( |$)");
    public static final C6534pH1 b = new C6534pH1("(^| )(apna|apana|apni|apanee|apne|apane|khud ka|khud ki|khud kee) (naam|nam|name|nem|neim)( [a-z0-9]+){0,4} (rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*( |$)|(^| )(apna|apana|apni|apanee|apne|apane|khud ka|khud ki|khud kee) (naam|nam|name|nem|neim) (rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*( |$)");
    public static final C6534pH1 c = new C6534pH1("(^| )(main|mai|maine|mujhe|mujhko|mereko|hum|humne)( |$)");
    public static final C6534pH1 d = new C6534pH1("(^| )(mera|meri|meree|mere|hamara|hamari|hamaree|my) (naam|nam|name|nem|neim)( |$)|(^| )(mujhe|mujhko|mereko|mere ko|hume|humko)( [a-z0-9]+){0,3} (bula|bol|kah|pukar)[a-z]*( |$)|call me ");
    public static final C6534pH1 e = new C6534pH1("(^| )((rakh|badal|badl|change|chenj|chej|cheinj|chainj)[a-z]*|rahega|rahegi|rahe|hoga|hogi)( |$)|(^| )(aaj|ab|abhi) se( |$)");
    public static final C6534pH1 f = new C6534pH1("(awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)( [a-z0-9]+){0,3} (badal|badl|change|chenj|chej|cheinj|chainj|chanj)[a-z]*|(badal|badl|change|chenj|chej|cheinj|chainj|chanj)[a-z]*( [a-z0-9]+){0,3} (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)|(dusri|doosri|doosaree|dusra|doosra|doosara|koi aur|koee aur|alag|nayi|nai|naya|naee|different|another|new) (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
    public static final C6534pH1 g = new C6534pH1("(^| )(mera|meri|meree|mere|hamara|hamari|hamaree|my) (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)|pehcha+n|pahacha+n|guardian|gardiyan|(^| )(volume|volyoom|tez|dheere|dheeme|dheema|dheemi|loud|mute|gaana|gana|gane|gaane|song|geet|music)( |$)|(^| )(voice|vois|voyas) (message|mesej|maisej|note|not|call|kol|typing|taiping|search|engine|injan|recording|record|memo)");
    public static final C6534pH1 h = new C6534pH1("(^| )((ladke|ladka|ladake|ladaka|ladko|male|mel|mard|aadmi|aadami|boy|man|purush|mardana)|(ladki|ladaki|ladakee|female|feemel|fimel|aurat|girl|mahila|lady|ledeej|ladies))( (ki|kee|ka|wali|vali|valee|walee|jaisi|jaisee))? (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
    public static final C6534pH1 i;

    static {
        Pattern.compile("(^| )(ladke|ladka|ladake|ladaka|ladko|male|mel|mard|aadmi|aadami|boy|man|purush|mardana)( (ki|kee|ka|wali|vali|valee|walee|jaisi|jaisee))? (awaaz|awaz|aawaz|aawaaz|avaaz|avaz|aavaj|aavaz|aavaaz|avaj|aawaj|awaj|voice|vois|voyas|vais|vaais)");
        i = new C6534pH1("(^| )(friday|fraide|fraaide|venom|venam|vainam|jarvis|jarvees|jaarvis|persona|parsona|character|kairektar)( |$)|(^| )(bula|bulao|bulaao|bulaa|bulau|bulaun)( |$)|kisi aur ko|kisee aur ko|doosre ko|dusre ko|doosare ko");
    }

    public static boolean a(String str) {
        Map map = AbstractC5749m82.a;
        if (str == null) {
            str = "";
        }
        String h2 = AbstractC5749m82.h(AbstractC5749m82.e(str));
        if (h2.length() == 0) {
            return false;
        }
        return a.a(h2) ? e.a(h2) : (d.a(h2) || !b.a(h2) || c.a(h2)) ? false : true;
    }

    public static boolean b(String str) {
        Map map = AbstractC5749m82.a;
        if (str == null) {
            str = "";
        }
        String h2 = AbstractC5749m82.h(AbstractC5749m82.e(str));
        return (h2.length() == 0 || g.a(h2) || !f.a(h2) || i.a(h2) || h.a(h2)) ? false : true;
    }
}
