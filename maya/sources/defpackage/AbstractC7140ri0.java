package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* renamed from: ri0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7140ri0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM", Locale.ENGLISH);

    public static void a(Context context, C7640ti0 c7640ti0, C7390si0 c7390si0) {
        int i;
        Context applicationContext = context.getApplicationContext();
        try {
            NotificationManager notificationManager = (NotificationManager) applicationContext.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_agentic_plan", AbstractC8320wQ2.h(applicationContext, R.string.system_channel_agentic_plan, new Object[0]), 3));
            int C = AbstractC8195vw.C(c7640ti0.a);
            if (C == 0) {
                i = R.string.system_gift_notice_title_two;
            } else if (C == 1) {
                i = R.string.system_gift_notice_title_tomorrow;
            } else {
                if (C != 2) {
                    throw new RuntimeException();
                }
                i = R.string.system_gift_notice_title_today;
            }
            String h = AbstractC8320wQ2.h(applicationContext, i, new Object[0]);
            String h2 = AbstractC8320wQ2.h(applicationContext, R.string.system_gift_notice_text, a.format(LocalDate.ofEpochDay(c7390si0.a)), String.valueOf(c7390si0.c), String.valueOf(c7390si0.b));
            PendingIntent activity = PendingIntent.getActivity(applicationContext, 7315, new Intent(applicationContext, (Class<?>) MainActivity.class).putExtra("open_route", "settings_voice_engine").addFlags(335544320), 201326592);
            PendingIntent activity2 = PendingIntent.getActivity(applicationContext, 7316, new Intent("android.intent.action.VIEW", Uri.parse("https://getmaya.online/dashboard/agentic")).addFlags(268435456), 201326592);
            C6888qh1 c6888qh1 = new C6888qh1(applicationContext, "maya_agentic_plan");
            c6888qh1.v.icon = android.R.drawable.ic_dialog_info;
            c6888qh1.e = C6888qh1.c(h);
            c6888qh1.f = C6888qh1.c(h2);
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(h2);
            c6888qh1.e(c6510pB1);
            c6888qh1.d(8);
            c6888qh1.d(16);
            c6888qh1.g = activity;
            c6888qh1.a(0, AbstractC8320wQ2.h(applicationContext, R.string.settings_voice_plan_buy, new Object[0]), activity2);
            notificationManager.notify(7315, c6888qh1.b());
        } catch (Throwable unused) {
        }
    }
}
