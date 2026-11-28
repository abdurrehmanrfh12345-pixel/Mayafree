package defpackage;

import java.time.LocalDate;
import java.util.Set;

/* renamed from: lz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5711lz2 {
    public static final Set a = AbstractC7835uU1.h(4, 5, 6, 7);
    public static final Set b = AbstractC7835uU1.h(15, 16);
    public static final Set c = AbstractC7835uU1.h("woke", "watching", "not_used", "hotword_off");

    public static String a(long j, long j2) {
        return j <= 0 ? "never" : AbstractC5894mj.g(BU2.f(j2 - j, 0L) / 3600000, "h ago");
    }

    public static String b(C5461kz2 c5461kz2, long j) {
        return c5461kz2.v >= 2 ? "dismissed_out" : c5461kz2.w == j ? "dismissed_today" : c5461kz2.x == j ? "tapped_today" : "shown";
    }

    public static EnumC4710hz2 c(C5461kz2 c5461kz2, long j, int i, boolean z, int i2) {
        long j2 = c5461kz2.q;
        if (j2 == 0) {
            return EnumC4710hz2.NEVER_ARMED;
        }
        if (c5461kz2.t >= j2) {
            return EnumC4710hz2.OFF;
        }
        if (!z) {
            return EnumC4710hz2.ALIVE;
        }
        if (c5461kz2.s == i) {
            if (!b.contains(Integer.valueOf(i2))) {
                if (Math.abs(c5461kz2.r - j) > 120000) {
                    return EnumC4710hz2.REBOOT;
                }
                return a.contains(Integer.valueOf(i2)) ? EnumC4710hz2.CRASHED : i2 == 8 ? EnumC4710hz2.PERMISSION : EnumC4710hz2.KILLED;
            }
        }
        return EnumC4710hz2.UPDATE;
    }

    public static C5461kz2 d(C5461kz2 c5461kz2, long j) {
        return C5461kz2.a(c5461kz2, 0L, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, j, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 267911167);
    }

    public static boolean e(long j, long j2, long j3) {
        if (j > 0) {
            long j4 = j2 - j;
            if (0 <= j4 && j4 < j3) {
                return true;
            }
        }
        return false;
    }

    public static C5210jz2 f(C5461kz2 c5461kz2, long j, long j2) {
        Object rk1;
        String str;
        C5461kz2 a2 = c5461kz2.a == 0 ? C5461kz2.a(c5461kz2, j2, 0L, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 268435454) : c5461kz2;
        long j3 = a2.b;
        String str2 = null;
        if (j3 == j) {
            return new C5210jz2(a2, null);
        }
        if (j3 != Long.MIN_VALUE) {
            if (j3 == Long.MIN_VALUE) {
                str = "none";
            } else {
                try {
                    rk1 = LocalDate.ofEpochDay(j3).toString();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object valueOf = String.valueOf(j3);
                if (rk1 instanceof RK1) {
                    rk1 = valueOf;
                }
                str = (String) rk1;
            }
            StringBuilder g = AbstractC8232w42.g("WAKE health day=", str, " wakes=");
            g.append(a2.c);
            g.append(" button=");
            g.append(a2.d);
            g.append(" mic_denied=");
            g.append(a2.e);
            g.append(" mic_busy=");
            g.append(a2.f);
            g.append(" silenced=");
            g.append(a2.g);
            g.append(" killed=");
            g.append(a2.h);
            g.append(" lease=");
            g.append(a2.i);
            str2 = g.toString();
        }
        return new C5210jz2(C5461kz2.a(a2, 0L, j, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, 0L, 0, 0L, 0L, 0L, null, 0L, 0L, 268434945), str2);
    }

    public static String g(C4459gz2 c4459gz2) {
        String str;
        EnumC4208fz2 enumC4208fz2 = c4459gz2.a;
        if (enumC4208fz2 == null || (str = enumC4208fz2.N) == null) {
            str = "none";
        }
        StringBuilder i = AbstractC1815Rl1.i(str, "/");
        i.append(c4459gz2.c);
        return i.toString();
    }
}
