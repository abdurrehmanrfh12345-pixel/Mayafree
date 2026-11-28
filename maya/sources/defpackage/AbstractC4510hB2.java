package defpackage;

import java.net.URI;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Set;

/* renamed from: hB2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4510hB2 {
    public static final Set a = AbstractC7835uU1.h("true", "yes", "haan", "han", "ha", "on", "check", "checked", "tick", "select", "1", "y", "agree");
    public static final Set b = AbstractC7835uU1.h("false", "no", "nahi", "nahin", "na", "off", "uncheck", "unchecked", "untick", "unselect", "0", "n");
    public static final C6534pH1 c = new C6534pH1("\\s+");
    public static final C6534pH1 d = new C6534pH1("^[a-z][a-z0-9+.-]*:");
    public static final C6534pH1 e = new C6534pH1("^[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+(:[0-9]+)?([/?#].*)?$");
    public static final C6534pH1 f = new C6534pH1("^#?\\s*([0-9]+)\\s*[:=]\\s*(.*)$");

    public static String a(String str) {
        Object rk1;
        try {
            rk1 = new URI(AbstractC1564Pa2.s0(str).toString()).getHost();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str2 = (String) rk1;
        if (str2 == null) {
            String i0 = AbstractC1564Pa2.i0(AbstractC1564Pa2.s0(str).toString(), "://", "");
            String l0 = AbstractC1564Pa2.l0(i0, '/', i0);
            String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
            String l03 = AbstractC1564Pa2.l0(l02, '#', l02);
            String j0 = AbstractC1564Pa2.j0(l03, '@', l03);
            str2 = AbstractC1564Pa2.l0(j0, ':', j0);
        }
        return AbstractC1564Pa2.X("www.", str2.toLowerCase(Locale.ROOT));
    }

    public static String b(String str) {
        return c.g(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT), " ");
    }

    public static Integer c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            if (((Number) obj).intValue() <= 0) {
                obj = null;
            }
            return (Integer) obj;
        }
        boolean z = obj instanceof Long;
        if (z) {
            Number number = (Number) obj;
            int longValue = (int) number.longValue();
            Integer valueOf = Integer.valueOf(longValue);
            if (longValue <= 0) {
                return null;
            }
            long j = longValue;
            if (z && j == number.longValue()) {
                return valueOf;
            }
            return null;
        }
        if (!(obj instanceof Number)) {
            Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(AbstractC1564Pa2.X("#", AbstractC1564Pa2.s0(String.valueOf(obj)).toString())).toString());
            if (k == null || k.intValue() <= 0) {
                return null;
            }
            return k;
        }
        double doubleValue = ((Number) obj).doubleValue();
        if (doubleValue <= 0.0d || doubleValue != Math.floor(doubleValue) || doubleValue >= 2.147483647E9d) {
            return null;
        }
        return Integer.valueOf((int) doubleValue);
    }

    public static String d(C3507dB2 c3507dB2) {
        String p0 = AbstractC1564Pa2.p0(60, SK.R(BT2.h(c3507dB2.a()), " ", null, null, null, 62));
        String lowerCase = c3507dB2.h.toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        sb.append(c3507dB2.b);
        sb.append("|");
        AbstractC3637di0.o(sb, c3507dB2.c, "|", p0, "|");
        sb.append(lowerCase);
        return sb.toString();
    }

    public static AbstractC5833mT2 e(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return new C4008fB2("khaali");
        }
        String lowerCase = obj.toLowerCase(Locale.ROOT);
        if (AbstractC2396Xa2.u(lowerCase, "http://", false) || AbstractC2396Xa2.u(lowerCase, "https://", false)) {
            return a(obj).length() == 0 ? new C4008fB2("address samajh nahi aaya") : new C4259gB2(obj, false);
        }
        int i = 0;
        while (true) {
            if (i < obj.length()) {
                if (AbstractC5857mZ2.c(obj.charAt(i))) {
                    break;
                }
                i++;
            } else if (e.e(obj)) {
                return new C4259gB2("https://".concat(obj), false);
            }
        }
        return d.a(lowerCase) ? new C4008fB2("sirf http/https website khulti hai") : new C4259gB2(AbstractC5894mj.s("https://www.google.com/search?q=", URLEncoder.encode(obj, "UTF-8")), true);
    }

    public static String f(C3507dB2 c3507dB2, String str) {
        String str2 = c3507dB2.c;
        if (!TX2.b(str2, "number")) {
            return TX2.b(str2, "email") ? AbstractC2396Xa2.s(AbstractC1564Pa2.s0(str).toString(), " ", "", false) : TX2.b(c3507dB2.b, "input") ? AbstractC1564Pa2.s0(str).toString().replace('\n', ' ').replace('\r', ' ') : AbstractC1564Pa2.s0(str).toString();
        }
        String obj = AbstractC1564Pa2.s0(str).toString();
        StringBuilder sb = new StringBuilder();
        int length = obj.length();
        for (int i = 0; i < length; i++) {
            char charAt = obj.charAt(i);
            if (Character.isDigit(charAt) || charAt == '.' || charAt == '-') {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}
