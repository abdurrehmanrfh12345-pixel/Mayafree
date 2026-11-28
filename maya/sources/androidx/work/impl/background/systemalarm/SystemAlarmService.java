package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import defpackage.AbstractC6211nz2;
import defpackage.C0541Fe2;
import defpackage.C6461oz2;
import defpackage.C7363sb1;
import defpackage.CI0;
import defpackage.InterfaceC0437Ee2;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class SystemAlarmService extends CI0 implements InterfaceC0437Ee2 {
    public C0541Fe2 O;
    public boolean P;

    static {
        C7363sb1.t("SystemAlarmService");
    }

    public final void c() {
        this.P = true;
        C7363sb1.m().getClass();
        int i = AbstractC6211nz2.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (C6461oz2.a) {
            linkedHashMap.putAll(C6461oz2.b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            if (wakeLock != null && wakeLock.isHeld()) {
                C7363sb1.m().getClass();
            }
        }
        stopSelf();
    }

    @Override // defpackage.CI0, android.app.Service
    public final void onCreate() {
        super.onCreate();
        C0541Fe2 c0541Fe2 = new C0541Fe2(this);
        this.O = c0541Fe2;
        if (c0541Fe2.V != null) {
            C7363sb1.m().getClass();
        } else {
            c0541Fe2.V = this;
        }
        this.P = false;
    }

    @Override // defpackage.CI0, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.P = true;
        C0541Fe2 c0541Fe2 = this.O;
        c0541Fe2.getClass();
        C7363sb1.m().getClass();
        c0541Fe2.Q.f(c0541Fe2);
        c0541Fe2.V = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.P) {
            C7363sb1.m().getClass();
            C0541Fe2 c0541Fe2 = this.O;
            c0541Fe2.getClass();
            C7363sb1.m().getClass();
            c0541Fe2.Q.f(c0541Fe2);
            c0541Fe2.V = null;
            C0541Fe2 c0541Fe22 = new C0541Fe2(this);
            this.O = c0541Fe22;
            if (c0541Fe22.V != null) {
                C7363sb1.m().getClass();
            } else {
                c0541Fe22.V = this;
            }
            this.P = false;
        }
        if (intent == null) {
            return 3;
        }
        this.O.a(intent, i2);
        return 3;
    }
}
