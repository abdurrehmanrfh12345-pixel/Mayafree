package defpackage;

import android.net.ConnectivityManager;

/* renamed from: wy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8455wy1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8455wy1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.R = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8455wy1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8455wy1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        int i = c0204By1.O;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i > 0) {
            return c0589Fq2;
        }
        c0204By1.C = false;
        C0204By1 c0204By12 = this.R;
        Object systemService = c0204By12.a.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        FX fx = c0204By12.N;
        if (fx != null && connectivityManager != null) {
            try {
                connectivityManager.unregisterNetworkCallback(fx);
            } catch (Throwable unused) {
            }
        }
        c0204By12.N = null;
        InterfaceC1974Sz0 interfaceC1974Sz0 = this.R.L;
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
        C0204By1 c0204By13 = this.R;
        c0204By13.L = null;
        c0204By13.n("stop");
        InterfaceC1974Sz0 interfaceC1974Sz02 = this.R.I;
        if (interfaceC1974Sz02 != null) {
            interfaceC1974Sz02.g(null);
        }
        C0204By1 c0204By14 = this.R;
        c0204By14.I = null;
        M92 m92 = c0204By14.b;
        C2379Ww1 c2379Ww1 = new C2379Ww1(1, 6, 0L, null);
        m92.getClass();
        m92.j(null, c2379Ww1);
        return c0589Fq2;
    }
}
