package com.getmaya.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C8139vi;
import defpackage.C8389wi;
import defpackage.TX2;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/core/AssistantNudgeReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class AssistantNudgeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (TX2.b(intent.getAction(), "com.getmaya.android.ASSISTANT_NUDGE_DISMISSED")) {
            C8139vi c8139vi = C8139vi.a;
            Context applicationContext = context.getApplicationContext();
            synchronized (c8139vi) {
                C8389wi e = C8139vi.e(applicationContext);
                C8389wi a = C8389wi.a(e, 0, 0L, 0L, 0, e.e + 1, 0L, 0L, 0L, 0L, 495);
                C8139vi.f(applicationContext, a);
                File file = W5.a;
                W5.c("ASSISTANT nudge dismissed n=" + a.e);
            }
        }
    }
}
