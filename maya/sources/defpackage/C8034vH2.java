package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* renamed from: vH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8034vH2 extends BroadcastReceiver {
    public Context a;
    public final C6527pF2 b;

    public C8034vH2(C6527pF2 c6527pF2) {
        this.b = c6527pF2;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            ((RunnableC3353ca) this.b.P).getClass();
            throw null;
        }
    }
}
