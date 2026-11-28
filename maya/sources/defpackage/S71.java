package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class S71 {
    public static final List a;
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        a = TK.m(new C6534pH1("\\b(password|passwd|paasword|paswrd|pass\\s?code|pin|mpin|upi\\s?pin|otp|cvv|cvc|passphrase|secret\\s?key|api\\s?key|access\\s?token|auth\\s?token|private\\s?key|seed\\s?phrase)\\b", enumC6784qH1), new C6534pH1("\\b(?:\\d[ -]?){12,19}\\b"), new C6534pH1("\\b\\d{4}[ -]\\d{4}[ -]\\d{4}\\b"), new C6534pH1("\\b(sk-[A-Za-z0-9_-]{16,}|AIza[A-Za-z0-9_-]{20,}|ghp_[A-Za-z0-9]{20,})"));
        b = new C6534pH1("\\b(aaj|abhi|today|right now|is waqt|filhal|currently)\\b.{0,40}\\b(tired|thak|thaka|bore|bored|hungry|bhookh|sad|udaas|happy|khush|busy|free|sick|bimar|raining|baarish|garmi|thand|mood)\\b", enumC6784qH1);
        c = new C6534pH1("^\\s*(mausam|weather|temperature|traffic)\\b", enumC6784qH1);
        d = new C6534pH1("^\\s*(open|kholo|khol|close|band|play|chalao|call|karo|kar|send|bhejo|set|lagao|search|dhundo|turn|start|stop|delete|remind)\\b", enumC6784qH1);
    }

    public static boolean a(String str) {
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C6534pH1) it.next()).a(str)) {
                return true;
            }
        }
        return false;
    }
}
