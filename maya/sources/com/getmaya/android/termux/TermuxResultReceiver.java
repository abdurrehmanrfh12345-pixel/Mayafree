package com.getmaya.android.termux;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import defpackage.AbstractC8195vw;
import defpackage.C0869Ii2;
import defpackage.C0973Ji2;
import defpackage.C4395gj2;
import defpackage.W5;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/getmaya/android/termux/TermuxResultReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class TermuxResultReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C0973Ji2 c0973Ji2;
        C0973Ji2 c0973Ji22;
        int intExtra = intent.getIntExtra("maya_exec_id", -1);
        if (intExtra < 0) {
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("result");
        LinkedHashMap linkedHashMap = C4395gj2.e;
        synchronized (linkedHashMap) {
            c0973Ji2 = (C0973Ji2) linkedHashMap.get(Integer.valueOf(intExtra));
        }
        if (c0973Ji2 != null) {
            c0973Ji2.f = SystemClock.elapsedRealtime();
            C0869Ii2 c0869Ii2 = new C0869Ii2(bundleExtra);
            c0973Ji2.g = c0869Ii2;
            c0973Ji2.e.h0(c0869Ii2);
            return;
        }
        LinkedHashMap linkedHashMap2 = C4395gj2.d;
        synchronized (linkedHashMap2) {
            c0973Ji22 = (C0973Ji2) linkedHashMap2.get(Integer.valueOf(intExtra));
        }
        if (c0973Ji22 == null) {
            File file = W5.a;
            AbstractC8195vw.u("TERMUX result for ", intExtra, " with nobody waiting");
        } else {
            c0973Ji22.f = SystemClock.elapsedRealtime();
            C0869Ii2 c0869Ii22 = new C0869Ii2(bundleExtra);
            c0973Ji22.g = c0869Ii22;
            c0973Ji22.e.h0(c0869Ii22);
        }
    }
}
