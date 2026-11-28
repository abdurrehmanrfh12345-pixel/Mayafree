package defpackage;

import android.net.nsd.NsdServiceInfo;

/* renamed from: Jh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0968Jh1 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C1279Mh1 O;
    public final /* synthetic */ NsdServiceInfo P;

    public /* synthetic */ RunnableC0968Jh1(C1279Mh1 c1279Mh1, NsdServiceInfo nsdServiceInfo, int i) {
        this.N = i;
        this.O = c1279Mh1;
        this.P = nsdServiceInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        switch (this.N) {
            case 0:
                C1279Mh1 c1279Mh1 = this.O;
                NsdServiceInfo nsdServiceInfo = this.P;
                if (!c1279Mh1.h || (interfaceC0543Ff0 = c1279Mh1.i) == null) {
                    return;
                }
                interfaceC0543Ff0.l(nsdServiceInfo);
                return;
            default:
                C1279Mh1 c1279Mh12 = this.O;
                NsdServiceInfo nsdServiceInfo2 = this.P;
                synchronized (c1279Mh12.c) {
                    if (c1279Mh12.h) {
                        c1279Mh12.d.h(nsdServiceInfo2);
                    }
                }
                c1279Mh12.a();
                return;
        }
    }
}
