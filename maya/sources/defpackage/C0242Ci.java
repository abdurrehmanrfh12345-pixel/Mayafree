package defpackage;

import android.os.Process;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: Ci, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0242Ci extends Thread {
    public final /* synthetic */ int N = 0;

    public /* synthetic */ C0242Ci(String str) {
        super(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C0554Fi a;
        switch (this.N) {
            case 0:
                break;
            default:
                Process.setThreadPriority(19);
                synchronized (this) {
                    while (true) {
                        try {
                            wait();
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                }
        }
        while (true) {
            try {
                reentrantLock = C0554Fi.h;
                reentrantLock.lock();
                try {
                    a = AbstractC3583dU2.a();
                } finally {
                    reentrantLock.unlock();
                }
            } catch (InterruptedException unused2) {
            }
            if (a == C0554Fi.l) {
                C0554Fi.l = null;
                return;
            } else {
                reentrantLock.unlock();
                if (a != null) {
                    a.l();
                }
            }
        }
    }

    public /* synthetic */ C0242Ci(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
