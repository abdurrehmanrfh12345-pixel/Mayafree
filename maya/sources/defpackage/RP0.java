package defpackage;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class RP0 {
    public static final ZoneId a = ZoneId.of("Asia/Kolkata");
    public static final ZoneId b = ZoneId.of("America/New_York");
    public static final LocalTime c = LocalTime.of(9, 15);
    public static final LocalTime d = LocalTime.of(15, 30);
    public static final LocalTime e = LocalTime.of(9, 30);
    public static final LocalTime f = LocalTime.of(16, 0);
    public static final Set g = AbstractC7835uU1.h("^NSEI", "^BSESN", "^NSEBANK", "^CNXIT", "^NSMIDCP", "^NSEMDCP50", "^INDIAVIX");

    public static int a(String str, Long l, long j) {
        if (c(j, str)) {
            return (l == null || l.longValue() <= 0 || j - (l.longValue() * ((long) 1000)) <= 1800000) ? 1 : 3;
        }
        return 2;
    }

    public static boolean b(long j, ZoneId zoneId, LocalTime localTime, LocalTime localTime2) {
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
        if (atZone.getDayOfWeek() == DayOfWeek.SATURDAY || atZone.getDayOfWeek() == DayOfWeek.SUNDAY) {
            return false;
        }
        LocalTime localTime3 = atZone.toLocalTime();
        return !localTime3.isBefore(localTime) && localTime3.isBefore(localTime2);
    }

    public static boolean c(long j, String str) {
        int C = AbstractC8195vw.C(e(str));
        if (C == 0) {
            return b(j, a, c, d);
        }
        ZoneId zoneId = b;
        if (C == 1) {
            return b(j, zoneId, e, f);
        }
        if (C == 2) {
            return true;
        }
        if (C != 3) {
            throw new RuntimeException();
        }
        DayOfWeek dayOfWeek = Instant.ofEpochMilli(j).atZone(zoneId).getDayOfWeek();
        return (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) ? false : true;
    }

    public static String d(String str, Long l) {
        long currentTimeMillis = System.currentTimeMillis();
        int e2 = e(str);
        if (e2 == 3) {
            return "crypto — trades 24/7";
        }
        int C = AbstractC8195vw.C(a(str, l, currentTimeMillis));
        String e3 = AbstractC2628Zg2.e(e2);
        if (C == 0) {
            return e3.concat(" open");
        }
        if (C == 1) {
            return e3.concat(" closed");
        }
        if (C == 2) {
            return e3.concat(" shows no trading right now (holiday or feed problem) — this is the last close, not a live price");
        }
        throw new RuntimeException();
    }

    public static int e(String str) {
        String upperCase = AbstractC1564Pa2.s0(str).toString().toUpperCase(Locale.ROOT);
        if (AbstractC1564Pa2.y(upperCase, '-') && (AbstractC2396Xa2.m(upperCase, "USD", false) || AbstractC2396Xa2.m(upperCase, "INR", false) || AbstractC2396Xa2.m(upperCase, "USDT", false))) {
            return 3;
        }
        if (AbstractC2396Xa2.m(upperCase, "=X", false)) {
            return 4;
        }
        return (AbstractC2396Xa2.m(upperCase, ".NS", false) || AbstractC2396Xa2.m(upperCase, ".BO", false) || g.contains(upperCase)) ? 1 : 2;
    }

    public static boolean f(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        return e(str) == 3 || c(currentTimeMillis, str) || c(currentTimeMillis + 600000, str) || c(currentTimeMillis - 600000, str);
    }
}
