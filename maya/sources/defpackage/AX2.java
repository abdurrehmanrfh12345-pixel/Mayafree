package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.ReminderReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class AX2 {
    public static C1854Rv0 a;

    public static final C1854Rv0 a() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz d = AbstractC5894mj.d(10.67f, 21.0f, 10.67f, 21.0f);
        d.g(-0.35f, 0.0f, -0.62f, -0.31f, -0.57f, -0.66f);
        d.j(11.0f, 14.0f);
        d.h(7.5f);
        d.g(-0.88f, 0.0f, -0.33f, -0.75f, -0.31f, -0.78f);
        d.g(1.26f, -2.23f, 3.15f, -5.53f, 5.65f, -9.93f);
        d.g(0.1f, -0.18f, 0.3f, -0.29f, 0.5f, -0.29f);
        d.i(0.0f);
        d.g(0.35f, 0.0f, 0.62f, 0.31f, 0.57f, 0.66f);
        d.j(13.01f, 10.0f);
        d.i(3.51f);
        d.g(0.4f, 0.0f, 0.62f, 0.19f, 0.4f, 0.66f);
        d.g(-3.29f, 5.74f, -5.2f, 9.09f, -5.75f, 10.05f);
        d.f(11.07f, 20.89f, 10.88f, 21.0f, 10.67f, 21.0f);
        d.e();
        C1750Qv0.a(c1750Qv0, d.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static boolean b(long j, Context context) {
        Long l;
        Object obj;
        KI1 ki1;
        C3455cz1 n = C3455cz1.h.n(context);
        synchronized (n.c) {
            try {
                Iterator it = n.f().iterator();
                while (true) {
                    l = null;
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((KI1) obj).a == j) {
                        break;
                    }
                }
                ki1 = (KI1) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ki1 == null) {
            return true;
        }
        int i = 0;
        if (ki1.d) {
            return false;
        }
        if (ki1.e <= 0) {
            synchronized (n.c) {
                List f = n.f();
                Iterator it2 = f.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (((KI1) it2.next()).a == j) {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    f.set(i, KI1.a((KI1) f.get(i), 0L, 0L, true, 23));
                    n.j(f);
                }
            }
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = ki1.c;
        long j3 = ki1.e;
        long max = Math.max(currentTimeMillis, j2);
        if (j2 > 0) {
            if (j3 > 0) {
                long j4 = j3 * 60000;
                l = j2 > max ? Long.valueOf(j2) : Long.valueOf(((((max - j2) / j4) + 1) * j4) + j2);
            } else if (j2 > max) {
                l = Long.valueOf(j2);
            } else if (max - j2 <= 43200000) {
                l = Long.valueOf(max);
            }
        }
        if (l == null) {
            return true;
        }
        long longValue = l.longValue();
        n.i(j, longValue);
        d(context, ki1, longValue);
        return true;
    }

    public static void c(Context context) {
        C3455cz1 n = C3455cz1.h.n(context);
        long currentTimeMillis = System.currentTimeMillis();
        for (KI1 ki1 : n.h()) {
            long j = ki1.c;
            if (j > 0) {
                long j2 = ki1.e;
                Long l = null;
                if (j > 0) {
                    if (j2 > 0) {
                        long j3 = 60000 * j2;
                        l = j > currentTimeMillis ? Long.valueOf(j) : Long.valueOf(((((currentTimeMillis - j) / j3) + 1) * j3) + j);
                    } else if (j > currentTimeMillis) {
                        l = Long.valueOf(j);
                    } else if (currentTimeMillis - j <= 43200000) {
                        l = Long.valueOf(currentTimeMillis);
                    }
                }
                if (l != null) {
                    long longValue = l.longValue();
                    if (j2 > 0 && longValue != ki1.c) {
                        n.i(ki1.a, longValue);
                    }
                    d(context, ki1, longValue);
                }
            }
        }
    }

    public static void d(Context context, KI1 ki1, long j) {
        boolean canScheduleExactAlarms;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent intent = new Intent(context, (Class<?>) ReminderReceiver.class);
        intent.putExtra("reminder_text", ki1.b);
        long j2 = ki1.a;
        intent.putExtra("reminder_id", j2);
        intent.putExtra("reminder_repeat_minutes", ki1.e);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (j2 % Reader.READ_DONE), intent, 201326592);
        try {
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, PendingIntent.getActivity(context, 32, new Intent(context, (Class<?>) MainActivity.class), 201326592)), broadcast);
        } catch (SecurityException | RuntimeException unused) {
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    canScheduleExactAlarms = alarmManager.canScheduleExactAlarms();
                    if (canScheduleExactAlarms) {
                        alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
                    }
                }
                alarmManager.setAndAllowWhileIdle(0, j, broadcast);
            } catch (SecurityException unused2) {
                alarmManager.setAndAllowWhileIdle(0, j, broadcast);
            }
        }
    }

    public static int e(int i) {
        return (int) (Integer.rotateLeft((int) (i * (-862048943)), 15) * 461845907);
    }
}
