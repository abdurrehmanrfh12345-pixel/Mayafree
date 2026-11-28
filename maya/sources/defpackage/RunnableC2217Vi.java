package defpackage;

import android.os.Process;

/* renamed from: Vi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC2217Vi implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Runnable O;

    public /* synthetic */ RunnableC2217Vi(C1552Ox2 c1552Ox2, Runnable runnable) {
        this.N = 3;
        this.O = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable = this.O;
        switch (this.N) {
            case 0:
                Process.setThreadPriority(-16);
                runnable.run();
                return;
            case 1:
                GA1 ga1 = GA1.a;
                try {
                    Process.setThreadPriority(-8);
                } catch (Throwable unused) {
                }
                runnable.run();
                return;
            case 2:
                Process.setThreadPriority(10);
                runnable.run();
                return;
            default:
                try {
                    Process.setThreadPriority(-19);
                } catch (Throwable unused2) {
                }
                runnable.run();
                return;
        }
    }

    public /* synthetic */ RunnableC2217Vi(Runnable runnable, int i) {
        this.N = i;
        this.O = runnable;
    }
}
