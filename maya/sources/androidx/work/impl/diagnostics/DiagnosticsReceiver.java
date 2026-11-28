package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.C0880Il1;
import defpackage.C0984Jl1;
import defpackage.C3022bF2;
import defpackage.C7363sb1;
import defpackage.LE2;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        C7363sb1.t("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        C7363sb1.m().getClass();
        try {
            C3022bF2 l = C3022bF2.l(context);
            List singletonList = Collections.singletonList((C0984Jl1) new C0880Il1(DiagnosticsWorker.class).b());
            if (singletonList.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new LE2(l, null, 2, singletonList).d();
        } catch (IllegalStateException unused) {
            C7363sb1.m().getClass();
        }
    }
}
