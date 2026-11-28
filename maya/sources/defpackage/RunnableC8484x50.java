package defpackage;

import android.os.Handler;

/* renamed from: x50, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC8484x50 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C50 O;

    public /* synthetic */ RunnableC8484x50(C50 c50, int i) {
        this.N = i;
        this.O = c50;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                this.O.d();
                return;
            default:
                C50 c50 = this.O;
                c50.a();
                Handler handler = c50.b;
                RunnableC8484x50 runnableC8484x50 = c50.i;
                handler.removeCallbacks(runnableC8484x50);
                handler.postDelayed(runnableC8484x50, 30000L);
                return;
        }
    }
}
