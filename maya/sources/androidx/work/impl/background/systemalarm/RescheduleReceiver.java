package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C3022bF2;
import defpackage.C7363sb1;
import java.util.Objects;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        C7363sb1.t("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C7363sb1 m = C7363sb1.m();
        Objects.toString(intent);
        m.getClass();
        try {
            C3022bF2 l = C3022bF2.l(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (C3022bF2.u) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = l.q;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    l.q = goAsync;
                    if (l.p) {
                        goAsync.finish();
                        l.q = null;
                    }
                } finally {
                }
            }
        } catch (IllegalStateException unused) {
            C7363sb1.m().getClass();
        }
    }
}
