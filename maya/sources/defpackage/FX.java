package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* loaded from: classes.dex */
public final class FX extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ FX(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.a) {
            case 0:
                HX hx = (HX) this.b;
                try {
                    hx.d(new EX(EnumC6735q50.e0, (String) null, hx.h, 10));
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 1:
                ((C6915qo0) this.b).l = 1000L;
                ((C6915qo0) this.b).e();
                return;
            case 2:
            default:
                super.onAvailable(network);
                return;
            case 3:
                C0048Al1 c0048Al1 = C0048Al1.a;
                if (c0048Al1.f(this)) {
                    C0048Al1.s("TTS-LOCAL pack " + C0048Al1.b.a + ": an unmetered network is here, starting the download");
                    c0048Al1.d((Context) this.b);
                    return;
                }
                return;
            case 4:
                C0204By1 c0204By1 = (C0204By1) this.b;
                KX2.d(c0204By1.v, null, 0, new C2950ay1(c0204By1, network, null), 3);
                return;
            case 5:
                ((C3534dI1) this.b).i = 1000L;
                if (((C3534dI1) this.b).h && ((C3534dI1) this.b).g == null) {
                    ((C3534dI1) this.b).j();
                    return;
                }
                return;
            case 6:
                C2723a32 c2723a32 = (C2723a32) this.b;
                KX2.d(c2723a32.d, null, 0, new Y22(c2723a32, null), 3);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.a) {
            case 2:
                C7363sb1 m = C7363sb1.m();
                int i = AbstractC5133jg1.a;
                networkCapabilities.toString();
                m.getClass();
                C4883ig1 c4883ig1 = (C4883ig1) this.b;
                c4883ig1.b(AbstractC5133jg1.a(c4883ig1.f));
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                HX hx = (HX) obj;
                try {
                    hx.d(new EX(EnumC6735q50.f0, (String) null, hx.h, 10));
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 2:
                C7363sb1 m = C7363sb1.m();
                int i = AbstractC5133jg1.a;
                m.getClass();
                C4883ig1 c4883ig1 = (C4883ig1) obj;
                c4883ig1.b(AbstractC5133jg1.a(c4883ig1.f));
                return;
            case 6:
                C2723a32 c2723a32 = (C2723a32) obj;
                KX2.d(c2723a32.d, null, 0, new Z22(c2723a32, null), 3);
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
