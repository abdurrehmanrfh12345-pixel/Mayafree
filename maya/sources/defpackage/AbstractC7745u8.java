package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* renamed from: u8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7745u8 {
    public static void a(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent) {
        alarmManager.setExact(i, j, pendingIntent);
    }
}
