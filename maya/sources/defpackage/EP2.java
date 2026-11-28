package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public abstract class EP2 {
    public static final StackTraceElement[] a = new StackTraceElement[0];
    public static C1854Rv0 b;

    public static void a(Context context) {
        C0993Jn2 j = C0993Jn2.c.j(context);
        try {
            if (!j.b() || j.g()) {
                ((NotificationManager) context.getApplicationContext().getSystemService("notification")).cancel(12);
            } else {
                Context applicationContext = context.getApplicationContext();
                NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_touch_guard", AbstractC8320wQ2.h(applicationContext, R.string.system_channel_touch_guard, new Object[0]), 2));
                PendingIntent activity = PendingIntent.getActivity(applicationContext, 25, new Intent(applicationContext, (Class<?>) MainActivity.class).addFlags(268435456), 201326592);
                C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_touch_guard");
                c6888qh1.v.icon = android.R.drawable.ic_lock_idle_lock;
                c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, R.string.system_touch_guard_title, new Object[0]));
                c6888qh1.f = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, R.string.system_touch_guard_text, new Object[0]));
                C6510pB1 c6510pB1 = new C6510pB1(12);
                c6510pB1.P = C6888qh1.c(AbstractC8320wQ2.h(applicationContext, R.string.system_touch_guard_text, new Object[0]));
                c6888qh1.e(c6510pB1);
                c6888qh1.j = -1;
                c6888qh1.d(2);
                c6888qh1.g = activity;
                notificationManager.notify(12, c6888qh1.b());
            }
        } catch (Exception unused) {
        }
    }

    public static boolean b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() < 2 || obj.charAt(0) != '{') {
            return false;
        }
        int length = obj.length();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = obj.charAt(i2);
            if (z) {
                if (z2) {
                    z2 = false;
                } else if (charAt == '\\') {
                    z2 = true;
                } else if (charAt == '\"') {
                    z = false;
                }
            } else if (charAt == '\"') {
                z = true;
            } else if (charAt == '{' || charAt == '[') {
                i++;
            } else if (charAt == '}' || charAt == ']') {
                i--;
                if (i < 0) {
                    return false;
                }
                if (i == 0 && i2 != obj.length() - 1) {
                    return false;
                }
            }
        }
        return i == 0 && !z;
    }
}
