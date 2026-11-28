package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* renamed from: v8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7995v8 {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("Alarms");
    }

    public static void a(Context context, SE2 se2, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = DL.S;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        DL.c(intent, se2);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        C7363sb1 m = C7363sb1.m();
        se2.toString();
        m.getClass();
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, SE2 se2, long j) {
        C1476Oe2 q = workDatabase.q();
        C1268Me2 r = q.r(se2);
        if (r != null) {
            int i = r.c;
            a(context, se2, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            int i2 = DL.S;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            DL.c(intent, se2);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                AbstractC7745u8.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        int intValue = ((Number) workDatabase.o(new Z7(new C4804iM1(workDatabase, 29), 1))).intValue();
        q.u(new C1268Me2(se2.a, se2.b, intValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        int i3 = DL.S;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        DL.c(intent2, se2);
        PendingIntent service2 = PendingIntent.getService(context, intValue, intent2, 201326592);
        if (alarmManager2 != null) {
            AbstractC7745u8.a(alarmManager2, 0, j, service2);
        }
    }
}
