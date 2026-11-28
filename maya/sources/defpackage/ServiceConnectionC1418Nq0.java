package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;

/* renamed from: Nq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1418Nq0 implements ServiceConnection {
    public final /* synthetic */ C2562Yq0 a;

    public ServiceConnectionC1418Nq0(C2562Yq0 c2562Yq0) {
        this.a = c2562Yq0;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.a.c = iBinder != null ? new Messenger(iBinder) : null;
        NL nl = this.a.d;
        if (nl != null) {
            nl.h0(Boolean.valueOf(this.a.c != null));
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.c = null;
    }
}
