package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;

/* renamed from: Lh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1176Lh1 implements NsdManager.DiscoveryListener {
    public final /* synthetic */ C1279Mh1 a;

    public C1176Lh1(C1279Mh1 c1279Mh1) {
        this.a = c1279Mh1;
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStarted(String str) {
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onDiscoveryStopped(String str) {
        this.a.b();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceFound(NsdServiceInfo nsdServiceInfo) {
        String serviceType = nsdServiceInfo.getServiceType();
        if (serviceType == null || !AbstractC1564Pa2.x(serviceType, "_maya._tcp", false)) {
            return;
        }
        nsdServiceInfo.getServiceName();
        C1279Mh1 c1279Mh1 = this.a;
        synchronized (c1279Mh1.c) {
            if (c1279Mh1.h) {
                c1279Mh1.d.h(nsdServiceInfo);
                c1279Mh1.c();
            }
        }
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getServiceName();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStartDiscoveryFailed(String str, int i) {
        this.a.b();
    }

    @Override // android.net.nsd.NsdManager.DiscoveryListener
    public final void onStopDiscoveryFailed(String str, int i) {
        this.a.b();
    }
}
