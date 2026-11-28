package defpackage;

import java.util.Locale;

/* loaded from: classes.dex */
public abstract class FE1 {
    public static final C6534pH1 a = new C6534pH1("\"retryDelay\"\\s*:\\s*\"(\\d+(?:\\.\\d+)?)s\"");
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final C6534pH1 d;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        b = new C6534pH1("(?:try again|retry)\\s*(?:in|after)?[^\\d]*?(?:(\\d+)m)?(\\d+(?:\\.\\d+)?)\\s*s\\b", enumC6784qH1);
        c = new C6534pH1("limit:\\s*0\\b|\"quotaValue\"\\s*:\\s*\"0\"");
        d = new C6534pH1("limit:\\s*(\\d+)", enumC6784qH1);
    }

    public static EE1 a(String str, String str2) {
        Double j;
        Long valueOf;
        String obj;
        Long l;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        boolean a2 = c.a(str2);
        boolean z = AbstractC1564Pa2.x(lowerCase, "perday", false) || AbstractC1564Pa2.x(lowerCase, "per day", false) || AbstractC1564Pa2.x(lowerCase, "per_day", false) || AbstractC1564Pa2.x(lowerCase, "daily", false);
        if (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null || (l = AbstractC2292Wa2.l(obj)) == null) {
            C3577dT0 b2 = C6534pH1.b(a, str2);
            valueOf = (b2 == null || (j = AbstractC2188Va2.j((String) ((C3076bT0) b2.a()).get(1))) == null) ? null : Long.valueOf((long) (j.doubleValue() * 1000));
            if (valueOf == null) {
                C3577dT0 b3 = C6534pH1.b(b, str2);
                if (b3 != null) {
                    Long l2 = AbstractC2292Wa2.l((String) ((C3076bT0) b3.a()).get(1));
                    long longValue = l2 != null ? l2.longValue() : 0L;
                    Double j2 = AbstractC2188Va2.j((String) ((C3076bT0) b3.a()).get(2));
                    if (j2 != null) {
                        valueOf = Long.valueOf((longValue * 60000) + ((long) (j2.doubleValue() * 1000)));
                    }
                }
                valueOf = null;
            }
        } else {
            valueOf = Long.valueOf(l.longValue() * 1000);
        }
        return new EE1(valueOf != null ? Long.valueOf(BU2.m(valueOf.longValue(), 2000L, 900000L)) : null, z, a2);
    }
}
