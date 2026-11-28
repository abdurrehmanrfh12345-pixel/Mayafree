package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* loaded from: classes.dex */
public final class T01 extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ MayaForegroundService b;

    public /* synthetic */ T01(MayaForegroundService mayaForegroundService, int i) {
        this.a = i;
        this.b = mayaForegroundService;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                MayaForegroundService mayaForegroundService = this.b;
                if (mayaForegroundService.O == null && !C4911in1.g.f(mayaForegroundService.getApplicationContext()).n()) {
                    MayaForegroundService.z2("network back — flushing spool");
                    mayaForegroundService.A3();
                    return;
                }
                return;
            default:
                this.b.y2 = true;
                if (this.b.i2 || this.b.d0) {
                    return;
                }
                MayaForegroundService mayaForegroundService2 = this.b;
                if (mayaForegroundService2.O != null || mayaForegroundService2.w3) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = this.b.a2;
                    if ((interfaceC1974Sz0 != null && interfaceC1974Sz0.c()) || MayaForegroundService.D5.getValue() == EnumC5732m41.O || this.b.w3) {
                        this.b.b2 = 0;
                        W5.c("LIVE reconnect-now reason=network-regained");
                        InterfaceC1974Sz0 interfaceC1974Sz02 = this.b.a2;
                        if (interfaceC1974Sz02 != null) {
                            interfaceC1974Sz02.g(null);
                        }
                        MayaForegroundService mayaForegroundService3 = this.b;
                        mayaForegroundService3.a2 = KX2.d(mayaForegroundService3.N, null, 0, new C5478l31(mayaForegroundService3, null), 3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 1:
                this.b.y2 = networkCapabilities.hasCapability(12);
                String str = networkCapabilities.hasTransport(1) ? "wifi" : networkCapabilities.hasTransport(0) ? "cell" : networkCapabilities.hasTransport(3) ? "eth" : "other";
                String str2 = this.b.z2;
                this.b.z2 = str;
                if (str2 == null || str2.equals(str) || this.b.i2 || this.b.d0) {
                    return;
                }
                MayaForegroundService mayaForegroundService = this.b;
                if (mayaForegroundService.O == null) {
                    return;
                }
                InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService.a2;
                if (interfaceC1974Sz0 == null || !interfaceC1974Sz0.c()) {
                    File file = W5.a;
                    IB0.l("LIVE rotate reason=transport ", str2, "->", str);
                    this.b.Q2(2000L, 3000L);
                    return;
                }
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.a) {
            case 1:
                this.b.y2 = false;
                W5.c("LIVE network lost");
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
