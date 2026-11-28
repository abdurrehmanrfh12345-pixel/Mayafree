package com.getmaya.android.data.memory.search;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C3494d81;
import defpackage.C7243s71;
import defpackage.C7493t71;
import defpackage.KX2;
import defpackage.W5;
import java.io.File;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/data/memory/search/MemSearchBenchReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MemSearchBenchReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C3494d81 c3494d81 = C3494d81.a;
        File externalFilesDir = context.getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getApplicationContext().getFilesDir();
        }
        File file = new File(externalFilesDir, "memsearch");
        if (!new File(file, "bench.enable").isFile()) {
            W5.c("MEMSEARCH bench refused: no enable file");
            return;
        }
        C7493t71 c7493t71 = C7493t71.a;
        Context applicationContext = context.getApplicationContext();
        int intExtra = intent.getIntExtra("threads_full", 4);
        if (C7493t71.b.compareAndSet(false, true)) {
            KX2.d(C7493t71.c, null, 0, new C7243s71(file, applicationContext, intExtra, null), 3);
        } else {
            W5.c("MEMSEARCH bench already running");
        }
    }
}
