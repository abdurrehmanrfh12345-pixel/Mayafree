package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.marketing.MarketingAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* renamed from: zR0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC9072zR0 {
    public static final AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    public static void a(Context context) {
        Object obj;
        String str;
        Long l;
        boolean z;
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        C5435kt0 c5435kt0 = EnumC6573pR0.O;
        String g = AbstractC8195vw.g(applicationContext, "maya_marketing", 0, "entitlement", null);
        c5435kt0.getClass();
        Iterator it = EnumC6573pR0.T.iterator();
        while (true) {
            C2957b0 c2957b0 = (C2957b0) it;
            if (c2957b0.hasNext()) {
                obj = c2957b0.next();
                if (TX2.b(((EnumC6573pR0) obj).N, g)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        EnumC6573pR0 enumC6573pR0 = (EnumC6573pR0) obj;
        if (enumC6573pR0 == null) {
            enumC6573pR0 = EnumC6573pR0.P;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 90111, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.CALENDAR_DUE"), 201326592);
        List h = AbstractC8466x03.h(applicationContext);
        boolean z2 = !h.isEmpty();
        EnumC6573pR0 enumC6573pR02 = EnumC6573pR0.Q;
        if (enumC6573pR0 == enumC6573pR02 && z2) {
            str = "maya_marketing";
            b(alarmManager, Math.max(((Number) SK.K(h)).longValue(), System.currentTimeMillis() + 15000), broadcast);
            File file = W5.a;
            AbstractC8195vw.u("MARKETING calendar armed, ", h.size(), " scheduled");
        } else {
            str = "maya_marketing";
            alarmManager.cancel(broadcast);
        }
        PendingIntent broadcast2 = PendingIntent.getBroadcast(applicationContext, 90112, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.DAILY_TRENDS"), 201326592);
        boolean z3 = applicationContext.getApplicationContext().getSharedPreferences(str, 0).getBoolean("trends_daily", false);
        if (enumC6573pR0 == enumC6573pR02 && z3) {
            String g2 = AbstractC8195vw.g(applicationContext, str, 0, "trends_time", "7:30");
            C3988f62 g3 = AbstractC6717q03.g(g2 != null ? g2 : "7:30");
            if (g3 == null) {
                g3 = new C3988f62(7, 30);
            }
            b(alarmManager, C4239g62.d(g3), broadcast2);
            File file2 = W5.a;
            W5.c("MARKETING daily trends armed for ".concat(g3.a()));
        } else {
            alarmManager.cancel(broadcast2);
        }
        PendingIntent broadcast3 = PendingIntent.getBroadcast(applicationContext, 90113, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.FOLLOWUPS_DUE"), 201326592);
        String g4 = AbstractC8195vw.g(applicationContext, str, 0, "followups_upcoming", "");
        List d0 = AbstractC1564Pa2.d0(g4 != null ? g4 : "", new char[]{','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = d0.iterator();
        while (it2.hasNext()) {
            Long l2 = AbstractC2292Wa2.l(AbstractC1564Pa2.s0((String) it2.next()).toString());
            if (l2 != null) {
                arrayList.add(l2);
            }
        }
        List j0 = SK.j0(arrayList);
        long currentTimeMillis = System.currentTimeMillis();
        String str2 = str;
        long j = applicationContext.getApplicationContext().getSharedPreferences(str, 0).getLong("followups_announced_at", 0L);
        long currentTimeMillis2 = System.currentTimeMillis();
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTimeInMillis(currentTimeMillis2);
        calendar.set(11, 10);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (calendar.getTimeInMillis() <= currentTimeMillis2) {
            calendar.add(6, 1);
        }
        long timeInMillis = calendar.getTimeInMillis();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : j0) {
            if (((Number) obj2).longValue() > 0) {
                arrayList2.add(obj2);
            }
        }
        if (arrayList2.isEmpty()) {
            l = null;
        } else {
            if (!arrayList2.isEmpty()) {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    long longValue = ((Number) it3.next()).longValue();
                    if (j + 1 <= longValue && longValue <= currentTimeMillis) {
                        l = Long.valueOf(currentTimeMillis + 15000);
                        break;
                    }
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                if (((Number) next).longValue() > currentTimeMillis) {
                    arrayList3.add(next);
                }
            }
            l = (Long) SK.Z(arrayList3);
            if (!arrayList2.isEmpty()) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    if (((Number) it5.next()).longValue() <= currentTimeMillis) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            if (z && l != null) {
                l = Long.valueOf(Math.min(l.longValue(), timeInMillis));
            } else if (z) {
                l = Long.valueOf(timeInMillis);
            }
        }
        if (l == null || enumC6573pR0 != EnumC6573pR0.Q) {
            alarmManager.cancel(broadcast3);
        } else {
            b(alarmManager, l.longValue(), broadcast3);
        }
        PendingIntent broadcast4 = PendingIntent.getBroadcast(applicationContext, 90114, new Intent(applicationContext, (Class<?>) MarketingAlarmReceiver.class).setAction("com.getmaya.android.marketing.WEEKLY_NUMBERS"), 201326592);
        boolean z4 = applicationContext.getApplicationContext().getSharedPreferences(str2, 0).getBoolean("weekly_summary", false);
        if (enumC6573pR0 != EnumC6573pR0.Q || !z4) {
            alarmManager.cancel(broadcast4);
            return;
        }
        long currentTimeMillis3 = System.currentTimeMillis();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(currentTimeMillis3);
        calendar2.setFirstDayOfWeek(2);
        calendar2.set(7, 2);
        calendar2.set(11, 9);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        while (calendar2.getTimeInMillis() <= currentTimeMillis3) {
            calendar2.add(6, 7);
        }
        b(alarmManager, calendar2.getTimeInMillis(), broadcast4);
    }

    public static void b(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        boolean canScheduleExactAlarms;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
                if (!canScheduleExactAlarms) {
                    alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
                }
            }
            alarmManager.setExactAndAllowWhileIdle(0, j, pendingIntent);
        } catch (SecurityException e) {
            alarmManager.setAndAllowWhileIdle(0, j, pendingIntent);
            File file = W5.a;
            YK1.d("MARKETING exact alarm denied: ", e.getMessage());
        }
    }

    public static Object c(Context context, CS cs) {
        Object h = KX2.h(AbstractC7349sY.b, new C8572xR0(context, null), cs);
        return h == EnumC7579tT.N ? h : C0589Fq2.a;
    }
}
