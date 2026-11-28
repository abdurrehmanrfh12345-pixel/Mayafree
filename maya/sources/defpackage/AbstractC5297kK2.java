package defpackage;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.getmaya.android.core.DrivingOffReceiver;
import java.util.LinkedHashMap;

/* renamed from: kK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5297kK2 {
    public static final Object a = new Object();

    public static final int a(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static String b(Class cls) {
        LinkedHashMap linkedHashMap = C0128Bf1.b;
        String str = (String) linkedHashMap.get(cls);
        if (str == null) {
            InterfaceC9129zf1 interfaceC9129zf1 = (InterfaceC9129zf1) cls.getAnnotation(InterfaceC9129zf1.class);
            str = interfaceC9129zf1 != null ? interfaceC9129zf1.value() : null;
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            linkedHashMap.put(cls, str);
        }
        return str;
    }

    public static void c(Context context) {
        Context applicationContext = context.getApplicationContext();
        try {
            ((NotificationManager) applicationContext.getApplicationContext().getSystemService("notification")).cancel(10);
        } catch (Exception unused) {
        }
        NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
        C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_driving");
        c6888qh1.v.icon = R.drawable.ic_menu_directions;
        c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_title, new Object[0]));
        c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_text, new Object[0]));
        C6510pB1 c6510pB1 = new C6510pB1(12);
        c6510pB1.P = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_expired_text, new Object[0]));
        c6888qh1.e(c6510pB1);
        c6888qh1.j = -1;
        c6888qh1.d(16);
        try {
            notificationManager.notify(19, c6888qh1.b());
        } catch (Exception unused2) {
        }
    }

    public static void d(Context context) {
        C0767Hj0 c0767Hj0 = C6719q10.c;
        try {
            if (c0767Hj0.D(context).a()) {
                Context applicationContext = context.getApplicationContext();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_driving", AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_channel_driving, new Object[0]), 2));
                PendingIntent broadcast = PendingIntent.getBroadcast(applicationContext, 23, new Intent(applicationContext, (Class<?>) DrivingOffReceiver.class).setAction("com.getmaya.android.DRIVING_OFF"), 201326592);
                C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_driving");
                c6888qh1.v.icon = R.drawable.ic_menu_directions;
                c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_on_title, new Object[0]));
                c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_on_text, new Object[0]));
                C6510pB1 c6510pB1 = new C6510pB1(12);
                c6510pB1.P = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_driving_on_text, new Object[0]));
                c6888qh1.e(c6510pB1);
                c6888qh1.j = -1;
                c6888qh1.d(2);
                SharedPreferences sharedPreferences = c0767Hj0.D(applicationContext).b;
                long j = 0;
                if (sharedPreferences.getBoolean("on", false)) {
                    long j2 = sharedPreferences.getLong("since", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    j = (j2 <= 0 || j2 > currentTimeMillis) ? 3600000L : BU2.f(3600000 - (currentTimeMillis - j2), 0L);
                }
                c6888qh1.t = BU2.f(j, 1000L);
                c6888qh1.a(R.drawable.ic_menu_close_clear_cancel, AbstractC8320wQ2.h(applicationContext, com.getmaya.android.R.string.system_notif_action_turn_off, new Object[0]), broadcast);
                notificationManager.notify(10, c6888qh1.b());
            } else {
                ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(10);
            }
        } catch (Exception unused) {
        }
    }
}
