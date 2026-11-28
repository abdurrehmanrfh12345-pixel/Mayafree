package com.getmaya.android.play;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AS;
import defpackage.AbstractC2396Xa2;
import defpackage.AbstractC5565lP0;
import defpackage.AbstractC5815mP0;
import defpackage.AbstractC6588pV;
import defpackage.AbstractC7349sY;
import defpackage.C1547Ow1;
import defpackage.KX2;
import defpackage.TX2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/play/PlayActionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class PlayActionReceiver extends BroadcastReceiver {
    public static final AS a = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (TX2.b(intent.getAction(), "com.getmaya.android.play.DECLINE") && (stringExtra = intent.getStringExtra("invite")) != null) {
            if (!(!AbstractC2396Xa2.p(stringExtra))) {
                stringExtra = null;
            }
            if (stringExtra == null) {
                return;
            }
            Context applicationContext = context.getApplicationContext();
            try {
                Object systemService = applicationContext.getSystemService("notification");
                NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                if (notificationManager != null) {
                    notificationManager.cancel((stringExtra.hashCode() & 1048575) + 61100000);
                }
            } catch (Throwable unused) {
            }
            KX2.d(a, null, 0, new C1547Ow1(applicationContext, stringExtra, goAsync(), null), 3);
        }
    }
}
