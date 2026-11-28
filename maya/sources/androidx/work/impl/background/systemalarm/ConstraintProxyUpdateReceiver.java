package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.C3022bF2;
import defpackage.C7363sb1;
import defpackage.DQ;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    static {
        C7363sb1.t("ConstrntProxyUpdtRecvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(intent != null ? intent.getAction() : null)) {
            C7363sb1.m().getClass();
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        C3022bF2.l(context).l.a(new DQ(intent, context, goAsync, 0));
    }
}
