package com.getmaya.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.AX2;
import defpackage.AbstractC6293oJ2;
import defpackage.AbstractC6966r03;
import defpackage.AbstractC9072zR0;
import defpackage.C3160bo0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class BootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -1787487905) {
                if (hashCode != 798292259) {
                    if (hashCode != 1737074039 || !action.equals("android.intent.action.MY_PACKAGE_REPLACED")) {
                        return;
                    }
                } else if (!action.equals("android.intent.action.BOOT_COMPLETED")) {
                    return;
                }
            } else if (!action.equals("android.intent.action.QUICKBOOT_POWERON")) {
                return;
            }
            try {
                AbstractC6966r03.a(context);
            } catch (Exception unused) {
            }
            try {
                AbstractC9072zR0.a(context);
            } catch (Exception unused2) {
            }
            try {
                AX2.c(context);
            } catch (Exception unused3) {
            }
            try {
                AbstractC6293oJ2.d(context);
            } catch (Exception unused4) {
            }
            try {
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.BOOT_STANDBY"));
            } catch (Exception unused5) {
            }
        }
    }
}
