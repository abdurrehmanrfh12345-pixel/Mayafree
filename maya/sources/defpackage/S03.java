package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class S03 {
    public static YJ0 a(V41 v41) {
        SJ0 sj0 = SJ0.j;
        YJ0 yj0 = YJ0.FAST;
        YJ0 yj02 = v41.s0.equals("gemini-3.8-live") ? YJ0.LIVE_38 : v41.q0 ? YJ0.CONVERSATION : YJ0.FAST;
        C3290cK0 c3290cK0 = AbstractC3541dK0.a;
        C3290cK0 c3290cK02 = AbstractC3541dK0.a;
        sj0.getClass();
        YJ0 yj03 = YJ0.FAST;
        if (yj02 != yj03) {
            return yj02;
        }
        if (c3290cK02.a != 1 && sj0.b()) {
            return SJ0.a(c3290cK02);
        }
        YJ0 yj04 = c3290cK02.e;
        if (yj04 != null) {
            yj03 = yj04;
        }
        return yj03;
    }

    public static String b(long j) {
        double d = j / 1.0E9d;
        return d >= 100.0d ? String.format(Locale.US, "%.0f GB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : d >= 1.0d ? String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%d MB", Arrays.copyOf(new Object[]{Long.valueOf(j / 1000000)}, 1));
    }

    public static String c(CharSequence charSequence, String str, boolean z) {
        return (!z || charSequence.length() <= 0 || str.length() <= 0 || AbstractC5857mZ2.c(AbstractC1564Pa2.N(charSequence)) || AbstractC5857mZ2.c(AbstractC1564Pa2.E(str))) ? str : " ".concat(str);
    }
}
