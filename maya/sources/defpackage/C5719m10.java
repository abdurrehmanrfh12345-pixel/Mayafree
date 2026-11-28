package defpackage;

import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/* renamed from: m10, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5719m10 {
    public static final List a = TK.m(0, 2, 5);

    public static long a(long j, int i, List list, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        Integer num = (Integer) SK.N(i, list);
        if (num == null) {
            return 0L;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return Math.max(j, j2);
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.add(6, intValue);
        calendar.set(11, 10);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return Math.max(calendar.getTimeInMillis(), j2);
    }
}
