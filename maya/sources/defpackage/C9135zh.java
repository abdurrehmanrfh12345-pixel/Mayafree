package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: zh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9135zh extends BroadcastReceiver {
    public final /* synthetic */ int a;

    public /* synthetic */ C9135zh(int i) {
        this.a = i;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                if (TX2.b(intent.getAction(), "android.intent.action.SCREEN_OFF")) {
                    C0030Ah.N.f("screen_off");
                    C8246w80.a.d();
                    return;
                }
                return;
            case 1:
                C8246w80.a.d();
                return;
            default:
                if (TX2.b(intent != null ? intent.getAction() : null, "com.getmaya.android.UNLOCK_WAIT_CANCEL")) {
                    NQ2.a = true;
                    return;
                }
                return;
        }
    }
}
