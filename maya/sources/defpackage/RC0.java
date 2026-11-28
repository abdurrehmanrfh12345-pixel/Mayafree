package defpackage;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class RC0 {
    public static final List a = TK.m("last", "pichhle", "pichle", "pichhla", "pichla", "previous", "gaye", "gaya");

    public static String a(long j, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMM", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        String format = simpleDateFormat.format(new Date(j));
        String i = AbstractC3830eU.i(j2, simpleDateFormat);
        return TX2.b(format, i) ? format : AbstractC3830eU.j(format, " - ", i);
    }

    public static final Calendar b(TimeZone timeZone, long j, int i) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.add(6, i);
        return calendar;
    }

    public static C1727Qp1 c(long j, String str) {
        boolean z;
        C1727Qp1 c1727Qp1;
        C1727Qp1 c1727Qp12;
        TimeZone timeZone = TimeZone.getDefault();
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        List list = a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (AbstractC1564Pa2.x(lowerCase, "week", false) || AbstractC1564Pa2.x(lowerCase, "hafte", false) || AbstractC1564Pa2.x(lowerCase, "hafta", false)) {
            Calendar b = b(timeZone, j, 0);
            b.setFirstDayOfWeek(2);
            b.set(7, 2);
            if (b.getTimeInMillis() > j) {
                b.add(6, -7);
            }
            if (z) {
                b.add(6, -7);
            }
            c1727Qp1 = new C1727Qp1(Long.valueOf(b.getTimeInMillis()), Long.valueOf(b.getTimeInMillis() + 604799999));
        } else {
            if (!AbstractC1564Pa2.x(lowerCase, "month", false) && !AbstractC1564Pa2.x(lowerCase, "mahine", false) && !AbstractC1564Pa2.x(lowerCase, "mahina", false)) {
                if (AbstractC1564Pa2.x(lowerCase, "7 day", false) || AbstractC1564Pa2.x(lowerCase, "saat din", false)) {
                    c1727Qp12 = new C1727Qp1(Long.valueOf(b(timeZone, j, -6).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                } else if (AbstractC1564Pa2.x(lowerCase, "30 day", false) || AbstractC1564Pa2.x(lowerCase, "tees din", false)) {
                    c1727Qp12 = new C1727Qp1(Long.valueOf(b(timeZone, j, -29).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                } else if (lowerCase.equals("kal") || AbstractC1564Pa2.x(lowerCase, "yesterday", false)) {
                    c1727Qp12 = new C1727Qp1(Long.valueOf(b(timeZone, j, -1).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() - 1));
                } else {
                    if (!AbstractC1564Pa2.x(lowerCase, "aaj", false) && !AbstractC1564Pa2.x(lowerCase, "today", false)) {
                        return null;
                    }
                    c1727Qp12 = new C1727Qp1(Long.valueOf(b(timeZone, j, 0).getTimeInMillis()), Long.valueOf(b(timeZone, j, 0).getTimeInMillis() + 86399999));
                }
                return c1727Qp12;
            }
            Calendar b2 = b(timeZone, j, 0);
            b2.set(5, 1);
            if (z) {
                b2.add(2, -1);
            }
            Calendar calendar = (Calendar) b2.clone();
            calendar.add(2, 1);
            c1727Qp1 = new C1727Qp1(Long.valueOf(b2.getTimeInMillis()), Long.valueOf(calendar.getTimeInMillis() - 1));
        }
        return c1727Qp1;
    }

    public static C1727Qp1 d(long j, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTimeInMillis(j2 + 1);
        if (calendar.get(5) != 1 || calendar2.get(5) != 1 || calendar.get(11) != 0 || j2 - j <= 2332800000L) {
            return new C1727Qp1(Long.valueOf(j - ((j2 - j) + 1)), Long.valueOf(j - 1));
        }
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.add(2, -1);
        return new C1727Qp1(Long.valueOf(calendar3.getTimeInMillis()), Long.valueOf(j - 1));
    }

    public static AbstractC7602tY2 e(XC0 xc0, Double d, String str, long j, long j2, long j3) {
        return xc0 == null ? new QC0("metric") : (d == null || d.doubleValue() < 0.0d || Double.isNaN(d.doubleValue())) ? new QC0("value") : AbstractC2396Xa2.p(str) ? new QC0("source") : (j <= 0 || j2 <= 0) ? new QC0("period") : j2 < j ? new QC0("period_order") : j > j3 + 86400000 ? new QC0("period_future") : PC0.a;
    }
}
