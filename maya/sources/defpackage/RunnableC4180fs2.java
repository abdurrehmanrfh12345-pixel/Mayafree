package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* renamed from: fs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4180fs2 implements Runnable {
    public final C4431gs2 N;
    public final C2125Ul O;
    public final int P;
    public final Runnable Q;

    public RunnableC4180fs2(C4431gs2 c4431gs2, C2125Ul c2125Ul, int i, Runnable runnable) {
        this.N = c4431gs2;
        this.O = c2125Ul;
        this.P = i;
        this.Q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4431gs2 c4431gs2 = this.N;
        C2125Ul c2125Ul = this.O;
        int i = this.P;
        Runnable runnable = this.Q;
        try {
            try {
                InterfaceC7626te2 interfaceC7626te2 = c4431gs2.f;
                D50 d50 = c4431gs2.c;
                d50.getClass();
                ((IM1) interfaceC7626te2).m(new C9126ze2(d50, 4));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) c4431gs2.a.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ((IM1) c4431gs2.f).m(new C3874ef(c4431gs2, c2125Ul, i));
                } else {
                    c4431gs2.a(c2125Ul, i);
                }
            } catch (C7126re2 unused) {
                c4431gs2.d.a(c2125Ul, i + 1, false);
            }
            runnable.run();
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }
}
