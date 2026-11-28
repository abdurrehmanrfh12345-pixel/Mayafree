package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.scheduled.TaskWakeActivity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: wJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8292wJ2 {
    public static final C1779Rc1 a = new C1779Rc1(27);
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;
    public static Boolean e;

    public static String a(long j) {
        return AbstractC3830eU.i(j, new SimpleDateFormat("h:mm a", Locale.getDefault()));
    }

    public static void b(Context context, C8811yO1 c8811yO1, long j) {
        String h = AbstractC8320wQ2.h(context, R.string.system_task_deferred_text, f(c8811yO1), a(j));
        e(context, c8811yO1.a, AbstractC8320wQ2.h(context, R.string.system_task_deferred_title, new Object[0]), h, true);
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (b == null) {
            b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        b.booleanValue();
        if (c == null) {
            c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return c.booleanValue() && Build.VERSION.SDK_INT >= 30;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                sb.append(charAt);
            } else if (sb.length() > 0) {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static void e(Context context, long j, String str, String str2, boolean z) {
        PendingIntent activity;
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            notificationManager.createNotificationChannel(new NotificationChannel("maya_reminders", AbstractC8320wQ2.h(context, R.string.system_channel_reminders, new Object[0]), 4));
            if (z) {
                int i = TaskWakeActivity.O;
                activity = PendingIntent.getActivity(context, ((int) (j % 100000)) + 6029312, new Intent(context, (Class<?>) TaskWakeActivity.class).putExtra("task_id", j).putExtra("task_tap", true).addFlags(276889600), 201326592);
            } else {
                activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 67108864);
            }
            C6888qh1 c6888qh1 = new C6888qh1(context, "maya_reminders");
            c6888qh1.v.icon = android.R.drawable.ic_popup_reminder;
            c6888qh1.e = C6888qh1.c(str);
            c6888qh1.f = C6888qh1.c(str2);
            C6510pB1 c6510pB1 = new C6510pB1(12);
            c6510pB1.P = C6888qh1.c(str2);
            c6888qh1.e(c6510pB1);
            c6888qh1.d(16);
            c6888qh1.g = activity;
            HT2.d(context, c6888qh1, "maya_reminders");
            notificationManager.notify(((int) (j % 100000)) + 6029312, c6888qh1.b());
        } catch (Throwable unused) {
        }
    }

    public static String f(C8811yO1 c8811yO1) {
        String str = c8811yO1.c;
        if (AbstractC2396Xa2.p(str)) {
            str = c8811yO1.b == EnumC8561xO1.Q ? "wake-up" : "-";
        }
        return AbstractC1564Pa2.p0(160, str);
    }
}
