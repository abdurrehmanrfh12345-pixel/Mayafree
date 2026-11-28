package defpackage;

import android.os.Process;

/* loaded from: classes.dex */
public final class TJ1 extends Thread {
    public final int N;

    public TJ1(Runnable runnable, String str, int i) {
        super(runnable, str);
        this.N = i;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.N);
        super.run();
    }
}
