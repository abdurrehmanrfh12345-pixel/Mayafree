package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: r03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6966r03 {
    public static void a(Context context) {
        C3737e62 s = C3737e62.b.s(context);
        Object systemService = context.getSystemService("alarm");
        Object obj = null;
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager != null) {
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 90101, new Intent(context, (Class<?>) SocialAlarmReceiver.class).setAction("com.getmaya.android.social.DAILY_STORY"), 201326592);
            if (s.a.getBoolean("daily_on", false)) {
                C6534pH1 c6534pH1 = C4239g62.a;
                d(alarmManager, C4239g62.d(s.a()), broadcast);
                File file = W5.a;
                W5.c("SOCIAL daily armed for ".concat(s.a().a()));
            } else {
                alarmManager.cancel(broadcast);
            }
        }
        Object systemService2 = context.getSystemService("alarm");
        AlarmManager alarmManager2 = systemService2 instanceof AlarmManager ? (AlarmManager) systemService2 : null;
        if (alarmManager2 == null) {
            return;
        }
        Iterator it = s.b().iterator();
        if (it.hasNext()) {
            obj = it.next();
            if (it.hasNext()) {
                long j = ((C3487d62) obj).b;
                do {
                    Object next = it.next();
                    long j2 = ((C3487d62) next).b;
                    if (j > j2) {
                        obj = next;
                        j = j2;
                    }
                } while (it.hasNext());
            }
        }
        C3487d62 c3487d62 = (C3487d62) obj;
        if (c3487d62 == null) {
            return;
        }
        d(alarmManager2, c3487d62.b, PendingIntent.getBroadcast(context, 90102, new Intent(context, (Class<?>) SocialAlarmReceiver.class).setAction("com.getmaya.android.social.QUEUED_POST"), 201326592));
        File file2 = W5.a;
        AbstractC8195vw.u("SOCIAL queue armed, ", s.b().size(), " waiting");
    }

    public static final Object b(Object obj) {
        return obj instanceof RL ? new RK1(((RL) obj).a) : obj;
    }

    public static ArrayList c(long j, ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Number) next).longValue() > 0) {
                hashSet.add(next);
            }
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        if (j <= 0) {
            j = 1;
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            long longValue = ((Number) it2.next()).longValue();
            if (longValue <= 0 || !hashSet2.add(Long.valueOf(longValue))) {
                while (true) {
                    if (!hashSet.contains(Long.valueOf(j)) && !hashSet2.contains(Long.valueOf(j))) {
                        break;
                    }
                    j++;
                }
                hashSet2.add(Long.valueOf(j));
                longValue = j;
            }
            arrayList2.add(Long.valueOf(longValue));
        }
        return arrayList2;
    }

    public static void d(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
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
            YK1.d("SOCIAL exact alarm denied: ", e.getMessage());
        }
    }
}
