package defpackage;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: wO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8311wO1 {
    public static final Map a;
    public static final Set b;
    public static final List c;

    static {
        DayOfWeek dayOfWeek = DayOfWeek.MONDAY;
        C1727Qp1 c1727Qp1 = new C1727Qp1("monday", dayOfWeek);
        C1727Qp1 c1727Qp12 = new C1727Qp1("somvar", dayOfWeek);
        C1727Qp1 c1727Qp13 = new C1727Qp1("somwar", dayOfWeek);
        DayOfWeek dayOfWeek2 = DayOfWeek.TUESDAY;
        C1727Qp1 c1727Qp14 = new C1727Qp1("tuesday", dayOfWeek2);
        C1727Qp1 c1727Qp15 = new C1727Qp1("mangalvar", dayOfWeek2);
        C1727Qp1 c1727Qp16 = new C1727Qp1("mangalwar", dayOfWeek2);
        DayOfWeek dayOfWeek3 = DayOfWeek.WEDNESDAY;
        C1727Qp1 c1727Qp17 = new C1727Qp1("wednesday", dayOfWeek3);
        C1727Qp1 c1727Qp18 = new C1727Qp1("budhvar", dayOfWeek3);
        C1727Qp1 c1727Qp19 = new C1727Qp1("budhwar", dayOfWeek3);
        DayOfWeek dayOfWeek4 = DayOfWeek.THURSDAY;
        C1727Qp1 c1727Qp110 = new C1727Qp1("thursday", dayOfWeek4);
        C1727Qp1 c1727Qp111 = new C1727Qp1("guruvar", dayOfWeek4);
        C1727Qp1 c1727Qp112 = new C1727Qp1("guruwar", dayOfWeek4);
        DayOfWeek dayOfWeek5 = DayOfWeek.FRIDAY;
        C1727Qp1 c1727Qp113 = new C1727Qp1("friday", dayOfWeek5);
        C1727Qp1 c1727Qp114 = new C1727Qp1("shukravar", dayOfWeek5);
        C1727Qp1 c1727Qp115 = new C1727Qp1("shukrawar", dayOfWeek5);
        DayOfWeek dayOfWeek6 = DayOfWeek.SATURDAY;
        C1727Qp1 c1727Qp116 = new C1727Qp1("saturday", dayOfWeek6);
        C1727Qp1 c1727Qp117 = new C1727Qp1("shanivar", dayOfWeek6);
        C1727Qp1 c1727Qp118 = new C1727Qp1("shaniwar", dayOfWeek6);
        DayOfWeek dayOfWeek7 = DayOfWeek.SUNDAY;
        a = CP0.f(c1727Qp1, c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, c1727Qp16, c1727Qp17, c1727Qp18, c1727Qp19, c1727Qp110, c1727Qp111, c1727Qp112, c1727Qp113, c1727Qp114, c1727Qp115, c1727Qp116, c1727Qp117, c1727Qp118, new C1727Qp1("sunday", dayOfWeek7), new C1727Qp1("ravivar", dayOfWeek7), new C1727Qp1("raviwar", dayOfWeek7));
        b = AbstractC7835uU1.h("find_tool", "run_tool", "get_current_time", "list_scheduled_tasks", "list_reminders", "get_lock_state", "read_screen_text", "read_screen_elements", "wait");
        c = TK.m("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec");
    }

    public static Long a(long j, long j2, long j3) {
        if (j2 <= 0) {
            return null;
        }
        long j4 = j2 * 60000;
        return j > j3 ? Long.valueOf(j) : Long.valueOf(((((j3 - j) / j4) + 1) * j4) + j);
    }

    public static String b(long j) {
        String str;
        if (j <= 0) {
            return "";
        }
        if (j == 60) {
            return "har ghante";
        }
        if (j == 1440) {
            return "roz";
        }
        if (j == 10080) {
            return "har hafte";
        }
        if (j % 1440 == 0) {
            j /= 1440;
            str = " din";
        } else if (j % 60 == 0) {
            j /= 60;
            str = " ghante";
        } else {
            str = " minute";
        }
        return AbstractC1815Rl1.f(j, "har ", str);
    }

    public static boolean c(int i, long j, C8811yO1 c8811yO1) {
        if (!c8811yO1.m) {
            return false;
        }
        long j2 = c8811yO1.j;
        if (j2 <= 0 || c8811yO1.k > 0 || j - j2 > 1800000) {
            return false;
        }
        int C = AbstractC8195vw.C(i);
        if (C == 0 || C == 1) {
            if (c8811yO1.b()) {
                return false;
            }
        } else if (C != 2) {
            throw new RuntimeException();
        }
        return true;
    }

    public static String d(long j, long j2, ZoneId zoneId) {
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
        LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate();
        String format = String.format("%d:%02d %s", Arrays.copyOf(new Object[]{Integer.valueOf(((atZone.getHour() + 11) % 12) + 1), Integer.valueOf(atZone.getMinute()), atZone.getHour() < 12 ? "AM" : "PM"}, 3));
        LocalDate localDate2 = atZone.toLocalDate();
        if (TX2.b(localDate2, localDate)) {
            return "aaj ".concat(format);
        }
        if (TX2.b(localDate2, localDate.plusDays(1L))) {
            return "kal ".concat(format);
        }
        return localDate2.getDayOfMonth() + " " + c.get(localDate2.getMonthValue() - 1) + " " + format;
    }

    public static int e(int i, EnumC8561xO1 enumC8561xO1, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (z) {
            return 1;
        }
        if (!z3 && !z2 && !z4 && i >= 30) {
            if (z5) {
                return 3;
            }
            if (i >= 34 || enumC8561xO1 != EnumC8561xO1.P) {
                return 4;
            }
        }
        return 2;
    }
}
