package defpackage;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* loaded from: classes.dex */
public abstract class CI0 extends Service implements InterfaceC9036zI0 {
    public final C0556Fi1 N = new C0556Fi1(this);

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return (BI0) this.N.O;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.N.u(EnumC5787mI0.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.N.u(EnumC5787mI0.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        EnumC5787mI0 enumC5787mI0 = EnumC5787mI0.ON_STOP;
        C0556Fi1 c0556Fi1 = this.N;
        c0556Fi1.u(enumC5787mI0);
        c0556Fi1.u(EnumC5787mI0.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i) {
        this.N.u(EnumC5787mI0.ON_START);
        super.onStart(intent, i);
    }
}
