package defpackage;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;

/* renamed from: Kh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1072Kh1 implements NsdManager.ResolveListener {
    public final /* synthetic */ C1279Mh1 a;

    public C1072Kh1(C1279Mh1 c1279Mh1) {
        this.a = c1279Mh1;
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i) {
        int intValue;
        nsdServiceInfo.getServiceName();
        String serviceName = nsdServiceInfo.getServiceName();
        if (serviceName == null) {
            serviceName = "";
        }
        C1279Mh1 c1279Mh1 = this.a;
        synchronized (c1279Mh1.c) {
            try {
                Integer num = (Integer) c1279Mh1.e.get(serviceName);
                if (num == null) {
                    num = 0;
                }
                intValue = num.intValue() + 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (intValue > 3) {
            this.a.a();
            return;
        }
        C1279Mh1 c1279Mh12 = this.a;
        synchronized (c1279Mh12.c) {
            c1279Mh12.e.put(serviceName, Integer.valueOf(intValue));
        }
        C1279Mh1 c1279Mh13 = this.a;
        c1279Mh13.b.postDelayed(new RunnableC0968Jh1(c1279Mh13, nsdServiceInfo, 1), 350L);
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public final void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        nsdServiceInfo.getServiceName();
        InetAddress host = nsdServiceInfo.getHost();
        if (host != null) {
            host.getHostAddress();
        }
        nsdServiceInfo.getPort();
        C1279Mh1 c1279Mh1 = this.a;
        c1279Mh1.b.post(new RunnableC0968Jh1(c1279Mh1, nsdServiceInfo, 0));
        c1279Mh1.a();
    }
}
