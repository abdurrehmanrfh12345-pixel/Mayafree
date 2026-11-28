package defpackage;

import android.net.nsd.NsdServiceInfo;
import java.net.InetAddress;

/* loaded from: classes.dex */
public final class B12 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2723a32 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B12(C2723a32 c2723a32, int i) {
        super(1);
        this.O = i;
        this.P = c2723a32;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.G();
                return C0589Fq2.a;
            case 1:
                this.P.z((String) obj, null, false);
                return C0589Fq2.a;
            default:
                NsdServiceInfo nsdServiceInfo = (NsdServiceInfo) obj;
                C2723a32 c2723a32 = this.P;
                c2723a32.getClass();
                InetAddress host = nsdServiceInfo.getHost();
                String hostAddress = host != null ? host.getHostAddress() : null;
                if (hostAddress != null) {
                    KX2.d(c2723a32.d, null, 0, new C7724u22(c2723a32, hostAddress, nsdServiceInfo.getPort() > 0 ? nsdServiceInfo.getPort() : 80, null), 3);
                }
                return C0589Fq2.a;
        }
    }
}
