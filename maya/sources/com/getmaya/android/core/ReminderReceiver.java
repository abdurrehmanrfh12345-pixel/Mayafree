package com.getmaya.android.core;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import defpackage.AX2;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC8320wQ2;
import defpackage.C3160bo0;
import defpackage.C6510pB1;
import defpackage.C6888qh1;
import defpackage.HT2;
import defpackage.KX2;
import defpackage.VV0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/ReminderReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class ReminderReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("reminder_text");
        if (stringExtra != null) {
            boolean z = true;
            if (!(!AbstractC2396Xa2.p(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                return;
            }
            long longExtra = intent.getLongExtra("reminder_id", System.currentTimeMillis());
            try {
                z = AX2.b(longExtra, context);
            } catch (Exception unused) {
            }
            if (z) {
                NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
                notificationManager.createNotificationChannel(new NotificationChannel("maya_reminders", AbstractC8320wQ2.h(context, R.string.system_channel_reminders, new Object[0]), 4));
                PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(context, (Class<?>) MainActivity.class), 67108864);
                C6888qh1 c6888qh1 = new C6888qh1(context, "maya_reminders");
                c6888qh1.v.icon = android.R.drawable.ic_popup_reminder;
                c6888qh1.e = C6888qh1.c(AbstractC8320wQ2.h(context, R.string.system_reminder_title, new Object[0]));
                c6888qh1.f = C6888qh1.c(stringExtra);
                C6510pB1 c6510pB1 = new C6510pB1(12);
                c6510pB1.P = C6888qh1.c(stringExtra);
                c6888qh1.e(c6510pB1);
                c6888qh1.d(16);
                c6888qh1.g = activity;
                HT2.d(context, c6888qh1, "maya_reminders");
                notificationManager.notify((int) (longExtra % Reader.READ_DONE), c6888qh1.b());
                try {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                    if (mayaForegroundService == null) {
                        return;
                    }
                    KX2.d(mayaForegroundService.N, null, 0, new VV0(null, mayaForegroundService, stringExtra), 3);
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
