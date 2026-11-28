package com.getmaya.android.scheduled;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.RunnableC5342kW;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/scheduled/TaskAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TaskAlarmReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("scheduled_task_id", 0L);
        if (longExtra <= 0) {
            return;
        }
        new Thread(new RunnableC5342kW(context.getApplicationContext(), longExtra, goAsync())).start();
    }
}
