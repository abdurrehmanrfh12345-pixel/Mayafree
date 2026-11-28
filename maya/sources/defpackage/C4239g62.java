package defpackage;

import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: g62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4239g62 {
    public static final C6534pH1 a = new C6534pH1("(\\d{1,2})(?::(\\d{2}))?");
    public static final List b = TK.m("baje", "baja", "bje", "baj");
    public static final List c = TK.m("din", "day", "days", "hafta", "hafte", "week", "weeks", "mahina", "mahine", "month", "months", "saal", "year", "years", "ghanta", "ghante", "ghanton", "hour", "hours");

    public static int a() {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return (int) (calendar.getTimeInMillis() / 86400000);
    }

    public static final boolean b(String str, String str2) {
        if (AbstractC2396Xa2.u(str, str2, false)) {
            return str.length() == str2.length() || !Character.isLetterOrDigit(str.charAt(str2.length()));
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        int L = AbstractC1564Pa2.L(str, str2, 0, false, 6);
        while (L >= 0) {
            boolean z = L == 0 || !Character.isLetter(str.charAt(L + (-1)));
            boolean z2 = str2.length() + L >= str.length() || !Character.isLetter(str.charAt(str2.length() + L));
            if (z && z2) {
                return true;
            }
            L = AbstractC1564Pa2.L(str, str2, L + 1, false, 4);
        }
        return false;
    }

    public static long d(C3988f62 c3988f62) {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(currentTimeMillis);
        calendar.set(11, c3988f62.a);
        calendar.set(12, c3988f62.b);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= currentTimeMillis) {
            calendar.add(6, 1);
        }
        return calendar.getTimeInMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Long e(long j, int i, String str) {
        Object obj;
        Object obj2;
        C1727Qp1 c1727Qp1;
        if ((i & 2) != 0) {
            j = System.currentTimeMillis();
        }
        TimeZone timeZone = TimeZone.getDefault();
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        boolean z = AbstractC1564Pa2.x(lowerCase, "kal", false) || AbstractC1564Pa2.x(lowerCase, "tomorrow", false);
        List m = XT1.m(C6534pH1.c(a, lowerCase));
        if (!m.isEmpty()) {
            Iterator it = m.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                String obj3 = AbstractC1564Pa2.w0(lowerCase.substring(((C3577dT0) obj).b().O + 1)).toString();
                List list = b;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (b(obj3, (String) it2.next())) {
                            break loop0;
                        }
                    }
                }
            }
            C3577dT0 c3577dT0 = (C3577dT0) obj;
            Iterator it3 = m.iterator();
            loop2: while (true) {
                if (!it3.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it3.next();
                String obj4 = AbstractC1564Pa2.w0(lowerCase.substring(((C3577dT0) obj2).b().O + 1)).toString();
                List list2 = c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it4 = list2.iterator();
                    while (it4.hasNext()) {
                        if (b(obj4, (String) it4.next())) {
                            break;
                        }
                    }
                    break loop2;
                }
                break;
            }
            C3577dT0 c3577dT02 = (C3577dT0) obj2;
            if (c3577dT0 == null) {
                c3577dT0 = c3577dT02 == null ? (C3577dT0) SK.K(m) : c3577dT02;
            }
            Integer k = AbstractC2292Wa2.k(10, (String) ((C3076bT0) c3577dT0.a()).get(1));
            if (k != null) {
                Integer k2 = AbstractC2292Wa2.k(10, (String) ((C3076bT0) c3577dT0.a()).get(2));
                c1727Qp1 = new C1727Qp1(k, Integer.valueOf(k2 != null ? k2.intValue() : 0));
                if (c1727Qp1 != null) {
                    return null;
                }
                int intValue = ((Number) c1727Qp1.N).intValue();
                int intValue2 = ((Number) c1727Qp1.O).intValue();
                boolean z2 = c(lowerCase, "dopahar") || c(lowerCase, "dopeher") || AbstractC1564Pa2.x(lowerCase, "afternoon", false) || AbstractC1564Pa2.x(lowerCase, "noon", false);
                boolean z3 = c(lowerCase, "raat") || AbstractC1564Pa2.x(lowerCase, "night", false) || AbstractC1564Pa2.x(lowerCase, "midnight", false);
                boolean z4 = c(lowerCase, "shaam") || c(lowerCase, "sham") || AbstractC1564Pa2.x(lowerCase, "evening", false);
                boolean z5 = c(lowerCase, "subah") || AbstractC1564Pa2.x(lowerCase, "morning", false) || c(lowerCase, "am");
                boolean c2 = c(lowerCase, "pm");
                if ((z2 || z4 || z3 || c2) && 1 <= intValue && intValue < 12) {
                    intValue += 12;
                }
                if ((z3 || z5) && intValue == 12) {
                    intValue = 0;
                }
                if (intValue < 0 || intValue >= 24 || intValue2 < 0 || intValue2 >= 60) {
                    return null;
                }
                Calendar calendar = Calendar.getInstance(timeZone);
                calendar.setTimeInMillis(j);
                calendar.set(11, intValue);
                calendar.set(12, intValue2);
                calendar.set(13, 0);
                calendar.set(14, 0);
                if (z) {
                    calendar.add(6, 1);
                } else if (calendar.getTimeInMillis() <= j) {
                    calendar.add(6, 1);
                }
                return Long.valueOf(calendar.getTimeInMillis());
            }
        }
        c1727Qp1 = null;
        if (c1727Qp1 != null) {
        }
    }
}
